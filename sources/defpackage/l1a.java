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
import org.telegram.ui.Components.NumberTextView;
public abstract class l1a extends urf implements gj4, ss7, hm5 {
    public final rb9 A0;
    public final c1a B0;
    public ImageView C0;
    public i1a D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public t7 H0;
    public t7 I0;
    public t7 J0;
    public t7 K0;
    public t6 L0;
    public b0a M0;
    public final int N0;
    public boolean O0;
    public final jl3 P0;
    public String Q0;
    public zi4 R0;
    public final hj4 S0;
    public int T0;
    public boolean U0;
    public final rk3 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public r7g b1;
    public final to0 c0;
    public en0 c1;
    public final FrameLayout d0;
    public final u98 e0;
    public final y0a f0;
    public final ad3 g0;
    public final e1a h0;
    public final l86 i0;
    public final wa9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final y0a m0;
    public final l86 n0;
    public final rb9 o0;
    public final g1a p0;
    public final FrameLayout q0;
    public final y0a r0;
    public final l86 s0;
    public final rb9 t0;
    public final z0a u0;
    public final uo8 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final y0a y0;
    public final l86 z0;

    public l1a(Activity activity, jl3 jl3Var, int i, int i2, int i3, long j, rk3 rk3Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i8 = zhf.w0;
        this.N0 = i8;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = jl3Var;
        this.V0 = rk3Var;
        ad3 ad3Var = new ad3();
        this.g0 = ad3Var;
        ad3Var.c = (short) 150;
        ad3Var.e = (short) 350;
        ad3Var.f = (short) 0;
        ad3Var.g = (short) 0;
        ad3Var.d = (short) 0;
        ad3Var.i = new OvershootInterpolator(1.1f);
        ad3Var.o = t43.h;
        sk3 sk3Var = (sk3) this;
        this.h0 = new e1a(sk3Var, activity, jl3Var, i, i2, ad3Var, jl3Var.J, jl3Var, activity);
        if (i2 == 15) {
            ArrayList v3 = jl3Var.v3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < v3.size(); i9 = emg.f(i9, 1, ((qub) v3.get(i9)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        u98 u98Var = new u98((byte) 5, activity, sk3Var);
        this.e0 = u98Var;
        u98Var.setItemAnimator(this.g0);
        u98Var.setPivotY(0.0f);
        u98Var.setClipToPadding(false);
        u98Var.setAdapter(this.h0);
        u98Var.setVerticalScrollBarEnabled(true);
        u98Var.setInstantClick(true);
        if (rf6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        u98Var.setVerticalScrollbarPosition(i4);
        l86 l86Var = new l86(1, false);
        this.i0 = l86Var;
        u98Var.setLayoutManager(l86Var);
        u98Var.a2 = true;
        u98Var.b2 = false;
        u98Var.setOnScrollListener(new a1a(sk3Var, jl3Var, (byte) 2));
        u98Var.J0(new jj9(sk3Var, (byte) 23));
        hj4 hj4Var = new hj4(this.P0);
        this.S0 = hj4Var;
        pv pvVar = hj4Var.b;
        pvVar.setClipToPadding(false);
        pvVar.l(new d1a(sk3Var, (byte) 1));
        pvVar.J0(new jj9(sk3Var, (byte) 23));
        hj4Var.setUiCallback(this);
        hj4Var.setVisibility(8);
        hj4Var.setChatPreviewDelegate(rk3Var);
        zm4 zm4Var = new zm4(activity, null);
        zm4Var.setViewType(1);
        y0a y0aVar = new y0a(sk3Var, activity, zm4Var, (byte) 2);
        this.f0 = y0aVar;
        y0aVar.d.setText(rf6.M0(2131747703, null));
        y0aVar.e.setVisibility(8);
        y0aVar.setVisibility(8);
        y0aVar.addView(zm4Var, 0);
        y0aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(y0aVar);
        frameLayout.addView(u98Var);
        frameLayout.addView(hj4Var);
        u98Var.setEmptyView(y0aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        f1a f1aVar = new f1a(sk3Var);
        f1aVar.m = false;
        f1aVar.C = false;
        t43 t43Var = t43.h;
        f1aVar.o(t43Var);
        f1aVar.n(350L);
        rb9 rb9Var = new rb9(activity, null);
        this.o0 = rb9Var;
        rb9Var.setItemAnimator(f1aVar);
        rb9Var.setPivotY(0.0f);
        rb9Var.setVerticalScrollBarEnabled(true);
        rb9Var.setInstantClick(true);
        if (rf6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        rb9Var.setVerticalScrollbarPosition(i5);
        l86 l86Var2 = new l86(1, false);
        this.n0 = l86Var2;
        rb9Var.setLayoutManager(l86Var2);
        rb9Var.a2 = true;
        rb9Var.b2 = false;
        rb9Var.setClipToPadding(false);
        zm4 zm4Var2 = new zm4(activity, null);
        zm4Var2.setViewType(1);
        y0a y0aVar2 = new y0a(sk3Var, activity, zm4Var2, (byte) 3);
        this.m0 = y0aVar2;
        y0aVar2.d.setText(rf6.M0(2131747703, null));
        y0aVar2.e.setVisibility(8);
        y0aVar2.setVisibility(8);
        y0aVar2.addView(zm4Var2, 0);
        y0aVar2.e(true, false);
        frameLayout2.addView(y0aVar2);
        frameLayout2.addView(rb9Var);
        rb9Var.setEmptyView(y0aVar2);
        g1a g1aVar = new g1a(sk3Var, rb9Var, activity, this.N0, i3, jl3Var);
        this.p0 = g1aVar;
        rb9Var.setAdapter(g1aVar);
        rb9Var.setOnScrollListener(new a1a(sk3Var, jl3Var, (byte) 3));
        rb9Var.J0(new jj9(sk3Var, (byte) 23));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        x0a x0aVar = new x0a(sk3Var);
        x0aVar.m = false;
        x0aVar.C = false;
        x0aVar.o(t43Var);
        x0aVar.n(350L);
        rb9 rb9Var2 = new rb9(activity, null);
        this.t0 = rb9Var2;
        rb9Var2.setItemAnimator(x0aVar);
        rb9Var2.setPivotY(0.0f);
        rb9Var2.setClipToPadding(false);
        rb9Var2.setVerticalScrollBarEnabled(true);
        rb9Var2.setInstantClick(true);
        if (rf6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        rb9Var2.setVerticalScrollbarPosition(i6);
        l86 l86Var3 = new l86(1, false);
        this.s0 = l86Var3;
        rb9Var2.setLayoutManager(l86Var3);
        rb9Var2.a2 = true;
        rb9Var2.b2 = false;
        zm4 zm4Var3 = new zm4(activity, null);
        zm4Var3.setViewType(1);
        y0a y0aVar3 = new y0a(sk3Var, activity, zm4Var3, (byte) 0);
        this.r0 = y0aVar3;
        y0aVar3.d.setText(rf6.M0(2131747703, null));
        y0aVar3.e.setVisibility(8);
        y0aVar3.setVisibility(8);
        y0aVar3.addView(zm4Var3, 0);
        y0aVar3.e(true, false);
        frameLayout3.addView(y0aVar3);
        frameLayout3.addView(rb9Var2);
        rb9Var2.setEmptyView(y0aVar3);
        z0a z0aVar = new z0a(sk3Var, rb9Var2, activity, this.N0, i3);
        this.u0 = z0aVar;
        rb9Var2.setAdapter(z0aVar);
        rb9Var2.setOnScrollListener(new a1a(sk3Var, jl3Var, (byte) 0));
        rb9Var2.J0(new jj9(sk3Var, (byte) 23));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        b1a b1aVar = new b1a(sk3Var);
        b1aVar.m = false;
        b1aVar.C = false;
        b1aVar.o(t43Var);
        b1aVar.n(350L);
        rb9 rb9Var3 = new rb9(activity, null);
        this.A0 = rb9Var3;
        rb9Var3.setItemAnimator(b1aVar);
        rb9Var3.setPivotY(0.0f);
        rb9Var3.setVerticalScrollBarEnabled(true);
        rb9Var3.setInstantClick(true);
        if (rf6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        rb9Var3.setVerticalScrollbarPosition(i7);
        l86 l86Var4 = new l86(1, false);
        this.z0 = l86Var4;
        rb9Var3.setLayoutManager(l86Var4);
        rb9Var3.a2 = true;
        rb9Var3.b2 = false;
        rb9Var3.setClipToPadding(false);
        zm4 zm4Var4 = new zm4(activity, null);
        zm4Var4.setViewType(1);
        y0a y0aVar4 = new y0a(sk3Var, activity, zm4Var4, (byte) 1);
        this.y0 = y0aVar4;
        y0aVar4.d.setText(rf6.M0(2131747703, null));
        y0aVar4.e.setVisibility(8);
        y0aVar4.setVisibility(8);
        y0aVar4.addView(zm4Var4, 0);
        y0aVar4.e(true, false);
        frameLayout4.addView(y0aVar4);
        frameLayout4.addView(rb9Var3);
        rb9Var3.setEmptyView(y0aVar4);
        c1a c1aVar = new c1a(sk3Var, rb9Var3, activity, this.N0);
        this.B0 = c1aVar;
        rb9Var3.setAdapter(c1aVar);
        rb9Var3.setOnScrollListener(new a1a(sk3Var, jl3Var, (byte) 1));
        rb9Var3.J0(new jj9(sk3Var, (byte) 23));
        this.j0 = new wa9(u98Var, true);
        uo8 uo8Var = new uo8(activity, jl3Var);
        this.v0 = uo8Var;
        pgf pgfVar = uo8Var.c;
        pgfVar.setClipToPadding(false);
        pgfVar.l(new d1a(sk3Var, (byte) 0));
        pgfVar.J0(new jj9(sk3Var, (byte) 23));
        to0 to0Var = new to0(sk3Var);
        this.c0 = to0Var;
        setAdapter(to0Var);
    }

    public static wu1 L(int i, z77 z77Var) {
        Bundle bundle = new Bundle();
        long E0 = z77.E0(z77Var.k);
        if (nth.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (nth.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            iqb O0 = gg7.w1(l5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", z77Var.j1());
        return new wu1(bundle);
    }

    public static void P(FrameLayout frameLayout, rb9 rb9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            rb9Var.y1(0, i, 0, i2);
        } else {
            rb9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rb9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    @Override
    public final void H(z77 z77Var) {
        this.P0.presentFragment(L(this.N0, z77Var));
        Q(false);
    }

    public final void K() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            krf krfVar = this.Q;
            if (krfVar != null && krfVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            e1a e1aVar = this.h0;
            if (e1aVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((yj4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                e1aVar.T(i, str);
            }
        }
    }

    public final int M(int i) {
        int i2 = 0;
        while (true) {
            to0 to0Var = this.c0;
            ArrayList arrayList = (ArrayList) to0Var.b;
            if (i2 < ((ArrayList) to0Var.b).size()) {
                if (((k1a) arrayList.get(i2)).a == 3 && ((k1a) arrayList.get(i2)).b == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean N() {
        int i = this.N0;
        if (!zhf.h(i).p() && !gg7.w1(i).R3()) {
            for (z77 z77Var : this.F0.values()) {
                if (z77Var.I0() != null && z77Var.I0().size >= 157286400) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void O(View view, int i, String str, boolean z) {
        long j;
        long j2;
        boolean z2;
        boolean z3;
        y0a y0aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        y0a y0aVar2 = this.f0;
        if (isEmpty) {
            y0aVar2.e.setVisibility(8);
        } else {
            y0aVar2.e.setVisibility(0);
            y0aVar2.e.setText(rf6.a0(null, null, 2131747701, str));
        }
        e1a e1aVar = this.h0;
        nj3 nj3Var = e1aVar.Y;
        if (nj3Var != null) {
            j = nj3Var.a();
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
            ArrayList arrayList = this.G0;
            if (i2 >= arrayList.size()) {
                break;
            }
            yj4 yj4Var = (yj4) arrayList.get(i2);
            byte b = yj4Var.d;
            if (b == 4) {
                TLObject tLObject = yj4Var.f;
                if (tLObject instanceof s8d) {
                    j3 = ((s8d) tLObject).id;
                } else if ((tLObject instanceof iqb) && !gd2.Y((iqb) tLObject)) {
                    j3 = -((iqb) yj4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                wj4 wj4Var = yj4Var.g;
                long j6 = wj4Var.b;
                j5 = wj4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        c1a c1aVar = this.B0;
        c1aVar.getClass();
        if (c1a.Y(str, null) == null) {
            K();
        }
        if (view == this.l0) {
            gg7.w1(this.N0).N0(0L);
            g1a g1aVar = this.p0;
            rb9 rb9Var = g1aVar.d;
            ArrayList arrayList2 = g1aVar.W;
            ArrayList arrayList3 = g1aVar.X;
            ArrayList arrayList4 = g1aVar.Y;
            qb3 qb3Var = g1aVar.i0;
            g1aVar.X();
            if (!TextUtils.equals(str, g1aVar.h0)) {
                g1aVar.h0 = str;
                pm.r(qb3Var);
                boolean isEmpty2 = TextUtils.isEmpty(g1aVar.h0);
                ArrayList arrayList5 = g1aVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    g1aVar.O(true);
                    g1aVar.g0++;
                    z9 = false;
                    g1aVar.c0 = false;
                    g1aVar.d0 = false;
                    g1aVar.e0 = false;
                    g1aVar.f0 = 0;
                    if (rb9Var != null) {
                        rb9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    pm.i3(qb3Var, 1000L);
                    g1aVar.c0 = true;
                    g1aVar.d0 = true;
                    g1aVar.O(true);
                    if (rb9Var != null) {
                        z9 = false;
                        rb9Var.B0(0);
                    }
                }
                this.m0.b(this.T0, z9);
            }
            z9 = false;
            this.m0.b(this.T0, z9);
        } else if (view == this.q0) {
            z0a z0aVar = this.u0;
            rb9 rb9Var2 = z0aVar.d;
            xl3 xl3Var = z0aVar.l0;
            if (TextUtils.equals(str, z0aVar.k0)) {
                z8 = false;
            } else {
                z0aVar.k0 = str;
                pm.r(xl3Var);
                boolean isEmpty3 = TextUtils.isEmpty(z0aVar.k0);
                ArrayList arrayList6 = z0aVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    z0aVar.O(true);
                    z0aVar.j0++;
                    z8 = false;
                    z0aVar.f0 = false;
                    z0aVar.g0 = false;
                    z0aVar.h0 = false;
                    z0aVar.i0 = 0;
                    if (rb9Var2 != null) {
                        rb9Var2.B0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    pm.i3(xl3Var, 1000L);
                    z0aVar.f0 = true;
                    z0aVar.g0 = true;
                    z0aVar.O(true);
                    if (rb9Var2 != null) {
                        rb9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z8);
            if (TextUtils.isEmpty(str)) {
                z0aVar.W();
            }
        } else {
            uo8 uo8Var = this.v0;
            if (view == uo8Var) {
                pgf pgfVar = uo8Var.c;
                ArrayList arrayList7 = uo8Var.n;
                if (!TextUtils.equals(uo8Var.x, str)) {
                    if (uo8Var.O >= 0) {
                        ConnectionsManager.getInstance(uo8Var.b).cancelRequest(uo8Var.O, true);
                        uo8Var.O = -1;
                    }
                    uo8Var.w = false;
                    uo8Var.L.setLoading(false);
                    uo8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        uo8Var.r = 0;
                        z7 = true;
                        uo8Var.P++;
                        uo8Var.s = false;
                        arrayList7.clear();
                        uo8Var.a(false);
                    } else {
                        z7 = true;
                        uo8Var.b(str);
                        uo8Var.r = 0;
                        uo8Var.P++;
                        uo8Var.s = false;
                        arrayList7.clear();
                    }
                    uo8Var.d();
                    pgfVar.B0(0);
                    pgfVar.j3.O(z7);
                }
            } else if (view == this.x0) {
                if (c1a.Y(str, null) != null) {
                    if (z) {
                        this.z0.g1(0, 0);
                    }
                    c1aVar.Z(str);
                    this.y0.b(this.T0, false);
                }
            } else if (view == this.d0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                hj4 hj4Var = this.S0;
                if ((i4 == 0 && this.Y0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.O0 = false;
                    e1aVar.T(i3, str);
                    e1aVar.E0 = this.R0;
                    hj4Var.animate().setListener(null).cancel();
                    hj4Var.i(null, false);
                    if (z) {
                        if (e1aVar.H0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        y0aVar2.e(!z5, false);
                        if (e1aVar.H0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        y0aVar2.e(z6, false);
                    } else if (!e1aVar.M()) {
                        if (e1aVar.H0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        y0aVar2.e(z4, true);
                    }
                    if (z) {
                        hj4Var.setVisibility(8);
                    } else if (hj4Var.getVisibility() != 8) {
                        hj4Var.animate().alpha(0.0f).setListener(new bt8(this, (byte) 16)).setDuration(150L).start();
                    }
                    hj4Var.setTag(null);
                    y0aVar = y0aVar2;
                } else {
                    boolean z10 = true;
                    hj4Var.setTag(1);
                    hj4Var.i(this.R0, false);
                    hj4Var.animate().setListener(null).cancel();
                    if (z) {
                        hj4Var.setVisibility(0);
                        hj4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (hj4Var.getVisibility() != 0) {
                            hj4Var.setVisibility(0);
                            hj4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        hj4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    y0aVar = y0aVar2;
                    this.S0.h(j2, this.Y0, j4, j5, null, i3, str, z3);
                    y0aVar.setVisibility(8);
                }
                y0aVar.b(this.T0, false);
                hj4Var.c.b(this.T0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof hj4) {
                    hj4 hj4Var2 = (hj4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hj4Var2.setUseFromUserAsAvatar(z2);
                    hj4Var2.c.b(this.T0, false);
                    hj4Var2.h(j2, this.Y0, j7, j8, ak4.n3[((k1a) ((ArrayList) this.c0.b).get(i)).b], z11, str, z);
                } else if (view instanceof b0a) {
                    b0a b0aVar = (b0a) view;
                    b0aVar.a.b(this.T0, false);
                    b0aVar.O = str;
                    b0aVar.d(false);
                }
            }
        }
    }

    public final void Q(boolean z) {
        qb9 qb9Var;
        qb9 qb9Var2;
        qb9 qb9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        nj3 nj3Var;
        int i4;
        if (this.E0 != z) {
            jl3 jl3Var = this.P0;
            if (z) {
                if (!jl3Var.getActionBar().D()) {
                    if (!jl3Var.getActionBar().e("search_view_pager")) {
                        this.L0 = jl3Var.getActionBar().v("search_view_pager");
                        if (jl3Var.a0) {
                            ImageView imageView = new ImageView(getContext());
                            this.C0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.C0.setImageDrawable(new ze0(true));
                            bwe.s(this.C0, ave.s8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.C0;
                            int i5 = ave.t8;
                            bwe.R(imageView2, ave.d0(ave.v0(null, i5, false), 1, -1), null, bwe.M(i5), null);
                            this.C0.setOnClickListener(new bo8(this, (byte) 24));
                            this.L0.addView(this.C0, g2i.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.L0.getContext());
                        this.D0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.D0.setTypeface(pm.o());
                        i1a i1aVar = this.D0;
                        int i6 = ave.s8;
                        gp9 gp9Var = new gp9((byte) 27);
                        gp9 gp9Var2 = new gp9((byte) 28);
                        int P = bwe.P(i6, -1, 0, 0.0f, null);
                        gp9Var2.b(P, i1aVar);
                        vve w = bwe.w(101, i1aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = gp9Var;
                        w.o = gp9Var2;
                        w.m = false;
                        w.g = P;
                        t6 t6Var = this.L0;
                        i1a i1aVar2 = this.D0;
                        if (jl3Var.a0) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        t6Var.addView(i1aVar2, g2i.m(1.0f, 0, -1, i4, 0, 0));
                        this.D0.setOnTouchListener(new n42((byte) 19));
                        t7 g = this.L0.g(203, 2131230883, pm.M(54.0f), rf6.M0(2131754796, null));
                        this.H0 = g;
                        if (g.getIconView() != null) {
                            bwe.s(this.H0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.I0 = this.L0.g(200, 2131232239, pm.M(54.0f), rf6.M0(2131754873, null));
                        this.J0 = this.L0.g(201, 2131232180, pm.M(54.0f), rf6.M0(2131750505, null));
                        this.K0 = this.L0.g(202, 2131232123, pm.M(54.0f), rf6.M0(2131751521, null));
                    }
                } else {
                    return;
                }
            }
            if (this.D0 != null) {
                e1a e1aVar = this.h0;
                if (e1aVar != null && (nj3Var = e1aVar.Y) != null && nj3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.D0.getLayoutParams();
                if (jl3Var.a0) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = pm.M(i2 + i3);
                i1a i1aVar3 = this.D0;
                i1aVar3.setLayoutParams(i1aVar3.getLayoutParams());
            }
            if (jl3Var.getActionBar().getBackButton() != null && (jl3Var.getActionBar().getBackButton().getDrawable() instanceof r57)) {
                ze0 ze0Var = new ze0(false);
                jl3Var.getActionBar().setBackButtonDrawable(ze0Var);
                ze0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                pm.x1(jl3Var.getParentActivity().getCurrentFocus());
                jl3Var.getActionBar().W(null, null);
                this.D0.a(hashMap.size(), false);
                t7 t7Var = this.H0;
                if (N()) {
                    i = 0;
                } else {
                    i = 8;
                }
                t7Var.setVisibility(i);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            jl3Var.getActionBar().C();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof hj4) && (qb9Var3 = ((hj4) getChildAt(i7)).d) != null) {
                    qb9Var3.f();
                }
                if (getChildAt(i7) instanceof b0a) {
                    ((b0a) getChildAt(i7)).d(true);
                }
            }
            hj4 hj4Var = this.S0;
            if (hj4Var != null && (qb9Var2 = hj4Var.d) != null) {
                qb9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof hj4) && (qb9Var = ((hj4) view).d) != null) {
                    qb9Var.f();
                }
            }
        }
    }

    @Override
    public final boolean R() {
        return this.E0;
    }

    public final void S() {
        this.c0.l();
        l(false);
        krf krfVar = this.Q;
        if (krfVar != null) {
            krfVar.b();
        }
    }

    @Override
    public final void a(thb thbVar, RectF rectF) {
        thbVar.b = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.l3;
        boolean z = false;
        g1a g1aVar = this.p0;
        if (i == i3) {
            if (gg7.w1(this.N0).N0(0L) != null) {
                z = true;
            }
            this.m0.e(z, true);
            g1aVar.X();
            g1aVar.O(true);
        } else if (i != ws7.A1 && i != ws7.r) {
            if (i == ws7.X0) {
                this.u0.O(true);
            } else if (i == ws7.G5) {
                Object obj = objArr[0];
                c1a c1aVar = this.B0;
                if (obj == c1aVar.W) {
                    c1aVar.O(true);
                }
            }
        } else {
            g1aVar.X();
            g1aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                rb9 rb9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        rb9Var = this.e0;
                    } else if (view == this.l0) {
                        rb9Var = this.o0;
                    } else if (view == this.q0) {
                        rb9Var = this.t0;
                    } else if (view == this.x0) {
                        rb9Var = this.A0;
                    } else {
                        b0a b0aVar = this.M0;
                        if (view == b0aVar) {
                            rb9Var = b0aVar.b;
                        } else {
                            uo8 uo8Var = this.v0;
                            if (view == uo8Var) {
                                rb9Var = uo8Var.c;
                            } else if (view instanceof hj4) {
                                rb9Var = ((hj4) view).b;
                            }
                        }
                    }
                }
                if (rb9Var != null) {
                    pm0.a(rb9Var, canvas, rectF, rb9Var, this);
                }
                if (view == frameLayout) {
                    hj4 hj4Var = this.S0;
                    if (hj4Var.getVisibility() == 0) {
                        pv pvVar = hj4Var.b;
                        pm0.a(pvVar, canvas, rectF, pvVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final boolean g(bj4 bj4Var) {
        return this.F0.containsKey(bj4Var);
    }

    public t6 getActionMode() {
        return this.L0;
    }

    public ArrayList<yj4> getCurrentSearchFilters() {
        return this.G0;
    }

    public b0a getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    public t7 getSpeedItem() {
        return this.H0;
    }

    public trf getTabsView() {
        return this.Q;
    }

    @Override
    public final void j() {
        Q(true);
    }

    @Override
    public final void m(z77 z77Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        bj4 bj4Var = new bj4(z77Var.j1(), z77.E0(z77Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(bj4Var)) {
            hashMap.remove(bj4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(bj4Var, z77Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            Q(false);
        } else {
            this.D0.a(hashMap.size(), true);
            t7 t7Var = this.I0;
            if (t7Var != null) {
                if (hashMap.size() == 1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                t7Var.setVisibility(i3);
            }
            if (this.H0 != null) {
                boolean N = N();
                if (N) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.H0.getVisibility() != i2) {
                    this.H0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.H0.getIconView().getDrawable();
                    bwe.x(this, animatedVectorDrawable, ave.s8, null, PorterDuff.Mode.SRC_IN);
                    if (N) {
                        animatedVectorDrawable.start();
                    } else {
                        animatedVectorDrawable.reset();
                    }
                }
            }
            if (this.K0 != null) {
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((z77) hashMap.get((bj4) it.next())).Q) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                t7 t7Var2 = this.K0;
                if (!z) {
                    i4 = 8;
                }
                t7Var2.setVisibility(i4);
            }
        }
        if (view instanceof qia) {
            ((qia) view).b(hashMap.containsKey(bj4Var), true);
        } else if (view instanceof xla) {
            ((xla) view).b(i, hashMap.containsKey(bj4Var), true);
        } else if (view instanceof tia) {
            ((tia) view).f(hashMap.containsKey(bj4Var), true);
        } else if (view instanceof mia) {
            ((mia) view).e(hashMap.containsKey(bj4Var), true);
        } else if (view instanceof dx2) {
            ((dx2) view).c(hashMap.containsKey(bj4Var), true);
        } else if (view instanceof hh3) {
            ((hh3) view).a0(hashMap.containsKey(bj4Var), true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r7g r7gVar = this.b1;
        if (r7gVar != null) {
            r7gVar.a();
            this.b1 = null;
        }
        r7g r7gVar2 = new r7g(ws7.f(this.N0), this);
        r7gVar2.b(ws7.l3);
        r7gVar2.b(ws7.A1);
        r7gVar2.b(ws7.r);
        r7gVar2.b(ws7.X0);
        r7gVar2.b(ws7.G5);
        this.b1 = r7gVar2;
        this.k0 = true;
        g1a g1aVar = this.p0;
        if (g1aVar != null) {
            g1aVar.O(false);
        }
        z0a z0aVar = this.u0;
        if (z0aVar != null) {
            z0aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        r7g r7gVar = this.b1;
        if (r7gVar != null) {
            r7gVar.a();
            this.b1 = null;
        }
    }

    @Override
    public final void p() {
        this.P0.L3();
    }

    @Override
    public final void r(View view, View view2, int i, int i2) {
        boolean z;
        e1a e1aVar = this.h0;
        hj4 hj4Var = this.S0;
        if (i == 0) {
            if (hj4Var.getVisibility() == 0) {
                hj4Var.i(this.R0, false);
                e1aVar.E0 = null;
            } else {
                hj4Var.i(null, false);
                zi4 zi4Var = this.R0;
                e1aVar.E0 = zi4Var;
                if (zi4Var != null) {
                    ((ri3) zi4Var).i(false, null, e1aVar.C0, e1aVar.D0);
                }
            }
        } else if (view instanceof hj4) {
            if (i2 == 0 && hj4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((hj4) view).i(this.R0, z);
        }
        if (view2 instanceof hj4) {
            ((hj4) view2).i(null, false);
            return;
        }
        e1aVar.E0 = null;
        hj4Var.i(null, false);
    }

    public void setBlurredBackgroundDrawableFactory(en0 en0Var) {
        this.c1 = en0Var;
    }

    public void setFilteredSearchViewDelegate(zi4 zi4Var) {
        this.R0 = zi4Var;
    }

    public void setKeyboardHeight(int i) {
        boolean z;
        this.T0 = i;
        if (getVisibility() == 0 && getAlpha() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof hj4) {
                ((hj4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof b0a) {
                ((b0a) getChildAt(i2)).a.b(i, z);
            } else if (getChildAt(i2) == this.l0) {
                this.m0.b(i, z);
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
        krf krfVar = this.Q;
        if (krfVar != null) {
            krfVar.h(1.0f, i);
        }
        invalidate();
    }
}
