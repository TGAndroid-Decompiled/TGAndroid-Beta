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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class ie7 implements ud7 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final yd7 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public hmb n;
    public hmb o;
    public oo9 p;
    public it4 q;
    public TLRPC.TL_chatInviteImporter r;
    public he7 s;
    public String t;
    public zd7 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final be7 f = new be7(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final zd7 C = new zd7(this, (byte) 0);
    public final ts2 D = new ts2(this, (byte) 26);

    public ie7(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = yg2.U(currentAccount, j);
        this.l = z;
        this.i = yd7.a(currentAccount);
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

    public final hmb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            hmb hmbVar = new hmb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = hmbVar;
            boolean z = this.a;
            if (z) {
                i = 2131747715;
            } else {
                i = 2131747764;
            }
            hmbVar.d.setText(qo6.M0(i, null));
            pj6 pj6Var = this.n.e;
            if (z) {
                i2 = 2131747714;
            } else {
                i2 = 2131747763;
            }
            pj6Var.setText(qo6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final it4 b() {
        if (this.q == null) {
            e eVar = this.g;
            it4 it4Var = new it4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = it4Var;
            it4Var.setAlpha(0.0f);
            if (this.B) {
                qsd.h(ord.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(ord.X5, ord.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final hmb c() {
        if (this.o == null) {
            e eVar = this.g;
            hmb hmbVar = new hmb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = hmbVar;
            if (this.B) {
                qsd.h(ord.X5, eVar.getResourceProvider(), hmbVar);
            }
            this.o.d.setText(qo6.M0(2131747736, null));
            this.o.e.setText(qo6.M0(2131745369, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z) {
        TLRPC.User user = (TLRPC.User) this.d.get(tL_chatInviteImporter.user_id);
        if (user == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.approved = z;
        int i = this.k;
        tLMethod.peer = kq7.w1(i).n1(-this.j);
        tLMethod.user_id = kq7.w1(i).u1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ok2(this, tL_chatInviteImporter, z, user, (v8d) tLMethod));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            clc clcVar = (clc) this.i.a.get(this.j);
            if (clcVar != null) {
                this.z = true;
                g(clcVar, null, true, true);
                z = false;
            }
        }
        an.h3(new lfe((byte) 27, this, z));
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
            hmb hmbVar = this.n;
            if (hmbVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                hmbVar.setVisibility(i2);
            }
            hmb hmbVar2 = this.o;
            if (hmbVar2 != null) {
                hmbVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            hmb hmbVar3 = this.n;
            if (hmbVar3 != null) {
                hmbVar3.setVisibility(4);
            }
            hmb hmbVar4 = this.o;
            if (hmbVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                hmbVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            hmb hmbVar5 = this.n;
            if (hmbVar5 != null) {
                hmbVar5.setVisibility(0);
            }
            hmb hmbVar6 = this.o;
            if (hmbVar6 != null) {
                hmbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().y().h(true);
            }
        }
    }

    public final void g(defpackage.clc r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie7.g(clc, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof vd7) {
            if (this.y) {
                an.x1(this.g.getParentActivity().getCurrentFocus());
            }
            xd7 xd7Var = new xd7(this, (vd7) view, (byte) 1);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            an.i3(xd7Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        oo9 oo9Var = this.p;
        if (oo9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < oo9Var.getChildCount()) {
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
        be7 be7Var = this.f;
        if (isEmpty) {
            be7Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            hmb hmbVar = this.o;
            if (hmbVar != null) {
                hmbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().y().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            be7Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            jv3 jv3Var = Utilities.g;
            zd7 zd7Var = new zd7(this, (byte) 2);
            this.u = zd7Var;
            jv3Var.c(zd7Var, 300L);
        }
        if (str != null) {
            hmb hmbVar2 = this.n;
            if (hmbVar2 != null) {
                hmbVar2.setVisibility(4);
            }
            hmb hmbVar3 = this.o;
            if (hmbVar3 != null) {
                hmbVar3.setVisibility(4);
            }
        }
    }
}
