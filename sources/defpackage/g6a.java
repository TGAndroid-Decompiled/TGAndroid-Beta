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
public abstract class g6a extends vsc implements vk4, kv7, fp5 {
    public d6a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public t7 E0;
    public t7 F0;
    public t7 G0;
    public t7 H0;
    public s6 I0;
    public u4a J0;
    public final int K0;
    public boolean L0;
    public final nm3 M0;
    public String N0;
    public mk4 O0;
    public final wk4 P0;
    public int Q0;
    public boolean R0;
    public final ui9 S0;
    public final int T0;
    public int U0;
    public final long V0;
    public final ko0 W;
    public int W0;
    public int X0;
    public f9d Y0;
    public tm0 Z0;
    public final FrameLayout a0;
    public final tc9 b0;
    public final t5a c0;
    public final ve3 d0;
    public final z5a e0;
    public final lb6 f0;
    public final ef9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final t5a j0;
    public final lb6 k0;
    public final ag9 l0;
    public final b6a m0;
    public final FrameLayout n0;
    public final t5a o0;
    public final lb6 p0;
    public final ag9 q0;
    public final u5a r0;
    public final ds8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final t5a v0;
    public final lb6 w0;
    public final ag9 x0;
    public final x5a y0;
    public ImageView z0;

    public g6a(Activity activity, nm3 nm3Var, int i, int i2, int i3, long j, ui9 ui9Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = wkc.t0;
        this.K0 = i8;
        this.U0 = 0;
        this.T0 = i3;
        this.V0 = j;
        this.M0 = nm3Var;
        this.S0 = ui9Var;
        ve3 ve3Var = new ve3();
        this.d0 = ve3Var;
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 350;
        ve3Var.f = (short) 0;
        ve3Var.g = (short) 0;
        ve3Var.d = (short) 0;
        ve3Var.i = new OvershootInterpolator(1.1f);
        ve3Var.o = f73.h;
        ul3 ul3Var = (ul3) this;
        this.e0 = new z5a(ul3Var, activity, nm3Var, i, i2, ve3Var, nm3Var.G, nm3Var, activity);
        if (i2 == 15) {
            ArrayList o3 = nm3Var.o3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < o3.size(); i9 = s9f.c(i9, 1, ((TLRPC.Dialog) o3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        tc9 tc9Var = new tc9((byte) 3, activity, ul3Var);
        this.b0 = tc9Var;
        tc9Var.setItemAnimator(this.d0);
        tc9Var.setPivotY(0.0f);
        tc9Var.setClipToPadding(false);
        tc9Var.setAdapter(this.e0);
        tc9Var.setVerticalScrollBarEnabled(true);
        tc9Var.setInstantClick(true);
        if (fi6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        tc9Var.setVerticalScrollbarPosition(i4);
        lb6 lb6Var = new lb6(1, false);
        this.f0 = lb6Var;
        tc9Var.setLayoutManager(lb6Var);
        tc9Var.X1 = true;
        tc9Var.Y1 = false;
        tc9Var.setOnScrollListener(new v5a(ul3Var, nm3Var, (byte) 2));
        tc9Var.I0(new fv9(ul3Var, (byte) 15));
        wk4 wk4Var = new wk4(this.M0);
        this.P0 = wk4Var;
        cv cvVar = wk4Var.b;
        cvVar.setClipToPadding(false);
        cvVar.k(new y5a(ul3Var, (byte) 1));
        cvVar.I0(new fv9(ul3Var, (byte) 15));
        wk4Var.setUiCallback(this);
        wk4Var.setVisibility(8);
        wk4Var.setChatPreviewDelegate(ui9Var);
        oo4 oo4Var = new oo4(activity, null);
        oo4Var.setViewType(1);
        t5a t5aVar = new t5a(ul3Var, activity, oo4Var, (byte) 2);
        this.c0 = t5aVar;
        t5aVar.d.setText(fi6.M0(2131747813, null));
        t5aVar.e.setVisibility(8);
        t5aVar.setVisibility(8);
        t5aVar.addView(oo4Var, 0);
        t5aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(t5aVar);
        frameLayout.addView(tc9Var);
        frameLayout.addView(wk4Var);
        tc9Var.setEmptyView(t5aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        a6a a6aVar = new a6a(ul3Var);
        a6aVar.m = false;
        a6aVar.C = false;
        f73 f73Var = f73.h;
        a6aVar.o(f73Var);
        a6aVar.n(350L);
        ag9 ag9Var = new ag9(activity, null);
        this.l0 = ag9Var;
        ag9Var.setItemAnimator(a6aVar);
        ag9Var.setPivotY(0.0f);
        ag9Var.setVerticalScrollBarEnabled(true);
        ag9Var.setInstantClick(true);
        if (fi6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        ag9Var.setVerticalScrollbarPosition(i5);
        lb6 lb6Var2 = new lb6(1, false);
        this.k0 = lb6Var2;
        ag9Var.setLayoutManager(lb6Var2);
        ag9Var.X1 = true;
        ag9Var.Y1 = false;
        ag9Var.setClipToPadding(false);
        oo4 oo4Var2 = new oo4(activity, null);
        oo4Var2.setViewType(1);
        t5a t5aVar2 = new t5a(ul3Var, activity, oo4Var2, (byte) 3);
        this.j0 = t5aVar2;
        t5aVar2.d.setText(fi6.M0(2131747813, null));
        t5aVar2.e.setVisibility(8);
        t5aVar2.setVisibility(8);
        t5aVar2.addView(oo4Var2, 0);
        t5aVar2.e(true, false);
        frameLayout2.addView(t5aVar2);
        frameLayout2.addView(ag9Var);
        ag9Var.setEmptyView(t5aVar2);
        b6a b6aVar = new b6a(ul3Var, ag9Var, activity, this.K0, i3, nm3Var);
        this.m0 = b6aVar;
        ag9Var.setAdapter(b6aVar);
        ag9Var.setOnScrollListener(new v5a(ul3Var, nm3Var, (byte) 3));
        ag9Var.I0(new fv9(ul3Var, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        s5a s5aVar = new s5a(ul3Var);
        s5aVar.m = false;
        s5aVar.C = false;
        s5aVar.o(f73Var);
        s5aVar.n(350L);
        ag9 ag9Var2 = new ag9(activity, null);
        this.q0 = ag9Var2;
        ag9Var2.setItemAnimator(s5aVar);
        ag9Var2.setPivotY(0.0f);
        ag9Var2.setClipToPadding(false);
        ag9Var2.setVerticalScrollBarEnabled(true);
        ag9Var2.setInstantClick(true);
        if (fi6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        ag9Var2.setVerticalScrollbarPosition(i6);
        lb6 lb6Var3 = new lb6(1, false);
        this.p0 = lb6Var3;
        ag9Var2.setLayoutManager(lb6Var3);
        ag9Var2.X1 = true;
        ag9Var2.Y1 = false;
        oo4 oo4Var3 = new oo4(activity, null);
        oo4Var3.setViewType(1);
        t5a t5aVar3 = new t5a(ul3Var, activity, oo4Var3, (byte) 0);
        this.o0 = t5aVar3;
        t5aVar3.d.setText(fi6.M0(2131747813, null));
        t5aVar3.e.setVisibility(8);
        t5aVar3.setVisibility(8);
        t5aVar3.addView(oo4Var3, 0);
        t5aVar3.e(true, false);
        frameLayout3.addView(t5aVar3);
        frameLayout3.addView(ag9Var2);
        ag9Var2.setEmptyView(t5aVar3);
        u5a u5aVar = new u5a(ul3Var, ag9Var2, activity, this.K0, i3);
        this.r0 = u5aVar;
        ag9Var2.setAdapter(u5aVar);
        ag9Var2.setOnScrollListener(new v5a(ul3Var, nm3Var, (byte) 0));
        ag9Var2.I0(new fv9(ul3Var, (byte) 15));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        w5a w5aVar = new w5a(ul3Var);
        w5aVar.m = false;
        w5aVar.C = false;
        w5aVar.o(f73Var);
        w5aVar.n(350L);
        ag9 ag9Var3 = new ag9(activity, null);
        this.x0 = ag9Var3;
        ag9Var3.setItemAnimator(w5aVar);
        ag9Var3.setPivotY(0.0f);
        ag9Var3.setVerticalScrollBarEnabled(true);
        ag9Var3.setInstantClick(true);
        if (fi6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        ag9Var3.setVerticalScrollbarPosition(i7);
        lb6 lb6Var4 = new lb6(1, false);
        this.w0 = lb6Var4;
        ag9Var3.setLayoutManager(lb6Var4);
        ag9Var3.X1 = true;
        ag9Var3.Y1 = false;
        ag9Var3.setClipToPadding(false);
        oo4 oo4Var4 = new oo4(activity, null);
        oo4Var4.setViewType(1);
        t5a t5aVar4 = new t5a(ul3Var, activity, oo4Var4, (byte) 1);
        this.v0 = t5aVar4;
        t5aVar4.d.setText(fi6.M0(2131747813, null));
        t5aVar4.e.setVisibility(8);
        t5aVar4.setVisibility(8);
        t5aVar4.addView(oo4Var4, 0);
        t5aVar4.e(true, false);
        frameLayout4.addView(t5aVar4);
        frameLayout4.addView(ag9Var3);
        ag9Var3.setEmptyView(t5aVar4);
        x5a x5aVar = new x5a(ul3Var, ag9Var3, activity, this.K0);
        this.y0 = x5aVar;
        ag9Var3.setAdapter(x5aVar);
        ag9Var3.setOnScrollListener(new v5a(ul3Var, nm3Var, (byte) 1));
        ag9Var3.I0(new fv9(ul3Var, (byte) 15));
        this.g0 = new ef9(tc9Var, true);
        ds8 ds8Var = new ds8(activity, nm3Var);
        this.s0 = ds8Var;
        pjc pjcVar = ds8Var.c;
        pjcVar.setClipToPadding(false);
        pjcVar.k(new y5a(ul3Var, (byte) 0));
        pjcVar.I0(new fv9(ul3Var, (byte) 15));
        ko0 ko0Var = new ko0(ul3Var);
        this.W = ko0Var;
        setAdapter(ko0Var);
    }

    public static gw1 M(int i, xa7 xa7Var) {
        Bundle bundle = new Bundle();
        long B0 = xa7.B0(xa7Var.k);
        if (ri3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (ri3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ij7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", xa7Var.f1());
        return new gw1(bundle);
    }

    public static void Q(FrameLayout frameLayout, ag9 ag9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            ag9Var.x1(0, i, 0, i2);
        } else {
            ag9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ag9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            lsc lscVar = this.N;
            if (lscVar != null && lscVar.getCurrentTabId() != 0) {
                this.N.f(0, 0);
            }
            z5a z5aVar = this.e0;
            if (z5aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((nl4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                z5aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            ko0 ko0Var = this.W;
            ArrayList arrayList = (ArrayList) ko0Var.b;
            if (i2 < ((ArrayList) ko0Var.b).size()) {
                if (((f6a) arrayList.get(i2)).a == 3 && ((f6a) arrayList.get(i2)).b == i) {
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
        if (!wkc.h(i).p() && !ij7.s1(i).N3()) {
            for (xa7 xa7Var : this.C0.values()) {
                if (xa7Var.F0() != null && xa7Var.F0().size >= 157286400) {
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
        t5a t5aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        t5a t5aVar2 = this.c0;
        if (isEmpty) {
            t5aVar2.e.setVisibility(8);
        } else {
            t5aVar2.e.setVisibility(0);
            t5aVar2.e.setText(fi6.a0(null, null, 2131747811, str));
        }
        z5a z5aVar = this.e0;
        wl3 wl3Var = z5aVar.V;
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
            nl4 nl4Var = (nl4) arrayList.get(i2);
            byte b = nl4Var.d;
            if (b == 4) {
                TLObject tLObject = nl4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !bf2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) nl4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                ll4 ll4Var = nl4Var.g;
                long j6 = ll4Var.b;
                j5 = ll4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        x5a x5aVar = this.y0;
        x5aVar.getClass();
        if (ll5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            ij7.s1(this.K0).L0(0L);
            b6a b6aVar = this.m0;
            ag9 ag9Var = b6aVar.d;
            ArrayList arrayList2 = b6aVar.T;
            ArrayList arrayList3 = b6aVar.U;
            ArrayList arrayList4 = b6aVar.V;
            xf3 xf3Var = b6aVar.f0;
            b6aVar.X();
            if (!TextUtils.equals(str, b6aVar.e0)) {
                b6aVar.e0 = str;
                bm.r(xf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(b6aVar.e0);
                ArrayList arrayList5 = b6aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    b6aVar.O(true);
                    b6aVar.d0++;
                    z9 = false;
                    b6aVar.Z = false;
                    b6aVar.a0 = false;
                    b6aVar.b0 = false;
                    b6aVar.c0 = 0;
                    if (ag9Var != null) {
                        ag9Var.A0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    bm.g3(xf3Var, 1000L);
                    b6aVar.Z = true;
                    b6aVar.a0 = true;
                    b6aVar.O(true);
                    if (ag9Var != null) {
                        z9 = false;
                        ag9Var.A0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            u5a u5aVar = this.r0;
            ag9 ag9Var2 = u5aVar.d;
            an3 an3Var = u5aVar.i0;
            if (TextUtils.equals(str, u5aVar.h0)) {
                z8 = false;
            } else {
                u5aVar.h0 = str;
                bm.r(an3Var);
                boolean isEmpty3 = TextUtils.isEmpty(u5aVar.h0);
                ArrayList arrayList6 = u5aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    u5aVar.O(true);
                    u5aVar.g0++;
                    z8 = false;
                    u5aVar.c0 = false;
                    u5aVar.d0 = false;
                    u5aVar.e0 = false;
                    u5aVar.f0 = 0;
                    if (ag9Var2 != null) {
                        ag9Var2.A0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    bm.g3(an3Var, 1000L);
                    u5aVar.c0 = true;
                    u5aVar.d0 = true;
                    u5aVar.O(true);
                    if (ag9Var2 != null) {
                        ag9Var2.A0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                u5aVar.W();
            }
        } else {
            ds8 ds8Var = this.s0;
            if (view == ds8Var) {
                pjc pjcVar = ds8Var.c;
                ArrayList arrayList7 = ds8Var.n;
                if (!TextUtils.equals(ds8Var.x, str)) {
                    if (ds8Var.L >= 0) {
                        ConnectionsManager.getInstance(ds8Var.b).cancelRequest(ds8Var.L, true);
                        ds8Var.L = -1;
                    }
                    ds8Var.w = false;
                    ds8Var.I.setLoading(false);
                    ds8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        ds8Var.r = 0;
                        z7 = true;
                        ds8Var.M++;
                        ds8Var.s = false;
                        arrayList7.clear();
                        ds8Var.a(false);
                    } else {
                        z7 = true;
                        ds8Var.b(str);
                        ds8Var.r = 0;
                        ds8Var.M++;
                        ds8Var.s = false;
                        arrayList7.clear();
                    }
                    ds8Var.d();
                    pjcVar.A0(0);
                    pjcVar.h3.O(z7);
                }
            } else if (view == this.u0) {
                if (ll5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    x5aVar.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                wk4 wk4Var = this.P0;
                if ((i4 == 0 && this.V0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    z5aVar.T(i3, str);
                    z5aVar.B0 = this.O0;
                    wk4Var.animate().setListener(null).cancel();
                    wk4Var.i(null, false);
                    if (z) {
                        if (z5aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        t5aVar2.e(!z5, false);
                        if (z5aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        t5aVar2.e(z6, false);
                    } else if (!z5aVar.M()) {
                        if (z5aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        t5aVar2.e(z4, true);
                    }
                    if (z) {
                        wk4Var.setVisibility(8);
                    } else if (wk4Var.getVisibility() != 8) {
                        wk4Var.animate().alpha(0.0f).setListener(new w09(this, (byte) 12)).setDuration(150L).start();
                    }
                    wk4Var.setTag(null);
                    t5aVar = t5aVar2;
                } else {
                    boolean z10 = true;
                    wk4Var.setTag(1);
                    wk4Var.i(this.O0, false);
                    wk4Var.animate().setListener(null).cancel();
                    if (z) {
                        wk4Var.setVisibility(0);
                        wk4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (wk4Var.getVisibility() != 0) {
                            wk4Var.setVisibility(0);
                            wk4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        wk4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    t5aVar = t5aVar2;
                    this.P0.h(j2, this.V0, j4, j5, null, i3, str, z3);
                    t5aVar.setVisibility(8);
                }
                t5aVar.b(this.Q0, false);
                wk4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof wk4) {
                    wk4 wk4Var2 = (wk4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    wk4Var2.setUseFromUserAsAvatar(z2);
                    wk4Var2.c.b(this.Q0, false);
                    wk4Var2.h(j2, this.V0, j7, j8, pl4.l3[((f6a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof u4a) {
                    u4a u4aVar = (u4a) view;
                    u4aVar.a.b(this.Q0, false);
                    u4aVar.L = str;
                    u4aVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        zf9 zf9Var;
        zf9 zf9Var2;
        zf9 zf9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        wl3 wl3Var;
        int i4;
        if (this.B0 != z) {
            nm3 nm3Var = this.M0;
            if (z) {
                if (!nm3Var.getActionBar().C()) {
                    if (!nm3Var.getActionBar().d("search_view_pager")) {
                        this.I0 = nm3Var.getActionBar().t("search_view_pager");
                        if (nm3Var.X) {
                            ImageView imageView = new ImageView(getContext());
                            this.z0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.z0.setImageDrawable(new pe0(true));
                            xyb.s(this.z0, vxb.s8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = vxb.t8;
                            xyb.R(imageView2, vxb.c0(vxb.v0(null, i5, false), 1, -1), null, xyb.M(i5), null);
                            this.z0.setOnClickListener(new mu8(this, (byte) 21));
                            this.I0.addView(this.z0, x2f.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(bm.o());
                        d6a d6aVar = this.A0;
                        int i6 = vxb.s8;
                        dy9 dy9Var = new dy9((byte) 23);
                        dy9 dy9Var2 = new dy9((byte) 24);
                        int P = xyb.P(i6, -1, 0, 0.0f, null);
                        dy9Var2.e(P, d6aVar);
                        ryb w = xyb.w(101, d6aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = dy9Var;
                        w.o = dy9Var2;
                        w.m = false;
                        w.g = P;
                        s6 s6Var = this.I0;
                        d6a d6aVar2 = this.A0;
                        if (nm3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        s6Var.addView(d6aVar2, x2f.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new y52((byte) 19));
                        t7 g = this.I0.g(203, 2131230882, bm.M(54.0f), fi6.M0(2131754796, null));
                        this.E0 = g;
                        if (g.getIconView() != null) {
                            xyb.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.g(200, 2131232234, bm.M(54.0f), fi6.M0(2131754873, null));
                        this.G0 = this.I0.g(201, 2131232175, bm.M(54.0f), fi6.M0(2131750541, null));
                        this.H0 = this.I0.g(202, 2131232118, bm.M(54.0f), fi6.M0(2131751557, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                z5a z5aVar = this.e0;
                if (z5aVar != null && (wl3Var = z5aVar.V) != null && wl3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A0.getLayoutParams();
                if (nm3Var.X) {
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
                d6a d6aVar3 = this.A0;
                d6aVar3.setLayoutParams(d6aVar3.getLayoutParams());
            }
            if (nm3Var.getActionBar().getBackButton() != null && (nm3Var.getActionBar().getBackButton().getDrawable() instanceof j87)) {
                pe0 pe0Var = new pe0(false);
                nm3Var.getActionBar().setBackButtonDrawable(pe0Var);
                pe0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                bm.w1(nm3Var.getParentActivity().getCurrentFocus());
                nm3Var.getActionBar().V(null, null);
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
            nm3Var.getActionBar().B();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof wk4) && (zf9Var3 = ((wk4) getChildAt(i7)).d) != null) {
                    zf9Var3.f();
                }
                if (getChildAt(i7) instanceof u4a) {
                    ((u4a) getChildAt(i7)).d(true);
                }
            }
            wk4 wk4Var = this.P0;
            if (wk4Var != null && (zf9Var2 = wk4Var.d) != null) {
                zf9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof wk4) && (zf9Var = ((wk4) view).d) != null) {
                    zf9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        m(false);
        lsc lscVar = this.N;
        if (lscVar != null) {
            lscVar.b();
        }
    }

    @Override
    public final void a(lob lobVar, RectF rectF) {
        lobVar.b = true;
    }

    @Override
    public final boolean b(ok4 ok4Var) {
        return this.C0.containsKey(ok4Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.i3;
        boolean z = false;
        b6a b6aVar = this.m0;
        if (i == i3) {
            if (ij7.s1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            b6aVar.X();
            b6aVar.O(true);
        } else if (i != ov7.A1 && i != ov7.r) {
            if (i == ov7.X0) {
                this.r0.O(true);
            } else if (i == ov7.C5) {
                Object obj = objArr[0];
                x5a x5aVar = this.y0;
                if (obj == x5aVar.T) {
                    x5aVar.O(true);
                }
            }
        } else {
            b6aVar.X();
            b6aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                ag9 ag9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        ag9Var = this.b0;
                    } else if (view == this.i0) {
                        ag9Var = this.l0;
                    } else if (view == this.n0) {
                        ag9Var = this.q0;
                    } else if (view == this.u0) {
                        ag9Var = this.x0;
                    } else {
                        u4a u4aVar = this.J0;
                        if (view == u4aVar) {
                            ag9Var = u4aVar.b;
                        } else {
                            ds8 ds8Var = this.s0;
                            if (view == ds8Var) {
                                ag9Var = ds8Var.c;
                            } else if (view instanceof wk4) {
                                ag9Var = ((wk4) view).b;
                            }
                        }
                    }
                }
                if (ag9Var != null) {
                    em0.a(ag9Var, canvas, rectF, ag9Var, this);
                }
                if (view == frameLayout) {
                    wk4 wk4Var = this.P0;
                    if (wk4Var.getVisibility() == 0) {
                        cv cvVar = wk4Var.b;
                        em0.a(cvVar, canvas, rectF, cvVar, this);
                    }
                }
            }
        }
    }

    public s6 getActionMode() {
        return this.I0;
    }

    public ArrayList<nl4> getCurrentSearchFilters() {
        return this.D0;
    }

    public u4a getDownloadsContainer() {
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

    public usc getTabsView() {
        return this.N;
    }

    @Override
    public final void h() {
        R(true);
    }

    @Override
    public final void i(xa7 xa7Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        ok4 ok4Var = new ok4(xa7Var.f1(), xa7.B0(xa7Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(ok4Var)) {
            hashMap.remove(ok4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(ok4Var, xa7Var);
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
                    xyb.x(this, animatedVectorDrawable, vxb.s8, null, PorterDuff.Mode.SRC_IN);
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
                        if (!((xa7) hashMap.get((ok4) it.next())).Q) {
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
        if (view instanceof foa) {
            ((foa) view).b(hashMap.containsKey(ok4Var), true);
        } else if (view instanceof rsa) {
            ((rsa) view).b(i, hashMap.containsKey(ok4Var), true);
        } else if (view instanceof ioa) {
            ((ioa) view).f(hashMap.containsKey(ok4Var), true);
        } else if (view instanceof boa) {
            ((boa) view).e(hashMap.containsKey(ok4Var), true);
        } else if (view instanceof mz2) {
            ((mz2) view).c(hashMap.containsKey(ok4Var), true);
        } else if (view instanceof ji3) {
            ((ji3) view).c0(hashMap.containsKey(ok4Var), true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f9d f9dVar = this.Y0;
        if (f9dVar != null) {
            f9dVar.a();
            this.Y0 = null;
        }
        f9d f9dVar2 = new f9d(ov7.f(this.K0), this);
        f9dVar2.b(ov7.i3);
        f9dVar2.b(ov7.A1);
        f9dVar2.b(ov7.r);
        f9dVar2.b(ov7.X0);
        f9dVar2.b(ov7.C5);
        this.Y0 = f9dVar2;
        this.h0 = true;
        b6a b6aVar = this.m0;
        if (b6aVar != null) {
            b6aVar.O(false);
        }
        u5a u5aVar = this.r0;
        if (u5aVar != null) {
            u5aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        f9d f9dVar = this.Y0;
        if (f9dVar != null) {
            f9dVar.a();
            this.Y0 = null;
        }
    }

    @Override
    public final void p(xa7 xa7Var) {
        this.M0.presentFragment(M(this.K0, xa7Var));
        R(false);
    }

    @Override
    public final void q() {
        this.M0.E3();
    }

    @Override
    public final void s(View view, View view2, int i, int i2) {
        boolean z;
        z5a z5aVar = this.e0;
        wk4 wk4Var = this.P0;
        if (i == 0) {
            if (wk4Var.getVisibility() == 0) {
                wk4Var.i(this.O0, false);
                z5aVar.B0 = null;
            } else {
                wk4Var.i(null, false);
                mk4 mk4Var = this.O0;
                z5aVar.B0 = mk4Var;
                if (mk4Var != null) {
                    ((sj3) mk4Var).i(false, null, z5aVar.z0, z5aVar.A0);
                }
            }
        } else if (view instanceof wk4) {
            if (i2 == 0 && wk4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((wk4) view).i(this.O0, z);
        }
        if (view2 instanceof wk4) {
            ((wk4) view2).i(null, false);
            return;
        }
        z5aVar.B0 = null;
        wk4Var.i(null, false);
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        this.Z0 = tm0Var;
    }

    public void setFilteredSearchViewDelegate(mk4 mk4Var) {
        this.O0 = mk4Var;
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
            if (getChildAt(i2) instanceof wk4) {
                ((wk4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof u4a) {
                ((u4a) getChildAt(i2)).a.b(i, z);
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
        lsc lscVar = this.N;
        if (lscVar != null) {
            lscVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final boolean u() {
        return this.B0;
    }
}
