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
public final class hic extends p3d implements oo4 {
    public final FrameLayout c0;
    public final bn9 d0;
    public final ug6 e0;
    public final gic f0;
    public hob g0;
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
    public final rkb t0;
    public final fm9 u0;
    public boolean v0;
    public final ap0 w0;
    public final zzb x0;
    public final ArrayList y0;
    public final lic z0;

    public hic(lic licVar, Context context) {
        super(context, null);
        this.z0 = licVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new zzb(this, (byte) 3);
        bn9 bn9Var = new bn9(context, null);
        this.d0 = bn9Var;
        gic gicVar = new gic(this);
        this.f0 = gicVar;
        bn9Var.setAdapter(gicVar);
        ug6 ug6Var = new ug6();
        this.e0 = ug6Var;
        bn9Var.setLayoutManager(ug6Var);
        bn9Var.setOnItemClickListener(new fj9(this, (byte) 26));
        bn9Var.setOnScrollListener(new kgb(this, (byte) 8));
        js4 js4Var = new js4(context, null);
        js4Var.setViewType(7);
        js4Var.x = false;
        js4Var.setUseHeaderOffset(true);
        rkb rkbVar = new rkb(context, js4Var, 1, null);
        this.t0 = rkbVar;
        rkbVar.d.setText(on6.M0(2131747777, null));
        rkbVar.e.setVisibility(8);
        rkbVar.setVisibility(8);
        rkbVar.addView(js4Var, 0);
        rkbVar.setAnimateLayoutChange(true);
        bn9Var.setEmptyView(rkbVar);
        bn9Var.a2 = true;
        bn9Var.b2 = false;
        frameLayout.addView(rkbVar);
        frameLayout.addView(bn9Var);
        N();
        fm9 fm9Var = new fm9(bn9Var, true);
        this.u0 = fm9Var;
        bn9Var.setItemsEnterAnimator(fm9Var);
        ap0 ap0Var = new ap0(this);
        this.w0 = ap0Var;
        setAdapter(ap0Var);
    }

    public final void L(String str) {
        int i;
        if (this.v0) {
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        lic licVar = this.z0;
        tL_messages_search.peer = licVar.getMessagesController().j1(-licVar.a);
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.limit = 20;
        tL_messages_search.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            tL_messages_search.offset_id = ((ug7) y40.g(1, arrayList)).f1();
        }
        this.v0 = true;
        i = ((e) licVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_search, new x9b(this, str, (byte) 17));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        lic licVar = this.z0;
        int i2 = 0;
        if (view == frameLayout) {
            hob hobVar = this.g0;
            if (hobVar != null) {
                cm.r(hobVar);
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
                    ArrayList arrayList2 = licVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((eic) arrayList2.get(i2)).c != null) {
                            arrayList.add(((eic) arrayList2.get(i2)).c);
                            ((eic) arrayList2.get(i2)).c.searchQuery = null;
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
                hob hobVar2 = new hob(this, str, (byte) 29);
                this.g0 = hobVar2;
                cm.g3(hobVar2, 200L);
            }
        } else if (view instanceof po4) {
            po4 po4Var = (po4) view;
            po4Var.c.b(0, false);
            po4Var.h(-licVar.a, 0L, 0L, 0L, jp4.o3[((fic) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
        } else if (view instanceof rca) {
            rca rcaVar = (rca) view;
            rcaVar.a.b(0, false);
            rcaVar.O = str;
            rcaVar.d(false);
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
    public final boolean b(ho4 ho4Var) {
        if (ho4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            ug7 ug7Var = (ug7) arrayList.get(i);
            if (ug7Var != null && ug7Var.f1() == ho4Var.b && ug7.B0(ug7Var.k) == ho4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void c() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        aVar.U(null, null);
    }

    @Override
    public final void g(ug7 ug7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(ug7Var)) {
            arrayList.add(ug7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.A();
        }
    }

    @Override
    public final void h(ug7 ug7Var) {
        int i;
        Bundle bundle = new Bundle();
        long B0 = ug7.B0(ug7Var.k);
        boolean B = gl3.B(B0);
        lic licVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (!gl3.D(B0)) {
            i = ((e) licVar).currentAccount;
            TLRPC.Chat M0 = ep7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        } else {
            bundle.putLong("user_id", B0);
        }
        bundle.putInt("message_id", ug7Var.f1());
        licVar.presentFragment(new zw1(bundle));
    }

    @Override
    public final boolean k() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.B();
    }
}
