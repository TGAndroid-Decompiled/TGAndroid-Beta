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
public final class b7c extends mqc implements dk4 {
    public final FrameLayout W;
    public final td9 a0;
    public final g96 b0;
    public final z6c c0;
    public q0c d0;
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
    public final gab q0;
    public final yc9 r0;
    public boolean s0;
    public final zn0 t0;
    public final mc9 u0;
    public final ArrayList v0;
    public final f7c w0;

    public b7c(f7c f7cVar, Context context) {
        super(context, null);
        this.w0 = f7cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new mc9(this, (byte) 18);
        td9 td9Var = new td9(context, null);
        this.a0 = td9Var;
        z6c z6cVar = new z6c(this);
        this.c0 = z6cVar;
        td9Var.setAdapter(z6cVar);
        g96 g96Var = new g96();
        this.b0 = g96Var;
        td9Var.setLayoutManager(g96Var);
        td9Var.setOnItemClickListener(new la9(this, (byte) 25));
        td9Var.setOnScrollListener(new p6b(this, (byte) 7));
        vn4 vn4Var = new vn4(context, null);
        vn4Var.setViewType(7);
        vn4Var.x = false;
        vn4Var.setUseHeaderOffset(true);
        gab gabVar = new gab(context, vn4Var, 1, null);
        this.q0 = gabVar;
        gabVar.d.setText(ag6.M0(2131747845, null));
        gabVar.e.setVisibility(8);
        gabVar.setVisibility(8);
        gabVar.addView(vn4Var, 0);
        gabVar.setAnimateLayoutChange(true);
        td9Var.setEmptyView(gabVar);
        td9Var.X1 = true;
        td9Var.Y1 = false;
        frameLayout.addView(gabVar);
        frameLayout.addView(td9Var);
        M();
        yc9 yc9Var = new yc9(td9Var, true);
        this.r0 = yc9Var;
        td9Var.setItemsEnterAnimator(yc9Var);
        zn0 zn0Var = new zn0(this);
        this.t0 = zn0Var;
        setAdapter(zn0Var);
    }

    @Override
    public final boolean A0() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }

    public final void K(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        f7c f7cVar = this.w0;
        tL_messages_search.peer = f7cVar.getMessagesController().j1(-f7cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((e97) a10.g(1, arrayList)).f1();
        }
        this.s0 = true;
        i = ((e) f7cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new oza(this, str, (byte) 17));
    }

    public final void L(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        f7c f7cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            q0c q0cVar = this.d0;
            if (q0cVar != null) {
                pl.r(q0cVar);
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
                    ArrayList arrayList2 = f7cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((x6c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((x6c) arrayList2.get(i2)).c);
                            ((x6c) arrayList2.get(i2)).c.searchQuery = null;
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
                q0c q0cVar2 = new q0c(this, str, (byte) 3);
                this.d0 = q0cVar2;
                pl.f3(q0cVar2, 200L);
            }
        } else if (view instanceof ek4) {
            ek4 ek4Var = (ek4) view;
            ek4Var.c.b(0, false);
            ek4Var.h(-f7cVar.a, 0L, 0L, 0L, xk4.k3[((y6c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof r2a) {
            r2a r2aVar = (r2a) view;
            r2aVar.a.b(0, false);
            r2aVar.L = str;
            r2aVar.d(false);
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
    public final boolean f(wj4 wj4Var) {
        if (wj4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            e97 e97Var = (e97) arrayList.get(i);
            if (e97Var != null && e97Var.f1() == wj4Var.b && e97.B0(e97Var.k) == wj4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void i0(e97 e97Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = e97.B0(e97Var.k);
        boolean B = uh3.B(B0);
        f7c f7cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!uh3.D(B0)) {
            i = ((e) f7cVar).currentAccount;
            TLRPC.Chat M0 = kh7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", e97Var.f1());
        f7cVar.presentFragment(new bw1(bundle));
    }

    @Override
    public final void j() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        aVar.V(null, null);
    }

    @Override
    public final void n(e97 e97Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(e97Var)) {
            arrayList.add(e97Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }
}
