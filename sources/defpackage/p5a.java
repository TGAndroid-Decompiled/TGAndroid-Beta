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
public abstract class p5a extends tff implements tl4, uv7, lp5 {
    public final kf9 A0;
    public final g5a B0;
    public ImageView C0;
    public m5a D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public r7 H0;
    public r7 I0;
    public r7 J0;
    public r7 K0;
    public r6 L0;
    public e4a M0;
    public final int N0;
    public boolean O0;
    public final zm3 P0;
    public String Q0;
    public ll4 R0;
    public final ul4 S0;
    public int T0;
    public boolean U0;
    public final gm3 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public fha b1;
    public final ap0 c0;
    public kn0 c1;
    public final FrameLayout d0;
    public final sc8 e0;
    public final c5a f0;
    public final qe3 g0;
    public final i5a h0;
    public final tb6 i0;
    public final pe9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final c5a m0;
    public final tb6 n0;
    public final kf9 o0;
    public final k5a p0;
    public final FrameLayout q0;
    public final c5a r0;
    public final tb6 s0;
    public final kf9 t0;
    public final d5a u0;
    public final zr8 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final c5a y0;
    public final tb6 z0;

    public p5a(Activity activity, zm3 zm3Var, int i, int i2, int i3, long j, gm3 gm3Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i8 = b6f.w0;
        this.N0 = i8;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = zm3Var;
        this.V0 = gm3Var;
        qe3 qe3Var = new qe3();
        this.g0 = qe3Var;
        qe3Var.c = (short) 150;
        qe3Var.e = (short) 350;
        qe3Var.f = (short) 0;
        qe3Var.g = (short) 0;
        qe3Var.d = (short) 0;
        qe3Var.i = new OvershootInterpolator(1.1f);
        qe3Var.o = h63.h;
        hm3 hm3Var = (hm3) this;
        this.h0 = new i5a(hm3Var, activity, zm3Var, i, i2, qe3Var, zm3Var.J, zm3Var, activity);
        if (i2 == 15) {
            ArrayList v3 = zm3Var.v3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < v3.size(); i9 = fhg.f(i9, 1, ((yxb) v3.get(i9)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        sc8 sc8Var = new sc8((byte) 4, activity, hm3Var);
        this.e0 = sc8Var;
        sc8Var.setItemAnimator(this.g0);
        sc8Var.setPivotY(0.0f);
        sc8Var.setClipToPadding(false);
        sc8Var.setAdapter(this.h0);
        sc8Var.setVerticalScrollBarEnabled(true);
        sc8Var.setInstantClick(true);
        if (ki6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        sc8Var.setVerticalScrollbarPosition(i4);
        tb6 tb6Var = new tb6(1, false);
        this.i0 = tb6Var;
        sc8Var.setLayoutManager(tb6Var);
        sc8Var.a2 = true;
        sc8Var.b2 = false;
        sc8Var.setOnScrollListener(new e5a(hm3Var, zm3Var, (byte) 2));
        sc8Var.J0(new vm9(hm3Var, (byte) 24));
        ul4 ul4Var = new ul4(this.P0);
        this.S0 = ul4Var;
        ov ovVar = ul4Var.b;
        ovVar.setClipToPadding(false);
        ovVar.l(new h5a(hm3Var, (byte) 1));
        ovVar.J0(new vm9(hm3Var, (byte) 24));
        ul4Var.setUiCallback(this);
        ul4Var.setVisibility(8);
        ul4Var.setChatPreviewDelegate(gm3Var);
        kp4 kp4Var = new kp4(activity, null);
        kp4Var.setViewType(1);
        c5a c5aVar = new c5a(hm3Var, activity, kp4Var, (byte) 2);
        this.f0 = c5aVar;
        c5aVar.d.setText(ki6.M0(2131747736, null));
        c5aVar.e.setVisibility(8);
        c5aVar.setVisibility(8);
        c5aVar.addView(kp4Var, 0);
        c5aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(c5aVar);
        frameLayout.addView(sc8Var);
        frameLayout.addView(ul4Var);
        sc8Var.setEmptyView(c5aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        j5a j5aVar = new j5a(hm3Var);
        j5aVar.m = false;
        j5aVar.C = false;
        h63 h63Var = h63.h;
        j5aVar.o(h63Var);
        j5aVar.n(350L);
        kf9 kf9Var = new kf9(activity, null);
        this.o0 = kf9Var;
        kf9Var.setItemAnimator(j5aVar);
        kf9Var.setPivotY(0.0f);
        kf9Var.setVerticalScrollBarEnabled(true);
        kf9Var.setInstantClick(true);
        if (ki6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        kf9Var.setVerticalScrollbarPosition(i5);
        tb6 tb6Var2 = new tb6(1, false);
        this.n0 = tb6Var2;
        kf9Var.setLayoutManager(tb6Var2);
        kf9Var.a2 = true;
        kf9Var.b2 = false;
        kf9Var.setClipToPadding(false);
        kp4 kp4Var2 = new kp4(activity, null);
        kp4Var2.setViewType(1);
        c5a c5aVar2 = new c5a(hm3Var, activity, kp4Var2, (byte) 3);
        this.m0 = c5aVar2;
        c5aVar2.d.setText(ki6.M0(2131747736, null));
        c5aVar2.e.setVisibility(8);
        c5aVar2.setVisibility(8);
        c5aVar2.addView(kp4Var2, 0);
        c5aVar2.e(true, false);
        frameLayout2.addView(c5aVar2);
        frameLayout2.addView(kf9Var);
        kf9Var.setEmptyView(c5aVar2);
        k5a k5aVar = new k5a(hm3Var, kf9Var, activity, this.N0, i3, zm3Var);
        this.p0 = k5aVar;
        kf9Var.setAdapter(k5aVar);
        kf9Var.setOnScrollListener(new e5a(hm3Var, zm3Var, (byte) 3));
        kf9Var.J0(new vm9(hm3Var, (byte) 24));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        b5a b5aVar = new b5a(hm3Var);
        b5aVar.m = false;
        b5aVar.C = false;
        b5aVar.o(h63Var);
        b5aVar.n(350L);
        kf9 kf9Var2 = new kf9(activity, null);
        this.t0 = kf9Var2;
        kf9Var2.setItemAnimator(b5aVar);
        kf9Var2.setPivotY(0.0f);
        kf9Var2.setClipToPadding(false);
        kf9Var2.setVerticalScrollBarEnabled(true);
        kf9Var2.setInstantClick(true);
        if (ki6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        kf9Var2.setVerticalScrollbarPosition(i6);
        tb6 tb6Var3 = new tb6(1, false);
        this.s0 = tb6Var3;
        kf9Var2.setLayoutManager(tb6Var3);
        kf9Var2.a2 = true;
        kf9Var2.b2 = false;
        kp4 kp4Var3 = new kp4(activity, null);
        kp4Var3.setViewType(1);
        c5a c5aVar3 = new c5a(hm3Var, activity, kp4Var3, (byte) 0);
        this.r0 = c5aVar3;
        c5aVar3.d.setText(ki6.M0(2131747736, null));
        c5aVar3.e.setVisibility(8);
        c5aVar3.setVisibility(8);
        c5aVar3.addView(kp4Var3, 0);
        c5aVar3.e(true, false);
        frameLayout3.addView(c5aVar3);
        frameLayout3.addView(kf9Var2);
        kf9Var2.setEmptyView(c5aVar3);
        d5a d5aVar = new d5a(hm3Var, kf9Var2, activity, this.N0, i3);
        this.u0 = d5aVar;
        kf9Var2.setAdapter(d5aVar);
        kf9Var2.setOnScrollListener(new e5a(hm3Var, zm3Var, (byte) 0));
        kf9Var2.J0(new vm9(hm3Var, (byte) 24));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        f5a f5aVar = new f5a(hm3Var);
        f5aVar.m = false;
        f5aVar.C = false;
        f5aVar.o(h63Var);
        f5aVar.n(350L);
        kf9 kf9Var3 = new kf9(activity, null);
        this.A0 = kf9Var3;
        kf9Var3.setItemAnimator(f5aVar);
        kf9Var3.setPivotY(0.0f);
        kf9Var3.setVerticalScrollBarEnabled(true);
        kf9Var3.setInstantClick(true);
        if (ki6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        kf9Var3.setVerticalScrollbarPosition(i7);
        tb6 tb6Var4 = new tb6(1, false);
        this.z0 = tb6Var4;
        kf9Var3.setLayoutManager(tb6Var4);
        kf9Var3.a2 = true;
        kf9Var3.b2 = false;
        kf9Var3.setClipToPadding(false);
        kp4 kp4Var4 = new kp4(activity, null);
        kp4Var4.setViewType(1);
        c5a c5aVar4 = new c5a(hm3Var, activity, kp4Var4, (byte) 1);
        this.y0 = c5aVar4;
        c5aVar4.d.setText(ki6.M0(2131747736, null));
        c5aVar4.e.setVisibility(8);
        c5aVar4.setVisibility(8);
        c5aVar4.addView(kp4Var4, 0);
        c5aVar4.e(true, false);
        frameLayout4.addView(c5aVar4);
        frameLayout4.addView(kf9Var3);
        kf9Var3.setEmptyView(c5aVar4);
        g5a g5aVar = new g5a(hm3Var, kf9Var3, activity, this.N0);
        this.B0 = g5aVar;
        kf9Var3.setAdapter(g5aVar);
        kf9Var3.setOnScrollListener(new e5a(hm3Var, zm3Var, (byte) 1));
        kf9Var3.J0(new vm9(hm3Var, (byte) 24));
        this.j0 = new pe9(sc8Var, true);
        zr8 zr8Var = new zr8(activity, zm3Var);
        this.v0 = zr8Var;
        t4f t4fVar = zr8Var.c;
        t4fVar.setClipToPadding(false);
        t4fVar.l(new h5a(hm3Var, (byte) 0));
        t4fVar.J0(new vm9(hm3Var, (byte) 24));
        ap0 ap0Var = new ap0(hm3Var);
        this.c0 = ap0Var;
        setAdapter(ap0Var);
    }

    public static yv1 M(int i, xa7 xa7Var) {
        Bundle bundle = new Bundle();
        long E0 = xa7.E0(xa7Var.k);
        if (fj3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (fj3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            tub O0 = gj7.w1(j5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", xa7Var.j1());
        return new yv1(bundle);
    }

    public static void Q(FrameLayout frameLayout, kf9 kf9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            kf9Var.y1(0, i, 0, i2);
        } else {
            kf9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kf9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            jff jffVar = this.Q;
            if (jffVar != null && jffVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            i5a i5aVar = this.h0;
            if (i5aVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((km4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                i5aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            ap0 ap0Var = this.c0;
            ArrayList arrayList = (ArrayList) ap0Var.b;
            if (i2 < ((ArrayList) ap0Var.b).size()) {
                if (((o5a) arrayList.get(i2)).a == 3 && ((o5a) arrayList.get(i2)).b == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final boolean O() {
        int i = this.N0;
        if (!b6f.h(i).p() && !gj7.w1(i).T3()) {
            for (xa7 xa7Var : this.F0.values()) {
                if (xa7Var.I0() != null && xa7Var.I0().size >= 157286400) {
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
        c5a c5aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        c5a c5aVar2 = this.f0;
        if (isEmpty) {
            c5aVar2.e.setVisibility(8);
        } else {
            c5aVar2.e.setVisibility(0);
            c5aVar2.e.setText(ki6.a0(null, null, 2131747734, str));
        }
        i5a i5aVar = this.h0;
        dl3 dl3Var = i5aVar.Y;
        if (dl3Var != null) {
            j = dl3Var.a();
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
            km4 km4Var = (km4) arrayList.get(i2);
            byte b = km4Var.d;
            if (b == 4) {
                TLObject tLObject = km4Var.f;
                if (tLObject instanceof qzc) {
                    j3 = ((qzc) tLObject).id;
                } else if ((tLObject instanceof tub) && !pe2.Y((tub) tLObject)) {
                    j3 = -((tub) km4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                im4 im4Var = km4Var.g;
                long j6 = im4Var.b;
                j5 = im4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        g5a g5aVar = this.B0;
        g5aVar.getClass();
        if (sl5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            gj7.w1(this.N0).N0(0L);
            k5a k5aVar = this.p0;
            kf9 kf9Var = k5aVar.d;
            ArrayList arrayList2 = k5aVar.W;
            ArrayList arrayList3 = k5aVar.X;
            ArrayList arrayList4 = k5aVar.Y;
            ed3 ed3Var = k5aVar.i0;
            k5aVar.X();
            if (!TextUtils.equals(str, k5aVar.h0)) {
                k5aVar.h0 = str;
                nm.r(ed3Var);
                boolean isEmpty2 = TextUtils.isEmpty(k5aVar.h0);
                ArrayList arrayList5 = k5aVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    k5aVar.O(true);
                    k5aVar.g0++;
                    z9 = false;
                    k5aVar.c0 = false;
                    k5aVar.d0 = false;
                    k5aVar.e0 = false;
                    k5aVar.f0 = 0;
                    if (kf9Var != null) {
                        kf9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    nm.i3(ed3Var, 1000L);
                    k5aVar.c0 = true;
                    k5aVar.d0 = true;
                    k5aVar.O(true);
                    if (kf9Var != null) {
                        z9 = false;
                        kf9Var.B0(0);
                    }
                }
                this.m0.b(this.T0, z9);
            }
            z9 = false;
            this.m0.b(this.T0, z9);
        } else if (view == this.q0) {
            d5a d5aVar = this.u0;
            kf9 kf9Var2 = d5aVar.d;
            nn3 nn3Var = d5aVar.l0;
            if (TextUtils.equals(str, d5aVar.k0)) {
                z8 = false;
            } else {
                d5aVar.k0 = str;
                nm.r(nn3Var);
                boolean isEmpty3 = TextUtils.isEmpty(d5aVar.k0);
                ArrayList arrayList6 = d5aVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    d5aVar.O(true);
                    d5aVar.j0++;
                    z8 = false;
                    d5aVar.f0 = false;
                    d5aVar.g0 = false;
                    d5aVar.h0 = false;
                    d5aVar.i0 = 0;
                    if (kf9Var2 != null) {
                        kf9Var2.B0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    nm.i3(nn3Var, 1000L);
                    d5aVar.f0 = true;
                    d5aVar.g0 = true;
                    d5aVar.O(true);
                    if (kf9Var2 != null) {
                        kf9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z8);
            if (TextUtils.isEmpty(str)) {
                d5aVar.W();
            }
        } else {
            zr8 zr8Var = this.v0;
            if (view == zr8Var) {
                t4f t4fVar = zr8Var.c;
                ArrayList arrayList7 = zr8Var.n;
                if (!TextUtils.equals(zr8Var.x, str)) {
                    if (zr8Var.O >= 0) {
                        ConnectionsManager.getInstance(zr8Var.b).cancelRequest(zr8Var.O, true);
                        zr8Var.O = -1;
                    }
                    zr8Var.w = false;
                    zr8Var.L.setLoading(false);
                    zr8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        zr8Var.r = 0;
                        z7 = true;
                        zr8Var.P++;
                        zr8Var.s = false;
                        arrayList7.clear();
                        zr8Var.a(false);
                    } else {
                        z7 = true;
                        zr8Var.b(str);
                        zr8Var.r = 0;
                        zr8Var.P++;
                        zr8Var.s = false;
                        arrayList7.clear();
                    }
                    zr8Var.d();
                    t4fVar.B0(0);
                    t4fVar.j3.O(z7);
                }
            } else if (view == this.x0) {
                if (sl5.Y(str, null) != null) {
                    if (z) {
                        this.z0.g1(0, 0);
                    }
                    g5aVar.Z(str);
                    this.y0.b(this.T0, false);
                }
            } else if (view == this.d0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                ul4 ul4Var = this.S0;
                if ((i4 == 0 && this.Y0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.O0 = false;
                    i5aVar.T(i3, str);
                    i5aVar.E0 = this.R0;
                    ul4Var.animate().setListener(null).cancel();
                    ul4Var.i(null, false);
                    if (z) {
                        if (i5aVar.H0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c5aVar2.e(!z5, false);
                        if (i5aVar.H0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        c5aVar2.e(z6, false);
                    } else if (!i5aVar.M()) {
                        if (i5aVar.H0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c5aVar2.e(z4, true);
                    }
                    if (z) {
                        ul4Var.setVisibility(8);
                    } else if (ul4Var.getVisibility() != 8) {
                        ul4Var.animate().alpha(0.0f).setListener(new kw8(this, (byte) 16)).setDuration(150L).start();
                    }
                    ul4Var.setTag(null);
                    c5aVar = c5aVar2;
                } else {
                    boolean z10 = true;
                    ul4Var.setTag(1);
                    ul4Var.i(this.R0, false);
                    ul4Var.animate().setListener(null).cancel();
                    if (z) {
                        ul4Var.setVisibility(0);
                        ul4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (ul4Var.getVisibility() != 0) {
                            ul4Var.setVisibility(0);
                            ul4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        ul4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    c5aVar = c5aVar2;
                    this.S0.h(j2, this.Y0, j4, j5, null, i3, str, z3);
                    c5aVar.setVisibility(8);
                }
                c5aVar.b(this.T0, false);
                ul4Var.c.b(this.T0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof ul4) {
                    ul4 ul4Var2 = (ul4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ul4Var2.setUseFromUserAsAvatar(z2);
                    ul4Var2.c.b(this.T0, false);
                    ul4Var2.h(j2, this.Y0, j7, j8, mm4.n3[((o5a) ((ArrayList) this.c0.b).get(i)).b], z11, str, z);
                } else if (view instanceof e4a) {
                    e4a e4aVar = (e4a) view;
                    e4aVar.a.b(this.T0, false);
                    e4aVar.O = str;
                    e4aVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        jf9 jf9Var;
        jf9 jf9Var2;
        jf9 jf9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        dl3 dl3Var;
        int i4;
        if (this.E0 != z) {
            zm3 zm3Var = this.P0;
            if (z) {
                if (!zm3Var.getActionBar().D()) {
                    if (!zm3Var.getActionBar().e("search_view_pager")) {
                        this.L0 = zm3Var.getActionBar().v("search_view_pager");
                        if (zm3Var.a0) {
                            ImageView imageView = new ImageView(getContext());
                            this.C0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.C0.setImageDrawable(new ff0(true));
                            cke.s(this.C0, aje.s8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.C0;
                            int i5 = aje.t8;
                            cke.R(imageView2, aje.d0(aje.v0(null, i5, false), 1, -1), null, cke.M(i5), null);
                            this.C0.setOnClickListener(new fr8(this, (byte) 24));
                            this.L0.addView(this.C0, nqh.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.L0.getContext());
                        this.D0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.D0.setTypeface(nm.o());
                        m5a m5aVar = this.D0;
                        int i6 = aje.s8;
                        dm9 dm9Var = new dm9((byte) 28);
                        dm9 dm9Var2 = new dm9((byte) 29);
                        int P = cke.P(i6, -1, 0, 0.0f, null);
                        dm9Var2.b(P, m5aVar);
                        wje w = cke.w(101, m5aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = dm9Var;
                        w.o = dm9Var2;
                        w.m = false;
                        w.g = P;
                        r6 r6Var = this.L0;
                        m5a m5aVar2 = this.D0;
                        if (zm3Var.a0) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        r6Var.addView(m5aVar2, nqh.m(1.0f, 0, -1, i4, 0, 0));
                        this.D0.setOnTouchListener(new q52((byte) 19));
                        r7 g = this.L0.g(203, 2131230883, nm.M(54.0f), ki6.M0(2131754796, null));
                        this.H0 = g;
                        if (g.getIconView() != null) {
                            cke.s(this.H0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.I0 = this.L0.g(200, 2131232239, nm.M(54.0f), ki6.M0(2131754873, null));
                        this.J0 = this.L0.g(201, 2131232180, nm.M(54.0f), ki6.M0(2131750505, null));
                        this.K0 = this.L0.g(202, 2131232123, nm.M(54.0f), ki6.M0(2131751521, null));
                    }
                } else {
                    return;
                }
            }
            if (this.D0 != null) {
                i5a i5aVar = this.h0;
                if (i5aVar != null && (dl3Var = i5aVar.Y) != null && dl3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.D0.getLayoutParams();
                if (zm3Var.a0) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = nm.M(i2 + i3);
                m5a m5aVar3 = this.D0;
                m5aVar3.setLayoutParams(m5aVar3.getLayoutParams());
            }
            if (zm3Var.getActionBar().getBackButton() != null && (zm3Var.getActionBar().getBackButton().getDrawable() instanceof l87)) {
                ff0 ff0Var = new ff0(false);
                zm3Var.getActionBar().setBackButtonDrawable(ff0Var);
                ff0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                nm.x1(zm3Var.getParentActivity().getCurrentFocus());
                zm3Var.getActionBar().W(null, null);
                this.D0.a(hashMap.size(), false);
                r7 r7Var = this.H0;
                if (O()) {
                    i = 0;
                } else {
                    i = 8;
                }
                r7Var.setVisibility(i);
                this.I0.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                return;
            }
            zm3Var.getActionBar().C();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof ul4) && (jf9Var3 = ((ul4) getChildAt(i7)).d) != null) {
                    jf9Var3.f();
                }
                if (getChildAt(i7) instanceof e4a) {
                    ((e4a) getChildAt(i7)).d(true);
                }
            }
            ul4 ul4Var = this.S0;
            if (ul4Var != null && (jf9Var2 = ul4Var.d) != null) {
                jf9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof ul4) && (jf9Var = ((ul4) view).d) != null) {
                    jf9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        n(false);
        jff jffVar = this.Q;
        if (jffVar != null) {
            jffVar.b();
        }
    }

    @Override
    public final void a(wmb wmbVar, RectF rectF) {
        wmbVar.b = true;
    }

    @Override
    public final boolean b(nl4 nl4Var) {
        return this.F0.containsKey(nl4Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.l3;
        boolean z = false;
        k5a k5aVar = this.p0;
        if (i == i3) {
            if (gj7.w1(this.N0).N0(0L) != null) {
                z = true;
            }
            this.m0.e(z, true);
            k5aVar.X();
            k5aVar.O(true);
        } else if (i != yv7.A1 && i != yv7.r) {
            if (i == yv7.X0) {
                this.u0.O(true);
            } else if (i == yv7.G5) {
                Object obj = objArr[0];
                g5a g5aVar = this.B0;
                if (obj == g5aVar.W) {
                    g5aVar.O(true);
                }
            }
        } else {
            k5aVar.X();
            k5aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                kf9 kf9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        kf9Var = this.e0;
                    } else if (view == this.l0) {
                        kf9Var = this.o0;
                    } else if (view == this.q0) {
                        kf9Var = this.t0;
                    } else if (view == this.x0) {
                        kf9Var = this.A0;
                    } else {
                        e4a e4aVar = this.M0;
                        if (view == e4aVar) {
                            kf9Var = e4aVar.b;
                        } else {
                            zr8 zr8Var = this.v0;
                            if (view == zr8Var) {
                                kf9Var = zr8Var.c;
                            } else if (view instanceof ul4) {
                                kf9Var = ((ul4) view).b;
                            }
                        }
                    }
                }
                if (kf9Var != null) {
                    vm0.a(kf9Var, canvas, rectF, kf9Var, this);
                }
                if (view == frameLayout) {
                    ul4 ul4Var = this.S0;
                    if (ul4Var.getVisibility() == 0) {
                        ov ovVar = ul4Var.b;
                        vm0.a(ovVar, canvas, rectF, ovVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final void g() {
        R(true);
    }

    public r6 getActionMode() {
        return this.L0;
    }

    public ArrayList<km4> getCurrentSearchFilters() {
        return this.G0;
    }

    public e4a getDownloadsContainer() {
        return this.M0;
    }

    public int getFolderId() {
        return this.W0;
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    public r7 getSpeedItem() {
        return this.H0;
    }

    public sff getTabsView() {
        return this.Q;
    }

    @Override
    public final void i(xa7 xa7Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        nl4 nl4Var = new nl4(xa7Var.j1(), xa7.E0(xa7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(nl4Var)) {
            hashMap.remove(nl4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(nl4Var, xa7Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            R(false);
        } else {
            this.D0.a(hashMap.size(), true);
            r7 r7Var = this.I0;
            if (r7Var != null) {
                if (hashMap.size() == 1) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                r7Var.setVisibility(i3);
            }
            if (this.H0 != null) {
                boolean O = O();
                if (O) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.H0.getVisibility() != i2) {
                    this.H0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.H0.getIconView().getDrawable();
                    cke.x(this, animatedVectorDrawable, aje.s8, null, PorterDuff.Mode.SRC_IN);
                    if (O) {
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
                        if (!((xa7) hashMap.get((nl4) it.next())).Q) {
                            z = false;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                r7 r7Var2 = this.K0;
                if (!z) {
                    i4 = 8;
                }
                r7Var2.setVisibility(i4);
            }
        }
        if (view instanceof hna) {
            ((hna) view).b(hashMap.containsKey(nl4Var), true);
        } else if (view instanceof yqa) {
            ((yqa) view).b(i, hashMap.containsKey(nl4Var), true);
        } else if (view instanceof kna) {
            ((kna) view).f(hashMap.containsKey(nl4Var), true);
        } else if (view instanceof dna) {
            ((dna) view).e(hashMap.containsKey(nl4Var), true);
        } else if (view instanceof qy2) {
            ((qy2) view).c(hashMap.containsKey(nl4Var), true);
        } else if (view instanceof xi3) {
            ((xi3) view).c0(hashMap.containsKey(nl4Var), true);
        }
    }

    @Override
    public final void m(xa7 xa7Var) {
        this.P0.presentFragment(M(this.N0, xa7Var));
        R(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fha fhaVar = this.b1;
        if (fhaVar != null) {
            fhaVar.a();
            this.b1 = null;
        }
        fha fhaVar2 = new fha(yv7.f(this.N0), this);
        fhaVar2.b(yv7.l3);
        fhaVar2.b(yv7.A1);
        fhaVar2.b(yv7.r);
        fhaVar2.b(yv7.X0);
        fhaVar2.b(yv7.G5);
        this.b1 = fhaVar2;
        this.k0 = true;
        k5a k5aVar = this.p0;
        if (k5aVar != null) {
            k5aVar.O(false);
        }
        d5a d5aVar = this.u0;
        if (d5aVar != null) {
            d5aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        fha fhaVar = this.b1;
        if (fhaVar != null) {
            fhaVar.a();
            this.b1 = null;
        }
    }

    @Override
    public final boolean q() {
        return this.E0;
    }

    @Override
    public final void r() {
        this.P0.L3();
    }

    public void setBlurredBackgroundDrawableFactory(kn0 kn0Var) {
        this.c1 = kn0Var;
    }

    public void setFilteredSearchViewDelegate(ll4 ll4Var) {
        this.R0 = ll4Var;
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
            if (getChildAt(i2) instanceof ul4) {
                ((ul4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof e4a) {
                ((e4a) getChildAt(i2)).a.b(i, z);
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
        jff jffVar = this.Q;
        if (jffVar != null) {
            jffVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        boolean z;
        i5a i5aVar = this.h0;
        ul4 ul4Var = this.S0;
        if (i == 0) {
            if (ul4Var.getVisibility() == 0) {
                ul4Var.i(this.R0, false);
                i5aVar.E0 = null;
            } else {
                ul4Var.i(null, false);
                ll4 ll4Var = this.R0;
                i5aVar.E0 = ll4Var;
                if (ll4Var != null) {
                    ((hk3) ll4Var).h(false, null, i5aVar.C0, i5aVar.D0);
                }
            }
        } else if (view instanceof ul4) {
            if (i2 == 0 && ul4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((ul4) view).i(this.R0, z);
        }
        if (view2 instanceof ul4) {
            ((ul4) view2).i(null, false);
            return;
        }
        i5aVar.E0 = null;
        ul4Var.i(null, false);
    }
}
