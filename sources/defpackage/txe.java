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
public final class txe extends qjf implements ul4 {
    public final FrameLayout c0;
    public final ch9 d0;
    public final xb6 e0;
    public final sxe f0;
    public lne g0;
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
    public final scb t0;
    public final hg9 u0;
    public boolean v0;
    public final ap0 w0;
    public final h39 x0;
    public final ArrayList y0;
    public final xxe z0;

    public txe(xxe xxeVar, Context context) {
        super(context, null);
        this.z0 = xxeVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new h39(this, (byte) 22);
        ch9 ch9Var = new ch9(context, null);
        this.d0 = ch9Var;
        sxe sxeVar = new sxe(this);
        this.f0 = sxeVar;
        ch9Var.setAdapter(sxeVar);
        xb6 xb6Var = new xb6();
        this.e0 = xb6Var;
        ch9Var.setLayoutManager(xb6Var);
        ch9Var.setOnItemClickListener(new c99(this, (byte) 27));
        ch9Var.setOnScrollListener(new aua(this, (byte) 13));
        lp4 lp4Var = new lp4(context, null);
        lp4Var.setViewType(7);
        lp4Var.x = false;
        lp4Var.setUseHeaderOffset(true);
        scb scbVar = new scb(context, lp4Var, 1, null);
        this.t0 = scbVar;
        scbVar.d.setText(fj6.M0(2131747703, null));
        scbVar.e.setVisibility(8);
        scbVar.setVisibility(8);
        scbVar.addView(lp4Var, 0);
        scbVar.setAnimateLayoutChange(true);
        ch9Var.setEmptyView(scbVar);
        ch9Var.a2 = true;
        ch9Var.b2 = false;
        frameLayout.addView(scbVar);
        frameLayout.addView(ch9Var);
        N();
        hg9 hg9Var = new hg9(ch9Var, true);
        this.u0 = hg9Var;
        ch9Var.setItemsEnterAnimator(hg9Var);
        ap0 ap0Var = new ap0(this);
        this.w0 = ap0Var;
        setAdapter(ap0Var);
    }

    public final void L(String str) {
        int i;
        if (this.v0) {
            return;
        }
        k5e k5eVar = new k5e();
        xxe xxeVar = this.z0;
        k5eVar.peer = xxeVar.getMessagesController().n1(-xxeVar.a);
        k5eVar.filter = new tic((byte) 2);
        k5eVar.limit = 20;
        k5eVar.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            k5eVar.offset_id = ((dc7) h50.g(1, arrayList)).j1();
        }
        this.v0 = true;
        i = ((e) xxeVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(k5eVar, new sua(this, str, (byte) 21));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        xxe xxeVar = this.z0;
        int i2 = 0;
        if (view == frameLayout) {
            lne lneVar = this.g0;
            if (lneVar != null) {
                nm.r(lneVar);
                this.g0 = null;
            }
            this.v0 = false;
            this.s0 = false;
            ArrayList arrayList = this.i0;
            arrayList.clear();
            this.j0.clear();
            N();
            if (TextUtils.isEmpty(str)) {
                this.r0 = false;
                arrayList.clear();
                while (true) {
                    ArrayList arrayList2 = xxeVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((qxe) arrayList2.get(i2)).c != null) {
                            arrayList.add(((qxe) arrayList2.get(i2)).c);
                            ((qxe) arrayList2.get(i2)).c.searchQuery = null;
                        }
                        i2++;
                    } else {
                        N();
                        return;
                    }
                }
            } else {
                N();
                this.r0 = true;
                this.t0.e(true, true);
                lne lneVar2 = new lne(this, str, (byte) 9);
                this.g0 = lneVar2;
                nm.i3(lneVar2, 200L);
            }
        } else if (view instanceof vl4) {
            vl4 vl4Var = (vl4) view;
            vl4Var.c.b(0, false);
            vl4Var.h(-xxeVar.a, 0L, 0L, 0L, nm4.n3[((rxe) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
        } else if (view instanceof z5a) {
            z5a z5aVar = (z5a) view;
            z5aVar.a.b(0, false);
            z5aVar.O = str;
            z5aVar.d(false);
        }
    }

    public final void N() {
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
    public final boolean b(ol4 ol4Var) {
        if (ol4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            dc7 dc7Var = (dc7) arrayList.get(i);
            if (dc7Var != null && dc7Var.j1() == ol4Var.b && dc7.E0(dc7Var.k) == ol4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void g() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        aVar.X(null, null);
    }

    @Override
    public final void i(dc7 dc7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(dc7Var)) {
            arrayList.add(dc7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.C();
        }
    }

    @Override
    public final void m(dc7 dc7Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = dc7.E0(dc7Var.k);
        boolean B = gj3.B(E0);
        xxe xxeVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (!gj3.D(E0)) {
            i = ((e) xxeVar).currentAccount;
            bxb O0 = mk7.w1(j5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        } else {
            bundle.putLong("user_id", E0);
        }
        bundle.putInt("message_id", dc7Var.j1());
        xxeVar.presentFragment(new yv1(bundle));
    }

    @Override
    public final boolean q() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.D();
    }
}
