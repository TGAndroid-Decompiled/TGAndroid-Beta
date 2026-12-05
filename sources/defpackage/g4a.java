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
public abstract class g4a extends mqc implements dk4, nt7, bn5 {
    public d4a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public s7 E0;
    public s7 F0;
    public s7 G0;
    public s7 H0;
    public r6 I0;
    public r2a J0;
    public final int K0;
    public boolean L0;
    public final rl3 M0;
    public String N0;
    public uj4 O0;
    public final ek4 P0;
    public int Q0;
    public boolean R0;
    public final p35 S0;
    public final bua T0;
    public final int U0;
    public int V0;
    public final zn0 W;
    public final long W0;
    public int X0;
    public int Y0;
    public ofa Z0;
    public final FrameLayout a0;
    public jm0 a1;
    public final y2a b0;
    public final t3a c0;
    public final yd3 d0;
    public final z3a e0;
    public final g96 f0;
    public final yc9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final t3a j0;
    public final g96 k0;
    public final td9 l0;
    public final b4a m0;
    public final FrameLayout n0;
    public final t3a o0;
    public final g96 p0;
    public final td9 q0;
    public final u3a r0;
    public final bq8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final t3a v0;
    public final g96 w0;
    public final td9 x0;
    public final x3a y0;
    public ImageView z0;

    public g4a(Activity activity, rl3 rl3Var, int i, int i2, int i3, long j, p35 p35Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = nic.t0;
        this.K0 = i8;
        this.V0 = 0;
        this.U0 = i3;
        this.W0 = j;
        this.M0 = rl3Var;
        this.S0 = p35Var;
        yd3 yd3Var = new yd3();
        this.d0 = yd3Var;
        yd3Var.c = (short) 150;
        yd3Var.e = (short) 350;
        yd3Var.f = (short) 0;
        yd3Var.g = (short) 0;
        yd3Var.d = (short) 0;
        yd3Var.i = new OvershootInterpolator(1.1f);
        yd3Var.o = j63.h;
        yk3 yk3Var = (yk3) this;
        this.e0 = new z3a(yk3Var, activity, rl3Var, i, i2, yd3Var, rl3Var.G, rl3Var, activity);
        if (i2 == 15) {
            ArrayList o3 = rl3Var.o3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < o3.size(); i9 = iwe.c(i9, 1, ((TLRPC.Dialog) o3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        this.T0 = (bua) rl3Var.getFragmentView();
        y2a y2aVar = new y2a((byte) 1, activity, yk3Var);
        this.b0 = y2aVar;
        y2aVar.setItemAnimator(this.d0);
        y2aVar.setPivotY(0.0f);
        y2aVar.setClipToPadding(false);
        y2aVar.setAdapter(this.e0);
        y2aVar.setVerticalScrollBarEnabled(true);
        y2aVar.setInstantClick(true);
        if (ag6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        y2aVar.setVerticalScrollbarPosition(i4);
        g96 g96Var = new g96(1, false);
        this.f0 = g96Var;
        y2aVar.setLayoutManager(g96Var);
        y2aVar.X1 = true;
        y2aVar.Y1 = false;
        y2aVar.setOnScrollListener(new v3a(yk3Var, rl3Var, (byte) 2));
        y2aVar.H0(new ax9(yk3Var, (byte) 8));
        ek4 ek4Var = new ek4(this.M0);
        this.P0 = ek4Var;
        su suVar = ek4Var.b;
        suVar.setClipToPadding(false);
        suVar.j(new y3a(yk3Var, (byte) 1));
        suVar.H0(new ax9(yk3Var, (byte) 8));
        ek4Var.setUiCallback(this);
        ek4Var.setVisibility(8);
        ek4Var.setChatPreviewDelegate(p35Var);
        vn4 vn4Var = new vn4(activity, null);
        vn4Var.setViewType(1);
        t3a t3aVar = new t3a(yk3Var, activity, vn4Var, (byte) 2);
        this.c0 = t3aVar;
        t3aVar.d.setText(ag6.M0(2131747845, null));
        t3aVar.e.setVisibility(8);
        t3aVar.setVisibility(8);
        t3aVar.addView(vn4Var, 0);
        t3aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(t3aVar);
        frameLayout.addView(y2aVar);
        frameLayout.addView(ek4Var);
        y2aVar.setEmptyView(t3aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        a4a a4aVar = new a4a(yk3Var);
        a4aVar.m = false;
        a4aVar.C = false;
        j63 j63Var = j63.h;
        a4aVar.o(j63Var);
        a4aVar.n(350L);
        td9 td9Var = new td9(activity, null);
        this.l0 = td9Var;
        td9Var.setItemAnimator(a4aVar);
        td9Var.setPivotY(0.0f);
        td9Var.setVerticalScrollBarEnabled(true);
        td9Var.setInstantClick(true);
        if (ag6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        td9Var.setVerticalScrollbarPosition(i5);
        g96 g96Var2 = new g96(1, false);
        this.k0 = g96Var2;
        td9Var.setLayoutManager(g96Var2);
        td9Var.X1 = true;
        td9Var.Y1 = false;
        td9Var.setClipToPadding(false);
        vn4 vn4Var2 = new vn4(activity, null);
        vn4Var2.setViewType(1);
        t3a t3aVar2 = new t3a(yk3Var, activity, vn4Var2, (byte) 3);
        this.j0 = t3aVar2;
        t3aVar2.d.setText(ag6.M0(2131747845, null));
        t3aVar2.e.setVisibility(8);
        t3aVar2.setVisibility(8);
        t3aVar2.addView(vn4Var2, 0);
        t3aVar2.e(true, false);
        frameLayout2.addView(t3aVar2);
        frameLayout2.addView(td9Var);
        td9Var.setEmptyView(t3aVar2);
        b4a b4aVar = new b4a(yk3Var, td9Var, activity, this.K0, i3, rl3Var);
        this.m0 = b4aVar;
        td9Var.setAdapter(b4aVar);
        td9Var.setOnScrollListener(new v3a(yk3Var, rl3Var, (byte) 3));
        td9Var.H0(new ax9(yk3Var, (byte) 8));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        s3a s3aVar = new s3a(yk3Var);
        s3aVar.m = false;
        s3aVar.C = false;
        s3aVar.o(j63Var);
        s3aVar.n(350L);
        td9 td9Var2 = new td9(activity, null);
        this.q0 = td9Var2;
        td9Var2.setItemAnimator(s3aVar);
        td9Var2.setPivotY(0.0f);
        td9Var2.setClipToPadding(false);
        td9Var2.setVerticalScrollBarEnabled(true);
        td9Var2.setInstantClick(true);
        if (ag6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        td9Var2.setVerticalScrollbarPosition(i6);
        g96 g96Var3 = new g96(1, false);
        this.p0 = g96Var3;
        td9Var2.setLayoutManager(g96Var3);
        td9Var2.X1 = true;
        td9Var2.Y1 = false;
        vn4 vn4Var3 = new vn4(activity, null);
        vn4Var3.setViewType(1);
        t3a t3aVar3 = new t3a(yk3Var, activity, vn4Var3, (byte) 0);
        this.o0 = t3aVar3;
        t3aVar3.d.setText(ag6.M0(2131747845, null));
        t3aVar3.e.setVisibility(8);
        t3aVar3.setVisibility(8);
        t3aVar3.addView(vn4Var3, 0);
        t3aVar3.e(true, false);
        frameLayout3.addView(t3aVar3);
        frameLayout3.addView(td9Var2);
        td9Var2.setEmptyView(t3aVar3);
        u3a u3aVar = new u3a(yk3Var, td9Var2, activity, this.K0, i3);
        this.r0 = u3aVar;
        td9Var2.setAdapter(u3aVar);
        td9Var2.setOnScrollListener(new v3a(yk3Var, rl3Var, (byte) 0));
        td9Var2.H0(new ax9(yk3Var, (byte) 8));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        w3a w3aVar = new w3a(yk3Var);
        w3aVar.m = false;
        w3aVar.C = false;
        w3aVar.o(j63Var);
        w3aVar.n(350L);
        td9 td9Var3 = new td9(activity, null);
        this.x0 = td9Var3;
        td9Var3.setItemAnimator(w3aVar);
        td9Var3.setPivotY(0.0f);
        td9Var3.setVerticalScrollBarEnabled(true);
        td9Var3.setInstantClick(true);
        if (ag6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        td9Var3.setVerticalScrollbarPosition(i7);
        g96 g96Var4 = new g96(1, false);
        this.w0 = g96Var4;
        td9Var3.setLayoutManager(g96Var4);
        td9Var3.X1 = true;
        td9Var3.Y1 = false;
        td9Var3.setClipToPadding(false);
        vn4 vn4Var4 = new vn4(activity, null);
        vn4Var4.setViewType(1);
        t3a t3aVar4 = new t3a(yk3Var, activity, vn4Var4, (byte) 1);
        this.v0 = t3aVar4;
        t3aVar4.d.setText(ag6.M0(2131747845, null));
        t3aVar4.e.setVisibility(8);
        t3aVar4.setVisibility(8);
        t3aVar4.addView(vn4Var4, 0);
        t3aVar4.e(true, false);
        frameLayout4.addView(t3aVar4);
        frameLayout4.addView(td9Var3);
        td9Var3.setEmptyView(t3aVar4);
        x3a x3aVar = new x3a(yk3Var, td9Var3, activity, this.K0);
        this.y0 = x3aVar;
        td9Var3.setAdapter(x3aVar);
        td9Var3.setOnScrollListener(new v3a(yk3Var, rl3Var, (byte) 1));
        td9Var3.H0(new ax9(yk3Var, (byte) 8));
        this.g0 = new yc9(y2aVar, true);
        bq8 bq8Var = new bq8(activity, rl3Var);
        this.s0 = bq8Var;
        fhc fhcVar = bq8Var.c;
        fhcVar.setClipToPadding(false);
        fhcVar.j(new y3a(yk3Var, (byte) 0));
        fhcVar.H0(new ax9(yk3Var, (byte) 8));
        zn0 zn0Var = new zn0(yk3Var);
        this.W = zn0Var;
        setAdapter(zn0Var);
    }

    public static bw1 L(int i, e97 e97Var) {
        Bundle bundle = new Bundle();
        long B0 = e97.B0(e97Var.k);
        if (uh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (uh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = kh7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", e97Var.f1());
        return new bw1(bundle);
    }

    public static void P(FrameLayout frameLayout, td9 td9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            td9Var.w1(0, i, 0, i2);
        } else {
            td9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) td9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    @Override
    public final boolean A0() {
        return this.B0;
    }

    public final void K() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            R();
            bqc bqcVar = this.N;
            if (bqcVar != null && bqcVar.getCurrentTabId() != 0) {
                this.N.e(0, 0);
            }
            z3a z3aVar = this.e0;
            if (z3aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((vk4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                z3aVar.T(i, str);
            }
        }
    }

    public final int M(int i) {
        int i2 = 0;
        while (true) {
            zn0 zn0Var = this.W;
            ArrayList arrayList = (ArrayList) zn0Var.b;
            if (i2 < ((ArrayList) zn0Var.b).size()) {
                if (((f4a) arrayList.get(i2)).a == 3 && ((f4a) arrayList.get(i2)).b == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean N() {
        int i = this.K0;
        if (!nic.h(i).p() && !kh7.s1(i).N3()) {
            for (e97 e97Var : this.C0.values()) {
                if (e97Var.F0() != null && e97Var.F0().size >= 157286400) {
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
        t3a t3aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        t3a t3aVar2 = this.c0;
        if (isEmpty) {
            t3aVar2.e.setVisibility(8);
        } else {
            t3aVar2.e.setVisibility(0);
            t3aVar2.e.setText(ag6.a0(null, null, 2131747843, str));
        }
        z3a z3aVar = this.e0;
        al3 al3Var = z3aVar.V;
        if (al3Var != null) {
            j = al3Var.a();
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
            vk4 vk4Var = (vk4) arrayList.get(i2);
            byte b = vk4Var.d;
            if (b == 4) {
                TLObject tLObject = vk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !ne2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) vk4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                tk4 tk4Var = vk4Var.g;
                long j6 = tk4Var.b;
                j5 = tk4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        x3a x3aVar = this.y0;
        x3aVar.getClass();
        if (hj5.Y(str, null) == null) {
            K();
        }
        if (view == this.i0) {
            kh7.s1(this.K0).L0(0L);
            b4a b4aVar = this.m0;
            td9 td9Var = b4aVar.d;
            ArrayList arrayList2 = b4aVar.T;
            ArrayList arrayList3 = b4aVar.U;
            ArrayList arrayList4 = b4aVar.V;
            bf3 bf3Var = b4aVar.f0;
            b4aVar.X();
            if (!TextUtils.equals(str, b4aVar.e0)) {
                b4aVar.e0 = str;
                pl.r(bf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(b4aVar.e0);
                ArrayList arrayList5 = b4aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    b4aVar.O(true);
                    b4aVar.d0++;
                    z9 = false;
                    b4aVar.Z = false;
                    b4aVar.a0 = false;
                    b4aVar.b0 = false;
                    b4aVar.c0 = 0;
                    if (td9Var != null) {
                        td9Var.z0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    pl.f3(bf3Var, 1000L);
                    b4aVar.Z = true;
                    b4aVar.a0 = true;
                    b4aVar.O(true);
                    if (td9Var != null) {
                        z9 = false;
                        td9Var.z0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            u3a u3aVar = this.r0;
            td9 td9Var2 = u3aVar.d;
            em3 em3Var = u3aVar.i0;
            if (TextUtils.equals(str, u3aVar.h0)) {
                z8 = false;
            } else {
                u3aVar.h0 = str;
                pl.r(em3Var);
                boolean isEmpty3 = TextUtils.isEmpty(u3aVar.h0);
                ArrayList arrayList6 = u3aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    u3aVar.O(true);
                    u3aVar.g0++;
                    z8 = false;
                    u3aVar.c0 = false;
                    u3aVar.d0 = false;
                    u3aVar.e0 = false;
                    u3aVar.f0 = 0;
                    if (td9Var2 != null) {
                        td9Var2.z0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    pl.f3(em3Var, 1000L);
                    u3aVar.c0 = true;
                    u3aVar.d0 = true;
                    u3aVar.O(true);
                    if (td9Var2 != null) {
                        td9Var2.z0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                u3aVar.W();
            }
        } else {
            bq8 bq8Var = this.s0;
            if (view == bq8Var) {
                fhc fhcVar = bq8Var.c;
                ArrayList arrayList7 = bq8Var.n;
                if (!TextUtils.equals(bq8Var.x, str)) {
                    if (bq8Var.L >= 0) {
                        ConnectionsManager.getInstance(bq8Var.b).cancelRequest(bq8Var.L, true);
                        bq8Var.L = -1;
                    }
                    bq8Var.w = false;
                    bq8Var.I.setLoading(false);
                    bq8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        bq8Var.r = 0;
                        z7 = true;
                        bq8Var.M++;
                        bq8Var.s = false;
                        arrayList7.clear();
                        bq8Var.a(false);
                    } else {
                        z7 = true;
                        bq8Var.b(str);
                        bq8Var.r = 0;
                        bq8Var.M++;
                        bq8Var.s = false;
                        arrayList7.clear();
                    }
                    bq8Var.d();
                    fhcVar.z0(0);
                    fhcVar.g3.O(z7);
                }
            } else if (view == this.u0) {
                if (hj5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    x3aVar.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                ek4 ek4Var = this.P0;
                if ((i4 == 0 && this.W0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    z3aVar.T(i3, str);
                    z3aVar.B0 = this.O0;
                    ek4Var.animate().setListener(null).cancel();
                    ek4Var.i(null, false);
                    if (z) {
                        if (z3aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        t3aVar2.e(!z5, false);
                        if (z3aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        t3aVar2.e(z6, false);
                    } else if (!z3aVar.M()) {
                        if (z3aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        t3aVar2.e(z4, true);
                    }
                    if (z) {
                        ek4Var.setVisibility(8);
                    } else if (ek4Var.getVisibility() != 8) {
                        ek4Var.animate().alpha(0.0f).setListener(new x49(this, (byte) 9)).setDuration(150L).start();
                    }
                    ek4Var.setTag(null);
                    t3aVar = t3aVar2;
                } else {
                    boolean z10 = true;
                    ek4Var.setTag(1);
                    ek4Var.i(this.O0, false);
                    ek4Var.animate().setListener(null).cancel();
                    if (z) {
                        ek4Var.setVisibility(0);
                        ek4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (ek4Var.getVisibility() != 0) {
                            ek4Var.setVisibility(0);
                            ek4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        ek4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    t3aVar = t3aVar2;
                    this.P0.h(j2, this.W0, j4, j5, null, i3, str, z3);
                    t3aVar.setVisibility(8);
                }
                t3aVar.b(this.Q0, false);
                ek4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof ek4) {
                    ek4 ek4Var2 = (ek4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ek4Var2.setUseFromUserAsAvatar(z2);
                    ek4Var2.c.b(this.Q0, false);
                    ek4Var2.h(j2, this.W0, j7, j8, xk4.k3[((f4a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof r2a) {
                    r2a r2aVar = (r2a) view;
                    r2aVar.a.b(this.Q0, false);
                    r2aVar.L = str;
                    r2aVar.d(false);
                }
            }
        }
    }

    public final void Q(boolean z) {
        sd9 sd9Var;
        sd9 sd9Var2;
        sd9 sd9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        al3 al3Var;
        int i4;
        if (this.B0 != z) {
            rl3 rl3Var = this.M0;
            if (z) {
                if (!rl3Var.getActionBar().C()) {
                    if (!rl3Var.getActionBar().f("search_view_pager")) {
                        this.I0 = rl3Var.getActionBar().t("search_view_pager");
                        if (rl3Var.X) {
                            ImageView imageView = new ImageView(getContext());
                            this.z0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.z0.setImageDrawable(new ee0(true));
                            jwb.s(this.z0, lvb.y8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = lvb.z8;
                            jwb.R(imageView2, lvb.f0(lvb.w0(null, i5, false), 1, -1), null, jwb.M(i5), null);
                            this.z0.setOnClickListener(new au8(this, (byte) 19));
                            this.I0.addView(this.z0, j0f.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(pl.o());
                        d4a d4aVar = this.A0;
                        int i6 = lvb.y8;
                        zv9 zv9Var = new zv9((byte) 23);
                        zv9 zv9Var2 = new zv9((byte) 24);
                        int P = jwb.P(i6, -1, 0, 0.0f, null);
                        zv9Var2.e(P, d4aVar);
                        dwb w = jwb.w(101, d4aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = zv9Var;
                        w.o = zv9Var2;
                        w.m = false;
                        w.g = P;
                        r6 r6Var = this.I0;
                        d4a d4aVar2 = this.A0;
                        if (rl3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        r6Var.addView(d4aVar2, j0f.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new d12((byte) 23));
                        s7 h = this.I0.h(203, 2131230882, pl.M(54.0f), ag6.M0(2131754796, null));
                        this.E0 = h;
                        if (h.getIconView() != null) {
                            jwb.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.h(200, 2131232232, pl.M(54.0f), ag6.M0(2131754873, null));
                        this.G0 = this.I0.h(201, 2131232173, pl.M(54.0f), ag6.M0(2131750539, null));
                        this.H0 = this.I0.h(202, 2131232116, pl.M(54.0f), ag6.M0(2131751555, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                z3a z3aVar = this.e0;
                if (z3aVar != null && (al3Var = z3aVar.V) != null && al3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A0.getLayoutParams();
                if (rl3Var.X) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = pl.M(i2 + i3);
                d4a d4aVar3 = this.A0;
                d4aVar3.setLayoutParams(d4aVar3.getLayoutParams());
            }
            if (rl3Var.getActionBar().getBackButton() != null && (rl3Var.getActionBar().getBackButton().getDrawable() instanceof q67)) {
                ee0 ee0Var = new ee0(false);
                rl3Var.getActionBar().setBackButtonDrawable(ee0Var);
                ee0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                pl.v1(rl3Var.getParentActivity().getCurrentFocus());
                rl3Var.getActionBar().V(null, null);
                this.A0.a(hashMap.size(), false);
                s7 s7Var = this.E0;
                if (N()) {
                    i = 0;
                } else {
                    i = 8;
                }
                s7Var.setVisibility(i);
                this.F0.setVisibility(0);
                this.G0.setVisibility(0);
                this.H0.setVisibility(0);
                return;
            }
            rl3Var.getActionBar().B();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof ek4) && (sd9Var3 = ((ek4) getChildAt(i7)).d) != null) {
                    sd9Var3.f();
                }
                if (getChildAt(i7) instanceof r2a) {
                    ((r2a) getChildAt(i7)).d(true);
                }
            }
            ek4 ek4Var = this.P0;
            if (ek4Var != null && (sd9Var2 = ek4Var.d) != null) {
                sd9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof ek4) && (sd9Var = ((ek4) view).d) != null) {
                    sd9Var.f();
                }
            }
        }
    }

    public final void R() {
        this.W.l();
        l(false);
        bqc bqcVar = this.N;
        if (bqcVar != null) {
            bqcVar.y.f();
        }
    }

    @Override
    public final void a(amb ambVar, RectF rectF) {
        ambVar.b = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.i3;
        boolean z = false;
        b4a b4aVar = this.m0;
        if (i == i3) {
            if (kh7.s1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            b4aVar.X();
            b4aVar.O(true);
        } else if (i != rt7.A1 && i != rt7.r) {
            if (i == rt7.X0) {
                this.r0.O(true);
            } else if (i == rt7.C5) {
                Object obj = objArr[0];
                x3a x3aVar = this.y0;
                if (obj == x3aVar.T) {
                    x3aVar.O(true);
                }
            }
        } else {
            b4aVar.X();
            b4aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                td9 td9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        td9Var = this.b0;
                    } else if (view == this.i0) {
                        td9Var = this.l0;
                    } else if (view == this.n0) {
                        td9Var = this.q0;
                    } else if (view == this.u0) {
                        td9Var = this.x0;
                    } else {
                        r2a r2aVar = this.J0;
                        if (view == r2aVar) {
                            td9Var = r2aVar.b;
                        } else {
                            bq8 bq8Var = this.s0;
                            if (view == bq8Var) {
                                td9Var = bq8Var.c;
                            } else if (view instanceof ek4) {
                                td9Var = ((ek4) view).b;
                            }
                        }
                    }
                }
                if (td9Var != null) {
                    sl0.a(td9Var, canvas, rectF, td9Var, this);
                }
                if (view == frameLayout) {
                    ek4 ek4Var = this.P0;
                    if (ek4Var.getVisibility() == 0) {
                        su suVar = ek4Var.b;
                        sl0.a(suVar, canvas, rectF, suVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final boolean f(wj4 wj4Var) {
        return this.C0.containsKey(wj4Var);
    }

    public r6 getActionMode() {
        return this.I0;
    }

    public ArrayList<vk4> getCurrentSearchFilters() {
        return this.D0;
    }

    public r2a getDownloadsContainer() {
        return this.J0;
    }

    public int getFolderId() {
        return this.U0;
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    public s7 getSpeedItem() {
        return this.E0;
    }

    public lqc getTabsView() {
        return this.N;
    }

    @Override
    public final void i0(e97 e97Var) {
        this.M0.presentFragment(L(this.K0, e97Var));
        Q(false);
    }

    @Override
    public final void j() {
        Q(true);
    }

    @Override
    public final void n(e97 e97Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        wj4 wj4Var = new wj4(e97Var.f1(), e97.B0(e97Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(wj4Var)) {
            hashMap.remove(wj4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(wj4Var, e97Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            Q(false);
        } else {
            this.A0.a(hashMap.size(), true);
            s7 s7Var = this.F0;
            if (s7Var != null) {
                if (hashMap.size() == 1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                s7Var.setVisibility(i3);
            }
            if (this.E0 != null) {
                boolean N = N();
                if (N) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.E0.getVisibility() != i2) {
                    this.E0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.E0.getIconView().getDrawable();
                    jwb.x(this, animatedVectorDrawable, lvb.y8, null, PorterDuff.Mode.SRC_IN);
                    if (N) {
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
                        if (!((e97) hashMap.get((wj4) it.next())).Q) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                s7 s7Var2 = this.H0;
                if (!z) {
                    i4 = 8;
                }
                s7Var2.setVisibility(i4);
            }
        }
        if (view instanceof vla) {
            ((vla) view).b(hashMap.containsKey(wj4Var), true);
        } else if (view instanceof gqa) {
            ((gqa) view).b(i, hashMap.containsKey(wj4Var), true);
        } else if (view instanceof yla) {
            ((yla) view).f(hashMap.containsKey(wj4Var), true);
        } else if (view instanceof qla) {
            ((qla) view).e(hashMap.containsKey(wj4Var), true);
        } else if (view instanceof sy2) {
            ((sy2) view).c(hashMap.containsKey(wj4Var), true);
        } else if (view instanceof mh3) {
            ((mh3) view).d0(hashMap.containsKey(wj4Var), true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ofa ofaVar = this.Z0;
        if (ofaVar != null) {
            ofaVar.a();
            this.Z0 = null;
        }
        ofa ofaVar2 = new ofa(rt7.f(this.K0), this);
        ofaVar2.b(rt7.i3);
        ofaVar2.b(rt7.A1);
        ofaVar2.b(rt7.r);
        ofaVar2.b(rt7.X0);
        ofaVar2.b(rt7.C5);
        this.Z0 = ofaVar2;
        this.h0 = true;
        b4a b4aVar = this.m0;
        if (b4aVar != null) {
            b4aVar.O(false);
        }
        u3a u3aVar = this.r0;
        if (u3aVar != null) {
            u3aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        ofa ofaVar = this.Z0;
        if (ofaVar != null) {
            ofaVar.a();
            this.Z0 = null;
        }
    }

    @Override
    public final void q() {
        this.T0.L();
    }

    @Override
    public final void s(View view, View view2, int i, int i2) {
        boolean z;
        z3a z3aVar = this.e0;
        ek4 ek4Var = this.P0;
        if (i == 0) {
            if (ek4Var.getVisibility() == 0) {
                ek4Var.i(this.O0, false);
                z3aVar.B0 = null;
            } else {
                ek4Var.i(null, false);
                uj4 uj4Var = this.O0;
                z3aVar.B0 = uj4Var;
                if (uj4Var != null) {
                    ((wi3) uj4Var).i(false, null, z3aVar.z0, z3aVar.A0);
                }
            }
        } else if (view instanceof ek4) {
            if (i2 == 0 && ek4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((ek4) view).i(this.O0, z);
        }
        if (view2 instanceof ek4) {
            ((ek4) view2).i(null, false);
            return;
        }
        z3aVar.B0 = null;
        ek4Var.i(null, false);
    }

    public void setBlurredBackgroundDrawableFactory(jm0 jm0Var) {
        this.a1 = jm0Var;
    }

    public void setFilteredSearchViewDelegate(uj4 uj4Var) {
        this.O0 = uj4Var;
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
            if (getChildAt(i2) instanceof ek4) {
                ((ek4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof r2a) {
                ((r2a) getChildAt(i2)).a.b(i, z);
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
        bqc bqcVar = this.N;
        if (bqcVar != null) {
            bqcVar.g(1.0f, i);
        }
        invalidate();
    }
}
