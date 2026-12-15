package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
public abstract class r58 extends nwa implements c48, e74, x38, lwa, qlb {
    public int A0;
    public jd9 A1;
    public float B0;
    public uc9 B1;
    public ValueAnimator C0;
    public float C1;
    public boolean D0;
    public boolean D1;
    public final u58 E0;
    public boolean E1;
    public final v64 F0;
    public cn0 F1;
    public final int G0;
    public final v10 G1;
    public BigInteger H0;
    public final jlb H1;
    public TextView I0;
    public boolean I1;
    public TextView J0;
    public ObjectAnimator J1;
    public TextView K0;
    public boolean K1;
    public final d48 L0;
    public final td1 L1;
    public final z38 M0;
    public final dib M1;
    public final l48 N0;
    public final xl4 N1;
    public final ImageView O0;
    public final float[] O1;
    public final TextView P0;
    public g58 P1;
    public final TextView Q0;
    public boolean Q1;
    public final TextView R0;
    public boolean R1;
    public final Paint S0;
    public boolean S1;
    public final Paint T0;
    public final int[] T1;
    public float U0;
    public o54 U1;
    public boolean V0;
    public boolean V1;
    public mza W0;
    public boolean W1;
    public final b58 X0;
    public boolean X1;
    public final Paint Y0;
    public int Y1;
    public final Paint Z0;
    public boolean Z1;
    public final Paint a1;
    public int a2;
    public final p38 b0;
    public final jqb b1;
    public int b2;
    public final u38 c0;
    public boolean c1;
    public int c2;
    public final Bitmap d0;
    public mza d1;
    public boolean d2;
    public final gjc e0;
    public float e1;
    public final tr3 f0;
    public final Paint f1;
    public final ku6 g0;
    public final int g1;
    public boolean h0;
    public final dr5 h1;
    public hwa i0;
    public o8 i1;
    public boolean j0;
    public q58 j1;
    public g74 k0;
    public Rect k1;
    public boolean l0;
    public Runnable l1;
    public int m0;
    public Runnable m1;
    public boolean n0;
    public final tlb n1;
    public final boolean o0;
    public AnimatorSet o1;
    public final l58 p0;
    public final c58 p1;
    public final wb q0;
    public dib q1;
    public final a58 r0;
    public ArrayList r1;
    public final m58 s0;
    public int s1;
    public final FrameLayout t0;
    public int t1;
    public final n58 u0;
    public fp2 u1;
    public final a58 v0;
    public final boolean v1;
    public final FrameLayout w0;
    public final File w1;
    public h7 x0;
    public final boolean x1;
    public final View y0;
    public final boolean y1;
    public int z0;
    public boolean z1;

    public r58(Context context, boolean z, File file, boolean z2, boolean z3, tlb tlbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, dib dibVar, int i3, int i4, ku6 ku6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, jlb jlbVar) {
        super(context, activity);
        dr5 dr5Var;
        cn0 cn0Var2;
        this.z0 = 0;
        this.A0 = -1;
        final ykb ykbVar = (ykb) this;
        v64 v64Var = new v64(ykbVar);
        this.F0 = v64Var;
        Paint paint = new Paint(1);
        this.S0 = paint;
        Paint paint2 = new Paint(1);
        this.T0 = paint2;
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.a1 = paint3;
        jqb jqbVar = new jqb(1.0f, 0.016773745f, -1);
        this.b1 = jqbVar;
        this.f1 = new Paint(1);
        xl4 xl4Var = new xl4(ykbVar, (byte) 22);
        this.N1 = xl4Var;
        this.O1 = new float[2];
        this.R1 = false;
        this.T1 = new int[2];
        new gd7(ykbVar, (byte) 4);
        setDelegate(this);
        this.F1 = cn0Var;
        this.G1 = v10Var;
        this.v1 = z;
        this.w1 = file;
        this.x1 = z2;
        this.y1 = z3;
        this.n1 = tlbVar;
        this.s1 = i3;
        this.t1 = i4;
        this.H1 = jlbVar;
        this.g1 = i;
        if (z2 && !z3 && dibVar != null && dibVar.L != null && !dibVar.v()) {
            this.M1 = dibVar;
            File file2 = dibVar.L;
            td1 td1Var = (file2 != null && file2.exists() && DictationAsr.J(i)) ? new td1(file2, xl4Var) : null;
            this.L1 = td1Var;
            if (td1Var != null) {
                td1Var.d = new q48(ykbVar, (byte) 0);
            }
        }
        dr5 dr5Var2 = new dr5(s83Var);
        this.h1 = dr5Var2;
        this.g0 = ku6Var;
        this.o0 = context instanceof BubbleActivity;
        qf8 e = qf8.e(i);
        e.i(0, true);
        jqbVar.a = e.c();
        jqbVar.c = e.i;
        tr3 tr3Var = new tr3("Paint", true);
        this.f0 = tr3Var;
        this.d0 = bitmap;
        this.G0 = i2;
        gjc gjcVar = new gjc();
        this.e0 = gjcVar;
        gjcVar.a = new ts6(ykbVar, (byte) 25);
        View view = new View(context);
        this.y0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        b68 b68Var = new b68(getPaintingSize(), null, i2, cn0Var);
        if (dibVar == null || !dibVar.u) {
            dr5Var = dr5Var2;
            cn0Var2 = cn0Var;
        } else {
            dr5Var = dr5Var2;
            cn0Var2 = null;
        }
        l58 l58Var = new l58(ykbVar, context, b68Var, bitmap, bitmap2, cn0Var2);
        this.p0 = l58Var;
        l58Var.setDelegate(new pd3(ykbVar, (byte) 25));
        l58Var.setUndoStore(gjcVar);
        l58Var.setQueue(tr3Var);
        l58Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, ykbVar);
        this.q0 = wbVar;
        wbVar.setVisibility(4);
        m58 m58Var = new m58(ykbVar, context, new wl4(ykbVar, (byte) 24));
        this.s0 = m58Var;
        this.q1 = dibVar;
        this.r1 = arrayList;
        if (this.s1 > 0 && this.t1 > 0) {
            B0();
        }
        m58Var.setVisibility(4);
        this.r0 = new a58(ykbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.t0 = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), bm.M(12.0f), bm.M(4.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, h3f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.O0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(cyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ykb ykbVar2 = ykbVar;
                switch (b) {
                    case 0:
                        if (ykbVar2.c1) {
                            ykbVar2.C0(false);
                            return;
                        } else if (ykbVar2.V1) {
                            ykbVar2.m0(true);
                            return;
                        } else if (ykbVar2.l0) {
                            ykbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ykbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l58 l58Var2 = ykbVar2.p0;
                        if (l58Var2 != null && (l58Var2.getCurrentBrush() instanceof d21)) {
                            l58Var2.b();
                            ykbVar2.L0.setSelectedIndex(1);
                            ykbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        ykbVar2.e0.c();
                        return;
                    case 2:
                        l58 l58Var3 = ykbVar2.p0;
                        gjc gjcVar2 = ykbVar2.e0;
                        if (gjcVar2.a()) {
                            if (l58Var3 != null && (l58Var3.getCurrentBrush() instanceof d21)) {
                                l58Var3.b();
                                ykbVar2.L0.setSelectedIndex(1);
                                ykbVar2.s((e21) e21.a.get(0));
                            }
                            if (l58Var3 != null) {
                                l58Var3.a();
                            }
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            ykbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        g74 g74Var = ykbVar2.k0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (ykbVar2.V1) {
                            ykbVar2.m0(false);
                        }
                        ykbVar2.v0(ykbVar2.k0);
                        ykbVar2.x0(null, true);
                        return;
                    default:
                        ykbVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, h3f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(cyb.c0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(hi6.M0(2131746909, null));
        linearLayout.addView(io4.k(context, 2131232558), h3f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, h3f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 12));
        frameLayout.addView(linearLayout, h3f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.P0 = textView2;
        textView2.setBackground(cyb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(hi6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ykb ykbVar2 = ykbVar;
                switch (b) {
                    case 0:
                        if (ykbVar2.c1) {
                            ykbVar2.C0(false);
                            return;
                        } else if (ykbVar2.V1) {
                            ykbVar2.m0(true);
                            return;
                        } else if (ykbVar2.l0) {
                            ykbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ykbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l58 l58Var2 = ykbVar2.p0;
                        if (l58Var2 != null && (l58Var2.getCurrentBrush() instanceof d21)) {
                            l58Var2.b();
                            ykbVar2.L0.setSelectedIndex(1);
                            ykbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        ykbVar2.e0.c();
                        return;
                    case 2:
                        l58 l58Var3 = ykbVar2.p0;
                        gjc gjcVar2 = ykbVar2.e0;
                        if (gjcVar2.a()) {
                            if (l58Var3 != null && (l58Var3.getCurrentBrush() instanceof d21)) {
                                l58Var3.b();
                                ykbVar2.L0.setSelectedIndex(1);
                                ykbVar2.s((e21) e21.a.get(0));
                            }
                            if (l58Var3 != null) {
                                l58Var3.a();
                            }
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            ykbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        g74 g74Var = ykbVar2.k0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (ykbVar2.V1) {
                            ykbVar2.m0(false);
                        }
                        ykbVar2.v0(ykbVar2.k0);
                        ykbVar2.x0(null, true);
                        return;
                    default:
                        ykbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = ct8.l(frameLayout, textView2, h3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Q0 = l;
        l.setBackground(cyb.c0(822083583, 7, -1));
        l.setText(hi6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ykb ykbVar2 = ykbVar;
                switch (b) {
                    case 0:
                        if (ykbVar2.c1) {
                            ykbVar2.C0(false);
                            return;
                        } else if (ykbVar2.V1) {
                            ykbVar2.m0(true);
                            return;
                        } else if (ykbVar2.l0) {
                            ykbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ykbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l58 l58Var2 = ykbVar2.p0;
                        if (l58Var2 != null && (l58Var2.getCurrentBrush() instanceof d21)) {
                            l58Var2.b();
                            ykbVar2.L0.setSelectedIndex(1);
                            ykbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        ykbVar2.e0.c();
                        return;
                    case 2:
                        l58 l58Var3 = ykbVar2.p0;
                        gjc gjcVar2 = ykbVar2.e0;
                        if (gjcVar2.a()) {
                            if (l58Var3 != null && (l58Var3.getCurrentBrush() instanceof d21)) {
                                l58Var3.b();
                                ykbVar2.L0.setSelectedIndex(1);
                                ykbVar2.s((e21) e21.a.get(0));
                            }
                            if (l58Var3 != null) {
                                l58Var3.a();
                            }
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            ykbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        g74 g74Var = ykbVar2.k0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (ykbVar2.V1) {
                            ykbVar2.m0(false);
                        }
                        ykbVar2.v0(ykbVar2.k0);
                        ykbVar2.x0(null, true);
                        return;
                    default:
                        ykbVar2.x0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = ct8.l(frameLayout, l, h3f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.R0 = l2;
        l2.setBackground(cyb.c0(822083583, 7, -1));
        l2.setText(hi6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ykb ykbVar2 = ykbVar;
                switch (b) {
                    case 0:
                        if (ykbVar2.c1) {
                            ykbVar2.C0(false);
                            return;
                        } else if (ykbVar2.V1) {
                            ykbVar2.m0(true);
                            return;
                        } else if (ykbVar2.l0) {
                            ykbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ykbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l58 l58Var2 = ykbVar2.p0;
                        if (l58Var2 != null && (l58Var2.getCurrentBrush() instanceof d21)) {
                            l58Var2.b();
                            ykbVar2.L0.setSelectedIndex(1);
                            ykbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        ykbVar2.e0.c();
                        return;
                    case 2:
                        l58 l58Var3 = ykbVar2.p0;
                        gjc gjcVar2 = ykbVar2.e0;
                        if (gjcVar2.a()) {
                            if (l58Var3 != null && (l58Var3.getCurrentBrush() instanceof d21)) {
                                l58Var3.b();
                                ykbVar2.L0.setSelectedIndex(1);
                                ykbVar2.s((e21) e21.a.get(0));
                            }
                            if (l58Var3 != null) {
                                l58Var3.a();
                            }
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            ykbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        g74 g74Var = ykbVar2.k0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (ykbVar2.V1) {
                            ykbVar2.m0(false);
                        }
                        ykbVar2.v0(ykbVar2.k0);
                        ykbVar2.x0(null, true);
                        return;
                    default:
                        ykbVar2.x0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, h3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        n58 n58Var = new n58(ykbVar, context, e);
        this.u0 = n58Var;
        n58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        n58Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(n58Var, h3f.e(-1, 104, 80));
        d48 d48Var = new d48(context, (dibVar == null || dibVar.v() || dibVar.u || cn0Var == null) ? false : true);
        this.L0 = d48Var;
        d48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        d48Var.setDelegate(this);
        d48Var.setSelectedIndex(1);
        n58Var.addView(d48Var, h3f.c(48.0f, -1));
        z38 z38Var = new z38(context);
        this.M0 = z38Var;
        z38Var.setPadding(bm.M(16.0f), 0, bm.M(8.0f), 0);
        z38Var.setVisibility(8);
        z38Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                ykb ykbVar2 = ykbVar;
                switch (b) {
                    case 0:
                        jqb jqbVar2 = ykbVar2.b1;
                        ykbVar2.z0(jqbVar2);
                        qf8.e(i5).j(jqbVar2.c);
                        return;
                    default:
                        ykbVar2.M0.setTypeface(qf8.e(i5).j);
                        return;
                }
            }
        });
        z38Var.setAlignment(qf8.e(i).g);
        n58Var.addView(z38Var, h3f.c(48.0f, -1));
        a58 a58Var = new a58(ykbVar, context, (byte) 0);
        this.v0 = a58Var;
        addView(a58Var, h3f.c(-1.0f, -1));
        l48 l48Var = new l48(context);
        this.N0 = l48Var;
        l48Var.setVisibility(8);
        l48Var.setOnItemClickListener(new zk4(ykbVar, (byte) 16));
        z38Var.setTypefaceListView(l48Var);
        a58Var.addView(l48Var, h3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(cyb.u0(cyb.A8, dr5Var));
        b58 b58Var = new b58(ykbVar, context);
        this.X0 = b58Var;
        b58Var.setVisibility(8);
        b58Var.setColorPalette(qf8.e(i));
        b58Var.setColorListener(new dx(ykbVar, (byte) 11));
        n58Var.addView(b58Var, h3f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        p38 p38Var = new p38(context);
        this.b0 = p38Var;
        p38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        p38Var.setBackground(cyb.c0(1090519039, 1, -1));
        n58Var.addView(p38Var, h3f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        p38Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ykb ykbVar2 = ykbVar;
                switch (b) {
                    case 0:
                        if (ykbVar2.c1) {
                            ykbVar2.C0(false);
                            return;
                        } else if (ykbVar2.V1) {
                            ykbVar2.m0(true);
                            return;
                        } else if (ykbVar2.l0) {
                            ykbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = ykbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l58 l58Var2 = ykbVar2.p0;
                        if (l58Var2 != null && (l58Var2.getCurrentBrush() instanceof d21)) {
                            l58Var2.b();
                            ykbVar2.L0.setSelectedIndex(1);
                            ykbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        ykbVar2.e0.c();
                        return;
                    case 2:
                        l58 l58Var3 = ykbVar2.p0;
                        gjc gjcVar2 = ykbVar2.e0;
                        if (gjcVar2.a()) {
                            if (l58Var3 != null && (l58Var3.getCurrentBrush() instanceof d21)) {
                                l58Var3.b();
                                ykbVar2.L0.setSelectedIndex(1);
                                ykbVar2.s((e21) e21.a.get(0));
                            }
                            if (l58Var3 != null) {
                                l58Var3.a();
                            }
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            ykbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        g74 g74Var = ykbVar2.k0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (ykbVar2.V1) {
                            ykbVar2.m0(false);
                        }
                        ykbVar2.v0(ykbVar2.k0);
                        ykbVar2.x0(null, true);
                        return;
                    default:
                        ykbVar2.x0(null, true);
                        return;
                }
            }
        });
        u38 u38Var = new u38(context);
        this.c0 = u38Var;
        u38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        u38Var.setBackground(cyb.c0(1090519039, 1, -1));
        u38Var.setOnClickListener(new tx4(ykbVar, context, e, (byte) 13));
        n58Var.addView(u38Var, h3f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        u58 u58Var = new u58(context);
        this.E0 = u58Var;
        u58Var.setColorSwatch(jqbVar);
        u58Var.setRenderView(l58Var);
        u58Var.setValueOverride(v64Var);
        jqbVar.c = v64Var.get();
        u58Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                ykb ykbVar2 = ykbVar;
                switch (b) {
                    case 0:
                        jqb jqbVar2 = ykbVar2.b1;
                        ykbVar2.z0(jqbVar2);
                        qf8.e(i5).j(jqbVar2.c);
                        return;
                    default:
                        ykbVar2.M0.setTypeface(qf8.e(i5).j);
                        return;
                }
            }
        });
        addView(u58Var, h3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w0 = frameLayout2;
        addView(frameLayout2, h3f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(2.0f));
        y0(jqbVar, null, false);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.p1 = new c58(ykbVar, tlbVar, new l85(ykbVar, tlbVar, (byte) 18));
        a04.y1 = 1;
    }

    public static void A0(wvb wvbVar, int i) {
        int i2;
        wvbVar.setAlign(i);
        int i3 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 19;
            } else {
                i2 = 21;
            }
        } else {
            i2 = 17;
        }
        wvbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = hi6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        wvbVar.getEditText().setTextAlignment(i3);
    }

    public ViewGroup getBarView() {
        if (this.z0 == 2) {
            return this.M0;
        }
        return this.L0;
    }

    private int getFrameRotation() {
        int i = this.G0;
        if (i != 90) {
            if (i != 180) {
                if (i != 270) {
                    return 0;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    private hwa getPaintingSize() {
        hwa hwaVar = this.i0;
        if (hwaVar != null) {
            return hwaVar;
        }
        hwa hwaVar2 = new hwa(1080.0f, 1920.0f);
        this.i0 = hwaVar2;
        return hwaVar2;
    }

    public static boolean o0(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                        return false;
                    } else {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            m58 m58Var = this.s0;
            if (i < m58Var.getChildCount()) {
                View childAt = m58Var.getChildAt(i);
                if (childAt instanceof tdb) {
                    ImageReceiver imageReceiver = ((tdb) childAt).z0;
                    db9 y = imageReceiver.y();
                    fn m = imageReceiver.m();
                    boolean z2 = !z;
                    imageReceiver.v0 = z2;
                    imageReceiver.u0 = z2;
                    if (y != null) {
                        if (z) {
                            y.stop();
                        } else {
                            y.start();
                        }
                    } else if (m != null) {
                        m.E = z;
                        if (z) {
                            m.x(false);
                            m.stop();
                        } else {
                            m.start();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setNewColor(int i) {
        jqb jqbVar = this.b1;
        int i2 = jqbVar.a;
        jqbVar.a = i;
        y0(jqbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.m0 = i;
        g74 g74Var = this.k0;
        if (g74Var instanceof wvb) {
            ((wvb) g74Var).setType(i);
        }
        qf8 e = qf8.e(this.g1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.M0.e(i, true);
    }

    public void setTextWeightRange(g74 g74Var) {
        boolean z = g74Var instanceof yd1;
        u58 u58Var = this.E0;
        if (z) {
            u58Var.b(0.3f, 1.1f);
        } else {
            u58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.x0 = h7Var;
        h7Var.setClipToPadding(false);
        this.x0.setOrientation(0);
        this.u0.addView(this.x0, h3f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.I0 = textView;
        textView.setText(hi6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.I0;
        int i = cyb.c6;
        dr5 dr5Var = this.h1;
        ezb.R(textView2, cyb.c0(cyb.u0(i, dr5Var), 7, -1), null, ezb.M(i), dr5Var);
        this.I0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.I0.setTextColor(-1);
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(bm.o());
        this.I0.setSingleLine();
        this.I0.setOnClickListener(new View.OnClickListener(this) {
            public final r58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r58 r58Var = this.b;
                switch (b) {
                    case 0:
                        r58Var.t0();
                        return;
                    case 1:
                        r58Var.L0(2);
                        if (!(r58Var.k0 instanceof wvb)) {
                            r58Var.Q1 = true;
                            r58Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (r58Var.l0) {
                            r58Var.x0(null, true);
                            return;
                        } else {
                            r58Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.x0.addView(this.I0, h3f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.J0 = textView3;
        textView3.setText(hi6.M0(2131746918, null).toUpperCase());
        ezb.R(this.J0, cyb.c0(cyb.u0(i, dr5Var), 7, -1), null, ezb.M(i), dr5Var);
        this.J0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final r58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r58 r58Var = this.b;
                switch (b) {
                    case 0:
                        r58Var.t0();
                        return;
                    case 1:
                        r58Var.L0(2);
                        if (!(r58Var.k0 instanceof wvb)) {
                            r58Var.Q1 = true;
                            r58Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (r58Var.l0) {
                            r58Var.x0(null, true);
                            return;
                        } else {
                            r58Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.J0.setTextColor(-1);
        this.J0.setTextSize(1, 14.0f);
        this.J0.setGravity(1);
        this.J0.setTypeface(bm.o());
        this.J0.setAlpha(0.6f);
        this.J0.setSingleLine();
        this.x0.addView(this.J0, h3f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.K0 = textView4;
        textView4.setText(hi6.M0(2131746917, null).toUpperCase());
        ezb.R(this.K0, cyb.c0(cyb.u0(i, dr5Var), 7, -1), null, ezb.M(i), dr5Var);
        this.K0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.K0.setTextColor(-1);
        this.K0.setTextSize(1, 14.0f);
        this.K0.setGravity(1);
        this.K0.setTypeface(bm.o());
        this.K0.setAlpha(0.6f);
        this.K0.setSingleLine();
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final r58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r58 r58Var = this.b;
                switch (b) {
                    case 0:
                        r58Var.t0();
                        return;
                    case 1:
                        r58Var.L0(2);
                        if (!(r58Var.k0 instanceof wvb)) {
                            r58Var.Q1 = true;
                            r58Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (r58Var.l0) {
                            r58Var.x0(null, true);
                            return;
                        } else {
                            r58Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.x0.addView(this.K0, h3f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(g74 g74Var) {
        I0(false);
        G0(g74Var);
    }

    public final void B0() {
        int i;
        voc vocVar;
        float f;
        g74 g74Var;
        g74 g74Var2;
        ny3[] ny3VarArr;
        g74 g74Var3;
        ArrayList arrayList = this.r1;
        if (arrayList != null) {
            dib dibVar = this.q1;
            this.q1 = null;
            this.r1 = null;
            int size = arrayList.size();
            boolean z = false;
            yd1 yd1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.s0;
                if (i2 < size) {
                    voc vocVar2 = (voc) arrayList.get(i2);
                    byte b = vocVar2.a;
                    if (b == 11) {
                        if (yd1Var != null) {
                            yd1Var.u(vocVar2.V, vocVar2.W, vocVar2.j, vocVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            yd1 Y = Y();
                            Y.setType(vocVar2.b);
                            Y.setTypeface(vocVar2.n);
                            Y.setBaseFontSize(vocVar2.m);
                            A0(Y, vocVar2.p);
                            jqb swatch = Y.getSwatch();
                            swatch.a = vocVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(vocVar2.V, vocVar2.W, vocVar2.j, vocVar2.X);
                            f = 1.0f;
                            i = i2;
                            yd1Var = Y;
                            g74Var3 = Y;
                            vocVar = vocVar2;
                            g74Var = g74Var3;
                        }
                    } else if (b == 0) {
                        j58 e0 = e0(vocVar2.C, vocVar2.B);
                        if ((vocVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = vocVar2.q;
                        layoutParams.height = vocVar2.r;
                        f = 1.0f;
                        i = i2;
                        g74Var3 = e0;
                        vocVar = vocVar2;
                        g74Var = g74Var3;
                    } else {
                        if (b == 1) {
                            wvb f0 = f0(z);
                            f0.setType(vocVar2.b);
                            f0.setTypeface(vocVar2.n);
                            f0.setBaseFontSize(vocVar2.m);
                            SpannableString spannableString = new SpannableString(vocVar2.j);
                            ArrayList arrayList2 = vocVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                uoc uocVar = (uoc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                bn bnVar = new bn(uocVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = uocVar.offset;
                                spannableString.setSpan(bnVar, i4, uocVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = qy3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (ny3VarArr = (ny3[]) ((Spanned) m).getSpans(0, m.length(), ny3.class)) != null) {
                                for (ny3 ny3Var : ny3VarArr) {
                                    ny3Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, vocVar2.p);
                            jqb swatch2 = f0.getSwatch();
                            swatch2.a = vocVar2.l;
                            f0.setSwatch(swatch2);
                            g74Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                li8 b0 = b0(vocVar2.j, false);
                                b0.J0 = vocVar2.u;
                                b0.D0 = false;
                                if ((vocVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((vocVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = vocVar2.q;
                                layoutParams2.height = vocVar2.r;
                                g74Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = dibVar.v;
                                boolean z2 = dibVar.K;
                                this.Q1 = true;
                                f = 1.0f;
                                vocVar = vocVar2;
                                g74 i58Var = new i58(this, getContext(), V(), arrayList5, this.F1, z2, this.G1);
                                i58Var.setDelegate(this);
                                r15.addView(i58Var);
                                W();
                                if (vocVar.q > 0 && vocVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = i58Var.getLayoutParams();
                                    layoutParams3.width = vocVar.q;
                                    layoutParams3.height = vocVar.r;
                                }
                                g74Var = i58Var;
                            } else {
                                vocVar = vocVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    mk6 a0 = a0(vocVar.O, vocVar.N);
                                    int i5 = vocVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(vocVar.b);
                                    g74Var = a0;
                                } else {
                                    if (b == 8) {
                                        u7d u7dVar = vocVar.P;
                                        if (u7dVar != null) {
                                            x7d g0 = g0(u7dVar);
                                            int i6 = vocVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(vocVar.b);
                                            g74Var = g0;
                                        }
                                    } else if (b == 7) {
                                        id6 Z = Z(vocVar.a0);
                                        xc6 xc6Var = Z.s0;
                                        int i7 = vocVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = xc6Var.e();
                                        int i8 = xc6Var.h;
                                        int i9 = xc6Var.f;
                                        if (e) {
                                            xc6Var.setPreviewType(vocVar.b);
                                        }
                                        byte b2 = vocVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            xc6Var.d();
                                            vocVar.q = ((int) Math.ceil(xc6Var.b0)) + i9 + i9;
                                            vocVar.r = ((int) Math.ceil(xc6Var.c0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.t1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            g74Var = Z;
                                        }
                                    } else if (b == 4) {
                                        uc9 c0 = c0(false);
                                        c0.s(xd9.d(vocVar.N.reaction), false);
                                        if (vocVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        g74Var = c0;
                                        if (vocVar.N.dark) {
                                            c0.q(false);
                                            g74Var = c0;
                                        }
                                    } else if (b == 5 && dibVar.o0 != null) {
                                        ny9 d0 = d0(dibVar.p0, false);
                                        ulb ulbVar = ((ykb) this).f2;
                                        jlb jlbVar = ulbVar.Y0;
                                        if (jlbVar != null) {
                                            jlbVar.x = d0;
                                            tpc tpcVar = jlbVar.y;
                                            if (tpcVar != null) {
                                                tpcVar.z0(d0.w0);
                                            }
                                        }
                                        klb klbVar = ulbVar.d1;
                                        if (klbVar != null) {
                                            klbVar.setHasRoundVideo(true);
                                        }
                                        g74Var = d0;
                                        if ((vocVar.b & 2) != 0) {
                                            boolean z3 = !d0.t0;
                                            d0.t0 = z3;
                                            d0.u0.f(z3, true);
                                            d0.invalidate();
                                            g74Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        vocVar = vocVar2;
                        f = 1.0f;
                        g74Var = g74Var2;
                    }
                    g74Var.setX((vocVar.c * this.s1) - (((f - vocVar.v) * vocVar.q) / 2.0f));
                    g74Var.setY((vocVar.d * this.t1) - (((f - vocVar.v) * vocVar.r) / 2.0f));
                    g74Var.setPosition(new PointF((vocVar.q / 2.0f) + g74Var.getX(), (vocVar.r / 2.0f) + g74Var.getY()));
                    g74Var.setScale(vocVar.v);
                    g74Var.setRotation((float) (((-vocVar.e) / 3.141592653589793d) * 180.0d));
                    i2 = i + 1;
                    z = false;
                } else {
                    r15.setVisibility(z ? 1 : 0);
                    return;
                }
            }
        }
    }

    public final void C0(final boolean z) {
        float f;
        boolean z2;
        if (this.c1 != z) {
            this.c1 = z;
            mza mzaVar = this.d1;
            if (mzaVar != null) {
                mzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            mza mzaVar2 = new mza(new uo4(f));
            this.d1 = mzaVar2;
            nza nzaVar = new nza();
            if (!z) {
                f2 = 0.0f;
            }
            nzaVar.i = f2;
            nzaVar.b(1250.0f);
            nzaVar.a(1.0f);
            mzaVar2.m = nzaVar;
            if (!this.p1.c() && this.Y1 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.u0.getTranslationY();
            final float alpha = this.c0.getAlpha();
            final ViewGroup barView = getBarView();
            this.d1.b(new qv3() {
                @Override
                public final void a(mza mzaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    r58 r58Var = r58.this;
                    n58 n58Var = r58Var.u0;
                    float f6 = f3 / 1000.0f;
                    r58Var.e1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(r58Var.e1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(r58Var.e1, 0.25f) / 0.25f));
                    b58 b58Var = r58Var.X0;
                    float f9 = r58Var.e1;
                    boolean z3 = z;
                    b58Var.I1(z3, f9);
                    u38 u38Var = r58Var.c0;
                    u38Var.setProgress(r58Var.e1);
                    p38 p38Var = r58Var.b0;
                    p38Var.setProgress(r58Var.e1);
                    r58Var.x0.setTranslationY(bm.M(32.0f) * r58Var.e1);
                    AnimatorSet animatorSet = r58Var.o1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = r58Var.e1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        u38Var.setAlpha(bm.U1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        p38Var.setAlpha(bm.U1(f11, f7, f10));
                        float M = bm.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        n58Var.setTranslationY(translationY - (M * i));
                    }
                    n58Var.invalidate();
                    if (viewGroup == r58Var.M0) {
                        r58Var.v0.invalidate();
                    }
                }
            });
            this.d1.a(new p48(this, z, (byte) 0));
            this.d1.h();
            if (z) {
                b58 b58Var = this.X0;
                b58Var.setVisibility(0);
                b58Var.setSelectedColorIndex(qf8.e(this.g1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        z38 z38Var = this.M0;
        c58 c58Var = this.p1;
        if (i == 1) {
            o54 o54Var = this.U1;
            if (o54Var != null && o54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            o54 o54Var2 = this.U1;
            tlb tlbVar = this.n1;
            if (o54Var2 != null && o54Var2.d1 != dlc.t0) {
                tlbVar.removeView(o54Var2);
                o54Var2 = null;
                this.U1 = null;
            }
            if (o54Var2 == null) {
                o54 o54Var3 = new o54(null, true, false, false, getContext(), false, null, null, true, this.h1, false, false);
                this.U1 = o54Var3;
                o54Var3.x2 = false;
                o54Var3.V0 = true;
                o54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.U1.setForseMultiwindowLayout(true);
                }
                this.U1.setDelegate(new k58(this));
                tlbVar.addView(this.U1);
            }
            this.U1.setVisibility(0);
            this.V1 = true;
            o54 o54Var4 = this.U1;
            if (this.a2 <= 0) {
                if (bm.R1()) {
                    this.a2 = bm.M(150.0f);
                } else {
                    this.a2 = lj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.b2;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.b2 = i2;
                } else {
                    i2 = lj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.b2 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.a2;
            }
            int paddingUnderContainer = tlbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            o54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                g74 g74Var = this.k0;
                if (g74Var instanceof wvb) {
                    bm.w1(((wvb) g74Var).getEditText());
                }
            }
            this.Y1 = paddingUnderContainer;
            c58Var.a();
            requestLayout();
            p02 emojiButton = z38Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            if (!z) {
                if (this.W1) {
                    this.Z1 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y1, 0.0f);
                    ofFloat.addUpdateListener(new m48(this, (byte) 1));
                    ofFloat.addListener(new f58(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            p02 emojiButton2 = z38Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(n02.e, true);
            }
            o54 o54Var5 = this.U1;
            if (o54Var5 != null) {
                this.V1 = false;
                if (bm.D || bm.E) {
                    o54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.Y1 = 0;
                c58Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(id6 id6Var) {
        sib sibVar = new sib(getContext(), this.h1, this.H1, new l85(this, id6Var, (byte) 20));
        if (id6Var != null) {
            wc6 wc6Var = id6Var.w0;
            sibVar.T1 = true;
            zw3 zw3Var = sibVar.Q1;
            zw3 zw3Var2 = sibVar.P1;
            if (wc6Var != null) {
                sibVar.X1 = wc6Var.d;
                sibVar.Y1 = false;
                zw3Var2.setText(wc6Var.c);
                zw3Var.setText(wc6Var.b);
                sibVar.d2 = !TextUtils.isEmpty(wc6Var.b);
                sibVar.e2 = wc6Var.f;
                sibVar.f2 = wc6Var.e;
            } else {
                zw3Var2.setText("");
                zw3Var.setText("");
                sibVar.e2 = true;
                sibVar.f2 = false;
            }
            String M0 = hi6.M0(2131744198, null);
            o61 o61Var = sibVar.S1;
            o61Var.i(M0, false, true);
            ga4 ga4Var = sibVar.O1;
            if (ga4Var != null) {
                ga4Var.O(false);
            }
            o61Var.setEnabled(sibVar.V0(zw3Var2.getText().toString()));
            sibVar.T1 = false;
        }
        sibVar.setOnDismissListener(new z48(this, (byte) 1));
        sibVar.show();
        s0(true);
    }

    public final void F0(mk6 mk6Var, qmc qmcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        b32 b32Var = new b32(getContext(), new h58(this, qmcVar), false, true, false, this.h1);
        b32Var.d3 = new suf((byte) 22);
        v12 v12Var = b32Var.B2;
        if (mk6Var != null && (messageMedia = mk6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            b32Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else if (this.v1) {
            b32Var.x4 = this.x1;
            b32Var.y4 = this.w1;
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        } else {
            b32Var.P0 = true;
            v12Var.setVisibility(8);
        }
        b32Var.setOnDismissListener(new z48(this, (byte) 0));
        b32Var.v0();
        b32Var.show();
    }

    public final void G0(g74 g74Var) {
        if (g74Var instanceof ka7) {
            o8 o8Var = this.i1;
            if (o8Var != null && o8Var.isShowing()) {
                this.i1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.T1;
        g74Var.getLocationInWindow(iArr);
        float scaleX = g74Var.getScaleX() * g74Var.getWidth();
        m58 m58Var = this.s0;
        float scaleX2 = m58Var.getScaleX() * scaleX;
        float scaleY = g74Var.getScaleY();
        float scaleY2 = m58Var.getScaleY() * scaleY * g74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new t48(this, g74Var, (byte) 1), this, 51, i, i2 - bm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, r58 r58Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.i1;
        if (o8Var != null && o8Var.isShowing()) {
            this.i1.d(true);
            return;
        }
        if (this.j1 == null) {
            this.k1 = new Rect();
            q58 q58Var = new q58(this, getContext());
            this.j1 = q58Var;
            q58Var.setAnimationEnabled(true);
            this.j1.setOnTouchListener(new c7(this, (byte) 12));
            this.j1.setDispatchKeyEventListener(new v48(this));
            this.j1.setShownFromBottom(true);
        }
        q58 q58Var2 = this.j1;
        q58Var2.a0 = z;
        q58Var2.d();
        runnable.run();
        if (this.i1 == null) {
            o8 o8Var2 = new o8(this.j1, -2, -2);
            this.i1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.i1.setOutsideTouchable(true);
            this.i1.setClippingEnabled(true);
            this.i1.setInputMethodMode(2);
            this.i1.setSoftInputMode(0);
            this.i1.getContentView().setFocusableInTouchMode(true);
            this.i1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.j1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), Integer.MIN_VALUE));
        this.i1.setFocusable(true);
        int measuredWidth = i2 - (this.j1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.j1.getMeasuredHeight();
        this.i1.showAtLocation(r58Var, i, measuredWidth, measuredHeight);
        o8.i(this.j1);
        Drawable mutate = getContext().getResources().getDrawable(2131232592).mutate();
        q58 q58Var3 = this.j1;
        if (z) {
            q58Var3.setBackgroundDrawable(new fn0(new gn0(this.F1, q58Var3, 5, false), measuredWidth, measuredHeight, mutate, bm.O(8.3f)));
            return;
        }
        q58Var3.setBackgroundDrawable(mutate);
        this.j1.setBackgroundColor(-14145495);
    }

    public final void I0(boolean z) {
        if (this.D1 != z) {
            if (z || this.A1 != null) {
                this.D1 = z;
                float f = 0.0f;
                if (z) {
                    this.A1.k();
                    this.A1.setVisibility(0);
                    this.A1.setSelectedReaction(this.B1.getCurrentReaction());
                    this.A1.getParent().bringChildToFront(this.A1);
                    this.E1 = true;
                    this.n1.invalidate();
                    float f2 = this.C1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.A1.setTransitionProgress(this.C1);
                    ofFloat.addUpdateListener(new m48(this, (byte) 2));
                    ofFloat.addListener(new fj4((byte) 17, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(f73.g);
                    ofFloat.start();
                    return;
                }
                this.B1 = null;
                if (this.A1.getReactionsWindow() != null) {
                    this.A1.getReactionsWindow().e();
                }
                this.A1.animate().alpha(0.0f).setDuration(150L).setListener(new f58(this, (byte) 0)).start();
            }
        }
    }

    @Override
    public final int J() {
        return this.p1.l - this.n1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        float f;
        if (this.V0 != z) {
            this.V0 = z;
            mza mzaVar = this.W0;
            if (mzaVar != null) {
                mzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            mza mzaVar2 = new mza(new uo4(f));
            this.W0 = mzaVar2;
            nza nzaVar = new nza();
            if (!z) {
                f2 = 0.0f;
            }
            nzaVar.i = f2;
            nzaVar.b(1250.0f);
            nzaVar.a(1.0f);
            mzaVar2.m = nzaVar;
            if (z) {
                l48 l48Var = this.N0;
                l48Var.setAlpha(0.0f);
                l48Var.setVisibility(0);
            }
            this.W0.b(new p20(this, (byte) 8));
            this.W0.a(new p48(this, z, (byte) 1));
            this.W0.h();
        }
    }

    public final PointF K0(g74 g74Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        ku6 ku6Var = this.g0;
        if (ku6Var != null) {
            f3 = 200.0f / ku6Var.c;
        }
        float f4 = 0.2f;
        if (g74Var != null) {
            PointF position = g74Var.getPosition();
            float min = Math.min(g74Var.getHeight(), g74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (ku6Var != null) {
            f5 = 100.0f / ku6Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                m58 m58Var = this.s0;
                if (i2 >= m58Var.getChildCount()) {
                    break;
                }
                View childAt = m58Var.getChildAt(i2);
                if ((childAt instanceof g74) && !(childAt instanceof ka7)) {
                    PointF position2 = ((g74) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        f3 = Math.min(childAt.getHeight(), childAt.getWidth()) * f;
                        z = true;
                    }
                } else {
                    f = f4;
                    f2 = f5;
                }
                i2++;
                f5 = f2;
                f4 = f;
            }
            float f6 = f4;
            float f7 = f5;
            if (!z) {
                break;
            }
            i++;
            V = new PointF(V.x + f3, V.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return V;
    }

    public final void L0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.z0 != i && this.A0 != i) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.z0;
            ViewGroup viewGroup3 = this.M0;
            ViewGroup viewGroup4 = this.L0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.A0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.g1;
            qf8 e = qf8.e(i3);
            boolean z2 = true;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            if (e.l != z) {
                e.l = z;
                if (z) {
                    e.i(-1, false);
                } else {
                    e.i(e.a.getInt("brush", 0), false);
                }
            }
            int c = qf8.e(i3).c();
            jqb jqbVar = this.b1;
            jqbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.K1 = z2;
            y0(jqbVar, null, false);
            this.K1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.C0 = duration;
            duration.setInterpolator(f73.f);
            this.C0.addUpdateListener(new hl(this, viewGroup, viewGroup2, (byte) 3));
            this.C0.addListener(new mr1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.C0.start();
        }
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > bm.M(50.0f) && this.W1 && !bm.E && !bm.R1()) {
            if (z) {
                this.b2 = i;
                lj7.d1().edit().putInt("kbd_height_land3", this.b2).commit();
            } else {
                this.a2 = i;
                lj7.d1().edit().putInt("kbd_height", this.a2).commit();
            }
        }
        boolean z4 = this.V1;
        c58 c58Var = this.p1;
        if (z4) {
            if (z) {
                i2 = this.b2;
            } else {
                i2 = this.a2;
            }
            int paddingUnderContainer = this.n1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.U1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = bm.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.U1.setLayoutParams(layoutParams);
                this.Y1 = layoutParams.height;
                c58Var.a();
                requestLayout();
            }
        }
        if (this.c2 == i && this.d2 == z) {
            return;
        }
        this.c2 = i;
        this.d2 = z;
        boolean z5 = this.W1;
        g74 g74Var = this.k0;
        if (g74Var instanceof wvb) {
            if (((wvb) g74Var).getEditText().isFocused() && c58Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.W1 = z2;
        } else {
            this.W1 = false;
            z2 = false;
        }
        if (z2 && this.V1) {
            D0(0);
        }
        if (this.Y1 != 0 && !(z3 = this.W1) && z3 != z5 && !this.V1) {
            this.Y1 = 0;
            c58Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.W1 && this.Y1 > 0 && this.Z1) {
            this.Z1 = false;
        }
        M0();
    }

    public final void M0() {
        boolean z;
        c58 c58Var = this.p1;
        z38 z38Var = this.M0;
        if (z38Var != null) {
            if (c58Var.c()) {
                z38Var.a(2131231519);
            } else if (this.V1) {
                z38Var.a(2131231511);
            } else {
                z38Var.a(2131232052);
            }
        }
        if (!c58Var.c() && !this.V1) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        bm.R3(1.0f, this.P0, z2, false);
        bm.R3(1.0f, this.O0, z2, false);
        bm.R3(1.0f, this.R0, z, false);
        bm.R3(1.0f, this.Q0, z, false);
    }

    public final void N0() {
        float f;
        g74 g74Var;
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.p0.getParent();
        if (view == null) {
            return;
        }
        c58 c58Var = this.p1;
        if (((c58Var.c() && !c58Var.d) || this.Y1 > 0) && (g74Var = this.k0) != null) {
            f = view.getScaleY() * (-(g74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.J1 = ofFloat;
        ofFloat.setDuration(350L);
        this.J1.setInterpolator(f73.h);
        this.J1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r58.O0():void");
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new g28(this, view, (byte) 1)).start();
    }

    public final PointF V() {
        m58 m58Var = this.s0;
        int measuredWidth = m58Var.getMeasuredWidth();
        int measuredHeight = m58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.s1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.t1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        bn[] bnVarArr;
        boolean z = this.x1;
        m58 m58Var = this.s0;
        boolean z2 = true;
        if (!z && !this.z1) {
            int i = 0;
            loop0: while (true) {
                if (i < m58Var.getChildCount()) {
                    View childAt = m58Var.getChildAt(i);
                    boolean z3 = childAt instanceof wvb;
                    int i2 = this.g1;
                    if (z3) {
                        CharSequence text = ((wvb) childAt).getText();
                        if (text instanceof Spanned) {
                            for (bn bnVar : (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) {
                                TLRPC.Document document = bnVar.document;
                                if (document == null) {
                                    document = qm.e(i2, bnVar.getDocumentId());
                                }
                                if (document != null) {
                                    qm.g(i2).e(document);
                                }
                                wf4.H(i2);
                                if (dib.u(document, wf4.L(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof tdb) {
                        TLRPC.Document sticker = ((tdb) childAt).getSticker();
                        wf4.H(i2);
                        if (dib.u(sticker, wf4.L(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof ny9) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        }
        for (int i3 = 0; i3 < m58Var.getChildCount(); i3++) {
            View childAt2 = m58Var.getChildAt(i3);
            if (childAt2 instanceof g74) {
                ((g74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        ezb.X(textView, cyb.y8, this.h1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final yd1 Y() {
        hwa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new jqb(1.0f, this.b1.c, -1));
        float f = paintingSize.a / 9.0f;
        u48 u48Var = new u48(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = u48Var;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth(this.s1 - bm.M(32.0f));
        yd1Var.setTypeface(qf8.e(this.g1).j);
        yd1Var.setType(3);
        td1 td1Var = this.L1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final xl4 xl4Var = this.N1;
            Objects.requireNonNull(xl4Var);
            yd1Var.setPositionProvider(new ts6(xl4Var, (byte) 26));
            yd1Var.setOnEditing(new xmc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            xl4Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            xl4Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            yd1Var.setOnSeek(new xmc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            xl4Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            xl4Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.s0.addView(yd1Var, h3f.c(-2.0f, -2));
        A0(yd1Var, 1);
        W();
        ku6 ku6Var = this.g0;
        if (ku6Var != null) {
            yd1Var.j(1.0f / ku6Var.c);
            yd1Var.f(-(ku6Var.k + ku6Var.d));
        }
        return yd1Var;
    }

    public final id6 Z(wc6 wc6Var) {
        int measuredWidth;
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m58 m58Var = this.s0;
        if (m58Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.s1;
        } else {
            measuredWidth = m58Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        id6 id6Var = new id6(getContext(), K0, this.g1, wc6Var, f / 360.0f, M);
        if (K0.x == m58Var.getMeasuredWidth() / 2.0f) {
            id6Var.setStickyX(2);
        }
        if (K0.y == m58Var.getMeasuredHeight() / 2.0f) {
            id6Var.setStickyY(2);
        }
        jqb jqbVar = this.b1;
        if (jqbVar != null && (i = jqbVar.a) != -47814) {
            id6Var.setColor(i);
        }
        id6Var.setDelegate(this);
        id6Var.setMaxWidth(M);
        m58Var.addView(id6Var, h3f.c(-2.0f, -2));
        W();
        ku6 ku6Var = this.g0;
        if (ku6Var != null) {
            id6Var.j(1.0f / ku6Var.c);
            id6Var.f(-(ku6Var.k + ku6Var.d));
        }
        return id6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final mk6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m58 m58Var = this.s0;
        if (m58Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.s1;
        } else {
            measuredWidth = m58Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        mk6 mk6Var = new mk6(getContext(), K0, this.g1, messageMedia, mediaArea, f / 240.0f, M);
        if (K0.x == m58Var.getMeasuredWidth() / 2.0f) {
            mk6Var.setStickyX(2);
        }
        if (K0.y == m58Var.getMeasuredHeight() / 2.0f) {
            mk6Var.setStickyY(2);
        }
        jqb jqbVar = this.b1;
        if (jqbVar != null && (i = jqbVar.a) != -47814) {
            mk6Var.setColor(i);
        }
        mk6Var.setDelegate(this);
        mk6Var.setMaxWidth(M);
        m58Var.addView(mk6Var, h3f.c(-2.0f, -2));
        W();
        ku6 ku6Var = this.g0;
        if (ku6Var != null) {
            mk6Var.j(1.0f / ku6Var.c);
            mk6Var.f(-(ku6Var.k + ku6Var.d));
        }
        return mk6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A8));
        hashSet.add(Integer.valueOf(cyb.b5));
        hashSet.add(Integer.valueOf(cyb.d5));
        hashSet.add(Integer.valueOf(cyb.l5));
        hashSet.add(Integer.valueOf(cyb.tf));
        hashSet.add(Integer.valueOf(cyb.wf));
        hashSet.add(Integer.valueOf(cyb.zf));
        hashSet.add(Integer.valueOf(cyb.Df));
        hashSet.add(Integer.valueOf(cyb.yf));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.vi));
        hashSet.add(Integer.valueOf(cyb.oi));
        hashSet.add(Integer.valueOf(cyb.ni));
        hashSet.add(Integer.valueOf(cyb.pi));
        hashSet.add(Integer.valueOf(cyb.qi));
        hashSet.add(Integer.valueOf(cyb.vf));
        hashSet.add(Integer.valueOf(cyb.uf));
        hashSet.add(Integer.valueOf(cyb.U6));
    }

    @Override
    public final void b() {
        setTextType((this.m0 + 1) % 4);
    }

    public final li8 b0(String str, boolean z) {
        float f;
        hwa hwaVar;
        this.Q1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            bg4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        m58 m58Var = this.s0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.s1, m58Var.getMeasuredWidth()) * 0.5d);
            hwaVar = new hwa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.t1, m58Var.getMeasuredHeight()) * 0.5d);
            hwaVar = new hwa(f * floor2, floor2);
        }
        hwa hwaVar2 = hwaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = hwaVar2.a;
            hwaVar2.a = hwaVar2.b;
            hwaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        li8 li8Var = new li8(context, V, hwaVar2, str, intValue);
        li8Var.setDelegate(this);
        m58Var.addView(li8Var);
        W();
        return li8Var;
    }

    @Override
    public final void c(int i) {
        g74 g74Var = this.k0;
        if (g74Var instanceof wvb) {
            A0((wvb) g74Var, i);
            qf8 e = qf8.e(this.g1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final uc9 c0(boolean z) {
        String str;
        hwa hwaVar = new hwa(bm.M(106.0f), bm.M(106.0f));
        PointF V = V();
        m58 m58Var = this.s0;
        if (m58Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < m58Var.getChildCount(); i++) {
                    View childAt = m58Var.getChildAt(i);
                    if (l4f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < bm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (m58Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (m58Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, m58Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, m58Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? g74Var = new g74(getContext(), V);
        g74Var.t0 = new bkb(g74Var);
        g74Var.u0 = new bkb(g74Var);
        g74Var.v0 = new rc9(g74Var);
        g74Var.w0 = new rc9(g74Var);
        gn gnVar = new gn((View) g74Var);
        g74Var.y0 = gnVar;
        gn gnVar2 = new gn((View) g74Var);
        g74Var.z0 = gnVar2;
        g74Var.B0 = 1.0f;
        g74Var.s0 = hwaVar;
        gnVar2.e(true, 1.0f);
        gnVar.e(true, 1.0f);
        ArrayList arrayList = py6.d0(dlc.t0).h;
        rc9 rc9Var = g74Var.v0;
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (((TLRPC.TL_availableReaction) arrayList.get(i2)).title.equals("Red Heart")) {
                    str = ((TLRPC.TL_availableReaction) arrayList.get(i2)).reaction;
                    break;
                }
                i2++;
            } else {
                str = ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
                break;
            }
        }
        xd9 b = xd9.b(str);
        g74Var.x0 = b;
        rc9Var.e(b);
        g74Var.k();
        g74Var.setDelegate(this);
        m58Var.addView(g74Var);
        W();
        if (z) {
            u0(g74Var);
            w0(g74Var);
        }
        return g74Var;
    }

    public final ny9 d0(String str, boolean z) {
        float f;
        this.Q1 = true;
        this.S1 = true;
        h0();
        m58 m58Var = this.s0;
        int measuredWidth = m58Var.getMeasuredWidth();
        m58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.s1;
        }
        float floor = (float) Math.floor(0.43f * f);
        hwa hwaVar = new hwa(floor, floor);
        ny9 ny9Var = new ny9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - bm.M(16.0f), (hwaVar.b / 2.0f) + bm.M(72.0f)), hwaVar, str);
        ny9Var.setDelegate(this);
        m58Var.addView(ny9Var);
        W();
        if (z) {
            u0(ny9Var);
            post(new w48(this, ny9Var, (byte) 0));
        }
        this.S1 = false;
        return ny9Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ku6 ku6Var;
        int i = 0;
        if ((view == this.p0 || view == this.q0 || view == this.s0 || view == this.r0) && (ku6Var = this.g0) != null) {
            canvas.save();
            if (!this.o0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = ku6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * ku6Var.e)) / ku6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * ku6Var.f)) / ku6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final j58 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        ku6 ku6Var = this.g0;
        if (ku6Var != null) {
            f = -(ku6Var.k + ku6Var.d);
            f2 = 0.75f / ku6Var.c;
        } else {
            f = 0.0f;
        }
        i56 i56Var = new i56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? tdbVar = new tdb(context, i56Var.a, i56Var.c, i56Var.b, new hwa(floor, floor), document, obj);
        boolean D4 = ab7.D4(document);
        ImageReceiver imageReceiver = tdbVar.z0;
        if (D4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        tdbVar.setDelegate(this);
        this.s0.addView(tdbVar);
        W();
        return tdbVar;
    }

    public final wvb f0(boolean z) {
        hwa paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        wvb wvbVar = new wvb(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.b1, this.m0);
        float f = paintingSize.a / 9.0f;
        u48 u48Var = new u48(this, (byte) 0);
        wvbVar.y0 = (int) (0.5f * f);
        wvbVar.z0 = (int) (f * 2.0f);
        wvbVar.A0 = u48Var;
        float f2 = K0.x;
        m58 m58Var = this.s0;
        if (f2 == m58Var.getMeasuredWidth() / 2.0f) {
            wvbVar.setStickyX(2);
        }
        if (K0.y == m58Var.getMeasuredHeight() / 2.0f) {
            wvbVar.setStickyY(2);
        }
        wvbVar.setDelegate(this);
        wvbVar.setMaxWidth(this.s1 - bm.M(32.0f));
        int i = this.g1;
        wvbVar.setTypeface(qf8.e(i).j);
        wvbVar.setType(qf8.e(i).h);
        m58Var.addView(wvbVar, h3f.c(-2.0f, -2));
        W();
        ku6 ku6Var = this.g0;
        if (ku6Var != null) {
            wvbVar.j(1.0f / ku6Var.c);
            wvbVar.f(-(ku6Var.k + ku6Var.d));
        }
        if (z) {
            u0(wvbVar);
            wvbVar.q();
            x0(wvbVar, false);
            wvbVar.getFocusedView().requestFocus();
            bm.H3(wvbVar.getFocusedView());
            this.l0 = true;
            int i2 = qf8.e(i).g;
            z38 z38Var = this.M0;
            z38Var.d(i2, true);
            z38Var.setOutlineType(qf8.e(i).h);
        }
        return wvbVar;
    }

    public final x7d g0(u7d u7dVar) {
        int measuredWidth;
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m58 m58Var = this.s0;
        if (m58Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.s1;
        } else {
            measuredWidth = m58Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        x7d x7dVar = new x7d(getContext(), K0, this.g1, u7dVar, f / 240.0f, M);
        if (K0.x == m58Var.getMeasuredWidth() / 2.0f) {
            x7dVar.setStickyX(2);
        }
        if (K0.y == m58Var.getMeasuredHeight() / 2.0f) {
            x7dVar.setStickyY(2);
        }
        jqb jqbVar = this.b1;
        if (jqbVar != null && (i = jqbVar.a) != -47814) {
            x7dVar.setColor(i);
        }
        x7dVar.setDelegate(this);
        x7dVar.setMaxWidth(M);
        m58Var.addView(x7dVar, h3f.c(-2.0f, -2));
        W();
        ku6 ku6Var = this.g0;
        if (ku6Var != null) {
            x7dVar.j(1.0f / ku6Var.c);
            x7dVar.f(-(ku6Var.k + ku6Var.d));
        }
        return x7dVar;
    }

    public int getAdditionalBottom() {
        return bm.M(24.0f);
    }

    public int getAdditionalTop() {
        return bm.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.p0.c(true, false);
    }

    public View getBottomLayout() {
        return this.u0;
    }

    public View getCancelView() {
        return this.b0;
    }

    public float getCropRotation() {
        ku6 ku6Var = this.g0;
        if (ku6Var != null) {
            return ku6Var.d + ku6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.c0;
    }

    public View getEntitiesView() {
        return this.s0;
    }

    public long getLcm() {
        return this.H0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        bn[] bnVarArr;
        m58 m58Var = this.s0;
        int childCount = m58Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = m58Var.getChildAt(i);
            if (childAt instanceof tdb) {
                TLRPC.Document sticker = ((tdb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = sticker.id;
                tL_inputDocument.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                tL_inputDocument.file_reference = bArr;
                if (bArr == null) {
                    tL_inputDocument.file_reference = new byte[0];
                }
                arrayList.add(tL_inputDocument);
            } else if (childAt instanceof wvb) {
                CharSequence text = ((wvb) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.g1, bnVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                                tL_inputDocument2.id = document.id;
                                tL_inputDocument2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                tL_inputDocument2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    tL_inputDocument2.file_reference = new byte[0];
                                }
                                arrayList.add(tL_inputDocument2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public float getOffsetTranslationY() {
        return 0.0f;
    }

    public List<View> getPreviewViews() {
        return Arrays.asList(this.p0, this.q0, this.s0, this.r0);
    }

    public View getRenderInputView() {
        return this.q0;
    }

    public oj9 getRenderView() {
        return this.p0;
    }

    public g74 getSelectedEntity() {
        return this.k0;
    }

    public View getSelectionEntitiesView() {
        return this.r0;
    }

    public View getTextDimView() {
        return this.y0;
    }

    public View getTopLayout() {
        return this.t0;
    }

    public View getWeightChooserView() {
        return this.E0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.R1) {
            return false;
        }
        if (this.k0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.p0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            m58 m58Var = this.s0;
            if (i < m58Var.getChildCount()) {
                View childAt = m58Var.getChildAt(i);
                if (childAt instanceof ny9) {
                    if (this.k0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(f73.h).withEndAction(new w48(this, (ny9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(g74 g74Var) {
        return x0(g74Var, true);
    }

    public abstract void i0();

    public final ka7 j0() {
        int i = 0;
        while (true) {
            m58 m58Var = this.s0;
            if (i < m58Var.getChildCount()) {
                View childAt = m58Var.getChildAt(i);
                if (childAt instanceof ka7) {
                    return (ka7) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.dib r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r58.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, dib):android.graphics.Bitmap");
    }

    public final boolean l0() {
        if (!this.e0.a() && !this.Q1) {
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        if (this.V1) {
            D0(0);
        }
        if (z) {
            o54 o54Var = this.U1;
            if (o54Var != null && o54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.U1.getMeasuredHeight());
                ofFloat.addUpdateListener(new m48(this, (byte) 0));
                this.X1 = true;
                ofFloat.addListener(new f58(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        o54 o54Var;
        if (!this.V1 && (o54Var = this.U1) != null && o54Var.getVisibility() != 8) {
            this.U1.setVisibility(8);
        }
        int i = this.Y1;
        this.Y1 = 0;
        if (i != 0) {
            this.p1.a();
        }
    }

    @Override
    public final boolean o() {
        return !(this.k0 instanceof ka7);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        td1 td1Var = this.L1;
        if (td1Var != null) {
            td1Var.f(null);
            ud1 ud1Var = td1Var.c;
            if (ud1Var != null) {
                ud1Var.e();
                td1Var.c = null;
            }
            td1Var.a.l(false);
        }
        this.N1.l(false);
        jd9 jd9Var = this.A1;
        if (jd9Var != null) {
            bm.E2(jd9Var);
            this.A1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        od1 od1Var;
        this.h0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = bm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.d0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.i0.a;
        g74 g74Var = this.k0;
        if (g74Var != null) {
            g74Var.m();
        }
        measureChild(this.u0, i, i2);
        measureChild(this.E0, i, i2);
        measureChild(this.w0, i, i2);
        td1 td1Var = this.L1;
        if (td1Var != null && (od1Var = td1Var.e) != null) {
            od1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.v0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.Y1 - this.n1.getPaddingUnderContainer(), J()), 1073741824));
        FrameLayout frameLayout = this.t0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), bm.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.h0 = false;
        if (bm.M(20.0f) >= 0 && !this.V1 && !this.X1) {
            this.h0 = true;
            n0();
            this.h0 = false;
        }
        if (bm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override
    public final boolean p() {
        return !this.l0;
    }

    public final void p0(qf8 qf8Var, Integer num) {
        qf8Var.h(num.intValue(), true);
        qf8Var.g();
        setNewColor(num.intValue());
        this.X0.setSelectedColorIndex(qf8Var.d());
        this.u1 = null;
    }

    public final void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.D1) {
            if (this.A1.getReactionsWindow() != null && !this.A1.getReactionsWindow().r) {
                this.A1.b();
                return true;
            }
            I0(false);
            return true;
        } else if (this.c1) {
            C0(false);
            return true;
        } else if (this.V1) {
            m0(true);
            return true;
        } else if (!this.l0) {
            return false;
        } else {
            if (this.n0) {
                this.n0 = false;
                this.p1.b(true);
                return false;
            }
            x0(null, true);
            return true;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.h0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(e21 e21Var) {
        boolean z = e21Var instanceof y11;
        u58 u58Var = this.E0;
        if (!z && !(e21Var instanceof a21)) {
            u58Var.b(0.05f, 1.0f);
        } else {
            u58Var.b(0.4f, 1.75f);
        }
        u58Var.setDrawCenter(!(e21Var instanceof d21));
        l58 l58Var = this.p0;
        if (l58Var.getCurrentBrush() instanceof d21) {
            this.D0 = true;
        }
        l58Var.setBrush(e21Var);
        jqb jqbVar = this.b1;
        int i = jqbVar.a;
        jqbVar.a = qf8.e(this.g1).c();
        jqbVar.c = this.F0.get();
        y0(jqbVar, Integer.valueOf(i), false);
        this.q0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(cn0 cn0Var) {
        this.F1 = cn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.R1 != z) {
            this.R1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            m58 m58Var = this.s0;
            if (i < m58Var.getChildCount()) {
                View childAt = m58Var.getChildAt(i);
                if (childAt instanceof tdb) {
                    ImageReceiver imageReceiver = ((tdb) childAt).z0;
                    db9 y = imageReceiver.y();
                    imageReceiver.m();
                    if (y != null) {
                        y.J(Math.round(((((float) j) % ((float) y.n())) / ((float) y.n())) * y.e[0]), true, false);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.z1) {
            this.z1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.m1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.l1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.W1 && !this.V1) {
            this.Q1 = true;
            f0(true);
            return;
        }
        if (this.V1) {
            g74 g74Var = this.k0;
            if (g74Var instanceof wvb) {
                this.p1.e = true;
                bm.H3(((wvb) g74Var).getEditText());
            }
        }
        D0(!this.V1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.z0;
        L0(1);
        postDelayed(new kn6(this, (byte) 13), 350L);
        g58 g58Var = new g58(this, getContext(), this.h1, i);
        this.P1 = g58Var;
        tlb tlbVar = this.n1;
        Objects.requireNonNull(tlbVar);
        g58Var.s1 = new gy4(tlbVar, (byte) 28);
        boolean[] zArr = {true};
        g58Var.setOnDismissListener(new s46(this, zArr, i, (byte) 1));
        g58Var.u1 = new v48(this);
        g58Var.E0(new r(this, zArr, g58Var, (byte) 2));
        g58Var.show();
        s0(true);
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.p0.getParent();
        if (view2 == null || (view = (View) view2.getParent()) == null) {
            return;
        }
        float x = (f - view2.getX()) - view.getLeft();
        float y = (f2 - view2.getY()) - view.getTop();
        float pivotX = ((x - view2.getPivotX()) / view2.getScaleX()) + view2.getPivotX();
        float pivotY = view2.getPivotY();
        fArr[0] = pivotX;
        fArr[1] = ((y - view2.getPivotY()) / view2.getScaleY()) + pivotY;
    }

    public final void u0(g74 g74Var) {
        this.e0.b(g74Var.getUUID(), new t48(this, g74Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.f1.setColor(-15132391);
    }

    @Override
    public final int[] v(g74 g74Var) {
        int[] iArr = this.T1;
        iArr[0] = (int) g74Var.getPosition().x;
        iArr[1] = (int) g74Var.getPosition().y;
        return iArr;
    }

    public final void v0(g74 g74Var) {
        g74 g74Var2 = this.k0;
        if (g74Var == g74Var2 && g74Var2 != null) {
            g74Var2.l(g74Var2.o0, false);
            x0(null, true);
            if (g74Var instanceof wvb) {
                ValueAnimator valueAnimator = this.C0;
                if (valueAnimator != null && this.A0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.s0.removeView(g74Var);
        W();
        if (g74Var != null) {
            UUID uuid = g74Var.getUUID();
            gjc gjcVar = this.e0;
            gjcVar.b.remove(uuid);
            gjcVar.c.remove(uuid);
            bm.f3(new cub(gjcVar, (byte) 25));
        }
        u58 u58Var = this.E0;
        v64 v64Var = this.F0;
        u58Var.setValueOverride(v64Var);
        u58Var.setShowPreview(true);
        float f = v64Var.get();
        jqb jqbVar = this.b1;
        jqbVar.c = f;
        y0(jqbVar, null, false);
        if (!this.S1 && (g74Var instanceof ny9)) {
            ulb ulbVar = ((ykb) this).f2;
            jlb jlbVar = ulbVar.Y0;
            if (jlbVar != null) {
                jlbVar.s(null, null, true);
            }
            ykb ykbVar = ulbVar.w1;
            if (ykbVar != null) {
                ykbVar.h0();
            }
            klb klbVar = ulbVar.d1;
            if (klbVar != null) {
                klbVar.setHasRoundVideo(false);
            }
            dib dibVar = ulbVar.L1;
            if (dibVar != null) {
                File file = dibVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    dibVar = ulbVar.L1;
                    dibVar.o0 = null;
                }
                if (dibVar.p0 != null) {
                    try {
                        new File(ulbVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    ulbVar.L1.p0 = null;
                }
            }
        }
    }

    @Override
    public final qf8 w() {
        return qf8.e(this.g1);
    }

    public final void w0(g74 g74Var) {
        x0(g74Var, true);
    }

    public final boolean x0(g74 g74Var, boolean z) {
        boolean z2;
        s2c s2cVar;
        s2c s2cVar2;
        jd9 jd9Var;
        int i;
        int i2;
        boolean z3 = g74Var instanceof wvb;
        int i3 = 0;
        if (z3 && ((i2 = this.A0) != -1 ? i2 != 2 : this.z0 != 2)) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.c1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            wvb wvbVar = (wvb) g74Var;
            int gravity = wvbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            z38 z38Var = this.M0;
            z38Var.setAlignment(i);
            j48 typeface = wvbVar.getTypeface();
            if (typeface != null) {
                z38Var.setTypeface(typeface.a);
            }
            z38Var.e(wvbVar.getType(), true);
            this.v0.invalidate();
        }
        g74 g74Var2 = this.k0;
        if (g74Var2 != null) {
            if (g74Var2 == g74Var) {
                if (!g74Var.f0) {
                    if (g74Var instanceof mk6) {
                        mk6 mk6Var = (mk6) g74Var;
                        mk6Var.setType((mk6Var.getType() + 1) % mk6Var.getTypesCount());
                        return true;
                    } else if (g74Var instanceof x7d) {
                        x7d x7dVar = (x7d) g74Var;
                        x7dVar.setType((x7dVar.getType() + 1) % x7dVar.getTypesCount());
                        return true;
                    } else if (g74Var instanceof id6) {
                        id6 id6Var = (id6) g74Var;
                        xc6 xc6Var = id6Var.s0;
                        if (xc6Var.e()) {
                            if (xc6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            xc6Var.setPreviewType(i3);
                            return true;
                        }
                        id6Var.setType(id6Var.getNextType());
                        return true;
                    } else if (!this.l0) {
                        if (g74Var instanceof wvb) {
                            this.n0 = true;
                            i0();
                            return true;
                        } else if (g74Var instanceof uc9) {
                            uc9 uc9Var = (uc9) g74Var;
                            if (this.D1 && this.B1 == g74Var) {
                                uc9Var.q(true);
                                return true;
                            }
                            uc9 uc9Var2 = this.B1;
                            if (uc9Var2 != null && uc9Var2 != uc9Var && (jd9Var = this.A1) != null) {
                                jd9Var.animate().alpha(0.0f).setListener(new d58(jd9Var, (byte) 0));
                                this.A1 = null;
                                this.D1 = false;
                                this.C1 = 0.0f;
                            }
                            if (this.A1 == null) {
                                jd9 jd9Var2 = new jd9(2, this.g1, new yv0(new s83(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.A1 = jd9Var2;
                                gn0 gn0Var = new gn0(this.F1, jd9Var2, 0, false);
                                this.A1.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                                this.n1.addView(this.A1, h3f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(hp2.o(-16777216, 120));
                                this.A1.setDelegate(new e58(this, gn0Var, paint));
                                this.A1.m(null, null, true);
                            }
                            this.A1.setFragment(LaunchActivity.Q());
                            this.B1 = uc9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(g74Var2);
                            return true;
                        }
                    } else if (g74Var2 instanceof wvb) {
                        bm.H3(((wvb) g74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            g74Var2.l(g74Var2.o0, false);
            g74 g74Var3 = this.k0;
            if (g74Var3 instanceof wvb) {
                ((wvb) g74Var3).r();
                if (!z3) {
                    this.l0 = false;
                    bm.w1(((wvb) this.k0).getFocusedView());
                    m0(false);
                }
            } else if ((g74Var3 instanceof ny9) && (s2cVar2 = ((ykb) this).f2.a1) != null) {
                s2cVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        g74 g74Var4 = this.k0;
        this.k0 = g74Var;
        if ((g74Var4 instanceof wvb) && TextUtils.isEmpty(((wvb) g74Var4).getText()) && !(g74Var4 instanceof yd1)) {
            v0(g74Var4);
        }
        g74 g74Var5 = this.k0;
        if (g74Var4 != g74Var5 && (g74Var5 instanceof ny9) && (s2cVar = ((ykb) this).f2.a1) != null) {
            s2cVar.l(true);
        }
        g74 g74Var6 = this.k0;
        v64 v64Var = this.F0;
        jqb jqbVar = this.b1;
        u58 u58Var = this.E0;
        if (g74Var6 != null) {
            a58 a58Var = this.r0;
            g74Var6.o0 = a58Var;
            g74Var6.l(a58Var, true);
            g74 g74Var7 = this.k0;
            if (g74Var7 instanceof wvb) {
                wvb wvbVar2 = (wvb) g74Var7;
                wvbVar2.getSwatch().c = jqbVar.c;
                wvbVar2.B0 = false;
                z0(wvbVar2.getSwatch());
                setTextWeightRange(wvbVar2);
                u58Var.setValueOverride(new w46(wvbVar2, (int) (this.i0.a / 9.0f), (byte) 1));
                u58Var.setShowPreview(false);
            } else {
                u58Var.setValueOverride(v64Var);
                u58Var.setShowPreview(true);
                jqbVar.c = v64Var.get();
                y0(jqbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.C0;
            if (valueAnimator2 != null && this.A0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.c1) {
                C0(false);
            }
            L0(0);
            u58Var.setValueOverride(v64Var);
            u58Var.setShowPreview(true);
            jqbVar.c = v64Var.get();
            y0(jqbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(jqb jqbVar, Integer num, boolean z) {
        jqb jqbVar2 = this.b1;
        if (jqbVar2 != jqbVar) {
            jqbVar2.a = jqbVar.a;
            jqbVar2.b = jqbVar.b;
            jqbVar2.c = jqbVar.c;
            int i = this.g1;
            qf8.e(i).h(jqbVar.a, true);
            qf8.e(i).j(jqbVar.c);
        }
        int i2 = jqbVar.a;
        l58 l58Var = this.p0;
        l58Var.setColor(i2);
        l58Var.setBrushSize(jqbVar.c);
        int i3 = jqbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new e64(this, num, i3, (byte) 3));
            duration.start();
        } else {
            n58 n58Var = this.u0;
            if (n58Var != null) {
                n58Var.invalidate();
            }
        }
        g74 g74Var = this.k0;
        if (g74Var instanceof wvb) {
            if (!this.K1) {
                ((wvb) g74Var).setSwatch(new jqb(jqbVar.b, jqbVar.c, jqbVar.a));
            }
        } else if (z) {
            if (g74Var instanceof mk6) {
                ((mk6) g74Var).setColor(jqbVar.a);
                ((mk6) this.k0).setType(3);
            } else if (g74Var instanceof x7d) {
                ((x7d) g74Var).setColor(jqbVar.a);
                ((x7d) this.k0).setType(3);
            } else if (g74Var instanceof id6) {
                ((id6) g74Var).setColor(jqbVar.a);
                ((id6) this.k0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new u48(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(jqb jqbVar) {
        y0(jqbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
