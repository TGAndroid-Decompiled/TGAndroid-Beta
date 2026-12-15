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
public final class v9c extends dtc implements xk4 {
    public final FrameLayout W;
    public final dg9 a0;
    public final nb6 b0;
    public final u9c c0;
    public gsb d0;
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
    public final wcb q0;
    public final hf9 r0;
    public boolean s0;
    public final ko0 t0;
    public final kx8 u0;
    public final ArrayList v0;
    public final z9c w0;

    public v9c(z9c z9cVar, Context context) {
        super(context, null);
        this.w0 = z9cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new kx8(this, (byte) 25);
        dg9 dg9Var = new dg9(context, null);
        this.a0 = dg9Var;
        u9c u9cVar = new u9c(this);
        this.c0 = u9cVar;
        dg9Var.setAdapter(u9cVar);
        nb6 nb6Var = new nb6();
        this.b0 = nb6Var;
        dg9Var.setLayoutManager(nb6Var);
        dg9Var.setOnItemClickListener(new gc9(this, (byte) 26));
        dg9Var.setOnScrollListener(new n8b(this, (byte) 8));
        qo4 qo4Var = new qo4(context, null);
        qo4Var.setViewType(7);
        qo4Var.x = false;
        qo4Var.setUseHeaderOffset(true);
        wcb wcbVar = new wcb(context, qo4Var, 1, null);
        this.q0 = wcbVar;
        wcbVar.d.setText(hi6.M0(2131747813, null));
        wcbVar.e.setVisibility(8);
        wcbVar.setVisibility(8);
        wcbVar.addView(qo4Var, 0);
        wcbVar.setAnimateLayoutChange(true);
        dg9Var.setEmptyView(wcbVar);
        dg9Var.X1 = true;
        dg9Var.Y1 = false;
        frameLayout.addView(wcbVar);
        frameLayout.addView(dg9Var);
        N();
        hf9 hf9Var = new hf9(dg9Var, true);
        this.r0 = hf9Var;
        dg9Var.setItemsEnterAnimator(hf9Var);
        ko0 ko0Var = new ko0(this);
        this.t0 = ko0Var;
        setAdapter(ko0Var);
    }

    public final void L(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        z9c z9cVar = this.w0;
        tL_messages_search.peer = z9cVar.getMessagesController().j1(-z9cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((ab7) o40.h(1, arrayList)).f1();
        }
        this.s0 = true;
        i = ((e) z9cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new t2b(this, str, (byte) 16));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        z9c z9cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            gsb gsbVar = this.d0;
            if (gsbVar != null) {
                bm.r(gsbVar);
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
                    ArrayList arrayList2 = z9cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((s9c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((s9c) arrayList2.get(i2)).c);
                            ((s9c) arrayList2.get(i2)).c.searchQuery = null;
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
                gsb gsbVar2 = new gsb(this, str, (byte) 13);
                this.d0 = gsbVar2;
                bm.g3(gsbVar2, 200L);
            }
        } else if (view instanceof yk4) {
            yk4 yk4Var = (yk4) view;
            yk4Var.c.b(0, false);
            yk4Var.h(-z9cVar.a, 0L, 0L, 0L, rl4.l3[((t9c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof x4a) {
            x4a x4aVar = (x4a) view;
            x4aVar.a.b(0, false);
            x4aVar.L = str;
            x4aVar.d(false);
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
    public final boolean b(qk4 qk4Var) {
        if (qk4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            ab7 ab7Var = (ab7) arrayList.get(i);
            if (ab7Var != null && ab7Var.f1() == qk4Var.b && ab7.B0(ab7Var.k) == qk4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void h() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        aVar.V(null, null);
    }

    @Override
    public final void i(ab7 ab7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(ab7Var)) {
            arrayList.add(ab7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void p(ab7 ab7Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = ab7.B0(ab7Var.k);
        boolean B = si3.B(B0);
        z9c z9cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!si3.D(B0)) {
            i = ((e) z9cVar).currentAccount;
            TLRPC.Chat M0 = lj7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", ab7Var.f1());
        z9cVar.presentFragment(new gw1(bundle));
    }

    @Override
    public final boolean u() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }
}
