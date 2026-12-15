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
public final class o9c extends vsc implements vk4 {
    public final FrameLayout W;
    public final ag9 a0;
    public final lb6 b0;
    public final n9c c0;
    public zrb d0;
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
    public final tcb q0;
    public final ef9 r0;
    public boolean s0;
    public final ko0 t0;
    public final hx8 u0;
    public final ArrayList v0;
    public final s9c w0;

    public o9c(s9c s9cVar, Context context) {
        super(context, null);
        this.w0 = s9cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new hx8(this, (byte) 25);
        ag9 ag9Var = new ag9(context, null);
        this.a0 = ag9Var;
        n9c n9cVar = new n9c(this);
        this.c0 = n9cVar;
        ag9Var.setAdapter(n9cVar);
        lb6 lb6Var = new lb6();
        this.b0 = lb6Var;
        ag9Var.setLayoutManager(lb6Var);
        ag9Var.setOnItemClickListener(new dc9(this, (byte) 26));
        ag9Var.setOnScrollListener(new k8b(this, (byte) 8));
        oo4 oo4Var = new oo4(context, null);
        oo4Var.setViewType(7);
        oo4Var.x = false;
        oo4Var.setUseHeaderOffset(true);
        tcb tcbVar = new tcb(context, oo4Var, 1, null);
        this.q0 = tcbVar;
        tcbVar.d.setText(fi6.M0(2131747813, null));
        tcbVar.e.setVisibility(8);
        tcbVar.setVisibility(8);
        tcbVar.addView(oo4Var, 0);
        tcbVar.setAnimateLayoutChange(true);
        ag9Var.setEmptyView(tcbVar);
        ag9Var.X1 = true;
        ag9Var.Y1 = false;
        frameLayout.addView(tcbVar);
        frameLayout.addView(ag9Var);
        N();
        ef9 ef9Var = new ef9(ag9Var, true);
        this.r0 = ef9Var;
        ag9Var.setItemsEnterAnimator(ef9Var);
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
        s9c s9cVar = this.w0;
        tL_messages_search.peer = s9cVar.getMessagesController().j1(-s9cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((xa7) o40.h(1, arrayList)).f1();
        }
        this.s0 = true;
        i = ((e) s9cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new q2b(this, str, (byte) 16));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        s9c s9cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            zrb zrbVar = this.d0;
            if (zrbVar != null) {
                bm.r(zrbVar);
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
                    ArrayList arrayList2 = s9cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((l9c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((l9c) arrayList2.get(i2)).c);
                            ((l9c) arrayList2.get(i2)).c.searchQuery = null;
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
                zrb zrbVar2 = new zrb(this, str, (byte) 13);
                this.d0 = zrbVar2;
                bm.g3(zrbVar2, 200L);
            }
        } else if (view instanceof wk4) {
            wk4 wk4Var = (wk4) view;
            wk4Var.c.b(0, false);
            wk4Var.h(-s9cVar.a, 0L, 0L, 0L, pl4.l3[((m9c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof u4a) {
            u4a u4aVar = (u4a) view;
            u4aVar.a.b(0, false);
            u4aVar.L = str;
            u4aVar.d(false);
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
    public final boolean b(ok4 ok4Var) {
        if (ok4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            xa7 xa7Var = (xa7) arrayList.get(i);
            if (xa7Var != null && xa7Var.f1() == ok4Var.b && xa7.B0(xa7Var.k) == ok4Var.a) {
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
    public final void i(xa7 xa7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(xa7Var)) {
            arrayList.add(xa7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void p(xa7 xa7Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = xa7.B0(xa7Var.k);
        boolean B = ri3.B(B0);
        s9c s9cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!ri3.D(B0)) {
            i = ((e) s9cVar).currentAccount;
            TLRPC.Chat M0 = ij7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", xa7Var.f1());
        s9cVar.presentFragment(new gw1(bundle));
    }

    @Override
    public final boolean u() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.C();
    }
}
