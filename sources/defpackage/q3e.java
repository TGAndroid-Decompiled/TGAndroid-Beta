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
public final class q3e extends fpe implements np4 {
    public final FrameLayout c0;
    public final oo9 d0;
    public final xh6 e0;
    public final p3e f0;
    public rud g0;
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
    public final hmb t0;
    public final tn9 u0;
    public boolean v0;
    public final wp0 w0;
    public final zl8 x0;
    public final ArrayList y0;
    public final u3e z0;

    public q3e(u3e u3eVar, Context context) {
        super(context, null);
        this.z0 = u3eVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new zl8(this, (byte) 29);
        oo9 oo9Var = new oo9(context, null);
        this.d0 = oo9Var;
        p3e p3eVar = new p3e(this);
        this.f0 = p3eVar;
        oo9Var.setAdapter(p3eVar);
        xh6 xh6Var = new xh6();
        this.e0 = xh6Var;
        oo9Var.setLayoutManager(xh6Var);
        oo9Var.setOnItemClickListener(new ig9(this, (byte) 27));
        oo9Var.setOnScrollListener(new ncb(this, (byte) 9));
        it4 it4Var = new it4(context, null);
        it4Var.setViewType(7);
        it4Var.x = false;
        it4Var.setUseHeaderOffset(true);
        hmb hmbVar = new hmb(context, it4Var, 1, null);
        this.t0 = hmbVar;
        hmbVar.d.setText(qo6.M0(2131747736, null));
        hmbVar.e.setVisibility(8);
        hmbVar.setVisibility(8);
        hmbVar.addView(it4Var, 0);
        hmbVar.setAnimateLayoutChange(true);
        oo9Var.setEmptyView(hmbVar);
        oo9Var.a2 = true;
        oo9Var.b2 = false;
        frameLayout.addView(hmbVar);
        frameLayout.addView(oo9Var);
        N();
        tn9 tn9Var = new tn9(oo9Var, true);
        this.u0 = tn9Var;
        oo9Var.setItemsEnterAnimator(tn9Var);
        wp0 wp0Var = new wp0(this);
        this.w0 = wp0Var;
        setAdapter(wp0Var);
    }

    public final void L(String str) {
        int i;
        if (this.v0) {
            return;
        }
        pad padVar = new pad();
        u3e u3eVar = this.z0;
        padVar.peer = u3eVar.getMessagesController().n1(-u3eVar.a);
        padVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        padVar.limit = 20;
        padVar.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            padVar.offset_id = ((vh7) w50.g(1, arrayList)).i1();
        }
        this.v0 = true;
        i = ((e) u3eVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(padVar, new x3b(this, str, (byte) 21));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        u3e u3eVar = this.z0;
        int i2 = 0;
        if (view == frameLayout) {
            rud rudVar = this.g0;
            if (rudVar != null) {
                an.r(rudVar);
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
                    ArrayList arrayList2 = u3eVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((n3e) arrayList2.get(i2)).c != null) {
                            arrayList.add(((n3e) arrayList2.get(i2)).c);
                            ((n3e) arrayList2.get(i2)).c.searchQuery = null;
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
                rud rudVar2 = new rud(this, str, (byte) 7);
                this.g0 = rudVar2;
                an.i3(rudVar2, 200L);
            }
        } else if (view instanceof op4) {
            op4 op4Var = (op4) view;
            op4Var.c.b(0, false);
            op4Var.h(-u3eVar.a, 0L, 0L, 0L, gq4.n3[((o3e) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
        } else if (view instanceof yda) {
            yda ydaVar = (yda) view;
            ydaVar.a.b(0, false);
            ydaVar.O = str;
            ydaVar.d(false);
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
    public final boolean b(gp4 gp4Var) {
        if (gp4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            vh7 vh7Var = (vh7) arrayList.get(i);
            if (vh7Var != null && vh7Var.i1() == gp4Var.b && vh7.E0(vh7Var.k) == gp4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void c() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        aVar.W(null, null);
    }

    @Override
    public final void l(vh7 vh7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(vh7Var)) {
            arrayList.add(vh7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.C();
        }
    }

    @Override
    public final void p(vh7 vh7Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = vh7.E0(vh7Var.k);
        boolean B = dm3.B(E0);
        u3e u3eVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (!dm3.D(E0)) {
            i = ((e) u3eVar).currentAccount;
            TLRPC.Chat O0 = kq7.w1(k5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        } else {
            bundle.putLong("user_id", E0);
        }
        bundle.putInt("message_id", vh7Var.i1());
        u3eVar.presentFragment(new rx1(bundle));
    }

    @Override
    public final boolean z() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.D();
    }
}
