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
public final class cjc extends o4d implements up4 {
    public final FrameLayout c0;
    public final un9 d0;
    public final bi6 e0;
    public final bjc f0;
    public wbc g0;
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
    public final plb t0;
    public final zm9 u0;
    public boolean v0;
    public final zp0 w0;
    public final ef9 x0;
    public final ArrayList y0;
    public final gjc z0;

    public cjc(gjc gjcVar, Context context) {
        super(context, null);
        this.z0 = gjcVar;
        this.h0 = "empty";
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.y0 = new ArrayList();
        FrameLayout frameLayout = new FrameLayout(context);
        this.c0 = frameLayout;
        this.x0 = new ef9(this, (byte) 23);
        un9 un9Var = new un9(context, null);
        this.d0 = un9Var;
        bjc bjcVar = new bjc(this);
        this.f0 = bjcVar;
        un9Var.setAdapter(bjcVar);
        bi6 bi6Var = new bi6();
        this.e0 = bi6Var;
        un9Var.setLayoutManager(bi6Var);
        un9Var.setOnItemClickListener(new nf9(this, (byte) 27));
        un9Var.setOnScrollListener(new wbb(this, (byte) 9));
        nt4 nt4Var = new nt4(context, null);
        nt4Var.setViewType(7);
        nt4Var.x = false;
        nt4Var.setUseHeaderOffset(true);
        plb plbVar = new plb(context, nt4Var, 1, null);
        this.t0 = plbVar;
        plbVar.d.setText(uo6.M0(2131747736, null));
        plbVar.e.setVisibility(8);
        plbVar.setVisibility(8);
        plbVar.addView(nt4Var, 0);
        plbVar.setAnimateLayoutChange(true);
        un9Var.setEmptyView(plbVar);
        un9Var.a2 = true;
        un9Var.b2 = false;
        frameLayout.addView(plbVar);
        frameLayout.addView(un9Var);
        N();
        zm9 zm9Var = new zm9(un9Var, true);
        this.u0 = zm9Var;
        un9Var.setItemsEnterAnimator(zm9Var);
        zp0 zp0Var = new zp0(this);
        this.w0 = zp0Var;
        setAdapter(zp0Var);
    }

    public final void L(String str) {
        int i;
        if (this.v0) {
            return;
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        gjc gjcVar = this.z0;
        tLMethod_messages_search.peer = gjcVar.getMessagesController().n1(-gjcVar.a);
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tLMethod_messages_search.limit = 20;
        tLMethod_messages_search.q = str;
        ArrayList arrayList = this.j0;
        if (!arrayList.isEmpty()) {
            tLMethod_messages_search.offset_id = ((qh7) y50.g(1, arrayList)).i1();
        }
        this.v0 = true;
        i = ((e) gjcVar).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_search, new g3b(this, str, (byte) 20));
    }

    public final void M(View view, int i, String str, boolean z) {
        this.h0 = str;
        FrameLayout frameLayout = this.c0;
        gjc gjcVar = this.z0;
        int i2 = 0;
        if (view == frameLayout) {
            wbc wbcVar = this.g0;
            if (wbcVar != null) {
                cn.r(wbcVar);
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
                    ArrayList arrayList2 = gjcVar.b;
                    if (i2 < arrayList2.size()) {
                        if (((zic) arrayList2.get(i2)).c != null) {
                            arrayList.add(((zic) arrayList2.get(i2)).c);
                            ((zic) arrayList2.get(i2)).c.searchQuery = null;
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
                wbc wbcVar2 = new wbc(this, str, (byte) 5);
                this.g0 = wbcVar2;
                cn.h3(wbcVar2, 200L);
            }
        } else if (view instanceof vp4) {
            vp4 vp4Var = (vp4) view;
            vp4Var.c.b(0, false);
            vp4Var.h(-gjcVar.a, 0L, 0L, 0L, nq4.n3[((ajc) ((ArrayList) this.w0.b).get(i)).b], false, str, z);
        } else if (view instanceof gda) {
            gda gdaVar = (gda) view;
            gdaVar.a.b(0, false);
            gdaVar.O = str;
            gdaVar.d(false);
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
    public final boolean b(mp4 mp4Var) {
        if (mp4Var == null) {
            return false;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y0;
            if (i >= arrayList.size()) {
                return false;
            }
            qh7 qh7Var = (qh7) arrayList.get(i);
            if (qh7Var != null && qh7Var.i1() == mp4Var.b && qh7.E0(qh7Var.k) == mp4Var.a) {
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
    public final void g(qh7 qh7Var, View view, int i) {
        a aVar;
        ArrayList arrayList = this.y0;
        if (!arrayList.remove(qh7Var)) {
            arrayList.add(qh7Var);
        }
        if (arrayList.isEmpty()) {
            aVar = ((e) this.z0).actionBar;
            aVar.D();
        }
    }

    @Override
    public final void k(qh7 qh7Var) {
        int i;
        Bundle bundle = new Bundle();
        long E0 = qh7.E0(qh7Var.k);
        boolean B = im3.B(E0);
        gjc gjcVar = this.z0;
        if (B) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (!im3.D(E0)) {
            i = ((e) gjcVar).currentAccount;
            TLRPC.Chat O0 = cq7.w1(k5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        } else {
            bundle.putLong("user_id", E0);
        }
        bundle.putInt("message_id", qh7Var.i1());
        gjcVar.presentFragment(new wx1(bundle));
    }

    @Override
    public final boolean r() {
        a aVar;
        aVar = ((e) this.z0).actionBar;
        return aVar.E();
    }
}
