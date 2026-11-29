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
public final class q2c extends xlc implements ei4 {
    public final FrameLayout W;
    public final u99 a0;
    public final v66 b0;
    public final o2c c0;
    public wbb d0;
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
    public final v5b q0;
    public final x89 r0;
    public boolean s0;
    public final bo0 t0;
    public final et8 u0;
    public final ArrayList v0;
    public final u2c w0;

    public q2c(u2c u2cVar, Context context) {
        super(context, null);
        this.w0 = u2cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new et8(this, (byte) 21);
        u99 u99Var = new u99(context, null);
        this.a0 = u99Var;
        o2c o2cVar = new o2c(this);
        this.c0 = o2cVar;
        u99Var.setAdapter(o2cVar);
        v66 v66Var = new v66();
        this.b0 = v66Var;
        u99Var.setLayoutManager(v66Var);
        u99Var.setOnItemClickListener(new u59(this, (byte) 26));
        u99Var.setOnScrollListener(new c7b(this, (byte) 5));
        xl4 xl4Var = new xl4(context, null);
        xl4Var.setViewType(7);
        xl4Var.x = false;
        xl4Var.setUseHeaderOffset(true);
        v5b v5bVar = new v5b(context, xl4Var, 1, null);
        this.q0 = v5bVar;
        v5bVar.d.setText(nd6.M0(2131747866, null));
        v5bVar.e.setVisibility(8);
        v5bVar.setVisibility(8);
        v5bVar.addView(xl4Var, 0);
        v5bVar.setAnimateLayoutChange(true);
        u99Var.setEmptyView(v5bVar);
        u99Var.X1 = true;
        u99Var.Y1 = false;
        frameLayout.addView(v5bVar);
        frameLayout.addView(u99Var);
        O();
        x89 x89Var = new x89(u99Var, true);
        this.r0 = x89Var;
        u99Var.setItemsEnterAnimator(x89Var);
        bo0 bo0Var = new bo0(this);
        this.t0 = bo0Var;
        setAdapter(bo0Var);
    }

    public final void M(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        u2c u2cVar = this.w0;
        tL_messages_search.peer = u2cVar.getMessagesController().k1(-u2cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((s67) b10.g(1, arrayList)).e1();
        }
        this.s0 = true;
        i = ((e) u2cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new dva(this, str, (byte) 17));
    }

    public final void N(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        u2c u2cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            wbb wbbVar = this.d0;
            if (wbbVar != null) {
                hm.r(wbbVar);
                this.d0 = null;
            }
            this.s0 = false;
            this.p0 = false;
            ArrayList arrayList = this.f0;
            arrayList.clear();
            this.g0.clear();
            O();
            if (TextUtils.isEmpty(str)) {
                this.o0 = false;
                arrayList.clear();
                while (true) {
                    ArrayList arrayList2 = u2cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((m2c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((m2c) arrayList2.get(i2)).c);
                            ((m2c) arrayList2.get(i2)).c.searchQuery = null;
                        }
                        i2++;
                    } else {
                        O();
                        return;
                    }
                }
            } else {
                O();
                this.o0 = true;
                this.q0.e(true, true);
                wbb wbbVar2 = new wbb(this, str, (byte) 18);
                this.d0 = wbbVar2;
                hm.d3(wbbVar2, 200L);
            }
        } else if (view instanceof fi4) {
            fi4 fi4Var = (fi4) view;
            fi4Var.c.b(0, false);
            fi4Var.h(-u2cVar.a, 0L, 0L, 0L, xi4.k3[((n2c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof sy9) {
            sy9 sy9Var = (sy9) view;
            sy9Var.a.b(0, false);
            sy9Var.L = str;
            sy9Var.d(false);
        }
    }

    public final void O() {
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
    public final boolean d(wh4 wh4Var) {
        if (wh4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            s67 s67Var = (s67) arrayList.get(i);
            if (s67Var != null && s67Var.e1() == wh4Var.b && s67.B0(s67Var.k) == wh4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void e() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        aVar.S(null, null);
    }

    @Override
    public final void h(s67 s67Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(s67Var)) {
            arrayList.add(s67Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.y();
        }
    }

    @Override
    public final void r(s67 s67Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = s67.B0(s67Var.k);
        boolean B = fh3.B(B0);
        u2c u2cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!fh3.D(B0)) {
            i = ((e) u2cVar).currentAccount;
            TLRPC.Chat N0 = ye7.t1(k5.a(i).a).N0(Long.valueOf(-B0));
            if (N0 != null && N0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -N0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", s67Var.e1());
        u2cVar.presentFragment(new zv1(bundle));
    }

    @Override
    public final boolean u() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.z();
    }
}
