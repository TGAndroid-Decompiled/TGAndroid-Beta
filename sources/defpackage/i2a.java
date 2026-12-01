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
public abstract class i2a extends xnc implements zi4, jr7, zl5 {
    public f2a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public r7 E0;
    public r7 F0;
    public r7 G0;
    public r7 H0;
    public r6 I0;
    public t0a J0;
    public final int K0;
    public boolean L0;
    public final yk3 M0;
    public String N0;
    public qi4 O0;
    public final aj4 P0;
    public int Q0;
    public boolean R0;
    public final m25 S0;
    public final vra T0;
    public final int U0;
    public int V0;
    public final mn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public rda Z0;
    public final FrameLayout a0;
    public wl0 a1;
    public final b1a b0;
    public final v1a c0;
    public final fd3 d0;
    public final b2a e0;
    public final b86 f0;
    public final xa9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final v1a j0;
    public final b86 k0;
    public final tb9 l0;
    public final d2a m0;
    public final FrameLayout n0;
    public final v1a o0;
    public final b86 p0;
    public final tb9 q0;
    public final w1a r0;
    public final co8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final v1a v0;
    public final b86 w0;
    public final tb9 x0;
    public final z1a y0;
    public ImageView z0;

    public i2a(Activity activity, yk3 yk3Var, int i, int i2, int i3, long j, m25 m25Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = bgc.t0;
        this.K0 = i8;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = yk3Var;
        this.S0 = m25Var;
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
        this.e0 = new b2a(fk3Var, activity, yk3Var, i, i2, fd3Var, yk3Var.G, yk3Var, activity);
        if (i2 == 15) {
            ArrayList n3 = yk3Var.n3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < n3.size(); i9 = tte.c(i9, 1, ((TLRPC.Dialog) n3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (vra) yk3Var.getFragmentView();
        b1a b1aVar = new b1a((byte) 1, activity, fk3Var);
        this.b0 = b1aVar;
        b1aVar.setItemAnimator(this.d0);
        b1aVar.setPivotY(0.0f);
        b1aVar.setClipToPadding(false);
        b1aVar.setAdapter(this.e0);
        b1aVar.setVerticalScrollBarEnabled(true);
        b1aVar.setInstantClick(true);
        if (ve6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        b1aVar.setVerticalScrollbarPosition(i4);
        b86 b86Var = new b86(1, false);
        this.f0 = b86Var;
        b1aVar.setLayoutManager(b86Var);
        b1aVar.X1 = true;
        b1aVar.Y1 = false;
        b1aVar.setOnScrollListener(new x1a(fk3Var, yk3Var, (byte) 2));
        b1aVar.H0(new w0a(fk3Var, (byte) 2));
        aj4 aj4Var = new aj4(this.M0);
        this.P0 = aj4Var;
        eu euVar = aj4Var.b;
        euVar.setClipToPadding(false);
        euVar.j(new a2a(fk3Var, (byte) 1));
        euVar.H0(new w0a(fk3Var, (byte) 2));
        aj4Var.setUiCallback(this);
        aj4Var.setVisibility(8);
        aj4Var.setChatPreviewDelegate(m25Var);
        sm4 sm4Var = new sm4(activity, null);
        sm4Var.setViewType(1);
        v1a v1aVar = new v1a(fk3Var, activity, sm4Var, (byte) 2);
        this.c0 = v1aVar;
        v1aVar.d.setText(ve6.M0(2131747890, null));
        v1aVar.e.setVisibility(8);
        v1aVar.setVisibility(8);
        v1aVar.addView(sm4Var, 0);
        v1aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(v1aVar);
        frameLayout.addView(b1aVar);
        frameLayout.addView(aj4Var);
        b1aVar.setEmptyView(v1aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        c2a c2aVar = new c2a(fk3Var);
        c2aVar.m = false;
        c2aVar.C = false;
        q53 q53Var = q53.h;
        c2aVar.o(q53Var);
        c2aVar.n(350L);
        tb9 tb9Var = new tb9(activity, null);
        this.l0 = tb9Var;
        tb9Var.setItemAnimator(c2aVar);
        tb9Var.setPivotY(0.0f);
        tb9Var.setVerticalScrollBarEnabled(true);
        tb9Var.setInstantClick(true);
        if (ve6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        tb9Var.setVerticalScrollbarPosition(i5);
        b86 b86Var2 = new b86(1, false);
        this.k0 = b86Var2;
        tb9Var.setLayoutManager(b86Var2);
        tb9Var.X1 = true;
        tb9Var.Y1 = false;
        tb9Var.setClipToPadding(false);
        sm4 sm4Var2 = new sm4(activity, null);
        sm4Var2.setViewType(1);
        v1a v1aVar2 = new v1a(fk3Var, activity, sm4Var2, (byte) 3);
        this.j0 = v1aVar2;
        v1aVar2.d.setText(ve6.M0(2131747890, null));
        v1aVar2.e.setVisibility(8);
        v1aVar2.setVisibility(8);
        v1aVar2.addView(sm4Var2, 0);
        v1aVar2.e(true, false);
        frameLayout2.addView(v1aVar2);
        frameLayout2.addView(tb9Var);
        tb9Var.setEmptyView(v1aVar2);
        d2a d2aVar = new d2a(fk3Var, tb9Var, activity, this.K0, i3, yk3Var);
        this.m0 = d2aVar;
        tb9Var.setAdapter(d2aVar);
        tb9Var.setOnScrollListener(new x1a(fk3Var, yk3Var, (byte) 3));
        tb9Var.H0(new w0a(fk3Var, (byte) 2));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        u1a u1aVar = new u1a(fk3Var);
        u1aVar.m = false;
        u1aVar.C = false;
        u1aVar.o(q53Var);
        u1aVar.n(350L);
        tb9 tb9Var2 = new tb9(activity, null);
        this.q0 = tb9Var2;
        tb9Var2.setItemAnimator(u1aVar);
        tb9Var2.setPivotY(0.0f);
        tb9Var2.setClipToPadding(false);
        tb9Var2.setVerticalScrollBarEnabled(true);
        tb9Var2.setInstantClick(true);
        if (ve6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        tb9Var2.setVerticalScrollbarPosition(i6);
        b86 b86Var3 = new b86(1, false);
        this.p0 = b86Var3;
        tb9Var2.setLayoutManager(b86Var3);
        tb9Var2.X1 = true;
        tb9Var2.Y1 = false;
        sm4 sm4Var3 = new sm4(activity, null);
        sm4Var3.setViewType(1);
        v1a v1aVar3 = new v1a(fk3Var, activity, sm4Var3, (byte) 0);
        this.o0 = v1aVar3;
        v1aVar3.d.setText(ve6.M0(2131747890, null));
        v1aVar3.e.setVisibility(8);
        v1aVar3.setVisibility(8);
        v1aVar3.addView(sm4Var3, 0);
        v1aVar3.e(true, false);
        frameLayout3.addView(v1aVar3);
        frameLayout3.addView(tb9Var2);
        tb9Var2.setEmptyView(v1aVar3);
        w1a w1aVar = new w1a(fk3Var, tb9Var2, activity, this.K0, i3);
        this.r0 = w1aVar;
        tb9Var2.setAdapter(w1aVar);
        tb9Var2.setOnScrollListener(new x1a(fk3Var, yk3Var, (byte) 0));
        tb9Var2.H0(new w0a(fk3Var, (byte) 2));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        y1a y1aVar = new y1a(fk3Var);
        y1aVar.m = false;
        y1aVar.C = false;
        y1aVar.o(q53Var);
        y1aVar.n(350L);
        tb9 tb9Var3 = new tb9(activity, null);
        this.x0 = tb9Var3;
        tb9Var3.setItemAnimator(y1aVar);
        tb9Var3.setPivotY(0.0f);
        tb9Var3.setVerticalScrollBarEnabled(true);
        tb9Var3.setInstantClick(true);
        if (ve6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        tb9Var3.setVerticalScrollbarPosition(i7);
        b86 b86Var4 = new b86(1, false);
        this.w0 = b86Var4;
        tb9Var3.setLayoutManager(b86Var4);
        tb9Var3.X1 = true;
        tb9Var3.Y1 = false;
        tb9Var3.setClipToPadding(false);
        sm4 sm4Var4 = new sm4(activity, null);
        sm4Var4.setViewType(1);
        v1a v1aVar4 = new v1a(fk3Var, activity, sm4Var4, (byte) 1);
        this.v0 = v1aVar4;
        v1aVar4.d.setText(ve6.M0(2131747890, null));
        v1aVar4.e.setVisibility(8);
        v1aVar4.setVisibility(8);
        v1aVar4.addView(sm4Var4, 0);
        v1aVar4.e(true, false);
        frameLayout4.addView(v1aVar4);
        frameLayout4.addView(tb9Var3);
        tb9Var3.setEmptyView(v1aVar4);
        z1a z1aVar = new z1a(fk3Var, tb9Var3, activity, this.K0);
        this.y0 = z1aVar;
        tb9Var3.setAdapter(z1aVar);
        tb9Var3.setOnScrollListener(new x1a(fk3Var, yk3Var, (byte) 1));
        tb9Var3.H0(new w0a(fk3Var, (byte) 2));
        this.g0 = new xa9(b1aVar, true);
        co8 co8Var = new co8(activity, yk3Var);
        this.s0 = co8Var;
        tec tecVar = co8Var.c;
        tecVar.setClipToPadding(false);
        tecVar.j(new a2a(fk3Var, (byte) 0));
        tecVar.H0(new w0a(fk3Var, (byte) 2));
        mn0 mn0Var = new mn0(fk3Var);
        this.W = mn0Var;
        setAdapter(mn0Var);
    }

    public static ov1 M(int i, a87 a87Var) {
        Bundle bundle = new Bundle();
        long B0 = a87.B0(a87Var.k);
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
        bundle.putInt("message_id", a87Var.e1());
        return new ov1(bundle);
    }

    public static void Q(FrameLayout frameLayout, tb9 tb9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            tb9Var.w1(0, i, 0, i2);
        } else {
            tb9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tb9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            nnc nncVar = this.N;
            if (nncVar != null && nncVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            b2a b2aVar = this.e0;
            if (b2aVar != null) {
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
                b2aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            mn0 mn0Var = this.W;
            ArrayList arrayList = (ArrayList) mn0Var.b;
            if (i2 < ((ArrayList) mn0Var.b).size()) {
                if (((h2a) arrayList.get(i2)).a == 3 && ((h2a) arrayList.get(i2)).b == i) {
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
        if (!bgc.h(i).p() && !fg7.s1(i).M3()) {
            for (a87 a87Var : this.C0.values()) {
                if (a87Var.F0() != null && a87Var.F0().size >= 157286400) {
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
        v1a v1aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        v1a v1aVar2 = this.c0;
        if (isEmpty) {
            v1aVar2.e.setVisibility(8);
        } else {
            v1aVar2.e.setVisibility(0);
            v1aVar2.e.setText(ve6.a0(null, null, 2131747888, str));
        }
        b2a b2aVar = this.e0;
        hk3 hk3Var = b2aVar.V;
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
        z1a z1aVar = this.y0;
        z1aVar.getClass();
        if (ei5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            fg7.s1(this.K0).L0(0L);
            d2a d2aVar = this.m0;
            tb9 tb9Var = d2aVar.d;
            ArrayList arrayList2 = d2aVar.T;
            ArrayList arrayList3 = d2aVar.U;
            ArrayList arrayList4 = d2aVar.V;
            ie3 ie3Var = d2aVar.f0;
            d2aVar.X();
            if (!TextUtils.equals(str, d2aVar.e0)) {
                d2aVar.e0 = str;
                gl.r(ie3Var);
                boolean isEmpty2 = TextUtils.isEmpty(d2aVar.e0);
                ArrayList arrayList5 = d2aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    d2aVar.O(true);
                    d2aVar.d0++;
                    z9 = false;
                    d2aVar.Z = false;
                    d2aVar.a0 = false;
                    d2aVar.b0 = false;
                    d2aVar.c0 = 0;
                    if (tb9Var != null) {
                        tb9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    gl.e3(ie3Var, 1000L);
                    d2aVar.Z = true;
                    d2aVar.a0 = true;
                    d2aVar.O(true);
                    if (tb9Var != null) {
                        z9 = false;
                        tb9Var.z0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            w1a w1aVar = this.r0;
            tb9 tb9Var2 = w1aVar.d;
            ll3 ll3Var = w1aVar.i0;
            if (TextUtils.equals(str, w1aVar.h0)) {
                z8 = false;
            } else {
                w1aVar.h0 = str;
                gl.r(ll3Var);
                boolean isEmpty3 = TextUtils.isEmpty(w1aVar.h0);
                ArrayList arrayList6 = w1aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    w1aVar.O(true);
                    w1aVar.g0++;
                    z8 = false;
                    w1aVar.c0 = false;
                    w1aVar.d0 = false;
                    w1aVar.e0 = false;
                    w1aVar.f0 = 0;
                    if (tb9Var2 != null) {
                        tb9Var2.z0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    gl.e3(ll3Var, 1000L);
                    w1aVar.c0 = true;
                    w1aVar.d0 = true;
                    w1aVar.O(true);
                    if (tb9Var2 != null) {
                        tb9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                w1aVar.W();
            }
        } else {
            co8 co8Var = this.s0;
            if (view == co8Var) {
                tec tecVar = co8Var.c;
                ArrayList arrayList7 = co8Var.n;
                if (!TextUtils.equals(co8Var.x, str)) {
                    if (co8Var.L >= 0) {
                        ConnectionsManager.getInstance(co8Var.b).cancelRequest(co8Var.L, true);
                        co8Var.L = -1;
                    }
                    co8Var.w = false;
                    co8Var.I.setLoading(false);
                    co8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        co8Var.r = 0;
                        z7 = true;
                        co8Var.M++;
                        co8Var.s = false;
                        arrayList7.clear();
                        co8Var.a(false);
                    } else {
                        z7 = true;
                        co8Var.b(str);
                        co8Var.r = 0;
                        co8Var.M++;
                        co8Var.s = false;
                        arrayList7.clear();
                    }
                    co8Var.d();
                    tecVar.z0(0);
                    tecVar.g3.O(z7);
                }
            } else if (view == this.u0) {
                if (ei5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    z1aVar.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                aj4 aj4Var = this.P0;
                if ((i4 == 0 && this.W0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    b2aVar.T(i3, str);
                    b2aVar.B0 = this.O0;
                    aj4Var.animate().setListener(null).cancel();
                    aj4Var.i(null, false);
                    if (z) {
                        if (b2aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        v1aVar2.e(!z5, false);
                        if (b2aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        v1aVar2.e(z6, false);
                    } else if (!b2aVar.M()) {
                        if (b2aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        v1aVar2.e(z4, true);
                    }
                    if (z) {
                        aj4Var.setVisibility(8);
                    } else if (aj4Var.getVisibility() != 8) {
                        aj4Var.animate().alpha(0.0f).setListener(new ya9(this, (byte) 5)).setDuration(150L).start();
                    }
                    aj4Var.setTag(null);
                    v1aVar = v1aVar2;
                } else {
                    boolean z10 = true;
                    aj4Var.setTag(1);
                    aj4Var.i(this.O0, false);
                    aj4Var.animate().setListener(null).cancel();
                    if (z) {
                        aj4Var.setVisibility(0);
                        aj4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (aj4Var.getVisibility() != 0) {
                            aj4Var.setVisibility(0);
                            aj4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        aj4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    v1aVar = v1aVar2;
                    this.P0.h(j2, this.W0, j4, j5, null, i3, str, z3);
                    v1aVar.setVisibility(8);
                }
                v1aVar.b(this.Q0, false);
                aj4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof aj4) {
                    aj4 aj4Var2 = (aj4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    aj4Var2.setUseFromUserAsAvatar(z2);
                    aj4Var2.c.b(this.Q0, false);
                    aj4Var2.h(j2, this.W0, j7, j8, sj4.k3[((h2a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof t0a) {
                    t0a t0aVar = (t0a) view;
                    t0aVar.a.b(this.Q0, false);
                    t0aVar.L = str;
                    t0aVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        sb9 sb9Var;
        sb9 sb9Var2;
        sb9 sb9Var3;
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
                            aub.s(this.z0, ctb.y8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = ctb.z8;
                            aub.R(imageView2, ctb.f0(ctb.w0(null, i5, false), 1, -1), null, aub.M(i5), null);
                            this.z0.setOnClickListener(new gs8(this, (byte) 18));
                            this.I0.addView(this.z0, uxe.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(gl.o());
                        f2a f2aVar = this.A0;
                        int i6 = ctb.y8;
                        dw9 dw9Var = new dw9((byte) 19);
                        dw9 dw9Var2 = new dw9((byte) 20);
                        int P = aub.P(i6, -1, 0, 0.0f, null);
                        dw9Var2.a(P, f2aVar);
                        utb w = aub.w(101, f2aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = dw9Var;
                        w.o = dw9Var2;
                        w.m = false;
                        w.g = P;
                        r6 r6Var = this.I0;
                        f2a f2aVar2 = this.A0;
                        if (yk3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        r6Var.addView(f2aVar2, uxe.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new q02((byte) 23));
                        r7 h = this.I0.h(203, 2131230882, gl.M(54.0f), ve6.M0(2131754796, null));
                        this.E0 = h;
                        if (h.getIconView() != null) {
                            aub.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.h(200, 2131232232, gl.M(54.0f), ve6.M0(2131754873, null));
                        this.G0 = this.I0.h(201, 2131232173, gl.M(54.0f), ve6.M0(2131750539, null));
                        this.H0 = this.I0.h(202, 2131232116, gl.M(54.0f), ve6.M0(2131751555, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                b2a b2aVar = this.e0;
                if (b2aVar != null && (hk3Var = b2aVar.V) != null && hk3Var.a() != 0) {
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
                f2a f2aVar3 = this.A0;
                f2aVar3.setLayoutParams(f2aVar3.getLayoutParams());
            }
            if (yk3Var.getActionBar().getBackButton() != null && (yk3Var.getActionBar().getBackButton().getDrawable() instanceof m57)) {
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
                if ((getChildAt(i7) instanceof aj4) && (sb9Var3 = ((aj4) getChildAt(i7)).d) != null) {
                    sb9Var3.f();
                }
                if (getChildAt(i7) instanceof t0a) {
                    ((t0a) getChildAt(i7)).d(true);
                }
            }
            aj4 aj4Var = this.P0;
            if (aj4Var != null && (sb9Var2 = aj4Var.d) != null) {
                sb9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof aj4) && (sb9Var = ((aj4) view).d) != null) {
                    sb9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        l(false);
        nnc nncVar = this.N;
        if (nncVar != null) {
            nncVar.y.f();
        }
    }

    @Override
    public final void a(tjb tjbVar, RectF rectF) {
        tjbVar.b = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.g3;
        boolean z = false;
        d2a d2aVar = this.m0;
        if (i == i3) {
            if (fg7.s1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            d2aVar.X();
            d2aVar.O(true);
        } else if (i != nr7.y1 && i != nr7.r) {
            if (i == nr7.V0) {
                this.r0.O(true);
            } else if (i == nr7.A5) {
                Object obj = objArr[0];
                z1a z1aVar = this.y0;
                if (obj == z1aVar.T) {
                    z1aVar.O(true);
                }
            }
        } else {
            d2aVar.X();
            d2aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                tb9 tb9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        tb9Var = this.b0;
                    } else if (view == this.i0) {
                        tb9Var = this.l0;
                    } else if (view == this.n0) {
                        tb9Var = this.q0;
                    } else if (view == this.u0) {
                        tb9Var = this.x0;
                    } else {
                        t0a t0aVar = this.J0;
                        if (view == t0aVar) {
                            tb9Var = t0aVar.b;
                        } else {
                            co8 co8Var = this.s0;
                            if (view == co8Var) {
                                tb9Var = co8Var.c;
                            } else if (view instanceof aj4) {
                                tb9Var = ((aj4) view).b;
                            }
                        }
                    }
                }
                if (tb9Var != null) {
                    fl0.a(tb9Var, canvas, rectF, tb9Var, this);
                }
                if (view == frameLayout) {
                    aj4 aj4Var = this.P0;
                    if (aj4Var.getVisibility() == 0) {
                        eu euVar = aj4Var.b;
                        fl0.a(euVar, canvas, rectF, euVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final boolean f(si4 si4Var) {
        return this.C0.containsKey(si4Var);
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<qj4> getCurrentSearchFilters() {
        return this.D0;
    }

    public t0a getDownloadsContainer() {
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

    public wnc getTabsView() {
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
        rda rdaVar = this.Z0;
        if (rdaVar != null) {
            rdaVar.a();
            this.Z0 = null;
        }
        rda rdaVar2 = new rda(nr7.f(this.K0), this);
        rdaVar2.b(nr7.g3);
        rdaVar2.b(nr7.y1);
        rdaVar2.b(nr7.r);
        rdaVar2.b(nr7.V0);
        rdaVar2.b(nr7.A5);
        this.Z0 = rdaVar2;
        this.h0 = true;
        d2a d2aVar = this.m0;
        if (d2aVar != null) {
            d2aVar.O(false);
        }
        w1a w1aVar = this.r0;
        if (w1aVar != null) {
            w1aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        rda rdaVar = this.Z0;
        if (rdaVar != null) {
            rdaVar.a();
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
        b2a b2aVar = this.e0;
        aj4 aj4Var = this.P0;
        if (i == 0) {
            if (aj4Var.getVisibility() == 0) {
                aj4Var.i(this.O0, false);
                b2aVar.B0 = null;
            } else {
                aj4Var.i(null, false);
                qi4 qi4Var = this.O0;
                b2aVar.B0 = qi4Var;
                if (qi4Var != null) {
                    ((di3) qi4Var).i(false, null, b2aVar.z0, b2aVar.A0);
                }
            }
        } else if (view instanceof aj4) {
            if (i2 == 0 && aj4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((aj4) view).i(this.O0, z);
        }
        if (view2 instanceof aj4) {
            ((aj4) view2).i(null, false);
            return;
        }
        b2aVar.B0 = null;
        aj4Var.i(null, false);
    }

    @Override
    public final void s(a87 a87Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        si4 si4Var = new si4(a87Var.e1(), a87.B0(a87Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(si4Var)) {
            hashMap.remove(si4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(si4Var, a87Var);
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
                    aub.x(this, animatedVectorDrawable, ctb.y8, null, PorterDuff.Mode.SRC_IN);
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
                        if (!((a87) hashMap.get((si4) it.next())).Q) {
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
        if (view instanceof xja) {
            ((xja) view).b(hashMap.containsKey(si4Var), true);
        } else if (view instanceof joa) {
            ((joa) view).b(i, hashMap.containsKey(si4Var), true);
        } else if (view instanceof aka) {
            ((aka) view).f(hashMap.containsKey(si4Var), true);
        } else if (view instanceof tja) {
            ((tja) view).e(hashMap.containsKey(si4Var), true);
        } else if (view instanceof zx2) {
            ((zx2) view).c(hashMap.containsKey(si4Var), true);
        } else if (view instanceof tg3) {
            ((tg3) view).d0(hashMap.containsKey(si4Var), true);
        }
    }

    public void setBlurredBackgroundDrawableFactory(wl0 wl0Var) {
        this.a1 = wl0Var;
    }

    public void setFilteredSearchViewDelegate(qi4 qi4Var) {
        this.O0 = qi4Var;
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
            if (getChildAt(i2) instanceof aj4) {
                ((aj4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof t0a) {
                ((t0a) getChildAt(i2)).a.b(i, z);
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
        nnc nncVar = this.N;
        if (nncVar != null) {
            nncVar.g(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void w(a87 a87Var) {
        this.M0.presentFragment(M(this.K0, a87Var));
        R(false);
    }
}
