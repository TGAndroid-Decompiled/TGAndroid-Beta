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
public abstract class l67 implements y57 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final b67 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public gbb n;
    public gbb o;
    public ye9 p;
    public ao4 q;
    public TLRPC.TL_chatInviteImporter r;
    public k67 s;
    public String t;
    public c67 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final e67 f = new e67(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final c67 C = new c67(this, (byte) 0);
    public final pq2 D = new pq2(this, (byte) 25);

    public l67(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = ve2.U(currentAccount, j);
        this.l = z;
        this.i = b67.a(currentAccount);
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

    public final gbb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            gbb gbbVar = new gbb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = gbbVar;
            boolean z = this.a;
            if (z) {
                i = 2131747808;
            } else {
                i = 2131747857;
            }
            gbbVar.d.setText(jh6.M0(i, null));
            hc6 hc6Var = this.n.e;
            if (z) {
                i2 = 2131747807;
            } else {
                i2 = 2131747856;
            }
            hc6Var.setText(jh6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final ao4 b() {
        if (this.q == null) {
            e eVar = this.g;
            ao4 ao4Var = new ao4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = ao4Var;
            ao4Var.setAlpha(0.0f);
            if (this.B) {
                hxb.h(jwb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(jwb.d6, jwb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final gbb c() {
        if (this.o == null) {
            e eVar = this.g;
            gbb gbbVar = new gbb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = gbbVar;
            if (this.B) {
                hxb.h(jwb.d6, eVar.getResourceProvider(), gbbVar);
            }
            this.o.d.setText(jh6.M0(2131747829, null));
            this.o.e.setText(jh6.M0(2131745463, null));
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
        tL_messages_hideChatJoinRequest.peer = li7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = li7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new ei2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        am.f3(new cjc((byte) 27, this, z));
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
            gbb gbbVar = this.n;
            if (gbbVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                gbbVar.setVisibility(i2);
            }
            gbb gbbVar2 = this.o;
            if (gbbVar2 != null) {
                gbbVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            gbb gbbVar3 = this.n;
            if (gbbVar3 != null) {
                gbbVar3.setVisibility(4);
            }
            gbb gbbVar4 = this.o;
            if (gbbVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                gbbVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            gbb gbbVar5 = this.n;
            if (gbbVar5 != null) {
                gbbVar5.setVisibility(0);
            }
            gbb gbbVar6 = this.o;
            if (gbbVar6 != null) {
                gbbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().x().h(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l67.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof z57) {
            if (this.y) {
                am.w1(this.g.getParentActivity().getCurrentFocus());
            }
            jn6 jn6Var = new jn6(this, (z57) view, (byte) 21);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            am.g3(jn6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        ye9 ye9Var = this.p;
        if (ye9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < ye9Var.getChildCount()) {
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
        e67 e67Var = this.f;
        if (isEmpty) {
            e67Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            gbb gbbVar = this.o;
            if (gbbVar != null) {
                gbbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().x().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            e67Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            cr3 cr3Var = Utilities.g;
            c67 c67Var = new c67(this, (byte) 2);
            this.u = c67Var;
            cr3Var.c(c67Var, 300L);
        }
        if (str != null) {
            gbb gbbVar2 = this.n;
            if (gbbVar2 != null) {
                gbbVar2.setVisibility(4);
            }
            gbb gbbVar3 = this.o;
            if (gbbVar3 != null) {
                gbbVar3.setVisibility(4);
            }
        }
    }
}
