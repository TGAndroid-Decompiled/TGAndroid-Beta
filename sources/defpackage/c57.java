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
public abstract class c57 implements p47 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final s47 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public t8b n;
    public t8b o;
    public mc9 p;
    public ln4 q;
    public TLRPC.TL_chatInviteImporter r;
    public b57 s;
    public String t;
    public t47 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final v47 f = new v47(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final t47 C = new t47(this, (byte) 0);
    public final gq2 D = new gq2(this, (byte) 24);

    public c57(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = ne2.U(currentAccount, j);
        this.l = z;
        this.i = s47.a(currentAccount);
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

    public final t8b a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            t8b t8bVar = new t8b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = t8bVar;
            boolean z = this.a;
            if (z) {
                i = 2131747864;
            } else {
                i = 2131747913;
            }
            t8bVar.d.setText(pf6.M0(i, null));
            na6 na6Var = this.n.e;
            if (z) {
                i2 = 2131747863;
            } else {
                i2 = 2131747912;
            }
            na6Var.setText(pf6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final ln4 b() {
        if (this.q == null) {
            e eVar = this.g;
            ln4 ln4Var = new ln4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = ln4Var;
            ln4Var.setAlpha(0.0f);
            if (this.B) {
                vub.h(xtb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(xtb.d6, xtb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final t8b c() {
        if (this.o == null) {
            e eVar = this.g;
            t8b t8bVar = new t8b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = t8bVar;
            if (this.B) {
                vub.h(xtb.d6, eVar.getResourceProvider(), t8bVar);
            }
            this.o.d.setText(pf6.M0(2131747885, null));
            this.o.e.setText(pf6.M0(2131745522, null));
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
        tL_messages_hideChatJoinRequest.peer = zg7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = zg7.s1(i).q1(user);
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
        ol.d3(new xgc((byte) 27, this, z));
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
            t8b t8bVar = this.n;
            if (t8bVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                t8bVar.setVisibility(i2);
            }
            t8b t8bVar2 = this.o;
            if (t8bVar2 != null) {
                t8bVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            t8b t8bVar3 = this.n;
            if (t8bVar3 != null) {
                t8bVar3.setVisibility(4);
            }
            t8b t8bVar4 = this.o;
            if (t8bVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                t8bVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            t8b t8bVar5 = this.n;
            if (t8bVar5 != null) {
                t8bVar5.setVisibility(0);
            }
            t8b t8bVar6 = this.o;
            if (t8bVar6 != null) {
                t8bVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().w().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c57.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof q47) {
            if (this.y) {
                ol.u1(this.g.getParentActivity().getCurrentFocus());
            }
            mr6 mr6Var = new mr6(this, (q47) view, (byte) 16);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            ol.e3(mr6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        mc9 mc9Var = this.p;
        if (mc9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < mc9Var.getChildCount()) {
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
        v47 v47Var = this.f;
        if (isEmpty) {
            v47Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            t8b t8bVar = this.o;
            if (t8bVar != null) {
                t8bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                r7 j = this.g.getActionBar().w().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            v47Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            uq3 uq3Var = Utilities.g;
            t47 t47Var = new t47(this, (byte) 2);
            this.u = t47Var;
            uq3Var.d(t47Var, 300L);
        }
        if (str != null) {
            t8b t8bVar2 = this.n;
            if (t8bVar2 != null) {
                t8bVar2.setVisibility(4);
            }
            t8b t8bVar3 = this.o;
            if (t8bVar3 != null) {
                t8bVar3.setVisibility(4);
            }
        }
    }
}
