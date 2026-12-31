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
public final class i47 {
    public boolean A;
    public boolean B;
    public final k47 C;
    public final qo2 D;
    public final byte E;
    public final Object F;
    public final boolean a;
    public boolean b;
    public final ArrayList c;
    public final LongSparseArray d;
    public final ArrayList e;
    public final xc f;
    public final e g;
    public final FrameLayout h;
    public final j47 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public r5b n;
    public r5b o;
    public rb9 p;
    public zm4 q;
    public csb r;
    public r47 s;
    public String t;
    public k47 u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public i47(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.c = new ArrayList();
        this.d = new LongSparseArray();
        this.e = new ArrayList();
        this.f = new xc(this, (byte) 13);
        this.x = true;
        this.A = true;
        this.B = true;
        this.C = new k47(this, (byte) 0);
        this.D = new qo2(this, (byte) 28);
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = gd2.U(currentAccount, j);
        this.l = z;
        this.i = j47.a(currentAccount);
    }

    public static void l(View view, boolean z, boolean z2) {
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

    public final r5b a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            r5b r5bVar = new r5b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = r5bVar;
            boolean z = this.a;
            if (z) {
                i = 2131747682;
            } else {
                i = 2131747731;
            }
            r5bVar.d.setText(rf6.M0(i, null));
            aa6 aa6Var = this.n.e;
            if (z) {
                i2 = 2131747681;
            } else {
                i2 = 2131747730;
            }
            aa6Var.setText(rf6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final zm4 b() {
        if (this.q == null) {
            e eVar = this.g;
            zm4 zm4Var = new zm4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = zm4Var;
            zm4Var.setAlpha(0.0f);
            if (this.B) {
                bwe.h(ave.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(ave.X5, ave.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final r5b c() {
        if (this.o == null) {
            e eVar = this.g;
            r5b r5bVar = new r5b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = r5bVar;
            if (this.B) {
                bwe.h(ave.X5, eVar.getResourceProvider(), r5bVar);
            }
            this.o.d.setText(rf6.M0(2131747703, null));
            this.o.e.setText(rf6.M0(2131745336, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(csb csbVar, boolean z) {
        s8d s8dVar = (s8d) this.d.get(csbVar.user_id);
        if (s8dVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.approved = z;
        int i = this.k;
        tLMethod.peer = gg7.w1(i).n1(-this.j);
        tLMethod.user_id = gg7.w1(i).u1(s8dVar);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pg2(this, csbVar, z, s8dVar, (rce) tLMethod));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            rld rldVar = (rld) this.i.a.get(this.j);
            if (rldVar != null) {
                this.z = true;
                h(rldVar, null, true, true);
                z = false;
            }
        }
        pm.h3(new yhf(this, z, (byte) 28));
    }

    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    wv0.e0((wv0) obj).setSearchFieldText("");
                    return;
                } else {
                    g(str, z, z2);
                    return;
                }
            default:
                oz1 oz1Var = (oz1) obj;
                r5b r5bVar = oz1Var.P1;
                if (this.e.isEmpty()) {
                    if (r5bVar.getVisibility() != 4) {
                        r5bVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    oz1Var.u1.O.setText("");
                    return;
                } else {
                    g(str, z, z2);
                    return;
                }
        }
    }

    public final void g(String str, boolean z, boolean z2) {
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
            r5b r5bVar = this.n;
            if (r5bVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                r5bVar.setVisibility(i2);
            }
            r5b r5bVar2 = this.o;
            if (r5bVar2 != null) {
                r5bVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            r5b r5bVar3 = this.n;
            if (r5bVar3 != null) {
                r5bVar3.setVisibility(4);
            }
            r5b r5bVar4 = this.o;
            if (r5bVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                r5bVar4.setVisibility(i);
            }
        }
        l(this.p, z3, true);
        if (arrayList.isEmpty()) {
            r5b r5bVar5 = this.n;
            if (r5bVar5 != null) {
                r5bVar5.setVisibility(0);
            }
            r5b r5bVar6 = this.o;
            if (r5bVar6 != null) {
                r5bVar6.setVisibility(4);
            }
            l(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().y().h(true);
            }
        }
    }

    public final void h(defpackage.rld r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i47.h(rld, java.lang.String, boolean, boolean):void");
    }

    public final void i(View view) {
        long j;
        if (view instanceof h47) {
            if (this.y) {
                pm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            a27 a27Var = new a27(this, (h47) view, (byte) 3);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            pm.i3(a27Var, j);
        }
    }

    public final void j(boolean z) {
        int i;
        rb9 rb9Var = this.p;
        if (rb9Var != null && (i = !((i47) this.f.d).B ? 1 : 0) >= 0 && i < rb9Var.getChildCount()) {
            this.p.getChildAt(i).setEnabled(z);
        }
    }

    public final void k(String str) {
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
            l(this.q, false, false);
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        xc xcVar = this.f;
        if (isEmpty) {
            xcVar.S(this.e);
            l(this.p, true, true);
            l(this.q, false, false);
            r5b r5bVar = this.o;
            if (r5bVar != null) {
                r5bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().y().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            xcVar.S(Collections.EMPTY_LIST);
            l(this.p, false, false);
            l(this.q, true, true);
            tq3 tq3Var = Utilities.g;
            k47 k47Var = new k47(this, (byte) 2);
            this.u = k47Var;
            tq3Var.c(k47Var, 300L);
        }
        if (str != null) {
            r5b r5bVar2 = this.n;
            if (r5bVar2 != null) {
                r5bVar2.setVisibility(4);
            }
            r5b r5bVar3 = this.o;
            if (r5bVar3 != null) {
                r5bVar3.setVisibility(4);
            }
        }
    }

    public i47(oz1 oz1Var, e eVar, jy0 jy0Var, long j) {
        this(eVar, (FrameLayout) jy0Var, j, false);
        this.E = (byte) 1;
        this.F = oz1Var;
    }

    public i47(wv0 wv0Var, wv0 wv0Var2, FrameLayout frameLayout, long j) {
        this((e) wv0Var2, frameLayout, j, true);
        this.E = (byte) 0;
        this.F = wv0Var;
    }
}
