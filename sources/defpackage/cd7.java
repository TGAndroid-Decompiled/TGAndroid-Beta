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
public abstract class cd7 implements pc7 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final sc7 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public rkb n;
    public rkb o;
    public bn9 p;
    public js4 q;
    public TLRPC.TL_chatInviteImporter r;
    public bd7 s;
    public String t;
    public tc7 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final vc7 f = new vc7(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final tc7 C = new tc7(this, (byte) 0);
    public final gs2 D = new gs2(this, (byte) 25);

    public cd7(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = dg2.U(currentAccount, j);
        this.l = z;
        this.i = sc7.a(currentAccount);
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

    public final rkb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            rkb rkbVar = new rkb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = rkbVar;
            boolean z = this.a;
            if (z) {
                i = 2131747756;
            } else {
                i = 2131747805;
            }
            rkbVar.d.setText(on6.M0(i, null));
            mi6 mi6Var = this.n.e;
            if (z) {
                i2 = 2131747755;
            } else {
                i2 = 2131747804;
            }
            mi6Var.setText(on6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final js4 b() {
        if (this.q == null) {
            e eVar = this.g;
            js4 js4Var = new js4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = js4Var;
            js4Var.setAlpha(0.0f);
            if (this.B) {
                m7c.h(j6c.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(j6c.X5, j6c.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final rkb c() {
        if (this.o == null) {
            e eVar = this.g;
            rkb rkbVar = new rkb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = rkbVar;
            if (this.B) {
                m7c.h(j6c.X5, eVar.getResourceProvider(), rkbVar);
            }
            this.o.d.setText(on6.M0(2131747777, null));
            this.o.e.setText(on6.M0(2131745411, null));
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
        tL_messages_hideChatJoinRequest.peer = ep7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = ep7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new tj2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        cm.f3(new ytc((byte) 27, this, z));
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
            rkb rkbVar = this.n;
            if (rkbVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                rkbVar.setVisibility(i2);
            }
            rkb rkbVar2 = this.o;
            if (rkbVar2 != null) {
                rkbVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            rkb rkbVar3 = this.n;
            if (rkbVar3 != null) {
                rkbVar3.setVisibility(4);
            }
            rkb rkbVar4 = this.o;
            if (rkbVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                rkbVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            rkb rkbVar5 = this.n;
            if (rkbVar5 != null) {
                rkbVar5.setVisibility(0);
            }
            rkb rkbVar6 = this.o;
            if (rkbVar6 != null) {
                rkbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().w().h(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd7.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof qc7) {
            if (this.y) {
                cm.w1(this.g.getParentActivity().getCurrentFocus());
            }
            ps6 ps6Var = new ps6(this, (qc7) view, (byte) 29);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            cm.g3(ps6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        bn9 bn9Var = this.p;
        if (bn9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < bn9Var.getChildCount()) {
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
        vc7 vc7Var = this.f;
        if (isEmpty) {
            vc7Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            rkb rkbVar = this.o;
            if (rkbVar != null) {
                rkbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().w().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            vc7Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            iu3 iu3Var = Utilities.g;
            tc7 tc7Var = new tc7(this, (byte) 2);
            this.u = tc7Var;
            iu3Var.c(tc7Var, 300L);
        }
        if (str != null) {
            rkb rkbVar2 = this.n;
            if (rkbVar2 != null) {
                rkbVar2.setVisibility(4);
            }
            rkb rkbVar3 = this.o;
            if (rkbVar3 != null) {
                rkbVar3.setVisibility(4);
            }
        }
    }
}
