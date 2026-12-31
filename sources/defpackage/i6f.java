package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class i6f extends urf implements gj4 {
    public final FrameLayout c0;
    public final rb9 d0;
    public final l86 e0;
    public final xc f0;
    public mwe g0;
    public String h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public boolean r0;
    public boolean s0;
    public final r5b t0;
    public final wa9 u0;
    public boolean v0;
    public final to0 w0;
    public final je8 x0;
    public final ArrayList y0;
    public final l6f z0;

    public i6f(l6f l6fVar, Context context) {
        super(context, null);
        this.z0 = l6fVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new je8(this, (byte) 28);
        rb9 rb9Var = new rb9(context, null);
        this.d0 = rb9Var;
        xc xcVar = new xc(this, (byte) 22);
        this.f0 = xcVar;
        rb9Var.setAdapter(xcVar);
        l86 l86Var = new l86();
        this.e0 = l86Var;
        rb9Var.setLayoutManager(l86Var);
        rb9Var.setOnItemClickListener(new t39(this, (byte) 27));
        rb9Var.setOnScrollListener(new pma(this, (byte) 14));
        zm4 zm4Var = new zm4(context, null);
        zm4Var.setViewType(7);
        zm4Var.x = false;
        zm4Var.setUseHeaderOffset(true);
        r5b r5bVar = new r5b(context, zm4Var, 1, null);
        this.t0 = r5bVar;
        r5bVar.d.setText(rf6.M0(2131747703, null));
        r5bVar.e.setVisibility(8);
        r5bVar.setVisibility(8);
        r5bVar.addView(zm4Var, 0);
        r5bVar.setAnimateLayoutChange(true);
        rb9Var.setEmptyView(r5bVar);
        rb9Var.a2 = true;
        rb9Var.b2 = false;
        frameLayout.addView(r5bVar);
        frameLayout.addView(rb9Var);
        M();
        wa9 wa9Var = new wa9(rb9Var, true);
        this.u0 = wa9Var;
        rb9Var.setItemsEnterAnimator(wa9Var);
        to0 to0Var = new to0(this);
        this.w0 = to0Var;
        setAdapter(to0Var);
    }

    @Override
    public final void H(z77 z77Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = z77.E0(z77Var.k);
        boolean B = nth.B(E0);
        l6f l6fVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (!nth.D(E0)) {
            i = ((e) l6fVar).currentAccount;
            iqb O0 = gg7.w1(l5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        } else {
            bundle.putLong("user_id", E0);
        }
        bundle.putInt("message_id", z77Var.j1());
        l6fVar.presentFragment(new wu1(bundle));
    }

    public final void K(String str) {
        int i;
        if (this.v0) {
            return;
        }
        lee leeVar = new lee();
        l6f l6fVar = this.z0;
        leeVar.peer = l6fVar.getMessagesController().n1(-l6fVar.a);
        leeVar.filter = new ric((byte) 2);
        leeVar.limit = 20;
        leeVar.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            leeVar.offset_id = ((z77) c50.g(1, arrayList)).j1();
        }
        this.v0 = true;
        i = ((e) l6fVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(leeVar, new boa(this, str, (byte) 21));
    }

    public final void L(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        l6f l6fVar = this.z0;
        int i2 = 0;
        if (view == frameLayout) {
            mwe mweVar = this.g0;
            if (mweVar != null) {
                pm.r(mweVar);
                this.g0 = null;
            }
            this.v0 = false;
            this.s0 = false;
            ArrayList arrayList = this.i0;
            arrayList.clear();
            this.j0.clear();
            M();
            if (TextUtils.isEmpty(str)) {
                this.r0 = false;
                arrayList.clear();
                while (true) {
                    ArrayList arrayList2 = l6fVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((g6f) arrayList2.get(i2)).c != null) {
                            arrayList.add(((g6f) arrayList2.get(i2)).c);
                            ((g6f) arrayList2.get(i2)).c.searchQuery = null;
                        }
                        i2++;
                    } else {
                        M();
                        return;
                    }
                }
            } else {
                M();
                this.r0 = true;
                this.t0.e(true, true);
                mwe mweVar2 = new mwe(this, str, (byte) 9);
                this.g0 = mweVar2;
                pm.i3(mweVar2, 200L);
            }
        } else if (view instanceof hj4) {
            hj4 hj4Var = (hj4) view;
            hj4Var.c.b(0, false);
            hj4Var.h(-l6fVar.a, 0L, 0L, 0L, ak4.n3[((h6f) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
        } else if (view instanceof b0a) {
            b0a b0aVar = (b0a) view;
            b0aVar.a.b(0, false);
            b0aVar.O = str;
            b0aVar.d(false);
        }
    }

    public final void M() {
        this.k0 = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.q0 = 0;
        ArrayList arrayList = this.i0;
        if (!arrayList.isEmpty()) {
            int i = this.q0;
            int i2 = i + 1;
            this.q0 = i2;
            this.k0 = i;
            this.l0 = i2;
            int size = arrayList.size() + i2;
            this.q0 = size;
            this.m0 = size;
        }
        ArrayList arrayList2 = this.j0;
        if (!arrayList2.isEmpty()) {
            int i3 = this.q0;
            int i4 = i3 + 1;
            this.q0 = i4;
            this.n0 = i3;
            this.o0 = i4;
            int size2 = arrayList2.size() + i4;
            this.q0 = size2;
            this.p0 = size2;
        }
        this.f0.f();
    }

    @Override
    public final boolean R() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.D();
    }

    @Override
    public final boolean g(bj4 bj4Var) {
        if (bj4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            z77 z77Var = (z77) arrayList.get(i);
            if (z77Var != null && z77Var.j1() == bj4Var.b && z77.E0(z77Var.k) == bj4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void j() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        aVar.W(null, null);
    }

    @Override
    public final void m(z77 z77Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(z77Var)) {
            arrayList.add(z77Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.C();
        }
    }
}
