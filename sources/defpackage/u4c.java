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
public final class u4c extends boc implements yi4 {
    public final FrameLayout W;
    public final ub9 a0;
    public final a86 b0;
    public final s4c c0;
    public pdb d0;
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
    public final a8b q0;
    public final ya9 r0;
    public boolean s0;
    public final mn0 t0;
    public final xm8 u0;
    public final ArrayList v0;
    public final y4c w0;

    public u4c(y4c y4cVar, Context context) {
        super(context, null);
        this.w0 = y4cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new xm8(this, (byte) 23);
        ub9 ub9Var = new ub9(context, null);
        this.a0 = ub9Var;
        s4c s4cVar = new s4c(this);
        this.c0 = s4cVar;
        ub9Var.setAdapter(s4cVar);
        a86 a86Var = new a86();
        this.b0 = a86Var;
        ub9Var.setLayoutManager(a86Var);
        ub9Var.setOnItemClickListener(new l89(this, (byte) 25));
        ub9Var.setOnScrollListener(new x5b(this, (byte) 6));
        rm4 rm4Var = new rm4(context, null);
        rm4Var.setViewType(7);
        rm4Var.x = false;
        rm4Var.setUseHeaderOffset(true);
        a8b a8bVar = new a8b(context, rm4Var, 1, null);
        this.q0 = a8bVar;
        a8bVar.d.setText(ue6.M0(2131747888, null));
        a8bVar.e.setVisibility(8);
        a8bVar.setVisibility(8);
        a8bVar.addView(rm4Var, 0);
        a8bVar.setAnimateLayoutChange(true);
        ub9Var.setEmptyView(a8bVar);
        ub9Var.X1 = true;
        ub9Var.Y1 = false;
        frameLayout.addView(a8bVar);
        frameLayout.addView(ub9Var);
        N();
        ya9 ya9Var = new ya9(ub9Var, true);
        this.r0 = ya9Var;
        ub9Var.setItemsEnterAnimator(ya9Var);
        mn0 mn0Var = new mn0(this);
        this.t0 = mn0Var;
        setAdapter(mn0Var);
    }

    public final void L(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        y4c y4cVar = this.w0;
        tL_messages_search.peer = y4cVar.getMessagesController().j1(-y4cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((z77) m00.g(1, arrayList)).e1();
        }
        this.s0 = true;
        i = ((e) y4cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new gxa(this, str, (byte) 17));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        y4c y4cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            pdb pdbVar = this.d0;
            if (pdbVar != null) {
                gl.r(pdbVar);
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
                    ArrayList arrayList2 = y4cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((q4c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((q4c) arrayList2.get(i2)).c);
                            ((q4c) arrayList2.get(i2)).c.searchQuery = null;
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
                pdb pdbVar2 = new pdb(this, str, (byte) 22);
                this.d0 = pdbVar2;
                gl.e3(pdbVar2, 200L);
            }
        } else if (view instanceof zi4) {
            zi4 zi4Var = (zi4) view;
            zi4Var.c.b(0, false);
            zi4Var.h(-y4cVar.a, 0L, 0L, 0L, sj4.k3[((r4c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof v0a) {
            v0a v0aVar = (v0a) view;
            v0aVar.a.b(0, false);
            v0aVar.L = str;
            v0aVar.d(false);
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
    public final boolean f(ri4 ri4Var) {
        if (ri4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            z77 z77Var = (z77) arrayList.get(i);
            if (z77Var != null && z77Var.e1() == ri4Var.b && z77.B0(z77Var.k) == ri4Var.a) {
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
    public final boolean j0() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }

    @Override
    public final void s(z77 z77Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(z77Var)) {
            arrayList.add(z77Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void w(z77 z77Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = z77.B0(z77Var.k);
        boolean B = bh3.B(B0);
        y4c y4cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!bh3.D(B0)) {
            i = ((e) y4cVar).currentAccount;
            TLRPC.Chat M0 = fg7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", z77Var.e1());
        y4cVar.presentFragment(new ov1(bundle));
    }
}
