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
public abstract class i27 implements v17 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final y17 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public o5b n;
    public o5b o;
    public l99 p;
    public pl4 q;
    public TLRPC.TL_chatInviteImporter r;
    public h27 s;
    public String t;
    public z17 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final b27 f = new b27(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final z17 C = new z17(this, (byte) 0);
    public final cp2 D = new cp2(this, (byte) 23);

    public i27(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = fd2.U(currentAccount, j);
        this.l = z;
        this.i = y17.a(currentAccount);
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

    public final o5b a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            o5b o5bVar = new o5b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = o5bVar;
            boolean z = this.a;
            if (z) {
                i = 2131747869;
            } else {
                i = 2131747918;
            }
            o5bVar.d.setText(sc6.M0(i, null));
            s76 s76Var = this.n.e;
            if (z) {
                i2 = 2131747868;
            } else {
                i2 = 2131747917;
            }
            s76Var.setText(sc6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final pl4 b() {
        if (this.q == null) {
            e eVar = this.g;
            pl4 pl4Var = new pl4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = pl4Var;
            pl4Var.setAlpha(0.0f);
            if (this.B) {
                nrb.h(pqb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(pqb.d6, pqb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final o5b c() {
        if (this.o == null) {
            e eVar = this.g;
            o5b o5bVar = new o5b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = o5bVar;
            if (this.B) {
                nrb.h(pqb.d6, eVar.getResourceProvider(), o5bVar);
            }
            this.o.d.setText(sc6.M0(2131747890, null));
            this.o.e.setText(sc6.M0(2131745527, null));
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
        tL_messages_hideChatJoinRequest.peer = ce7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = ce7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new pg2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        gl.d3(new odc((byte) 27, this, z));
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
            o5b o5bVar = this.n;
            if (o5bVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                o5bVar.setVisibility(i2);
            }
            o5b o5bVar2 = this.o;
            if (o5bVar2 != null) {
                o5bVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            o5b o5bVar3 = this.n;
            if (o5bVar3 != null) {
                o5bVar3.setVisibility(4);
            }
            o5b o5bVar4 = this.o;
            if (o5bVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                o5bVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            o5b o5bVar5 = this.n;
            if (o5bVar5 != null) {
                o5bVar5.setVisibility(0);
            }
            o5b o5bVar6 = this.o;
            if (o5bVar6 != null) {
                o5bVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().u().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i27.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof w17) {
            if (this.y) {
                gl.u1(this.g.getParentActivity().getCurrentFocus());
            }
            ro6 ro6Var = new ro6(this, (w17) view, (byte) 16);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            gl.e3(ro6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        l99 l99Var = this.p;
        if (l99Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < l99Var.getChildCount()) {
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
        b27 b27Var = this.f;
        if (isEmpty) {
            b27Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            o5b o5bVar = this.o;
            if (o5bVar != null) {
                o5bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                r7 j = this.g.getActionBar().u().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            b27Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            dp3 dp3Var = Utilities.g;
            z17 z17Var = new z17(this, (byte) 2);
            this.u = z17Var;
            dp3Var.d(z17Var, 300L);
        }
        if (str != null) {
            o5b o5bVar2 = this.n;
            if (o5bVar2 != null) {
                o5bVar2.setVisibility(4);
            }
            o5b o5bVar3 = this.o;
            if (o5bVar3 != null) {
                o5bVar3.setVisibility(4);
            }
        }
    }
}
