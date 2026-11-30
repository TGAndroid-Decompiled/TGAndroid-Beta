package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class k37 implements x27 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final a37 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public u6b n;
    public u6b o;
    public ra9 p;
    public ul4 q;
    public TLRPC.TL_chatInviteImporter r;
    public j37 s;
    public String t;
    public b37 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final d37 f = new d37(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final b37 C = new b37(this, (byte) 0);
    public final dp2 D = new dp2(this, (byte) 23);

    public k37(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = gd2.U(currentAccount, j);
        this.l = z;
        this.i = a37.a(currentAccount);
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

    public final u6b a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            u6b u6bVar = new u6b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = u6bVar;
            boolean z = this.a;
            if (z) {
                i = 2131747869;
            } else {
                i = 2131747918;
            }
            u6bVar.d.setText(xd6.M0(i, null));
            v86 v86Var = this.n.e;
            if (z) {
                i2 = 2131747868;
            } else {
                i2 = 2131747917;
            }
            v86Var.setText(xd6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final ul4 b() {
        if (this.q == null) {
            e eVar = this.g;
            ul4 ul4Var = new ul4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = ul4Var;
            ul4Var.setAlpha(0.0f);
            if (this.B) {
                vsb.h(xrb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(xrb.d6, xrb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final u6b c() {
        if (this.o == null) {
            e eVar = this.g;
            u6b u6bVar = new u6b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = u6bVar;
            if (this.B) {
                vsb.h(xrb.d6, eVar.getResourceProvider(), u6bVar);
            }
            this.o.d.setText(xd6.M0(2131747890, null));
            this.o.e.setText(xd6.M0(2131745527, null));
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
        TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = new TLRPC.TL_messages_hideChatJoinRequest();
        tL_messages_hideChatJoinRequest.approved = z;
        int i = this.k;
        tL_messages_hideChatJoinRequest.peer = ef7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = ef7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new qg2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) this.i.a.get(this.j);
            if (tL_messages_chatInviteImporters != null) {
                this.z = true;
                g(tL_messages_chatInviteImporters, null, true, true);
                z = false;
            }
        }
        hl.d3(new vec((byte) 27, this, z));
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
            u6b u6bVar = this.n;
            if (u6bVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                u6bVar.setVisibility(i2);
            }
            u6b u6bVar2 = this.o;
            if (u6bVar2 != null) {
                u6bVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            u6b u6bVar3 = this.n;
            if (u6bVar3 != null) {
                u6bVar3.setVisibility(4);
            }
            u6b u6bVar4 = this.o;
            if (u6bVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                u6bVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            u6b u6bVar5 = this.n;
            if (u6bVar5 != null) {
                u6bVar5.setVisibility(0);
            }
            u6b u6bVar6 = this.o;
            if (u6bVar6 != null) {
                u6bVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().t().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k37.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof y27) {
            if (this.y) {
                hl.u1(this.g.getParentActivity().getCurrentFocus());
            }
            vp6 vp6Var = new vp6(this, (y27) view, (byte) 17);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            hl.e3(vp6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        ra9 ra9Var = this.p;
        if (ra9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < ra9Var.getChildCount()) {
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
        d37 d37Var = this.f;
        if (isEmpty) {
            d37Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            u6b u6bVar = this.o;
            if (u6bVar != null) {
                u6bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                r7 j = this.g.getActionBar().t().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            d37Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            gp3 gp3Var = Utilities.g;
            b37 b37Var = new b37(this, (byte) 2);
            this.u = b37Var;
            gp3Var.d(b37Var, 300L);
        }
        if (str != null) {
            u6b u6bVar2 = this.n;
            if (u6bVar2 != null) {
                u6bVar2.setVisibility(4);
            }
            u6b u6bVar3 = this.o;
            if (u6bVar3 != null) {
                u6bVar3.setVisibility(4);
            }
        }
    }
}
