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
public abstract class c37 implements p27 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final s27 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public v5b n;
    public v5b o;
    public u99 p;
    public xl4 q;
    public TLRPC.TL_chatInviteImporter r;
    public b37 s;
    public String t;
    public t27 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final v27 f = new v27(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final t27 C = new t27(this, (byte) 0);
    public final wp2 D = new wp2(this, (byte) 24);

    public c37(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = de2.U(currentAccount, j);
        this.l = z;
        this.i = s27.a(currentAccount);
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

    public final v5b a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            v5b v5bVar = new v5b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = v5bVar;
            boolean z = this.a;
            if (z) {
                i = 2131747845;
            } else {
                i = 2131747894;
            }
            v5bVar.d.setText(nd6.M0(i, null));
            n86 n86Var = this.n.e;
            if (z) {
                i2 = 2131747844;
            } else {
                i2 = 2131747893;
            }
            n86Var.setText(nd6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final xl4 b() {
        if (this.q == null) {
            e eVar = this.g;
            xl4 xl4Var = new xl4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = xl4Var;
            xl4Var.setAlpha(0.0f);
            if (this.B) {
                asb.h(brb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(brb.d6, brb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final v5b c() {
        if (this.o == null) {
            e eVar = this.g;
            v5b v5bVar = new v5b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = v5bVar;
            if (this.B) {
                asb.h(brb.d6, eVar.getResourceProvider(), v5bVar);
            }
            this.o.d.setText(nd6.M0(2131747866, null));
            this.o.e.setText(nd6.M0(2131745503, null));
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
        tL_messages_hideChatJoinRequest.peer = ye7.t1(i).k1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = ye7.t1(i).r1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new mh2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        hm.c3(new zdc((byte) 27, this, z));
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
            v5b v5bVar = this.n;
            if (v5bVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                v5bVar.setVisibility(i2);
            }
            v5b v5bVar2 = this.o;
            if (v5bVar2 != null) {
                v5bVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            v5b v5bVar3 = this.n;
            if (v5bVar3 != null) {
                v5bVar3.setVisibility(4);
            }
            v5b v5bVar4 = this.o;
            if (v5bVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                v5bVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            v5b v5bVar5 = this.n;
            if (v5bVar5 != null) {
                v5bVar5.setVisibility(0);
            }
            v5b v5bVar6 = this.o;
            if (v5bVar6 != null) {
                v5bVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().u().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c37.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof q27) {
            if (this.y) {
                hm.t1(this.g.getParentActivity().getCurrentFocus());
            }
            mp6 mp6Var = new mp6(this, (q27) view, (byte) 17);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            hm.d3(mp6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        u99 u99Var = this.p;
        if (u99Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < u99Var.getChildCount()) {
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
        v27 v27Var = this.f;
        if (isEmpty) {
            v27Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            v5b v5bVar = this.o;
            if (v5bVar != null) {
                v5bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                r7 j = this.g.getActionBar().u().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            v27Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            aq3 aq3Var = Utilities.g;
            t27 t27Var = new t27(this, (byte) 2);
            this.u = t27Var;
            aq3Var.d(t27Var, 300L);
        }
        if (str != null) {
            v5b v5bVar2 = this.n;
            if (v5bVar2 != null) {
                v5bVar2.setVisibility(4);
            }
            v5b v5bVar3 = this.o;
            if (v5bVar3 != null) {
                v5bVar3.setVisibility(4);
            }
        }
    }
}
