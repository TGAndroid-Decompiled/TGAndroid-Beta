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
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.ui.ActionBar.e;
public abstract class p87 implements c87 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final f87 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public teb n;
    public teb o;
    public bi9 p;
    public po4 q;
    public TLRPC.TL_chatInviteImporter r;
    public o87 s;
    public String t;
    public g87 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final i87 f = new i87(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final g87 C = new g87(this, (byte) 0);
    public final zq2 D = new zq2(this, (byte) 25);

    public p87(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = bf2.U(currentAccount, j);
        this.l = z;
        this.i = f87.a(currentAccount);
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

    public final teb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            teb tebVar = new teb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = tebVar;
            boolean z = this.a;
            if (z) {
                i = 2131747743;
            } else {
                i = 2131747792;
            }
            tebVar.d.setText(wi6.M0(i, null));
            ud6 ud6Var = this.n.e;
            if (z) {
                i2 = 2131747742;
            } else {
                i2 = 2131747791;
            }
            ud6Var.setText(wi6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final po4 b() {
        if (this.q == null) {
            e eVar = this.g;
            po4 po4Var = new po4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = po4Var;
            po4Var.setAlpha(0.0f);
            if (this.B) {
                r1c.h(p0c.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(p0c.X5, p0c.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final teb c() {
        if (this.o == null) {
            e eVar = this.g;
            teb tebVar = new teb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = tebVar;
            if (this.B) {
                r1c.h(p0c.X5, eVar.getResourceProvider(), tebVar);
            }
            this.o.d.setText(wi6.M0(2131747764, null));
            this.o.e.setText(wi6.M0(2131745397, null));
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
        TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = new TLMethod_messages_hideChatJoinRequest();
        tLMethod_messages_hideChatJoinRequest.approved = z;
        int i = this.k;
        tLMethod_messages_hideChatJoinRequest.peer = pk7.u1(i).l1(-this.j);
        tLMethod_messages_hideChatJoinRequest.user_id = pk7.u1(i).s1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_hideChatJoinRequest, new qi2(this, tL_chatInviteImporter, z, user, tLMethod_messages_hideChatJoinRequest));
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
        bm.g3(new ync((byte) 27, this, z));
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
            teb tebVar = this.n;
            if (tebVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                tebVar.setVisibility(i2);
            }
            teb tebVar2 = this.o;
            if (tebVar2 != null) {
                tebVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            teb tebVar3 = this.n;
            if (tebVar3 != null) {
                tebVar3.setVisibility(4);
            }
            teb tebVar4 = this.o;
            if (tebVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                tebVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            teb tebVar5 = this.n;
            if (tebVar5 != null) {
                tebVar5.setVisibility(0);
            }
            teb tebVar6 = this.o;
            if (tebVar6 != null) {
                tebVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().w().h(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p87.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof d87) {
            if (this.y) {
                bm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            xo6 xo6Var = new xo6(this, (d87) view, (byte) 22);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            bm.h3(xo6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        bi9 bi9Var = this.p;
        if (bi9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < bi9Var.getChildCount()) {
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
        i87 i87Var = this.f;
        if (isEmpty) {
            i87Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            teb tebVar = this.o;
            if (tebVar != null) {
                tebVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().w().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            i87Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            wr3 wr3Var = Utilities.g;
            g87 g87Var = new g87(this, (byte) 2);
            this.u = g87Var;
            wr3Var.c(g87Var, 300L);
        }
        if (str != null) {
            teb tebVar2 = this.n;
            if (tebVar2 != null) {
                tebVar2.setVisibility(4);
            }
            teb tebVar3 = this.o;
            if (tebVar3 != null) {
                tebVar3.setVisibility(4);
            }
        }
    }
}
