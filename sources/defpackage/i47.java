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
public abstract class i47 implements v37 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final y37 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public a8b n;
    public a8b o;
    public ub9 p;
    public rm4 q;
    public TLRPC.TL_chatInviteImporter r;
    public h47 s;
    public String t;
    public z37 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final b47 f = new b47(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final z37 C = new z37(this, (byte) 0);
    public final tp2 D = new tp2(this, (byte) 24);

    public i47(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = ae2.U(currentAccount, j);
        this.l = z;
        this.i = y37.a(currentAccount);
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

    public final a8b a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            a8b a8bVar = new a8b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = a8bVar;
            boolean z = this.a;
            if (z) {
                i = 2131747867;
            } else {
                i = 2131747916;
            }
            a8bVar.d.setText(ue6.M0(i, null));
            t96 t96Var = this.n.e;
            if (z) {
                i2 = 2131747866;
            } else {
                i2 = 2131747915;
            }
            t96Var.setText(ue6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final rm4 b() {
        if (this.q == null) {
            e eVar = this.g;
            rm4 rm4Var = new rm4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = rm4Var;
            rm4Var.setAlpha(0.0f);
            if (this.B) {
                cub.h(etb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(etb.d6, etb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final a8b c() {
        if (this.o == null) {
            e eVar = this.g;
            a8b a8bVar = new a8b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = a8bVar;
            if (this.B) {
                cub.h(etb.d6, eVar.getResourceProvider(), a8bVar);
            }
            this.o.d.setText(ue6.M0(2131747888, null));
            this.o.e.setText(ue6.M0(2131745525, null));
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
        tL_messages_hideChatJoinRequest.peer = fg7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = fg7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new jh2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        gl.d3(new cgc((byte) 27, this, z));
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
            a8b a8bVar = this.n;
            if (a8bVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                a8bVar.setVisibility(i2);
            }
            a8b a8bVar2 = this.o;
            if (a8bVar2 != null) {
                a8bVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            a8b a8bVar3 = this.n;
            if (a8bVar3 != null) {
                a8bVar3.setVisibility(4);
            }
            a8b a8bVar4 = this.o;
            if (a8bVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                a8bVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            a8b a8bVar5 = this.n;
            if (a8bVar5 != null) {
                a8bVar5.setVisibility(0);
            }
            a8b a8bVar6 = this.o;
            if (a8bVar6 != null) {
                a8bVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().x().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i47.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof w37) {
            if (this.y) {
                gl.u1(this.g.getParentActivity().getCurrentFocus());
            }
            sq6 sq6Var = new sq6(this, (w37) view, (byte) 16);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            gl.e3(sq6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        ub9 ub9Var = this.p;
        if (ub9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < ub9Var.getChildCount()) {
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
        b47 b47Var = this.f;
        if (isEmpty) {
            b47Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            a8b a8bVar = this.o;
            if (a8bVar != null) {
                a8bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                r7 j = this.g.getActionBar().x().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            b47Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            zp3 zp3Var = Utilities.g;
            z37 z37Var = new z37(this, (byte) 2);
            this.u = z37Var;
            zp3Var.d(z37Var, 300L);
        }
        if (str != null) {
            a8b a8bVar2 = this.n;
            if (a8bVar2 != null) {
                a8bVar2.setVisibility(4);
            }
            a8b a8bVar3 = this.o;
            if (a8bVar3 != null) {
                a8bVar3.setVisibility(4);
            }
        }
    }
}
