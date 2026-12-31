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
import org.telegram.ui.ActionBar.e;
public final class bg9 extends sy0 {
    public static final int u1 = 0;
    public final tr1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public yf9 t1;

    public bg9(boolean z, Context context, wue wueVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, wueVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = ave.b5;
        paint.setColor(ave.u0(i, wueVar));
        F(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new xf9(this, context);
        tr1 tr1Var = new tr1((byte) 8, context, this);
        this.k1 = tr1Var;
        int i2 = this.v0;
        tr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(tr1Var, g2i.e(-1, -1, 119));
        tr1Var.setAdapter(new to0((byte) 6, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                E0(null);
            } else {
                D0(null);
            }
        }
    }

    public static void A0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        y0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void B0(wu1 wu1Var, z77 z77Var) {
        int j1;
        int currentAccount = wu1Var.getCurrentAccount();
        Activity parentActivity = wu1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (z77.q3(z77Var.k)) {
            j1 = z77Var.T0();
        } else {
            j1 = z77Var.j1();
        }
        y0(currentAccount, parentActivity, z77.E0(z77Var.k), false, z77.q3(z77Var.k), new ArrayList(Collections.singleton(Integer.valueOf(j1))), j41.b0(wu1Var), wu1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void C0(wu1 wu1Var, z77 z77Var, wue wueVar) {
        if (wu1Var != null) {
            int currentAccount = wu1Var.getCurrentAccount();
            Activity parentActivity = wu1Var.getParentActivity();
            long a = wu1Var.a();
            if (parentActivity == null) {
                return;
            }
            ?? tLMethod = new TLMethod();
            byte[] bArr = z77Var.R0;
            tLMethod.random_id = bArr;
            tLMethod.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new gt0(parentActivity, wueVar, a, bArr, wu1Var, z77Var, currentAccount));
        }
    }

    public static void y0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final j41 j41Var, final wue wueVar, byte[] bArr, String str, final yjf yjfVar) {
        qde qdeVar;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                sme smeVar = new sme();
                smeVar.peer = gg7.w1(i).n1(j);
                smeVar.id.addAll(arrayList);
                smeVar.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                smeVar.message = str2;
                qdeVar = smeVar;
            } else if (z2) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.w1(i).n1(j);
                if (!arrayList.isEmpty()) {
                    tLMethod.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod.message = str2;
                tLMethod.option = bArr;
                qdeVar = tLMethod;
            } else {
                qde qdeVar2 = new qde();
                qdeVar2.peer = gg7.w1(i).n1(j);
                qdeVar2.id.addAll(arrayList);
                qdeVar2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                qdeVar2.message = str2;
                qdeVar = qdeVar2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(qdeVar, new mc((byte) 0), new rjf() {
                @Override
                public final void a(Object obj, Object obj2) {
                    jrc jrcVar = (jrc) obj;
                    jxb jxbVar = (jxb) obj2;
                    boolean z3 = jrcVar instanceof lrc;
                    boolean[] zArr2 = zArr;
                    yjf yjfVar2 = yjfVar;
                    if (!z3 && !(jrcVar instanceof krc)) {
                        pm.i3(new sf9((byte) 1, yjfVar2, zArr2), 200L);
                        return;
                    }
                    bg9 bg9Var = new bg9(false, context, wueVar, j, z, z2, arrayList, null);
                    if (z3) {
                        bg9Var.D0((lrc) jrcVar);
                    } else if (jrcVar instanceof krc) {
                        krc krcVar = (krc) jrcVar;
                        View[] viewPages = bg9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof ag9) {
                            ((ag9) view).a(0);
                            bg9Var.b.post(new e49(viewPages, krcVar, (byte) 20));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof ag9) {
                            ((ag9) view2).a(1);
                        }
                    }
                    bg9Var.t1 = new c27(zArr2, yjfVar2, j41Var, false, (byte) 10);
                    bg9Var.n(new sf9((byte) 0, yjfVar2, zArr2));
                    bg9Var.show();
                }
            });
        }
    }

    public static void z0(int i, Context context, j41 j41Var, long j) {
        y0(i, context, j, false, false, new ArrayList(), j41Var, null, new byte[0], null, null);
    }

    public final void D0(lrc lrcVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ag9) {
            ((ag9) view).a(0);
            this.b.post(new e49(viewPages, lrcVar, (byte) 19));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ag9) {
            ((ag9) view2).a(1);
        }
    }

    public final void E0(nhd nhdVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ag9) {
            ((ag9) view).a(0);
            this.b.post(new e49(viewPages, nhdVar, (byte) 18));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ag9) {
            ((ag9) view2).a(1);
        }
    }

    public final void F0(CharSequence charSequence, byte[] bArr, String str) {
        qde qdeVar;
        if (this.n1) {
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = this.r1;
            tLMethod.option = bArr;
            qdeVar = tLMethod;
        } else {
            boolean z = this.o1;
            String str2 = "";
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                sme smeVar = new sme();
                smeVar.peer = gg7.w1(this.a).n1(j);
                if (arrayList != null) {
                    smeVar.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                smeVar.message = str2;
                smeVar.option = bArr;
                qdeVar = smeVar;
            } else if (this.p1) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = gg7.w1(this.a).n1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    tLMethod2.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (str != null) {
                    str2 = str;
                }
                tLMethod2.message = str2;
                tLMethod2.option = bArr;
                qdeVar = tLMethod2;
            } else {
                qde qdeVar2 = new qde();
                qdeVar2.peer = gg7.w1(this.a).n1(j);
                if (arrayList != null) {
                    qdeVar2.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                qdeVar2.message = str2;
                qdeVar2.option = bArr;
                qdeVar = qdeVar2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(qdeVar, new gv0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void l0() {
        int i;
        Paint paint = this.l1;
        super.l0();
        try {
            int u0 = ave.u0(ave.b5, this.K0);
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
                t0(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        kf1 kf1Var;
        tr1 tr1Var = this.k1;
        if ((tr1Var.getCurrentView() instanceof ag9) && (kf1Var = ((ag9) tr1Var.getCurrentView()).n) != null) {
            pm.x1(kf1Var);
        }
        if (tr1Var.getCurrentPosition() > 0) {
            tr1Var.C(tr1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        View currentView = this.k1.getCurrentView();
        if (!(currentView instanceof ag9)) {
            return true;
        }
        return !((ag9) currentView).f.canScrollVertically(-1);
    }

    public bg9(Context context, wue wueVar, long j, byte[] bArr) {
        this(true, context, wueVar, j, false, false, null, bArr);
    }
}
