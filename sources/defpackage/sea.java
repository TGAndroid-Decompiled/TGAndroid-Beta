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
public abstract class sea extends o4d implements up4, r28, fv5 {
    public final un9 A0;
    public final jea B0;
    public ImageView C0;
    public pea D0;
    public boolean E0;
    public final HashMap F0;
    public final ArrayList G0;
    public t7 H0;
    public t7 I0;
    public t7 J0;
    public t7 K0;
    public s6 L0;
    public gda M0;
    public final int N0;
    public boolean O0;
    public final eq3 P0;
    public String Q0;
    public kp4 R0;
    public final vp4 S0;
    public int T0;
    public boolean U0;
    public final bw6 V0;
    public final int W0;
    public int X0;
    public final long Y0;
    public int Z0;
    public int a1;
    public qqa b1;
    public final zp0 c0;
    public jo0 c1;
    public final FrameLayout d0;
    public final bda e0;
    public final fea f0;
    public final rh3 g0;
    public final lea h0;
    public final bi6 i0;
    public final zm9 j0;
    public boolean k0;
    public final FrameLayout l0;
    public final fea m0;
    public final bi6 n0;
    public final un9 o0;
    public final nea p0;
    public final FrameLayout q0;
    public final fea r0;
    public final bi6 s0;
    public final un9 t0;
    public final gea u0;
    public final oz8 v0;
    public boolean w0;
    public final FrameLayout x0;
    public final fea y0;
    public final bi6 z0;

    public sea(Activity activity, eq3 eq3Var, int i, int i2, int i3, long j, bw6 bw6Var) {
        super(activity, null);
        int i4;
        int i5;
        int i6;
        int i7;
        this.w0 = false;
        this.F0 = new HashMap();
        this.G0 = new ArrayList();
        int i8 = yuc.w0;
        this.N0 = i8;
        this.X0 = 0;
        this.W0 = i3;
        this.Y0 = j;
        this.P0 = eq3Var;
        this.V0 = bw6Var;
        rh3 rh3Var = new rh3();
        this.g0 = rh3Var;
        rh3Var.c = (short) 150;
        rh3Var.e = (short) 350;
        rh3Var.f = (short) 0;
        rh3Var.g = (short) 0;
        rh3Var.d = (short) 0;
        rh3Var.i = new OvershootInterpolator(1.1f);
        rh3Var.o = k93.h;
        lp3 lp3Var = (lp3) this;
        this.h0 = new lea(lp3Var, activity, eq3Var, i, i2, rh3Var, eq3Var.J, eq3Var, activity);
        if (i2 == 15) {
            ArrayList v3 = eq3Var.v3(i8, i2, i3, true);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < v3.size(); i9 = u9e.f(i9, 1, ((TLRPC.Dialog) v3.get(i9)).id, arrayList)) {
            }
            this.h0.u0 = arrayList;
        }
        bda bdaVar = new bda((byte) 2, activity, lp3Var);
        this.e0 = bdaVar;
        bdaVar.setItemAnimator(this.g0);
        bdaVar.setPivotY(0.0f);
        bdaVar.setClipToPadding(false);
        bdaVar.setAdapter(this.h0);
        bdaVar.setVerticalScrollBarEnabled(true);
        bdaVar.setInstantClick(true);
        if (uo6.a0) {
            i4 = 1;
        } else {
            i4 = 2;
        }
        bdaVar.setVerticalScrollbarPosition(i4);
        bi6 bi6Var = new bi6(1, false);
        this.i0 = bi6Var;
        bdaVar.setLayoutManager(bi6Var);
        bdaVar.a2 = true;
        bdaVar.b2 = false;
        bdaVar.setOnScrollListener(new hea(lp3Var, eq3Var, (byte) 2));
        bdaVar.J0(new ov9(lp3Var, (byte) 23));
        vp4 vp4Var = new vp4(this.P0);
        this.S0 = vp4Var;
        ew ewVar = vp4Var.b;
        ewVar.setClipToPadding(false);
        ewVar.l(new kea(lp3Var, (byte) 1));
        ewVar.J0(new ov9(lp3Var, (byte) 23));
        vp4Var.setUiCallback(this);
        vp4Var.setVisibility(8);
        vp4Var.setChatPreviewDelegate(bw6Var);
        nt4 nt4Var = new nt4(activity, null);
        nt4Var.setViewType(1);
        fea feaVar = new fea(lp3Var, activity, nt4Var, (byte) 2);
        this.f0 = feaVar;
        feaVar.d.setText(uo6.M0(2131747736, null));
        feaVar.e.setVisibility(8);
        feaVar.setVisibility(8);
        feaVar.addView(nt4Var, 0);
        feaVar.e(true, false);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d0 = frameLayout;
        frameLayout.addView(feaVar);
        frameLayout.addView(bdaVar);
        frameLayout.addView(vp4Var);
        bdaVar.setEmptyView(feaVar);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        mea meaVar = new mea(lp3Var);
        meaVar.m = false;
        meaVar.C = false;
        k93 k93Var = k93.h;
        meaVar.o(k93Var);
        meaVar.n(350L);
        un9 un9Var = new un9(activity, null);
        this.o0 = un9Var;
        un9Var.setItemAnimator(meaVar);
        un9Var.setPivotY(0.0f);
        un9Var.setVerticalScrollBarEnabled(true);
        un9Var.setInstantClick(true);
        if (uo6.a0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        un9Var.setVerticalScrollbarPosition(i5);
        bi6 bi6Var2 = new bi6(1, false);
        this.n0 = bi6Var2;
        un9Var.setLayoutManager(bi6Var2);
        un9Var.a2 = true;
        un9Var.b2 = false;
        un9Var.setClipToPadding(false);
        nt4 nt4Var2 = new nt4(activity, null);
        nt4Var2.setViewType(1);
        fea feaVar2 = new fea(lp3Var, activity, nt4Var2, (byte) 3);
        this.m0 = feaVar2;
        feaVar2.d.setText(uo6.M0(2131747736, null));
        feaVar2.e.setVisibility(8);
        feaVar2.setVisibility(8);
        feaVar2.addView(nt4Var2, 0);
        feaVar2.e(true, false);
        frameLayout2.addView(feaVar2);
        frameLayout2.addView(un9Var);
        un9Var.setEmptyView(feaVar2);
        nea neaVar = new nea(lp3Var, un9Var, activity, this.N0, i3, eq3Var);
        this.p0 = neaVar;
        un9Var.setAdapter(neaVar);
        un9Var.setOnScrollListener(new hea(lp3Var, eq3Var, (byte) 3));
        un9Var.J0(new ov9(lp3Var, (byte) 23));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        eea eeaVar = new eea(lp3Var);
        eeaVar.m = false;
        eeaVar.C = false;
        eeaVar.o(k93Var);
        eeaVar.n(350L);
        un9 un9Var2 = new un9(activity, null);
        this.t0 = un9Var2;
        un9Var2.setItemAnimator(eeaVar);
        un9Var2.setPivotY(0.0f);
        un9Var2.setClipToPadding(false);
        un9Var2.setVerticalScrollBarEnabled(true);
        un9Var2.setInstantClick(true);
        if (uo6.a0) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        un9Var2.setVerticalScrollbarPosition(i6);
        bi6 bi6Var3 = new bi6(1, false);
        this.s0 = bi6Var3;
        un9Var2.setLayoutManager(bi6Var3);
        un9Var2.a2 = true;
        un9Var2.b2 = false;
        nt4 nt4Var3 = new nt4(activity, null);
        nt4Var3.setViewType(1);
        fea feaVar3 = new fea(lp3Var, activity, nt4Var3, (byte) 0);
        this.r0 = feaVar3;
        feaVar3.d.setText(uo6.M0(2131747736, null));
        feaVar3.e.setVisibility(8);
        feaVar3.setVisibility(8);
        feaVar3.addView(nt4Var3, 0);
        feaVar3.e(true, false);
        frameLayout3.addView(feaVar3);
        frameLayout3.addView(un9Var2);
        un9Var2.setEmptyView(feaVar3);
        gea geaVar = new gea(lp3Var, un9Var2, activity, this.N0, i3);
        this.u0 = geaVar;
        un9Var2.setAdapter(geaVar);
        un9Var2.setOnScrollListener(new hea(lp3Var, eq3Var, (byte) 0));
        un9Var2.J0(new ov9(lp3Var, (byte) 23));
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.x0 = frameLayout4;
        iea ieaVar = new iea(lp3Var);
        ieaVar.m = false;
        ieaVar.C = false;
        ieaVar.o(k93Var);
        ieaVar.n(350L);
        un9 un9Var3 = new un9(activity, null);
        this.A0 = un9Var3;
        un9Var3.setItemAnimator(ieaVar);
        un9Var3.setPivotY(0.0f);
        un9Var3.setVerticalScrollBarEnabled(true);
        un9Var3.setInstantClick(true);
        if (uo6.a0) {
            i7 = 1;
        } else {
            i7 = 2;
        }
        un9Var3.setVerticalScrollbarPosition(i7);
        bi6 bi6Var4 = new bi6(1, false);
        this.z0 = bi6Var4;
        un9Var3.setLayoutManager(bi6Var4);
        un9Var3.a2 = true;
        un9Var3.b2 = false;
        un9Var3.setClipToPadding(false);
        nt4 nt4Var4 = new nt4(activity, null);
        nt4Var4.setViewType(1);
        fea feaVar4 = new fea(lp3Var, activity, nt4Var4, (byte) 1);
        this.y0 = feaVar4;
        feaVar4.d.setText(uo6.M0(2131747736, null));
        feaVar4.e.setVisibility(8);
        feaVar4.setVisibility(8);
        feaVar4.addView(nt4Var4, 0);
        feaVar4.e(true, false);
        frameLayout4.addView(feaVar4);
        frameLayout4.addView(un9Var3);
        un9Var3.setEmptyView(feaVar4);
        jea jeaVar = new jea(lp3Var, un9Var3, activity, this.N0);
        this.B0 = jeaVar;
        un9Var3.setAdapter(jeaVar);
        un9Var3.setOnScrollListener(new hea(lp3Var, eq3Var, (byte) 1));
        un9Var3.J0(new ov9(lp3Var, (byte) 23));
        this.j0 = new zm9(bdaVar, true);
        oz8 oz8Var = new oz8(activity, eq3Var);
        this.v0 = oz8Var;
        ptc ptcVar = oz8Var.c;
        ptcVar.setClipToPadding(false);
        ptcVar.l(new kea(lp3Var, (byte) 0));
        ptcVar.J0(new ov9(lp3Var, (byte) 23));
        zp0 zp0Var = new zp0(lp3Var);
        this.c0 = zp0Var;
        setAdapter(zp0Var);
    }

    public static wx1 M(int i, qh7 qh7Var) {
        Bundle bundle = new Bundle();
        long E0 = qh7.E0(qh7Var.k);
        if (im3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (im3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat O0 = cq7.w1(k5.a(i).a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", qh7Var.i1());
        return new wx1(bundle);
    }

    public static void Q(FrameLayout frameLayout, un9 un9Var, int i, int i2, boolean z) {
        frameLayout.setClipToPadding(false);
        frameLayout.setPadding(0, i, 0, i2);
        if (z) {
            un9Var.y1(0, i, 0, i2);
        } else {
            un9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) un9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
    }

    public final void L() {
        if (this.w0) {
            int i = 0;
            this.w0 = false;
            S();
            e4d e4dVar = this.Q;
            if (e4dVar != null && e4dVar.getCurrentTabId() != 0) {
                this.Q.f(0, 0);
            }
            lea leaVar = this.h0;
            if (leaVar != null) {
                String str = this.Q0;
                int i2 = 0;
                while (true) {
                    ArrayList arrayList = this.G0;
                    if (i2 >= arrayList.size()) {
                        break;
                    } else if (((lq4) arrayList.get(i2)).d == 7) {
                        i = 1;
                        break;
                    } else {
                        i2++;
                    }
                }
                leaVar.T(i, str);
            }
        }
    }

    public final int N(int i) {
        int i2 = 0;
        while (true) {
            zp0 zp0Var = this.c0;
            ArrayList arrayList = (ArrayList) zp0Var.b;
            if (i2 < ((ArrayList) zp0Var.b).size()) {
                if (((rea) arrayList.get(i2)).a == 3 && ((rea) arrayList.get(i2)).b == i) {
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
        if (!yuc.h(i).p() && !cq7.w1(i).S3()) {
            for (qh7 qh7Var : this.F0.values()) {
                if (qh7Var.I0() != null && qh7Var.I0().size >= 157286400) {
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
        fea feaVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        long j3;
        boolean isEmpty = TextUtils.isEmpty(str);
        fea feaVar2 = this.f0;
        if (isEmpty) {
            feaVar2.e.setVisibility(8);
        } else {
            feaVar2.e.setVisibility(0);
            feaVar2.e.setText(uo6.a0(null, null, 2131747734, str));
        }
        lea leaVar = this.h0;
        np3 np3Var = leaVar.Y;
        if (np3Var != null) {
            j = np3Var.a();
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
            lq4 lq4Var = (lq4) arrayList.get(i2);
            byte b = lq4Var.d;
            if (b == 4) {
                TLObject tLObject = lq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j3 = ((TLRPC.User) tLObject).id;
                } else if ((tLObject instanceof TLRPC.Chat) && !fh2.Y((TLRPC.Chat) tLObject)) {
                    j3 = -((TLRPC.Chat) lq4Var.f).id;
                }
                j2 = j3;
            } else if (b == 6) {
                jq4 jq4Var = lq4Var.g;
                long j6 = jq4Var.b;
                j5 = jq4Var.c;
                j4 = j6;
            } else if (b == 7) {
                i3 = 1;
            }
            i2++;
        }
        jea jeaVar = this.B0;
        jeaVar.getClass();
        if (lr5.Y(str, null) == null) {
            L();
        }
        if (view == this.l0) {
            cq7.w1(this.N0).N0(0L);
            nea neaVar = this.p0;
            un9 un9Var = neaVar.d;
            ArrayList arrayList2 = neaVar.W;
            ArrayList arrayList3 = neaVar.X;
            ArrayList arrayList4 = neaVar.Y;
            hg3 hg3Var = neaVar.i0;
            neaVar.X();
            if (!TextUtils.equals(str, neaVar.h0)) {
                neaVar.h0 = str;
                cn.r(hg3Var);
                boolean isEmpty2 = TextUtils.isEmpty(neaVar.h0);
                ArrayList arrayList5 = neaVar.V;
                if (isEmpty2) {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    neaVar.O(true);
                    neaVar.g0++;
                    z9 = false;
                    neaVar.c0 = false;
                    neaVar.d0 = false;
                    neaVar.e0 = false;
                    neaVar.f0 = 0;
                    if (un9Var != null) {
                        un9Var.B0(0);
                    }
                } else {
                    arrayList5.clear();
                    arrayList4.clear();
                    arrayList3.clear();
                    arrayList2.clear();
                    cn.h3(hg3Var, 1000L);
                    neaVar.c0 = true;
                    neaVar.d0 = true;
                    neaVar.O(true);
                    if (un9Var != null) {
                        z9 = false;
                        un9Var.B0(0);
                    }
                }
                this.m0.b(this.T0, z9);
            }
            z9 = false;
            this.m0.b(this.T0, z9);
        } else if (view == this.q0) {
            gea geaVar = this.u0;
            un9 un9Var2 = geaVar.d;
            sq3 sq3Var = geaVar.l0;
            if (TextUtils.equals(str, geaVar.k0)) {
                z8 = false;
            } else {
                geaVar.k0 = str;
                cn.r(sq3Var);
                boolean isEmpty3 = TextUtils.isEmpty(geaVar.k0);
                ArrayList arrayList6 = geaVar.Z;
                if (isEmpty3) {
                    arrayList6.clear();
                    geaVar.O(true);
                    geaVar.j0++;
                    z8 = false;
                    geaVar.f0 = false;
                    geaVar.g0 = false;
                    geaVar.h0 = false;
                    geaVar.i0 = 0;
                    if (un9Var2 != null) {
                        un9Var2.B0(0);
                    }
                } else {
                    z8 = false;
                    arrayList6.clear();
                    cn.h3(sq3Var, 1000L);
                    geaVar.f0 = true;
                    geaVar.g0 = true;
                    geaVar.O(true);
                    if (un9Var2 != null) {
                        un9Var2.B0(0);
                    }
                }
            }
            this.r0.b(this.T0, z8);
            if (TextUtils.isEmpty(str)) {
                geaVar.W();
            }
        } else {
            oz8 oz8Var = this.v0;
            if (view == oz8Var) {
                ptc ptcVar = oz8Var.c;
                ArrayList arrayList7 = oz8Var.n;
                if (!TextUtils.equals(oz8Var.x, str)) {
                    if (oz8Var.O >= 0) {
                        ConnectionsManager.getInstance(oz8Var.b).cancelRequest(oz8Var.O, true);
                        oz8Var.O = -1;
                    }
                    oz8Var.w = false;
                    oz8Var.L.setLoading(false);
                    oz8Var.x = str;
                    if (TextUtils.isEmpty(str)) {
                        oz8Var.r = 0;
                        z7 = true;
                        oz8Var.P++;
                        oz8Var.s = false;
                        arrayList7.clear();
                        oz8Var.a(false);
                    } else {
                        z7 = true;
                        oz8Var.b(str);
                        oz8Var.r = 0;
                        oz8Var.P++;
                        oz8Var.s = false;
                        arrayList7.clear();
                    }
                    oz8Var.d();
                    ptcVar.B0(0);
                    ptcVar.j3.O(z7);
                }
            } else if (view == this.x0) {
                if (lr5.Y(str, null) != null) {
                    if (z) {
                        this.z0.g1(0, 0);
                    }
                    jeaVar.Z(str);
                    this.y0.b(this.T0, false);
                }
            } else if (view == this.d0) {
                int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                vp4 vp4Var = this.S0;
                if ((i4 == 0 && this.Y0 == 0 && j4 == 0 && j5 == 0) || j != 0) {
                    this.O0 = false;
                    leaVar.T(i3, str);
                    leaVar.E0 = this.R0;
                    vp4Var.animate().setListener(null).cancel();
                    vp4Var.i(null, false);
                    if (z) {
                        if (leaVar.H0 > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        feaVar2.e(!z5, false);
                        if (leaVar.H0 > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        feaVar2.e(z6, false);
                    } else if (!leaVar.M()) {
                        if (leaVar.H0 > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        feaVar2.e(z4, true);
                    }
                    if (z) {
                        vp4Var.setVisibility(8);
                    } else if (vp4Var.getVisibility() != 8) {
                        vp4Var.animate().alpha(0.0f).setListener(new k49(this, (byte) 14)).setDuration(150L).start();
                    }
                    vp4Var.setTag(null);
                    feaVar = feaVar2;
                } else {
                    boolean z10 = true;
                    vp4Var.setTag(1);
                    vp4Var.i(this.R0, false);
                    vp4Var.animate().setListener(null).cancel();
                    if (z) {
                        vp4Var.setVisibility(0);
                        vp4Var.setAlpha(1.0f);
                        z3 = z;
                    } else {
                        if (vp4Var.getVisibility() != 0) {
                            vp4Var.setVisibility(0);
                            vp4Var.setAlpha(0.0f);
                        } else {
                            z10 = z;
                        }
                        vp4Var.animate().alpha(1.0f).setDuration(150L).start();
                        z3 = z10;
                    }
                    feaVar = feaVar2;
                    this.S0.h(j2, this.Y0, j4, j5, null, i3, str, z3);
                    feaVar.setVisibility(8);
                }
                feaVar.b(this.T0, false);
                vp4Var.c.b(this.T0, false);
            } else {
                boolean z11 = i3;
                long j7 = j4;
                long j8 = j5;
                if (view instanceof vp4) {
                    vp4 vp4Var2 = (vp4) view;
                    if (j != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vp4Var2.setUseFromUserAsAvatar(z2);
                    vp4Var2.c.b(this.T0, false);
                    vp4Var2.h(j2, this.Y0, j7, j8, nq4.n3[((rea) ((ArrayList) this.c0.b).get(i)).b], z11, str, z);
                } else if (view instanceof gda) {
                    gda gdaVar = (gda) view;
                    gdaVar.a.b(this.T0, false);
                    gdaVar.O = str;
                    gdaVar.d(false);
                }
            }
        }
    }

    public final void R(boolean z) {
        tn9 tn9Var;
        tn9 tn9Var2;
        tn9 tn9Var3;
        int i;
        boolean z2;
        int i2;
        int i3;
        np3 np3Var;
        int i4;
        if (this.E0 != z) {
            eq3 eq3Var = this.P0;
            if (z) {
                if (!eq3Var.getActionBar().E()) {
                    if (!eq3Var.getActionBar().e("search_view_pager")) {
                        this.L0 = eq3Var.getActionBar().v("search_view_pager");
                        if (eq3Var.a0) {
                            ImageView imageView = new ImageView(getContext());
                            this.C0 = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            this.C0.setImageDrawable(new ag0(true));
                            f8c.s(this.C0, d7c.s8, null, PorterDuff.Mode.MULTIPLY);
                            ImageView imageView2 = this.C0;
                            int i5 = d7c.t8;
                            f8c.R(imageView2, d7c.d0(d7c.v0(null, i5, false), 1, -1), null, f8c.M(i5), null);
                            this.C0.setOnClickListener(new uy8(this, (byte) 24));
                            this.L0.addView(this.C0, eff.p(54, 54, 0.0f, 16));
                        }
                        ?? numberTextView = new NumberTextView(this.L0.getContext());
                        this.D0 = numberTextView;
                        numberTextView.setTextSize(18);
                        this.D0.setTypeface(cn.o());
                        pea peaVar = this.D0;
                        int i6 = d7c.s8;
                        ou9 ou9Var = new ou9((byte) 28);
                        ou9 ou9Var2 = new ou9((byte) 29);
                        int P = f8c.P(i6, -1, 0, 0.0f, null);
                        ou9Var2.a(P, peaVar);
                        z7c w = f8c.w(101, peaVar);
                        w.c(i6, -1, 0, 0.0f, null);
                        w.n = ou9Var;
                        w.o = ou9Var2;
                        w.m = false;
                        w.g = P;
                        s6 s6Var = this.L0;
                        pea peaVar2 = this.D0;
                        if (eq3Var.a0) {
                            i4 = 18;
                        } else {
                            i4 = 72;
                        }
                        s6Var.addView(peaVar2, eff.m(1.0f, 0, -1, i4, 0, 0));
                        this.D0.setOnTouchListener(new v72((byte) 19));
                        t7 g = this.L0.g(203, 2131230883, cn.M(54.0f), uo6.M0(2131754796, null));
                        this.H0 = g;
                        if (g.getIconView() != null) {
                            f8c.s(this.H0.getIconView(), i6, null, PorterDuff.Mode.SRC_IN);
                        }
                        this.I0 = this.L0.g(200, 2131232239, cn.M(54.0f), uo6.M0(2131754873, null));
                        this.J0 = this.L0.g(201, 2131232180, cn.M(54.0f), uo6.M0(2131750505, null));
                        this.K0 = this.L0.g(202, 2131232123, cn.M(54.0f), uo6.M0(2131751521, null));
                    }
                } else {
                    return;
                }
            }
            if (this.D0 != null) {
                lea leaVar = this.h0;
                if (leaVar != null && (np3Var = leaVar.Y) != null && np3Var.a() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.D0.getLayoutParams();
                if (eq3Var.a0) {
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
                pea peaVar3 = this.D0;
                peaVar3.setLayoutParams(peaVar3.getLayoutParams());
            }
            if (eq3Var.getActionBar().getBackButton() != null && (eq3Var.getActionBar().getBackButton().getDrawable() instanceof df7)) {
                ag0 ag0Var = new ag0(false);
                eq3Var.getActionBar().setBackButtonDrawable(ag0Var);
                ag0Var.setColorFilter(null);
            }
            this.E0 = z;
            HashMap hashMap = this.F0;
            if (z) {
                cn.x1(eq3Var.getParentActivity().getCurrentFocus());
                eq3Var.getActionBar().W(null, null);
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
            eq3Var.getActionBar().D();
            hashMap.clear();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if ((getChildAt(i7) instanceof vp4) && (tn9Var3 = ((vp4) getChildAt(i7)).d) != null) {
                    tn9Var3.f();
                }
                if (getChildAt(i7) instanceof gda) {
                    ((gda) getChildAt(i7)).d(true);
                }
            }
            vp4 vp4Var = this.S0;
            if (vp4Var != null && (tn9Var2 = vp4Var.d) != null) {
                tn9Var2.f();
            }
            SparseArray sparseArray = this.h;
            int size = sparseArray.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = (View) sparseArray.valueAt(i8);
                if ((view instanceof vp4) && (tn9Var = ((vp4) view).d) != null) {
                    tn9Var.f();
                }
            }
        }
    }

    public final void S() {
        this.c0.l();
        n(false);
        e4d e4dVar = this.Q;
        if (e4dVar != null) {
            e4dVar.b();
        }
    }

    @Override
    public final void a(txb txbVar, RectF rectF) {
        txbVar.b = true;
    }

    @Override
    public final boolean b(mp4 mp4Var) {
        return this.F0.containsKey(mp4Var);
    }

    @Override
    public final void c() {
        R(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.l3;
        boolean z = false;
        nea neaVar = this.p0;
        if (i == i3) {
            if (cq7.w1(this.N0).N0(0L) != null) {
                z = true;
            }
            this.m0.e(z, true);
            neaVar.X();
            neaVar.O(true);
        } else if (i != v28.A1 && i != v28.r) {
            if (i == v28.X0) {
                this.u0.O(true);
            } else if (i == v28.G5) {
                Object obj = objArr[0];
                jea jeaVar = this.B0;
                if (obj == jeaVar.W) {
                    jeaVar.O(true);
                }
            }
        } else {
            neaVar.X();
            neaVar.O(true);
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        View[] viewPages = getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                FrameLayout frameLayout = this.d0;
                un9 un9Var = null;
                if (view != null) {
                    if (view == frameLayout) {
                        un9Var = this.e0;
                    } else if (view == this.l0) {
                        un9Var = this.o0;
                    } else if (view == this.q0) {
                        un9Var = this.t0;
                    } else if (view == this.x0) {
                        un9Var = this.A0;
                    } else {
                        gda gdaVar = this.M0;
                        if (view == gdaVar) {
                            un9Var = gdaVar.b;
                        } else {
                            oz8 oz8Var = this.v0;
                            if (view == oz8Var) {
                                un9Var = oz8Var.c;
                            } else if (view instanceof vp4) {
                                un9Var = ((vp4) view).b;
                            }
                        }
                    }
                }
                if (un9Var != null) {
                    un0.a(un9Var, canvas, rectF, un9Var, this);
                }
                if (view == frameLayout) {
                    vp4 vp4Var = this.S0;
                    if (vp4Var.getVisibility() == 0) {
                        ew ewVar = vp4Var.b;
                        un0.a(ewVar, canvas, rectF, ewVar, this);
                    }
                }
            }
        }
    }

    @Override
    public final void g(qh7 qh7Var, View view, int i) {
        boolean z;
        int i2;
        int i3;
        mp4 mp4Var = new mp4(qh7Var.i1(), qh7.E0(qh7Var.k));
        HashMap hashMap = this.F0;
        if (hashMap.containsKey(mp4Var)) {
            hashMap.remove(mp4Var);
        } else if (hashMap.size() < 100) {
            hashMap.put(mp4Var, qh7Var);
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
                    f8c.x(this, animatedVectorDrawable, d7c.s8, null, PorterDuff.Mode.SRC_IN);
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
                        if (!((qh7) hashMap.get((mp4) it.next())).Q) {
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
        if (view instanceof zwa) {
            ((zwa) view).b(hashMap.containsKey(mp4Var), true);
        } else if (view instanceof e1b) {
            ((e1b) view).b(i, hashMap.containsKey(mp4Var), true);
        } else if (view instanceof cxa) {
            ((cxa) view).f(hashMap.containsKey(mp4Var), true);
        } else if (view instanceof vwa) {
            ((vwa) view).e(hashMap.containsKey(mp4Var), true);
        } else if (view instanceof r13) {
            ((r13) view).c(hashMap.containsKey(mp4Var), true);
        } else if (view instanceof am3) {
            ((am3) view).a0(hashMap.containsKey(mp4Var), true);
        }
    }

    public s6 getActionMode() {
        return this.L0;
    }

    public ArrayList<lq4> getCurrentSearchFilters() {
        return this.G0;
    }

    public gda getDownloadsContainer() {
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

    public n4d getTabsView() {
        return this.Q;
    }

    @Override
    public final void k(qh7 qh7Var) {
        this.P0.presentFragment(M(this.N0, qh7Var));
        R(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qqa qqaVar = this.b1;
        if (qqaVar != null) {
            qqaVar.a();
            this.b1 = null;
        }
        qqa qqaVar2 = new qqa(v28.f(this.N0), this);
        qqaVar2.b(v28.l3);
        qqaVar2.b(v28.A1);
        qqaVar2.b(v28.r);
        qqaVar2.b(v28.X0);
        qqaVar2.b(v28.G5);
        this.b1 = qqaVar2;
        this.k0 = true;
        nea neaVar = this.p0;
        if (neaVar != null) {
            neaVar.O(false);
        }
        gea geaVar = this.u0;
        if (geaVar != null) {
            geaVar.O(false);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        qqa qqaVar = this.b1;
        if (qqaVar != null) {
            qqaVar.a();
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

    public void setBlurredBackgroundDrawableFactory(jo0 jo0Var) {
        this.c1 = jo0Var;
    }

    public void setFilteredSearchViewDelegate(kp4 kp4Var) {
        this.R0 = kp4Var;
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
            if (getChildAt(i2) instanceof vp4) {
                ((vp4) getChildAt(i2)).c.b(i, z);
            } else if (getChildAt(i2) == this.d0) {
                this.f0.b(i, z);
                this.S0.c.b(i, z);
            } else if (getChildAt(i2) instanceof gda) {
                ((gda) getChildAt(i2)).a.b(i, z);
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
        e4d e4dVar = this.Q;
        if (e4dVar != null) {
            e4dVar.h(1.0f, i);
        }
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        boolean z;
        lea leaVar = this.h0;
        vp4 vp4Var = this.S0;
        if (i == 0) {
            if (vp4Var.getVisibility() == 0) {
                vp4Var.i(this.R0, false);
                leaVar.E0 = null;
            } else {
                vp4Var.i(null, false);
                kp4 kp4Var = this.R0;
                leaVar.E0 = kp4Var;
                if (kp4Var != null) {
                    ((kn3) kp4Var).h(false, null, leaVar.C0, leaVar.D0);
                }
            }
        } else if (view instanceof vp4) {
            if (i2 == 0 && vp4Var.getVisibility() != 0) {
                z = true;
            } else {
                z = false;
            }
            ((vp4) view).i(this.R0, z);
        }
        if (view2 instanceof vp4) {
            ((vp4) view2).i(null, false);
            return;
        }
        leaVar.E0 = null;
        vp4Var.i(null, false);
    }
}
