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
    public xcb n;
    public xcb o;
    public eg9 p;
    public ro4 q;
    public TLRPC.TL_chatInviteImporter r;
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
    public final d77 f = new d77(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final b77 C = new b77(this, (byte) 0);
    public final br2 D = new br2(this, (byte) 25);

    public k77(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = bf2.U(currentAccount, j);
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

    public final xcb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            xcb xcbVar = new xcb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = xcbVar;
            boolean z = this.a;
            if (z) {
                i = 2131747792;
            } else {
                i = 2131747841;
            }
            xcbVar.d.setText(ii6.M0(i, null));
            gd6 gd6Var = this.n.e;
            if (z) {
                i2 = 2131747791;
            } else {
                i2 = 2131747840;
            }
            gd6Var.setText(ii6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final ro4 b() {
        if (this.q == null) {
            e eVar = this.g;
            ro4 ro4Var = new ro4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = ro4Var;
            ro4Var.setAlpha(0.0f);
            if (this.B) {
                gzb.h(eyb.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(eyb.X5, eyb.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final xcb c() {
        if (this.o == null) {
            e eVar = this.g;
            xcb xcbVar = new xcb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = xcbVar;
            if (this.B) {
                gzb.h(eyb.X5, eVar.getResourceProvider(), xcbVar);
            }
            this.o.d.setText(ii6.M0(2131747813, null));
            this.o.e.setText(ii6.M0(2131745447, null));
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
        tL_messages_hideChatJoinRequest.peer = mj7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = mj7.s1(i).q1(user);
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
        bm.f3(new elc((byte) 27, this, z));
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
            xcb xcbVar = this.n;
            if (xcbVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                xcbVar.setVisibility(i2);
            }
            xcb xcbVar2 = this.o;
            if (xcbVar2 != null) {
                xcbVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            xcb xcbVar3 = this.n;
            if (xcbVar3 != null) {
                xcbVar3.setVisibility(4);
            }
            xcb xcbVar4 = this.o;
            if (xcbVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                xcbVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            xcb xcbVar5 = this.n;
            if (xcbVar5 != null) {
                xcbVar5.setVisibility(0);
            }
            xcb xcbVar6 = this.o;
            if (xcbVar6 != null) {
                xcbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().x().h(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k77.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof y67) {
            if (this.y) {
                bm.w1(this.g.getParentActivity().getCurrentFocus());
            }
            oo6 oo6Var = new oo6(this, (y67) view, (byte) 20);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            bm.g3(oo6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        eg9 eg9Var = this.p;
        if (eg9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < eg9Var.getChildCount()) {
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
        d77 d77Var = this.f;
        if (isEmpty) {
            d77Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            xcb xcbVar = this.o;
            if (xcbVar != null) {
                xcbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().x().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            d77Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            tr3 tr3Var = Utilities.g;
            b77 b77Var = new b77(this, (byte) 2);
            this.u = b77Var;
            tr3Var.c(b77Var, 300L);
        }
        if (str != null) {
            xcb xcbVar2 = this.n;
            if (xcbVar2 != null) {
                xcbVar2.setVisibility(4);
            }
            xcb xcbVar3 = this.o;
            if (xcbVar3 != null) {
                xcbVar3.setVisibility(4);
            }
        }
    }
}
