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
public final class f2c extends mlc implements uh4 {
    public final FrameLayout W;
    public final l99 a0;
    public final a66 b0;
    public final d2c c0;
    public pbb d0;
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
    public final o5b q0;
    public final q89 r0;
    public boolean s0;
    public final bn0 t0;
    public final us8 u0;
    public final ArrayList v0;
    public final k2c w0;

    public f2c(k2c k2cVar, Context context) {
        super(context, null);
        this.w0 = k2cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new us8(this, (byte) 23);
        l99 l99Var = new l99(context, null);
        this.a0 = l99Var;
        d2c d2cVar = new d2c(this);
        this.c0 = d2cVar;
        l99Var.setAdapter(d2cVar);
        a66 a66Var = new a66();
        this.b0 = a66Var;
        l99Var.setLayoutManager(a66Var);
        l99Var.setOnItemClickListener(new b69(this, (byte) 25));
        l99Var.setOnScrollListener(new v6b(this, (byte) 5));
        pl4 pl4Var = new pl4(context, null);
        pl4Var.setViewType(7);
        pl4Var.x = false;
        pl4Var.setUseHeaderOffset(true);
        o5b o5bVar = new o5b(context, pl4Var, 1, null);
        this.q0 = o5bVar;
        o5bVar.d.setText(sc6.M0(2131747890, null));
        o5bVar.e.setVisibility(8);
        o5bVar.setVisibility(8);
        o5bVar.addView(pl4Var, 0);
        o5bVar.setAnimateLayoutChange(true);
        l99Var.setEmptyView(o5bVar);
        l99Var.X1 = true;
        l99Var.Y1 = false;
        frameLayout.addView(o5bVar);
        frameLayout.addView(l99Var);
        O();
        q89 q89Var = new q89(l99Var, true);
        this.r0 = q89Var;
        l99Var.setItemsEnterAnimator(q89Var);
        bn0 bn0Var = new bn0(this);
        this.t0 = bn0Var;
        setAdapter(bn0Var);
    }

    public final void M(String str) {
        int i;
        if (this.s0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        k2c k2cVar = this.w0;
        tL_messages_search.peer = k2cVar.getMessagesController().j1(-k2cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((y57) b00.g(1, arrayList)).e1();
        }
        this.s0 = true;
        i = ((e) k2cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new tua(this, str, (byte) 17));
    }

    public final void N(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        k2c k2cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            pbb pbbVar = this.d0;
            if (pbbVar != null) {
                gl.r(pbbVar);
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
                    ArrayList arrayList2 = k2cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((b2c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((b2c) arrayList2.get(i2)).c);
                            ((b2c) arrayList2.get(i2)).c.searchQuery = null;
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
                pbb pbbVar2 = new pbb(this, str, (byte) 20);
                this.d0 = pbbVar2;
                gl.e3(pbbVar2, 200L);
            }
        } else if (view instanceof vh4) {
            vh4 vh4Var = (vh4) view;
            vh4Var.c.b(0, false);
            vh4Var.h(-k2cVar.a, 0L, 0L, 0L, oi4.k3[((c2c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof ky9) {
            ky9 ky9Var = (ky9) view;
            ky9Var.a.b(0, false);
            ky9Var.L = str;
            ky9Var.d(false);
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
    public final boolean d(nh4 nh4Var) {
        if (nh4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            y57 y57Var = (y57) arrayList.get(i);
            if (y57Var != null && y57Var.e1() == nh4Var.b && y57.B0(y57Var.k) == nh4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void e() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        aVar.R(null, null);
    }

    @Override
    public final void h(y57 y57Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(y57Var)) {
            arrayList.add(y57Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.y();
        }
    }

    @Override
    public final void r(y57 y57Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = y57.B0(y57Var.k);
        boolean B = fg3.B(B0);
        k2c k2cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!fg3.D(B0)) {
            i = ((e) k2cVar).currentAccount;
            TLRPC.Chat M0 = ce7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", y57Var.e1());
        k2cVar.presentFragment(new cv1(bundle));
    }

    @Override
    public final boolean u() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.z();
    }
}
