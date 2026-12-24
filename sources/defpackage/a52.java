package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public class a52 extends o00 implements f38, d01, hg4 {
    public final fp0 A0;
    public y52 A1;
    public boolean A2;
    public int A3;
    public boolean A4;
    public final os9 B0;
    public ab2 B1;
    public final j42 B2;
    public boolean B3;
    public File B4;
    public wx1 C0;
    public h72 C1;
    public Object C2;
    public float C3;
    public double[] C4;
    public final kp D0;
    public h72 D1;
    public boolean D2;
    public ValueAnimator D3;
    public boolean D4;
    public final kp E0;
    public qb2 E1;
    public final u32 E2;
    public int E3;
    public boolean E4;
    public final ImageView F0;
    public t72 F1;
    public final v32 F2;
    public int F3;
    public o1 F4;
    public final ud G0;
    public boolean G1;
    public final di6 G2;
    public boolean G3;
    public boolean G4;
    public final ImageView H0;
    public float H1;
    public final t42 H2;
    public RecyclerView H3;
    public ef H4;
    public final ud I0;
    public final o42[] I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public boolean J0;
    public final LongSparseArray J1;
    public final RadialProgressView J2;
    public int J3;
    public pe1 J4;
    public boolean K0;
    public o42 K1;
    public boolean K2;
    public int K3;
    public final z95 K4;
    public boolean L0;
    public o42 L1;
    public final kp L2;
    public int L3;
    public final cb5 L4;
    public int M0;
    public final io0 M1;
    public float M2;
    public RecyclerView M3;
    public final hb5 M4;
    public c N0;
    public final io0 N1;
    public int N2;
    public final x N3;
    public final ko0 N4;
    public int O0;
    public final w32 O1;
    public fi7 O2;
    public boolean O3;
    public final ud0 O4;
    public int P0;
    public final u32 P1;
    public boolean P2;
    public final int[] P3;
    public int P4;
    public boolean Q0;
    public final x32 Q1;
    public final int Q2;
    public final int[] Q3;
    public boolean R0;
    public final ImageView R1;
    public boolean R2;
    public final vn1 R3;
    public boolean S0;
    public final int[] S1;
    public boolean S2;
    public View S3;
    public boolean T0;
    public final u32 T1;
    public boolean T2;
    public final g42 T3;
    public k06 U0;
    public final c42 U1;
    public boolean U2;
    public g9b U3;
    public boolean V0;
    public final TextPaint V1;
    public boolean V2;
    public AnimatorSet V3;
    public final ag8 W0;
    public final RectF W1;
    public boolean W2;
    public jr1 W3;
    public rb2 X0;
    public final Paint X1;
    public boolean X2;
    public ValueAnimator X3;
    public m06 Y0;
    public AnimatorSet Y1;
    public boolean Y2;
    public int Y3;
    public boolean Z0;
    public long Z1;
    public int Z2;
    public int Z3;
    public boolean a1;
    public final t32 a2;
    public boolean a3;
    public boolean a4;
    public w62 b1;
    public final a42 b2;
    public boolean b3;
    public int b4;
    public h52 c1;
    public byte c2;
    public float c3;
    public int c4;
    public long d1;
    public si0 d2;
    public float d3;
    public final gc d4;
    public boolean e1;
    public boolean e2;
    public ValueAnimator e3;
    public final c00 e4;
    public final qa5 f1;
    public boolean f2;
    public int f3;
    public boolean f4;
    public final qa5 g1;
    public boolean g2;
    public u42 g3;
    public final Paint g4;
    public final s32 h1;
    public final float h2;
    public ia2 h3;
    public final ArrayList h4;
    public final Rect i1;
    public long i2;
    public final p00 i3;
    public int i4;
    public final ArrayList j1;
    public final a j2;
    public boolean j3;
    public float j4;
    public boolean k1;
    public final v4b k2;
    public final boolean k3;
    public final fp0 k4;
    public float l1;
    public final u72 l2;
    public boolean l3;
    public boolean l4;
    public final g42 m1;
    public boolean m2;
    public final ArrayList m3;
    public o42 m4;
    public final e n1;
    public e5b n2;
    public final Rect n3;
    public CharSequence n4;
    public final boolean o1;
    public final c5b o2;
    public boolean o3;
    public Runnable o4;
    public t02 p1;
    public final c5b p2;
    public int p3;
    public byte p4;
    public i01 q1;
    public final c5b q2;
    public final ArrayList q3;
    public int q4;
    public boolean r1;
    public final c5b r2;
    public final w42 r3;
    public final RectF r4;
    public final ChatAttachAlertPhotoLayout s1;
    public AnimatorSet s2;
    public View[] s3;
    public final RectF s4;
    public n62 t1;
    public final t7 t2;
    public boolean t3;
    public boolean t4;
    public k52 u1;
    public final fv7 u2;
    public boolean u3;
    public float u4;
    public final fp0 v0;
    public va2 v1;
    public final t7 v2;
    public boolean v3;
    public boolean v4;
    public final fp0 w0;
    public va2 w1;
    public ws5 w2;
    public final ut0 w3;
    public boolean w4;
    public final fp0 x0;
    public h82 x1;
    public final t7 x2;
    public o42 x3;
    public boolean x4;
    public final fp0 y0;
    public g72 y1;
    public final a01 y2;
    public boolean y3;
    public f82 y4;
    public final fp0 z0;
    public v92 z1;
    public final t7 z2;
    public int z3;
    public boolean z4;

    public a52(Context context, e eVar, boolean z, boolean z2, boolean z3, final h8c h8cVar) {
        super(context, h8cVar);
        ko0 ko0Var;
        ko0 ko0Var2;
        y95 y95Var;
        lb5 lb5Var;
        lb5 lb5Var2;
        z95 z95Var;
        boolean z4;
        int i;
        js jsVar;
        int M;
        m93 m93Var = m93.h;
        this.v0 = new fp0(0, this, m93Var, 380L, false);
        this.w0 = new fp0(1, this, m93Var, 380L, false);
        this.x0 = new fp0(2, this, m93Var, 380L, false);
        this.y0 = new fp0(3, this, m93Var, 380L, false);
        this.z0 = new fp0(4, this, m93Var, 380L, true);
        this.A0 = new fp0(5, this, m93Var, 320L, false);
        os9 os9Var = new os9(new d32(this, (byte) 1), m93Var, 380L);
        this.B0 = os9Var;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.T0 = false;
        this.i1 = new Rect();
        this.j1 = new ArrayList();
        this.l1 = 0.0f;
        this.m1 = new g42(this, (byte) 0);
        this.r1 = false;
        o42[] o42VarArr = new o42[14];
        this.I1 = o42VarArr;
        this.J1 = new LongSparseArray();
        this.S1 = new int[2];
        TextPaint textPaint = new TextPaint(1);
        this.V1 = textPaint;
        this.W1 = new RectF();
        this.X1 = new Paint(1);
        this.g2 = true;
        this.h2 = 1.0f;
        n4a n4aVar = new n4a(this, (byte) 21);
        this.m2 = true;
        this.I2 = false;
        this.K2 = false;
        int i2 = hwc.w0;
        this.Q2 = i2;
        this.R2 = true;
        this.S2 = true;
        this.T2 = true;
        this.U2 = true;
        this.V2 = true;
        this.W2 = true;
        this.X2 = true;
        this.Z2 = -1;
        this.a3 = true;
        this.f3 = cn.M(85.0f);
        this.i3 = new p00();
        new Paint(1);
        this.l3 = false;
        ArrayList arrayList = new ArrayList();
        this.m3 = arrayList;
        Rect rect = new Rect();
        this.n3 = rect;
        this.q3 = new ArrayList();
        this.r3 = new Object();
        this.w3 = new ut0(this, (byte) 4);
        this.C3 = 1.0f;
        fxd fxdVar = new fxd(this, (byte) 18);
        this.N3 = new x(this, (byte) 17);
        this.P3 = new int[2];
        this.Q3 = new int[2];
        this.R3 = new vn1(this, (byte) 3);
        this.T3 = new g42(this, (byte) 1);
        this.b4 = Integer.MAX_VALUE;
        this.c4 = Integer.MIN_VALUE;
        this.d4 = new gc(this, (byte) 5);
        this.g4 = new Paint();
        this.h4 = new ArrayList();
        this.k4 = new fp0(6, this, m93.f, 180L, false);
        this.r4 = new RectF();
        this.s4 = new RectF();
        this.u4 = Float.NaN;
        this.w4 = true;
        this.x4 = false;
        this.G4 = false;
        this.I4 = false;
        hb5 hb5Var = new hb5();
        this.M4 = hb5Var;
        hb5Var.a(l8c.u0(l8c.X5, this.a));
        this.e.G.add(new ia5(hb5Var, new d32(this, (byte) 10)));
        if (Build.VERSION.SDK_INT >= 31 && yxa.f()) {
            z95 z95Var2 = new z95();
            this.K4 = z95Var2;
            lb5 lb5Var3 = new lb5(hb5Var);
            lb5Var3.f = hb5Var;
            lb5Var3.h = z95Var2.d(2);
            lb5Var = new lb5(null);
            lb5Var.f = hb5Var;
            lb5Var.h = z95Var2.d(3);
            y95 d = z95Var2.d(1);
            this.L4 = d;
            ko0Var = new ko0(lb5Var3, lb5Var, hb5Var);
            this.N4 = ko0Var;
            ko0Var.k = true;
            if (ol6.e(262144)) {
                M = cn.M(8.0f);
            } else {
                M = cn.M(48.0f);
            }
            ko0Var.d = M;
            ko0Var.e = M;
            ko0Var2 = new ko0(lb5Var, lb5Var, hb5Var);
            z95Var = z95Var2;
            ko0Var2.k = true;
            int M2 = cn.M(48.0f);
            ko0Var2.d = M2;
            ko0Var2.e = M2;
            y95Var = d;
            lb5Var2 = lb5Var3;
        } else {
            this.K4 = null;
            jb5 jb5Var = jb5.a;
            this.L4 = jb5Var;
            ko0Var = new ko0(hb5Var, hb5Var, hb5Var);
            this.N4 = ko0Var;
            ko0Var2 = new ko0(hb5Var, hb5Var, hb5Var);
            y95Var = jb5Var;
            lb5Var = null;
            lb5Var2 = null;
            z95Var = null;
        }
        this.O4 = new ud0(this, (byte) 4);
        this.e4 = new c00(this.s, this.r);
        this.i4 = l8c.u0(l8c.b5, this.a);
        this.k3 = z;
        if ((eVar instanceof yx1) && eVar.isInBubbleMode()) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.o1 = z4;
        this.I = new OvershootInterpolator(0.7f);
        this.n1 = eVar;
        this.x = this;
        j38.f(i2).b(this, j38.V0);
        j38.f(i2).b(this, j38.f5);
        j38.f(i2).b(this, j38.o5);
        j38.f(i2).b(this, j38.H1);
        arrayList.add(rect);
        j42 j42Var = new j42(this, context);
        this.B2 = j42Var;
        j42Var.setDelegate(new k42(this));
        this.d = j42Var;
        j42Var.addOnAttachStateChangeListener(new ke(this, (byte) 6));
        this.d.setWillNotDraw(false);
        this.d.setClipChildren(false);
        this.d.setClipToPadding(false);
        j42 j42Var2 = this.d;
        int i3 = this.w;
        j42Var2.setPadding(i3, 0, i3, 0);
        a aVar = new a(context, h8cVar);
        this.j2 = aVar;
        aVar.g1 = true;
        aVar.setForcedMenuWidth(cn.M(46.0f));
        aVar.setBackButtonDrawable(new ag0(false));
        int i4 = l8c.d5;
        n9c.l(aVar, 1, i4, h8cVar);
        lb5 lb5Var4 = lb5Var;
        int i5 = l8c.C5;
        n9c.l(aVar, 3, i5, h8cVar);
        n9c.l(aVar, 5, i4, h8cVar);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new l42(this, (byte) 0));
        v4b v4bVar = new v4b(context, h8cVar);
        this.k2 = v4bVar;
        ko0 ko0Var3 = ko0Var;
        v4bVar.setBackButtonDrawable(new ag0(false));
        v4bVar.setTitleGlass(true);
        v4bVar.setAlpha(0.0f);
        v4bVar.setVisibility(4);
        v4bVar.setMenuOverlayProvider(new si0(this, (byte) 1));
        this.l2 = new u72(aVar, v4bVar, n4aVar);
        v4bVar.setActionBarMenuOnItemClick(new l42(this, (byte) 1));
        c5b a = v4bVar.E().a(-100, 2131231253);
        this.o2 = a;
        a.setContentDescription(xo6.M0(2131754834, null));
        a.Y(false, false);
        b5b menu = v4bVar.getMenu();
        fv7 fv7Var = new fv7();
        this.u2 = fv7Var;
        menu.getClass();
        c5b b = menu.b(-101, 0, null, fv7Var, cn.M(48.0f), null);
        this.p2 = b;
        b.setContentDescription(xo6.M0(2131754834, null));
        b.Y(false, false);
        c5b a2 = v4bVar.getMenu().a(-102, 2131232517);
        this.q2 = a2;
        a2.setContentDescription(xo6.M0(2131745395, null));
        a2.Y(false, false);
        c5b a3 = v4bVar.getMenu().a(-103, 2131231253);
        this.r2 = a3;
        a3.setContentDescription(xo6.M0(2131754834, null));
        a3.Y(false, false);
        v1();
        lb5 lb5Var5 = lb5Var2;
        jb5 jb5Var2 = y95Var;
        ko0 ko0Var4 = ko0Var2;
        t7 t7Var = new t7(context, null, 0, l8c.u0(i4, this.a), false, h8cVar);
        this.t2 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(2131231253);
        t7Var.setContentDescription(xo6.M0(2131754834, null));
        t7Var.setVisibility(4);
        t7Var.setAlpha(0.0f);
        t7Var.setScaleX(0.6f);
        t7Var.setScaleY(0.6f);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new d32(this, (byte) 11));
        t7Var.setAdditionalYOffset(cn.M(72.0f));
        t7Var.setTranslationX(cn.M(1.0f));
        l4a d0 = l8c.d0(l8c.u0(i5, this.a), 6, -1);
        j9c M3 = n9c.M(i5);
        t7Var.setBackground(d0);
        n9c.j(t7Var, d0, null, M3, h8cVar);
        t7 t7Var2 = new t7(context, null, 0, l8c.u0(i4, this.a), false, h8cVar);
        this.v2 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(new fv7());
        t7Var2.setContentDescription(xo6.M0(2131754834, null));
        t7Var2.setVisibility(8);
        t7Var2.setAlpha(0.0f);
        t7Var2.setScaleX(0.6f);
        t7Var2.setScaleY(0.6f);
        t7Var2.setAdditionalYOffset(cn.M(72.0f));
        t7Var2.setTranslationX(-cn.M(3.0f));
        l4a d02 = l8c.d0(l8c.u0(i5, this.a), 6, -1);
        j9c M4 = n9c.M(i5);
        t7Var2.setBackground(d02);
        n9c.j(t7Var2, d02, null, M4, h8cVar);
        t7Var2.setOnClickListener(new View.OnClickListener(this) {
            public final a52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                u52 u52Var;
                int i6;
                byte b2 = r2;
                a52 a52Var = this.b;
                switch (b2) {
                    case 0:
                        long j = a52Var.i2;
                        if (j < 0 && (u52Var = (u52) a52Var.J1.get(-j)) != null) {
                            my0 webViewContainer = u52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = a52Var.k1;
                        if (!z5) {
                            a52Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = a52Var.k1;
                        if (z6) {
                            a52Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        a52Var.H0();
                        return;
                    default:
                        if (a52Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
                            chatAttachAlertPhotoLayout.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof a27) {
                                        a27 a27Var = (a27) entry.getValue();
                                        if (a27Var.d()) {
                                            a27Var.O = Boolean.valueOf(i0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout.T.getChildAt(i7);
                                                if (childAt instanceof yo8) {
                                                    yo8 yo8Var = (yo8) childAt;
                                                    if (yo8Var.getPhotoEntry() == a27Var) {
                                                        yo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout.X0();
                            }
                            a52Var.r1(true);
                            c5b c5bVar = a52Var.p2;
                            v4b v4bVar2 = a52Var.k2;
                            ws5 ws5Var = a52Var.w2;
                            if (ws5Var != null) {
                                ws5Var.f(true);
                            }
                            ws5 ws5Var2 = new ws5(a52Var.getContext(), 1);
                            a52Var.w2 = ws5Var2;
                            if (!i0) {
                                i6 = 2131748468;
                            } else {
                                i6 = 2131748469;
                            }
                            ws5Var2.v(cn.W2(xo6.M0(i6, null)));
                            a52Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            a52Var.w2.q(1.0f, -((a52Var.d.getWidth() - ((c5bVar.getWidth() / 2.0f) + (c5bVar.getX() + (v4bVar2.getMenu().getTranslationX() + v4bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            a52Var.w2.setTranslationY(((v4bVar2.getTranslationY() + a52Var.i3.f) + a52Var.N0()) - cn.M(54.0f));
                            ws5 ws5Var3 = a52Var.w2;
                            ws5Var3.u0 = new c12(a52Var, ws5Var2, (byte) 5);
                            a52Var.d.addView(ws5Var3, mgf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            a52Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        if (eVar != null) {
            t7 t7Var3 = new t7(context, null, 0, l8c.u0(i4, this.a), false, h8cVar);
            this.x2 = t7Var3;
            t7Var3.setLongClickEnabled(false);
            t7Var3.setIcon(2131232517);
            t7Var3.setContentDescription(xo6.M0(2131745395, null));
            t7Var3.setVisibility(4);
            t7Var3.setAlpha(0.0f);
            t7Var3.setTranslationX(-cn.M(42.0f));
            l4a d03 = l8c.d0(l8c.u0(i5, this.a), 6, -1);
            j9c M5 = n9c.M(i5);
            t7Var3.setBackground(d03);
            n9c.j(t7Var3, d03, null, M5, h8cVar);
            t7Var3.setOnClickListener(new x6((byte) 2, this, z2));
        }
        t7 t7Var4 = new t7(context, null, 0, l8c.u0(i4, this.a), false, h8cVar);
        this.z2 = t7Var4;
        t7Var4.setLongClickEnabled(false);
        t7Var4.setIcon(2131231253);
        t7Var4.setContentDescription(xo6.M0(2131754834, null));
        t7Var4.setVisibility(8);
        l4a d04 = l8c.d0(l8c.u0(i5, this.a), 3, -1);
        j9c M6 = n9c.M(i5);
        t7Var4.setBackground(d04);
        n9c.j(t7Var4, d04, null, M6, h8cVar);
        t7Var4.e(1, 2131232059, xo6.M0(2131744327, null)).setOnClickListener(new View.OnClickListener(this) {
            public final a52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yx1 yx1Var;
                byte b2 = r3;
                h8c h8cVar2 = h8cVar;
                final a52 a52Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        a52Var.k2.x(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = a52Var.n1;
                        r0.U1(null, eVar2, h8cVar2);
                        PhotoViewer.r0().V1(a52Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i6 = a52Var.Z2;
                        boolean z7 = a52Var.a3;
                        r02.h = i6;
                        r02.n = z7;
                        if (!a52Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            a52Var.j(a52Var.b.findFocus());
                        }
                        File w = bsb.w(a52Var.Q2, "webp");
                        Point point = cn.q;
                        int i7 = point.x;
                        int i8 = point.y;
                        if (i7 > 1080 || i8 > 1080) {
                            float min = Math.min(i7, i8) / 1080.0f;
                            i7 = (int) (i7 * min);
                            i8 = (int) (i8 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            tk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        a27 a27Var = new a27(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(a27Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        r32 r32Var = new r32(a52Var, a27Var);
                        if (eVar2 instanceof yx1) {
                            yx1Var = (yx1) eVar2;
                        } else {
                            yx1Var = null;
                        }
                        r03.p1(arrayList2, 0, 11, false, r32Var, yx1Var);
                        if (a52Var.K0) {
                            PhotoViewer.r0().V(null, null, true, a52Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        x32 x32Var = a52Var.Q1;
                        if (x32Var != null) {
                            pq7.f1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(a52Var.getContext(), h8cVar2);
                            a1Var.l1(x32Var.getText());
                            a1Var.d2 = new kyc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    a52 a52Var2 = a52Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            a42 a42Var = a52Var2.b2;
                                            a42Var.setText(charSequence);
                                            a42Var.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            x32 x32Var2 = a52Var2.Q1;
                                            x32Var2.setText(charSequence);
                                            x32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = a52Var.d1;
                            if (a52Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new j32(a52Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        a42 a42Var = a52Var.b2;
                        if (a42Var != null) {
                            pq7.f1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(a52Var.getContext(), h8cVar2);
                            a1Var2.l1(a42Var.getText());
                            a1Var2.d2 = new kyc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    a52 a52Var2 = a52Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            a42 a42Var2 = a52Var2.b2;
                                            a42Var2.setText(charSequence);
                                            a42Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            x32 x32Var2 = a52Var2.Q1;
                                            x32Var2.setText(charSequence);
                                            x32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = a52Var.d1;
                            if (a52Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new j32(a52Var, (byte) 0));
                            a1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        t7Var4.setMenuYOffset(cn.M(-12.0f));
        t7Var4.setAdditionalXOffset(cn.M(12.0f));
        a01 a01Var = new a01((byte) 2, context, this);
        this.y2 = a01Var;
        a01Var.setTextSize(1, 16.0f);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = new ChatAttachAlertPhotoLayout(this, context, z, z3, h8cVar);
        this.s1 = chatAttachAlertPhotoLayout;
        o42VarArr[0] = chatAttachAlertPhotoLayout;
        chatAttachAlertPhotoLayout.setTranslationX(0.0f);
        this.K1 = chatAttachAlertPhotoLayout;
        this.i2 = 1L;
        this.d.addView(chatAttachAlertPhotoLayout, mgf.c(-1.0f, -1));
        s32 s32Var = new s32(this, context, (byte) 0);
        this.h1 = s32Var;
        this.d.addView(s32Var, mgf.g());
        t32 t32Var = new t32(context);
        this.a2 = t32Var;
        this.d.addView(t32Var, mgf.e(-1, -2, 55));
        this.d.addView(aVar, mgf.c(-2.0f, -1));
        this.d.addView(v4bVar, mgf.c(-2.0f, -1));
        u32 u32Var = new u32(this, context, (byte) 0);
        this.E2 = u32Var;
        v32 v32Var = new v32(this, context);
        this.F2 = v32Var;
        v32Var.setClipChildren(true);
        v32Var.setClipToPadding(false);
        t42 t42Var = new t42(this, context);
        this.H2 = t42Var;
        v32Var.setAdapter(t42Var);
        di6 di6Var = new di6(0, false);
        this.G2 = di6Var;
        v32Var.setLayoutManager(di6Var);
        v32Var.setVerticalScrollBarEnabled(false);
        v32Var.setHorizontalScrollBarEnabled(false);
        v32Var.setItemAnimator(null);
        v32Var.setLayoutAnimation(null);
        n9c.l(v32Var, 21, l8c.u5, h8cVar);
        v32Var.C2 = true;
        v32Var.setOverScrollMode(2);
        ka5 ka5Var = this.e;
        ko0Var3.j = ka5Var;
        ko0Var4.j = ka5Var;
        qa5 a4 = zi0.a(ka5Var, jb5Var2, hb5Var, s32Var);
        this.f1 = a4;
        qa5 c = zi0.c(this.e, jb5Var2, hb5Var, s32Var, cn.M(72.0f), cn.M(96.0f), cn.M(80.0f));
        this.g1 = c;
        a4.setAlpha(0);
        c.setAlpha(0);
        io0 c2 = ko0Var3.c(u32Var, fie.g(h8cVar), false);
        c2.s(cn.M(28.0f));
        c2.r(cn.M(7.0f));
        u32Var.setBackground(c2);
        v32Var.setPadding(cn.M(11.0f), cn.M(11.0f), cn.M(11.0f), cn.M(11.0f));
        v32Var.setClipToOutline(true);
        tk tkVar = d5d.a;
        v32Var.setOutlineProvider(new b5d(cn.M(11.0f), cn.M(28.0f)));
        v32Var.setImportantForAccessibility(1);
        u32Var.addView(v32Var, mgf.g());
        this.d.addView(u32Var, mgf.e(-1, 70, 81));
        v32Var.setOnItemClickListener(new k0(this, h8cVar, (byte) 8));
        v32Var.setOnItemLongClickListener(new d32(this, (byte) 2));
        kp kpVar = new kp(context, true, false, true);
        this.L2 = kpVar;
        kpVar.setVisibility(8);
        kpVar.setAlpha(0.0f);
        kpVar.setGravity(17);
        kpVar.setTypeface(cn.o());
        int M7 = cn.M(16.0f);
        kpVar.setPadding(M7, 0, M7, 0);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setOnClickListener(new View.OnClickListener(this) {
            public final a52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                u52 u52Var;
                int i6;
                byte b2 = r2;
                a52 a52Var = this.b;
                switch (b2) {
                    case 0:
                        long j = a52Var.i2;
                        if (j < 0 && (u52Var = (u52) a52Var.J1.get(-j)) != null) {
                            my0 webViewContainer = u52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = a52Var.k1;
                        if (!z5) {
                            a52Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = a52Var.k1;
                        if (z6) {
                            a52Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        a52Var.H0();
                        return;
                    default:
                        if (a52Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = a52Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof a27) {
                                        a27 a27Var = (a27) entry.getValue();
                                        if (a27Var.d()) {
                                            a27Var.O = Boolean.valueOf(i0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i7);
                                                if (childAt instanceof yo8) {
                                                    yo8 yo8Var = (yo8) childAt;
                                                    if (yo8Var.getPhotoEntry() == a27Var) {
                                                        yo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            a52Var.r1(true);
                            c5b c5bVar = a52Var.p2;
                            v4b v4bVar2 = a52Var.k2;
                            ws5 ws5Var = a52Var.w2;
                            if (ws5Var != null) {
                                ws5Var.f(true);
                            }
                            ws5 ws5Var2 = new ws5(a52Var.getContext(), 1);
                            a52Var.w2 = ws5Var2;
                            if (!i0) {
                                i6 = 2131748468;
                            } else {
                                i6 = 2131748469;
                            }
                            ws5Var2.v(cn.W2(xo6.M0(i6, null)));
                            a52Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            a52Var.w2.q(1.0f, -((a52Var.d.getWidth() - ((c5bVar.getWidth() / 2.0f) + (c5bVar.getX() + (v4bVar2.getMenu().getTranslationX() + v4bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            a52Var.w2.setTranslationY(((v4bVar2.getTranslationY() + a52Var.i3.f) + a52Var.N0()) - cn.M(54.0f));
                            ws5 ws5Var3 = a52Var.w2;
                            ws5Var3.u0 = new c12(a52Var, ws5Var2, (byte) 5);
                            a52Var.d.addView(ws5Var3, mgf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            a52Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        this.d.addView(kpVar, mgf.e(-1, 48, 83));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J2 = radialProgressView;
        radialProgressView.setSize(cn.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.1f);
        radialProgressView.setScaleY(0.1f);
        radialProgressView.setVisibility(8);
        this.d.addView(radialProgressView, mgf.d(28, 28.0f, 85, 0.0f, 0.0f, 10.0f, 10.0f));
        ImageView imageView = new ImageView(context);
        this.R1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i6 = l8c.t6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView, i6, h8cVar, mode);
        imageView.setImageResource(2131231851);
        imageView.setVisibility(8);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final a52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                u52 u52Var;
                int i62;
                byte b2 = r2;
                a52 a52Var = this.b;
                switch (b2) {
                    case 0:
                        long j = a52Var.i2;
                        if (j < 0 && (u52Var = (u52) a52Var.J1.get(-j)) != null) {
                            my0 webViewContainer = u52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = a52Var.k1;
                        if (!z5) {
                            a52Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = a52Var.k1;
                        if (z6) {
                            a52Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        a52Var.H0();
                        return;
                    default:
                        if (a52Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = a52Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof a27) {
                                        a27 a27Var = (a27) entry.getValue();
                                        if (a27Var.d()) {
                                            a27Var.O = Boolean.valueOf(i0);
                                            for (int i7 = 0; i7 < chatAttachAlertPhotoLayout2.T.getChildCount(); i7++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i7);
                                                if (childAt instanceof yo8) {
                                                    yo8 yo8Var = (yo8) childAt;
                                                    if (yo8Var.getPhotoEntry() == a27Var) {
                                                        yo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            a52Var.r1(true);
                            c5b c5bVar = a52Var.p2;
                            v4b v4bVar2 = a52Var.k2;
                            ws5 ws5Var = a52Var.w2;
                            if (ws5Var != null) {
                                ws5Var.f(true);
                            }
                            ws5 ws5Var2 = new ws5(a52Var.getContext(), 1);
                            a52Var.w2 = ws5Var2;
                            if (!i0) {
                                i62 = 2131748468;
                            } else {
                                i62 = 2131748469;
                            }
                            ws5Var2.v(cn.W2(xo6.M0(i62, null)));
                            a52Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            a52Var.w2.q(1.0f, -((a52Var.d.getWidth() - ((c5bVar.getWidth() / 2.0f) + (c5bVar.getX() + (v4bVar2.getMenu().getTranslationX() + v4bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            a52Var.w2.setTranslationY(((v4bVar2.getTranslationY() + a52Var.i3.f) + a52Var.N0()) - cn.M(54.0f));
                            ws5 ws5Var3 = a52Var.w2;
                            ws5Var3.u0 = new c12(a52Var, ws5Var2, (byte) 5);
                            a52Var.d.addView(ws5Var3, mgf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            a52Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        u32 u32Var2 = new u32(this, context, (byte) 1);
        this.P1 = u32Var2;
        w32 w32Var = new w32(this, context);
        this.O1 = w32Var;
        u32Var2.addView(w32Var, mgf.e(-1, -1, 119));
        io0 c3 = ko0Var4.c(j42Var, fie.o(h8cVar), false);
        this.M1 = c3;
        c3.X = true;
        c3.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
        c3.v(cn.M(32.0f));
        c3.V.g = 0.4f;
        c3.o();
        io0 c4 = ko0Var3.c(w32Var, fie.o(h8cVar), false);
        this.N1 = c4;
        c4.s(cn.M(22.0f));
        c4.r(cn.M(7.0f));
        w32Var.setPadding(cn.M(7.0f), cn.M(5.0f), cn.M(7.0f), cn.M(5.0f));
        u32Var2.setWillNotDraw(false);
        u32Var2.setVisibility(4);
        u32Var2.setAlpha(0.0f);
        this.d.addView(u32Var2, mgf.e(-1, -2, 83));
        u32Var2.setOnTouchListener(new s8((byte) 28));
        kp kpVar2 = new kp(context, false, false, false);
        this.D0 = kpVar2;
        kpVar2.setAllowCancel(true);
        kpVar2.setScaleProperty(0.6f);
        kpVar2.setVisibility(8);
        kpVar2.setTextSize(cn.M(15.0f));
        int i7 = l8c.s6;
        n9c.U(kpVar2, i7, h8cVar);
        kpVar2.setTypeface(cn.o());
        kpVar2.setGravity(17);
        w32Var.addView(kpVar2, mgf.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 50.0f));
        ImageView imageView2 = new ImageView(context);
        this.F0 = imageView2;
        ud udVar = new ud(context);
        this.G0 = udVar;
        imageView2.setImageDrawable(udVar);
        imageView2.setScaleType(scaleType);
        int i8 = l8c.Fl;
        PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView2, i8, h8cVar, mode2);
        int i9 = l8c.c6;
        l4a d05 = l8c.d0(l8c.u0(i9, this.a), 1, cn.M(16.0f));
        j9c M8 = n9c.M(i9);
        imageView2.setBackground(d05);
        n9c.j(imageView2, d05, null, M8, h8cVar);
        w32Var.addView(imageView2, mgf.d(44, 44.0f, 53, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView2.setContentDescription(xo6.M0(2131755003, null));
        anf.a(imageView2);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final a52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yx1 yx1Var;
                byte b2 = r3;
                h8c h8cVar2 = h8cVar;
                final a52 a52Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        a52Var.k2.x(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = a52Var.n1;
                        r0.U1(null, eVar2, h8cVar2);
                        PhotoViewer.r0().V1(a52Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = a52Var.Z2;
                        boolean z7 = a52Var.a3;
                        r02.h = i62;
                        r02.n = z7;
                        if (!a52Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            a52Var.j(a52Var.b.findFocus());
                        }
                        File w = bsb.w(a52Var.Q2, "webp");
                        Point point = cn.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            tk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        a27 a27Var = new a27(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(a27Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        r32 r32Var = new r32(a52Var, a27Var);
                        if (eVar2 instanceof yx1) {
                            yx1Var = (yx1) eVar2;
                        } else {
                            yx1Var = null;
                        }
                        r03.p1(arrayList2, 0, 11, false, r32Var, yx1Var);
                        if (a52Var.K0) {
                            PhotoViewer.r0().V(null, null, true, a52Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        x32 x32Var = a52Var.Q1;
                        if (x32Var != null) {
                            pq7.f1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(a52Var.getContext(), h8cVar2);
                            a1Var.l1(x32Var.getText());
                            a1Var.d2 = new kyc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    a52 a52Var2 = a52Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            a42 a42Var2 = a52Var2.b2;
                                            a42Var2.setText(charSequence);
                                            a42Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            x32 x32Var2 = a52Var2.Q1;
                                            x32Var2.setText(charSequence);
                                            x32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = a52Var.d1;
                            if (a52Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new j32(a52Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        a42 a42Var = a52Var.b2;
                        if (a42Var != null) {
                            pq7.f1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(a52Var.getContext(), h8cVar2);
                            a1Var2.l1(a42Var.getText());
                            a1Var2.d2 = new kyc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    a52 a52Var2 = a52Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            a42 a42Var2 = a52Var2.b2;
                                            a42Var2.setText(charSequence);
                                            a42Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            x32 x32Var2 = a52Var2.Q1;
                                            x32Var2.setText(charSequence);
                                            x32Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = a52Var.d1;
                            if (a52Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new j32(a52Var, (byte) 0));
                            a1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.6f);
        imageView2.setScaleY(0.6f);
        this.O0 = pq7.v1(hwc.w0).I0();
        x32 x32Var = new x32(this, context, j42Var, h8cVar);
        this.Q1 = x32Var;
        x32Var.N = true;
        x32Var.setKeyboardHost(fxdVar);
        x32Var.setHint(xo6.M0(2131754447, "AddCaption"));
        x32Var.v();
        x32Var.getEditText().setLayoutParams(mgf.d(-1, -1.0f, 19, 48.0f, 0.0f, 36.0f, 0.0f));
        x32Var.getEditText().addTextChangedListener(new y32(this, (byte) 0));
        w32Var.addView(x32Var, mgf.d(-1, -2.0f, 83, 0.0f, 0.0f, 84.0f, 0.0f));
        w32Var.setClipChildren(false);
        u32Var2.setClipChildren(false);
        x32Var.setClipChildren(false);
        t32Var.setPadding(cn.M(10.0f), cn.M(2.0f), cn.M(10.0f), cn.M(10.0f));
        t32Var.setWillNotDraw(false);
        a42 a42Var = new a42(this, context, j42Var, h8cVar);
        this.b2 = a42Var;
        a42Var.N = true;
        a42Var.setKeyboardHost(fxdVar);
        a42Var.getEditText().addTextChangedListener(new b42(this, eVar));
        a42Var.getEditText().setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
        a42Var.getEditText().setLayoutParams(mgf.d(-1, -1.0f, 19, 48.0f, 0.0f, 96.0f, 0.0f));
        a42Var.getEditText().setTextSize(1, 17.0f);
        a42Var.getEmojiButton().setLayoutParams(mgf.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        a42Var.setHint(xo6.M0(2131754447, "AddCaption"));
        t32Var.addView(a42Var, mgf.e(-1, -2, 119));
        t32Var.setAlpha(0.0f);
        t32Var.setVisibility(8);
        x32Var.addView(imageView, mgf.d(40, 40.0f, 85, 0.0f, 0.0f, 0.0f, 4.0f));
        io0 c5 = ko0Var3.c(t32Var, fie.o(h8cVar), false);
        c5.s(cn.M(22.0f));
        c5.r(cn.M(7.0f));
        t32Var.setBackground(c5);
        t32Var.setPadding(cn.M(11.0f), cn.M(9.0f), cn.M(11.0f), cn.M(9.0f));
        kp kpVar3 = new kp(context, false, false, false);
        this.E0 = kpVar3;
        kpVar3.setScaleProperty(0.6f);
        kpVar3.setVisibility(8);
        kpVar3.setTextSize(cn.M(15.0f));
        n9c.U(kpVar3, i7, h8cVar);
        kpVar3.setTypeface(cn.o());
        kpVar3.setGravity(17);
        kpVar3.setAllowCancel(true);
        t32Var.addView(kpVar3, mgf.d(56, 20.0f, 53, 3.0f, 45.0f, 3.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231852);
        n9c.s(imageView3, l8c.Ie, h8cVar, mode);
        a42Var.addView(imageView3, mgf.d(40, 40.0f, 85, 0.0f, 0.0f, 60.0f, 0.0f));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final a52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                u52 u52Var;
                int i62;
                byte b2 = r2;
                a52 a52Var = this.b;
                switch (b2) {
                    case 0:
                        long j = a52Var.i2;
                        if (j < 0 && (u52Var = (u52) a52Var.J1.get(-j)) != null) {
                            my0 webViewContainer = u52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = a52Var.k1;
                        if (!z5) {
                            a52Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = a52Var.k1;
                        if (z6) {
                            a52Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        a52Var.H0();
                        return;
                    default:
                        if (a52Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = a52Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof a27) {
                                        a27 a27Var = (a27) entry.getValue();
                                        if (a27Var.d()) {
                                            a27Var.O = Boolean.valueOf(i0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.T.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i72);
                                                if (childAt instanceof yo8) {
                                                    yo8 yo8Var = (yo8) childAt;
                                                    if (yo8Var.getPhotoEntry() == a27Var) {
                                                        yo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            a52Var.r1(true);
                            c5b c5bVar = a52Var.p2;
                            v4b v4bVar2 = a52Var.k2;
                            ws5 ws5Var = a52Var.w2;
                            if (ws5Var != null) {
                                ws5Var.f(true);
                            }
                            ws5 ws5Var2 = new ws5(a52Var.getContext(), 1);
                            a52Var.w2 = ws5Var2;
                            if (!i0) {
                                i62 = 2131748468;
                            } else {
                                i62 = 2131748469;
                            }
                            ws5Var2.v(cn.W2(xo6.M0(i62, null)));
                            a52Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            a52Var.w2.q(1.0f, -((a52Var.d.getWidth() - ((c5bVar.getWidth() / 2.0f) + (c5bVar.getX() + (v4bVar2.getMenu().getTranslationX() + v4bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            a52Var.w2.setTranslationY(((v4bVar2.getTranslationY() + a52Var.i3.f) + a52Var.N0()) - cn.M(54.0f));
                            ws5 ws5Var3 = a52Var.w2;
                            ws5Var3.u0 = new c12(a52Var, ws5Var2, (byte) 5);
                            a52Var.d.addView(ws5Var3, mgf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            a52Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView4 = new ImageView(context);
        this.H0 = imageView4;
        ud udVar2 = new ud(context);
        this.I0 = udVar2;
        imageView4.setImageDrawable(udVar2);
        imageView4.setScaleType(scaleType);
        n9c.s(imageView4, i8, h8cVar, mode2);
        l4a d06 = l8c.d0(l8c.u0(i9, this.a), 1, cn.M(16.0f));
        j9c M9 = n9c.M(i9);
        imageView4.setBackground(d06);
        n9c.j(imageView4, d06, null, M9, h8cVar);
        t32Var.addView(imageView4, mgf.d(44, 44.0f, 85, 0.0f, 1.0f, 0.0f, 0.0f));
        imageView4.setContentDescription(xo6.M0(2131755003, null));
        anf.a(imageView4);
        imageView4.setOnClickListener(new View.OnClickListener(this) {
            public final a52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yx1 yx1Var;
                byte b2 = r3;
                h8c h8cVar2 = h8cVar;
                final a52 a52Var = this.b;
                boolean z5 = false;
                boolean z6 = true;
                switch (b2) {
                    case 0:
                        a52Var.k2.x(true);
                        PhotoViewer r0 = PhotoViewer.r0();
                        e eVar2 = a52Var.n1;
                        r0.U1(null, eVar2, h8cVar2);
                        PhotoViewer.r0().V1(a52Var);
                        PhotoViewer r02 = PhotoViewer.r0();
                        int i62 = a52Var.Z2;
                        boolean z7 = a52Var.a3;
                        r02.h = i62;
                        r02.n = z7;
                        if (!a52Var.g3.K()) {
                            cn.x1(eVar2.getFragmentView().findFocus());
                            a52Var.j(a52Var.b.findFocus());
                        }
                        File w = bsb.w(a52Var.Q2, "webp");
                        Point point = cn.q;
                        int i72 = point.x;
                        int i82 = point.y;
                        if (i72 > 1080 || i82 > 1080) {
                            float min = Math.min(i72, i82) / 1080.0f;
                            i72 = (int) (i72 * min);
                            i82 = (int) (i82 * min);
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(i72, i82, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                        } catch (Throwable th) {
                            tk4.g(th, true);
                        }
                        createBitmap.recycle();
                        ArrayList arrayList2 = new ArrayList();
                        a27 a27Var = new a27(0, w.getAbsolutePath(), 0, false, 0, 0);
                        arrayList2.add(a27Var);
                        PhotoViewer r03 = PhotoViewer.r0();
                        r32 r32Var = new r32(a52Var, a27Var);
                        if (eVar2 instanceof yx1) {
                            yx1Var = (yx1) eVar2;
                        } else {
                            yx1Var = null;
                        }
                        r03.p1(arrayList2, 0, 11, false, r32Var, yx1Var);
                        if (a52Var.K0) {
                            PhotoViewer.r0().V(null, null, true, a52Var.N0);
                            return;
                        }
                        return;
                    case 1:
                        x32 x32Var2 = a52Var.Q1;
                        if (x32Var2 != null) {
                            pq7.f1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var = new a1(a52Var.getContext(), h8cVar2);
                            a1Var.l1(x32Var2.getText());
                            a1Var.d2 = new kyc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    a52 a52Var2 = a52Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            a42 a42Var2 = a52Var2.b2;
                                            a42Var2.setText(charSequence);
                                            a42Var2.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            x32 x32Var22 = a52Var2.Q1;
                                            x32Var22.setText(charSequence);
                                            x32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j = a52Var.d1;
                            if (a52Var.O2 != null) {
                                z5 = true;
                            }
                            a1Var.j1(j, z5, new j32(a52Var, (byte) 1));
                            a1Var.show();
                            return;
                        }
                        return;
                    default:
                        a42 a42Var2 = a52Var.b2;
                        if (a42Var2 != null) {
                            pq7.f1().edit().putInt("aihintshown", 3).apply();
                            a1 a1Var2 = new a1(a52Var.getContext(), h8cVar2);
                            a1Var2.l1(a42Var2.getText());
                            a1Var2.d2 = new kyc() {
                                @Override
                                public final void a(Object obj) {
                                    byte b3 = r2;
                                    a52 a52Var2 = a52Var;
                                    CharSequence charSequence = (CharSequence) obj;
                                    switch (b3) {
                                        case 0:
                                            a42 a42Var22 = a52Var2.b2;
                                            a42Var22.setText(charSequence);
                                            a42Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                        default:
                                            x32 x32Var22 = a52Var2.Q1;
                                            x32Var22.setText(charSequence);
                                            x32Var22.A(charSequence.length(), charSequence.length());
                                            return;
                                    }
                                }
                            };
                            long j2 = a52Var.d1;
                            if (a52Var.O2 == null) {
                                z6 = false;
                            }
                            a1Var2.j1(j2, z6, new j32(a52Var, (byte) 0));
                            a1Var2.show();
                            return;
                        }
                        return;
                }
            }
        });
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setScaleX(0.6f);
        imageView4.setScaleY(0.6f);
        u32 u32Var3 = new u32(this, context, (byte) 2);
        this.T1 = u32Var3;
        u32Var3.setFocusable(true);
        u32Var3.setFocusableInTouchMode(true);
        u32Var3.setVisibility(4);
        u32Var3.setScaleX(0.2f);
        u32Var3.setScaleY(0.2f);
        u32Var3.setAlpha(0.0f);
        u32Var3.setClipChildren(false);
        u32Var3.setClipToPadding(false);
        this.d.addView(u32Var3, mgf.e(110, 50, 85));
        c42 c42Var = new c42(this, h8cVar, context);
        this.U1 = c42Var;
        c42Var.setImportantForAccessibility(2);
        u32Var3.addView(c42Var, mgf.e(-1, -1, 119));
        c42Var.setTranslationX(this.w);
        int M10 = cn.M(52.0f);
        int M11 = cn.M(38.0f);
        c42Var.O = M10;
        c42Var.P = M11;
        c42Var.S = cn.M(7.0f);
        c42Var.T = cn.M(6.0f);
        c42Var.w0 = true;
        c42Var.setOnClickListener(new View.OnClickListener(this) {
            public final a52 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                u52 u52Var;
                int i62;
                byte b2 = r2;
                a52 a52Var = this.b;
                switch (b2) {
                    case 0:
                        long j = a52Var.i2;
                        if (j < 0 && (u52Var = (u52) a52Var.J1.get(-j)) != null) {
                            my0 webViewContainer = u52Var.getWebViewContainer();
                            webViewContainer.getClass();
                            webViewContainer.T = System.currentTimeMillis();
                            webViewContainer.v("main_button_pressed", null);
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = a52Var.k1;
                        if (!z5) {
                            a52Var.T0(!z5, true);
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = a52Var.k1;
                        if (z6) {
                            a52Var.T0(!z6, true);
                            return;
                        }
                        return;
                    case 3:
                        a52Var.H0();
                        return;
                    default:
                        if (a52Var.s1 != null) {
                            boolean i0 = ChatAttachAlertPhotoLayout.i0();
                            boolean z7 = !i0;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = a52Var.s1;
                            chatAttachAlertPhotoLayout2.getClass();
                            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    if (entry.getValue() instanceof a27) {
                                        a27 a27Var = (a27) entry.getValue();
                                        if (a27Var.d()) {
                                            a27Var.O = Boolean.valueOf(i0);
                                            for (int i72 = 0; i72 < chatAttachAlertPhotoLayout2.T.getChildCount(); i72++) {
                                                View childAt = chatAttachAlertPhotoLayout2.T.getChildAt(i72);
                                                if (childAt instanceof yo8) {
                                                    yo8 yo8Var = (yo8) childAt;
                                                    if (yo8Var.getPhotoEntry() == a27Var) {
                                                        yo8Var.getImageView().invalidate();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit();
                                yxa.e1 = z7;
                                edit.putBoolean("photoLiveDefault", z7).apply();
                                chatAttachAlertPhotoLayout2.X0();
                            }
                            a52Var.r1(true);
                            c5b c5bVar = a52Var.p2;
                            v4b v4bVar2 = a52Var.k2;
                            ws5 ws5Var = a52Var.w2;
                            if (ws5Var != null) {
                                ws5Var.f(true);
                            }
                            ws5 ws5Var2 = new ws5(a52Var.getContext(), 1);
                            a52Var.w2 = ws5Var2;
                            if (!i0) {
                                i62 = 2131748468;
                            } else {
                                i62 = 2131748469;
                            }
                            ws5Var2.v(cn.W2(xo6.M0(i62, null)));
                            a52Var.w2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            a52Var.w2.q(1.0f, -((a52Var.d.getWidth() - ((c5bVar.getWidth() / 2.0f) + (c5bVar.getX() + (v4bVar2.getMenu().getTranslationX() + v4bVar2.getMenu().getX())))) - cn.M(14.0f)));
                            a52Var.w2.setTranslationY(((v4bVar2.getTranslationY() + a52Var.i3.f) + a52Var.N0()) - cn.M(54.0f));
                            ws5 ws5Var3 = a52Var.w2;
                            ws5Var3.u0 = new c12(a52Var, ws5Var2, (byte) 5);
                            a52Var.d.addView(ws5Var3, mgf.d(-1, 60.0f, 48, 0.0f, 46.0f, 0.0f, 0.0f));
                            a52Var.w2.y();
                            return;
                        }
                        return;
                }
            }
        });
        c42Var.setOnLongClickListener(new cp1(this, context, h8cVar, eVar, (byte) 1));
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setTypeface(cn.o());
        s32 s32Var2 = new s32(this, context, (byte) 1);
        s32Var2.setAlpha(0.0f);
        s32Var2.setScaleX(0.2f);
        s32Var2.setScaleY(0.2f);
        if (z) {
            N();
        }
        ag8 ag8Var = new ag8(context);
        this.W0 = ag8Var;
        this.d.addView(ag8Var, mgf.c(-1.0f, -1));
        no0 no0Var = new no0(h8cVar);
        no0Var.e = new d32(this, (byte) 4);
        no0Var.c = new d32(this, (byte) 5);
        no0Var.d = new d32(this, (byte) 6);
        no0Var.b = new d32(this, (byte) 7);
        float O = cn.O(3.3333333f);
        float O2 = cn.O(0.6666667f);
        no0Var.n = O;
        no0Var.r = O2;
        float O3 = cn.O(1.0f);
        float O4 = cn.O(0.6666667f);
        no0Var.f = O3;
        no0Var.h = O4;
        aVar.T(ko0Var3, no0Var, false);
        v4bVar.d0 = ko0Var3;
        v4bVar.e0 = no0Var;
        v4bVar.C();
        v4bVar.setMenuGlassColorProvider(fie.m(h8cVar));
        chatAttachAlertPhotoLayout.T.getFastScroll().a(ko0Var3, no0Var);
        if (lb5Var5 != null && lb5Var4 != null) {
            ib5 ib5Var = new ib5(lb5Var5, lb5Var4);
            ko0 ko0Var5 = new ko0(ib5Var, lb5Var4, hb5Var);
            ko0Var5.k = true;
            int M12 = cn.M(48.0f);
            ko0Var5.d = M12;
            ko0Var5.e = M12;
            ko0Var5.j = this.e;
            v4bVar.E0 = ko0Var5;
            v4bVar.F0 = ib5Var;
        }
        os9Var.c(1L, false);
        this.e.i(this.d);
        ka5 ka5Var2 = this.e;
        ka5Var2.a = new d32(this, (byte) 8);
        if (z95Var != null) {
            ka5Var2.p = new d32(this, (byte) 9);
            js jsVar2 = ka5Var2.q;
            if (jsVar2 == null) {
                ?? obj = new Object();
                obj.c = new float[64];
                obj.d = new float[64];
                i = -1;
                obj.b = -1;
                ka5Var2.q = obj;
                jsVar = obj;
            } else {
                i = -1;
                jsVar = jsVar2;
            }
            jsVar.b = i;
        }
    }

    public static void A(p00 p00Var, View view, float f, int i, int i2, float f2) {
        if (view.getVisibility() == 0 && f2 > 0.0f) {
            float f3 = i + f;
            float height = (f + view.getHeight()) - i2;
            boolean isEmpty = p00Var.A.isEmpty();
            RectF rectF = p00Var.A;
            if (isEmpty) {
                rectF.set(view.getX(), f3, view.getX() + view.getWidth(), height);
            } else {
                rectF.union(view.getX(), f3, view.getX() + view.getWidth(), height);
            }
            p00Var.B = Math.max(p00Var.B, f2);
        }
    }

    public static boolean I(o42 o42Var) {
        if (o42Var != null && o42Var.getImeMode() == 0 && o42Var.getKeyboardList() != null) {
            return true;
        }
        return false;
    }

    public static void O0(o42 o42Var) {
        if (o42Var != null) {
            int i = n9c.b;
            Object tag = o42Var.getTag(2131296712);
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                return;
            }
            o42Var.setTag(2131296712, Integer.valueOf(i));
            try {
                n9c.c0(o42Var, true);
                o42Var.i();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public static float j1(o42 o42Var) {
        if (o42Var != null && !o42Var.Z()) {
            return 0.0f;
        }
        return 1.0f;
    }

    public static boolean z0(TLRPC.User user) {
        if (user != null && !uwc.D(user) && !uwc.v(user) && !uwc.z(user) && !uwc.C(user.id) && !uwc.B(user) && !uwc.u(user) && user.id != 489000 && !pq7.N2(user)) {
            return true;
        }
        return false;
    }

    public final void A0(EditTextBoldCursor editTextBoldCursor, boolean z) {
        long j;
        u42 u42Var = this.g3;
        if (u42Var != null && !this.D2) {
            boolean K = u42Var.K();
            this.D2 = true;
            xn7 xn7Var = new xn7(this, editTextBoldCursor, z, (byte) 12);
            if (K) {
                j = 200;
            } else {
                j = 0;
            }
            cn.h3(xn7Var, j);
        }
    }

    public final void B(o42 o42Var) {
        float j1 = j1(o42Var);
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        float f = this.C3;
        if (f == j1) {
            return;
        }
        if (this.r3.a == 0) {
            this.C3 = j1;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, j1);
        ofFloat.addUpdateListener(new e32(this, (byte) 2));
        ofFloat.addListener(new i00(this, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(m93.h);
        this.D3 = ofFloat;
        ofFloat.start();
    }

    public final void B0() {
        Drawable drawable = this.r;
        if (drawable != null && this.d != null) {
            int o0 = o0();
            l8c.B1(o0, drawable);
            this.i4 = o0;
            M(o0);
            E(true);
            this.d.invalidate();
        }
    }

    public final void C() {
        if (i0().a.length() <= 0) {
            return;
        }
        this.K1.c(i0().getText());
    }

    public final void C0() {
        int i = 0;
        while (true) {
            o42[] o42VarArr = this.I1;
            if (i >= o42VarArr.length) {
                break;
            }
            o42 o42Var = o42VarArr[i];
            if (o42Var != null) {
                o42Var.x();
            }
            i++;
        }
        int i2 = this.Q2;
        j38.f(i2).n(this, j38.V0);
        j38.f(i2).n(this, j38.f5);
        j38.f(i2).n(this, j38.o5);
        j38.f(i2).n(this, j38.H1);
        this.Z0 = true;
        x32 x32Var = this.Q1;
        if (x32Var != null) {
            x32Var.q();
        }
        a42 a42Var = this.b2;
        if (a42Var != null) {
            a42Var.q();
        }
    }

    public final void D(p00 p00Var) {
        int i;
        v4b v4bVar = this.k2;
        if (v4bVar != null) {
            v4bVar.setTranslationY(p00Var.D - p00Var.f);
            View backButton = v4bVar.getBackButton();
            boolean z = false;
            if (backButton != null) {
                float alpha = backButton.getAlpha();
                float f = p00Var.l;
                if (alpha != f) {
                    backButton.setAlpha(f);
                }
                if (p00Var.l > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                if (backButton.getVisibility() != i) {
                    backButton.setVisibility(i);
                }
            }
            if (p00Var.l < 0.5f) {
                z = true;
            }
            v4bVar.setForceSkipTouches(z);
            if (v4bVar.getDoneButton() != null) {
                v4bVar.a0(1.0f - p00Var.l, l0() - cn.M(7.0f), cn.M(7.0f));
            }
        }
    }

    public final void D0() {
        if (!this.Q && this.d != null && this.K1 != null) {
            M0();
        }
    }

    public final void E(boolean z) {
        o42 o42Var;
        o42 o42Var2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        Runnable runnable;
        byte b;
        v92 v92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        v4b v4bVar = this.k2;
        if (v4bVar != null) {
            u4b u4bVar = v4bVar.c;
            u72 u72Var = this.l2;
            if (u72Var != null && (o42Var = this.K1) != null) {
                o42 o42Var3 = this.L1;
                if (o42Var3 != null && u72Var.d == 0.0f) {
                    o42Var2 = o42Var3;
                } else {
                    o42Var2 = o42Var;
                }
                v42 headerSpec = o42Var2.getHeaderSpec();
                o42 o42Var4 = this.m4;
                boolean z5 = true;
                if (o42Var2 != o42Var4 && (o42Var4 == null || (v92Var = this.z1) == null || ((o42Var2 != (chatAttachAlertPhotoLayout = this.s1) || o42Var4 != v92Var) && (o42Var2 != v92Var || o42Var4 != chatAttachAlertPhotoLayout)))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (u72Var.d == 0.0f && this.j4 > 0.0f && (headerSpec.c == null || z2 || !o42Var2.a0())) {
                    W0(false, z);
                    if (this.j4 > 0.0f) {
                        return;
                    }
                }
                o42 o42Var5 = this.m4;
                if (o42Var5 != o42Var2) {
                    this.m4 = o42Var2;
                    if (o42Var5 != null) {
                        o42Var5.B(false);
                    }
                    o42Var2.B(true);
                }
                if (u72Var.d >= 0.5f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 || (charSequence = headerSpec.c) == null) {
                    charSequence = headerSpec.a;
                }
                if (!z3 && headerSpec.c != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    runnable = headerSpec.d;
                } else {
                    runnable = headerSpec.b;
                }
                Runnable runnable2 = runnable;
                if (runnable2 == null) {
                    b = 0;
                } else if (z4) {
                    b = headerSpec.e;
                } else {
                    b = 1;
                }
                if (!TextUtils.equals(charSequence, this.n4)) {
                    this.n4 = charSequence;
                    if (z && v4bVar.getAlpha() > 0.0f) {
                        boolean z6 = !z3;
                        if (!v4bVar.N()) {
                            v4bVar.setTitle(charSequence);
                            v4bVar.e0(b, u4bVar.h);
                        } else {
                            u4bVar.n = b;
                            u4bVar.f(charSequence, z6, 150L, m93.h);
                            u4bVar.a(0);
                        }
                        this.p4 = b;
                    } else {
                        v4bVar.setTitle(charSequence);
                    }
                }
                if (runnable2 != this.o4 || b != this.p4) {
                    this.o4 = runnable2;
                    this.p4 = b;
                    v4bVar.e0(b, runnable2);
                }
                int i = headerSpec.f;
                if (i == 0) {
                    i = 2131231249;
                }
                int i2 = this.q4;
                if (i != i2) {
                    if (i2 != 0 && z) {
                        v4bVar.setBackButtonImageAnimated(i);
                    } else {
                        v4bVar.setBackButtonImage(i);
                    }
                    this.q4 = i;
                }
                this.o2.Y(headerSpec.g, z);
                this.p2.Y(headerSpec.h, z);
                this.q2.Y(false, z);
                this.r2.Y(headerSpec.i, z);
                if (headerSpec.j) {
                    if (v4bVar.getDoneButton() == null) {
                        v4bVar.D(40, xo6.M0(2131751676, null), x4b.b, w4b.b);
                        v4bVar.a0(1.0f - this.i3.l, l0() - cn.M(7.0f), cn.M(7.0f));
                    }
                    v4bVar.getDoneButton().a(headerSpec.k, z);
                } else {
                    y4b y4bVar = v4bVar.n;
                    if (y4bVar != null) {
                        v4bVar.removeView(y4bVar);
                        v4bVar.n = null;
                        v4bVar.s();
                        v4bVar.requestLayout();
                    }
                }
                if (headerSpec.c == null || !o42Var2.a0()) {
                    z5 = false;
                }
                W0(z5, z);
            }
        }
    }

    public final void E0(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        String r;
        if (tL_attachMenuBot != null) {
            r = tL_attachMenuBot.short_name;
        } else {
            r = uwc.r(user);
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(this.Q2).b.bots;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i);
            i++;
            if (tL_attachMenuBot2.bot_id == user.id) {
                break;
            }
        }
        String a0 = xo6.a0("BotRemoveFromMenu", null, 2131752945, r);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = xo6.M0(2131752944, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        if (tL_attachMenuBot == null) {
            a0 = xo6.a0("BotRemoveInlineFromMenu", null, 2131752943, r);
        }
        efVar.X = cn.W2(a0);
        alertDialog$Builder.j(xo6.M0(2131747393, "OK"), new eg(this, tL_attachMenuBot, user, (byte) 20));
        j19.z("Cancel", 2131752532, alertDialog$Builder, null);
    }

    public final void F(int i) {
        int i2;
        int i3;
        View[] f0 = f0();
        if (f0 != null) {
            if (i == 0 && this.D3 == null) {
                this.C3 = j1(this.K1);
            }
            int round = Math.round(i * this.C3);
            w42 w42Var = this.r3;
            if (i == w42Var.a && round == w42Var.b) {
                return;
            }
            for (View view : f0) {
                u32 u32Var = this.E2;
                if (view == u32Var) {
                    i2 = w42Var.b;
                } else {
                    i2 = w42Var.a;
                }
                if (view == u32Var) {
                    i3 = round;
                } else {
                    i3 = i;
                }
                view.offsetTopAndBottom(i2 - i3);
            }
            w42Var.a = i;
            w42Var.b = round;
            this.d.invalidate();
            this.e.g();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            o42[] o42VarArr = this.I1;
            if (i < o42VarArr.length) {
                o42 o42Var = o42VarArr[i];
                if (o42Var != null) {
                    o42Var.L();
                }
                i++;
            } else {
                this.j3 = true;
                return;
            }
        }
    }

    public final void G() {
        boolean z = false;
        cn.s3(this, 0, false, null);
        if (cn.B(o0()) > 0.721d) {
            z = true;
        }
        cn.m3(this, z);
    }

    public final void G0() {
        int i = 0;
        this.j3 = false;
        while (true) {
            o42[] o42VarArr = this.I1;
            if (i >= o42VarArr.length) {
                break;
            }
            o42 o42Var = o42VarArr[i];
            if (o42Var != null) {
                o42Var.N();
            }
            i++;
        }
        if (isShowing()) {
            this.g3.K();
        }
        t42 t42Var = this.H2;
        if (t42Var != null) {
            t42Var.f();
        }
    }

    public final void H() {
        o42 o42Var;
        qa5 qa5Var;
        x82 x82Var;
        int i;
        p00 p00Var = this.i3;
        v4b v4bVar = this.k2;
        if (v4bVar != null) {
            v4bVar.setRowHeight(p00Var.C);
        }
        s32 s32Var = this.h1;
        if (s32Var != null && (qa5Var = this.f1) != null) {
            int left = s32Var.getLeft();
            int top = s32Var.getTop();
            Rect rect = this.i1;
            rect.set(p00Var.h, (int) Math.max(p00Var.u, 0.0f), p00Var.i, (int) Math.ceil(p00Var.E));
            int i2 = -left;
            int i3 = -top;
            rect.offset(i2, i3);
            qa5Var.setBounds(rect);
            qa5Var.setAlpha((int) (p00Var.F * 255.0f));
            rect.set(p00Var.h, (int) Math.floor(p00Var.G), p00Var.i, p00Var.e);
            rect.offset(i2, i3);
            qa5 qa5Var2 = this.g1;
            qa5Var2.setBounds(rect);
            qa5Var2.setAlpha((int) (p00Var.H * 255.0f));
            s32Var.invalidate();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if (chatAttachAlertPhotoLayout != null && (x82Var = chatAttachAlertPhotoLayout.T) != null && x82Var.getFastScroll() != null && x82Var.getFastScroll().l0 != (i = ((int) (p00Var.E - p00Var.f)) + chatAttachAlertPhotoLayout.S1)) {
                x82Var.getFastScroll().l0 = i;
                if (x82Var.h1 != null && x82Var.getMeasuredHeight() != 0) {
                    x82Var.r1();
                    x82Var.q1(x82Var.getTop());
                    x82Var.h1.invalidate();
                }
            }
        }
        D(p00Var);
        t32 t32Var = this.a2;
        if (t32Var != null && t32Var.getVisibility() == 0) {
            u1();
        }
        if (p00Var.m && this.L1 != null) {
            o42 o42Var2 = this.K1;
            float f = p00Var.u - p00Var.q;
            if (o42Var2.getTranslationY() != f) {
                o42Var2.setTranslationY(f);
                o42Var2.u();
            }
            o42 o42Var3 = this.L1;
            float f2 = p00Var.u - p00Var.k[1];
            if (o42Var3.getTranslationY() != f2) {
                o42Var3.setTranslationY(f2);
                o42Var3.u();
            }
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == 0) {
                o42Var = this.K1;
            } else {
                o42Var = this.L1;
            }
            if (o42Var != null) {
                o42Var.R(p00Var);
            }
        }
        this.d.invalidate();
    }

    public final void H0() {
        i01 i01Var;
        fi7 fi7Var = this.O2;
        e eVar = this.n1;
        int i = this.Q2;
        if (fi7Var != null && fi7Var.D5() && !hh2.z(i, 24, fi7.E0(this.O2.k)) && (eVar instanceof yx1)) {
            yx1 yx1Var = (yx1) eVar;
            uk7 uk7Var = yx1Var.C5;
            if (uk7Var == null) {
                uk7Var = uk7.b(this.O2.k.suggested_post);
            }
            if (!ygb.R(i, uk7Var.a)) {
                yx1Var.Hc(uk7Var);
                return;
            }
        }
        if (this.O0 - this.P0 < 0) {
            cn.D3(this.D0);
            cn.D3(this.E0);
            try {
                this.U1.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            if (!pq7.v1(i).R3() && pq7.v1(i).r4.w1.f() > this.P0) {
                b1(eVar);
                return;
            }
            return;
        }
        if (this.O2 == null && (eVar instanceof yx1)) {
            yx1 yx1Var2 = (yx1) eVar;
            if (yx1Var2.b8()) {
                fxd I = el.I(getContext(), yx1Var2.a(), new d32(this, (byte) 13), this.a);
                if (I != null) {
                    i01Var = (i01) I.b;
                } else {
                    i01Var = null;
                }
                this.q1 = i01Var;
                return;
            }
        }
        o42 o42Var = this.K1;
        if (o42Var != this.s1 && o42Var != this.z1) {
            if (!o42Var.W(true, 0, 0, this.Z1, w0())) {
                this.I4 = true;
                dismiss();
                return;
            }
            return;
        }
        R0(true, 0, 0, this.Z1, w0());
    }

    public final void I0(int i) {
        Activity activity;
        boolean z = true;
        e eVar = this.n1;
        if (i == 3) {
            if (this.U2 || !K()) {
                if (eVar != null) {
                    activity = eVar.getParentActivity();
                } else {
                    activity = null;
                }
                if (activity != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                            return;
                        }
                    } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                J0(true);
            }
        } else if (i == 6 && cn.L1(eVar)) {
            if (this.x1 == null) {
                h82 h82Var = new h82(this, getContext(), this.a, (this.L0 || this.Y2) ? false : false);
                this.x1 = h82Var;
                this.I1[5] = h82Var;
                f82 f82Var = this.y4;
                if (f82Var != null) {
                    h82Var.setDelegate(f82Var);
                } else if (eVar instanceof yx1) {
                    h82Var.setDelegate(new d32(this, (byte) 20));
                }
            }
            d1(this.x1);
        }
    }

    public final void J() {
        this.H3 = null;
        this.G3 = false;
        RecyclerView recyclerView = this.M3;
        if (recyclerView == null) {
            return;
        }
        if (recyclerView != null) {
            recyclerView.w0(this.N3);
        }
        this.M3 = null;
    }

    public final void J0(boolean z) {
        boolean z2 = this.U2;
        h8c h8cVar = this.a;
        if (!z2 && z) {
            rb2 rb2Var = new rb2(3, this, h8cVar, getContext());
            this.X0 = rb2Var;
            d1(rb2Var);
        }
        int i = 1;
        if (this.u1 == null) {
            k52 k52Var = new k52(this, h8cVar, getContext());
            this.u1 = k52Var;
            this.I1[3] = k52Var;
            k52Var.setupBlurredSearchField(this.N4);
            this.u1.setDelegate(new d32(this, (byte) 19));
            if (this.L0) {
                this.u1.setMaxSelectedFiles(1);
            }
        }
        e eVar = this.n1;
        if (eVar instanceof yx1) {
            TLRPC.Chat chat = ((yx1) eVar).e;
            k52 k52Var2 = this.u1;
            if ((chat == null || hh2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                i = -1;
            }
            k52Var2.setMaxSelectedFiles(i);
        }
        if (z) {
            d1(this.u1);
        }
    }

    public final boolean K() {
        e eVar = this.n1;
        if ((eVar instanceof yx1) && ((yx1) eVar).b5()) {
            return true;
        }
        return false;
    }

    public final void K0() {
        boolean z;
        boolean z2 = this.X2;
        h8c h8cVar = this.a;
        if (!z2) {
            rb2 rb2Var = new rb2(5, this, h8cVar, getContext());
            this.X0 = rb2Var;
            d1(rb2Var);
        }
        if (this.t1 == null) {
            n62 n62Var = new n62(this, h8cVar, getContext());
            this.t1 = n62Var;
            this.I1[2] = n62Var;
            n62Var.setupBlurredSearchField(this.N4);
            this.t1.setDelegate(new h42(this));
        }
        e eVar = this.n1;
        if (eVar instanceof yx1) {
            TLRPC.Chat chat = ((yx1) eVar).e;
            n62 n62Var2 = this.t1;
            if (chat != null && !hh2.N(chat) && chat.slowmode_enabled) {
                z = false;
            } else {
                z = true;
            }
            n62Var2.setMultipleSelectionAllowed(z);
        }
        d1(this.t1);
    }

    public final boolean L(CharSequence charSequence) {
        e eVar = this.n1;
        if (eVar instanceof yx1) {
            return ChatActivityEnterView.O(this.Q2, ((yx1) eVar).a(), eVar, charSequence);
        }
        return false;
    }

    public final void L0(boolean z) {
        int i;
        boolean z2 = this.R2;
        h8c h8cVar = this.a;
        if (!z2 && z) {
            rb2 rb2Var = new rb2(4, this, h8cVar, getContext());
            this.X0 = rb2Var;
            d1(rb2Var);
        }
        boolean z3 = false;
        if (this.y1 == null) {
            if (this.R0) {
                i = 2;
            } else {
                i = 0;
            }
            g72 g72Var = new g72(i, this, h8cVar, getContext());
            this.y1 = g72Var;
            this.I1[4] = g72Var;
            g72Var.setDelegate(new i42(this));
        }
        int i2 = 1;
        if (this.L0) {
            this.y1.setMaxSelectedFiles(1);
        } else {
            e eVar = this.n1;
            if (eVar instanceof yx1) {
                TLRPC.Chat chat = ((yx1) eVar).e;
                g72 g72Var2 = this.y1;
                if ((chat == null || hh2.N(chat) || !chat.slowmode_enabled) && this.O2 == null) {
                    i2 = -1;
                }
                g72Var2.setMaxSelectedFiles(i2);
            } else {
                this.y1.setMaxSelectedFiles(this.Z2);
                g72 g72Var3 = this.y1;
                if (!this.R0 && !this.a1) {
                    z3 = true;
                }
                g72Var3.setCanSelectOnlyImageFiles(z3);
            }
        }
        g72 g72Var4 = this.y1;
        g72Var4.u0 = this.R0;
        if (z) {
            d1(g72Var4);
        }
    }

    public final void M(int i) {
        int customActionBarColorKey;
        if (this.o3) {
            o42 o42Var = this.L1;
            if (o42Var == null) {
                o42Var = this.K1;
            }
            if ((o42Var instanceof u52) && (customActionBarColorKey = ((u52) o42Var).getCustomActionBarColorKey()) >= 0) {
                this.p3 = l8c.u0(customActionBarColorKey, this.a);
            }
            i = this.p3;
        }
        hb5 hb5Var = this.M4;
        if (hb5Var.b != i) {
            hb5Var.a(i);
            o1();
            s32 s32Var = this.h1;
            if (s32Var != null) {
                s32Var.invalidate();
            }
        }
    }

    public final void M0() {
        if (this.H3 == null && q0() > this.W.e && !this.V0 && this.L1 == null && I(this.K1)) {
            int currentItemTop = this.K1.getCurrentItemTop();
            int n0 = n0(this.K1);
            if (currentItemTop != Integer.MAX_VALUE && currentItemTop > n0) {
                this.K1.getKeyboardList().D0(currentItemTop - n0, 250, m93.h);
            }
        }
    }

    public final void N() {
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        v32 v32Var = this.F2;
        if (v32Var == null) {
            return;
        }
        int childCount = v32Var.getChildCount();
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            v32Var.getChildAt(i9);
        }
        boolean z2 = this.k3;
        if (z2) {
            i = l8c.Qg;
        } else {
            i = l8c.d5;
        }
        a01 a01Var = this.y2;
        h8c h8cVar = this.a;
        n9c.X(a01Var, i, h8cVar);
        if (z2) {
            i2 = l8c.Qg;
        } else {
            i2 = l8c.d5;
        }
        int u0 = l8c.u0(i2, h8cVar);
        if (this.a4 && u0 == this.Z3) {
            z = false;
        } else {
            z = true;
        }
        this.a4 = true;
        this.Z3 = u0;
        t7 t7Var = this.t2;
        if (z) {
            t7Var.setIconColor(u0);
        }
        Drawable background = t7Var.getBackground();
        if (z2) {
            i3 = l8c.Rg;
        } else {
            i3 = l8c.C5;
        }
        l8c.B1(l8c.u0(i3, h8cVar), background);
        int i10 = l8c.y8;
        t7Var.O(l8c.u0(i10, h8cVar), false);
        t7Var.O(l8c.u0(i10, h8cVar), true);
        t7Var.I(l8c.u0(l8c.A8, h8cVar));
        t7 t7Var2 = this.v2;
        if (t7Var2 != null && z) {
            t7Var2.setIconColor(u0);
        }
        t7 t7Var3 = this.x2;
        if (t7Var3 != null) {
            if (z) {
                t7Var3.setIconColor(u0);
            }
            Drawable background2 = t7Var3.getBackground();
            if (z2) {
                i7 = l8c.Rg;
            } else {
                i7 = l8c.C5;
            }
            l8c.B1(l8c.u0(i7, h8cVar), background2);
        }
        x32 x32Var = this.Q1;
        h8c h8cVar2 = x32Var.P;
        a14 a14Var = x32Var.a;
        int i11 = x32Var.O;
        if (i11 == 0) {
            a14Var.setHintTextColor(l8c.u0(l8c.B6, h8cVar2));
            int i12 = l8c.A6;
            a14Var.setCursorColor(l8c.u0(i12, h8cVar2));
            a14Var.setTextColor(l8c.u0(i12, h8cVar2));
        } else if (i11 != 2 && i11 != 3) {
            a14Var.setHintTextColor(l8c.u0(l8c.n5, h8cVar2));
            a14Var.setTextColor(l8c.u0(l8c.d5, h8cVar2));
        } else {
            a14Var.setHintTextColor(-1929379841);
            a14Var.setTextColor(-1);
            a14Var.setCursorColor(-1);
            a14Var.setHandlesColor(-1);
            a14Var.setHighlightColor(822083583);
            a14Var.H = -1;
        }
        x32Var.c.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.Ie, h8cVar2), PorterDuff.Mode.MULTIPLY));
        b14 b14Var = x32Var.d;
        if (b14Var != null) {
            b14Var.updateColors();
        }
        n9c.l(v32Var, 21, l8c.u5, h8cVar);
        if (z2) {
            i4 = l8c.Qg;
        } else {
            i4 = l8c.d5;
        }
        a aVar = this.j2;
        n9c.l(aVar, 1, i4, h8cVar);
        if (z2) {
            i5 = l8c.Rg;
        } else {
            i5 = l8c.C5;
        }
        n9c.l(aVar, 3, i5, h8cVar);
        if (z2) {
            i6 = l8c.Qg;
        } else {
            i6 = l8c.d5;
        }
        n9c.l(aVar, 5, i6, h8cVar);
        v1();
        int o0 = o0();
        l8c.B1(o0, this.r);
        this.i4 = o0;
        M(o0);
        this.d.invalidate();
        while (true) {
            o42[] o42VarArr = this.I1;
            if (i8 < o42VarArr.length) {
                o42 o42Var = o42VarArr[i8];
                if (o42Var != null) {
                    o42Var.i();
                }
                i8++;
            } else {
                G();
                return;
            }
        }
    }

    public final int N0() {
        float f;
        int i = this.j0;
        int i2 = this.k0;
        if (i <= 0 || i2 <= 0) {
            Configuration configuration = getContext().getResources().getConfiguration();
            i = cn.M(configuration.screenWidthDp);
            i2 = cn.M(configuration.screenHeightDp);
        }
        if (Math.min(i, i2) >= cn.M(600.0f)) {
            f = 58.0f;
        } else if (i > i2) {
            f = 48.0f;
        } else {
            f = 56.0f;
        }
        return cn.M(f);
    }

    public final void O(boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a52.O(boolean):void");
    }

    public final void P() {
        float f;
        float f2 = this.y0.e;
        float f3 = this.z0.e;
        float a = y9f.a(this.A0.e);
        if (this.Y2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        wy4.d(this.R1, xyb.C(f2, f3, a, f));
    }

    public final void P0() {
        LongSparseArray longSparseArray;
        j42 j42Var = this.d;
        if (j42Var != null) {
            j42Var.setVisibility(4);
        }
        Object obj = this.C2;
        if (obj != null) {
            this.C2 = null;
            if (obj instanceof Animator) {
                ((Animator) obj).cancel();
            } else if (obj instanceof g9b) {
                ((g9b) obj).d();
            }
        }
        J();
        o42 o42Var = this.m4;
        this.m4 = null;
        if (o42Var != null) {
            o42Var.B(false);
        }
        R();
        v4b v4bVar = this.k2;
        if (v4bVar != null) {
            v4bVar.x(false);
        }
        this.t1 = null;
        this.B1 = null;
        this.u1 = null;
        this.v1 = null;
        this.w1 = null;
        this.x1 = null;
        this.y1 = null;
        this.F1 = null;
        this.D1 = null;
        this.C1 = null;
        this.E1 = null;
        this.A1 = null;
        int i = 0;
        while (true) {
            longSparseArray = this.J1;
            if (i >= longSparseArray.size()) {
                break;
            }
            u52 u52Var = (u52) longSparseArray.valueAt(i);
            if (u52Var != null) {
                ArrayList arrayList = this.q3;
                if (!arrayList.contains(u52Var)) {
                    arrayList.add(u52Var);
                }
            }
            i++;
        }
        longSparseArray.clear();
        U();
        int i2 = 1;
        while (true) {
            o42[] o42VarArr = this.I1;
            if (i2 >= o42VarArr.length) {
                break;
            }
            o42 o42Var2 = o42VarArr[i2];
            if (o42Var2 != null) {
                o42Var2.x();
                this.d.removeView(o42VarArr[i2]);
                o42VarArr[i2] = null;
            }
            i2++;
        }
        k1(false, false);
        super.d();
        if (this.G1) {
            this.G1 = false;
            this.H1 = 0.0f;
            e eVar = this.n1;
            if (eVar != null && eVar.getFragmentView() != null) {
                View fragmentView = eVar.getFragmentView();
                WeakHashMap weakHashMap = m4d.a;
                c4d.c(fragmentView);
            }
        }
    }

    public final void Q() {
        c42 c42Var = this.U1;
        u32 u32Var = this.T1;
        t32 t32Var = this.a2;
        if (t32Var != null && t32Var.getVisibility() == 0 && t32Var.getAlpha() != 0.0f) {
            float f = this.v0.e;
            float abs = Math.abs(cn.V1(-1.0f, 1.0f, f));
            c42Var.setAlpha(abs * abs * abs * abs);
            u32Var.setTranslationY(cn.V1(0.0f, ((t32Var.getTranslationY() + t32Var.getTop()) - u32Var.getTop()) + cn.M(8.0f), m93.j.getInterpolation(f)));
            return;
        }
        u32Var.setTranslationY(0.0f);
        c42Var.setAlpha(1.0f);
    }

    public final void Q0() {
        j42 j42Var;
        J();
        this.O3 = false;
        if (f0() != null) {
            F(0);
        }
        w42 w42Var = this.r3;
        w42Var.a = 0;
        w42Var.b = 0;
        w42Var.c = 0;
        w42Var.d = 0;
        w42Var.e = 0;
        ValueAnimator valueAnimator = this.D3;
        if (valueAnimator != null) {
            this.D3 = null;
            valueAnimator.cancel();
        }
        this.C3 = j1(this.K1);
        o42 o42Var = this.x3;
        if (o42Var != null) {
            this.x3 = null;
            o42Var.H();
        }
        this.y3 = false;
        o42 o42Var2 = this.K1;
        if (o42Var2 != null) {
            o42Var2.F();
        }
        o42 o42Var3 = this.L1;
        if (o42Var3 != null && o42Var3 != this.K1) {
            o42Var3.F();
        }
        this.t3 = false;
        this.u3 = false;
        if (this.v3 && (j42Var = this.d) != null) {
            j42Var.removeCallbacks(this.w3);
        }
        this.v3 = false;
        x32 x32Var = this.Q1;
        if (x32Var != null && this.J4 != null) {
            l1();
        }
        if (x32Var != null) {
            x32Var.s(false);
            x32Var.e();
        }
        a42 a42Var = this.b2;
        if (a42Var != null) {
            a42Var.s(false);
            a42Var.e();
        }
    }

    public final void R() {
        a aVar = this.j2;
        if (aVar.r0) {
            aVar.s(true);
        }
        v4b v4bVar = this.k2;
        if (v4bVar != null && v4bVar.Q) {
            v4bVar.y(true);
        }
    }

    public final boolean R0(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        if (this.P2) {
            return false;
        }
        e eVar = this.n1;
        if (eVar instanceof yx1) {
            yx1 yx1Var = (yx1) eVar;
            TLRPC.Chat chat = yx1Var.e;
            if (yx1Var.j() != null || ((hh2.T(chat) && chat.megagroup) || !hh2.T(chat))) {
                SharedPreferences.Editor edit = pq7.v1(this.Q2).c4.edit();
                edit.putBoolean("silent_" + yx1Var.a(), !z).commit();
            }
        }
        int i3 = 1;
        if (L(i0().getText())) {
            return true;
        }
        C();
        if (this.A0.f) {
            this.P2 = true;
            this.g3.J0(7, true, z, i, i2, j, z2, false, 0L);
            return true;
        }
        long j0 = j0();
        o42 o42Var = this.K1;
        if (o42Var != null) {
            i3 = o42Var.getSelectedItemsCount();
        }
        return el.Y(this.Q2, j0, e0() + i3, new kyc() {
            @Override
            public final void a(Object obj) {
                a52 a52Var = a52.this;
                a52Var.P2 = true;
                a52Var.g3.J0(7, true, z, i, i2, j, z2, false, ((Long) obj).longValue());
            }
        }, 0L);
    }

    public final void S() {
        int i;
        boolean z;
        float f;
        float f2;
        float f3;
        boolean z2;
        int i2;
        ?? r17;
        float f4;
        t32 t32Var;
        ?? r5;
        float f5;
        float f6;
        float M;
        float f7;
        float f8;
        boolean z3;
        float f9;
        float f10;
        float f11;
        w32 w32Var;
        if (this.d != null && this.K1 != null && !this.f4) {
            p00 p00Var = this.i3;
            p00Var.K = 0;
            RectF rectF = p00Var.A;
            RectF rectF2 = p00Var.y;
            int[] iArr = p00Var.b;
            float[] fArr = p00Var.k;
            p00Var.C = N0();
            l00 l00Var = this.b;
            p00Var.a(l00Var.getWidth());
            p00Var.c = l00Var.getHeight();
            p00Var.d = this.d.getWidth();
            p00Var.e = this.d.getHeight();
            boolean z4 = this.o1;
            if (z4) {
                i = 0;
            } else {
                i = this.W.c;
            }
            p00Var.f = i;
            p00Var.g = this.W.e;
            int i3 = this.w;
            p00Var.h = i3;
            p00Var.i = this.d.getWidth() - i3;
            p00Var.j = p0();
            for (int i4 = 0; i4 < 2; i4++) {
                fArr[i4] = (p00Var.f + iArr[i4]) - p00Var.j;
            }
            o42 o42Var = this.L1;
            if (o42Var != null && ((this.K1 instanceof v92) || (o42Var instanceof v92))) {
                z = true;
            } else {
                z = false;
            }
            p00Var.r = z;
            float f12 = 0.0f;
            if (z) {
                f = this.l1;
            } else {
                f = 0.0f;
            }
            p00Var.s = f;
            u72 u72Var = this.l2;
            if (u72Var != null) {
                f2 = u72Var.d;
            } else {
                f2 = 0.0f;
            }
            p00Var.l = f2;
            p00Var.a(this.j4);
            if (p00Var.m) {
                float f13 = p00Var.p;
                f3 = (cn.M(78.0f) * p00Var.o) + rl4.z(fArr[1], f13, p00Var.n, f13);
            } else if (p00Var.r) {
                float f14 = fArr[0];
                f3 = rl4.z(fArr[1], f14, p00Var.s, f14);
            } else {
                f3 = fArr[0];
            }
            float max = Math.max(f3, 0.0f);
            float f15 = p00Var.l;
            p00Var.u = rl4.z(0.0f, max, f15, max) - p00Var.t;
            p00Var.v = 1.0f - f15;
            int i5 = this.i4;
            p00Var.w = i5;
            if (Color.alpha(i5) == 255 && !z4) {
                z2 = true;
            } else {
                z2 = false;
            }
            p00Var.x = z2;
            int M2 = cn.M(7.0f);
            rectF2.setEmpty();
            p00Var.z = 0.0f;
            t32 t32Var2 = this.a2;
            if (t32Var2 != null && t32Var2.getVisibility() == 0 && t32Var2.getAlpha() > 0.0f) {
                float r0 = r0(p00Var) + t32Var2.getTop();
                float f16 = M2;
                i2 = 0;
                f4 = 1.0f;
                r17 = 1;
                rectF2.set(t32Var2.getX() + f16, r0 + f16, (t32Var2.getX() + t32Var2.getWidth()) - f16, (r0 + t32Var2.getHeight()) - f16);
                p00Var.z = t32Var2.getAlpha();
            } else {
                i2 = 0;
                r17 = 1;
                f4 = 1.0f;
            }
            rectF.setEmpty();
            p00Var.B = 0.0f;
            u32 u32Var = this.E2;
            if (u32Var != null) {
                t32Var = t32Var2;
                A(p00Var, u32Var, u32Var.getY(), M2, M2, u32Var.getAlpha());
            } else {
                t32Var = t32Var2;
            }
            u32 u32Var2 = this.P1;
            if (u32Var2 != null && (w32Var = this.O1) != null && w32Var.getAlpha() > 0.0f) {
                A(p00Var, u32Var2, u32Var2.getY(), M2 + w32Var.getTop() + ((int) this.c3), 0, u32Var2.getAlpha() * w32Var.getAlpha());
            }
            u32 u32Var3 = this.T1;
            if (u32Var3 != null) {
                if (t32Var != null && t32Var.getVisibility() == 0 && t32Var.getAlpha() != 0.0f) {
                    f11 = this.v0.e;
                } else {
                    f11 = 0.0f;
                }
                if (f11 < f4) {
                    A(p00Var, u32Var3, u32Var3.getTop(), 0, 0, (f4 - f11) * u32Var3.getAlpha());
                }
            }
            kp kpVar = this.L2;
            if (kpVar != null) {
                int i6 = i2;
                A(p00Var, kpVar, kpVar.getY(), i6 == 1 ? 1 : 0, i2, kpVar.getAlpha());
                r5 = i6;
            } else {
                r5 = i2;
            }
            p00Var.a((int) this.d0);
            p00Var.D = Math.max(p00Var.f, p00Var.u - cn.M(f4));
            o42 o42Var2 = this.L1;
            if (o42Var2 == null || u72Var == null || u72Var.d != 0.0f) {
                o42Var2 = this.K1;
            }
            if (this.K1.k()) {
                f5 = 0.0f;
            } else {
                f5 = f4;
            }
            o42 o42Var3 = this.L1;
            if (o42Var3 != null) {
                if (p00Var.m) {
                    f9 = p00Var.n;
                } else if (p00Var.r) {
                    f9 = p00Var.s;
                } else {
                    f9 = f4;
                }
                if (o42Var3.k()) {
                    f10 = 0.0f;
                } else {
                    f10 = f4;
                }
                f5 = rl4.z(f10, f5, f9, f5);
            }
            float M3 = cn.M(6.0f) + N0() + p00Var.f;
            if (!rectF2.isEmpty()) {
                M3 = rl4.z(rectF2.bottom + cn.M(5.33f), M3, p00Var.z, M3);
            }
            p00Var.E = M3;
            if (!o42Var2.l() && u72Var != null && u72Var.h && u72Var.g) {
                f6 = u72Var.d;
            } else {
                f6 = 0.0f;
            }
            p00Var.F = f6;
            if (rectF.isEmpty()) {
                M = p00Var.e;
            } else {
                M = rectF.top - cn.M(9.0f);
            }
            p00Var.G = M;
            p00Var.H = p00Var.B * f5;
            o42 o42Var4 = this.K1;
            o42 o42Var5 = this.L1;
            p00Var.a(iArr[r5]);
            p00Var.a(iArr[r17]);
            p00Var.a(p00Var.c);
            p00Var.a(p00Var.d);
            p00Var.a(p00Var.e);
            p00Var.a(p00Var.f);
            p00Var.a(p00Var.g);
            p00Var.a(p00Var.h);
            p00Var.a(p00Var.i);
            p00Var.a(p00Var.j);
            p00Var.a(fArr[r5]);
            p00Var.a(fArr[r17]);
            p00Var.a(p00Var.l);
            if (p00Var.m) {
                f7 = f4;
            } else {
                f7 = 0.0f;
            }
            p00Var.a(f7);
            p00Var.a(p00Var.n);
            p00Var.a(p00Var.o);
            p00Var.a(p00Var.p);
            p00Var.a(p00Var.q);
            if (p00Var.r) {
                f8 = f4;
            } else {
                f8 = 0.0f;
            }
            p00Var.a(f8);
            p00Var.a(p00Var.s);
            p00Var.a(p00Var.t);
            p00Var.a(p00Var.u);
            p00Var.a(p00Var.v);
            p00Var.a(p00Var.w >>> 16);
            p00Var.a(p00Var.w & 65535);
            if (p00Var.x) {
                f12 = f4;
            }
            p00Var.a(f12);
            p00Var.a(rectF2.left);
            p00Var.a(rectF2.top);
            p00Var.a(rectF2.right);
            p00Var.a(rectF2.bottom);
            p00Var.a(p00Var.z);
            p00Var.a(rectF.left);
            p00Var.a(rectF.top);
            p00Var.a(rectF.right);
            p00Var.a(rectF.bottom);
            p00Var.a(p00Var.B);
            p00Var.a(p00Var.C);
            p00Var.a(p00Var.D);
            p00Var.a(p00Var.E);
            p00Var.a(p00Var.F);
            p00Var.a(p00Var.G);
            p00Var.a(p00Var.H);
            if (o42Var4 == p00Var.M && o42Var5 == p00Var.N && p00Var.K == p00Var.L) {
                z3 = r5;
            } else {
                z3 = r17;
            }
            if (!z3) {
                int i7 = r5;
                while (true) {
                    if (i7 >= p00Var.K) {
                        break;
                    } else if (Float.compare(p00Var.I[i7], p00Var.J[i7]) != 0) {
                        z3 = r17;
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            float[] fArr2 = p00Var.J;
            p00Var.J = p00Var.I;
            p00Var.I = fArr2;
            p00Var.L = p00Var.K;
            p00Var.M = o42Var4;
            p00Var.N = o42Var5;
            if (z3) {
                p00Var.a++;
                this.f4 = r17;
                try {
                    H();
                } finally {
                    this.f4 = r5;
                }
            }
        }
    }

    public final void S0(boolean z) {
        e eVar;
        View view = this.S3;
        vn1 vn1Var = this.R3;
        if (view != null) {
            view.removeOnLayoutChangeListener(vn1Var);
            this.S3 = null;
        }
        if (z && (eVar = this.n1) != null && eVar.getFragmentView() != null) {
            View fragmentView = eVar.getFragmentView();
            this.S3 = fragmentView;
            fragmentView.addOnLayoutChangeListener(vn1Var);
        }
    }

    public final void T() {
        pe1 pe1Var = new pe1(this, getContext(), this.d1, LaunchActivity.R(), this.a, (byte) 1);
        this.J4 = pe1Var;
        pe1Var.p(new qb5(this));
        j42 j42Var = this.d;
        j42Var.addView(this.J4, j42Var.indexOfChild(this.P1), mgf.e(-1, -1, 83));
        pe1 pe1Var2 = this.J4;
        pe1Var2.getAdapter().c = false;
        pe1Var2.getAdapter().d = false;
        pe1Var2.getAdapter().e = false;
        e eVar = this.n1;
        boolean z = true;
        if (eVar instanceof yx1) {
            pe1Var2.getAdapter().q0 = false;
            yx1 yx1Var = (yx1) eVar;
            cf7 adapter = pe1Var2.getAdapter();
            yx1Var.j();
            TLRPC.Chat chat = yx1Var.e;
            adapter.getClass();
            adapter.p0 = chat;
            pe1Var2.getAdapter().V(yx1Var.x8);
            cf7 adapter2 = pe1Var2.getAdapter();
            if (yx1Var.e == null) {
                z = false;
            }
            adapter2.i0 = z;
        } else {
            pe1Var2.getAdapter().q0 = true;
            pe1Var2.getAdapter().V(null);
            pe1Var2.getAdapter().i0 = false;
        }
        pe1Var2.getAdapter().j0 = false;
        l1();
    }

    public final void T0(boolean z, boolean z2) {
        final boolean z3;
        boolean z4;
        final boolean z5;
        int i;
        float f;
        float f2;
        float measuredHeight;
        this.v0.a(z, z2);
        g14 i0 = i0();
        this.k1 = z;
        g14 i02 = i0();
        int i2 = 0;
        if (this.P1.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        o42 o42Var = this.K1;
        if (o42Var != this.s1 && o42Var != this.z1) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (this.k1 && z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i3 = 8;
        t32 t32Var = this.a2;
        float f3 = 1.0f;
        w32 w32Var = this.O1;
        float f4 = 0.0f;
        if (z2) {
            if (z3) {
                i3 = 0;
            }
            t32Var.setVisibility(i3);
            ViewPropertyAnimator animate = t32Var.animate();
            if (z5 && z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(320L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).setUpdateListener(new e32(this, (byte) 4)).withEndAction(new Runnable(this) {
                public final a52 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    a52 a52Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                a52Var.O1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                a52Var.a2.setVisibility(8);
                            }
                            a52Var.w1();
                            return;
                    }
                }
            }).start();
            w32Var.setVisibility(0);
            ViewPropertyAnimator animate2 = w32Var.animate();
            if (!z5 && z3) {
                measuredHeight = 0.0f;
            } else {
                measuredHeight = w32Var.getMeasuredHeight();
            }
            ViewPropertyAnimator translationY = animate2.translationY(measuredHeight);
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            translationY.alpha(f3).setDuration(320L).setInterpolator(m93Var).setUpdateListener(new e32(this, (byte) 0)).withEndAction(new Runnable(this) {
                public final a52 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r4;
                    boolean z6 = z3;
                    boolean z7 = z5;
                    a52 a52Var = this.b;
                    switch (b) {
                        case 0:
                            if (z7 || !z6) {
                                a52Var.O1.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (!z7 || !z6) {
                                a52Var.a2.setVisibility(8);
                            }
                            a52Var.w1();
                            return;
                    }
                }
            }).start();
        } else {
            if (z5 && z3) {
                i = 0;
            } else {
                i = 8;
            }
            t32Var.setVisibility(i);
            if (z5 && z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            t32Var.setAlpha(f);
            w1();
            if (z5 || !z3) {
                f3 = 0.0f;
            }
            w32Var.setAlpha(f3);
            if (z5 || !z3) {
                f4 = w32Var.getMeasuredHeight();
            }
            w32Var.setTranslationY(f4);
            if (z5 || !z3) {
                i2 = 8;
            }
            w32Var.setVisibility(i2);
        }
        if (i0 != i02) {
            i0.m(true);
            i02.setText(co.cloneSpans(i0.getText()));
            i02.getEditText().setAllowTextEntitiesIntersection(i0.getEditText().getAllowTextEntitiesIntersection());
            if (i0.getEditText().isFocused()) {
                i02.getEditText().requestFocus();
                i02.getEditText().setSelection(i0.getEditText().getSelectionStart(), i0.getEditText().getSelectionEnd());
            }
        }
        cn.g3(new ut0(this, (byte) 1));
    }

    public final void U() {
        ArrayList arrayList = this.q3;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u52 u52Var = (u52) arrayList.get(size);
            if ((u52Var != this.K1 || this.Q) && u52Var != this.L1) {
                arrayList.remove(size);
                u52Var.x();
                ViewParent parent = u52Var.getParent();
                j42 j42Var = this.d;
                if (parent == j42Var) {
                    j42Var.removeView(u52Var);
                }
            }
        }
    }

    public final void U0(int i, fi7 fi7Var) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        if (fi7Var != null && (chatAttachAlertPhotoLayout = this.s1) != null) {
            chatAttachAlertPhotoLayout.p0();
        }
        if (this.O2 == fi7Var && this.N2 == i) {
            return;
        }
        this.O2 = fi7Var;
        if (fi7Var != null && fi7Var.J2()) {
            if (this.O2.U3()) {
                i = 2;
            } else if (this.O2.g3()) {
                i = 1;
            } else {
                i = 0;
            }
        }
        this.N2 = i;
        if (this.O2 != null) {
            this.Z2 = 1;
            this.a3 = false;
        } else {
            this.Z2 = -1;
            this.a3 = true;
        }
        this.H2.f();
        m1(0);
    }

    public final void V(boolean z) {
        this.I4 = true;
        dismiss();
    }

    public final void V0(float f) {
        int i;
        float translationY = this.d.getTranslationY() - this.H1;
        this.H1 = this.d.getHeight() * f;
        this.d.setTranslationY(translationY);
        t72 t72Var = this.F1;
        if (t72Var != null) {
            t72Var.setSendTransitionProgress(f);
        }
        if (this.h) {
            i = Math.round((1.0f - f) * this.n);
        } else {
            i = 0;
        }
        this.f.setAlpha(i);
        this.b.invalidate();
    }

    public final void W() {
        ef efVar = this.H4;
        if (efVar != null) {
            this.H4 = null;
            efVar.dismiss();
        }
        va2 va2Var = this.v1;
        if (va2Var != null) {
            ef efVar2 = va2Var.A1;
            if (efVar2 != null) {
                va2Var.A1 = null;
                efVar2.dismiss();
            }
            f71 f71Var = va2Var.z1;
            if (f71Var != null && f71Var.isShowing()) {
                f71Var.W();
                f71Var.C0();
            }
        }
        va2 va2Var2 = this.w1;
        if (va2Var2 != null) {
            ef efVar3 = va2Var2.A1;
            if (efVar3 != null) {
                va2Var2.A1 = null;
                efVar3.dismiss();
            }
            f71 f71Var2 = va2Var2.z1;
            if (f71Var2 != null && f71Var2.isShowing()) {
                f71Var2.W();
                f71Var2.C0();
            }
        }
        if (PhotoViewer.D0() && PhotoViewer.r0().W0() && PhotoViewer.r0().e2 == this) {
            PhotoViewer.r0().C(false, true);
        }
        t02 t02Var = this.p1;
        if (t02Var != null) {
            this.p1 = null;
            t02Var.f(false);
        }
        i01 i01Var = this.q1;
        if (i01Var != null) {
            this.q1 = null;
            if (i01Var.isShowing()) {
                i01Var.dismiss();
            }
        }
        this.I4 = true;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.q0(false);
        }
        x32 x32Var = this.Q1;
        if (x32Var != null) {
            cn.x1(x32Var.getEditText());
        }
        a42 a42Var = this.b2;
        if (a42Var != null) {
            cn.x1(a42Var.getEditText());
        }
        c0();
        if (this.F4 != null) {
            this.F4 = null;
            P0();
        } else {
            o1 o1Var = this.R;
            if (o1Var != null) {
                cn.r(o1Var);
                this.R = null;
            }
            this.S = false;
            c();
            if (!this.Q) {
                this.Q = true;
                DialogInterface.OnDismissListener onDismissListener = this.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(this);
                }
                p();
            }
            this.E4 = true;
            try {
                d();
            } finally {
                this.E4 = false;
            }
        }
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A0(true);
        }
    }

    public final void W0(boolean z, boolean z2) {
        boolean z3;
        j42 j42Var;
        float f;
        fp0 fp0Var = this.k4;
        if (fp0Var.f == z) {
            ig4 ig4Var = fp0Var.h;
            if (ig4Var != null && ig4Var.h) {
                return;
            }
            float f2 = fp0Var.e;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f2 == f) {
                return;
            }
        }
        if (z2 && (j42Var = this.d) != null && j42Var.isAttachedToWindow()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l4 = !z3;
        try {
            fp0Var.a(z, z3);
        } finally {
            this.l4 = false;
        }
    }

    public final void X(int i) {
        int i2;
        if (!this.Q) {
            this.Q = true;
            c();
            this.H = (byte) 2;
            AnimatorSet animatorSet = new AnimatorSet();
            this.y = animatorSet;
            j42 j42Var = this.d;
            Property property = View.TRANSLATION_Y;
            if (j42Var != null) {
                i2 = j42Var.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(j42Var, property, cn.M(10.0f) + i2), ObjectAnimator.ofInt(this.f, up.d, 0));
            this.y.setDuration(180L);
            this.y.setInterpolator(m93.g);
            this.y.addListener(new i00(this, (byte) 0));
            j38.e().k(j38.l1, 512);
            this.y.start();
        }
        this.K1.z(i);
    }

    public final void X0(int i, boolean z) {
        if (this.O2 != null) {
            return;
        }
        this.Z2 = i;
        this.a3 = z;
    }

    public final void Y(o42 o42Var) {
        v92 v92Var = this.z1;
        if (o42Var == v92Var) {
            v92Var.i0 = false;
            ViewPropertyAnimator viewPropertyAnimator = v92Var.g0;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v92Var.g0 = null;
            }
            v92Var.R.setAlpha(0.0f);
            v92Var.b0 = null;
            u92 u92Var = v92Var.P;
            ArrayList arrayList = u92Var.b;
            for (int i = 0; i < arrayList.size(); i++) {
                ArrayList arrayList2 = ((t92) arrayList.get(i)).h;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    s92 s92Var = (s92) arrayList2.get(i2);
                    x8b x8bVar = s92Var.s;
                    if (x8bVar != null) {
                        x8bVar.b(s92Var.O.z);
                        s92Var.s = null;
                    }
                }
            }
            arrayList.clear();
            u92Var.c.clear();
            u92Var.h = new ArrayList();
            u92Var.d = new HashMap();
            u92Var.requestLayout();
            v92Var.f0();
        }
        o42Var.setVisibility(8);
        if (o42Var != this.s1) {
            ViewParent parent = o42Var.getParent();
            j42 j42Var = this.d;
            if (parent == j42Var) {
                j42Var.removeView(o42Var);
            }
        }
        o42Var.C();
    }

    public final void Y0(String str) {
        boolean z = true;
        this.c2 = (byte) 1;
        this.J0 = true;
        this.e2 = false;
        this.T2 = false;
        this.E2.setVisibility(8);
        this.y2.setText(str);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            a52 a52Var = chatAttachAlertPhotoLayout.d;
            if (a52Var.c2 == 0 || a52Var.J0) {
                z = false;
            }
            chatAttachAlertPhotoLayout.E1 = z;
        }
    }

    public final void Z(int i) {
        this.e2 = true;
        this.E2.setVisibility(0);
        this.L0 = true;
        this.M0 = i;
        this.c2 = (byte) 0;
        this.J0 = false;
        this.K0 = false;
        this.N0 = null;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            this.y2.setTranslationY(0.0f);
            t7Var.setVisibility(8);
        }
    }

    public final void Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a52.Z0(boolean):void");
    }

    @Override
    public final void a() {
        this.K1.K();
        if (this.k2 != null) {
            m0();
        }
        cn.k2(xo6.M0(2131754917, "AccDescrAttachButton"));
        if (!this.T2 && !this.S2) {
            K();
        }
    }

    public final void a0(c cVar) {
        String M0 = xo6.M0(2131752045, null);
        a01 a01Var = this.y2;
        a01Var.setText(M0);
        this.e2 = false;
        this.E2.setVisibility(8);
        this.c2 = (byte) 1;
        this.J0 = true;
        this.K0 = true;
        this.r1 = false;
        this.N0 = cVar;
        t7 t7Var = this.z2;
        if (t7Var != null) {
            a01Var.setTranslationY(-cn.M(8.0f));
            t7Var.setVisibility(0);
            t7Var.setClickable(true);
            t7Var.setAlpha(1.0f);
            t7Var.setScaleX(1.0f);
            t7Var.setScaleY(1.0f);
        }
    }

    public final void a1(long r19, java.lang.String r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a52.a1(long, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void b0(v42 v42Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        if (this.c2 == 0 && !this.f2 && !this.J0 && !this.R0) {
            z2 = false;
        } else {
            z2 = true;
        }
        CharSequence charSequence = null;
        if (z) {
            v42Var.c = xo6.M0(2131753911, null);
            v42Var.d = new ut0(this, (byte) 2);
            v42Var.e = (byte) 3;
        } else if (this.A2 || z2) {
            a01 a01Var = this.y2;
            if (a01Var != null) {
                charSequence = a01Var.getText();
            }
            v42Var.c = charSequence;
            if (this.Q0 && this.c2 != 2 && this.A2 && !z2) {
                v42Var.d = new ut0(this, (byte) 3);
                v42Var.e = (byte) 2;
            }
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (!z && chatAttachAlertPhotoLayout != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((z3 || z) && this.A2 && this.c2 == 0 && !this.f2) || (z3 && !this.J0 && !this.f2 && ((this.c2 != 0 || !this.A2) && (this.S2 || this.T2)))) {
            z4 = true;
        } else {
            z4 = false;
        }
        v42Var.g = z4;
        if (z3 && this.A2 && this.r1) {
            chatAttachAlertPhotoLayout.getClass();
            if (ChatAttachAlertPhotoLayout.z0()) {
                z5 = true;
                v42Var.h = z5;
                if (z3 || !this.K0 || this.z2 == null) {
                    z6 = false;
                }
                v42Var.i = z6;
            }
        }
        z5 = false;
        v42Var.h = z5;
        if (z3) {
        }
        z6 = false;
        v42Var.i = z6;
    }

    public final void b1(e eVar) {
        if ((eVar instanceof yx1) && hh2.V(((yx1) eVar).e)) {
            new d61(this.B2, this.a).f(pq7.v1(this.Q2).r4.w1.f(), new c12(this, eVar, (byte) 6)).j();
        }
    }

    @Override
    public final void c() {
        c0();
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            g9b g9bVar = this.U3;
            if (g9bVar != null) {
                g9bVar.d();
            }
            AnimatorSet animatorSet2 = this.V3;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.y = null;
            this.H = (byte) 0;
        }
    }

    public final void c0() {
        o42 o42Var;
        if (this.H == 1) {
            p00 p00Var = this.i3;
            float f = p00Var.t;
            g9b g9bVar = this.U3;
            if (g9bVar != null) {
                this.U3 = null;
                g9bVar.d();
            }
            AnimatorSet animatorSet = this.V3;
            if (animatorSet != null) {
                this.V3 = null;
                animatorSet.cancel();
            }
            Float valueOf = Float.valueOf(400.0f);
            g42 g42Var = this.T3;
            g42Var.getClass();
            g42Var.a(this, valueOf);
            this.H = (byte) 0;
            AnimatorSet animatorSet2 = this.y;
            if (animatorSet2 != null) {
                this.y = null;
                animatorSet2.end();
            }
            jr1 jr1Var = this.W3;
            this.W3 = null;
            if (jr1Var != null) {
                jr1Var.run();
            }
            this.E2.setTranslationY(0.0f);
            ValueAnimator valueAnimator = this.X3;
            if (valueAnimator != null) {
                this.X3 = null;
                valueAnimator.cancel();
            }
            if (f > 0.0f && (o42Var = this.K1) != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat.addUpdateListener(new gm(this, o42Var, (byte) 7));
                ofFloat.addListener(new v5(this, o42Var, (byte) 15));
                ofFloat.setDuration(120L);
                ofFloat.setInterpolator(m93.f);
                this.X3 = ofFloat;
                ofFloat.start();
                return;
            }
            p00Var.t = 0.0f;
            o42 o42Var2 = this.K1;
            if (o42Var2 != null) {
                o42Var2.setTranslationY(0.0f);
            }
        }
    }

    public final boolean c1(boolean z, boolean z2) {
        boolean z3;
        Integer num;
        boolean z4;
        x32 x32Var;
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        int i2;
        float f7;
        float f8;
        float f9;
        o42 o42Var;
        float f10;
        float M;
        long P1;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float M2;
        this.w0.a(z, true);
        u32 u32Var = this.P1;
        if (u32Var.getTag() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z == z3) {
            return false;
        }
        AnimatorSet animatorSet = this.Y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        u32Var.setTag(num);
        x32 x32Var2 = this.Q1;
        if (x32Var2.getEditText().isFocused()) {
            j(x32Var2.getEditText());
        }
        x32Var2.m(true);
        this.b2.m(true);
        u72 u72Var = this.l2;
        u32 u32Var2 = this.E2;
        u32 u32Var3 = this.T1;
        if (z) {
            if (!this.R0) {
                u32Var.setVisibility(0);
            }
            u32Var3.setVisibility(0);
        } else if (this.e2 && !u72Var.f) {
            u32Var2.setVisibility(0);
        }
        o42 o42Var2 = this.K1;
        if ((o42Var2 == this.s1 || o42Var2 == this.z1) && this.k1) {
            z4 = true;
        } else {
            z4 = false;
        }
        t32 t32Var = this.a2;
        w32 w32Var = this.O1;
        c42 c42Var = this.U1;
        float f20 = 1.0f;
        if (z2) {
            this.Y1 = new AnimatorSet();
            if (z4) {
                t32Var.setVisibility(0);
            }
            ArrayList arrayList = new ArrayList();
            Property property = View.ALPHA;
            if (z) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(u32Var, property, f11));
            if (z && !z4) {
                f12 = 1.0f;
            } else {
                f12 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(w32Var, property, f12));
            if (z && !z4) {
                w32Var.setVisibility(0);
                x32Var = x32Var2;
                arrayList.add(ObjectAnimator.ofFloat(w32Var, View.TRANSLATION_Y, 0.0f));
            } else {
                x32Var = x32Var2;
            }
            if (z && z4) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(t32Var, property, f13));
            Property property2 = View.SCALE_X;
            if (z) {
                f14 = 1.0f;
            } else {
                f14 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(u32Var3, property2, f14));
            Property property3 = View.SCALE_Y;
            if (z) {
                f15 = 1.0f;
            } else {
                f15 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(u32Var3, property3, f15));
            if (z) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(u32Var3, property, f16));
            if (z) {
                f17 = 1.0f;
            } else {
                f17 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(c42Var, property2, f17));
            if (z) {
                f18 = 1.0f;
            } else {
                f18 = 0.2f;
            }
            arrayList.add(ObjectAnimator.ofFloat(c42Var, property3, f18));
            if (u72Var.f) {
                Property property4 = View.TRANSLATION_Y;
                if (z) {
                    M2 = 0.0f;
                } else {
                    M2 = cn.M(48.0f);
                }
                arrayList.add(ObjectAnimator.ofFloat(u32Var, property4, M2));
            } else if (this.e2) {
                Property property5 = View.TRANSLATION_Y;
                if (z) {
                    f19 = cn.M(36.0f);
                } else {
                    f19 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(u32Var2, property5, f19));
                if (z) {
                    f20 = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(u32Var2, property, f20));
            }
            if (z4) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new e32(this, (byte) 3));
                arrayList.add(ofFloat);
            }
            this.Y1.playTogether(arrayList);
            this.Y1.setInterpolator(new DecelerateInterpolator());
            this.Y1.setDuration(180L);
            this.Y1.addListener(new y5(this, z, z4, (byte) 3));
            this.Y1.start();
            i = 0;
        } else {
            x32Var = x32Var2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            u32Var.setAlpha(f);
            if (z && z4) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            w32Var.setAlpha(f2);
            if (z && !z4) {
                i = 0;
                w32Var.setVisibility(0);
                f3 = 0.0f;
                w32Var.setTranslationY(0.0f);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.2f;
            }
            u32Var3.setScaleX(f4);
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.2f;
            }
            u32Var3.setScaleY(f5);
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = f3;
            }
            u32Var3.setAlpha(f6);
            if (z && z4) {
                i2 = i;
            } else {
                i2 = 8;
            }
            t32Var.setVisibility(i2);
            if (z && z4) {
                f7 = 1.0f;
            } else {
                f7 = f3;
            }
            t32Var.setAlpha(f7);
            if (z) {
                f8 = 1.0f;
            } else {
                f8 = 0.2f;
            }
            c42Var.setScaleX(f8);
            if (z) {
                f9 = 1.0f;
            } else {
                f9 = 0.2f;
            }
            c42Var.setScaleY(f9);
            if (u72Var.f) {
                if (z) {
                    M = f3;
                } else {
                    M = cn.M(48.0f);
                }
                u32Var.setTranslationY(M);
            } else if (this.e2 && ((o42Var = this.K1) == null || o42Var.X())) {
                if (z) {
                    f10 = cn.M(84.0f);
                } else {
                    f10 = f3;
                }
                u32Var2.setTranslationY(f10);
            }
            if (!z) {
                u32Var.setVisibility(4);
                u32Var3.setVisibility(4);
            }
            if (z4) {
                w1();
            }
        }
        if (z) {
            i = Math.max(1, this.K1.getSelectedItemsCount());
        }
        c42Var.g(i, z2);
        if (this.O2 != null) {
            P1 = 0;
        } else {
            P1 = pq7.v1(this.Q2).P1(j0());
        }
        c42Var.i(e0() + this.K1.getSelectedItemsCount(), P1, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) x32Var.getLayoutParams();
        int max = Math.max(cn.M(48.0f), c42Var.l());
        if (marginLayoutParams.rightMargin != max) {
            marginLayoutParams.rightMargin = max;
            x32Var.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override
    public void d() {
        u42 u42Var = this.g3;
        if (u42Var != null && !this.E4) {
            o1 o1Var = new o1(this, (byte) 16);
            this.F4 = o1Var;
            u42Var.u(o1Var);
            return;
        }
        this.F4 = null;
        P0();
    }

    public final void d0(EditTextBoldCursor editTextBoldCursor, boolean z, int i) {
        if (!this.Q) {
            if (editTextBoldCursor.isFocusable() && editTextBoldCursor.isShown()) {
                u(true, false);
                editTextBoldCursor.requestFocus();
                if (z) {
                    cn.g3(new c12(this, editTextBoldCursor, (byte) 7));
                }
            } else if (i > 0) {
                cn.h3(new mv1(this, editTextBoldCursor, z, i, (byte) 1), 50L);
            } else {
                this.D2 = false;
            }
        }
    }

    public final void d1(o42 o42Var) {
        long j = this.i2;
        rb2 rb2Var = this.X0;
        if (o42Var == rb2Var) {
            j = rb2Var.O;
        } else if (o42Var == this.s1) {
            j = 1;
        } else if (o42Var == this.u1) {
            j = 3;
        } else if (o42Var == this.y1) {
            j = 4;
        } else if (o42Var == this.t1) {
            j = 5;
        } else if (o42Var == this.x1) {
            j = 6;
        } else if (o42Var == this.v1) {
            j = 9;
        } else if (o42Var == this.A1) {
            j = 10;
        } else if (o42Var == this.B1) {
            j = 11;
        } else if (o42Var == this.w1) {
            j = 12;
        } else if (o42Var == this.C1) {
            j = 14;
        } else if (o42Var == this.D1) {
            j = 13;
        } else if (o42Var == this.E1) {
            j = 16;
        } else if (o42Var == this.F1) {
            j = 17;
        }
        e1(o42Var, j, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != j38.V0 && i != j38.f5 && i != j38.H1) {
            if (i == j38.o5) {
                this.O0 = pq7.v1(hwc.w0).I0();
                return;
            }
            return;
        }
        t42 t42Var = this.H2;
        if (t42Var != null) {
            t42Var.f();
        }
    }

    @Override
    public final void dismiss() {
        boolean z;
        a42 a42Var;
        x32 x32Var;
        if (!this.K1.y() && !this.Q) {
            o42 o42Var = this.K1;
            t72 t72Var = this.F1;
            if (o42Var == t72Var && t72Var != null && !t72Var.c0 && t72Var.d1 != null) {
                z = true;
            } else {
                z = false;
            }
            this.G1 = z;
            if (!z && (x32Var = this.Q1) != null) {
                j(x32Var.getEditText());
            }
            if (!this.G1 && (a42Var = this.b2) != null) {
                j(a42Var.getEditText());
            }
            e eVar = this.n1;
            if (eVar == null) {
                eVar = LaunchActivity.R();
            }
            boolean z2 = this.I4;
            h8c h8cVar = this.a;
            if (!z2 && eVar != null && this.K1.getSelectedItemsCount() > 0 && !this.J0) {
                if (!this.G4) {
                    this.G4 = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, eVar.getParentActivity());
                    String M0 = xo6.M0(2131751322, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131751323, null);
                    alertDialog$Builder.j(xo6.M0(2131751329, null), new d32(this, (byte) 0));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), new d32(this, (byte) 3));
                    efVar.setOnCancelListener(new zu0(this, (byte) 3));
                    efVar.R = new n1(this, (byte) 14);
                    this.H4 = efVar;
                    efVar.show();
                    TextView textView = (TextView) efVar.d(-1);
                    if (textView != null) {
                        n9c.X(textView, l8c.k7, h8cVar);
                        return;
                    }
                    return;
                }
                return;
            }
            int i = 0;
            while (true) {
                o42[] o42VarArr = this.I1;
                if (i >= o42VarArr.length) {
                    break;
                }
                o42 o42Var2 = o42VarArr[i];
                if (o42Var2 != null && this.K1 != o42Var2) {
                    o42Var2.y();
                }
                i++;
            }
            cn.s3(this, or2.p(l8c.u0(l8c.U6, h8cVar), 0), true, new d32(this, (byte) 14));
            if (eVar != null) {
                cn.p3(this, eVar.isLightStatusBar());
            }
            this.l3 = false;
            super.dismiss();
            this.I4 = false;
        }
    }

    public final int e0() {
        ji7 ji7Var;
        hi7 hi7Var;
        e eVar = this.n1;
        if (!(eVar instanceof yx1) || (ji7Var = ((yx1) eVar).B5) == null || (hi7Var = ji7Var.b) == null) {
            return 0;
        }
        return hi7Var.g.size();
    }

    public final void e1(o42 o42Var, long j, boolean z) {
        boolean z2;
        boolean z3;
        i92 i92Var;
        i92 i92Var2;
        u52 u52Var;
        int i;
        int M;
        int customActionBarBackground;
        int i2;
        int i3;
        a52 a52Var = this;
        float f = 0.0f;
        Float valueOf = Float.valueOf(0.0f);
        if (a52Var.C2 == null && a52Var.L1 == null && a52Var.Y1 == null) {
            o42 o42Var2 = a52Var.K1;
            if (o42Var2 == o42Var) {
                o42Var2.V();
                return;
            }
            va2 va2Var = a52Var.w1;
            e eVar = a52Var.n1;
            if (o42Var == va2Var && !hwc.h(a52Var.Q2).p()) {
                new z19(eVar, 39, false).show();
                return;
            }
            int i4 = (j > 1L ? 1 : (j == 1L ? 0 : -1));
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            a52Var.z0.a(z2, z);
            a52Var.B0.c(Long.valueOf(j), z);
            a52Var.K2 = false;
            a52Var.I2 = false;
            a52Var.M2 = 0.0f;
            a52Var.L2.setVisibility(8);
            RadialProgressView radialProgressView = a52Var.J2;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.1f);
            radialProgressView.setScaleY(0.1f);
            radialProgressView.setVisibility(8);
            u32 u32Var = a52Var.E2;
            u32Var.setAlpha(1.0f);
            u32Var.setTranslationY(a52Var.M2);
            int i5 = 0;
            while (true) {
                LongSparseArray longSparseArray = a52Var.J1;
                if (i5 >= longSparseArray.size()) {
                    break;
                }
                ((u52) longSparseArray.valueAt(i5)).setMeasureOffsetY(0);
                i5++;
            }
            a52Var.i2 = j;
            v32 v32Var = a52Var.F2;
            int childCount = v32Var.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                View childAt = v32Var.getChildAt(i6);
                float f2 = f;
                if (childAt instanceof q42) {
                    ((q42) childAt).b(true);
                } else if (childAt instanceof p42) {
                    ((p42) childAt).a(true);
                }
                i6++;
                f = f2;
            }
            float f3 = f;
            a52Var.L1 = o42Var;
            v4b v4bVar = a52Var.k2;
            if (v4bVar != null) {
                v4bVar.x(false);
            }
            u72 u72Var = a52Var.l2;
            if (u72Var.d == f3) {
                a52Var.p1(a52Var.L1);
            }
            if (a52Var.L1.r() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (u72Var.g != z3) {
                u72Var.g = z3;
                u72Var.a();
            }
            a52Var.R();
            a52Var.K1.D();
            o42 o42Var3 = a52Var.L1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
            if (o42Var3 == chatAttachAlertPhotoLayout) {
                chatAttachAlertPhotoLayout.setCheckCameraWhenShown(true);
            }
            a52Var.L1.T(a52Var.K1);
            a52Var.L1.setVisibility(0);
            a52Var.B(a52Var.L1);
            a52Var.J();
            if (o42Var.getParent() != null) {
                a52Var.d.removeView(a52Var.L1);
            }
            int indexOfChild = a52Var.d.indexOfChild(a52Var.K1);
            if (a52Var.L1.getParent() != a52Var.d) {
                O0(a52Var.L1);
                j42 j42Var = a52Var.d;
                o42 o42Var4 = a52Var.L1;
                if (o42Var4 != a52Var.x1) {
                    indexOfChild++;
                }
                j42Var.addView(o42Var4, indexOfChild, mgf.c(-1.0f, -1));
            }
            ut0 ut0Var = new ut0(a52Var, (byte) 7);
            o42 o42Var5 = a52Var.K1;
            boolean z4 = o42Var5 instanceof v92;
            g42 g42Var = a52Var.m1;
            if (!z4 && !(a52Var.L1 instanceof v92)) {
                if (z) {
                    AnimatorSet animatorSet = a52Var.s2;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        a52Var.s2 = null;
                    }
                    a52Var.V0 = false;
                    if (u72Var.f) {
                        u72Var.f = false;
                        a52Var.x0.a(false, true);
                        if (a52Var.e2 && a52Var.P1.getTag() == null) {
                            u32Var.setVisibility(0);
                        }
                        if (eVar != null) {
                            cn.p3(a52Var, eVar.isLightStatusBar());
                        }
                    }
                    a52Var.S();
                    p00 p00Var = a52Var.i3;
                    p00Var.p = Math.max(p00Var.k[0], f3);
                    p00Var.q = p00Var.u;
                    p00Var.n = f3;
                    p00Var.o = f3;
                    p00Var.m = true;
                    a52Var.L1.setAlpha(f3);
                    o42 o42Var6 = a52Var.K1;
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(a52Var.K1, g42Var, 0.0f, 1.0f), ObjectAnimator.ofFloat(u72Var, u72.i, u72Var.d, 0.0f));
                    animatorSet2.setDuration(180L);
                    animatorSet2.setInterpolator(m93.f);
                    a52Var = this;
                    animatorSet2.addListener(new f42(a52Var, p00Var, ut0Var, o42Var6, (byte) 0));
                    a52Var.C2 = animatorSet2;
                    o42 o42Var7 = a52Var.K1;
                    g42Var.getClass();
                    g42Var.a(o42Var7, valueOf);
                    animatorSet2.start();
                } else {
                    o42Var5.setAlpha(f3);
                    ut0Var.run();
                    a52Var.u1();
                    a52Var.d.invalidate();
                }
            } else {
                int max = Math.max(a52Var.L1.getWidth(), a52Var.K1.getWidth());
                o42 o42Var8 = a52Var.L1;
                if (o42Var8 instanceof v92) {
                    o42Var8.setTranslationX(max);
                    o42 o42Var9 = a52Var.K1;
                    if ((o42Var9 instanceof ChatAttachAlertPhotoLayout) && (i92Var2 = ((ChatAttachAlertPhotoLayout) o42Var9).h0) != null) {
                        i92Var2.setVisibility(4);
                    }
                } else {
                    a52Var.K1.setTranslationX(-max);
                    o42 o42Var10 = a52Var.L1;
                    if (o42Var10 == chatAttachAlertPhotoLayout && (i92Var = ((ChatAttachAlertPhotoLayout) o42Var10).h0) != null) {
                        i92Var.setVisibility(0);
                    }
                }
                a52Var.L1.setAlpha(1.0f);
                a52Var.K1.setAlpha(1.0f);
                o42 o42Var11 = a52Var.K1;
                if (z) {
                    g42Var.getClass();
                    g42Var.a(o42Var11, valueOf);
                    a52Var.d.getViewTreeObserver().addOnPreDrawListener(new wi1(a52Var, o42Var, ut0Var, (byte) 1));
                } else {
                    o42Var11.E(1.0f);
                    a52Var.L1.E(1.0f);
                    a52Var.K1.u();
                    a52Var.L1.u();
                    a52Var.d.invalidate();
                    o42 o42Var12 = a52Var.K1;
                    Float valueOf2 = Float.valueOf(1.0f);
                    g42Var.getClass();
                    g42Var.a(o42Var12, valueOf2);
                    ut0Var.run();
                }
            }
            a aVar = a52Var.j2;
            if (aVar != null) {
                boolean z5 = o42Var instanceof u52;
                if (z5) {
                    u52Var = (u52) o42Var;
                } else {
                    u52Var = null;
                }
                if (u52Var != null && u52Var.l0) {
                    int customActionBarColorKey = u52Var.getCustomActionBarColorKey();
                    h8c h8cVar = a52Var.a;
                    if (customActionBarColorKey >= 0) {
                        customActionBarBackground = l8c.u0(customActionBarColorKey, h8cVar);
                    } else {
                        customActionBarBackground = u52Var.getCustomActionBarBackground();
                    }
                    int i7 = customActionBarBackground;
                    boolean z6 = u52Var.o0;
                    a52Var.e1 = z6;
                    a52Var.p3 = i7;
                    a52Var.o3 = true;
                    ny0 ny0Var = new ny0();
                    if (z6) {
                        i2 = i7;
                    } else {
                        i2 = 0;
                    }
                    ny0Var.c(ny0Var.a, i2, h8cVar);
                    if (z6) {
                        i3 = i7;
                    } else {
                        i3 = 0;
                    }
                    ny0Var.c(ny0Var.b, i3, h8cVar);
                    aVar.updateColors();
                    ny0Var.b(aVar, 1.0f);
                    aVar.invalidate();
                    if (v4bVar != null) {
                        int a = ny0Var.a(l8c.A6);
                        v4bVar.setTitleColor(a);
                        i = 0;
                        v4bVar.c0(a, false);
                        v4bVar.b0(ny0Var.a(l8c.o8), false);
                        v4bVar.g0();
                    } else {
                        i = 0;
                    }
                    a52Var.M(i7);
                } else {
                    i = 0;
                    if (a52Var.o3) {
                        a52Var.o3 = false;
                        a52Var.e1 = false;
                        aVar.updateColors();
                        aVar.invalidate();
                        a52Var.v1();
                        a52Var.B0();
                    }
                }
                if (i4 != 0 && j != 6 && j != 17 && !z5) {
                    if (j == 4) {
                        M = cn.M(84.0f);
                    } else {
                        M = i;
                    }
                } else {
                    M = cn.M(46.0f);
                }
                aVar.setForcedMenuWidth(M);
            }
        }
    }

    public final View[] f0() {
        u32 u32Var;
        u32 u32Var2;
        u32 u32Var3;
        kp kpVar;
        RadialProgressView radialProgressView;
        View[] viewArr = this.s3;
        if (viewArr == null && (u32Var = this.P1) != null && (u32Var2 = this.T1) != null && (u32Var3 = this.E2) != null && (kpVar = this.L2) != null && (radialProgressView = this.J2) != null) {
            View[] viewArr2 = {u32Var, u32Var2, u32Var3, kpVar, radialProgressView};
            this.s3 = viewArr2;
            return viewArr2;
        }
        return viewArr;
    }

    public final void f1(boolean z, Boolean bool) {
        a52 a52Var;
        if (this.v1 == null) {
            a52Var = this;
            va2 va2Var = new va2(a52Var, getContext(), false, this.a, bool);
            a52Var.v1 = va2Var;
            a52Var.I1[1] = va2Var;
            va2Var.setDelegate(new d32(a52Var, (byte) 18));
        } else {
            a52Var = this;
        }
        a52Var.e1(a52Var.v1, 9L, z);
    }

    @Override
    public final boolean g(Rect rect) {
        View view;
        e eVar = this.n1;
        if (eVar != null) {
            view = eVar.getFragmentView();
        } else {
            view = null;
        }
        if (view == null || !view.isAttachedToWindow() || view.getWidth() <= 0) {
            return false;
        }
        int[] iArr = this.P3;
        view.getLocationOnScreen(iArr);
        View view2 = this.b;
        if (view2.getWidth() <= 0) {
            view2 = view.getRootView();
        }
        int[] iArr2 = this.Q3;
        view2.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        rect.set(i, 0, view.getWidth() + i, view2.getHeight());
        return true;
    }

    public final TLRPC.Chat g0() {
        e eVar = this.n1;
        if (eVar instanceof yx1) {
            return ((yx1) eVar).e;
        }
        return pq7.v1(this.Q2).N0(Long.valueOf(-this.d1));
    }

    public final void g1(int i) {
        RecyclerView recyclerView;
        int i2;
        w42 w42Var = this.r3;
        int i3 = w42Var.c - i;
        if (i3 > 0) {
            o42 o42Var = this.K1;
            if (o42Var != null) {
                recyclerView = o42Var.getKeyboardList();
            } else {
                recyclerView = null;
            }
            if (recyclerView != null && recyclerView.isShown() && recyclerView.getLayoutManager() != null) {
                if (recyclerView.canScrollVertically(1)) {
                    i2 = (recyclerView.computeVerticalScrollRange() - recyclerView.computeVerticalScrollOffset()) - recyclerView.computeVerticalScrollExtent();
                } else {
                    i2 = 0;
                }
                i3 = Math.min(i3, Math.max(0, i2));
            }
            if (i3 > 0) {
                w42Var.c -= i3;
                this.d.requestLayout();
            }
        }
    }

    @Override
    public final ArrayList h() {
        ArrayList<p9c> themeDescriptions;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            o42[] o42VarArr = this.I1;
            if (i < o42VarArr.length) {
                o42 o42Var = o42VarArr[i];
                if (o42Var != null && (themeDescriptions = o42Var.getThemeDescriptions()) != null) {
                    arrayList.addAll(themeDescriptions);
                }
                i++;
            } else {
                arrayList.add(new p9c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.c5));
                return arrayList;
            }
        }
    }

    public final float h0() {
        u32 u32Var = this.P1;
        float alpha = 1.0f - u32Var.getAlpha();
        return u32Var.getMeasuredHeight() - (alpha * (u32Var.getMeasuredHeight() - cn.M(84.0f)));
    }

    public final void h1(boolean z) {
        int i = 0;
        this.y3 = false;
        o42 o42Var = this.x3;
        if (o42Var != null) {
            this.x3 = null;
            o42Var.H();
        }
        o42 o42Var2 = this.K1;
        if (o42Var2 == null) {
            return;
        }
        this.x3 = o42Var2;
        w42 w42Var = this.r3;
        int i2 = w42Var.a;
        int i3 = this.e0;
        if (i3 < 0) {
            i3 = this.W.g;
        }
        this.z3 = Math.max(i2, Math.max(0, i3 - this.W.e));
        this.A3 = w42Var.a;
        this.B3 = z;
        if ((this.K1 instanceof u52) && !this.K2) {
            if (z) {
                i = 8;
            }
            this.E2.setVisibility(i);
        }
        this.x3.I(z);
    }

    public final g14 i0() {
        o42 o42Var;
        if (this.k1 && ((o42Var = this.K1) == this.s1 || o42Var == this.z1)) {
            return this.b2;
        }
        return this.Q1;
    }

    public final void i1() {
        o42 o42Var;
        int i;
        int i2;
        if (this.Q1 != null && this.b2 != null && (o42Var = this.K1) != null) {
            boolean z = true;
            if (o42Var.getOwnEmojiPanelView() != null) {
                if (this.K1.q()) {
                    i2 = this.K1.getOwnEmojiPadding();
                } else {
                    i2 = 0;
                }
            } else {
                g14 i0 = i0();
                if (i0.e) {
                    i = i0.getEmojiPadding();
                } else {
                    i = 0;
                }
                if (i0.Q) {
                    this.t3 = true;
                }
                i2 = i;
            }
            f00 f00Var = this.K;
            if (i2 > 0) {
                this.t3 = false;
                if (f00Var.w != i2 || f00Var.s == 1 || this.u3) {
                    this.u3 = false;
                    f00Var.g(i2);
                    s0(q0());
                }
            } else if (f00Var.w != 0 && !this.u3) {
                this.u3 = true;
                if (!this.t3 || this.J) {
                    z = false;
                }
                f00Var.i(z);
            }
        }
    }

    public final long j0() {
        e eVar = this.n1;
        if (eVar instanceof yx1) {
            return ((yx1) eVar).a();
        }
        return this.d1;
    }

    public final int k0() {
        t32 t32Var;
        int N0 = N0() + cn.M(7.0f);
        if (this.k1 && (t32Var = this.a2) != null && t32Var.getVisibility() == 0 && t32Var.getAlpha() > 0.0f) {
            return cn.Y1(t32Var.getAlpha(), N0, t32Var.getMeasuredHeight() + cn.M(11.0f) + cn.M(1.0f) + l0());
        }
        return N0;
    }

    public final void k1(boolean z, boolean z2) {
        o42 o42Var;
        float f;
        int i;
        boolean z3;
        this.x0.a(z, z2);
        u72 u72Var = this.l2;
        if (z != u72Var.f) {
            u72Var.f = z;
            AnimatorSet animatorSet = this.s2;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.s2 = null;
            }
            u32 u32Var = this.E2;
            if (!z && this.e2 && this.P1.getTag() == null) {
                u32Var.setVisibility(0);
            }
            e eVar = this.n1;
            if (eVar != null) {
                if (z) {
                    if (this.k3) {
                        i = l8c.ch;
                    } else {
                        i = l8c.b5;
                    }
                    if (or2.h(l8c.u0(i, this.a)) > 0.699999988079071d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    cn.p3(this, z3);
                } else {
                    cn.p3(this, eVar.isLightStatusBar());
                }
            }
            float f2 = 0.0f;
            if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.s2 = animatorSet2;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                animatorSet2.setDuration(Math.abs(f - u72Var.d) * 180.0f);
                ArrayList arrayList = new ArrayList();
                ro roVar = u72.i;
                if (z) {
                    f2 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(u72Var, roVar, f2));
                this.s2.playTogether(arrayList);
                this.s2.addListener(new a8((byte) 14, this, z));
                this.s2.setInterpolator(m93.g);
                this.s2.setDuration(220L);
                this.s2.start();
                return;
            }
            if (z && this.e2 && ((o42Var = this.K1) == null || o42Var.X())) {
                u32Var.setVisibility(4);
            }
            if (z) {
                f2 = 1.0f;
            }
            u72Var.b(f2);
        }
    }

    public final int l0() {
        return (cn.M(6.0f) + (cn.M(23.0f) + ((N0() / 2) - cn.M(1.0f)))) - cn.M(11.0f);
    }

    public final void l1() {
        float alpha;
        int[] iArr = this.S1;
        x32 x32Var = this.Q1;
        x32Var.getLocationOnScreen(iArr);
        if (this.J4 != null) {
            o42 o42Var = this.K1;
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
            if ((o42Var == chatAttachAlertPhotoLayout || o42Var == this.z1) && this.k1) {
                t32 t32Var = this.a2;
                alpha = (t32Var.getAlpha() * t32Var.getMeasuredHeight()) + (t32Var.getY() - this.J4.getTop());
            } else {
                alpha = (-x32Var.getHeight()) - this.r3.a;
            }
            if (Math.abs(this.J4.getTranslationY() - alpha) > 0.5f) {
                this.J4.setTranslationY(alpha);
                this.J4.invalidate();
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                }
            }
        }
        Q();
    }

    public final e5b m0() {
        if (this.d == null) {
            return null;
        }
        if (this.n2 == null) {
            e5b e5bVar = new e5b(getContext());
            this.n2 = e5bVar;
            this.d.addView(e5bVar, mgf.c(-1.0f, -1));
        }
        return this.n2;
    }

    public final void m1(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a52.m1(int):void");
    }

    public final int n0(o42 o42Var) {
        int p0 = (p0() + o42Var.getButtonsHideOffset()) - cn.M(13.0f);
        if (o42Var == this.s1) {
            return Math.min(p0, k0());
        }
        return p0;
    }

    public final void n1(float f) {
        g14 g14Var;
        p94 p94Var;
        float max;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                g14Var = this.Q1;
            } else {
                g14Var = this.b2;
            }
            if (g14Var != null) {
                p94Var = g14Var.getEmojiView();
            } else {
                p94Var = null;
            }
            if (p94Var != null && p94Var.getVisibility() == 0) {
                int height = this.d.getHeight();
                if (f <= this.W.e) {
                    max = height - p94Var.getTop();
                } else {
                    max = Math.max(0.0f, (height - f) - p94Var.getTop());
                }
                if (p94Var.getTranslationY() != max) {
                    p94Var.setTranslationY(max);
                    this.d.invalidate();
                }
            }
        }
    }

    public final int o0() {
        boolean o;
        int i;
        boolean z = this.k3;
        h8c h8cVar = this.a;
        if (z) {
            return l8c.u0(l8c.ch, h8cVar);
        }
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        Iterator it = this.B0.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            ek6 ek6Var = (ek6) it.next();
            long longValue = ((Long) ek6Var.a).longValue();
            if (longValue == 1 || longValue == 3 || longValue == 4 || longValue == 5 || longValue == 6 || longValue == 9 || longValue == 11 || longValue == 12) {
                f += ek6Var.c();
            }
        }
        float a = qhf.a(f, 0.0f, 1.0f);
        int u0 = l8c.u0(l8c.b5, h8cVar);
        if (o) {
            i = l8c.U6;
        } else {
            i = l8c.c5;
        }
        return or2.f(a, u0, l8c.u0(i, h8cVar));
    }

    public final void o1() {
        qa5 qa5Var = this.g1;
        if (qa5Var != null) {
            qa5Var.updateColors();
            qa5Var.invalidateSelf();
        }
        qa5 qa5Var2 = this.f1;
        if (qa5Var2 != null) {
            qa5Var2.updateColors();
            qa5Var2.invalidateSelf();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.j1;
            if (i < arrayList.size()) {
                ((qa5) arrayList.get(i)).updateColors();
                ((qa5) arrayList.get(i)).invalidateSelf();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onBackPressed() {
        v4b v4bVar;
        if (this.W0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else if (!this.m2 || (v4bVar = this.k2) == null || !v4bVar.R()) {
            a aVar = this.j2;
            if (aVar.r0) {
                aVar.s(true);
            } else if (this.K1.s()) {
            } else {
                if (i0() != null && i0().e) {
                    i0().m(true);
                } else {
                    super.onBackPressed();
                }
            }
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e eVar = this.n1;
        if (eVar != null) {
            cn.p3(this, eVar.isLightStatusBar());
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.K1.P(i)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).D0.add(this.W0);
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).D0.remove(this.W0);
        }
    }

    public final int p0() {
        int i;
        t32 t32Var = this.a2;
        if (t32Var != null) {
            i = (int) (t32Var.getAlpha() * t32Var.getMeasuredHeight());
        } else {
            i = 0;
        }
        return r0 + i;
    }

    public final void p1(o42 o42Var) {
        boolean z;
        v4b v4bVar;
        if (o42Var != null && !o42Var.a0()) {
            z = false;
        } else {
            z = true;
        }
        u72 u72Var = this.l2;
        if (u72Var != null && u72Var.h != z) {
            u72Var.h = z;
            u72Var.a();
        }
        if (this.m2 != z) {
            this.m2 = z;
            if (!z && (v4bVar = this.k2) != null) {
                v4bVar.x(false);
            }
            this.j2.invalidate();
        }
    }

    @Override
    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a52.q():void");
    }

    public final int q0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        return Math.max(i, this.K.w);
    }

    public final void q1(o42 o42Var, int i) {
        int currentItemTop;
        int i2;
        char c;
        o42 o42Var2;
        if (o42Var != null && (currentItemTop = o42Var.getCurrentItemTop()) != Integer.MAX_VALUE) {
            RecyclerView recyclerView = null;
            boolean z = false;
            if (o42Var == this.K1) {
                this.b4 = currentItemTop;
                RecyclerView recyclerView2 = this.H3;
                if (recyclerView2 != null && (currentItemTop <= this.J3 || (this.G3 && recyclerView2.getScrollState() == 0))) {
                    this.H3 = null;
                    this.G3 = false;
                }
                t1();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o42Var.getLayoutParams();
            if (layoutParams == null) {
                i2 = 0;
            } else {
                i2 = layoutParams.topMargin;
            }
            int h = ds1.h(11.0f, i2, currentItemTop);
            o42 o42Var3 = this.K1;
            if (o42Var3 == o42Var) {
                c = 0;
            } else {
                c = 1;
            }
            if ((o42Var3 instanceof v92) || (this.L1 instanceof v92)) {
                Object obj = this.C2;
                if ((obj instanceof g9b) && ((g9b) obj).f) {
                    z = true;
                }
            }
            int[] iArr = this.i3.b;
            if (iArr[c] != h || z) {
                iArr[c] = h;
                this.d.invalidate();
            }
            if (i != 0 && o42Var == (o42Var2 = this.K1)) {
                if (o42Var2 != null) {
                    recyclerView = o42Var2.getKeyboardList();
                }
                if (recyclerView != null && recyclerView.getScrollState() != 0 && !k() && this.r3.c > q0()) {
                    g1(q0());
                }
            }
        }
    }

    public final float r0(p00 p00Var) {
        int N0 = N0();
        float M = N0 - ((N0 - cn.M(46.0f)) / 2.0f);
        return Math.max(M, (p00Var.u - this.a2.getTop()) + cn.V1(cn.Y1(this.j4, cn.M(13.0f), l0()) + cn.M(9.0f), M - cn.M(1.0f), this.j4));
    }

    public final void r1(boolean z) {
        fv7 fv7Var;
        if (this.s1 != null && (fv7Var = this.u2) != null) {
            boolean z2 = !ChatAttachAlertPhotoLayout.i0();
            fv7Var.e = z2;
            if (!z) {
                fv7Var.f.a(z2);
            }
            fv7Var.invalidateSelf();
            E(true);
        }
    }

    public final void s0(int i) {
        w42 w42Var = this.r3;
        if (i > w42Var.c) {
            w42Var.c = i;
            j42 j42Var = this.d;
            if (j42Var != null) {
                j42Var.requestLayout();
            }
        }
    }

    public final void s1(boolean z) {
        o42 o42Var = this.s1;
        if (z) {
            if (!this.Q0) {
                return;
            }
            if (this.z1 == null) {
                Context context = getContext();
                h8c h8cVar = this.C0;
                if (h8cVar == null) {
                    h8cVar = this.a;
                }
                ?? o42Var2 = new o42(this, h8cVar, context);
                o42Var2.S = 0.0f;
                o42Var2.T = 0.0f;
                o42Var2.U = 0.0f;
                o42Var2.V = 0.0f;
                o42Var2.W = 0.0f;
                o42Var2.a0 = 0.0f;
                o42Var2.b0 = null;
                o42Var2.c0 = false;
                o42Var2.e0 = 0.0f;
                o42Var2.i0 = false;
                o42Var2.k0 = Integer.MIN_VALUE;
                o42Var2.l0 = false;
                a52 a52Var = o42Var2.d;
                o42Var2.m0 = !a52Var.o();
                o42Var2.M = h8cVar;
                o42Var2.n = true;
                o42Var2.setWillNotDraw(false);
                TextView textView = new TextView(context);
                o42Var2.R = textView;
                textView.setImportantForAccessibility(2);
                textView.setGravity(3);
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                int i = l8c.d5;
                h8c h8cVar2 = o42Var2.c;
                n9c.X(textView, i, h8cVar2);
                textView.setText(xo6.M0(2131753911, null));
                textView.setTypeface(cn.o());
                textView.setCompoundDrawablePadding(cn.M(4.0f));
                textView.setPadding(0, 0, cn.M(10.0f), 0);
                textView.setAlpha(0.0f);
                ew ewVar = new ew(o42Var2, context, h8cVar2, (byte) 10);
                o42Var2.N = ewVar;
                ewVar.setAdapter(new lt(o42Var2, (byte) 3));
                di6 di6Var = new di6(1, false);
                o42Var2.O = di6Var;
                ewVar.setLayoutManager(di6Var);
                ewVar.setClipChildren(false);
                ewVar.setClipToPadding(false);
                ewVar.setOverScrollMode(2);
                ewVar.setVerticalScrollBarEnabled(false);
                u92 u92Var = new u92(o42Var2, context);
                o42Var2.P = u92Var;
                u92Var.setClipToPadding(true);
                u92Var.setClipChildren(true);
                o42Var2.addView(ewVar, mgf.c(-1.0f, -1));
                o42Var2.setBlur3Capture(ewVar);
                o42Var2.h0 = a52Var.s1;
                u92Var.c.clear();
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o42Var2.h0;
                u92Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                u92Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
                u92Var.c();
                UndoView undoView = new UndoView(context, null, false, a52Var.C0);
                o42Var2.Q = undoView;
                undoView.setEnterOffsetMargin(cn.M(32.0f));
                o42Var2.addView(undoView, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 52.0f));
                o42Var2.f0 = context.getResources().getDrawable(2131232580);
                this.z1 = o42Var2;
                o42Var2.bringToFront();
            }
            o42 o42Var3 = this.K1;
            v92 v92Var = this.z1;
            if (o42Var3 != v92Var) {
                o42Var = v92Var;
            }
            d1(o42Var);
            return;
        }
        d1(o42Var);
    }

    @Override
    public final void show() {
        super.show();
        this.P2 = false;
        E(true);
        G();
        if (this.o3) {
            this.o3 = false;
            this.e1 = false;
            a aVar = this.j2;
            aVar.updateColors();
            aVar.invalidate();
            v1();
            B0();
        }
    }

    public final void t0() {
        View view;
        g14 i0;
        this.O3 = true;
        J();
        j42 j42Var = this.d;
        if (j42Var != null) {
            view = j42Var.findFocus();
        } else {
            view = null;
        }
        if (view != null && this.J) {
            j(view);
        }
        o42 o42Var = this.K1;
        if ((o42Var == null || !o42Var.m()) && (i0 = i0()) != null && i0.e) {
            i0.m(true);
        }
    }

    public final void t1() {
        boolean z;
        o42 o42Var = this.K1;
        if (o42Var != null && this.l2 != null && this.b4 != Integer.MAX_VALUE && !this.i3.m) {
            o42 o42Var2 = this.L1;
            if (o42Var2 == null || (!(o42Var instanceof v92) && !(o42Var2 instanceof v92))) {
                this.c4 = p0();
                if (this.H3 == null) {
                    if (dg9.f(13.0f, p0(), this.b4) > this.K1.getButtonsHideOffset()) {
                        z = false;
                        this.V0 = z;
                        k1(z, true);
                    }
                }
                z = true;
                this.V0 = z;
                k1(z, true);
            }
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a52.u0():void");
    }

    public final void u1() {
        t32 t32Var = this.a2;
        if (t32Var == null) {
            return;
        }
        t32Var.setTranslationY(r0(this.i3));
        if (this.k1) {
            l1();
        }
        Q();
    }

    @Override
    public final void v0(float f, int i) {
        if (i == 6 && f == 0.0f && !this.l4) {
            E(true);
        }
    }

    public final void v1() {
        int i;
        int i2;
        v4b v4bVar = this.k2;
        if (v4bVar == null) {
            return;
        }
        boolean z = this.k3;
        if (z) {
            i = l8c.Qg;
        } else {
            i = l8c.d5;
        }
        h8c h8cVar = this.a;
        int u0 = l8c.u0(i, h8cVar);
        v4bVar.setTitleColor(u0);
        v4bVar.c0(u0, false);
        if (z) {
            i2 = l8c.Rg;
        } else {
            i2 = l8c.C5;
        }
        v4bVar.b0(l8c.u0(i2, h8cVar), false);
        v4bVar.updateColors();
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            Q();
        } else if (i == 3) {
            P();
        } else if (i == 4) {
            P();
        } else if (i == 5) {
            P();
            c42 c42Var = this.U1;
            if (c42Var != null) {
                c42Var.setEphemeralFactor(f);
                c42Var.setSameWidthFactor(f);
            }
        } else if (i == 6) {
            this.j4 = f;
            u72 u72Var = this.l2;
            if (u72Var != null && u72Var.e != f) {
                u72Var.e = f;
                u72Var.a();
            }
            j42 j42Var = this.d;
            if (j42Var != null) {
                j42Var.invalidate();
            }
        }
    }

    public final boolean w0() {
        if (this.k1) {
            o42 o42Var = this.K1;
            if (o42Var == this.s1 || o42Var == this.z1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void w1() {
        u1();
        this.B2.invalidate();
        this.a2.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.l0();
        }
        l1();
        Q();
    }

    public final boolean x0() {
        int i = this.e0;
        if (i < 0) {
            i = this.W.g;
        }
        if (i > cn.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final boolean y0(View view) {
        o42 o42Var = this.K1;
        if (q0() > this.W.e && this.L1 == null && I(o42Var) && o42Var.getKeyboardList() == view) {
            return true;
        }
        return false;
    }

    public a52(Activity activity, e eVar, boolean z, boolean z2) {
        this(activity, eVar, z, z2, true, null);
    }
}
