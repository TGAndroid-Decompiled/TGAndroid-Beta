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
public abstract class q87 implements e87 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final h87 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public scb n;
    public scb o;
    public ch9 p;
    public lp4 q;
    public myb r;
    public p87 s;
    public String t;
    public i87 u;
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
    public final i87 C = new i87(this, (byte) 0);
    public final fq2 D = new fq2(this, (byte) 27);

    public q87(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = qe2.U(currentAccount, j);
        this.l = z;
        this.i = h87.a(currentAccount);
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

    public final scb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            scb scbVar = new scb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = scbVar;
            boolean z = this.a;
            if (z) {
                i = 2131747682;
            } else {
                i = 2131747731;
            }
            scbVar.d.setText(fj6.M0(i, null));
            od6 od6Var = this.n.e;
            if (z) {
                i2 = 2131747681;
            } else {
                i2 = 2131747730;
            }
            od6Var.setText(fj6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final lp4 b() {
        if (this.q == null) {
            e eVar = this.g;
            lp4 lp4Var = new lp4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = lp4Var;
            lp4Var.setAlpha(0.0f);
            if (this.B) {
                ane.h(yle.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(yle.X5, yle.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final scb c() {
        if (this.o == null) {
            e eVar = this.g;
            scb scbVar = new scb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = scbVar;
            if (this.B) {
                ane.h(yle.X5, eVar.getResourceProvider(), scbVar);
            }
            this.o.d.setText(fj6.M0(2131747703, null));
            this.o.e.setText(fj6.M0(2131745336, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(myb mybVar, boolean z) {
        k2d k2dVar = (k2d) this.d.get(mybVar.user_id);
        if (k2dVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.approved = z;
        int i = this.k;
        tLMethod.peer = mk7.w1(i).n1(-this.j);
        tLMethod.user_id = mk7.w1(i).u1(k2dVar);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ci2(this, mybVar, z, k2dVar, (q3e) tLMethod));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            kdd kddVar = (kdd) this.i.a.get(this.j);
            if (kddVar != null) {
                this.z = true;
                g(kddVar, null, true, true);
                z = false;
            }
        }
        nm.h3(new s9f(this, z, (byte) 28));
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
            scb scbVar = this.n;
            if (scbVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                scbVar.setVisibility(i2);
            }
            scb scbVar2 = this.o;
            if (scbVar2 != null) {
                scbVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            scb scbVar3 = this.n;
            if (scbVar3 != null) {
                scbVar3.setVisibility(4);
            }
            scb scbVar4 = this.o;
            if (scbVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                scbVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            scb scbVar5 = this.n;
            if (scbVar5 != null) {
                scbVar5.setVisibility(0);
            }
            scb scbVar6 = this.o;
            if (scbVar6 != null) {
                scbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().y().h(true);
            }
        }
    }

    public final void g(defpackage.kdd r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q87.g(kdd, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof f87) {
            if (this.y) {
                nm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            y57 y57Var = new y57(this, (f87) view, (byte) 3);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            nm.i3(y57Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        ch9 ch9Var = this.p;
        if (ch9Var != null && (i = !((q87) this.f.d).B ? 1 : 0) >= 0 && i < ch9Var.getChildCount()) {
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
            scb scbVar = this.o;
            if (scbVar != null) {
                scbVar.setVisibility(4);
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
            js3 js3Var = Utilities.g;
            i87 i87Var = new i87(this, (byte) 2);
            this.u = i87Var;
            js3Var.c(i87Var, 300L);
        }
        if (str != null) {
            scb scbVar2 = this.n;
            if (scbVar2 != null) {
                scbVar2.setVisibility(4);
            }
            scb scbVar3 = this.o;
            if (scbVar3 != null) {
                scbVar3.setVisibility(4);
            }
        }
    }
}
