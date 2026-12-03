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
public final class m5c extends voc implements sj4 {
    public final FrameLayout W;
    public final lc9 a0;
    public final u86 b0;
    public final k5c c0;
    public heb d0;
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
    public final s8b q0;
    public final pb9 r0;
    public boolean s0;
    public final yn0 t0;
    public final xc9 u0;
    public final ArrayList v0;
    public final q5c w0;

    public m5c(q5c q5cVar, Context context) {
        super(context, null);
        this.w0 = q5cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new xc9(this, (byte) 16);
        lc9 lc9Var = new lc9(context, null);
        this.a0 = lc9Var;
        k5c k5cVar = new k5c(this);
        this.c0 = k5cVar;
        lc9Var.setAdapter(k5cVar);
        u86 u86Var = new u86();
        this.b0 = u86Var;
        lc9Var.setLayoutManager(u86Var);
        lc9Var.setOnItemClickListener(new c99(this, (byte) 25));
        lc9Var.setOnScrollListener(new p6b(this, (byte) 6));
        kn4 kn4Var = new kn4(context, null);
        kn4Var.setViewType(7);
        kn4Var.x = false;
        kn4Var.setUseHeaderOffset(true);
        s8b s8bVar = new s8b(context, kn4Var, 1, null);
        this.q0 = s8bVar;
        s8bVar.d.setText(of6.M0(2131747885, null));
        s8bVar.e.setVisibility(8);
        s8bVar.setVisibility(8);
        s8bVar.addView(kn4Var, 0);
        s8bVar.setAnimateLayoutChange(true);
        lc9Var.setEmptyView(s8bVar);
        lc9Var.X1 = true;
        lc9Var.Y1 = false;
        frameLayout.addView(s8bVar);
        frameLayout.addView(lc9Var);
        M();
        pb9 pb9Var = new pb9(lc9Var, true);
        this.r0 = pb9Var;
        lc9Var.setItemsEnterAnimator(pb9Var);
        yn0 yn0Var = new yn0(this);
        this.t0 = yn0Var;
        setAdapter(yn0Var);
    }

    public final void K(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        q5c q5cVar = this.w0;
        tL_messages_search.peer = q5cVar.getMessagesController().j1(-q5cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((s87) z00.g(1, arrayList)).e1();
        }
        this.s0 = true;
        i = ((e) q5cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new yxa(this, str, (byte) 17));
    }

    public final void L(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        q5c q5cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            heb hebVar = this.d0;
            if (hebVar != null) {
                ol.r(hebVar);
                this.d0 = null;
            }
            this.s0 = false;
            this.p0 = false;
            ArrayList arrayList = this.f0;
            arrayList.clear();
            this.g0.clear();
            M();
            if (TextUtils.isEmpty(str)) {
                this.o0 = false;
                arrayList.clear();
                while (true) {
                    ArrayList arrayList2 = q5cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((i5c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((i5c) arrayList2.get(i2)).c);
                            ((i5c) arrayList2.get(i2)).c.searchQuery = null;
                        }
                        i2++;
                    } else {
                        M();
                        return;
                    }
                }
            } else {
                M();
                this.o0 = true;
                this.q0.e(true, true);
                heb hebVar2 = new heb(this, str, (byte) 22);
                this.d0 = hebVar2;
                ol.e3(hebVar2, 200L);
            }
        } else if (view instanceof tj4) {
            tj4 tj4Var = (tj4) view;
            tj4Var.c.b(0, false);
            tj4Var.h(-q5cVar.a, 0L, 0L, 0L, lk4.k3[((j5c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof k1a) {
            k1a k1aVar = (k1a) view;
            k1aVar.a.b(0, false);
            k1aVar.L = str;
            k1aVar.d(false);
        }
    }

    public final void M() {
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
    public final boolean f(lj4 lj4Var) {
        if (lj4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            s87 s87Var = (s87) arrayList.get(i);
            if (s87Var != null && s87Var.e1() == lj4Var.b && s87.B0(s87Var.k) == lj4Var.a) {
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
    public final void i0(s87 s87Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = s87.B0(s87Var.k);
        boolean B = uh3.B(B0);
        q5c q5cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!uh3.D(B0)) {
            i = ((e) q5cVar).currentAccount;
            TLRPC.Chat M0 = yg7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", s87Var.e1());
        q5cVar.presentFragment(new bw1(bundle));
    }

    @Override
    public final void s(s87 s87Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(s87Var)) {
            arrayList.add(s87Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.A();
        }
    }

    @Override
    public final boolean x0() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.B();
    }
}
