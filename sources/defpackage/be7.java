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
public abstract class be7 implements nd7 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final qd7 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public plb n;
    public plb o;
    public un9 p;
    public nt4 q;
    public TLRPC.TL_chatInviteImporter r;
    public ae7 s;
    public String t;
    public rd7 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final ud7 f = new ud7(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final rd7 C = new rd7(this, (byte) 0);
    public final zs2 D = new zs2(this, (byte) 26);

    public be7(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = fh2.U(currentAccount, j);
        this.l = z;
        this.i = qd7.a(currentAccount);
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

    public final plb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            plb plbVar = new plb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = plbVar;
            boolean z = this.a;
            if (z) {
                i = 2131747715;
            } else {
                i = 2131747764;
            }
            plbVar.d.setText(uo6.M0(i, null));
            tj6 tj6Var = this.n.e;
            if (z) {
                i2 = 2131747714;
            } else {
                i2 = 2131747763;
            }
            tj6Var.setText(uo6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final nt4 b() {
        if (this.q == null) {
            e eVar = this.g;
            nt4 nt4Var = new nt4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = nt4Var;
            nt4Var.setAlpha(0.0f);
            if (this.B) {
                f8c.h(d7c.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(d7c.X5, d7c.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final plb c() {
        if (this.o == null) {
            e eVar = this.g;
            plb plbVar = new plb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = plbVar;
            if (this.B) {
                f8c.h(d7c.X5, eVar.getResourceProvider(), plbVar);
            }
            this.o.d.setText(uo6.M0(2131747736, null));
            this.o.e.setText(uo6.M0(2131745369, null));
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
        tLMethod_messages_hideChatJoinRequest.peer = cq7.w1(i).n1(-this.j);
        tLMethod_messages_hideChatJoinRequest.user_id = cq7.w1(i).u1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_hideChatJoinRequest, new vk2(this, tL_chatInviteImporter, z, user, tLMethod_messages_hideChatJoinRequest));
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
        cn.g3(new xuc((byte) 27, this, z));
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
            plb plbVar = this.n;
            if (plbVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                plbVar.setVisibility(i2);
            }
            plb plbVar2 = this.o;
            if (plbVar2 != null) {
                plbVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            plb plbVar3 = this.n;
            if (plbVar3 != null) {
                plbVar3.setVisibility(4);
            }
            plb plbVar4 = this.o;
            if (plbVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                plbVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            plb plbVar5 = this.n;
            if (plbVar5 != null) {
                plbVar5.setVisibility(0);
            }
            plb plbVar6 = this.o;
            if (plbVar6 != null) {
                plbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().z().h(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.be7.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof od7) {
            if (this.y) {
                cn.x1(this.g.getParentActivity().getCurrentFocus());
            }
            td7 td7Var = new td7(this, (od7) view, (byte) 0);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            cn.h3(td7Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        un9 un9Var = this.p;
        if (un9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < un9Var.getChildCount()) {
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
        ud7 ud7Var = this.f;
        if (isEmpty) {
            ud7Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            plb plbVar = this.o;
            if (plbVar != null) {
                plbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().z().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            ud7Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            nv3 nv3Var = Utilities.g;
            rd7 rd7Var = new rd7(this, (byte) 2);
            this.u = rd7Var;
            nv3Var.c(rd7Var, 300L);
        }
        if (str != null) {
            plb plbVar2 = this.n;
            if (plbVar2 != null) {
                plbVar2.setVisibility(4);
            }
            plb plbVar3 = this.o;
            if (plbVar3 != null) {
                plbVar3.setVisibility(4);
            }
        }
    }
}
