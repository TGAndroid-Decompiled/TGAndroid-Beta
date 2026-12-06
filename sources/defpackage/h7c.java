package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class h7c extends tqc implements fk4 {
    public final FrameLayout W;
    public final ce9 a0;
    public final l96 b0;
    public final g7c c0;
    public x0c d0;
    public String e0;
    public final ArrayList f0;
    public final ArrayList g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public boolean o0;
    public boolean p0;
    public final pab q0;
    public final gd9 r0;
    public boolean s0;
    public final eo0 t0;
    public final sg9 u0;
    public final ArrayList v0;
    public final l7c w0;

    public h7c(l7c l7cVar, Context context) {
        super(context, null);
        this.w0 = l7cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new sg9(this, (byte) 16);
        ce9 ce9Var = new ce9(context, null);
        this.a0 = ce9Var;
        g7c g7cVar = new g7c(this);
        this.c0 = g7cVar;
        ce9Var.setAdapter(g7cVar);
        l96 l96Var = new l96();
        this.b0 = l96Var;
        ce9Var.setLayoutManager(l96Var);
        ce9Var.setOnItemClickListener(new ua9(this, (byte) 25));
        ce9Var.setOnScrollListener(new y6b(this, (byte) 7));
        wn4 wn4Var = new wn4(context, null);
        wn4Var.setViewType(7);
        wn4Var.x = false;
        wn4Var.setUseHeaderOffset(true);
        pab pabVar = new pab(context, wn4Var, 1, null);
        this.q0 = pabVar;
        pabVar.d.setText(fg6.M0(2131747846, null));
        pabVar.e.setVisibility(8);
        pabVar.setVisibility(8);
        pabVar.addView(wn4Var, 0);
        pabVar.setAnimateLayoutChange(true);
        ce9Var.setEmptyView(pabVar);
        ce9Var.X1 = true;
        ce9Var.Y1 = false;
        frameLayout.addView(pabVar);
        frameLayout.addView(ce9Var);
        N();
        gd9 gd9Var = new gd9(ce9Var, true);
        this.r0 = gd9Var;
        ce9Var.setItemsEnterAnimator(gd9Var);
        eo0 eo0Var = new eo0(this);
        this.t0 = eo0Var;
        setAdapter(eo0Var);
    }

    public final void L(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        l7c l7cVar = this.w0;
        tL_messages_search.peer = l7cVar.getMessagesController().j1(-l7cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((k97) f10.g(1, arrayList)).f1();
        }
        this.s0 = true;
        i = ((e) l7cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new xza(this, str, (byte) 17));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        l7c l7cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            x0c x0cVar = this.d0;
            if (x0cVar != null) {
                ul.r(x0cVar);
                this.d0 = null;
            }
            this.s0 = false;
            this.p0 = false;
            ArrayList arrayList = this.f0;
            arrayList.clear();
            this.g0.clear();
            N();
            if (TextUtils.isEmpty(str)) {
                this.o0 = false;
                arrayList.clear();
                while (true) {
                    ArrayList arrayList2 = l7cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((e7c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((e7c) arrayList2.get(i2)).c);
                            ((e7c) arrayList2.get(i2)).c.searchQuery = null;
                        }
                        i2++;
                    } else {
                        N();
                        return;
                    }
                }
            } else {
                N();
                this.o0 = true;
                this.q0.e(true, true);
                x0c x0cVar2 = new x0c(this, str, (byte) 3);
                this.d0 = x0cVar2;
                ul.f3(x0cVar2, 200L);
            }
        } else if (view instanceof gk4) {
            gk4 gk4Var = (gk4) view;
            gk4Var.c.b(0, false);
            gk4Var.h(-l7cVar.a, 0L, 0L, 0L, zk4.l3[((f7c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof c3a) {
            c3a c3aVar = (c3a) view;
            c3aVar.a.b(0, false);
            c3aVar.L = str;
            c3aVar.d(false);
        }
    }

    public final void N() {
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = 0;
        ArrayList arrayList = this.f0;
        if (!arrayList.isEmpty()) {
            int i = this.n0;
            int i2 = i + 1;
            this.n0 = i2;
            this.h0 = i;
            this.i0 = i2;
            int size = arrayList.size() + i2;
            this.n0 = size;
            this.j0 = size;
        }
        ArrayList arrayList2 = this.g0;
        if (!arrayList2.isEmpty()) {
            int i3 = this.n0;
            int i4 = i3 + 1;
            this.n0 = i4;
            this.k0 = i3;
            this.l0 = i4;
            int size2 = arrayList2.size() + i4;
            this.n0 = size2;
            this.m0 = size2;
        }
        this.c0.f();
    }

    @Override
    public final boolean e(yj4 yj4Var) {
        if (yj4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            k97 k97Var = (k97) arrayList.get(i);
            if (k97Var != null && k97Var.f1() == yj4Var.b && k97.B0(k97Var.k) == yj4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void i() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        aVar.V(null, null);
    }

    @Override
    public final void o(k97 k97Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(k97Var)) {
            arrayList.add(k97Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void p(k97 k97Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = k97.B0(k97Var.k);
        boolean B = ai3.B(B0);
        l7c l7cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!ai3.D(B0)) {
            i = ((e) l7cVar).currentAccount;
            TLRPC.Chat M0 = qh7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", k97Var.f1());
        l7cVar.presentFragment(new gw1(bundle));
    }

    @Override
    public final boolean v() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }
}
