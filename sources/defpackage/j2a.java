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
public abstract class j2a extends boc implements yi4, kr7, yl5 {
    public g2a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public v0a J0;
    public final int K0;
    public boolean L0;
    public final yk3 M0;
    public String N0;
    public pi4 O0;
    public final zi4 P0;
    public int Q0;
    public boolean R0;
    public final l25 S0;
    public final wra T0;
    public final int U0;
    public int V0;
    public final mn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public sda Z0;
    public final FrameLayout a0;
    public wl0 a1;
    public final c1a b0;
    public final w1a c0;
    public final fd3 d0;
    public final c2a e0;
    public final a86 f0;
    public final ya9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final w1a j0;
    public final a86 k0;
    public final ub9 l0;
    public final e2a m0;
    public final FrameLayout n0;
    public final w1a o0;
    public final a86 p0;
    public final ub9 q0;
    public final x1a r0;
    public final do8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final w1a v0;
    public final a86 w0;
    public final ub9 x0;
    public final a2a y0;
    public ImageView z0;

    public j2a(Activity activity, yk3 yk3Var, int i, int i2, int i3, long j, l25 l25Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = dgc.t0;
        this.K0 = i8;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = yk3Var;
        this.S0 = l25Var;
        fd3 fd3Var = new fd3();
        this.d0 = fd3Var;
        fd3Var.c = (short) 150;
        fd3Var.e = (short) 350;
        fd3Var.f = (short) 0;
        fd3Var.g = (short) 0;
        fd3Var.d = (short) 0;
        fd3Var.i = new OvershootInterpolator(1.1f);
        fd3Var.o = q53.h;
        fk3 fk3Var = (fk3) this;
        this.e0 = new c2a(fk3Var, activity, yk3Var, i, i2, fd3Var, yk3Var.G, yk3Var, activity);
        if (i2 == 15) {
            ArrayList o3 = yk3Var.o3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < o3.size(); i9 = ute.c(i9, 1, ((TLRPC.Dialog) o3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (wra) yk3Var.getFragmentView();
        c1a c1aVar = new c1a((byte) 1, activity, fk3Var);
        this.b0 = c1aVar;
        c1aVar.setItemAnimator(this.d0);
        c1aVar.setPivotY(0.0f);
        c1aVar.setClipToPadding(false);
        c1aVar.setAdapter(this.e0);
        c1aVar.setVerticalScrollBarEnabled(true);
        c1aVar.setInstantClick(true);
        if (ue6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        c1aVar.setVerticalScrollbarPosition(i4);
        a86 a86Var = new a86(1, false);
        this.f0 = a86Var;
        c1aVar.setLayoutManager(a86Var);
        c1aVar.X1 = true;
        c1aVar.Y1 = false;
        c1aVar.setOnScrollListener(new y1a(fk3Var, yk3Var, (byte) 2));
        c1aVar.H0(new n0a(fk3Var, (byte) 4));
        zi4 zi4Var = new zi4(this.M0);
        this.P0 = zi4Var;
        eu euVar = zi4Var.b;
        euVar.setClipToPadding(false);
        euVar.j(new b2a(fk3Var, (byte) 1));
        euVar.H0(new n0a(fk3Var, (byte) 4));
        zi4Var.setUiCallback(this);
        zi4Var.setVisibility(8);
        zi4Var.setChatPreviewDelegate(l25Var);
        rm4 rm4Var = new rm4(activity, null);
        rm4Var.setViewType(1);
        w1a w1aVar = new w1a(fk3Var, activity, rm4Var, (byte) 2);
        this.c0 = w1aVar;
        w1aVar.d.setText(ue6.M0(2131747888, null));
        w1aVar.e.setVisibility(8);
        w1aVar.setVisibility(8);
        w1aVar.addView(rm4Var, 0);
        w1aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(w1aVar);
        frameLayout.addView(c1aVar);
        frameLayout.addView(zi4Var);
        c1aVar.setEmptyView(w1aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        d2a d2aVar = new d2a(fk3Var);
        d2aVar.m = false;
        d2aVar.C = false;
        q53 q53Var = q53.h;
        d2aVar.o(q53Var);
        d2aVar.n(350L);
        ub9 ub9Var = new ub9(activity, null);
        this.l0 = ub9Var;
        ub9Var.setItemAnimator(d2aVar);
        ub9Var.setPivotY(0.0f);
        ub9Var.setVerticalScrollBarEnabled(true);
        ub9Var.setInstantClick(true);
        if (ue6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        ub9Var.setVerticalScrollbarPosition(i5);
        a86 a86Var2 = new a86(1, false);
        this.k0 = a86Var2;
        ub9Var.setLayoutManager(a86Var2);
        ub9Var.X1 = true;
        ub9Var.Y1 = false;
        ub9Var.setClipToPadding(false);
        rm4 rm4Var2 = new rm4(activity, null);
        rm4Var2.setViewType(1);
        w1a w1aVar2 = new w1a(fk3Var, activity, rm4Var2, (byte) 3);
        this.j0 = w1aVar2;
        w1aVar2.d.setText(ue6.M0(2131747888, null));
        w1aVar2.e.setVisibility(8);
        w1aVar2.setVisibility(8);
        w1aVar2.addView(rm4Var2, 0);
        w1aVar2.e(true, false);
        frameLayout2.addView(w1aVar2);
        frameLayout2.addView(ub9Var);
        ub9Var.setEmptyView(w1aVar2);
        e2a e2aVar = new e2a(fk3Var, ub9Var, activity, this.K0, i3, yk3Var);
        this.m0 = e2aVar;
        ub9Var.setAdapter(e2aVar);
        ub9Var.setOnScrollListener(new y1a(fk3Var, yk3Var, (byte) 3));
        ub9Var.H0(new n0a(fk3Var, (byte) 4));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        v1a v1aVar = new v1a(fk3Var);
        v1aVar.m = false;
        v1aVar.C = false;
        v1aVar.o(q53Var);
        v1aVar.n(350L);
        ub9 ub9Var2 = new ub9(activity, null);
        this.q0 = ub9Var2;
        ub9Var2.setItemAnimator(v1aVar);
        ub9Var2.setPivotY(0.0f);
        ub9Var2.setClipToPadding(false);
        ub9Var2.setVerticalScrollBarEnabled(true);
        ub9Var2.setInstantClick(true);
        if (ue6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        ub9Var2.setVerticalScrollbarPosition(i6);
        a86 a86Var3 = new a86(1, false);
        this.p0 = a86Var3;
        ub9Var2.setLayoutManager(a86Var3);
        ub9Var2.X1 = true;
        ub9Var2.Y1 = false;
        rm4 rm4Var3 = new rm4(activity, null);
        rm4Var3.setViewType(1);
        w1a w1aVar3 = new w1a(fk3Var, activity, rm4Var3, (byte) 0);
        this.o0 = w1aVar3;
        w1aVar3.d.setText(ue6.M0(2131747888, null));
        w1aVar3.e.setVisibility(8);
        w1aVar3.setVisibility(8);
        w1aVar3.addView(rm4Var3, 0);
        w1aVar3.e(true, false);
        frameLayout3.addView(w1aVar3);
        frameLayout3.addView(ub9Var2);
        ub9Var2.setEmptyView(w1aVar3);
        x1a x1aVar = new x1a(fk3Var, ub9Var2, activity, this.K0, i3);
        this.r0 = x1aVar;
        ub9Var2.setAdapter(x1aVar);
        ub9Var2.setOnScrollListener(new y1a(fk3Var, yk3Var, (byte) 0));
        ub9Var2.H0(new n0a(fk3Var, (byte) 4));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        z1a z1aVar = new z1a(fk3Var);
        z1aVar.m = false;
        z1aVar.C = false;
        z1aVar.o(q53Var);
        z1aVar.n(350L);
        ub9 ub9Var3 = new ub9(activity, null);
        this.x0 = ub9Var3;
        ub9Var3.setItemAnimator(z1aVar);
        ub9Var3.setPivotY(0.0f);
        ub9Var3.setVerticalScrollBarEnabled(true);
        ub9Var3.setInstantClick(true);
        if (ue6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        ub9Var3.setVerticalScrollbarPosition(i7);
        a86 a86Var4 = new a86(1, false);
        this.w0 = a86Var4;
        ub9Var3.setLayoutManager(a86Var4);
        ub9Var3.X1 = true;
        ub9Var3.Y1 = false;
        ub9Var3.setClipToPadding(false);
        rm4 rm4Var4 = new rm4(activity, null);
        rm4Var4.setViewType(1);
        w1a w1aVar4 = new w1a(fk3Var, activity, rm4Var4, (byte) 1);
        this.v0 = w1aVar4;
        w1aVar4.d.setText(ue6.M0(2131747888, null));
        w1aVar4.e.setVisibility(8);
        w1aVar4.setVisibility(8);
        w1aVar4.addView(rm4Var4, 0);
        w1aVar4.e(true, false);
        frameLayout4.addView(w1aVar4);
        frameLayout4.addView(ub9Var3);
        ub9Var3.setEmptyView(w1aVar4);
        a2a a2aVar = new a2a(fk3Var, ub9Var3, activity, this.K0);
        this.y0 = a2aVar;
        ub9Var3.setAdapter(a2aVar);
        ub9Var3.setOnScrollListener(new y1a(fk3Var, yk3Var, (byte) 1));
        ub9Var3.H0(new n0a(fk3Var, (byte) 4));
        this.g0 = new ya9(c1aVar, true);
        do8 do8Var = new do8(activity, yk3Var);
        this.s0 = do8Var;
        vec vecVar = do8Var.c;
        vecVar.setClipToPadding(false);
        vecVar.j(new b2a(fk3Var, (byte) 0));
        vecVar.H0(new n0a(fk3Var, (byte) 4));
        mn0 mn0Var = new mn0(fk3Var);
        this.W = mn0Var;
        setAdapter(mn0Var);
    }

    public static ov1 M(int i, z77 z77Var) {
        Bundle bundle = new Bundle();
        long B0 = z77.B0(z77Var.k);
        if (bh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (bh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = fg7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", z77Var.e1());
        return new ov1(bundle);
    }

    public static void Q(FrameLayout frameLayout, ub9 ub9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            ub9Var.w1(0, i, 0, i2);
        } else {
            ub9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ub9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            rnc rncVar = this.N;
            if (rncVar != null && rncVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            c2a c2aVar = this.e0;
            if (c2aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((qj4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                c2aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            mn0 mn0Var = this.W;
            ArrayList arrayList = (ArrayList) mn0Var.b;
            if (i2 < ((ArrayList) mn0Var.b).size()) {
                if (((i2a) arrayList.get(i2)).a == 3 && ((i2a) arrayList.get(i2)).b == i) {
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
        if (!dgc.h(i).p() && !fg7.s1(i).M3()) {
            for (z77 z77Var : this.C0.values()) {
                if (z77Var.F0() != null && z77Var.F0().size >= 157286400) {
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
        w1a w1aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        w1a w1aVar2 = this.c0;
        if (isEmpty) {
            w1aVar2.e.setVisibility(8);
        } else {
            w1aVar2.e.setVisibility(0);
            w1aVar2.e.setText(ue6.a0(null, null, 2131747886, str));
        }
        c2a c2aVar = this.e0;
        hk3 hk3Var = c2aVar.V;
        if (hk3Var != null) {
            j = hk3Var.a();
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
            qj4 qj4Var = (qj4) arrayList.get(i2);
            byte b = qj4Var.d;
            if (b == 4) {
                TLObject tLObject = qj4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !ae2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) qj4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                oj4 oj4Var = qj4Var.g;
                long j6 = oj4Var.b;
                j5 = oj4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        a2a a2aVar = this.y0;
        a2aVar.getClass();
        if (di5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            fg7.s1(this.K0).L0(0L);
            e2a e2aVar = this.m0;
            ub9 ub9Var = e2aVar.d;
            ArrayList arrayList2 = e2aVar.T;
            ArrayList arrayList3 = e2aVar.U;
            ArrayList arrayList4 = e2aVar.V;
            ie3 ie3Var = e2aVar.f0;
            e2aVar.X();
            if (!TextUtils.equals(str, e2aVar.e0)) {
                e2aVar.e0 = str;
                gl.r(ie3Var);
                boolean isEmpty2 = TextUtils.isEmpty(e2aVar.e0);
                ArrayList arrayList5 = e2aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    e2aVar.O(true);
                    e2aVar.d0++;
                    z9 = false;
                    e2aVar.Z = false;
                    e2aVar.a0 = false;
                    e2aVar.b0 = false;
                    e2aVar.c0 = 0;
                    if (ub9Var != null) {
                        ub9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    gl.e3(ie3Var, 1000L);
                    e2aVar.Z = true;
                    e2aVar.a0 = true;
                    e2aVar.O(true);
                    if (ub9Var != null) {
                        z9 = false;
                        ub9Var.z0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            x1a x1aVar = this.r0;
            ub9 ub9Var2 = x1aVar.d;
            ll3 ll3Var = x1aVar.i0;
            if (TextUtils.equals(str, x1aVar.h0)) {
                z8 = false;
            } else {
                x1aVar.h0 = str;
                gl.r(ll3Var);
                boolean isEmpty3 = TextUtils.isEmpty(x1aVar.h0);
                ArrayList arrayList6 = x1aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    x1aVar.O(true);
                    x1aVar.g0++;
                    z8 = false;
                    x1aVar.c0 = false;
                    x1aVar.d0 = false;
                    x1aVar.e0 = false;
                    x1aVar.f0 = 0;
                    if (ub9Var2 != null) {
                        ub9Var2.z0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    gl.e3(ll3Var, 1000L);
                    x1aVar.c0 = true;
                    x1aVar.d0 = true;
                    x1aVar.O(true);
                    if (ub9Var2 != null) {
                        ub9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                x1aVar.W();
            }
        } else {
            do8 do8Var = this.s0;
            if (view == do8Var) {
                vec vecVar = do8Var.c;
                ArrayList arrayList7 = do8Var.n;
                if (!TextUtils.equals(do8Var.x, str)) {
                    if (do8Var.L >= 0) {
                        ConnectionsManager.getInstance(do8Var.b).cancelRequest(do8Var.L, true);
                        do8Var.L = -1;
                    }
                    do8Var.w = false;
                    do8Var.I.setLoading(false);
                    do8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        do8Var.r = 0;
                        z7 = true;
                        do8Var.M++;
                        do8Var.s = false;
                        arrayList7.clear();
                        do8Var.a(false);
                    } else {
                        z7 = true;
                        do8Var.b(str);
                        do8Var.r = 0;
                        do8Var.M++;
                        do8Var.s = false;
                        arrayList7.clear();
                    }
                    do8Var.d();
                    vecVar.z0(0);
                    vecVar.g3.O(z7);
                }
            } else if (view == this.u0) {
                if (di5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    a2aVar.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                zi4 zi4Var = this.P0;
                if ((i4 == 0 && this.W0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    c2aVar.T(i3, str);
                    c2aVar.B0 = this.O0;
                    zi4Var.animate().setListener(null).cancel();
                    zi4Var.i(null, false);
                    if (z) {
                        if (c2aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        w1aVar2.e(!z5, false);
                        if (c2aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        w1aVar2.e(z6, false);
                    } else if (!c2aVar.M()) {
                        if (c2aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        w1aVar2.e(z4, true);
                    }
                    if (z) {
                        zi4Var.setVisibility(8);
                    } else if (zi4Var.getVisibility() != 8) {
                        zi4Var.animate().alpha(0.0f).setListener(new za9(this, (byte) 5)).setDuration(150L).start();
                    }
                    zi4Var.setTag(null);
                    w1aVar = w1aVar2;
                } else {
                    boolean z10 = true;
                    zi4Var.setTag(1);
                    zi4Var.i(this.O0, false);
                    zi4Var.animate().setListener(null).cancel();
                    if (z) {
                        zi4Var.setVisibility(0);
                        zi4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (zi4Var.getVisibility() != 0) {
                            zi4Var.setVisibility(0);
                            zi4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        zi4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    w1aVar = w1aVar2;
                    this.P0.h(j2, this.W0, j4, j5, null, i3, str, z3);
                    w1aVar.setVisibility(8);
                }
                w1aVar.b(this.Q0, false);
                zi4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof zi4) {
                    zi4 zi4Var2 = (zi4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zi4Var2.setUseFromUserAsAvatar(z2);
                    zi4Var2.c.b(this.Q0, false);
                    zi4Var2.h(j2, this.W0, j7, j8, sj4.k3[((i2a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof v0a) {
                    v0a v0aVar = (v0a) view;
                    v0aVar.a.b(this.Q0, false);
                    v0aVar.L = str;
                    v0aVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        tb9 tb9Var;
        tb9 tb9Var2;
        tb9 tb9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        hk3 hk3Var;
        int i4;
        if (this.B0 != z) {
            yk3 yk3Var = this.M0;
            if (z) {
                if (!yk3Var.getActionBar().C()) {
                    if (!yk3Var.getActionBar().f("search_view_pager")) {
                        this.I0 = yk3Var.getActionBar().t("search_view_pager");
                        if (yk3Var.X) {
                            ImageView imageView = new ImageView(getContext());
                            this.z0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.z0.setImageDrawable(new qd0(true));
                            cub.s(this.z0, etb.y8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = etb.z8;
                            cub.R(imageView2, etb.f0(etb.w0(null, i5, false), 1, -1), null, cub.M(i5), null);
                            this.z0.setOnClickListener(new is8(this, (byte) 18));
                            this.I0.addView(this.z0, vxe.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(gl.o());
                        g2a g2aVar = this.A0;
                        int i6 = etb.y8;
                        ew9 ew9Var = new ew9((byte) 19);
                        ew9 ew9Var2 = new ew9((byte) 20);
                        int P = cub.P(i6, -1, 0, 0.0f, null);
                        ew9Var2.a(P, g2aVar);
                        wtb w = cub.w(101, g2aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = ew9Var;
                        w.o = ew9Var2;
                        w.m = false;
                        w.g = P;
                        r6 r6Var = this.I0;
                        g2a g2aVar2 = this.A0;
                        if (yk3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        r6Var.addView(g2aVar2, vxe.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new q02((byte) 23));
                        r7 h = this.I0.h(203, 2131230882, gl.M(54.0f), ue6.M0(2131754796, null));
                        this.E0 = h;
                        if (h.getIconView() != null) {
                            cub.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.h(200, 2131232232, gl.M(54.0f), ue6.M0(2131754873, null));
                        this.G0 = this.I0.h(201, 2131232173, gl.M(54.0f), ue6.M0(2131750539, null));
                        this.H0 = this.I0.h(202, 2131232116, gl.M(54.0f), ue6.M0(2131751555, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                c2a c2aVar = this.e0;
                if (c2aVar != null && (hk3Var = c2aVar.V) != null && hk3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A0.getLayoutParams();
                if (yk3Var.X) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = gl.M(i2 + i3);
                g2a g2aVar3 = this.A0;
                g2aVar3.setLayoutParams(g2aVar3.getLayoutParams());
            }
            if (yk3Var.getActionBar().getBackButton() != null && (yk3Var.getActionBar().getBackButton().getDrawable() instanceof l57)) {
                qd0 qd0Var = new qd0(false);
                yk3Var.getActionBar().setBackButtonDrawable(qd0Var);
                qd0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                gl.u1(yk3Var.getParentActivity().getCurrentFocus());
                yk3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                r7 r7Var = this.E0;
                if (O()) {
                    i = 0;
                } else {
                    i = 8;
                }
                r7Var.setVisibility(i);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            yk3Var.getActionBar().B();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof zi4) && (tb9Var3 = ((zi4) getChildAt(i7)).d) != null) {
                    tb9Var3.f();
                }
                if (getChildAt(i7) instanceof v0a) {
                    ((v0a) getChildAt(i7)).d(true);
                }
            }
            zi4 zi4Var = this.P0;
            if (zi4Var != null && (tb9Var2 = zi4Var.d) != null) {
                tb9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof zi4) && (tb9Var = ((zi4) view).d) != null) {
                    tb9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        l(false);
        rnc rncVar = this.N;
        if (rncVar != null) {
            rncVar.y.f();
        }
    }

    @Override
    public final void a(ujb ujbVar, RectF rectF) {
        ujbVar.b = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.g3;
        boolean z = false;
        e2a e2aVar = this.m0;
        if (i == i3) {
            if (fg7.s1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            e2aVar.X();
            e2aVar.O(true);
        } else if (i != or7.y1 && i != or7.r) {
            if (i == or7.V0) {
                this.r0.O(true);
            } else if (i == or7.A5) {
                Object obj = objArr[0];
                a2a a2aVar = this.y0;
                if (obj == a2aVar.T) {
                    a2aVar.O(true);
                }
            }
        } else {
            e2aVar.X();
            e2aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                ub9 ub9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        ub9Var = this.b0;
                    } else if (view == this.i0) {
                        ub9Var = this.l0;
                    } else if (view == this.n0) {
                        ub9Var = this.q0;
                    } else if (view == this.u0) {
                        ub9Var = this.x0;
                    } else {
                        v0a v0aVar = this.J0;
                        if (view == v0aVar) {
                            ub9Var = v0aVar.b;
                        } else {
                            do8 do8Var = this.s0;
                            if (view == do8Var) {
                                ub9Var = do8Var.c;
                            } else if (view instanceof zi4) {
                                ub9Var = ((zi4) view).b;
                            }
                        }
                    }
                }
                if (ub9Var != null) {
                    fl0.a(ub9Var, canvas, rectF, ub9Var, this);
                }
                if (view == frameLayout) {
                    zi4 zi4Var = this.P0;
                    if (zi4Var.getVisibility() == 0) {
                        eu euVar = zi4Var.b;
                        fl0.a(euVar, canvas, rectF, euVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final boolean f(ri4 ri4Var) {
        return this.C0.containsKey(ri4Var);
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<qj4> getCurrentSearchFilters() {
        return this.D0;
    }

    public v0a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.U0;
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.E0;
    }

    public aoc getTabsView() {
        return this.N;
    }

    @Override
    public final void i() {
        R(true);
    }

    @Override
    public final boolean j0() {
        return this.B0;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sda sdaVar = this.Z0;
        if (sdaVar != null) {
            sdaVar.a();
            this.Z0 = null;
        }
        sda sdaVar2 = new sda(or7.f(this.K0), this);
        sdaVar2.b(or7.g3);
        sdaVar2.b(or7.y1);
        sdaVar2.b(or7.r);
        sdaVar2.b(or7.V0);
        sdaVar2.b(or7.A5);
        this.Z0 = sdaVar2;
        this.h0 = true;
        e2a e2aVar = this.m0;
        if (e2aVar != null) {
            e2aVar.O(false);
        }
        x1a x1aVar = this.r0;
        if (x1aVar != null) {
            x1aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        sda sdaVar = this.Z0;
        if (sdaVar != null) {
            sdaVar.a();
            this.Z0 = null;
        }
    }

    @Override
    public final void p() {
        this.T0.K();
    }

    @Override
    public final void r(View view, View view2, int i, int i2) {
        boolean z;
        c2a c2aVar = this.e0;
        zi4 zi4Var = this.P0;
        if (i == 0) {
            if (zi4Var.getVisibility() == 0) {
                zi4Var.i(this.O0, false);
                c2aVar.B0 = null;
            } else {
                zi4Var.i(null, false);
                pi4 pi4Var = this.O0;
                c2aVar.B0 = pi4Var;
                if (pi4Var != null) {
                    ((di3) pi4Var).i(false, null, c2aVar.z0, c2aVar.A0);
                }
            }
        } else if (view instanceof zi4) {
            if (i2 == 0 && zi4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((zi4) view).i(this.O0, z);
        }
        if (view2 instanceof zi4) {
            ((zi4) view2).i(null, false);
            return;
        }
        c2aVar.B0 = null;
        zi4Var.i(null, false);
    }

    @Override
    public final void s(z77 z77Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        ri4 ri4Var = new ri4(z77Var.e1(), z77.B0(z77Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(ri4Var)) {
            hashMap.remove(ri4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(ri4Var, z77Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            R(false);
        } else {
            this.A0.a(hashMap.size(), true);
            r7 r7Var = this.F0;
            if (r7Var != null) {
                if (hashMap.size() == 1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                r7Var.setVisibility(i3);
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
                    cub.x(this, animatedVectorDrawable, etb.y8, null, PorterDuff.Mode.SRC_IN);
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
                        if (!((z77) hashMap.get((ri4) it.next())).Q) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                r7 r7Var2 = this.H0;
                if (!z) {
                    i4 = 8;
                }
                r7Var2.setVisibility(i4);
            }
        }
        if (view instanceof yja) {
            ((yja) view).b(hashMap.containsKey(ri4Var), true);
        } else if (view instanceof koa) {
            ((koa) view).b(i, hashMap.containsKey(ri4Var), true);
        } else if (view instanceof bka) {
            ((bka) view).f(hashMap.containsKey(ri4Var), true);
        } else if (view instanceof uja) {
            ((uja) view).e(hashMap.containsKey(ri4Var), true);
        } else if (view instanceof zx2) {
            ((zx2) view).c(hashMap.containsKey(ri4Var), true);
        } else if (view instanceof tg3) {
            ((tg3) view).d0(hashMap.containsKey(ri4Var), true);
        }
    }

    public void setBlurredBackgroundDrawableFactory(wl0 wl0Var) {
        this.a1 = wl0Var;
    }

    public void setFilteredSearchViewDelegate(pi4 pi4Var) {
        this.O0 = pi4Var;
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
            if (getChildAt(i2) instanceof zi4) {
                ((zi4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof v0a) {
                ((v0a) getChildAt(i2)).a.b(i, z);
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
        rnc rncVar = this.N;
        if (rncVar != null) {
            rncVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void w(z77 z77Var) {
        this.M0.presentFragment(M(this.K0, z77Var));
        R(false);
    }
}
