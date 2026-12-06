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
public abstract class t57 implements g57 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final j57 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public pab n;
    public pab o;
    public ce9 p;
    public wn4 q;
    public TLRPC.TL_chatInviteImporter r;
    public s57 s;
    public String t;
    public k57 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final m57 f = new m57(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final k57 C = new k57(this, (byte) 0);
    public final lq2 D = new lq2(this, (byte) 24);

    public t57(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = se2.U(currentAccount, j);
        this.l = z;
        this.i = j57.a(currentAccount);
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

    public final pab a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            pab pabVar = new pab(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = pabVar;
            boolean z = this.a;
            if (z) {
                i = 2131747825;
            } else {
                i = 2131747874;
            }
            pabVar.d.setText(fg6.M0(i, null));
            db6 db6Var = this.n.e;
            if (z) {
                i2 = 2131747824;
            } else {
                i2 = 2131747873;
            }
            db6Var.setText(fg6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final wn4 b() {
        if (this.q == null) {
            e eVar = this.g;
            wn4 wn4Var = new wn4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = wn4Var;
            wn4Var.setAlpha(0.0f);
            if (this.B) {
                qwb.h(svb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(svb.d6, svb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final pab c() {
        if (this.o == null) {
            e eVar = this.g;
            pab pabVar = new pab(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = pabVar;
            if (this.B) {
                qwb.h(svb.d6, eVar.getResourceProvider(), pabVar);
            }
            this.o.d.setText(fg6.M0(2131747846, null));
            this.o.e.setText(fg6.M0(2131745480, null));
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
        tL_messages_hideChatJoinRequest.peer = qh7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = qh7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new bi2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        ul.e3(new tic((byte) 27, this, z));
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
            pab pabVar = this.n;
            if (pabVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                pabVar.setVisibility(i2);
            }
            pab pabVar2 = this.o;
            if (pabVar2 != null) {
                pabVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            pab pabVar3 = this.n;
            if (pabVar3 != null) {
                pabVar3.setVisibility(4);
            }
            pab pabVar4 = this.o;
            if (pabVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                pabVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            pab pabVar5 = this.n;
            if (pabVar5 != null) {
                pabVar5.setVisibility(0);
            }
            pab pabVar6 = this.o;
            if (pabVar6 != null) {
                pabVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().x().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t57.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof h57) {
            if (this.y) {
                ul.v1(this.g.getParentActivity().getCurrentFocus());
            }
            qq6 qq6Var = new qq6(this, (h57) view, (byte) 18);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            ul.f3(qq6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        ce9 ce9Var = this.p;
        if (ce9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < ce9Var.getChildCount()) {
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
        m57 m57Var = this.f;
        if (isEmpty) {
            m57Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            pab pabVar = this.o;
            if (pabVar != null) {
                pabVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 j = this.g.getActionBar().x().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            m57Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            ar3 ar3Var = Utilities.g;
            k57 k57Var = new k57(this, (byte) 2);
            this.u = k57Var;
            ar3Var.c(k57Var, 300L);
        }
        if (str != null) {
            pab pabVar2 = this.n;
            if (pabVar2 != null) {
                pabVar2.setVisibility(4);
            }
            pab pabVar3 = this.o;
            if (pabVar3 != null) {
                pabVar3.setVisibility(4);
            }
        }
    }
}
