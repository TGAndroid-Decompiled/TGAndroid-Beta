package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class occ extends owc implements uk4 {
    public final FrameLayout W;
    public final bi9 a0;
    public final cc6 b0;
    public final ncc c0;
    public ijb d0;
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
    public final teb q0;
    public final fh9 r0;
    public boolean s0;
    public final io0 t0;
    public final wh8 u0;
    public final ArrayList v0;
    public final scc w0;

    public occ(scc sccVar, Context context) {
        super(context, null);
        this.w0 = sccVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new wh8(this, (byte) 27);
        bi9 bi9Var = new bi9(context, null);
        this.a0 = bi9Var;
        ncc nccVar = new ncc(this);
        this.c0 = nccVar;
        bi9Var.setAdapter(nccVar);
        cc6 cc6Var = new cc6();
        this.b0 = cc6Var;
        bi9Var.setLayoutManager(cc6Var);
        bi9Var.setOnItemClickListener(new fe9(this, (byte) 26));
        bi9Var.setOnScrollListener(new kab(this, (byte) 8));
        po4 po4Var = new po4(context, null);
        po4Var.setViewType(7);
        po4Var.x = false;
        po4Var.setUseHeaderOffset(true);
        teb tebVar = new teb(context, po4Var, 1, null);
        this.q0 = tebVar;
        tebVar.d.setText(wi6.M0(2131747764, null));
        tebVar.e.setVisibility(8);
        tebVar.setVisibility(8);
        tebVar.addView(po4Var, 0);
        tebVar.setAnimateLayoutChange(true);
        bi9Var.setEmptyView(tebVar);
        bi9Var.X1 = true;
        bi9Var.Y1 = false;
        frameLayout.addView(tebVar);
        frameLayout.addView(bi9Var);
        N();
        fh9 fh9Var = new fh9(bi9Var, true);
        this.r0 = fh9Var;
        bi9Var.setItemsEnterAnimator(fh9Var);
        io0 io0Var = new io0(this);
        this.t0 = io0Var;
        setAdapter(io0Var);
    }

    public final void L(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        scc sccVar = this.w0;
        tLMethod_messages_search.peer = sccVar.getMessagesController().l1(-sccVar.a);
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tLMethod_messages_search.limit = 20;
        tLMethod_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tLMethod_messages_search.offset_id = ((fc7) o40.h(1, arrayList)).i1();
        }
        this.s0 = true;
        i = ((e) sccVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_search, new nwa(this, str, (byte) 21));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        scc sccVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            ijb ijbVar = this.d0;
            if (ijbVar != null) {
                bm.r(ijbVar);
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
                    ArrayList arrayList2 = sccVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((lcc) arrayList2.get(i2)).c != null) {
                            arrayList.add(((lcc) arrayList2.get(i2)).c);
                            ((lcc) arrayList2.get(i2)).c.searchQuery = null;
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
                ijb ijbVar2 = new ijb(this, str, (byte) 25);
                this.d0 = ijbVar2;
                bm.h3(ijbVar2, 200L);
            }
        } else if (view instanceof vk4) {
            vk4 vk4Var = (vk4) view;
            vk4Var.c.b(0, false);
            vk4Var.h(-sccVar.a, 0L, 0L, 0L, ol4.k3[((mcc) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof w6a) {
            w6a w6aVar = (w6a) view;
            w6aVar.a.b(0, false);
            w6aVar.L = str;
            w6aVar.d(false);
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
    public final boolean b(nk4 nk4Var) {
        if (nk4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            fc7 fc7Var = (fc7) arrayList.get(i);
            if (fc7Var != null && fc7Var.i1() == nk4Var.b && fc7.E0(fc7Var.k) == nk4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void c() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        aVar.U(null, null);
    }

    @Override
    public final void f(fc7 fc7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(fc7Var)) {
            arrayList.add(fc7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void h(fc7 fc7Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = fc7.E0(fc7Var.k);
        boolean B = qi3.B(E0);
        scc sccVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (!qi3.D(E0)) {
            i = ((e) sccVar).currentAccount;
            TLRPC.Chat M0 = pk7.u1(k5.a(i).a).M0(Long.valueOf(-E0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        } else {
            bundle.putLong("user_id", E0);
        }
        bundle.putInt("message_id", fc7Var.i1());
        sccVar.presentFragment(new zv1(bundle));
    }

    @Override
    public final boolean m() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }
}
