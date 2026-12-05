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
public abstract class n57 implements a57 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final d57 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public gab n;
    public gab o;
    public td9 p;
    public vn4 q;
    public TLRPC.TL_chatInviteImporter r;
    public m57 s;
    public String t;
    public e57 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final g57 f = new g57(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final e57 C = new e57(this, (byte) 0);
    public final hq2 D = new hq2(this, (byte) 24);

    public n57(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = ne2.U(currentAccount, j);
        this.l = z;
        this.i = d57.a(currentAccount);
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

    public final gab a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            gab gabVar = new gab(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = gabVar;
            boolean z = this.a;
            if (z) {
                i = 2131747824;
            } else {
                i = 2131747873;
            }
            gabVar.d.setText(ag6.M0(i, null));
            ya6 ya6Var = this.n.e;
            if (z) {
                i2 = 2131747823;
            } else {
                i2 = 2131747872;
            }
            ya6Var.setText(ag6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final vn4 b() {
        if (this.q == null) {
            e eVar = this.g;
            vn4 vn4Var = new vn4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = vn4Var;
            vn4Var.setAlpha(0.0f);
            if (this.B) {
                jwb.h(lvb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(lvb.d6, lvb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final gab c() {
        if (this.o == null) {
            e eVar = this.g;
            gab gabVar = new gab(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = gabVar;
            if (this.B) {
                jwb.h(lvb.d6, eVar.getResourceProvider(), gabVar);
            }
            this.o.d.setText(ag6.M0(2131747845, null));
            this.o.e.setText(ag6.M0(2131745479, null));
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
        tL_messages_hideChatJoinRequest.peer = kh7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = kh7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new wh2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        pl.e3(new mic((byte) 27, this, z));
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
            gab gabVar = this.n;
            if (gabVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                gabVar.setVisibility(i2);
            }
            gab gabVar2 = this.o;
            if (gabVar2 != null) {
                gabVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            gab gabVar3 = this.n;
            if (gabVar3 != null) {
                gabVar3.setVisibility(4);
            }
            gab gabVar4 = this.o;
            if (gabVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                gabVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            gab gabVar5 = this.n;
            if (gabVar5 != null) {
                gabVar5.setVisibility(0);
            }
            gab gabVar6 = this.o;
            if (gabVar6 != null) {
                gabVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().w().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n57.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof b57) {
            if (this.y) {
                pl.v1(this.g.getParentActivity().getCurrentFocus());
            }
            kq6 kq6Var = new kq6(this, (b57) view, (byte) 18);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            pl.f3(kq6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        td9 td9Var = this.p;
        if (td9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < td9Var.getChildCount()) {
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
        g57 g57Var = this.f;
        if (isEmpty) {
            g57Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            gab gabVar = this.o;
            if (gabVar != null) {
                gabVar.setVisibility(4);
            }
            if (str == null && this.l) {
                s7 j = this.g.getActionBar().w().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            g57Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            vq3 vq3Var = Utilities.g;
            e57 e57Var = new e57(this, (byte) 2);
            this.u = e57Var;
            vq3Var.c(e57Var, 300L);
        }
        if (str != null) {
            gab gabVar2 = this.n;
            if (gabVar2 != null) {
                gabVar2.setVisibility(4);
            }
            gab gabVar3 = this.o;
            if (gabVar3 != null) {
                gabVar3.setVisibility(4);
            }
        }
    }
}
