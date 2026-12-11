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
public final class v7c extends crc implements jk4 {
    public final FrameLayout W;
    public final ye9 a0;
    public final pa6 b0;
    public final u7c c0;
    public nqb d0;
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
    public final gbb q0;
    public final ce9 r0;
    public boolean s0;
    public final ko0 t0;
    public final uj9 u0;
    public final ArrayList v0;
    public final z7c w0;

    public v7c(z7c z7cVar, Context context) {
        super(context, null);
        this.w0 = z7cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new uj9(this, (byte) 16);
        ye9 ye9Var = new ye9(context, null);
        this.a0 = ye9Var;
        u7c u7cVar = new u7c(this);
        this.c0 = u7cVar;
        ye9Var.setAdapter(u7cVar);
        pa6 pa6Var = new pa6();
        this.b0 = pa6Var;
        ye9Var.setLayoutManager(pa6Var);
        ye9Var.setOnItemClickListener(new cb9(this, (byte) 26));
        ye9Var.setOnScrollListener(new y6b(this, (byte) 8));
        ao4 ao4Var = new ao4(context, null);
        ao4Var.setViewType(7);
        ao4Var.x = false;
        ao4Var.setUseHeaderOffset(true);
        gbb gbbVar = new gbb(context, ao4Var, 1, null);
        this.q0 = gbbVar;
        gbbVar.d.setText(jh6.M0(2131747829, null));
        gbbVar.e.setVisibility(8);
        gbbVar.setVisibility(8);
        gbbVar.addView(ao4Var, 0);
        gbbVar.setAnimateLayoutChange(true);
        ye9Var.setEmptyView(gbbVar);
        ye9Var.X1 = true;
        ye9Var.Y1 = false;
        frameLayout.addView(gbbVar);
        frameLayout.addView(ye9Var);
        M();
        ce9 ce9Var = new ce9(ye9Var, true);
        this.r0 = ce9Var;
        ye9Var.setItemsEnterAnimator(ce9Var);
        ko0 ko0Var = new ko0(this);
        this.t0 = ko0Var;
        setAdapter(ko0Var);
    }

    @Override
    public final void H(ca7 ca7Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = ca7.B0(ca7Var.k);
        boolean B = fi3.B(B0);
        z7c z7cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!fi3.D(B0)) {
            i = ((e) z7cVar).currentAccount;
            TLRPC.Chat M0 = li7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", ca7Var.f1());
        z7cVar.presentFragment(new hw1(bundle));
    }

    public final void K(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        z7c z7cVar = this.w0;
        tL_messages_search.peer = z7cVar.getMessagesController().j1(-z7cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((ca7) j10.g(1, arrayList)).f1();
        }
        this.s0 = true;
        i = ((e) z7cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new g1b(this, str, (byte) 16));
    }

    public final void L(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        z7c z7cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            nqb nqbVar = this.d0;
            if (nqbVar != null) {
                am.r(nqbVar);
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
                    ArrayList arrayList2 = z7cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((s7c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((s7c) arrayList2.get(i2)).c);
                            ((s7c) arrayList2.get(i2)).c.searchQuery = null;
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
                nqb nqbVar2 = new nqb(this, str, (byte) 13);
                this.d0 = nqbVar2;
                am.g3(nqbVar2, 200L);
            }
        } else if (view instanceof kk4) {
            kk4 kk4Var = (kk4) view;
            kk4Var.c.b(0, false);
            kk4Var.h(-z7cVar.a, 0L, 0L, 0L, dl4.l3[((t7c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof p3a) {
            p3a p3aVar = (p3a) view;
            p3aVar.a.b(0, false);
            p3aVar.L = str;
            p3aVar.d(false);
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
    public final boolean U() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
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
            ca7 ca7Var = (ca7) arrayList.get(i);
            if (ca7Var != null && ca7Var.f1() == ck4Var.b && ca7.B0(ca7Var.k) == ck4Var.a) {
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
    public final void r(ca7 ca7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(ca7Var)) {
            arrayList.add(ca7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }
}
