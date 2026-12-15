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
public abstract class g77 implements t67 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final w67 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public tcb n;
    public tcb o;
    public ag9 p;
    public oo4 q;
    public TLRPC.TL_chatInviteImporter r;
    public f77 s;
    public String t;
    public x67 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final z67 f = new z67(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final x67 C = new x67(this, (byte) 0);
    public final br2 D = new br2(this, (byte) 25);

    public g77(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = bf2.U(currentAccount, j);
        this.l = z;
        this.i = w67.a(currentAccount);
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

    public final tcb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            tcb tcbVar = new tcb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = tcbVar;
            boolean z = this.a;
            if (z) {
                i = 2131747792;
            } else {
                i = 2131747841;
            }
            tcbVar.d.setText(fi6.M0(i, null));
            dd6 dd6Var = this.n.e;
            if (z) {
                i2 = 2131747791;
            } else {
                i2 = 2131747840;
            }
            dd6Var.setText(fi6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final oo4 b() {
        if (this.q == null) {
            e eVar = this.g;
            oo4 oo4Var = new oo4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = oo4Var;
            oo4Var.setAlpha(0.0f);
            if (this.B) {
                xyb.h(vxb.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(vxb.X5, vxb.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final tcb c() {
        if (this.o == null) {
            e eVar = this.g;
            tcb tcbVar = new tcb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = tcbVar;
            if (this.B) {
                xyb.h(vxb.X5, eVar.getResourceProvider(), tcbVar);
            }
            this.o.d.setText(fi6.M0(2131747813, null));
            this.o.e.setText(fi6.M0(2131745447, null));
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
        tL_messages_hideChatJoinRequest.peer = ij7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = ij7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new qi2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        bm.f3(new vkc((byte) 27, this, z));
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
            tcb tcbVar = this.n;
            if (tcbVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                tcbVar.setVisibility(i2);
            }
            tcb tcbVar2 = this.o;
            if (tcbVar2 != null) {
                tcbVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            tcb tcbVar3 = this.n;
            if (tcbVar3 != null) {
                tcbVar3.setVisibility(4);
            }
            tcb tcbVar4 = this.o;
            if (tcbVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                tcbVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            tcb tcbVar5 = this.n;
            if (tcbVar5 != null) {
                tcbVar5.setVisibility(0);
            }
            tcb tcbVar6 = this.o;
            if (tcbVar6 != null) {
                tcbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().x().h(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g77.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof u67) {
            if (this.y) {
                bm.w1(this.g.getParentActivity().getCurrentFocus());
            }
            lo6 lo6Var = new lo6(this, (u67) view, (byte) 20);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            bm.g3(lo6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        ag9 ag9Var = this.p;
        if (ag9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < ag9Var.getChildCount()) {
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
        z67 z67Var = this.f;
        if (isEmpty) {
            z67Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            tcb tcbVar = this.o;
            if (tcbVar != null) {
                tcbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().x().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            z67Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            qr3 qr3Var = Utilities.g;
            x67 x67Var = new x67(this, (byte) 2);
            this.u = x67Var;
            qr3Var.c(x67Var, 300L);
        }
        if (str != null) {
            tcb tcbVar2 = this.n;
            if (tcbVar2 != null) {
                tcbVar2.setVisibility(4);
            }
            tcb tcbVar3 = this.o;
            if (tcbVar3 != null) {
                tcbVar3.setVisibility(4);
            }
        }
    }
}
