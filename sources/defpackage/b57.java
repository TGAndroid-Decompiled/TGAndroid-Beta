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
public abstract class b57 implements o47 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final r47 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public s8b n;
    public s8b o;
    public lc9 p;
    public kn4 q;
    public TLRPC.TL_chatInviteImporter r;
    public a57 s;
    public String t;
    public s47 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final u47 f = new u47(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final s47 C = new s47(this, (byte) 0);
    public final gq2 D = new gq2(this, (byte) 24);

    public b57(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = ne2.U(currentAccount, j);
        this.l = z;
        this.i = r47.a(currentAccount);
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

    public final s8b a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            s8b s8bVar = new s8b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = s8bVar;
            boolean z = this.a;
            if (z) {
                i = 2131747864;
            } else {
                i = 2131747913;
            }
            s8bVar.d.setText(of6.M0(i, null));
            ma6 ma6Var = this.n.e;
            if (z) {
                i2 = 2131747863;
            } else {
                i2 = 2131747912;
            }
            ma6Var.setText(of6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final kn4 b() {
        if (this.q == null) {
            e eVar = this.g;
            kn4 kn4Var = new kn4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = kn4Var;
            kn4Var.setAlpha(0.0f);
            if (this.B) {
                uub.h(wtb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(wtb.d6, wtb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final s8b c() {
        if (this.o == null) {
            e eVar = this.g;
            s8b s8bVar = new s8b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = s8bVar;
            if (this.B) {
                uub.h(wtb.d6, eVar.getResourceProvider(), s8bVar);
            }
            this.o.d.setText(of6.M0(2131747885, null));
            this.o.e.setText(of6.M0(2131745522, null));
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
        tL_messages_hideChatJoinRequest.peer = yg7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = yg7.s1(i).q1(user);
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
        ol.d3(new wgc((byte) 27, this, z));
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
            s8b s8bVar = this.n;
            if (s8bVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                s8bVar.setVisibility(i2);
            }
            s8b s8bVar2 = this.o;
            if (s8bVar2 != null) {
                s8bVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            s8b s8bVar3 = this.n;
            if (s8bVar3 != null) {
                s8bVar3.setVisibility(4);
            }
            s8b s8bVar4 = this.o;
            if (s8bVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                s8bVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            s8b s8bVar5 = this.n;
            if (s8bVar5 != null) {
                s8bVar5.setVisibility(0);
            }
            s8b s8bVar6 = this.o;
            if (s8bVar6 != null) {
                s8bVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().w().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b57.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof p47) {
            if (this.y) {
                ol.u1(this.g.getParentActivity().getCurrentFocus());
            }
            lr6 lr6Var = new lr6(this, (p47) view, (byte) 16);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            ol.e3(lr6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        lc9 lc9Var = this.p;
        if (lc9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < lc9Var.getChildCount()) {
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
        u47 u47Var = this.f;
        if (isEmpty) {
            u47Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            s8b s8bVar = this.o;
            if (s8bVar != null) {
                s8bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                r7 j = this.g.getActionBar().w().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            u47Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            uq3 uq3Var = Utilities.g;
            s47 s47Var = new s47(this, (byte) 2);
            this.u = s47Var;
            uq3Var.d(s47Var, 300L);
        }
        if (str != null) {
            s8b s8bVar2 = this.n;
            if (s8bVar2 != null) {
                s8bVar2.setVisibility(4);
            }
            s8b s8bVar3 = this.o;
            if (s8bVar3 != null) {
                s8bVar3.setVisibility(4);
            }
        }
    }
}
