package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ml9 extends dz0 {
    public static final int u1 = 0;
    public final os1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public jl9 t1;

    public ml9(boolean z, Context context, ule uleVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, uleVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = yle.b5;
        paint.setColor(yle.u0(i, uleVar));
        F(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new il9(this, context);
        os1 os1Var = new os1((byte) 8, context, this);
        this.k1 = os1Var;
        int i2 = this.v0;
        os1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(os1Var, euh.e(-1, -1, 119));
        os1Var.setAdapter(new ap0((byte) 6, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                F0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(int i, Context context, v41 v41Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), v41Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(yv1 yv1Var, dc7 dc7Var) {
        int j1;
        int currentAccount = yv1Var.getCurrentAccount();
        Activity parentActivity = yv1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (dc7.q3(dc7Var.k)) {
            j1 = dc7Var.T0();
        } else {
            j1 = dc7Var.j1();
        }
        z0(currentAccount, parentActivity, dc7.E0(dc7Var.k), false, dc7.q3(dc7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(j1))), v41.b0(yv1Var), yv1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(yv1 yv1Var, dc7 dc7Var, ule uleVar) {
        if (yv1Var != null) {
            int currentAccount = yv1Var.getCurrentAccount();
            Activity parentActivity = yv1Var.getParentActivity();
            long a = yv1Var.a();
            if (parentActivity == null) {
                return;
            }
            ?? tLMethod = new TLMethod();
            byte[] bArr = dc7Var.R0;
            tLMethod.random_id = bArr;
            tLMethod.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new rt0(parentActivity, uleVar, a, bArr, yv1Var, dc7Var, currentAccount));
        }
    }

    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final v41 v41Var, final ule uleVar, byte[] bArr, String str, final ubf ubfVar) {
        p4e p4eVar;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                rde rdeVar = new rde();
                rdeVar.peer = mk7.w1(i).n1(j);
                rdeVar.id.addAll(arrayList);
                rdeVar.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                rdeVar.message = str2;
                p4eVar = rdeVar;
            } else if (z2) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.w1(i).n1(j);
                if (!arrayList.isEmpty()) {
                    tLMethod.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod.message = str2;
                tLMethod.option = bArr;
                p4eVar = tLMethod;
            } else {
                p4e p4eVar2 = new p4e();
                p4eVar2.peer = mk7.w1(i).n1(j);
                p4eVar2.id.addAll(arrayList);
                p4eVar2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                p4eVar2.message = str2;
                p4eVar = p4eVar2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(p4eVar, new lc((byte) 0), new nbf() {
                @Override
                public final void a(Object obj, Object obj2) {
                    goc gocVar = (goc) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = gocVar instanceof ioc;
                    boolean[] zArr2 = zArr;
                    ubf ubfVar2 = ubfVar;
                    if (!z3 && !(gocVar instanceof hoc)) {
                        nm.i3(new dl9((byte) 1, ubfVar2, zArr2), 200L);
                        return;
                    }
                    ml9 ml9Var = new ml9(false, context, uleVar, j, z, z2, arrayList, null);
                    if (z3) {
                        ml9Var.E0((ioc) gocVar);
                    } else if (gocVar instanceof hoc) {
                        hoc hocVar = (hoc) gocVar;
                        View[] viewPages = ml9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof ll9) {
                            ((ll9) view).a(0);
                            ml9Var.b.post(new n99(viewPages, hocVar, (byte) 20));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof ll9) {
                            ((ll9) view2).a(1);
                        }
                    }
                    ml9Var.t1 = new cc7(zArr2, ubfVar2, v41Var, (byte) 7);
                    ml9Var.m(new dl9((byte) 0, ubfVar2, zArr2));
                    ml9Var.show();
                }
            });
        }
    }

    public final void E0(ioc iocVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ll9) {
            ((ll9) view).a(0);
            this.b.post(new n99(viewPages, iocVar, (byte) 19));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ll9) {
            ((ll9) view2).a(1);
        }
    }

    public final void F0(l9d l9dVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ll9) {
            ((ll9) view).a(0);
            this.b.post(new n99(viewPages, l9dVar, (byte) 18));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ll9) {
            ((ll9) view2).a(1);
        }
    }

    public final void G0(CharSequence charSequence, byte[] bArr, String str) {
        p4e p4eVar;
        if (this.n1) {
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = this.r1;
            tLMethod.option = bArr;
            p4eVar = tLMethod;
        } else {
            boolean z = this.o1;
            String str2 = "";
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                rde rdeVar = new rde();
                rdeVar.peer = mk7.w1(this.a).n1(j);
                if (arrayList != null) {
                    rdeVar.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                rdeVar.message = str2;
                rdeVar.option = bArr;
                p4eVar = rdeVar;
            } else if (this.p1) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = mk7.w1(this.a).n1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    tLMethod2.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (str != null) {
                    str2 = str;
                }
                tLMethod2.message = str2;
                tLMethod2.option = bArr;
                p4eVar = tLMethod2;
            } else {
                p4e p4eVar2 = new p4e();
                p4eVar2.peer = mk7.w1(this.a).n1(j);
                if (arrayList != null) {
                    p4eVar2.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                p4eVar2.message = str2;
                p4eVar2.option = bArr;
                p4eVar = p4eVar2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(p4eVar, new rv0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void m0() {
        int i;
        Paint paint = this.l1;
        super.m0();
        try {
            int u0 = yle.u0(yle.b5, this.K0);
            if (paint.getColor() != u0) {
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.H0 < 0 && (i = this.I0) == this.m1 && u0 != i) {
                this.I0 = u0;
                this.m1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        zf1 zf1Var;
        os1 os1Var = this.k1;
        if ((os1Var.getCurrentView() instanceof ll9) && (zf1Var = ((ll9) os1Var.getCurrentView()).n) != null) {
            nm.x1(zf1Var);
        }
        if (os1Var.getCurrentPosition() > 0) {
            os1Var.E(os1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        View currentView = this.k1.getCurrentView();
        if (!(currentView instanceof ll9)) {
            return true;
        }
        return !((ll9) currentView).f.canScrollVertically(-1);
    }

    public ml9(Context context, ule uleVar, long j, byte[] bArr) {
        this(true, context, uleVar, j, false, false, null, bArr);
    }
}
