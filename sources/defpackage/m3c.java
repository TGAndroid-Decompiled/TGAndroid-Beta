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
public final class m3c extends umc implements bi4 {
    public final FrameLayout W;
    public final ra9 a0;
    public final e76 b0;
    public final k3c c0;
    public pcb d0;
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
    public final u6b q0;
    public final w99 r0;
    public boolean s0;
    public final bn0 t0;
    public final du8 u0;
    public final ArrayList v0;
    public final r3c w0;

    public m3c(r3c r3cVar, Context context) {
        super(context, null);
        this.w0 = r3cVar;
        this.e0 = "empty";
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.v0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        this.u0 = new du8(this, (byte) 21);
        ra9 ra9Var = new ra9(context, null);
        this.a0 = ra9Var;
        k3c k3cVar = new k3c(this);
        this.c0 = k3cVar;
        ra9Var.setAdapter(k3cVar);
        e76 e76Var = new e76();
        this.b0 = e76Var;
        ra9Var.setLayoutManager(e76Var);
        ra9Var.setOnItemClickListener(new h79(this, (byte) 25));
        ra9Var.setOnScrollListener(new c8b(this, (byte) 5));
        ul4 ul4Var = new ul4(context, null);
        ul4Var.setViewType(7);
        ul4Var.x = false;
        ul4Var.setUseHeaderOffset(true);
        u6b u6bVar = new u6b(context, ul4Var, 1, null);
        this.q0 = u6bVar;
        u6bVar.d.setText(xd6.M0(2131747890, null));
        u6bVar.e.setVisibility(8);
        u6bVar.setVisibility(8);
        u6bVar.addView(ul4Var, 0);
        u6bVar.setAnimateLayoutChange(true);
        ra9Var.setEmptyView(u6bVar);
        ra9Var.X1 = true;
        ra9Var.Y1 = false;
        frameLayout.addView(u6bVar);
        frameLayout.addView(ra9Var);
        O();
        w99 w99Var = new w99(ra9Var, true);
        this.r0 = w99Var;
        ra9Var.setItemsEnterAnimator(w99Var);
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
        r3c r3cVar = this.w0;
        tL_messages_search.peer = r3cVar.getMessagesController().j1(-r3cVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((a77) b00.g(1, arrayList)).e1();
        }
        this.s0 = true;
        i = ((e) r3cVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new bwa(this, str, (byte) 17));
    }

    public final void N(View view, int i, String str, boolean z) {
        this.e0 = str;
        FrameLayout frameLayout = this.W;
        r3c r3cVar = this.w0;
        int i2 = 0;
        if (view == frameLayout) {
            pcb pcbVar = this.d0;
            if (pcbVar != null) {
                hl.r(pcbVar);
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
                    ArrayList arrayList2 = r3cVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((i3c) arrayList2.get(i2)).c != null) {
                            arrayList.add(((i3c) arrayList2.get(i2)).c);
                            ((i3c) arrayList2.get(i2)).c.searchQuery = null;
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
                pcb pcbVar2 = new pcb(this, str, (byte) 21);
                this.d0 = pcbVar2;
                hl.e3(pcbVar2, 200L);
            }
        } else if (view instanceof ci4) {
            ci4 ci4Var = (ci4) view;
            ci4Var.c.b(0, false);
            ci4Var.h(-r3cVar.a, 0L, 0L, 0L, vi4.k3[((j3c) ((ArrayList) this.t0.b).get(i)).b], false, str, z);
        } else if (view instanceof rz9) {
            rz9 rz9Var = (rz9) view;
            rz9Var.a.b(0, false);
            rz9Var.L = str;
            rz9Var.d(false);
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
    public final boolean d(th4 th4Var) {
        if (th4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.v0;
            if (i >= arrayList.size()) {
                return false;
            }
            a77 a77Var = (a77) arrayList.get(i);
            if (a77Var != null && a77Var.e1() == th4Var.b && a77.B0(a77Var.k) == th4Var.a) {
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
    public final void h(a77 a77Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.v0;
        if (!arrayList.remove(a77Var)) {
            arrayList.add(a77Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.w0).actionBar;
            aVar.x();
        }
    }

    @Override
    public final void r(a77 a77Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = a77.B0(a77Var.k);
        boolean B = ig3.B(B0);
        r3c r3cVar = this.w0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!ig3.D(B0)) {
            i = ((e) r3cVar).currentAccount;
            TLRPC.Chat M0 = ef7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", a77Var.e1());
        r3cVar.presentFragment(new cv1(bundle));
    }

    @Override
    public final boolean u() {
        a aVar;
        aVar = ((e) this.w0).actionBar;
        return aVar.y();
    }
}
