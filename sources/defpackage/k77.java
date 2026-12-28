package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public abstract class k77 implements x67 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final a77 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public zab n;
    public zab o;
    public kf9 p;
    public kp4 q;
    public ewb r;
    public j77 s;
    public String t;
    public b77 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final vc f = new vc(this, (byte) 11);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final b77 C = new b77(this, (byte) 0);
    public final eq2 D = new eq2(this, (byte) 27);

    public k77(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = pe2.U(currentAccount, j);
        this.l = z;
        this.i = a77.a(currentAccount);
    }

    public static void k(View view, boolean z, boolean z2) {
        boolean z3;
        float f;
        if (view != null) {
            int i = 0;
            if (view.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (z == z3 && f == view.getAlpha()) {
                return;
            }
            if (z2) {
                if (z) {
                    view.setAlpha(0.0f);
                }
                view.setVisibility(0);
                view.animate().alpha(f).setDuration(150L).start();
                return;
            }
            if (!z) {
                i = 4;
            }
            view.setVisibility(i);
        }
    }

    public final zab a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            zab zabVar = new zab(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = zabVar;
            boolean z = this.a;
            if (z) {
                i = 2131747715;
            } else {
                i = 2131747764;
            }
            zabVar.d.setText(ki6.M0(i, null));
            kd6 kd6Var = this.n.e;
            if (z) {
                i2 = 2131747714;
            } else {
                i2 = 2131747763;
            }
            kd6Var.setText(ki6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final kp4 b() {
        if (this.q == null) {
            e eVar = this.g;
            kp4 kp4Var = new kp4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = kp4Var;
            kp4Var.setAlpha(0.0f);
            if (this.B) {
                cke.h(aje.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(aje.X5, aje.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final zab c() {
        if (this.o == null) {
            e eVar = this.g;
            zab zabVar = new zab(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = zabVar;
            if (this.B) {
                cke.h(aje.X5, eVar.getResourceProvider(), zabVar);
            }
            this.o.d.setText(ki6.M0(2131747736, null));
            this.o.e.setText(ki6.M0(2131745369, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(ewb ewbVar, boolean z) {
        qzc qzcVar = (qzc) this.d.get(ewbVar.user_id);
        if (qzcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.approved = z;
        int i = this.k;
        tLMethod.peer = gj7.w1(i).n1(-this.j);
        tLMethod.user_id = gj7.w1(i).u1(qzcVar);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new bi2(this, ewbVar, z, qzcVar, (t0e) tLMethod));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            qad qadVar = (qad) this.i.a.get(this.j);
            if (qadVar != null) {
                this.z = true;
                g(qadVar, null, true, true);
                z = false;
            }
        }
        nm.h3(new a6f(this, z, (byte) 27));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            if (arrayList.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            zab zabVar = this.n;
            if (zabVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                zabVar.setVisibility(i2);
            }
            zab zabVar2 = this.o;
            if (zabVar2 != null) {
                zabVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            zab zabVar3 = this.n;
            if (zabVar3 != null) {
                zabVar3.setVisibility(4);
            }
            zab zabVar4 = this.o;
            if (zabVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                zabVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            zab zabVar5 = this.n;
            if (zabVar5 != null) {
                zabVar5.setVisibility(0);
            }
            zab zabVar6 = this.o;
            if (zabVar6 != null) {
                zabVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().y().h(true);
            }
        }
    }

    public final void g(defpackage.qad r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k77.g(qad, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof y67) {
            if (this.y) {
                nm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            d77 d77Var = new d77(this, (y67) view, (byte) 0);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            nm.i3(d77Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        kf9 kf9Var = this.p;
        if (kf9Var != null && (i = !((k77) this.f.d).B ? 1 : 0) >= 0 && i < kf9Var.getChildCount()) {
            this.p.getChildAt(i).setEnabled(z);
        }
    }

    public final void j(String str) {
        if (this.u != null) {
            Utilities.g.a(this.u);
            this.u = null;
        }
        int i = 0;
        if (this.v != 0) {
            ConnectionsManager.getInstance(this.k).cancelRequest(this.v, false);
            this.v = 0;
        }
        this.t = str;
        if (this.z && this.e.isEmpty()) {
            k(this.q, false, false);
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        vc vcVar = this.f;
        if (isEmpty) {
            vcVar.L(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            zab zabVar = this.o;
            if (zabVar != null) {
                zabVar.setVisibility(4);
            }
            if (str == null && this.l) {
                r7 i2 = this.g.getActionBar().y().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            vcVar.L(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            is3 is3Var = Utilities.g;
            b77 b77Var = new b77(this, (byte) 2);
            this.u = b77Var;
            is3Var.c(b77Var, 300L);
        }
        if (str != null) {
            zab zabVar2 = this.n;
            if (zabVar2 != null) {
                zabVar2.setVisibility(4);
            }
            zab zabVar3 = this.o;
            if (zabVar3 != null) {
                zabVar3.setVisibility(4);
            }
        }
    }
}
