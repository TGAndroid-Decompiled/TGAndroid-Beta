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
public abstract class qe7 implements ce7 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final ge7 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public omb n;
    public omb o;
    public uo9 p;
    public pt4 q;
    public TLRPC.TL_chatInviteImporter r;
    public pe7 s;
    public String t;
    public he7 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final je7 f = new je7(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final he7 C = new he7(this, (byte) 0);
    public final bt2 D = new bt2(this, (byte) 26);

    public qe7(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = hh2.U(currentAccount, j);
        this.l = z;
        this.i = ge7.a(currentAccount);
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

    public final omb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            omb ombVar = new omb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = ombVar;
            boolean z = this.a;
            if (z) {
                i = 2131747712;
            } else {
                i = 2131747761;
            }
            ombVar.d.setText(xo6.M0(i, null));
            vj6 vj6Var = this.n.e;
            if (z) {
                i2 = 2131747711;
            } else {
                i2 = 2131747760;
            }
            vj6Var.setText(xo6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final pt4 b() {
        if (this.q == null) {
            e eVar = this.g;
            pt4 pt4Var = new pt4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = pt4Var;
            pt4Var.setAlpha(0.0f);
            if (this.B) {
                n9c.h(l8c.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(l8c.X5, l8c.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final omb c() {
        if (this.o == null) {
            e eVar = this.g;
            omb ombVar = new omb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = ombVar;
            if (this.B) {
                n9c.h(l8c.X5, eVar.getResourceProvider(), ombVar);
            }
            this.o.d.setText(xo6.M0(2131747733, null));
            this.o.e.setText(xo6.M0(2131745366, null));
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
        tLMethod_messages_hideChatJoinRequest.peer = pq7.v1(i).m1(-this.j);
        tLMethod_messages_hideChatJoinRequest.user_id = pq7.v1(i).t1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_hideChatJoinRequest, new xk2(this, tL_chatInviteImporter, z, user, tLMethod_messages_hideChatJoinRequest));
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
        cn.g3(new gwc((byte) 27, this, z));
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
            omb ombVar = this.n;
            if (ombVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                ombVar.setVisibility(i2);
            }
            omb ombVar2 = this.o;
            if (ombVar2 != null) {
                ombVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            omb ombVar3 = this.n;
            if (ombVar3 != null) {
                ombVar3.setVisibility(4);
            }
            omb ombVar4 = this.o;
            if (ombVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                ombVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            omb ombVar5 = this.n;
            if (ombVar5 != null) {
                ombVar5.setVisibility(0);
            }
            omb ombVar6 = this.o;
            if (ombVar6 != null) {
                ombVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().y().h(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe7.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof de7) {
            if (this.y) {
                cn.x1(this.g.getParentActivity().getCurrentFocus());
            }
            fe7 fe7Var = new fe7(this, (de7) view, (byte) 1);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            cn.h3(fe7Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        uo9 uo9Var = this.p;
        if (uo9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < uo9Var.getChildCount()) {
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
        je7 je7Var = this.f;
        if (isEmpty) {
            je7Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            omb ombVar = this.o;
            if (ombVar != null) {
                ombVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 i2 = this.g.getActionBar().y().i(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                i2.setVisibility(i);
            }
        } else {
            je7Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            pv3 pv3Var = Utilities.g;
            he7 he7Var = new he7(this, (byte) 2);
            this.u = he7Var;
            pv3Var.c(he7Var, 300L);
        }
        if (str != null) {
            omb ombVar2 = this.n;
            if (ombVar2 != null) {
                ombVar2.setVisibility(4);
            }
            omb ombVar3 = this.o;
            if (ombVar3 != null) {
                ombVar3.setVisibility(4);
            }
        }
    }
}
