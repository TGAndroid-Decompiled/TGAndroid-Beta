package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.NumberTextView;
public abstract class i8a extends owc implements uk4, tw7, vp5 {
    public f8a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public t7 E0;
    public t7 F0;
    public t7 G0;
    public t7 H0;
    public s6 I0;
    public w6a J0;
    public final int K0;
    public boolean L0;
    public final om3 M0;
    public String N0;
    public lk4 O0;
    public final vk4 P0;
    public int Q0;
    public boolean R0;
    public final mnd S0;
    public final int T0;
    public int U0;
    public final long V0;
    public final io0 W;
    public int W0;
    public int X0;
    public xcd Y0;
    public sm0 Z0;
    public final FrameLayout a0;
    public final r6a b0;
    public final v7a c0;
    public final qe3 d0;
    public final b8a e0;
    public final cc6 f0;
    public final fh9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final v7a j0;
    public final cc6 k0;
    public final bi9 l0;
    public final d8a m0;
    public final FrameLayout n0;
    public final v7a o0;
    public final cc6 p0;
    public final bi9 q0;
    public final w7a r0;
    public final zt8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final v7a v0;
    public final cc6 w0;
    public final bi9 x0;
    public final z7a y0;
    public ImageView z0;

    public i8a(Activity activity, om3 om3Var, int i, int i2, int i3, long j, mnd mndVar) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = znc.t0;
        this.K0 = i8;
        this.U0 = 0;
        this.T0 = i3;
        this.V0 = j;
        this.M0 = om3Var;
        this.S0 = mndVar;
        qe3 qe3Var = new qe3();
        this.d0 = qe3Var;
        qe3Var.c = (short) 150;
        qe3Var.e = (short) 350;
        qe3Var.f = (short) 0;
        qe3Var.g = (short) 0;
        qe3Var.d = (short) 0;
        qe3Var.i = new OvershootInterpolator(1.1f);
        qe3Var.o = a73.h;
        ul3 ul3Var = (ul3) this;
        this.e0 = new b8a(ul3Var, activity, om3Var, i, i2, qe3Var, om3Var.G, om3Var, activity);
        if (i2 == 15) {
            ArrayList o3 = om3Var.o3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < o3.size(); i9 = odf.c(i9, 1, ((TLRPC.Dialog) o3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        r6a r6aVar = new r6a((byte) 2, activity, ul3Var);
        this.b0 = r6aVar;
        r6aVar.setItemAnimator(this.d0);
        r6aVar.setPivotY(0.0f);
        r6aVar.setClipToPadding(false);
        r6aVar.setAdapter(this.e0);
        r6aVar.setVerticalScrollBarEnabled(true);
        r6aVar.setInstantClick(true);
        if (wi6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        r6aVar.setVerticalScrollbarPosition(i4);
        cc6 cc6Var = new cc6(1, false);
        this.f0 = cc6Var;
        r6aVar.setLayoutManager(cc6Var);
        r6aVar.X1 = true;
        r6aVar.Y1 = false;
        r6aVar.setOnScrollListener(new x7a(ul3Var, om3Var, (byte) 2));
        r6aVar.J0(new gx9(ul3Var, (byte) 14));
        vk4 vk4Var = new vk4(this.M0);
        this.P0 = vk4Var;
        cv cvVar = vk4Var.b;
        cvVar.setClipToPadding(false);
        cvVar.l(new a8a(ul3Var, (byte) 1));
        cvVar.J0(new gx9(ul3Var, (byte) 14));
        vk4Var.setUiCallback(this);
        vk4Var.setVisibility(8);
        vk4Var.setChatPreviewDelegate(mndVar);
        po4 po4Var = new po4(activity, null);
        po4Var.setViewType(1);
        v7a v7aVar = new v7a(ul3Var, activity, po4Var, (byte) 2);
        this.c0 = v7aVar;
        v7aVar.d.setText(wi6.M0(2131747764, null));
        v7aVar.e.setVisibility(8);
        v7aVar.setVisibility(8);
        v7aVar.addView(po4Var, 0);
        v7aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(v7aVar);
        frameLayout.addView(r6aVar);
        frameLayout.addView(vk4Var);
        r6aVar.setEmptyView(v7aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        c8a c8aVar = new c8a(ul3Var);
        c8aVar.m = false;
        c8aVar.C = false;
        a73 a73Var = a73.h;
        c8aVar.o(a73Var);
        c8aVar.n(350L);
        bi9 bi9Var = new bi9(activity, null);
        this.l0 = bi9Var;
        bi9Var.setItemAnimator(c8aVar);
        bi9Var.setPivotY(0.0f);
        bi9Var.setVerticalScrollBarEnabled(true);
        bi9Var.setInstantClick(true);
        if (wi6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        bi9Var.setVerticalScrollbarPosition(i5);
        cc6 cc6Var2 = new cc6(1, false);
        this.k0 = cc6Var2;
        bi9Var.setLayoutManager(cc6Var2);
        bi9Var.X1 = true;
        bi9Var.Y1 = false;
        bi9Var.setClipToPadding(false);
        po4 po4Var2 = new po4(activity, null);
        po4Var2.setViewType(1);
        v7a v7aVar2 = new v7a(ul3Var, activity, po4Var2, (byte) 3);
        this.j0 = v7aVar2;
        v7aVar2.d.setText(wi6.M0(2131747764, null));
        v7aVar2.e.setVisibility(8);
        v7aVar2.setVisibility(8);
        v7aVar2.addView(po4Var2, 0);
        v7aVar2.e(true, false);
        frameLayout2.addView(v7aVar2);
        frameLayout2.addView(bi9Var);
        bi9Var.setEmptyView(v7aVar2);
        d8a d8aVar = new d8a(ul3Var, bi9Var, activity, this.K0, i3, om3Var);
        this.m0 = d8aVar;
        bi9Var.setAdapter(d8aVar);
        bi9Var.setOnScrollListener(new x7a(ul3Var, om3Var, (byte) 3));
        bi9Var.J0(new gx9(ul3Var, (byte) 14));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        u7a u7aVar = new u7a(ul3Var);
        u7aVar.m = false;
        u7aVar.C = false;
        u7aVar.o(a73Var);
        u7aVar.n(350L);
        bi9 bi9Var2 = new bi9(activity, null);
        this.q0 = bi9Var2;
        bi9Var2.setItemAnimator(u7aVar);
        bi9Var2.setPivotY(0.0f);
        bi9Var2.setClipToPadding(false);
        bi9Var2.setVerticalScrollBarEnabled(true);
        bi9Var2.setInstantClick(true);
        if (wi6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        bi9Var2.setVerticalScrollbarPosition(i6);
        cc6 cc6Var3 = new cc6(1, false);
        this.p0 = cc6Var3;
        bi9Var2.setLayoutManager(cc6Var3);
        bi9Var2.X1 = true;
        bi9Var2.Y1 = false;
        po4 po4Var3 = new po4(activity, null);
        po4Var3.setViewType(1);
        v7a v7aVar3 = new v7a(ul3Var, activity, po4Var3, (byte) 0);
        this.o0 = v7aVar3;
        v7aVar3.d.setText(wi6.M0(2131747764, null));
        v7aVar3.e.setVisibility(8);
        v7aVar3.setVisibility(8);
        v7aVar3.addView(po4Var3, 0);
        v7aVar3.e(true, false);
        frameLayout3.addView(v7aVar3);
        frameLayout3.addView(bi9Var2);
        bi9Var2.setEmptyView(v7aVar3);
        w7a w7aVar = new w7a(ul3Var, bi9Var2, activity, this.K0, i3);
        this.r0 = w7aVar;
        bi9Var2.setAdapter(w7aVar);
        bi9Var2.setOnScrollListener(new x7a(ul3Var, om3Var, (byte) 0));
        bi9Var2.J0(new gx9(ul3Var, (byte) 14));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        y7a y7aVar = new y7a(ul3Var);
        y7aVar.m = false;
        y7aVar.C = false;
        y7aVar.o(a73Var);
        y7aVar.n(350L);
        bi9 bi9Var3 = new bi9(activity, null);
        this.x0 = bi9Var3;
        bi9Var3.setItemAnimator(y7aVar);
        bi9Var3.setPivotY(0.0f);
        bi9Var3.setVerticalScrollBarEnabled(true);
        bi9Var3.setInstantClick(true);
        if (wi6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        bi9Var3.setVerticalScrollbarPosition(i7);
        cc6 cc6Var4 = new cc6(1, false);
        this.w0 = cc6Var4;
        bi9Var3.setLayoutManager(cc6Var4);
        bi9Var3.X1 = true;
        bi9Var3.Y1 = false;
        bi9Var3.setClipToPadding(false);
        po4 po4Var4 = new po4(activity, null);
        po4Var4.setViewType(1);
        v7a v7aVar4 = new v7a(ul3Var, activity, po4Var4, (byte) 1);
        this.v0 = v7aVar4;
        v7aVar4.d.setText(wi6.M0(2131747764, null));
        v7aVar4.e.setVisibility(8);
        v7aVar4.setVisibility(8);
        v7aVar4.addView(po4Var4, 0);
        v7aVar4.e(true, false);
        frameLayout4.addView(v7aVar4);
        frameLayout4.addView(bi9Var3);
        bi9Var3.setEmptyView(v7aVar4);
        z7a z7aVar = new z7a(ul3Var, bi9Var3, activity, this.K0);
        this.y0 = z7aVar;
        bi9Var3.setAdapter(z7aVar);
        bi9Var3.setOnScrollListener(new x7a(ul3Var, om3Var, (byte) 1));
        bi9Var3.J0(new gx9(ul3Var, (byte) 14));
        this.g0 = new fh9(r6aVar, true);
        zt8 zt8Var = new zt8(activity, om3Var);
        this.s0 = zt8Var;
        pmc pmcVar = zt8Var.c;
        pmcVar.setClipToPadding(false);
        pmcVar.l(new a8a(ul3Var, (byte) 0));
        pmcVar.J0(new gx9(ul3Var, (byte) 14));
        io0 io0Var = new io0(ul3Var);
        this.W = io0Var;
        setAdapter(io0Var);
    }

    public static zv1 M(int i, fc7 fc7Var) {
        Bundle bundle = new Bundle();
        long E0 = fc7.E0(fc7Var.k);
        if (qi3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (qi3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat M0 = pk7.u1(k5.a(i).a).M0(Long.valueOf(-E0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", fc7Var.i1());
        return new zv1(bundle);
    }

    public static void Q(FrameLayout frameLayout, bi9 bi9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            bi9Var.y1(0, i, 0, i2);
        } else {
            bi9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bi9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            ewc ewcVar = this.N;
            if (ewcVar != null && ewcVar.getCurrentTabId() != 0) {
                this.N.f(0, 0);
            }
            b8a b8aVar = this.e0;
            if (b8aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((ml4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                b8aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            io0 io0Var = this.W;
            ArrayList arrayList = (ArrayList) io0Var.b;
            if (i2 < ((ArrayList) io0Var.b).size()) {
                if (((h8a) arrayList.get(i2)).a == 3 && ((h8a) arrayList.get(i2)).b == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean O() {
        int i = this.K0;
        if (!znc.h(i).p() && !pk7.u1(i).P3()) {
            for (fc7 fc7Var : this.C0.values()) {
                if (fc7Var.I0() != null && fc7Var.I0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void P(View view, int i, String str, boolean z) {
        long j;
        long j2;
        boolean z2;
        boolean z3;
        v7a v7aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        v7a v7aVar2 = this.c0;
        if (isEmpty) {
            v7aVar2.e.setVisibility(8);
        } else {
            v7aVar2.e.setVisibility(0);
            v7aVar2.e.setText(wi6.a0(null, null, 2131747762, str));
        }
        b8a b8aVar = this.e0;
        wl3 wl3Var = b8aVar.V;
        if (wl3Var != null) {
            j = wl3Var.a();
        } else {
            j = 0;
        }
        if (i == 0) {
            j2 = 0;
        } else {
            j2 = j;
        }
        int i2 = 0;
        int i3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            ArrayList arrayList = this.D0;
            if (i2 >= arrayList.size()) {
                break;
            }
            ml4 ml4Var = (ml4) arrayList.get(i2);
            byte b = ml4Var.d;
            if (b == 4) {
                TLObject tLObject = ml4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !bf2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) ml4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                kl4 kl4Var = ml4Var.g;
                long j6 = kl4Var.b;
                j5 = kl4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        z7a z7aVar = this.y0;
        z7aVar.getClass();
        if (bm5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            pk7.u1(this.K0).L0(0L);
            d8a d8aVar = this.m0;
            bi9 bi9Var = d8aVar.d;
            ArrayList arrayList2 = d8aVar.T;
            ArrayList arrayList3 = d8aVar.U;
            ArrayList arrayList4 = d8aVar.V;
            uf3 uf3Var = d8aVar.f0;
            d8aVar.X();
            if (!TextUtils.equals(str, d8aVar.e0)) {
                d8aVar.e0 = str;
                bm.r(uf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(d8aVar.e0);
                ArrayList arrayList5 = d8aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    d8aVar.O(true);
                    d8aVar.d0++;
                    z9 = false;
                    d8aVar.Z = false;
                    d8aVar.a0 = false;
                    d8aVar.b0 = false;
                    d8aVar.c0 = 0;
                    if (bi9Var != null) {
                        bi9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    bm.h3(uf3Var, 1000L);
                    d8aVar.Z = true;
                    d8aVar.a0 = true;
                    d8aVar.O(true);
                    if (bi9Var != null) {
                        z9 = false;
                        bi9Var.B0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            w7a w7aVar = this.r0;
            bi9 bi9Var2 = w7aVar.d;
            bn3 bn3Var = w7aVar.i0;
            if (TextUtils.equals(str, w7aVar.h0)) {
                z8 = false;
            } else {
                w7aVar.h0 = str;
                bm.r(bn3Var);
                boolean isEmpty3 = TextUtils.isEmpty(w7aVar.h0);
                ArrayList arrayList6 = w7aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    w7aVar.O(true);
                    w7aVar.g0++;
                    z8 = false;
                    w7aVar.c0 = false;
                    w7aVar.d0 = false;
                    w7aVar.e0 = false;
                    w7aVar.f0 = 0;
                    if (bi9Var2 != null) {
                        bi9Var2.B0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    bm.h3(bn3Var, 1000L);
                    w7aVar.c0 = true;
                    w7aVar.d0 = true;
                    w7aVar.O(true);
                    if (bi9Var2 != null) {
                        bi9Var2.B0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                w7aVar.W();
            }
        } else {
            zt8 zt8Var = this.s0;
            if (view == zt8Var) {
                pmc pmcVar = zt8Var.c;
                ArrayList arrayList7 = zt8Var.n;
                if (!TextUtils.equals(zt8Var.x, str)) {
                    if (zt8Var.L >= 0) {
                        ConnectionsManager.getInstance(zt8Var.b).cancelRequest(zt8Var.L, true);
                        zt8Var.L = -1;
                    }
                    zt8Var.w = false;
                    zt8Var.I.setLoading(false);
                    zt8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        zt8Var.r = 0;
                        z7 = true;
                        zt8Var.M++;
                        zt8Var.s = false;
                        arrayList7.clear();
                        zt8Var.a(false);
                    } else {
                        z7 = true;
                        zt8Var.b(str);
                        zt8Var.r = 0;
                        zt8Var.M++;
                        zt8Var.s = false;
                        arrayList7.clear();
                    }
                    zt8Var.d();
                    pmcVar.B0(0);
                    pmcVar.g3.O(z7);
                }
            } else if (view == this.u0) {
                if (bm5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    z7aVar.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                vk4 vk4Var = this.P0;
                if ((i4 == 0 && this.V0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    b8aVar.T(i3, str);
                    b8aVar.B0 = this.O0;
                    vk4Var.animate().setListener(null).cancel();
                    vk4Var.i(null, false);
                    if (z) {
                        if (b8aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        v7aVar2.e(!z5, false);
                        if (b8aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        v7aVar2.e(z6, false);
                    } else if (!b8aVar.M()) {
                        if (b8aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        v7aVar2.e(z4, true);
                    }
                    if (z) {
                        vk4Var.setVisibility(8);
                    } else if (vk4Var.getVisibility() != 8) {
                        vk4Var.animate().alpha(0.0f).setListener(new o29(this, (byte) 12)).setDuration(150L).start();
                    }
                    vk4Var.setTag(null);
                    v7aVar = v7aVar2;
                } else {
                    boolean z10 = true;
                    vk4Var.setTag(1);
                    vk4Var.i(this.O0, false);
                    vk4Var.animate().setListener(null).cancel();
                    if (z) {
                        vk4Var.setVisibility(0);
                        vk4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (vk4Var.getVisibility() != 0) {
                            vk4Var.setVisibility(0);
                            vk4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        vk4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    v7aVar = v7aVar2;
                    this.P0.h(j2, this.V0, j4, j5, null, i3, str, z3);
                    v7aVar.setVisibility(8);
                }
                v7aVar.b(this.Q0, false);
                vk4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof vk4) {
                    vk4 vk4Var2 = (vk4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vk4Var2.setUseFromUserAsAvatar(z2);
                    vk4Var2.c.b(this.Q0, false);
                    vk4Var2.h(j2, this.V0, j7, j8, ol4.k3[((h8a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof w6a) {
                    w6a w6aVar = (w6a) view;
                    w6aVar.a.b(this.Q0, false);
                    w6aVar.L = str;
                    w6aVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        ai9 ai9Var;
        ai9 ai9Var2;
        ai9 ai9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        wl3 wl3Var;
        int i4;
        if (this.B0 != z) {
            om3 om3Var = this.M0;
            if (z) {
                if (!om3Var.getActionBar().C()) {
                    if (!om3Var.getActionBar().d("search_view_pager")) {
                        this.I0 = om3Var.getActionBar().t("search_view_pager");
                        if (om3Var.X) {
                            ImageView imageView = new ImageView(getContext());
                            this.z0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.z0.setImageDrawable(new pe0(true));
                            r1c.s(this.z0, p0c.s8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = p0c.t8;
                            r1c.R(imageView2, p0c.d0(p0c.v0(null, i5, false), 1, -1), null, r1c.M(i5), null);
                            this.z0.setOnClickListener(new aw8(this, (byte) 22));
                            this.I0.addView(this.z0, n6f.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(bm.o());
                        f8a f8aVar = this.A0;
                        int i6 = p0c.s8;
                        d0a d0aVar = new d0a((byte) 23);
                        d0a d0aVar2 = new d0a((byte) 24);
                        int P = r1c.P(i6, -1, 0, 0.0f, null);
                        d0aVar2.d(P, f8aVar);
                        l1c w = r1c.w(101, f8aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = d0aVar;
                        w.o = d0aVar2;
                        w.m = false;
                        w.g = P;
                        s6 s6Var = this.I0;
                        f8a f8aVar2 = this.A0;
                        if (om3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        s6Var.addView(f8aVar2, n6f.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new s52((byte) 19));
                        t7 g = this.I0.g(203, 2131230882, bm.M(54.0f), wi6.M0(2131754796, null));
                        this.E0 = g;
                        if (g.getIconView() != null) {
                            r1c.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.g(200, 2131232238, bm.M(54.0f), wi6.M0(2131754873, null));
                        this.G0 = this.I0.g(201, 2131232179, bm.M(54.0f), wi6.M0(2131750538, null));
                        this.H0 = this.I0.g(202, 2131232122, bm.M(54.0f), wi6.M0(2131751554, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                b8a b8aVar = this.e0;
                if (b8aVar != null && (wl3Var = b8aVar.V) != null && wl3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A0.getLayoutParams();
                if (om3Var.X) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = bm.M(i2 + i3);
                f8a f8aVar3 = this.A0;
                f8aVar3.setLayoutParams(f8aVar3.getLayoutParams());
            }
            if (om3Var.getActionBar().getBackButton() != null && (om3Var.getActionBar().getBackButton().getDrawable() instanceof r97)) {
                pe0 pe0Var = new pe0(false);
                om3Var.getActionBar().setBackButtonDrawable(pe0Var);
                pe0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                bm.x1(om3Var.getParentActivity().getCurrentFocus());
                om3Var.getActionBar().U(null, null);
                this.A0.a(hashMap.size(), false);
                t7 t7Var = this.E0;
                if (O()) {
                    i = 0;
                } else {
                    i = 8;
                }
                t7Var.setVisibility(i);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            om3Var.getActionBar().B();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof vk4) && (ai9Var3 = ((vk4) getChildAt(i7)).d) != null) {
                    ai9Var3.f();
                }
                if (getChildAt(i7) instanceof w6a) {
                    ((w6a) getChildAt(i7)).d(true);
                }
            }
            vk4 vk4Var = this.P0;
            if (vk4Var != null && (ai9Var2 = vk4Var.d) != null) {
                ai9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof vk4) && (ai9Var = ((vk4) view).d) != null) {
                    ai9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        o(false);
        ewc ewcVar = this.N;
        if (ewcVar != null) {
            ewcVar.b();
        }
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        erbVar.b = true;
    }

    @Override
    public final boolean b(nk4 nk4Var) {
        return this.C0.containsKey(nk4Var);
    }

    @Override
    public final void c() {
        R(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.l3;
        boolean z = false;
        d8a d8aVar = this.m0;
        if (i == i3) {
            if (pk7.u1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            d8aVar.X();
            d8aVar.O(true);
        } else if (i != xw7.A1 && i != xw7.r) {
            if (i == xw7.X0) {
                this.r0.O(true);
            } else if (i == xw7.F5) {
                Object obj = objArr[0];
                z7a z7aVar = this.y0;
                if (obj == z7aVar.T) {
                    z7aVar.O(true);
                }
            }
        } else {
            d8aVar.X();
            d8aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                bi9 bi9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        bi9Var = this.b0;
                    } else if (view == this.i0) {
                        bi9Var = this.l0;
                    } else if (view == this.n0) {
                        bi9Var = this.q0;
                    } else if (view == this.u0) {
                        bi9Var = this.x0;
                    } else {
                        w6a w6aVar = this.J0;
                        if (view == w6aVar) {
                            bi9Var = w6aVar.b;
                        } else {
                            zt8 zt8Var = this.s0;
                            if (view == zt8Var) {
                                bi9Var = zt8Var.c;
                            } else if (view instanceof vk4) {
                                bi9Var = ((vk4) view).b;
                            }
                        }
                    }
                }
                if (bi9Var != null) {
                    dm0.a(bi9Var, canvas, rectF, bi9Var, this);
                }
                if (view == frameLayout) {
                    vk4 vk4Var = this.P0;
                    if (vk4Var.getVisibility() == 0) {
                        cv cvVar = vk4Var.b;
                        dm0.a(cvVar, canvas, rectF, cvVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final void f(fc7 fc7Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        nk4 nk4Var = new nk4(fc7Var.i1(), fc7.E0(fc7Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(nk4Var)) {
            hashMap.remove(nk4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(nk4Var, fc7Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            R(false);
        } else {
            this.A0.a(hashMap.size(), true);
            t7 t7Var = this.F0;
            if (t7Var != null) {
                if (hashMap.size() == 1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                t7Var.setVisibility(i3);
            }
            if (this.E0 != null) {
                boolean O = O();
                if (O) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    r1c.x(this, animatedVectorDrawable, p0c.s8, null, PorterDuff.Mode.SRC_IN);
                    if (O) {
                        animatedVectorDrawable.start();
                    } else {
                        animatedVectorDrawable.reset();
                    }
                }
            }
            if (this.H0 != null) {
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((fc7) hashMap.get((nk4) it.next())).Q) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                t7 t7Var2 = this.H0;
                if (!z) {
                    i4 = 8;
                }
                t7Var2.setVisibility(i4);
            }
        }
        if (view instanceof jqa) {
            ((jqa) view).b(hashMap.containsKey(nk4Var), true);
        } else if (view instanceof oua) {
            ((oua) view).b(i, hashMap.containsKey(nk4Var), true);
        } else if (view instanceof mqa) {
            ((mqa) view).f(hashMap.containsKey(nk4Var), true);
        } else if (view instanceof fqa) {
            ((fqa) view).e(hashMap.containsKey(nk4Var), true);
        } else if (view instanceof jz2) {
            ((jz2) view).c(hashMap.containsKey(nk4Var), true);
        } else if (view instanceof ii3) {
            ((ii3) view).b0(hashMap.containsKey(nk4Var), true);
        }
    }

    public s6 getActionMode() {
        return this.I0;
    }

    public ArrayList<ml4> getCurrentSearchFilters() {
        return this.D0;
    }

    public w6a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.T0;
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.E0;
    }

    public nwc getTabsView() {
        return this.N;
    }

    @Override
    public final void h(fc7 fc7Var) {
        this.M0.presentFragment(M(this.K0, fc7Var));
        R(false);
    }

    @Override
    public final boolean m() {
        return this.B0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xcd xcdVar = this.Y0;
        if (xcdVar != null) {
            xcdVar.a();
            this.Y0 = null;
        }
        xcd xcdVar2 = new xcd(xw7.f(this.K0), this);
        xcdVar2.b(xw7.l3);
        xcdVar2.b(xw7.A1);
        xcdVar2.b(xw7.r);
        xcdVar2.b(xw7.X0);
        xcdVar2.b(xw7.F5);
        this.Y0 = xcdVar2;
        this.h0 = true;
        d8a d8aVar = this.m0;
        if (d8aVar != null) {
            d8aVar.O(false);
        }
        w7a w7aVar = this.r0;
        if (w7aVar != null) {
            w7aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        xcd xcdVar = this.Y0;
        if (xcdVar != null) {
            xcdVar.a();
            this.Y0 = null;
        }
    }

    @Override
    public final void r() {
        this.M0.E3();
    }

    public void setBlurredBackgroundDrawableFactory(sm0 sm0Var) {
        this.Z0 = sm0Var;
    }

    public void setFilteredSearchViewDelegate(lk4 lk4Var) {
        this.O0 = lk4Var;
    }

    public void setKeyboardHeight(int i) {
        boolean z;
        this.Q0 = i;
        if (getVisibility() == 0 && getAlpha() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof vk4) {
                ((vk4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof w6a) {
                ((w6a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.i0) {
                this.j0.b(i, z);
            }
        }
    }

    @Override
    public void setPosition(int i) {
        if (i < 0) {
            return;
        }
        super.setPosition(i);
        this.h.clear();
        ewc ewcVar = this.N;
        if (ewcVar != null) {
            ewcVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        boolean z;
        b8a b8aVar = this.e0;
        vk4 vk4Var = this.P0;
        if (i == 0) {
            if (vk4Var.getVisibility() == 0) {
                vk4Var.i(this.O0, false);
                b8aVar.B0 = null;
            } else {
                vk4Var.i(null, false);
                lk4 lk4Var = this.O0;
                b8aVar.B0 = lk4Var;
                if (lk4Var != null) {
                    ((sj3) lk4Var).h(false, null, b8aVar.z0, b8aVar.A0);
                }
            }
        } else if (view instanceof vk4) {
            if (i2 == 0 && vk4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((vk4) view).i(this.O0, z);
        }
        if (view2 instanceof vk4) {
            ((vk4) view2).i(null, false);
            return;
        }
        b8aVar.B0 = null;
        vk4Var.i(null, false);
    }
}
