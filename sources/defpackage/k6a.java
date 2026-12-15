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
public abstract class k6a extends ftc implements yk4, ov7, ip5 {
    public h6a A0;
    public boolean B0;
    public final HashMap C0;
    public final ArrayList D0;
    public t7 E0;
    public t7 F0;
    public t7 G0;
    public t7 H0;
    public s6 I0;
    public y4a J0;
    public final int K0;
    public boolean L0;
    public final om3 M0;
    public String N0;
    public pk4 O0;
    public final zk4 P0;
    public int Q0;
    public boolean R0;
    public final yi9 S0;
    public final int T0;
    public int U0;
    public final long V0;
    public final ko0 W;
    public int W0;
    public int X0;
    public q9d Y0;
    public tm0 Z0;
    public final FrameLayout a0;
    public final xc9 b0;
    public final x5a c0;
    public final ve3 d0;
    public final d6a e0;
    public final ob6 f0;
    public final if9 g0;
    public boolean h0;
    public final FrameLayout i0;
    public final x5a j0;
    public final ob6 k0;
    public final eg9 l0;
    public final f6a m0;
    public final FrameLayout n0;
    public final x5a o0;
    public final ob6 p0;
    public final eg9 q0;
    public final y5a r0;
    public final hs8 s0;
    public boolean t0;
    public final FrameLayout u0;
    public final x5a v0;
    public final ob6 w0;
    public final eg9 x0;
    public final b6a y0;
    public ImageView z0;

    public k6a(Activity activity, om3 om3Var, int i, int i2, int i3, long j, yi9 yi9Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.t0 = false;
        this.C0 = new HashMap();
        this.D0 = new ArrayList();
        int i8 = glc.t0;
        this.K0 = i8;
        this.U0 = 0;
        this.T0 = i3;
        this.V0 = j;
        this.M0 = om3Var;
        this.S0 = yi9Var;
        ve3 ve3Var = new ve3();
        this.d0 = ve3Var;
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 350;
        ve3Var.f = (short) 0;
        ve3Var.g = (short) 0;
        ve3Var.d = (short) 0;
        ve3Var.i = new OvershootInterpolator(1.1f);
        ve3Var.o = f73.h;
        vl3 vl3Var = (vl3) this;
        this.e0 = new d6a(vl3Var, activity, om3Var, i, i2, ve3Var, om3Var.G, om3Var, activity);
        if (i2 == 15) {
            ArrayList o3 = om3Var.o3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < o3.size(); i9 = eaf.c(i9, 1, ((TLRPC.Dialog) o3.get(i9)).id, arrayList)) {
            }
            this.e0.r0 = arrayList;
        }
        xc9 xc9Var = new xc9((byte) 3, activity, vl3Var);
        this.b0 = xc9Var;
        xc9Var.setItemAnimator(this.d0);
        xc9Var.setPivotY(0.0f);
        xc9Var.setClipToPadding(false);
        xc9Var.setAdapter(this.e0);
        xc9Var.setVerticalScrollBarEnabled(true);
        xc9Var.setInstantClick(true);
        if (ii6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        xc9Var.setVerticalScrollbarPosition(i4);
        ob6 ob6Var = new ob6(1, false);
        this.f0 = ob6Var;
        xc9Var.setLayoutManager(ob6Var);
        xc9Var.X1 = true;
        xc9Var.Y1 = false;
        xc9Var.setOnScrollListener(new z5a(vl3Var, om3Var, (byte) 2));
        xc9Var.I0(new jv9(vl3Var, (byte) 15));
        zk4 zk4Var = new zk4(this.M0);
        this.P0 = zk4Var;
        cv cvVar = zk4Var.b;
        cvVar.setClipToPadding(false);
        cvVar.k(new c6a(vl3Var, (byte) 1));
        cvVar.I0(new jv9(vl3Var, (byte) 15));
        zk4Var.setUiCallback(this);
        zk4Var.setVisibility(8);
        zk4Var.setChatPreviewDelegate(yi9Var);
        ro4 ro4Var = new ro4(activity, null);
        ro4Var.setViewType(1);
        x5a x5aVar = new x5a(vl3Var, activity, ro4Var, (byte) 2);
        this.c0 = x5aVar;
        x5aVar.d.setText(ii6.M0(2131747813, null));
        x5aVar.e.setVisibility(8);
        x5aVar.setVisibility(8);
        x5aVar.addView(ro4Var, 0);
        x5aVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a0 = frameLayout;
        frameLayout.addView(x5aVar);
        frameLayout.addView(xc9Var);
        frameLayout.addView(zk4Var);
        xc9Var.setEmptyView(x5aVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i0 = frameLayout2;
        e6a e6aVar = new e6a(vl3Var);
        e6aVar.m = false;
        e6aVar.C = false;
        f73 f73Var = f73.h;
        e6aVar.o(f73Var);
        e6aVar.n(350L);
        eg9 eg9Var = new eg9(activity, null);
        this.l0 = eg9Var;
        eg9Var.setItemAnimator(e6aVar);
        eg9Var.setPivotY(0.0f);
        eg9Var.setVerticalScrollBarEnabled(true);
        eg9Var.setInstantClick(true);
        if (ii6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        eg9Var.setVerticalScrollbarPosition(i5);
        ob6 ob6Var2 = new ob6(1, false);
        this.k0 = ob6Var2;
        eg9Var.setLayoutManager(ob6Var2);
        eg9Var.X1 = true;
        eg9Var.Y1 = false;
        eg9Var.setClipToPadding(false);
        ro4 ro4Var2 = new ro4(activity, null);
        ro4Var2.setViewType(1);
        x5a x5aVar2 = new x5a(vl3Var, activity, ro4Var2, (byte) 3);
        this.j0 = x5aVar2;
        x5aVar2.d.setText(ii6.M0(2131747813, null));
        x5aVar2.e.setVisibility(8);
        x5aVar2.setVisibility(8);
        x5aVar2.addView(ro4Var2, 0);
        x5aVar2.e(true, false);
        frameLayout2.addView(x5aVar2);
        frameLayout2.addView(eg9Var);
        eg9Var.setEmptyView(x5aVar2);
        f6a f6aVar = new f6a(vl3Var, eg9Var, activity, this.K0, i3, om3Var);
        this.m0 = f6aVar;
        eg9Var.setAdapter(f6aVar);
        eg9Var.setOnScrollListener(new z5a(vl3Var, om3Var, (byte) 3));
        eg9Var.I0(new jv9(vl3Var, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        w5a w5aVar = new w5a(vl3Var);
        w5aVar.m = false;
        w5aVar.C = false;
        w5aVar.o(f73Var);
        w5aVar.n(350L);
        eg9 eg9Var2 = new eg9(activity, null);
        this.q0 = eg9Var2;
        eg9Var2.setItemAnimator(w5aVar);
        eg9Var2.setPivotY(0.0f);
        eg9Var2.setClipToPadding(false);
        eg9Var2.setVerticalScrollBarEnabled(true);
        eg9Var2.setInstantClick(true);
        if (ii6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        eg9Var2.setVerticalScrollbarPosition(i6);
        ob6 ob6Var3 = new ob6(1, false);
        this.p0 = ob6Var3;
        eg9Var2.setLayoutManager(ob6Var3);
        eg9Var2.X1 = true;
        eg9Var2.Y1 = false;
        ro4 ro4Var3 = new ro4(activity, null);
        ro4Var3.setViewType(1);
        x5a x5aVar3 = new x5a(vl3Var, activity, ro4Var3, (byte) 0);
        this.o0 = x5aVar3;
        x5aVar3.d.setText(ii6.M0(2131747813, null));
        x5aVar3.e.setVisibility(8);
        x5aVar3.setVisibility(8);
        x5aVar3.addView(ro4Var3, 0);
        x5aVar3.e(true, false);
        frameLayout3.addView(x5aVar3);
        frameLayout3.addView(eg9Var2);
        eg9Var2.setEmptyView(x5aVar3);
        y5a y5aVar = new y5a(vl3Var, eg9Var2, activity, this.K0, i3);
        this.r0 = y5aVar;
        eg9Var2.setAdapter(y5aVar);
        eg9Var2.setOnScrollListener(new z5a(vl3Var, om3Var, (byte) 0));
        eg9Var2.I0(new jv9(vl3Var, (byte) 15));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.u0 = frameLayout4;
        a6a a6aVar = new a6a(vl3Var);
        a6aVar.m = false;
        a6aVar.C = false;
        a6aVar.o(f73Var);
        a6aVar.n(350L);
        eg9 eg9Var3 = new eg9(activity, null);
        this.x0 = eg9Var3;
        eg9Var3.setItemAnimator(a6aVar);
        eg9Var3.setPivotY(0.0f);
        eg9Var3.setVerticalScrollBarEnabled(true);
        eg9Var3.setInstantClick(true);
        if (ii6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        eg9Var3.setVerticalScrollbarPosition(i7);
        ob6 ob6Var4 = new ob6(1, false);
        this.w0 = ob6Var4;
        eg9Var3.setLayoutManager(ob6Var4);
        eg9Var3.X1 = true;
        eg9Var3.Y1 = false;
        eg9Var3.setClipToPadding(false);
        ro4 ro4Var4 = new ro4(activity, null);
        ro4Var4.setViewType(1);
        x5a x5aVar4 = new x5a(vl3Var, activity, ro4Var4, (byte) 1);
        this.v0 = x5aVar4;
        x5aVar4.d.setText(ii6.M0(2131747813, null));
        x5aVar4.e.setVisibility(8);
        x5aVar4.setVisibility(8);
        x5aVar4.addView(ro4Var4, 0);
        x5aVar4.e(true, false);
        frameLayout4.addView(x5aVar4);
        frameLayout4.addView(eg9Var3);
        eg9Var3.setEmptyView(x5aVar4);
        b6a b6aVar = new b6a(vl3Var, eg9Var3, activity, this.K0);
        this.y0 = b6aVar;
        eg9Var3.setAdapter(b6aVar);
        eg9Var3.setOnScrollListener(new z5a(vl3Var, om3Var, (byte) 1));
        eg9Var3.I0(new jv9(vl3Var, (byte) 15));
        this.g0 = new if9(xc9Var, true);
        hs8 hs8Var = new hs8(activity, om3Var);
        this.s0 = hs8Var;
        yjc yjcVar = hs8Var.c;
        yjcVar.setClipToPadding(false);
        yjcVar.k(new c6a(vl3Var, (byte) 0));
        yjcVar.I0(new jv9(vl3Var, (byte) 15));
        ko0 ko0Var = new ko0(vl3Var);
        this.W = ko0Var;
        setAdapter(ko0Var);
    }

    public static gw1 M(int i, bb7 bb7Var) {
        Bundle bundle = new Bundle();
        long B0 = bb7.B0(bb7Var.k);
        if (si3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (si3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = mj7.s1(k5.a(i).a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", bb7Var.f1());
        return new gw1(bundle);
    }

    public static void Q(FrameLayout frameLayout, eg9 eg9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            eg9Var.x1(0, i, 0, i2);
        } else {
            eg9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) eg9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.t0) {
            int i = 0;
            this.t0 = false;
            S();
            vsc vscVar = this.N;
            if (vscVar != null && vscVar.getCurrentTabId() != 0) {
                this.N.f(0, 0);
            }
            d6a d6aVar = this.e0;
            if (d6aVar != null) {
                String str = this.N0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.D0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((ql4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                d6aVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            ko0 ko0Var = this.W;
            ArrayList arrayList = (ArrayList) ko0Var.b;
            if (i2 < ((ArrayList) ko0Var.b).size()) {
                if (((j6a) arrayList.get(i2)).a == 3 && ((j6a) arrayList.get(i2)).b == i) {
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
        if (!glc.h(i).p() && !mj7.s1(i).N3()) {
            for (bb7 bb7Var : this.C0.values()) {
                if (bb7Var.F0() != null && bb7Var.F0().size >= 157286400) {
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
        x5a x5aVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        x5a x5aVar2 = this.c0;
        if (isEmpty) {
            x5aVar2.e.setVisibility(8);
        } else {
            x5aVar2.e.setVisibility(0);
            x5aVar2.e.setText(ii6.a0(null, null, 2131747811, str));
        }
        d6a d6aVar = this.e0;
        xl3 xl3Var = d6aVar.V;
        if (xl3Var != null) {
            j = xl3Var.a();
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
            ql4 ql4Var = (ql4) arrayList.get(i2);
            byte b = ql4Var.d;
            if (b == 4) {
                TLObject tLObject = ql4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !bf2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) ql4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                ol4 ol4Var = ql4Var.g;
                long j6 = ol4Var.b;
                j5 = ol4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        b6a b6aVar = this.y0;
        b6aVar.getClass();
        if (ol5.Y(str, null) == null) {
            L();
        }
        if (view == this.i0) {
            mj7.s1(this.K0).L0(0L);
            f6a f6aVar = this.m0;
            eg9 eg9Var = f6aVar.d;
            ArrayList arrayList2 = f6aVar.T;
            ArrayList arrayList3 = f6aVar.U;
            ArrayList arrayList4 = f6aVar.V;
            xf3 xf3Var = f6aVar.f0;
            f6aVar.X();
            if (!TextUtils.equals(str, f6aVar.e0)) {
                f6aVar.e0 = str;
                bm.r(xf3Var);
                boolean isEmpty2 = TextUtils.isEmpty(f6aVar.e0);
                ArrayList arrayList5 = f6aVar.S;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    f6aVar.O(true);
                    f6aVar.d0++;
                    z9 = false;
                    f6aVar.Z = false;
                    f6aVar.a0 = false;
                    f6aVar.b0 = false;
                    f6aVar.c0 = 0;
                    if (eg9Var != null) {
                        eg9Var.A0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    bm.g3(xf3Var, 1000L);
                    f6aVar.Z = true;
                    f6aVar.a0 = true;
                    f6aVar.O(true);
                    if (eg9Var != null) {
                        z9 = false;
                        eg9Var.A0(0);
                    }
                }
                this.j0.b(this.Q0, z9);
            }
            z9 = false;
            this.j0.b(this.Q0, z9);
        } else if (view == this.n0) {
            y5a y5aVar = this.r0;
            eg9 eg9Var2 = y5aVar.d;
            an3 an3Var = y5aVar.i0;
            if (TextUtils.equals(str, y5aVar.h0)) {
                z8 = false;
            } else {
                y5aVar.h0 = str;
                bm.r(an3Var);
                boolean isEmpty3 = TextUtils.isEmpty(y5aVar.h0);
                ArrayList arrayList6 = y5aVar.W;
                if (isEmpty3) {
                    arrayList6.clear();
                    y5aVar.O(true);
                    y5aVar.g0++;
                    z8 = false;
                    y5aVar.c0 = false;
                    y5aVar.d0 = false;
                    y5aVar.e0 = false;
                    y5aVar.f0 = 0;
                    if (eg9Var2 != null) {
                        eg9Var2.A0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    bm.g3(an3Var, 1000L);
                    y5aVar.c0 = true;
                    y5aVar.d0 = true;
                    y5aVar.O(true);
                    if (eg9Var2 != null) {
                        eg9Var2.A0(0);
                    }
                }
            }
            this.o0.b(this.Q0, z8);
            if (TextUtils.isEmpty(str)) {
                y5aVar.W();
            }
        } else {
            hs8 hs8Var = this.s0;
            if (view == hs8Var) {
                yjc yjcVar = hs8Var.c;
                ArrayList arrayList7 = hs8Var.n;
                if (!TextUtils.equals(hs8Var.x, str)) {
                    if (hs8Var.L >= 0) {
                        ConnectionsManager.getInstance(hs8Var.b).cancelRequest(hs8Var.L, true);
                        hs8Var.L = -1;
                    }
                    hs8Var.w = false;
                    hs8Var.I.setLoading(false);
                    hs8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        hs8Var.r = 0;
                        z7 = true;
                        hs8Var.M++;
                        hs8Var.s = false;
                        arrayList7.clear();
                        hs8Var.a(false);
                    } else {
                        z7 = true;
                        hs8Var.b(str);
                        hs8Var.r = 0;
                        hs8Var.M++;
                        hs8Var.s = false;
                        arrayList7.clear();
                    }
                    hs8Var.d();
                    yjcVar.A0(0);
                    yjcVar.h3.O(z7);
                }
            } else if (view == this.u0) {
                if (ol5.Y(str, null) != null) {
                    if (z) {
                        this.w0.g1(0, 0);
                    }
                    b6aVar.Z(str);
                    this.v0.b(this.Q0, false);
                }
            } else if (view == this.a0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                zk4 zk4Var = this.P0;
                if ((i4 == 0 && this.V0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.L0 = false;
                    d6aVar.T(i3, str);
                    d6aVar.B0 = this.O0;
                    zk4Var.animate().setListener(null).cancel();
                    zk4Var.i(null, false);
                    if (z) {
                        if (d6aVar.E0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        x5aVar2.e(!z5, false);
                        if (d6aVar.E0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        x5aVar2.e(z6, false);
                    } else if (!d6aVar.M()) {
                        if (d6aVar.E0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        x5aVar2.e(z4, true);
                    }
                    if (z) {
                        zk4Var.setVisibility(8);
                    } else if (zk4Var.getVisibility() != 8) {
                        zk4Var.animate().alpha(0.0f).setListener(new a19(this, (byte) 12)).setDuration(150L).start();
                    }
                    zk4Var.setTag(null);
                    x5aVar = x5aVar2;
                } else {
                    boolean z10 = true;
                    zk4Var.setTag(1);
                    zk4Var.i(this.O0, false);
                    zk4Var.animate().setListener(null).cancel();
                    if (z) {
                        zk4Var.setVisibility(0);
                        zk4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (zk4Var.getVisibility() != 0) {
                            zk4Var.setVisibility(0);
                            zk4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        zk4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    x5aVar = x5aVar2;
                    this.P0.h(j2, this.V0, j4, j5, null, i3, str, z3);
                    x5aVar.setVisibility(8);
                }
                x5aVar.b(this.Q0, false);
                zk4Var.c.b(this.Q0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof zk4) {
                    zk4 zk4Var2 = (zk4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zk4Var2.setUseFromUserAsAvatar(z2);
                    zk4Var2.c.b(this.Q0, false);
                    zk4Var2.h(j2, this.V0, j7, j8, sl4.l3[((j6a) ((ArrayList) this.W.b).get(i)).b], z11, str, z);
                } else if (view instanceof y4a) {
                    y4a y4aVar = (y4a) view;
                    y4aVar.a.b(this.Q0, false);
                    y4aVar.L = str;
                    y4aVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        dg9 dg9Var;
        dg9 dg9Var2;
        dg9 dg9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        xl3 xl3Var;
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
                            gzb.s(this.z0, eyb.s8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.z0;
                            int i5 = eyb.t8;
                            gzb.R(imageView2, eyb.c0(eyb.v0(null, i5, false), 1, -1), null, gzb.M(i5), null);
                            this.z0.setOnClickListener(new qu8(this, (byte) 21));
                            this.I0.addView(this.z0, j3f.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.I0.getContext());
                        this.A0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.A0.setTypeface(bm.o());
                        h6a h6aVar = this.A0;
                        int i6 = eyb.s8;
                        hy9 hy9Var = new hy9((byte) 23);
                        hy9 hy9Var2 = new hy9((byte) 24);
                        int P = gzb.P(i6, -1, 0, 0.0f, null);
                        hy9Var2.e(P, h6aVar);
                        azb w = gzb.w(101, h6aVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = hy9Var;
                        w.o = hy9Var2;
                        w.m = false;
                        w.g = P;
                        s6 s6Var = this.I0;
                        h6a h6aVar2 = this.A0;
                        if (om3Var.X) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        s6Var.addView(h6aVar2, j3f.m(1.0f, 0, -1, i4, 0, 0));
                        this.A0.setOnTouchListener(new y52((byte) 19));
                        t7 g = this.I0.g(203, 2131230882, bm.M(54.0f), ii6.M0(2131754796, null));
                        this.E0 = g;
                        if (g.getIconView() != null) {
                            gzb.s(this.E0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.F0 = this.I0.g(200, 2131232234, bm.M(54.0f), ii6.M0(2131754873, null));
                        this.G0 = this.I0.g(201, 2131232175, bm.M(54.0f), ii6.M0(2131750541, null));
                        this.H0 = this.I0.g(202, 2131232118, bm.M(54.0f), ii6.M0(2131751557, null));
                    }
                } else {
                    return;
                }
            }
            if (this.A0 != null) {
                d6a d6aVar = this.e0;
                if (d6aVar != null && (xl3Var = d6aVar.V) != null && xl3Var.a() != 0) {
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
                h6a h6aVar3 = this.A0;
                h6aVar3.setLayoutParams(h6aVar3.getLayoutParams());
            }
            if (om3Var.getActionBar().getBackButton() != null && (om3Var.getActionBar().getBackButton().getDrawable() instanceof n87)) {
                pe0 pe0Var = new pe0(false);
                om3Var.getActionBar().setBackButtonDrawable(pe0Var);
                pe0Var.setColorFilter(null);
            }
            this.B0 = z;
            HashMap hashMap = this.C0;
            if (z) {
                bm.w1(om3Var.getParentActivity().getCurrentFocus());
                om3Var.getActionBar().V(null, null);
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
                if ((getChildAt(i7) instanceof zk4) && (dg9Var3 = ((zk4) getChildAt(i7)).d) != null) {
                    dg9Var3.f();
                }
                if (getChildAt(i7) instanceof y4a) {
                    ((y4a) getChildAt(i7)).d(true);
                }
            }
            zk4 zk4Var = this.P0;
            if (zk4Var != null && (dg9Var2 = zk4Var.d) != null) {
                dg9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof zk4) && (dg9Var = ((zk4) view).d) != null) {
                    dg9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.W.l();
        m(false);
        vsc vscVar = this.N;
        if (vscVar != null) {
            vscVar.b();
        }
    }

    @Override
    public final void a(vob vobVar, RectF rectF) {
        vobVar.b = true;
    }

    @Override
    public final boolean b(rk4 rk4Var) {
        return this.C0.containsKey(rk4Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.i3;
        boolean z = false;
        f6a f6aVar = this.m0;
        if (i == i3) {
            if (mj7.s1(this.K0).L0(0L) != null) {
                z = true;
            }
            this.j0.e(z, true);
            f6aVar.X();
            f6aVar.O(true);
        } else if (i != sv7.A1 && i != sv7.r) {
            if (i == sv7.X0) {
                this.r0.O(true);
            } else if (i == sv7.C5) {
                Object obj = objArr[0];
                b6a b6aVar = this.y0;
                if (obj == b6aVar.T) {
                    b6aVar.O(true);
                }
            }
        } else {
            f6aVar.X();
            f6aVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.a0;
                eg9 eg9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        eg9Var = this.b0;
                    } else if (view == this.i0) {
                        eg9Var = this.l0;
                    } else if (view == this.n0) {
                        eg9Var = this.q0;
                    } else if (view == this.u0) {
                        eg9Var = this.x0;
                    } else {
                        y4a y4aVar = this.J0;
                        if (view == y4aVar) {
                            eg9Var = y4aVar.b;
                        } else {
                            hs8 hs8Var = this.s0;
                            if (view == hs8Var) {
                                eg9Var = hs8Var.c;
                            } else if (view instanceof zk4) {
                                eg9Var = ((zk4) view).b;
                            }
                        }
                    }
                }
                if (eg9Var != null) {
                    em0.a(eg9Var, canvas, rectF, eg9Var, this);
                }
                if (view == frameLayout) {
                    zk4 zk4Var = this.P0;
                    if (zk4Var.getVisibility() == 0) {
                        cv cvVar = zk4Var.b;
                        em0.a(cvVar, canvas, rectF, cvVar, this);
                    }
                }
            }
        }
    }

    public s6 getActionMode() {
        return this.I0;
    }

    public ArrayList<ql4> getCurrentSearchFilters() {
        return this.D0;
    }

    public y4a getDownloadsContainer() {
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

    public etc getTabsView() {
        return this.N;
    }

    @Override
    public final void h() {
        R(true);
    }

    @Override
    public final void i(bb7 bb7Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        rk4 rk4Var = new rk4(bb7Var.f1(), bb7.B0(bb7Var.k));
        HashMap hashMap = this.C0;
        if (hashMap.containsKey(rk4Var)) {
            hashMap.remove(rk4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(rk4Var, bb7Var);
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
                    gzb.x(this, animatedVectorDrawable, eyb.s8, null, PorterDuff.Mode.SRC_IN);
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
                        if (!((bb7) hashMap.get((rk4) it.next())).Q) {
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
        if (view instanceof joa) {
            ((joa) view).b(hashMap.containsKey(rk4Var), true);
        } else if (view instanceof vsa) {
            ((vsa) view).b(i, hashMap.containsKey(rk4Var), true);
        } else if (view instanceof moa) {
            ((moa) view).f(hashMap.containsKey(rk4Var), true);
        } else if (view instanceof foa) {
            ((foa) view).e(hashMap.containsKey(rk4Var), true);
        } else if (view instanceof mz2) {
            ((mz2) view).c(hashMap.containsKey(rk4Var), true);
        } else if (view instanceof ki3) {
            ((ki3) view).c0(hashMap.containsKey(rk4Var), true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q9d q9dVar = this.Y0;
        if (q9dVar != null) {
            q9dVar.a();
            this.Y0 = null;
        }
        q9d q9dVar2 = new q9d(sv7.f(this.K0), this);
        q9dVar2.b(sv7.i3);
        q9dVar2.b(sv7.A1);
        q9dVar2.b(sv7.r);
        q9dVar2.b(sv7.X0);
        q9dVar2.b(sv7.C5);
        this.Y0 = q9dVar2;
        this.h0 = true;
        f6a f6aVar = this.m0;
        if (f6aVar != null) {
            f6aVar.O(false);
        }
        y5a y5aVar = this.r0;
        if (y5aVar != null) {
            y5aVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0 = false;
        q9d q9dVar = this.Y0;
        if (q9dVar != null) {
            q9dVar.a();
            this.Y0 = null;
        }
    }

    @Override
    public final void p(bb7 bb7Var) {
        this.M0.presentFragment(M(this.K0, bb7Var));
        R(false);
    }

    @Override
    public final void q() {
        this.M0.E3();
    }

    @Override
    public final void s(View view, View view2, int i, int i2) {
        boolean z;
        d6a d6aVar = this.e0;
        zk4 zk4Var = this.P0;
        if (i == 0) {
            if (zk4Var.getVisibility() == 0) {
                zk4Var.i(this.O0, false);
                d6aVar.B0 = null;
            } else {
                zk4Var.i(null, false);
                pk4 pk4Var = this.O0;
                d6aVar.B0 = pk4Var;
                if (pk4Var != null) {
                    ((tj3) pk4Var).i(false, null, d6aVar.z0, d6aVar.A0);
                }
            }
        } else if (view instanceof zk4) {
            if (i2 == 0 && zk4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((zk4) view).i(this.O0, z);
        }
        if (view2 instanceof zk4) {
            ((zk4) view2).i(null, false);
            return;
        }
        d6aVar.B0 = null;
        zk4Var.i(null, false);
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        this.Z0 = tm0Var;
    }

    public void setFilteredSearchViewDelegate(pk4 pk4Var) {
        this.O0 = pk4Var;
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
            if (getChildAt(i2) instanceof zk4) {
                ((zk4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.a0) {
                this.c0.b(i, z);
                this.P0.c.b(i, z);
            } else if (getChildAt(i2) instanceof y4a) {
                ((y4a) getChildAt(i2)).a.b(i, z);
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
        vsc vscVar = this.N;
        if (vscVar != null) {
            vscVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final boolean u() {
        return this.B0;
    }
}
