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
public final class que extends tff implements tl4 {
    public final FrameLayout c0;
    public final kf9 d0;
    public final tb6 e0;
    public final pue f0;
    public joe g0;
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
    public final zab t0;
    public final pe9 u0;
    public boolean v0;
    public final ap0 w0;
    public final q19 x0;
    public final ArrayList y0;
    public final uue z0;

    public que(uue uueVar, Context context) {
        super(context, null);
        this.z0 = uueVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new q19(this, (byte) 22);
        kf9 kf9Var = new kf9(context, null);
        this.d0 = kf9Var;
        pue pueVar = new pue(this);
        this.f0 = pueVar;
        kf9Var.setAdapter(pueVar);
        tb6 tb6Var = new tb6();
        this.e0 = tb6Var;
        kf9Var.setLayoutManager(tb6Var);
        kf9Var.setOnItemClickListener(new i79(this, (byte) 27));
        kf9Var.setOnScrollListener(new hsa(this, (byte) 13));
        kp4 kp4Var = new kp4(context, null);
        kp4Var.setViewType(7);
        kp4Var.x = false;
        kp4Var.setUseHeaderOffset(true);
        zab zabVar = new zab(context, kp4Var, 1, null);
        this.t0 = zabVar;
        zabVar.d.setText(ki6.M0(2131747736, null));
        zabVar.e.setVisibility(8);
        zabVar.setVisibility(8);
        zabVar.addView(kp4Var, 0);
        zabVar.setAnimateLayoutChange(true);
        kf9Var.setEmptyView(zabVar);
        kf9Var.a2 = true;
        kf9Var.b2 = false;
        frameLayout.addView(zabVar);
        frameLayout.addView(kf9Var);
        N();
        pe9 pe9Var = new pe9(kf9Var, true);
        this.u0 = pe9Var;
        kf9Var.setItemsEnterAnimator(pe9Var);
        ap0 ap0Var = new ap0(this);
        this.w0 = ap0Var;
        setAdapter(ap0Var);
    }

    public final void L(String str) {
        int i;
        if (this.v0) {
            return;
        }
        n2e n2eVar = new n2e();
        uue uueVar = this.z0;
        n2eVar.peer = uueVar.getMessagesController().n1(-uueVar.a);
        n2eVar.filter = new bgc((byte) 2);
        n2eVar.limit = 20;
        n2eVar.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            n2eVar.offset_id = ((xa7) h50.g(1, arrayList)).j1();
        }
        this.v0 = true;
        i = ((e) uueVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(n2eVar, new ata(this, str, (byte) 20));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        uue uueVar = this.z0;
        int i2 = 0;
        if (view == frameLayout) {
            joe joeVar = this.g0;
            if (joeVar != null) {
                nm.r(joeVar);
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
                    ArrayList arrayList2 = uueVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((nue) arrayList2.get(i2)).c != null) {
                            arrayList.add(((nue) arrayList2.get(i2)).c);
                            ((nue) arrayList2.get(i2)).c.searchQuery = null;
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
                joe joeVar2 = new joe(this, str, (byte) 4);
                this.g0 = joeVar2;
                nm.i3(joeVar2, 200L);
            }
        } else if (view instanceof ul4) {
            ul4 ul4Var = (ul4) view;
            ul4Var.c.b(0, false);
            ul4Var.h(-uueVar.a, 0L, 0L, 0L, mm4.n3[((oue) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
        } else if (view instanceof e4a) {
            e4a e4aVar = (e4a) view;
            e4aVar.a.b(0, false);
            e4aVar.O = str;
            e4aVar.d(false);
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
    public final boolean b(nl4 nl4Var) {
        if (nl4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            xa7 xa7Var = (xa7) arrayList.get(i);
            if (xa7Var != null && xa7Var.j1() == nl4Var.b && xa7.E0(xa7Var.k) == nl4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void g() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        aVar.W(null, null);
    }

    @Override
    public final void i(xa7 xa7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(xa7Var)) {
            arrayList.add(xa7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.C();
        }
    }

    @Override
    public final void m(xa7 xa7Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = xa7.E0(xa7Var.k);
        boolean B = fj3.B(E0);
        uue uueVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (!fj3.D(E0)) {
            i = ((e) uueVar).currentAccount;
            tub O0 = gj7.w1(j5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        } else {
            bundle.putLong("user_id", E0);
        }
        bundle.putInt("message_id", xa7Var.j1());
        uueVar.presentFragment(new yv1(bundle));
    }

    @Override
    public final boolean q() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.D();
    }
}
