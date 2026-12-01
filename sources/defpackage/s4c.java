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
public final class s4c extends xnc implements zi4 {
    public final FrameLayout W;
    public final tb9 a0;
    public final b86 b0;
    public final q4c c0;
    public sdb d0;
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
    public final z7b q0;
    public final xa9 r0;
    public boolean s0;
    public final mn0 t0;
    public final wm8 u0;
    public final ArrayList v0;
    public final w4c w0;

    public s4c(w4c w4cVar, Context context) {
        super(context, null);
        this.w0 = w4cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new wm8(this, (byte) 23);
        tb9 tb9Var = new tb9(context, null);
        this.a0 = tb9Var;
        q4c q4cVar = new q4c(this);
        this.c0 = q4cVar;
        tb9Var.setAdapter(q4cVar);
        b86 b86Var = new b86();
        this.b0 = b86Var;
        tb9Var.setLayoutManager(b86Var);
        tb9Var.setOnItemClickListener(new k89(this, (byte) 25));
        tb9Var.setOnScrollListener(new w5b(this, (byte) 6));
        sm4 sm4Var = new sm4(context, null);
        sm4Var.setViewType(7);
        sm4Var.x = false;
        sm4Var.setUseHeaderOffset(true);
        z7b z7bVar = new z7b(context, sm4Var, 1, null);
        this.q0 = z7bVar;
        z7bVar.d.setText(ve6.M0(2131747890, null));
        z7bVar.e.setVisibility(8);
        z7bVar.setVisibility(8);
        z7bVar.addView(sm4Var, 0);
        z7bVar.setAnimateLayoutChange(true);
        tb9Var.setEmptyView(z7bVar);
        tb9Var.X1 = true;
        tb9Var.Y1 = false;
        frameLayout.addView(z7bVar);
        frameLayout.addView(tb9Var);
        N();
        xa9 xa9Var = new xa9(tb9Var, true);
        this.r0 = xa9Var;
        tb9Var.setItemsEnterAnimator(xa9Var);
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
        w4c w4cVar = this.w0;
        tL_messages_search.peer = w4cVar.getMessagesController().j1(-w4cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((a87) m00.g(1, arrayList)).e1();
        }
        this.s0 = true;
        i = ((e) w4cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new fxa(this, str, (byte) 17));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        w4c w4cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            sdb sdbVar = this.d0;
            if (sdbVar != null) {
                gl.r(sdbVar);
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
                    ArrayList arrayList2 = w4cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((o4c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((o4c) arrayList2.get(i2)).c);
                            ((o4c) arrayList2.get(i2)).c.searchQuery = null;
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
                sdb sdbVar2 = new sdb(this, str, (byte) 21);
                this.d0 = sdbVar2;
                gl.e3(sdbVar2, 200L);
            }
        } else if (view instanceof aj4) {
            aj4 aj4Var = (aj4) view;
            aj4Var.c.b(0, false);
            aj4Var.h(-w4cVar.a, 0L, 0L, 0L, sj4.k3[((p4c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof t0a) {
            t0a t0aVar = (t0a) view;
            t0aVar.a.b(0, false);
            t0aVar.L = str;
            t0aVar.d(false);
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
    public final boolean f(si4 si4Var) {
        if (si4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            a87 a87Var = (a87) arrayList.get(i);
            if (a87Var != null && a87Var.e1() == si4Var.b && a87.B0(a87Var.k) == si4Var.a) {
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
    public final void s(a87 a87Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(a87Var)) {
            arrayList.add(a87Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.B();
        }
    }

    @Override
    public final void w(a87 a87Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = a87.B0(a87Var.k);
        boolean B = bh3.B(B0);
        w4c w4cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!bh3.D(B0)) {
            i = ((e) w4cVar).currentAccount;
            TLRPC.Chat M0 = fg7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", a87Var.e1());
        w4cVar.presentFragment(new ov1(bundle));
    }
}
