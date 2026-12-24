package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class mkc extends z5d implements wp4 {
    public final FrameLayout c0;
    public final uo9 d0;
    public final di6 e0;
    public final lkc f0;
    public y9c g0;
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
    public final omb t0;
    public final zn9 u0;
    public boolean v0;
    public final aq0 w0;
    public final eg9 x0;
    public final ArrayList y0;
    public final qkc z0;

    public mkc(qkc qkcVar, Context context) {
        super(context, null);
        this.z0 = qkcVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new eg9(this, (byte) 23);
        uo9 uo9Var = new uo9(context, null);
        this.d0 = uo9Var;
        lkc lkcVar = new lkc(this);
        this.f0 = lkcVar;
        uo9Var.setAdapter(lkcVar);
        di6 di6Var = new di6();
        this.e0 = di6Var;
        uo9Var.setLayoutManager(di6Var);
        uo9Var.setOnItemClickListener(new ng9(this, (byte) 27));
        uo9Var.setOnScrollListener(new ucb(this, (byte) 9));
        pt4 pt4Var = new pt4(context, null);
        pt4Var.setViewType(7);
        pt4Var.x = false;
        pt4Var.setUseHeaderOffset(true);
        omb ombVar = new omb(context, pt4Var, 1, null);
        this.t0 = ombVar;
        ombVar.d.setText(xo6.M0(2131747733, null));
        ombVar.e.setVisibility(8);
        ombVar.setVisibility(8);
        ombVar.addView(pt4Var, 0);
        ombVar.setAnimateLayoutChange(true);
        uo9Var.setEmptyView(ombVar);
        uo9Var.a2 = true;
        uo9Var.b2 = false;
        frameLayout.addView(ombVar);
        frameLayout.addView(uo9Var);
        N();
        zn9 zn9Var = new zn9(uo9Var, true);
        this.u0 = zn9Var;
        uo9Var.setItemsEnterAnimator(zn9Var);
        aq0 aq0Var = new aq0(this);
        this.w0 = aq0Var;
        setAdapter(aq0Var);
    }

    public final void L(String str) {
        int i;
        if (this.v0) {
            return;
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        qkc qkcVar = this.z0;
        tLMethod_messages_search.peer = qkcVar.getMessagesController().m1(-qkcVar.a);
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tLMethod_messages_search.limit = 20;
        tLMethod_messages_search.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            tLMethod_messages_search.offset_id = ((fi7) y50.g(1, arrayList)).i1();
        }
        this.v0 = true;
        i = ((e) qkcVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_search, new f4b(this, str, (byte) 21));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        qkc qkcVar = this.z0;
        int i2 = 0;
        if (view == frameLayout) {
            y9c y9cVar = this.g0;
            if (y9cVar != null) {
                cn.r(y9cVar);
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
                    ArrayList arrayList2 = qkcVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((jkc) arrayList2.get(i2)).c != null) {
                            arrayList.add(((jkc) arrayList2.get(i2)).c);
                            ((jkc) arrayList2.get(i2)).c.searchQuery = null;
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
                y9c y9cVar2 = new y9c(this, str, (byte) 9);
                this.g0 = y9cVar2;
                cn.h3(y9cVar2, 200L);
            }
        } else if (view instanceof xp4) {
            xp4 xp4Var = (xp4) view;
            xp4Var.c.b(0, false);
            xp4Var.h(-qkcVar.a, 0L, 0L, 0L, pq4.n3[((kkc) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
        } else if (view instanceof gea) {
            gea geaVar = (gea) view;
            geaVar.a.b(0, false);
            geaVar.O = str;
            geaVar.d(false);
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
    public final boolean b(op4 op4Var) {
        if (op4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            fi7 fi7Var = (fi7) arrayList.get(i);
            if (fi7Var != null && fi7Var.i1() == op4Var.b && fi7.E0(fi7Var.k) == op4Var.a) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final void c() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        aVar.V(null, null);
    }

    @Override
    public final void g(fi7 fi7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(fi7Var)) {
            arrayList.add(fi7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.C();
        }
    }

    @Override
    public final void k(fi7 fi7Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = fi7.E0(fi7Var.k);
        boolean B = km3.B(E0);
        qkc qkcVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (!km3.D(E0)) {
            i = ((e) qkcVar).currentAccount;
            TLRPC.Chat N0 = pq7.v1(k5.a(i).a).N0(Long.valueOf(-E0));
            if (N0 != null && N0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -N0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        } else {
            bundle.putLong("user_id", E0);
        }
        bundle.putInt("message_id", fi7Var.i1());
        qkcVar.presentFragment(new yx1(bundle));
    }

    @Override
    public final boolean r() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.D();
    }
}
