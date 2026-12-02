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
public final class n5c extends woc implements tj4 {
    public final FrameLayout W;
    public final mc9 a0;
    public final v86 b0;
    public final l5c c0;
    public ieb d0;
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
    public final t8b q0;
    public final qb9 r0;
    public boolean s0;
    public final yn0 t0;
    public final yc9 u0;
    public final ArrayList v0;
    public final r5c w0;

    public n5c(r5c r5cVar, Context context) {
        super(context, null);
        this.w0 = r5cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new yc9(this, (byte) 16);
        mc9 mc9Var = new mc9(context, null);
        this.a0 = mc9Var;
        l5c l5cVar = new l5c(this);
        this.c0 = l5cVar;
        mc9Var.setAdapter(l5cVar);
        v86 v86Var = new v86();
        this.b0 = v86Var;
        mc9Var.setLayoutManager(v86Var);
        mc9Var.setOnItemClickListener(new d99(this, (byte) 25));
        mc9Var.setOnScrollListener(new q6b(this, (byte) 6));
        ln4 ln4Var = new ln4(context, null);
        ln4Var.setViewType(7);
        ln4Var.x = false;
        ln4Var.setUseHeaderOffset(true);
        t8b t8bVar = new t8b(context, ln4Var, 1, null);
        this.q0 = t8bVar;
        t8bVar.d.setText(pf6.M0(2131747885, null));
        t8bVar.e.setVisibility(8);
        t8bVar.setVisibility(8);
        t8bVar.addView(ln4Var, 0);
        t8bVar.setAnimateLayoutChange(true);
        mc9Var.setEmptyView(t8bVar);
        mc9Var.X1 = true;
        mc9Var.Y1 = false;
        frameLayout.addView(t8bVar);
        frameLayout.addView(mc9Var);
        M();
        qb9 qb9Var = new qb9(mc9Var, true);
        this.r0 = qb9Var;
        mc9Var.setItemsEnterAnimator(qb9Var);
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
        r5c r5cVar = this.w0;
        tL_messages_search.peer = r5cVar.getMessagesController().j1(-r5cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((t87) z00.g(1, arrayList)).e1();
        }
        this.s0 = true;
        i = ((e) r5cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new zxa(this, str, (byte) 17));
    }

    public final void L(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        r5c r5cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            ieb iebVar = this.d0;
            if (iebVar != null) {
                ol.r(iebVar);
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
                    ArrayList arrayList2 = r5cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((j5c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((j5c) arrayList2.get(i2)).c);
                            ((j5c) arrayList2.get(i2)).c.searchQuery = null;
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
                ieb iebVar2 = new ieb(this, str, (byte) 22);
                this.d0 = iebVar2;
                ol.e3(iebVar2, 200L);
            }
        } else if (view instanceof uj4) {
            uj4 uj4Var = (uj4) view;
            uj4Var.c.b(0, false);
            uj4Var.h(-r5cVar.a, 0L, 0L, 0L, mk4.k3[((k5c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof l1a) {
            l1a l1aVar = (l1a) view;
            l1aVar.a.b(0, false);
            l1aVar.L = str;
            l1aVar.d(false);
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
    public final boolean f(mj4 mj4Var) {
        if (mj4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            t87 t87Var = (t87) arrayList.get(i);
            if (t87Var != null && t87Var.e1() == mj4Var.b && t87.B0(t87Var.k) == mj4Var.a) {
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
    public final void i0(t87 t87Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = t87.B0(t87Var.k);
        boolean B = uh3.B(B0);
        r5c r5cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!uh3.D(B0)) {
            i = ((e) r5cVar).currentAccount;
            TLRPC.Chat M0 = zg7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", t87Var.e1());
        r5cVar.presentFragment(new bw1(bundle));
    }

    @Override
    public final void s(t87 t87Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(t87Var)) {
            arrayList.add(t87Var);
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
