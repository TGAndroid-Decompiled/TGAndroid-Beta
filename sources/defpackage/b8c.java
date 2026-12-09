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
public final class b8c extends mrc implements jk4 {
    public final FrameLayout W;
    public final hf9 a0;
    public final ra6 b0;
    public final a8c c0;
    public rqb d0;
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
    public final kbb q0;
    public final le9 r0;
    public boolean s0;
    public final jo0 t0;
    public final dk9 u0;
    public final ArrayList v0;
    public final f8c w0;

    public b8c(f8c f8cVar, Context context) {
        super(context, null);
        this.w0 = f8cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new dk9(this, (byte) 16);
        hf9 hf9Var = new hf9(context, null);
        this.a0 = hf9Var;
        a8c a8cVar = new a8c(this);
        this.c0 = a8cVar;
        hf9Var.setAdapter(a8cVar);
        ra6 ra6Var = new ra6();
        this.b0 = ra6Var;
        hf9Var.setLayoutManager(ra6Var);
        hf9Var.setOnItemClickListener(new lb9(this, (byte) 26));
        hf9Var.setOnScrollListener(new c7b(this, (byte) 8));
        bo4 bo4Var = new bo4(context, null);
        bo4Var.setViewType(7);
        bo4Var.x = false;
        bo4Var.setUseHeaderOffset(true);
        kbb kbbVar = new kbb(context, bo4Var, 1, null);
        this.q0 = kbbVar;
        kbbVar.d.setText(kh6.M0(2131747837, null));
        kbbVar.e.setVisibility(8);
        kbbVar.setVisibility(8);
        kbbVar.addView(bo4Var, 0);
        kbbVar.setAnimateLayoutChange(true);
        hf9Var.setEmptyView(kbbVar);
        hf9Var.X1 = true;
        hf9Var.Y1 = false;
        frameLayout.addView(kbbVar);
        frameLayout.addView(hf9Var);
        N();
        le9 le9Var = new le9(hf9Var, true);
        this.r0 = le9Var;
        hf9Var.setItemsEnterAnimator(le9Var);
        jo0 jo0Var = new jo0(this);
        this.t0 = jo0Var;
        setAdapter(jo0Var);
    }

    public final void L(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        f8c f8cVar = this.w0;
        tL_messages_search.peer = f8cVar.getMessagesController().j1(-f8cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((pa7) k10.g(1, arrayList)).f1();
        }
        this.s0 = true;
        i = ((e) f8cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new u0b(this, str, (byte) 17));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        f8c f8cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            rqb rqbVar = this.d0;
            if (rqbVar != null) {
                bm.r(rqbVar);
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
                    ArrayList arrayList2 = f8cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((y7c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((y7c) arrayList2.get(i2)).c);
                            ((y7c) arrayList2.get(i2)).c.searchQuery = null;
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
                rqb rqbVar2 = new rqb(this, str, (byte) 13);
                this.d0 = rqbVar2;
                bm.g3(rqbVar2, 200L);
            }
        } else if (view instanceof kk4) {
            kk4 kk4Var = (kk4) view;
            kk4Var.c.b(0, false);
            kk4Var.h(-f8cVar.a, 0L, 0L, 0L, dl4.l3[((z7c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof y3a) {
            y3a y3aVar = (y3a) view;
            y3aVar.a.b(0, false);
            y3aVar.L = str;
            y3aVar.d(false);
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
    public final boolean e(ck4 ck4Var) {
        if (ck4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            pa7 pa7Var = (pa7) arrayList.get(i);
            if (pa7Var != null && pa7Var.f1() == ck4Var.b && pa7.B0(pa7Var.k) == ck4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void j() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        aVar.V(null, null);
    }

    @Override
    public final void n(pa7 pa7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(pa7Var)) {
            arrayList.add(pa7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void r(pa7 pa7Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = pa7.B0(pa7Var.k);
        boolean B = gi3.B(B0);
        f8c f8cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!gi3.D(B0)) {
            i = ((e) f8cVar).currentAccount;
            TLRPC.Chat M0 = xi7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", pa7Var.f1());
        f8cVar.presentFragment(new kw1(bundle));
    }

    @Override
    public final boolean x() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }
}
