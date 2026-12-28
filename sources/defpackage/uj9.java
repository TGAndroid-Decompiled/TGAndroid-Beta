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
public final class uj9 extends dz0 {
    public static final int u1 = 0;
    public final ms1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public rj9 t1;

    public uj9(boolean z, Context context, wie wieVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, wieVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = aje.b5;
        paint.setColor(aje.u0(i, wieVar));
        F(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new qj9(this, context);
        ms1 ms1Var = new ms1((byte) 8, context, this);
        this.k1 = ms1Var;
        int i2 = this.v0;
        ms1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(ms1Var, nqh.e(-1, -1, 119));
        ms1Var.setAdapter(new ap0((byte) 6, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                F0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(int i, Context context, u41 u41Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), u41Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(yv1 yv1Var, xa7 xa7Var) {
        int j1;
        int currentAccount = yv1Var.getCurrentAccount();
        Activity parentActivity = yv1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (xa7.p3(xa7Var.k)) {
            j1 = xa7Var.T0();
        } else {
            j1 = xa7Var.j1();
        }
        z0(currentAccount, parentActivity, xa7.E0(xa7Var.k), false, xa7.p3(xa7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(j1))), u41.b0(yv1Var), yv1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(yv1 yv1Var, xa7 xa7Var, wie wieVar) {
        if (yv1Var != null) {
            int currentAccount = yv1Var.getCurrentAccount();
            Activity parentActivity = yv1Var.getParentActivity();
            long a = yv1Var.a();
            if (parentActivity == null) {
                return;
            }
            ?? tLMethod = new TLMethod();
            byte[] bArr = xa7Var.R0;
            tLMethod.random_id = bArr;
            tLMethod.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new rt0(parentActivity, wieVar, a, bArr, yv1Var, xa7Var, currentAccount));
        }
    }

    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final u41 u41Var, final wie wieVar, byte[] bArr, String str, final d8f d8fVar) {
        s1e s1eVar;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                uae uaeVar = new uae();
                uaeVar.peer = gj7.w1(i).n1(j);
                uaeVar.id.addAll(arrayList);
                uaeVar.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                uaeVar.message = str2;
                s1eVar = uaeVar;
            } else if (z2) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.w1(i).n1(j);
                if (!arrayList.isEmpty()) {
                    tLMethod.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod.message = str2;
                tLMethod.option = bArr;
                s1eVar = tLMethod;
            } else {
                s1e s1eVar2 = new s1e();
                s1eVar2.peer = gj7.w1(i).n1(j);
                s1eVar2.id.addAll(arrayList);
                s1eVar2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                s1eVar2.message = str2;
                s1eVar = s1eVar2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(s1eVar, new lc((byte) 0), new w7f() {
                @Override
                public final void a(Object obj, Object obj2) {
                    olc olcVar = (olc) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = olcVar instanceof qlc;
                    boolean[] zArr2 = zArr;
                    d8f d8fVar2 = d8fVar;
                    if (!z3 && !(olcVar instanceof plc)) {
                        nm.i3(new lj9((byte) 1, d8fVar2, zArr2), 200L);
                        return;
                    }
                    uj9 uj9Var = new uj9(false, context, wieVar, j, z, z2, arrayList, null);
                    if (z3) {
                        uj9Var.E0((qlc) olcVar);
                    } else if (olcVar instanceof plc) {
                        plc plcVar = (plc) olcVar;
                        View[] viewPages = uj9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof tj9) {
                            ((tj9) view).a(0);
                            uj9Var.b.post(new e89(viewPages, plcVar, (byte) 15));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof tj9) {
                            ((tj9) view2).a(1);
                        }
                    }
                    uj9Var.t1 = new wa7(zArr2, d8fVar2, u41Var, (byte) 7);
                    uj9Var.m(new lj9((byte) 0, d8fVar2, zArr2));
                    uj9Var.show();
                }
            });
        }
    }

    public final void E0(qlc qlcVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof tj9) {
            ((tj9) view).a(0);
            this.b.post(new e89(viewPages, qlcVar, (byte) 14));
        }
        View view2 = viewPages[1];
        if (view2 instanceof tj9) {
            ((tj9) view2).a(1);
        }
    }

    public final void F0(r6d r6dVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof tj9) {
            ((tj9) view).a(0);
            this.b.post(new e89(viewPages, r6dVar, (byte) 13));
        }
        View view2 = viewPages[1];
        if (view2 instanceof tj9) {
            ((tj9) view2).a(1);
        }
    }

    public final void G0(CharSequence charSequence, byte[] bArr, String str) {
        s1e s1eVar;
        if (this.n1) {
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = this.r1;
            tLMethod.option = bArr;
            s1eVar = tLMethod;
        } else {
            boolean z = this.o1;
            String str2 = "";
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                uae uaeVar = new uae();
                uaeVar.peer = gj7.w1(this.a).n1(j);
                if (arrayList != null) {
                    uaeVar.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                uaeVar.message = str2;
                uaeVar.option = bArr;
                s1eVar = uaeVar;
            } else if (this.p1) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = gj7.w1(this.a).n1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    tLMethod2.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (str != null) {
                    str2 = str;
                }
                tLMethod2.message = str2;
                tLMethod2.option = bArr;
                s1eVar = tLMethod2;
            } else {
                s1e s1eVar2 = new s1e();
                s1eVar2.peer = gj7.w1(this.a).n1(j);
                if (arrayList != null) {
                    s1eVar2.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                s1eVar2.message = str2;
                s1eVar2.option = bArr;
                s1eVar = s1eVar2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(s1eVar, new rv0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void m0() {
        int i;
        Paint paint = this.l1;
        super.m0();
        try {
            int u0 = aje.u0(aje.b5, this.K0);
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
            tg4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        yf1 yf1Var;
        ms1 ms1Var = this.k1;
        if ((ms1Var.getCurrentView() instanceof tj9) && (yf1Var = ((tj9) ms1Var.getCurrentView()).n) != null) {
            nm.x1(yf1Var);
        }
        if (ms1Var.getCurrentPosition() > 0) {
            ms1Var.E(ms1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        View currentView = this.k1.getCurrentView();
        if (!(currentView instanceof tj9)) {
            return true;
        }
        return !((tj9) currentView).f.canScrollVertically(-1);
    }

    public uj9(Context context, wie wieVar, long j, byte[] bArr) {
        this(true, context, wieVar, j, false, false, null, bArr);
    }
}
