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
public abstract class sfa extends z5d implements wp4, f38, jv5 {
    public final uo9 A0;
    public final jfa B0;
    public ImageView C0;
    public pfa D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public t7 H0;
    public t7 I0;
    public t7 J0;
    public t7 K0;
    public s6 L0;
    public gea M0;
    public final int N0;
    public boolean O0;
    public final gq3 P0;
    public String Q0;
    public mp4 R0;
    public final xp4 S0;
    public int T0;
    public boolean U0;
    public final ew6 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public qra b1;
    public final aq0 c0;
    public ko0 c1;
    public final FrameLayout d0;
    public final bea e0;
    public final ffa f0;
    public final th3 g0;
    public final lfa h0;
    public final di6 i0;
    public final zn9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final ffa m0;
    public final di6 n0;
    public final uo9 o0;
    public final nfa p0;
    public final FrameLayout q0;
    public final ffa r0;
    public final di6 s0;
    public final uo9 t0;
    public final gfa u0;
    public final n09 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final ffa y0;
    public final di6 z0;

    public sfa(Activity activity, gq3 gq3Var, int i, int i2, int i3, long j, ew6 ew6Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i8 = hwc.w0;
        this.N0 = i8;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = gq3Var;
        this.V0 = ew6Var;
        th3 th3Var = new th3();
        this.g0 = th3Var;
        th3Var.c = (short) 150;
        th3Var.e = (short) 350;
        th3Var.f = (short) 0;
        th3Var.g = (short) 0;
        th3Var.d = (short) 0;
        th3Var.i = new OvershootInterpolator(1.1f);
        th3Var.o = m93.h;
        np3 np3Var = (np3) this;
        this.h0 = new lfa(np3Var, activity, gq3Var, i, i2, th3Var, gq3Var.J, gq3Var, activity);
        if (i2 == 15) {
            ArrayList v3 = gq3Var.v3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < v3.size(); i9 = ide.f(i9, 1, ((TLRPC.Dialog) v3.get(i9)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        bea beaVar = new bea((byte) 2, activity, np3Var);
        this.e0 = beaVar;
        beaVar.setItemAnimator(this.g0);
        beaVar.setPivotY(0.0f);
        beaVar.setClipToPadding(false);
        beaVar.setAdapter(this.h0);
        beaVar.setVerticalScrollBarEnabled(true);
        beaVar.setInstantClick(true);
        if (xo6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        beaVar.setVerticalScrollbarPosition(i4);
        di6 di6Var = new di6(1, false);
        this.i0 = di6Var;
        beaVar.setLayoutManager(di6Var);
        beaVar.a2 = true;
        beaVar.b2 = false;
        beaVar.setOnScrollListener(new hfa(np3Var, gq3Var, (byte) 2));
        beaVar.J0(new hy9(np3Var, (byte) 21));
        xp4 xp4Var = new xp4(this.P0);
        this.S0 = xp4Var;
        ew ewVar = xp4Var.b;
        ewVar.setClipToPadding(false);
        ewVar.l(new kfa(np3Var, (byte) 1));
        ewVar.J0(new hy9(np3Var, (byte) 21));
        xp4Var.setUiCallback(this);
        xp4Var.setVisibility(8);
        xp4Var.setChatPreviewDelegate(ew6Var);
        pt4 pt4Var = new pt4(activity, null);
        pt4Var.setViewType(1);
        ffa ffaVar = new ffa(np3Var, activity, pt4Var, (byte) 2);
        this.f0 = ffaVar;
        ffaVar.d.setText(xo6.M0(2131747733, null));
        ffaVar.e.setVisibility(8);
        ffaVar.setVisibility(8);
        ffaVar.addView(pt4Var, 0);
        ffaVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(ffaVar);
        frameLayout.addView(beaVar);
        frameLayout.addView(xp4Var);
        beaVar.setEmptyView(ffaVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        mfa mfaVar = new mfa(np3Var);
        mfaVar.m = false;
        mfaVar.C = false;
        m93 m93Var = m93.h;
        mfaVar.o(m93Var);
        mfaVar.n(350L);
        uo9 uo9Var = new uo9(activity, null);
        this.o0 = uo9Var;
        uo9Var.setItemAnimator(mfaVar);
        uo9Var.setPivotY(0.0f);
        uo9Var.setVerticalScrollBarEnabled(true);
        uo9Var.setInstantClick(true);
        if (xo6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        uo9Var.setVerticalScrollbarPosition(i5);
        di6 di6Var2 = new di6(1, false);
        this.n0 = di6Var2;
        uo9Var.setLayoutManager(di6Var2);
        uo9Var.a2 = true;
        uo9Var.b2 = false;
        uo9Var.setClipToPadding(false);
        pt4 pt4Var2 = new pt4(activity, null);
        pt4Var2.setViewType(1);
        ffa ffaVar2 = new ffa(np3Var, activity, pt4Var2, (byte) 3);
        this.m0 = ffaVar2;
        ffaVar2.d.setText(xo6.M0(2131747733, null));
        ffaVar2.e.setVisibility(8);
        ffaVar2.setVisibility(8);
        ffaVar2.addView(pt4Var2, 0);
        ffaVar2.e(true, false);
        frameLayout2.addView(ffaVar2);
        frameLayout2.addView(uo9Var);
        uo9Var.setEmptyView(ffaVar2);
        nfa nfaVar = new nfa(np3Var, uo9Var, activity, this.N0, i3, gq3Var);
        this.p0 = nfaVar;
        uo9Var.setAdapter(nfaVar);
        uo9Var.setOnScrollListener(new hfa(np3Var, gq3Var, (byte) 3));
        uo9Var.J0(new hy9(np3Var, (byte) 21));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        efa efaVar = new efa(np3Var);
        efaVar.m = false;
        efaVar.C = false;
        efaVar.o(m93Var);
        efaVar.n(350L);
        uo9 uo9Var2 = new uo9(activity, null);
        this.t0 = uo9Var2;
        uo9Var2.setItemAnimator(efaVar);
        uo9Var2.setPivotY(0.0f);
        uo9Var2.setClipToPadding(false);
        uo9Var2.setVerticalScrollBarEnabled(true);
        uo9Var2.setInstantClick(true);
        if (xo6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        uo9Var2.setVerticalScrollbarPosition(i6);
        di6 di6Var3 = new di6(1, false);
        this.s0 = di6Var3;
        uo9Var2.setLayoutManager(di6Var3);
        uo9Var2.a2 = true;
        uo9Var2.b2 = false;
        pt4 pt4Var3 = new pt4(activity, null);
        pt4Var3.setViewType(1);
        ffa ffaVar3 = new ffa(np3Var, activity, pt4Var3, (byte) 0);
        this.r0 = ffaVar3;
        ffaVar3.d.setText(xo6.M0(2131747733, null));
        ffaVar3.e.setVisibility(8);
        ffaVar3.setVisibility(8);
        ffaVar3.addView(pt4Var3, 0);
        ffaVar3.e(true, false);
        frameLayout3.addView(ffaVar3);
        frameLayout3.addView(uo9Var2);
        uo9Var2.setEmptyView(ffaVar3);
        gfa gfaVar = new gfa(np3Var, uo9Var2, activity, this.N0, i3);
        this.u0 = gfaVar;
        uo9Var2.setAdapter(gfaVar);
        uo9Var2.setOnScrollListener(new hfa(np3Var, gq3Var, (byte) 0));
        uo9Var2.J0(new hy9(np3Var, (byte) 21));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        ifa ifaVar = new ifa(np3Var);
        ifaVar.m = false;
        ifaVar.C = false;
        ifaVar.o(m93Var);
        ifaVar.n(350L);
        uo9 uo9Var3 = new uo9(activity, null);
        this.A0 = uo9Var3;
        uo9Var3.setItemAnimator(ifaVar);
        uo9Var3.setPivotY(0.0f);
        uo9Var3.setVerticalScrollBarEnabled(true);
        uo9Var3.setInstantClick(true);
        if (xo6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        uo9Var3.setVerticalScrollbarPosition(i7);
        di6 di6Var4 = new di6(1, false);
        this.z0 = di6Var4;
        uo9Var3.setLayoutManager(di6Var4);
        uo9Var3.a2 = true;
        uo9Var3.b2 = false;
        uo9Var3.setClipToPadding(false);
        pt4 pt4Var4 = new pt4(activity, null);
        pt4Var4.setViewType(1);
        ffa ffaVar4 = new ffa(np3Var, activity, pt4Var4, (byte) 1);
        this.y0 = ffaVar4;
        ffaVar4.d.setText(xo6.M0(2131747733, null));
        ffaVar4.e.setVisibility(8);
        ffaVar4.setVisibility(8);
        ffaVar4.addView(pt4Var4, 0);
        ffaVar4.e(true, false);
        frameLayout4.addView(ffaVar4);
        frameLayout4.addView(uo9Var3);
        uo9Var3.setEmptyView(ffaVar4);
        jfa jfaVar = new jfa(np3Var, uo9Var3, activity, this.N0);
        this.B0 = jfaVar;
        uo9Var3.setAdapter(jfaVar);
        uo9Var3.setOnScrollListener(new hfa(np3Var, gq3Var, (byte) 1));
        uo9Var3.J0(new hy9(np3Var, (byte) 21));
        this.j0 = new zn9(beaVar, true);
        n09 n09Var = new n09(activity, gq3Var);
        this.v0 = n09Var;
        yuc yucVar = n09Var.c;
        yucVar.setClipToPadding(false);
        yucVar.l(new kfa(np3Var, (byte) 0));
        yucVar.J0(new hy9(np3Var, (byte) 21));
        aq0 aq0Var = new aq0(np3Var);
        this.c0 = aq0Var;
        setAdapter(aq0Var);
    }

    public static yx1 M(int i, fi7 fi7Var) {
        Bundle bundle = new Bundle();
        long E0 = fi7.E0(fi7Var.k);
        if (km3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (km3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat N0 = pq7.v1(k5.a(i).a).N0(Long.valueOf(-E0));
            if (N0 != null && N0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -N0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", fi7Var.i1());
        return new yx1(bundle);
    }

    public static void Q(FrameLayout frameLayout, uo9 uo9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            uo9Var.y1(0, i, 0, i2);
        } else {
            uo9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uo9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            p5d p5dVar = this.Q;
            if (p5dVar != null && p5dVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            lfa lfaVar = this.h0;
            if (lfaVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((nq4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                lfaVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            aq0 aq0Var = this.c0;
            ArrayList arrayList = (ArrayList) aq0Var.b;
            if (i2 < ((ArrayList) aq0Var.b).size()) {
                if (((rfa) arrayList.get(i2)).a == 3 && ((rfa) arrayList.get(i2)).b == i) {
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
        if (!hwc.h(i).p() && !pq7.v1(i).R3()) {
            for (fi7 fi7Var : this.F0.values()) {
                if (fi7Var.I0() != null && fi7Var.I0().size >= 157286400) {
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
        ffa ffaVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ffa ffaVar2 = this.f0;
        if (isEmpty) {
            ffaVar2.e.setVisibility(8);
        } else {
            ffaVar2.e.setVisibility(0);
            ffaVar2.e.setText(xo6.a0(null, null, 2131747731, str));
        }
        lfa lfaVar = this.h0;
        pp3 pp3Var = lfaVar.Y;
        if (pp3Var != null) {
            j = pp3Var.a();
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
            nq4 nq4Var = (nq4) arrayList.get(i2);
            byte b = nq4Var.d;
            if (b == 4) {
                TLObject tLObject = nq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !hh2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) nq4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                lq4 lq4Var = nq4Var.g;
                long j6 = lq4Var.b;
                j5 = lq4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        jfa jfaVar = this.B0;
        jfaVar.getClass();
        if (pr5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            pq7.v1(this.N0).M0(0L);
            nfa nfaVar = this.p0;
            uo9 uo9Var = nfaVar.d;
            ArrayList arrayList2 = nfaVar.W;
            ArrayList arrayList3 = nfaVar.X;
            ArrayList arrayList4 = nfaVar.Y;
            kg3 kg3Var = nfaVar.i0;
            nfaVar.X();
            if (!TextUtils.equals(str, nfaVar.h0)) {
                nfaVar.h0 = str;
                cn.r(kg3Var);
                boolean isEmpty2 = TextUtils.isEmpty(nfaVar.h0);
                ArrayList arrayList5 = nfaVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    nfaVar.O(true);
                    nfaVar.g0++;
                    z9 = false;
                    nfaVar.c0 = false;
                    nfaVar.d0 = false;
                    nfaVar.e0 = false;
                    nfaVar.f0 = 0;
                    if (uo9Var != null) {
                        uo9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    cn.h3(kg3Var, 1000L);
                    nfaVar.c0 = true;
                    nfaVar.d0 = true;
                    nfaVar.O(true);
                    if (uo9Var != null) {
                        z9 = false;
                        uo9Var.B0(0);
                    }
                }
                this.m0.b(this.T0, z9);
            }
            z9 = false;
            this.m0.b(this.T0, z9);
        } else if (view == this.q0) {
            gfa gfaVar = this.u0;
            uo9 uo9Var2 = gfaVar.d;
            uq3 uq3Var = gfaVar.l0;
            if (TextUtils.equals(str, gfaVar.k0)) {
                z8 = false;
            } else {
                gfaVar.k0 = str;
                cn.r(uq3Var);
                boolean isEmpty3 = TextUtils.isEmpty(gfaVar.k0);
                ArrayList arrayList6 = gfaVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    gfaVar.O(true);
                    gfaVar.j0++;
                    z8 = false;
                    gfaVar.f0 = false;
                    gfaVar.g0 = false;
                    gfaVar.h0 = false;
                    gfaVar.i0 = 0;
                    if (uo9Var2 != null) {
                        uo9Var2.B0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    cn.h3(uq3Var, 1000L);
                    gfaVar.f0 = true;
                    gfaVar.g0 = true;
                    gfaVar.O(true);
                    if (uo9Var2 != null) {
                        uo9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z8);
            if (TextUtils.isEmpty(str)) {
                gfaVar.W();
            }
        } else {
            n09 n09Var = this.v0;
            if (view == n09Var) {
                yuc yucVar = n09Var.c;
                ArrayList arrayList7 = n09Var.n;
                if (!TextUtils.equals(n09Var.x, str)) {
                    if (n09Var.O >= 0) {
                        ConnectionsManager.getInstance(n09Var.b).cancelRequest(n09Var.O, true);
                        n09Var.O = -1;
                    }
                    n09Var.w = false;
                    n09Var.L.setLoading(false);
                    n09Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        n09Var.r = 0;
                        z7 = true;
                        n09Var.P++;
                        n09Var.s = false;
                        arrayList7.clear();
                        n09Var.a(false);
                    } else {
                        z7 = true;
                        n09Var.b(str);
                        n09Var.r = 0;
                        n09Var.P++;
                        n09Var.s = false;
                        arrayList7.clear();
                    }
                    n09Var.d();
                    yucVar.B0(0);
                    yucVar.j3.O(z7);
                }
            } else if (view == this.x0) {
                if (pr5.Y(str, null) != null) {
                    if (z) {
                        this.z0.g1(0, 0);
                    }
                    jfaVar.Z(str);
                    this.y0.b(this.T0, false);
                }
            } else if (view == this.d0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                xp4 xp4Var = this.S0;
                if ((i4 == 0 && this.Y0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.O0 = false;
                    lfaVar.T(i3, str);
                    lfaVar.E0 = this.R0;
                    xp4Var.animate().setListener(null).cancel();
                    xp4Var.i(null, false);
                    if (z) {
                        if (lfaVar.H0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ffaVar2.e(!z5, false);
                        if (lfaVar.H0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        ffaVar2.e(z6, false);
                    } else if (!lfaVar.M()) {
                        if (lfaVar.H0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ffaVar2.e(z4, true);
                    }
                    if (z) {
                        xp4Var.setVisibility(8);
                    } else if (xp4Var.getVisibility() != 8) {
                        xp4Var.animate().alpha(0.0f).setListener(new j59(this, (byte) 14)).setDuration(150L).start();
                    }
                    xp4Var.setTag(null);
                    ffaVar = ffaVar2;
                } else {
                    boolean z10 = true;
                    xp4Var.setTag(1);
                    xp4Var.i(this.R0, false);
                    xp4Var.animate().setListener(null).cancel();
                    if (z) {
                        xp4Var.setVisibility(0);
                        xp4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (xp4Var.getVisibility() != 0) {
                            xp4Var.setVisibility(0);
                            xp4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        xp4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    ffaVar = ffaVar2;
                    this.S0.h(j2, this.Y0, j4, j5, null, i3, str, z3);
                    ffaVar.setVisibility(8);
                }
                ffaVar.b(this.T0, false);
                xp4Var.c.b(this.T0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof xp4) {
                    xp4 xp4Var2 = (xp4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xp4Var2.setUseFromUserAsAvatar(z2);
                    xp4Var2.c.b(this.T0, false);
                    xp4Var2.h(j2, this.Y0, j7, j8, pq4.n3[((rfa) ((ArrayList) this.c0.b).get(i)).b], z11, str, z);
                } else if (view instanceof gea) {
                    gea geaVar = (gea) view;
                    geaVar.a.b(this.T0, false);
                    geaVar.O = str;
                    geaVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        to9 to9Var;
        to9 to9Var2;
        to9 to9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        pp3 pp3Var;
        int i4;
        if (this.E0 != z) {
            gq3 gq3Var = this.P0;
            if (z) {
                if (!gq3Var.getActionBar().D()) {
                    if (!gq3Var.getActionBar().e("search_view_pager")) {
                        this.L0 = gq3Var.getActionBar().u("search_view_pager");
                        if (gq3Var.a0) {
                            ImageView imageView = new ImageView(getContext());
                            this.C0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.C0.setImageDrawable(new ag0(true));
                            n9c.s(this.C0, l8c.s8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.C0;
                            int i5 = l8c.t8;
                            n9c.R(imageView2, l8c.d0(l8c.v0(null, i5, false), 1, -1), null, n9c.M(i5), null);
                            this.C0.setOnClickListener(new h29(this, (byte) 23));
                            this.L0.addView(this.C0, mgf.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.L0.getContext());
                        this.D0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.D0.setTypeface(cn.o());
                        pfa pfaVar = this.D0;
                        int i6 = l8c.s8;
                        ov9 ov9Var = new ov9((byte) 28);
                        ov9 ov9Var2 = new ov9((byte) 29);
                        int P = n9c.P(i6, -1, 0, 0.0f, null);
                        ov9Var2.d(P, pfaVar);
                        h9c w = n9c.w(101, pfaVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = ov9Var;
                        w.o = ov9Var2;
                        w.m = false;
                        w.g = P;
                        s6 s6Var = this.L0;
                        pfa pfaVar2 = this.D0;
                        if (gq3Var.a0) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        s6Var.addView(pfaVar2, mgf.m(1.0f, 0, -1, i4, 0, 0));
                        this.D0.setOnTouchListener(new x72((byte) 19));
                        t7 g = this.L0.g(203, 2131230883, cn.M(54.0f), xo6.M0(2131754796, null));
                        this.H0 = g;
                        if (g.getIconView() != null) {
                            n9c.s(this.H0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.I0 = this.L0.g(200, 2131232239, cn.M(54.0f), xo6.M0(2131754873, null));
                        this.J0 = this.L0.g(201, 2131232180, cn.M(54.0f), xo6.M0(2131750505, null));
                        this.K0 = this.L0.g(202, 2131232123, cn.M(54.0f), xo6.M0(2131751521, null));
                    }
                } else {
                    return;
                }
            }
            if (this.D0 != null) {
                lfa lfaVar = this.h0;
                if (lfaVar != null && (pp3Var = lfaVar.Y) != null && pp3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.D0.getLayoutParams();
                if (gq3Var.a0) {
                    i2 = 18;
                } else {
                    i2 = 72;
                }
                if (z2) {
                    i3 = 56;
                } else {
                    i3 = 0;
                }
                marginLayoutParams.leftMargin = cn.M(i2 + i3);
                pfa pfaVar3 = this.D0;
                pfaVar3.setLayoutParams(pfaVar3.getLayoutParams());
            }
            if (gq3Var.getActionBar().getBackButton() != null && (gq3Var.getActionBar().getBackButton().getDrawable() instanceof sf7)) {
                ag0 ag0Var = new ag0(false);
                gq3Var.getActionBar().setBackButtonDrawable(ag0Var);
                ag0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                cn.x1(gq3Var.getParentActivity().getCurrentFocus());
                gq3Var.getActionBar().V(null, null);
                this.D0.a(hashMap.size(), false);
                t7 t7Var = this.H0;
                if (O()) {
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
            gq3Var.getActionBar().C();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof xp4) && (to9Var3 = ((xp4) getChildAt(i7)).d) != null) {
                    to9Var3.f();
                }
                if (getChildAt(i7) instanceof gea) {
                    ((gea) getChildAt(i7)).d(true);
                }
            }
            xp4 xp4Var = this.S0;
            if (xp4Var != null && (to9Var2 = xp4Var.d) != null) {
                to9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof xp4) && (to9Var = ((xp4) view).d) != null) {
                    to9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        n(false);
        p5d p5dVar = this.Q;
        if (p5dVar != null) {
            p5dVar.b();
        }
    }

    @Override
    public final void a(zyb zybVar, RectF rectF) {
        zybVar.b = true;
    }

    @Override
    public final boolean b(op4 op4Var) {
        return this.F0.containsKey(op4Var);
    }

    @Override
    public final void c() {
        R(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.l3;
        boolean z = false;
        nfa nfaVar = this.p0;
        if (i == i3) {
            if (pq7.v1(this.N0).M0(0L) != null) {
                z = true;
            }
            this.m0.e(z, true);
            nfaVar.X();
            nfaVar.O(true);
        } else if (i != j38.A1 && i != j38.r) {
            if (i == j38.X0) {
                this.u0.O(true);
            } else if (i == j38.G5) {
                Object obj = objArr[0];
                jfa jfaVar = this.B0;
                if (obj == jfaVar.W) {
                    jfaVar.O(true);
                }
            }
        } else {
            nfaVar.X();
            nfaVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                uo9 uo9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        uo9Var = this.e0;
                    } else if (view == this.l0) {
                        uo9Var = this.o0;
                    } else if (view == this.q0) {
                        uo9Var = this.t0;
                    } else if (view == this.x0) {
                        uo9Var = this.A0;
                    } else {
                        gea geaVar = this.M0;
                        if (view == geaVar) {
                            uo9Var = geaVar.b;
                        } else {
                            n09 n09Var = this.v0;
                            if (view == n09Var) {
                                uo9Var = n09Var.c;
                            } else if (view instanceof xp4) {
                                uo9Var = ((xp4) view).b;
                            }
                        }
                    }
                }
                if (uo9Var != null) {
                    vn0.a(uo9Var, canvas, rectF, uo9Var, this);
                }
                if (view == frameLayout) {
                    xp4 xp4Var = this.S0;
                    if (xp4Var.getVisibility() == 0) {
                        ew ewVar = xp4Var.b;
                        vn0.a(ewVar, canvas, rectF, ewVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final void g(fi7 fi7Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        op4 op4Var = new op4(fi7Var.i1(), fi7.E0(fi7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(op4Var)) {
            hashMap.remove(op4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(op4Var, fi7Var);
        } else {
            return;
        }
        int i4 = 0;
        if (hashMap.size() == 0) {
            R(false);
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
                boolean O = O();
                if (O) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (this.H0.getVisibility() != i2) {
                    this.H0.setVisibility(i2);
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.H0.getIconView().getDrawable();
                    n9c.x(this, animatedVectorDrawable, l8c.s8, null, PorterDuff.Mode.SRC_IN);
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
                        if (!((fi7) hashMap.get((op4) it.next())).Q) {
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
        if (view instanceof aya) {
            ((aya) view).b(hashMap.containsKey(op4Var), true);
        } else if (view instanceof e2b) {
            ((e2b) view).b(i, hashMap.containsKey(op4Var), true);
        } else if (view instanceof dya) {
            ((dya) view).f(hashMap.containsKey(op4Var), true);
        } else if (view instanceof wxa) {
            ((wxa) view).e(hashMap.containsKey(op4Var), true);
        } else if (view instanceof t13) {
            ((t13) view).c(hashMap.containsKey(op4Var), true);
        } else if (view instanceof cm3) {
            ((cm3) view).a0(hashMap.containsKey(op4Var), true);
        }
    }

    public s6 getActionMode() {
        return this.L0;
    }

    public ArrayList<nq4> getCurrentSearchFilters() {
        return this.G0;
    }

    public gea getDownloadsContainer() {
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

    public y5d getTabsView() {
        return this.Q;
    }

    @Override
    public final void k(fi7 fi7Var) {
        this.P0.presentFragment(M(this.N0, fi7Var));
        R(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qra qraVar = this.b1;
        if (qraVar != null) {
            qraVar.a();
            this.b1 = null;
        }
        qra qraVar2 = new qra(j38.f(this.N0), this);
        qraVar2.b(j38.l3);
        qraVar2.b(j38.A1);
        qraVar2.b(j38.r);
        qraVar2.b(j38.X0);
        qraVar2.b(j38.G5);
        this.b1 = qraVar2;
        this.k0 = true;
        nfa nfaVar = this.p0;
        if (nfaVar != null) {
            nfaVar.O(false);
        }
        gfa gfaVar = this.u0;
        if (gfaVar != null) {
            gfaVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        qra qraVar = this.b1;
        if (qraVar != null) {
            qraVar.a();
            this.b1 = null;
        }
    }

    @Override
    public final void q() {
        this.P0.L3();
    }

    @Override
    public final boolean r() {
        return this.E0;
    }

    public void setBlurredBackgroundDrawableFactory(ko0 ko0Var) {
        this.c1 = ko0Var;
    }

    public void setFilteredSearchViewDelegate(mp4 mp4Var) {
        this.R0 = mp4Var;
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
            if (getChildAt(i2) instanceof xp4) {
                ((xp4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof gea) {
                ((gea) getChildAt(i2)).a.b(i, z);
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
        p5d p5dVar = this.Q;
        if (p5dVar != null) {
            p5dVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        boolean z;
        lfa lfaVar = this.h0;
        xp4 xp4Var = this.S0;
        if (i == 0) {
            if (xp4Var.getVisibility() == 0) {
                xp4Var.i(this.R0, false);
                lfaVar.E0 = null;
            } else {
                xp4Var.i(null, false);
                mp4 mp4Var = this.R0;
                lfaVar.E0 = mp4Var;
                if (mp4Var != null) {
                    ((mn3) mp4Var).h(false, null, lfaVar.C0, lfaVar.D0);
                }
            }
        } else if (view instanceof xp4) {
            if (i2 == 0 && xp4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((xp4) view).i(this.R0, z);
        }
        if (view2 instanceof xp4) {
            ((xp4) view2).i(null, false);
            return;
        }
        lfaVar.E0 = null;
        xp4Var.i(null, false);
    }
}
