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
public abstract class h08 extends sqa implements sy7, r44, oy7, qqa, mfb {
    public boolean A0;
    public Runnable A1;
    public int B0;
    public Runnable B1;
    public boolean C0;
    public final pfb C1;
    public final boolean D0;
    public AnimatorSet D1;
    public final b08 E0;
    public final sz7 E1;
    public final tb F0;
    public zbb F1;
    public final qz7 G0;
    public ArrayList G1;
    public final c08 H0;
    public int H1;
    public final FrameLayout I0;
    public int I1;
    public final d08 J0;
    public cn2 J1;
    public final qz7 K0;
    public final boolean K1;
    public final FrameLayout L0;
    public final File L1;
    public f7 M0;
    public final boolean M1;
    public final View N0;
    public final boolean N1;
    public int O0;
    public boolean O1;
    public int P0;
    public w79 P1;
    public float Q0;
    public g79 Q1;
    public ValueAnimator R0;
    public float R1;
    public boolean S0;
    public boolean S1;
    public final k08 T0;
    public boolean T1;
    public final yj3 U0;
    public tl0 U1;
    public final int V0;
    public final n00 V1;
    public BigInteger W0;
    public final ffb W1;
    public TextView X0;
    public boolean X1;
    public TextView Y0;
    public ObjectAnimator Y1;
    public TextView Z0;
    public boolean Z1;
    public final ty7 a1;
    public final ic1 a2;
    public final qy7 b1;
    public final zbb b2;
    public final bz7 c1;
    public final bj4 c2;
    public final ImageView d1;
    public final float[] d2;
    public final TextView e1;
    public wz7 e2;
    public final TextView f1;
    public boolean f2;
    public final TextView g1;
    public boolean g2;
    public final Paint h1;
    public boolean h2;
    public final Paint i1;
    public final int[] i2;
    public float j1;
    public a34 j2;
    public boolean k1;
    public boolean k2;
    public pta l1;
    public boolean l2;
    public final rz7 m1;
    public boolean m2;
    public final Paint n1;
    public int n2;
    public final Paint o1;
    public boolean o2;
    public final Paint p1;
    public int p2;
    public final gy7 q0;
    public final fkb q1;
    public int q2;
    public final ly7 r0;
    public boolean r1;
    public int r2;
    public final Bitmap s0;
    public pta s1;
    public boolean s2;
    public final zcc t0;
    public float t1;
    public final hp3 u0;
    public final Paint u1;
    public final mq6 v0;
    public final int v1;
    public boolean w0;
    public final xm5 w1;
    public jqa x0;
    public m8 x1;
    public boolean y0;
    public g08 y1;
    public t44 z0;
    public Rect z1;

    public h08(Context context, boolean z, File file, boolean z2, boolean z3, pfb pfbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, zbb zbbVar, int i3, int i4, mq6 mq6Var, tl0 tl0Var, j63 j63Var, n00 n00Var, ffb ffbVar) {
        super(context, activity);
        fkb fkbVar;
        tl0 tl0Var2;
        int i5;
        this.O0 = 0;
        this.P0 = -1;
        final ueb uebVar = (ueb) this;
        yj3 yj3Var = new yj3(uebVar, (byte) 25);
        this.U0 = yj3Var;
        Paint paint = new Paint(1);
        this.h1 = paint;
        Paint paint2 = new Paint(1);
        this.i1 = paint2;
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.p1 = paint3;
        fkb fkbVar2 = new fkb(1.0f, 0.016773745f, -1);
        this.q1 = fkbVar2;
        this.u1 = new Paint(1);
        bj4 bj4Var = new bj4(uebVar, (byte) 22);
        this.c2 = bj4Var;
        this.d2 = new float[2];
        this.g2 = false;
        this.i2 = new int[2];
        new wk7(uebVar, (byte) 3);
        setDelegate(this);
        this.U1 = tl0Var;
        this.V1 = n00Var;
        this.K1 = z;
        this.L1 = file;
        this.M1 = z2;
        this.N1 = z3;
        this.C1 = pfbVar;
        this.H1 = i3;
        this.I1 = i4;
        this.W1 = ffbVar;
        this.v1 = i;
        if (z2 && !z3 && zbbVar != null && zbbVar.L != null && !zbbVar.v()) {
            this.b2 = zbbVar;
            File file2 = zbbVar.L;
            ic1 ic1Var = (file2 != null && file2.exists() && DictationAsr.x(i) && do3.h()) ? new ic1(file2, bj4Var) : null;
            this.a2 = ic1Var;
            if (ic1Var != null) {
                ic1Var.d = new gz7(uebVar, (byte) 0);
            }
        }
        xm5 xm5Var = new xm5(j63Var);
        this.w1 = xm5Var;
        this.v0 = mq6Var;
        this.D0 = context instanceof BubbleActivity;
        fa8 e = fa8.e(i);
        e.i(0, true);
        fkbVar2.a = e.c();
        fkbVar2.c = e.i;
        hp3 hp3Var = new hp3("Paint", true);
        this.u0 = hp3Var;
        this.s0 = bitmap;
        this.V0 = i2;
        zcc zccVar = new zcc();
        this.t0 = zccVar;
        zccVar.a = new fp6(uebVar, (byte) 25);
        View view = new View(context);
        this.N0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        r08 r08Var = new r08(getPaintingSize(), null, i2, tl0Var);
        if (zbbVar == null || !zbbVar.u) {
            fkbVar = fkbVar2;
            tl0Var2 = tl0Var;
        } else {
            fkbVar = fkbVar2;
            tl0Var2 = null;
        }
        b08 b08Var = new b08(uebVar, context, r08Var, bitmap, bitmap2, tl0Var2);
        this.E0 = b08Var;
        b08Var.setDelegate(new h44(uebVar, (byte) 21));
        b08Var.setUndoStore(zccVar);
        b08Var.setQueue(hp3Var);
        b08Var.setVisibility(4);
        tb tbVar = new tb((byte) 24, context, uebVar);
        this.F0 = tbVar;
        tbVar.setVisibility(4);
        c08 c08Var = new c08(uebVar, context, new zh4(uebVar, (byte) 21));
        this.H0 = c08Var;
        this.F1 = zbbVar;
        this.G1 = arrayList;
        if (this.H1 > 0 && this.I1 > 0) {
            G0();
        }
        c08Var.setVisibility(4);
        this.G0 = new qz7(uebVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        frameLayout.setPadding(hl.M(4.0f), hl.M(12.0f), hl.M(4.0f), hl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, rwe.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.d1 = imageView;
        imageView.setImageResource(2131232550);
        imageView.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
        imageView.setBackground(xrb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ueb uebVar2 = uebVar;
                switch (b) {
                    case 0:
                        if (uebVar2.r1) {
                            uebVar2.H0(false);
                            return;
                        } else if (uebVar2.k2) {
                            uebVar2.s0(true);
                            return;
                        } else if (uebVar2.A0) {
                            uebVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = uebVar2.B1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b08 b08Var2 = uebVar2.E0;
                        if (b08Var2 != null && (b08Var2.getCurrentBrush() instanceof v01)) {
                            b08Var2.b();
                            uebVar2.a1.setSelectedIndex(1);
                            uebVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        uebVar2.t0.c();
                        return;
                    case 2:
                        b08 b08Var3 = uebVar2.E0;
                        zcc zccVar2 = uebVar2.t0;
                        if (zccVar2.a()) {
                            if (b08Var3 != null && (b08Var3.getCurrentBrush() instanceof v01)) {
                                b08Var3.b();
                                uebVar2.a1.setSelectedIndex(1);
                                uebVar2.s((w01) w01.a.get(0));
                            }
                            if (b08Var3 != null) {
                                b08Var3.a();
                            }
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            uebVar2.H0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        t44 t44Var = uebVar2.z0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (uebVar2.k2) {
                            uebVar2.s0(false);
                        }
                        uebVar2.B0(uebVar2.z0);
                        uebVar2.C0(null, true);
                        return;
                    default:
                        uebVar2.C0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, rwe.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(xrb.f0(822083583, 7, -1));
        linearLayout.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0(2131746986, null));
        linearLayout.addView(se4.k(context, 2131232551), rwe.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, rwe.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new x00((byte) 12));
        frameLayout.addView(linearLayout, rwe.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.e1 = textView2;
        textView2.setBackground(xrb.f0(822083583, 7, -1));
        textView2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        textView2.setText(xd6.M0(2131746998, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(hl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ueb uebVar2 = uebVar;
                switch (b) {
                    case 0:
                        if (uebVar2.r1) {
                            uebVar2.H0(false);
                            return;
                        } else if (uebVar2.k2) {
                            uebVar2.s0(true);
                            return;
                        } else if (uebVar2.A0) {
                            uebVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = uebVar2.B1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b08 b08Var2 = uebVar2.E0;
                        if (b08Var2 != null && (b08Var2.getCurrentBrush() instanceof v01)) {
                            b08Var2.b();
                            uebVar2.a1.setSelectedIndex(1);
                            uebVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        uebVar2.t0.c();
                        return;
                    case 2:
                        b08 b08Var3 = uebVar2.E0;
                        zcc zccVar2 = uebVar2.t0;
                        if (zccVar2.a()) {
                            if (b08Var3 != null && (b08Var3.getCurrentBrush() instanceof v01)) {
                                b08Var3.b();
                                uebVar2.a1.setSelectedIndex(1);
                                uebVar2.s((w01) w01.a.get(0));
                            }
                            if (b08Var3 != null) {
                                b08Var3.a();
                            }
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            uebVar2.H0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        t44 t44Var = uebVar2.z0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (uebVar2.k2) {
                            uebVar2.s0(false);
                        }
                        uebVar2.B0(uebVar2.z0);
                        uebVar2.C0(null, true);
                        return;
                    default:
                        uebVar2.C0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = tn8.l(frameLayout, textView2, rwe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.f1 = l;
        l.setBackground(xrb.f0(822083583, 7, -1));
        l.setText(xd6.M0(2131752058, null));
        l.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(hl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ueb uebVar2 = uebVar;
                switch (b) {
                    case 0:
                        if (uebVar2.r1) {
                            uebVar2.H0(false);
                            return;
                        } else if (uebVar2.k2) {
                            uebVar2.s0(true);
                            return;
                        } else if (uebVar2.A0) {
                            uebVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = uebVar2.B1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b08 b08Var2 = uebVar2.E0;
                        if (b08Var2 != null && (b08Var2.getCurrentBrush() instanceof v01)) {
                            b08Var2.b();
                            uebVar2.a1.setSelectedIndex(1);
                            uebVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        uebVar2.t0.c();
                        return;
                    case 2:
                        b08 b08Var3 = uebVar2.E0;
                        zcc zccVar2 = uebVar2.t0;
                        if (zccVar2.a()) {
                            if (b08Var3 != null && (b08Var3.getCurrentBrush() instanceof v01)) {
                                b08Var3.b();
                                uebVar2.a1.setSelectedIndex(1);
                                uebVar2.s((w01) w01.a.get(0));
                            }
                            if (b08Var3 != null) {
                                b08Var3.a();
                            }
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            uebVar2.H0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        t44 t44Var = uebVar2.z0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (uebVar2.k2) {
                            uebVar2.s0(false);
                        }
                        uebVar2.B0(uebVar2.z0);
                        uebVar2.C0(null, true);
                        return;
                    default:
                        uebVar2.C0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = tn8.l(frameLayout, l, rwe.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.g1 = l2;
        l2.setBackground(xrb.f0(822083583, 7, -1));
        l2.setText(xd6.M0(2131751311, null));
        l2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(hl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ueb uebVar2 = uebVar;
                switch (b) {
                    case 0:
                        if (uebVar2.r1) {
                            uebVar2.H0(false);
                            return;
                        } else if (uebVar2.k2) {
                            uebVar2.s0(true);
                            return;
                        } else if (uebVar2.A0) {
                            uebVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = uebVar2.B1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b08 b08Var2 = uebVar2.E0;
                        if (b08Var2 != null && (b08Var2.getCurrentBrush() instanceof v01)) {
                            b08Var2.b();
                            uebVar2.a1.setSelectedIndex(1);
                            uebVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        uebVar2.t0.c();
                        return;
                    case 2:
                        b08 b08Var3 = uebVar2.E0;
                        zcc zccVar2 = uebVar2.t0;
                        if (zccVar2.a()) {
                            if (b08Var3 != null && (b08Var3.getCurrentBrush() instanceof v01)) {
                                b08Var3.b();
                                uebVar2.a1.setSelectedIndex(1);
                                uebVar2.s((w01) w01.a.get(0));
                            }
                            if (b08Var3 != null) {
                                b08Var3.a();
                            }
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            uebVar2.H0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        t44 t44Var = uebVar2.z0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (uebVar2.k2) {
                            uebVar2.s0(false);
                        }
                        uebVar2.B0(uebVar2.z0);
                        uebVar2.C0(null, true);
                        return;
                    default:
                        uebVar2.C0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, rwe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        d08 d08Var = new d08(uebVar, context, e);
        this.J0 = d08Var;
        d08Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), 0);
        d08Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(d08Var, rwe.e(-1, 104, 80));
        ty7 ty7Var = new ty7(context, (zbbVar == null || zbbVar.v() || zbbVar.u || tl0Var == null) ? false : true);
        this.a1 = ty7Var;
        ty7Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        ty7Var.setDelegate(this);
        ty7Var.setSelectedIndex(1);
        d08Var.addView(ty7Var, rwe.c(48.0f, -1));
        qy7 qy7Var = new qy7(context);
        this.b1 = qy7Var;
        qy7Var.setPadding(hl.M(16.0f), 0, hl.M(8.0f), 0);
        qy7Var.setVisibility(8);
        qy7Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                ueb uebVar2 = uebVar;
                switch (b) {
                    case 0:
                        fkb fkbVar3 = uebVar2.q1;
                        uebVar2.E0(fkbVar3);
                        fa8.e(i6).j(fkbVar3.c);
                        return;
                    default:
                        uebVar2.b1.setTypeface(fa8.e(i6).j);
                        return;
                }
            }
        });
        qy7Var.setAlignment(fa8.e(i).g);
        d08Var.addView(qy7Var, rwe.c(48.0f, -1));
        qz7 qz7Var = new qz7(uebVar, context, (byte) 0);
        this.K0 = qz7Var;
        addView(qz7Var, rwe.c(-1.0f, -1));
        bz7 bz7Var = new bz7(context);
        this.c1 = bz7Var;
        bz7Var.setVisibility(8);
        bz7Var.setOnItemClickListener(new di4(uebVar, (byte) 15));
        qy7Var.setTypefaceListView(bz7Var);
        qz7Var.addView(bz7Var, rwe.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(xrb.v0(xrb.G8, xm5Var));
        rz7 rz7Var = new rz7(uebVar, context);
        this.m1 = rz7Var;
        rz7Var.setVisibility(8);
        rz7Var.setColorPalette(fa8.e(i));
        rz7Var.setColorListener(new gw(uebVar, (byte) 11));
        d08Var.addView(rz7Var, rwe.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        gy7 gy7Var = new gy7(context);
        this.q0 = gy7Var;
        gy7Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        gy7Var.setBackground(xrb.f0(1090519039, 1, -1));
        d08Var.addView(gy7Var, rwe.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        gy7Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ueb uebVar2 = uebVar;
                switch (b) {
                    case 0:
                        if (uebVar2.r1) {
                            uebVar2.H0(false);
                            return;
                        } else if (uebVar2.k2) {
                            uebVar2.s0(true);
                            return;
                        } else if (uebVar2.A0) {
                            uebVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = uebVar2.B1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b08 b08Var2 = uebVar2.E0;
                        if (b08Var2 != null && (b08Var2.getCurrentBrush() instanceof v01)) {
                            b08Var2.b();
                            uebVar2.a1.setSelectedIndex(1);
                            uebVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        uebVar2.t0.c();
                        return;
                    case 2:
                        b08 b08Var3 = uebVar2.E0;
                        zcc zccVar2 = uebVar2.t0;
                        if (zccVar2.a()) {
                            if (b08Var3 != null && (b08Var3.getCurrentBrush() instanceof v01)) {
                                b08Var3.b();
                                uebVar2.a1.setSelectedIndex(1);
                                uebVar2.s((w01) w01.a.get(0));
                            }
                            if (b08Var3 != null) {
                                b08Var3.a();
                            }
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            uebVar2.H0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        t44 t44Var = uebVar2.z0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (uebVar2.k2) {
                            uebVar2.s0(false);
                        }
                        uebVar2.B0(uebVar2.z0);
                        uebVar2.C0(null, true);
                        return;
                    default:
                        uebVar2.C0(null, true);
                        return;
                }
            }
        });
        ly7 ly7Var = new ly7(context);
        this.r0 = ly7Var;
        ly7Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        ly7Var.setBackground(xrb.f0(1090519039, 1, -1));
        ly7Var.setOnClickListener(new dy4(uebVar, context, e, (byte) 12));
        d08Var.addView(ly7Var, rwe.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        k08 k08Var = new k08(context);
        this.T0 = k08Var;
        fkb fkbVar3 = fkbVar;
        k08Var.setColorSwatch(fkbVar3);
        k08Var.setRenderView(b08Var);
        k08Var.setValueOverride(yj3Var);
        fkbVar3.c = yj3Var.get();
        k08Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                ueb uebVar2 = uebVar;
                switch (b) {
                    case 0:
                        fkb fkbVar32 = uebVar2.q1;
                        uebVar2.E0(fkbVar32);
                        fa8.e(i6).j(fkbVar32.c);
                        return;
                    default:
                        uebVar2.b1.setTypeface(fa8.e(i6).j);
                        return;
                }
            }
        });
        addView(k08Var, rwe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L0 = frameLayout2;
        addView(frameLayout2, rwe.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(hl.M(2.0f));
        D0(fkbVar3, null, false);
        s((w01) w01.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = hl.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), hl.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.E1 = new sz7(uebVar, pfbVar, new c55(uebVar, pfbVar, (byte) 16));
        lx3.C1 = i5;
    }

    public static void F0(ppb ppbVar, int i) {
        int i2;
        ppbVar.setAlign(i);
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
        ppbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = xd6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        ppbVar.getEditText().setTextAlignment(i3);
    }

    public ViewGroup getBarView() {
        if (this.O0 == 2) {
            return this.b1;
        }
        return this.a1;
    }

    private int getFrameRotation() {
        int i = this.V0;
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

    private jqa getPaintingSize() {
        jqa jqaVar = this.x0;
        if (jqaVar != null) {
            return jqaVar;
        }
        jqa jqaVar2 = new jqa(1080.0f, 1920.0f);
        this.x0 = jqaVar2;
        return jqaVar2;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            c08 c08Var = this.H0;
            if (i < c08Var.getChildCount()) {
                View childAt = c08Var.getChildAt(i);
                if (childAt instanceof r7b) {
                    ImageReceiver imageReceiver = ((r7b) childAt).z0;
                    p59 y = imageReceiver.y();
                    lm m = imageReceiver.m();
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
        fkb fkbVar = this.q1;
        int i2 = fkbVar.a;
        fkbVar.a = i;
        D0(fkbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new cn(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.B0 = i;
        t44 t44Var = this.z0;
        if (t44Var instanceof ppb) {
            ((ppb) t44Var).setType(i);
        }
        fa8 e = fa8.e(this.v1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.b1.e(i, true);
    }

    public void setTextWeightRange(t44 t44Var) {
        boolean z = t44Var instanceof nc1;
        k08 k08Var = this.T0;
        if (z) {
            k08Var.b(0.3f, 1.1f);
        } else {
            k08Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.M0 = f7Var;
        f7Var.setClipToPadding(false);
        this.M0.setOrientation(0);
        this.J0.addView(this.M0, rwe.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.X0 = textView;
        textView.setText(xd6.M0(2131746996, null).toUpperCase());
        TextView textView2 = this.X0;
        int i = xrb.i6;
        xm5 xm5Var = this.w1;
        vsb.R(textView2, xrb.f0(xrb.v0(i, xm5Var), 7, -1), null, vsb.M(i), xm5Var);
        this.X0.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        this.X0.setTextColor(-1);
        this.X0.setTextSize(1, 14.0f);
        this.X0.setGravity(1);
        this.X0.setTypeface(hl.o());
        this.X0.setSingleLine();
        this.X0.setOnClickListener(new View.OnClickListener(this) {
            public final h08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h08 h08Var = this.b;
                switch (b) {
                    case 0:
                        h08Var.z0();
                        return;
                    case 1:
                        h08Var.Q0(2);
                        if (!(h08Var.z0 instanceof ppb)) {
                            h08Var.f2 = true;
                            h08Var.l0(true);
                            return;
                        }
                        return;
                    default:
                        if (h08Var.A0) {
                            h08Var.C0(null, true);
                            return;
                        } else {
                            h08Var.Q0(0);
                            return;
                        }
                }
            }
        });
        this.M0.addView(this.X0, rwe.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.Y0 = textView3;
        textView3.setText(xd6.M0(2131746995, null).toUpperCase());
        vsb.R(this.Y0, xrb.f0(xrb.v0(i, xm5Var), 7, -1), null, vsb.M(i), xm5Var);
        this.Y0.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        this.Y0.setOnClickListener(new View.OnClickListener(this) {
            public final h08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h08 h08Var = this.b;
                switch (b) {
                    case 0:
                        h08Var.z0();
                        return;
                    case 1:
                        h08Var.Q0(2);
                        if (!(h08Var.z0 instanceof ppb)) {
                            h08Var.f2 = true;
                            h08Var.l0(true);
                            return;
                        }
                        return;
                    default:
                        if (h08Var.A0) {
                            h08Var.C0(null, true);
                            return;
                        } else {
                            h08Var.Q0(0);
                            return;
                        }
                }
            }
        });
        this.Y0.setTextColor(-1);
        this.Y0.setTextSize(1, 14.0f);
        this.Y0.setGravity(1);
        this.Y0.setTypeface(hl.o());
        this.Y0.setAlpha(0.6f);
        this.Y0.setSingleLine();
        this.M0.addView(this.Y0, rwe.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.Z0 = textView4;
        textView4.setText(xd6.M0(2131746994, null).toUpperCase());
        vsb.R(this.Z0, xrb.f0(xrb.v0(i, xm5Var), 7, -1), null, vsb.M(i), xm5Var);
        this.Z0.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        this.Z0.setTextColor(-1);
        this.Z0.setTextSize(1, 14.0f);
        this.Z0.setGravity(1);
        this.Z0.setTypeface(hl.o());
        this.Z0.setAlpha(0.6f);
        this.Z0.setSingleLine();
        this.Z0.setOnClickListener(new View.OnClickListener(this) {
            public final h08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h08 h08Var = this.b;
                switch (b) {
                    case 0:
                        h08Var.z0();
                        return;
                    case 1:
                        h08Var.Q0(2);
                        if (!(h08Var.z0 instanceof ppb)) {
                            h08Var.f2 = true;
                            h08Var.l0(true);
                            return;
                        }
                        return;
                    default:
                        if (h08Var.A0) {
                            h08Var.C0(null, true);
                            return;
                        } else {
                            h08Var.Q0(0);
                            return;
                        }
                }
            }
        });
        this.M0.addView(this.Z0, rwe.l(1.0f, 0, -2));
    }

    public static boolean u0(TLRPC.Document document) {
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

    @Override
    public final void A(t44 t44Var) {
        N0(false);
        L0(t44Var);
    }

    public final void A0(t44 t44Var) {
        this.t0.b(t44Var.getUUID(), new jz7(this, t44Var, (byte) 0));
    }

    public final void B0(t44 t44Var) {
        t44 t44Var2 = this.z0;
        if (t44Var == t44Var2 && t44Var2 != null) {
            t44Var2.l(t44Var2.o0, false);
            C0(null, true);
            if (t44Var instanceof ppb) {
                ValueAnimator valueAnimator = this.R0;
                if (valueAnimator != null && this.P0 != 0) {
                    valueAnimator.cancel();
                }
                Q0(0);
            }
        }
        this.H0.removeView(t44Var);
        c0();
        if (t44Var != null) {
            UUID uuid = t44Var.getUUID();
            zcc zccVar = this.t0;
            zccVar.b.remove(uuid);
            zccVar.c.remove(uuid);
            hl.d3(new y1c(zccVar, (byte) 10));
        }
        k08 k08Var = this.T0;
        yj3 yj3Var = this.U0;
        k08Var.setValueOverride(yj3Var);
        k08Var.setShowPreview(true);
        float f = yj3Var.get();
        fkb fkbVar = this.q1;
        fkbVar.c = f;
        D0(fkbVar, null, false);
        if (!this.h2 && (t44Var instanceof gt9)) {
            qfb qfbVar = ((ueb) this).u2;
            ffb ffbVar = qfbVar.Y0;
            if (ffbVar != null) {
                ffbVar.s(null, null, true);
            }
            ueb uebVar = qfbVar.w1;
            if (uebVar != null) {
                uebVar.n0();
            }
            gfb gfbVar = qfbVar.d1;
            if (gfbVar != null) {
                gfbVar.setHasRoundVideo(false);
            }
            zbb zbbVar = qfbVar.L1;
            if (zbbVar != null) {
                File file = zbbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    zbbVar = qfbVar.L1;
                    zbbVar.o0 = null;
                }
                if (zbbVar.p0 != null) {
                    try {
                        new File(qfbVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    qfbVar.L1.p0 = null;
                }
            }
        }
    }

    public final boolean C0(t44 t44Var, boolean z) {
        boolean z2;
        hwb hwbVar;
        hwb hwbVar2;
        w79 w79Var;
        int i;
        int i2;
        boolean z3 = t44Var instanceof ppb;
        int i3 = 0;
        if (z3 && ((i2 = this.P0) != -1 ? i2 != 2 : this.O0 != 2)) {
            ValueAnimator valueAnimator = this.R0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.r1) {
                H0(false);
            }
            Q0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            ppb ppbVar = (ppb) t44Var;
            int gravity = ppbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            qy7 qy7Var = this.b1;
            qy7Var.setAlignment(i);
            zy7 typeface = ppbVar.getTypeface();
            if (typeface != null) {
                qy7Var.setTypeface(typeface.a);
            }
            qy7Var.e(ppbVar.getType(), true);
            this.K0.invalidate();
        }
        t44 t44Var2 = this.z0;
        if (t44Var2 != null) {
            if (t44Var2 == t44Var) {
                if (!t44Var.f0) {
                    if (t44Var instanceof cg6) {
                        cg6 cg6Var = (cg6) t44Var;
                        cg6Var.setType((cg6Var.getType() + 1) % cg6Var.getTypesCount());
                        return true;
                    } else if (t44Var instanceof j1d) {
                        j1d j1dVar = (j1d) t44Var;
                        j1dVar.setType((j1dVar.getType() + 1) % j1dVar.getTypesCount());
                        return true;
                    } else if (t44Var instanceof y86) {
                        y86 y86Var = (y86) t44Var;
                        n86 n86Var = y86Var.s0;
                        if (n86Var.e()) {
                            if (n86Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            n86Var.setPreviewType(i3);
                            return true;
                        }
                        y86Var.setType(y86Var.getNextType());
                        return true;
                    } else if (!this.A0) {
                        if (t44Var instanceof ppb) {
                            this.C0 = true;
                            o0();
                            return true;
                        } else if (t44Var instanceof g79) {
                            g79 g79Var = (g79) t44Var;
                            if (this.S1 && this.Q1 == t44Var) {
                                g79Var.q(true);
                                return true;
                            }
                            g79 g79Var2 = this.Q1;
                            if (g79Var2 != null && g79Var2 != g79Var && (w79Var = this.P1) != null) {
                                w79Var.animate().alpha(0.0f).setListener(new tz7(w79Var, (byte) 0));
                                this.P1 = null;
                                this.S1 = false;
                                this.R1 = 0.0f;
                            }
                            if (this.P1 == null) {
                                w79 w79Var2 = new w79(2, this.v1, new pu0(new j63(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.P1 = w79Var2;
                                xl0 xl0Var = new xl0(this.U1, w79Var2, 0, false);
                                this.P1.setPadding(0, hl.M(22.0f), 0, hl.M(22.0f));
                                this.C1.addView(this.P1, rwe.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(fn2.o(-16777216, 120));
                                this.P1.setDelegate(new uz7(this, xl0Var, paint));
                                this.P1.m(null, null, true);
                            }
                            this.P1.setFragment(LaunchActivity.Q());
                            this.Q1 = g79Var;
                            N0(true);
                            return true;
                        } else {
                            L0(t44Var2);
                            return true;
                        }
                    } else if (t44Var2 instanceof ppb) {
                        hl.F3(((ppb) t44Var2).getFocusedView());
                        s0(false);
                    }
                }
                return true;
            }
            t44Var2.l(t44Var2.o0, false);
            t44 t44Var3 = this.z0;
            if (t44Var3 instanceof ppb) {
                ((ppb) t44Var3).r();
                if (!z3) {
                    this.A0 = false;
                    hl.u1(((ppb) this.z0).getFocusedView());
                    s0(false);
                }
            } else if ((t44Var3 instanceof gt9) && (hwbVar2 = ((ueb) this).u2.a1) != null) {
                hwbVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        t44 t44Var4 = this.z0;
        this.z0 = t44Var;
        if ((t44Var4 instanceof ppb) && TextUtils.isEmpty(((ppb) t44Var4).getText()) && !(t44Var4 instanceof nc1)) {
            B0(t44Var4);
        }
        t44 t44Var5 = this.z0;
        if (t44Var4 != t44Var5 && (t44Var5 instanceof gt9) && (hwbVar = ((ueb) this).u2.a1) != null) {
            hwbVar.l(true);
        }
        t44 t44Var6 = this.z0;
        yj3 yj3Var = this.U0;
        fkb fkbVar = this.q1;
        k08 k08Var = this.T0;
        if (t44Var6 != null) {
            qz7 qz7Var = this.G0;
            t44Var6.o0 = qz7Var;
            t44Var6.l(qz7Var, true);
            t44 t44Var7 = this.z0;
            if (t44Var7 instanceof ppb) {
                ppb ppbVar2 = (ppb) t44Var7;
                ppbVar2.getSwatch().c = fkbVar.c;
                ppbVar2.B0 = false;
                E0(ppbVar2.getSwatch());
                setTextWeightRange(ppbVar2);
                k08Var.setValueOverride(new o06(ppbVar2, (int) (this.x0.a / 9.0f), (byte) 1));
                k08Var.setShowPreview(false);
            } else {
                k08Var.setValueOverride(yj3Var);
                k08Var.setShowPreview(true);
                fkbVar.c = yj3Var.get();
                D0(fkbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.R0;
            if (valueAnimator2 != null && this.P0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.r1) {
                H0(false);
            }
            Q0(0);
            k08Var.setValueOverride(yj3Var);
            k08Var.setShowPreview(true);
            fkbVar.c = yj3Var.get();
            D0(fkbVar, null, false);
            z4 = z2;
        }
        T0();
        return z4;
    }

    @Override
    public final void D() {
        O0(true);
    }

    public final void D0(fkb fkbVar, Integer num, boolean z) {
        fkb fkbVar2 = this.q1;
        if (fkbVar2 != fkbVar) {
            fkbVar2.a = fkbVar.a;
            fkbVar2.b = fkbVar.b;
            fkbVar2.c = fkbVar.c;
            int i = this.v1;
            fa8.e(i).h(fkbVar.a, true);
            fa8.e(i).j(fkbVar.c);
        }
        int i2 = fkbVar.a;
        b08 b08Var = this.E0;
        b08Var.setColor(i2);
        b08Var.setBrushSize(fkbVar.c);
        int i3 = fkbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new q34(this, num, i3, (byte) 2));
            duration.start();
        } else {
            d08 d08Var = this.J0;
            if (d08Var != null) {
                d08Var.invalidate();
            }
        }
        t44 t44Var = this.z0;
        if (t44Var instanceof ppb) {
            if (!this.Z1) {
                ((ppb) t44Var).setSwatch(new fkb(fkbVar.b, fkbVar.c, fkbVar.a));
            }
        } else if (z) {
            if (t44Var instanceof cg6) {
                ((cg6) t44Var).setColor(fkbVar.a);
                ((cg6) this.z0).setType(3);
            } else if (t44Var instanceof j1d) {
                ((j1d) t44Var).setColor(fkbVar.a);
                ((j1d) this.z0).setType(3);
            } else if (t44Var instanceof y86) {
                ((y86) t44Var).setColor(fkbVar.a);
                ((y86) this.z0).setType(0);
            }
        }
    }

    public final void E0(fkb fkbVar) {
        D0(fkbVar, null, false);
    }

    public final void G0() {
        int i;
        lic licVar;
        float f;
        t44 t44Var;
        t44 t44Var2;
        yv3[] yv3VarArr;
        t44 t44Var3;
        ArrayList arrayList = this.G1;
        if (arrayList != null) {
            zbb zbbVar = this.F1;
            this.F1 = null;
            this.G1 = null;
            int size = arrayList.size();
            boolean z = false;
            nc1 nc1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.H0;
                if (i2 < size) {
                    lic licVar2 = (lic) arrayList.get(i2);
                    byte b = licVar2.a;
                    if (b == 11) {
                        if (nc1Var != null) {
                            nc1Var.u(licVar2.V, licVar2.W, licVar2.j, licVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            nc1 e0 = e0();
                            e0.setType(licVar2.b);
                            e0.setTypeface(licVar2.n);
                            e0.setBaseFontSize(licVar2.m);
                            F0(e0, licVar2.p);
                            fkb swatch = e0.getSwatch();
                            swatch.a = licVar2.l;
                            e0.setSwatch(swatch);
                            e0.u(licVar2.V, licVar2.W, licVar2.j, licVar2.X);
                            f = 1.0f;
                            i = i2;
                            nc1Var = e0;
                            t44Var3 = e0;
                            licVar = licVar2;
                            t44Var = t44Var3;
                        }
                    } else if (b == 0) {
                        zz7 k0 = k0(licVar2.C, licVar2.B);
                        if ((licVar2.b & 2) != 0) {
                            k0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = k0.getLayoutParams();
                        layoutParams.width = licVar2.q;
                        layoutParams.height = licVar2.r;
                        f = 1.0f;
                        i = i2;
                        t44Var3 = k0;
                        licVar = licVar2;
                        t44Var = t44Var3;
                    } else {
                        if (b == 1) {
                            ppb l0 = l0(z);
                            l0.setType(licVar2.b);
                            l0.setTypeface(licVar2.n);
                            l0.setBaseFontSize(licVar2.m);
                            SpannableString spannableString = new SpannableString(licVar2.j);
                            ArrayList arrayList2 = licVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                kic kicVar = (kic) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                hm hmVar = new hm(kicVar.document_id, 1.0f, l0.getFontMetricsInt());
                                int i4 = kicVar.offset;
                                spannableString.setSpan(hmVar, i4, kicVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = bw3.m(spannableString, l0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (yv3VarArr = (yv3[]) ((Spanned) m).getSpans(0, m.length(), yv3.class)) != null) {
                                for (yv3 yv3Var : yv3VarArr) {
                                    yv3Var.b = 0.85f;
                                }
                            }
                            l0.setText(m);
                            F0(l0, licVar2.p);
                            fkb swatch2 = l0.getSwatch();
                            swatch2.a = licVar2.l;
                            l0.setSwatch(swatch2);
                            t44Var2 = l0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                cd8 h0 = h0(licVar2.j, false);
                                h0.J0 = licVar2.u;
                                h0.D0 = false;
                                if ((licVar2.b & 2) != 0) {
                                    h0.r(false);
                                }
                                if ((licVar2.b & 16) != 0) {
                                    h0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = h0.getLayoutParams();
                                layoutParams2.width = licVar2.q;
                                layoutParams2.height = licVar2.r;
                                t44Var2 = h0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = zbbVar.v;
                                boolean z2 = zbbVar.K;
                                this.f2 = true;
                                f = 1.0f;
                                licVar = licVar2;
                                t44 yz7Var = new yz7(this, getContext(), b0(), arrayList5, this.U1, z2, this.V1);
                                yz7Var.setDelegate(this);
                                r15.addView(yz7Var);
                                c0();
                                if (licVar.q > 0 && licVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = yz7Var.getLayoutParams();
                                    layoutParams3.width = licVar.q;
                                    layoutParams3.height = licVar.r;
                                }
                                t44Var = yz7Var;
                            } else {
                                licVar = licVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    cg6 g0 = g0(licVar.O, licVar.N);
                                    int i5 = licVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(licVar.b);
                                    t44Var = g0;
                                } else {
                                    if (b == 8) {
                                        g1d g1dVar = licVar.P;
                                        if (g1dVar != null) {
                                            j1d m0 = m0(g1dVar);
                                            int i6 = licVar.l;
                                            if (i6 != 0) {
                                                m0.setColor(i6);
                                            }
                                            m0.setType(licVar.b);
                                            t44Var = m0;
                                        }
                                    } else if (b == 7) {
                                        y86 f0 = f0(licVar.a0);
                                        n86 n86Var = f0.s0;
                                        int i7 = licVar.l;
                                        if (i7 != 0) {
                                            f0.setColor(i7);
                                        }
                                        boolean e = n86Var.e();
                                        int i8 = n86Var.h;
                                        int i9 = n86Var.f;
                                        if (e) {
                                            n86Var.setPreviewType(licVar.b);
                                        }
                                        byte b2 = licVar.b;
                                        if (b2 == -1) {
                                            f0.setType(3);
                                            n86Var.d();
                                            licVar.q = ((int) Math.ceil(n86Var.b0)) + i9 + i9;
                                            licVar.r = ((int) Math.ceil(n86Var.c0)) + i8 + i8;
                                            PointF position = f0.getPosition();
                                            position.y = (this.I1 * 0.3f) + position.y;
                                            f0.setPosition(position);
                                        } else {
                                            f0.setType(b2);
                                            t44Var = f0;
                                        }
                                    } else if (b == 4) {
                                        g79 i0 = i0(false);
                                        i0.s(k89.d(licVar.N.reaction), false);
                                        if (licVar.N.flipped) {
                                            i0.r(false);
                                        }
                                        t44Var = i0;
                                        if (licVar.N.dark) {
                                            i0.q(false);
                                            t44Var = i0;
                                        }
                                    } else if (b == 5 && zbbVar.o0 != null) {
                                        gt9 j0 = j0(zbbVar.p0, false);
                                        qfb qfbVar = ((ueb) this).u2;
                                        ffb ffbVar = qfbVar.Y0;
                                        if (ffbVar != null) {
                                            ffbVar.x = j0;
                                            jjc jjcVar = ffbVar.y;
                                            if (jjcVar != null) {
                                                jjcVar.z0(j0.w0);
                                            }
                                        }
                                        gfb gfbVar = qfbVar.d1;
                                        if (gfbVar != null) {
                                            gfbVar.setHasRoundVideo(true);
                                        }
                                        t44Var = j0;
                                        if ((licVar.b & 2) != 0) {
                                            boolean z3 = !j0.t0;
                                            j0.t0 = z3;
                                            j0.u0.f(z3, true);
                                            j0.invalidate();
                                            t44Var = j0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        licVar = licVar2;
                        f = 1.0f;
                        t44Var = t44Var2;
                    }
                    t44Var.setX((licVar.c * this.H1) - (((f - licVar.v) * licVar.q) / 2.0f));
                    t44Var.setY((licVar.d * this.I1) - (((f - licVar.v) * licVar.r) / 2.0f));
                    t44Var.setPosition(new PointF((licVar.q / 2.0f) + t44Var.getX(), (licVar.r / 2.0f) + t44Var.getY()));
                    t44Var.setScale(licVar.v);
                    t44Var.setRotation((float) (((-licVar.e) / 3.141592653589793d) * 180.0d));
                    i2 = i + 1;
                    z = false;
                } else {
                    r15.setVisibility(z ? 1 : 0);
                    return;
                }
            }
        }
    }

    public final void H0(final boolean z) {
        float f;
        boolean z2;
        if (this.r1 != z) {
            this.r1 = z;
            pta ptaVar = this.s1;
            if (ptaVar != null) {
                ptaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            pta ptaVar2 = new pta(new yl4(f));
            this.s1 = ptaVar2;
            qta qtaVar = new qta();
            if (!z) {
                f2 = 0.0f;
            }
            qtaVar.i = f2;
            qtaVar.b(1250.0f);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            if (!this.E1.c() && this.n2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.J0.getTranslationY();
            final float alpha = this.r0.getAlpha();
            final ViewGroup barView = getBarView();
            this.s1.b(new et3() {
                @Override
                public final void a(pta ptaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    h08 h08Var = h08.this;
                    d08 d08Var = h08Var.J0;
                    float f6 = f3 / 1000.0f;
                    h08Var.t1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(h08Var.t1, 0.25f) * hl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(h08Var.t1, 0.25f) / 0.25f));
                    rz7 rz7Var = h08Var.m1;
                    float f9 = h08Var.t1;
                    boolean z3 = z;
                    rz7Var.E1(z3, f9);
                    ly7 ly7Var = h08Var.r0;
                    ly7Var.setProgress(h08Var.t1);
                    gy7 gy7Var = h08Var.q0;
                    gy7Var.setProgress(h08Var.t1);
                    h08Var.M0.setTranslationY(hl.M(32.0f) * h08Var.t1);
                    AnimatorSet animatorSet = h08Var.D1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = h08Var.t1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        ly7Var.setAlpha(hl.S1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        gy7Var.setAlpha(hl.S1(f11, f7, f10));
                        float M = hl.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        d08Var.setTranslationY(translationY - (M * i));
                    }
                    d08Var.invalidate();
                    if (viewGroup == h08Var.b1) {
                        h08Var.K0.invalidate();
                    }
                }
            });
            this.s1.a(new fz7(this, z, (byte) 0));
            this.s1.h();
            if (z) {
                rz7 rz7Var = this.m1;
                rz7Var.setVisibility(0);
                rz7Var.setSelectedColorIndex(fa8.e(this.v1).d());
            }
        }
    }

    public final void I0(int i) {
        boolean z;
        qy7 qy7Var = this.b1;
        sz7 sz7Var = this.E1;
        if (i == 1) {
            a34 a34Var = this.j2;
            if (a34Var != null && a34Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            a34 a34Var2 = this.j2;
            pfb pfbVar = this.C1;
            if (a34Var2 != null && a34Var2.d1 != wec.t0) {
                pfbVar.removeView(a34Var2);
                a34Var2 = null;
                this.j2 = null;
            }
            if (a34Var2 == null) {
                a34 a34Var3 = new a34(null, true, false, false, getContext(), false, null, null, true, this.w1, false, false);
                this.j2 = a34Var3;
                a34Var3.x2 = false;
                a34Var3.V0 = true;
                a34Var3.setVisibility(8);
                if (hl.P1()) {
                    this.j2.setForseMultiwindowLayout(true);
                }
                this.j2.setDelegate(new a08(this));
                pfbVar.addView(this.j2);
            }
            this.j2.setVisibility(0);
            this.k2 = true;
            a34 a34Var4 = this.j2;
            if (this.p2 <= 0) {
                if (hl.P1()) {
                    this.p2 = hl.M(150.0f);
                } else {
                    this.p2 = ef7.d1().getInt("kbd_height", hl.M(200.0f));
                }
            }
            int i2 = this.q2;
            if (i2 <= 0) {
                if (hl.P1()) {
                    i2 = hl.M(150.0f);
                    this.q2 = i2;
                } else {
                    i2 = ef7.d1().getInt("kbd_height_land3", hl.M(200.0f));
                    this.q2 = i2;
                }
            }
            Point point = hl.q;
            if (point.x <= point.y) {
                i2 = this.p2;
            }
            int paddingUnderContainer = pfbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a34Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            a34Var4.setLayoutParams(layoutParams);
            if (!hl.E && !hl.P1()) {
                t44 t44Var = this.z0;
                if (t44Var instanceof ppb) {
                    hl.u1(((ppb) t44Var).getEditText());
                }
            }
            this.n2 = paddingUnderContainer;
            sz7Var.a();
            requestLayout();
            lz1 emojiButton = qy7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(jz1.d, true);
            }
            if (!z) {
                if (this.l2) {
                    this.o2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n2, 0.0f);
                    ofFloat.addUpdateListener(new cz7(this, (byte) 1));
                    ofFloat.addListener(new vz7(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                }
            }
        } else {
            lz1 emojiButton2 = qy7Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(jz1.e, true);
            }
            a34 a34Var5 = this.j2;
            if (a34Var5 != null) {
                this.k2 = false;
                if (hl.D || hl.E) {
                    a34Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n2 = 0;
                sz7Var.a();
            }
            requestLayout();
        }
        R0();
    }

    public final void J0(y86 y86Var) {
        ocb ocbVar = new ocb(getContext(), this.w1, this.W1, new c55(this, y86Var, (byte) 18));
        if (y86Var != null) {
            m86 m86Var = y86Var.w0;
            ocbVar.X1 = true;
            nu3 nu3Var = ocbVar.U1;
            nu3 nu3Var2 = ocbVar.T1;
            if (m86Var != null) {
                ocbVar.b2 = m86Var.d;
                ocbVar.c2 = false;
                nu3Var2.setText(m86Var.c);
                nu3Var.setText(m86Var.b);
                ocbVar.h2 = !TextUtils.isEmpty(m86Var.b);
                ocbVar.i2 = m86Var.f;
                ocbVar.j2 = m86Var.e;
            } else {
                nu3Var2.setText("");
                nu3Var.setText("");
                ocbVar.i2 = true;
                ocbVar.j2 = false;
            }
            String M0 = xd6.M0(2131744287, null);
            d51 d51Var = ocbVar.W1;
            d51Var.i(M0, false, true);
            t74 t74Var = ocbVar.S1;
            if (t74Var != null) {
                t74Var.O(false);
            }
            d51Var.setEnabled(ocbVar.b1(nu3Var2.getText().toString()));
            ocbVar.X1 = false;
        }
        ocbVar.setOnDismissListener(new pz7(this, (byte) 1));
        ocbVar.show();
        y0(true);
    }

    @Override
    public final void K(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > hl.M(50.0f) && this.l2 && !hl.E && !hl.P1()) {
            if (z) {
                this.q2 = i;
                ef7.d1().edit().putInt("kbd_height_land3", this.q2).commit();
            } else {
                this.p2 = i;
                ef7.d1().edit().putInt("kbd_height", this.p2).commit();
            }
        }
        boolean z4 = this.k2;
        sz7 sz7Var = this.E1;
        if (z4) {
            if (z) {
                i2 = this.q2;
            } else {
                i2 = this.p2;
            }
            int paddingUnderContainer = this.C1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = hl.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.j2.setLayoutParams(layoutParams);
                this.n2 = layoutParams.height;
                sz7Var.a();
                requestLayout();
            }
        }
        if (this.r2 == i && this.s2 == z) {
            return;
        }
        this.r2 = i;
        this.s2 = z;
        boolean z5 = this.l2;
        t44 t44Var = this.z0;
        if (t44Var instanceof ppb) {
            if (((ppb) t44Var).getEditText().isFocused() && sz7Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
        } else {
            this.l2 = false;
            z2 = false;
        }
        if (z2 && this.k2) {
            I0(0);
        }
        if (this.n2 != 0 && !(z3 = this.l2) && z3 != z5 && !this.k2) {
            this.n2 = 0;
            sz7Var.a();
            requestLayout();
        }
        T0();
        if (z5 && !this.l2 && this.n2 > 0 && this.o2) {
            this.o2 = false;
        }
        R0();
    }

    public final void K0(cg6 cg6Var, ggc ggcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        s12 s12Var = new s12(getContext(), new xz7(this, ggcVar), false, true, false, this.w1);
        s12Var.W3 = new hof((byte) 22);
        p02 p02Var = s12Var.u3;
        if (cg6Var != null && (messageMedia = cg6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            s12Var.x4 = new double[]{geoPoint.lat, geoPoint._long};
            s12Var.I1 = true;
            p02Var.setVisibility(8);
        } else if (this.K1) {
            s12Var.v4 = this.M1;
            s12Var.w4 = this.L1;
            s12Var.I1 = true;
            p02Var.setVisibility(8);
        } else {
            s12Var.I1 = true;
            p02Var.setVisibility(8);
        }
        s12Var.setOnDismissListener(new pz7(this, (byte) 0));
        s12Var.a1();
        s12Var.show();
    }

    public final void L0(t44 t44Var) {
        if (t44Var instanceof k67) {
            m8 m8Var = this.x1;
            if (m8Var != null && m8Var.isShowing()) {
                this.x1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.i2;
        t44Var.getLocationInWindow(iArr);
        float scaleX = t44Var.getScaleX() * t44Var.getWidth();
        c08 c08Var = this.H0;
        float scaleX2 = c08Var.getScaleX() * scaleX;
        float scaleY = t44Var.getScaleY();
        float scaleY2 = c08Var.getScaleY() * scaleY * t44Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        M0(new jz7(this, t44Var, (byte) 1), this, 51, i, i2 - hl.M(32.0f), true);
    }

    public final void M0(Runnable runnable, h08 h08Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.x1;
        if (m8Var != null && m8Var.isShowing()) {
            this.x1.d(true);
            return;
        }
        if (this.y1 == null) {
            this.z1 = new Rect();
            g08 g08Var = new g08(this, getContext());
            this.y1 = g08Var;
            g08Var.setAnimationEnabled(true);
            this.y1.setOnTouchListener(new a7(this, (byte) 12));
            this.y1.setDispatchKeyEventListener(new lz7(this));
            this.y1.setShownFromBottom(true);
        }
        g08 g08Var2 = this.y1;
        g08Var2.a0 = z;
        g08Var2.d();
        runnable.run();
        if (this.x1 == null) {
            m8 m8Var2 = new m8(this.y1, -2, -2);
            this.x1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(2131755191);
            this.x1.setOutsideTouchable(true);
            this.x1.setClippingEnabled(true);
            this.x1.setInputMethodMode(2);
            this.x1.setSoftInputMode(0);
            this.x1.getContentView().setFocusableInTouchMode(true);
            this.x1.setOnDismissListener(new x6(this, (byte) 6));
        }
        this.y1.measure(View.MeasureSpec.makeMeasureSpec(hl.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(10000.0f), Integer.MIN_VALUE));
        this.x1.setFocusable(true);
        int measuredWidth = i2 - (this.y1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.y1.getMeasuredHeight();
        this.x1.showAtLocation(h08Var, i, measuredWidth, measuredHeight);
        m8.i(this.y1);
        Drawable mutate = getContext().getResources().getDrawable(2131232585).mutate();
        g08 g08Var3 = this.y1;
        if (z) {
            g08Var3.setBackgroundDrawable(new wl0(new xl0(this.U1, g08Var3, 5, false), measuredWidth, measuredHeight, mutate, hl.O(8.3f)));
            return;
        }
        g08Var3.setBackgroundDrawable(mutate);
        this.y1.setBackgroundColor(-14145495);
    }

    public final void N0(boolean z) {
        if (this.S1 != z) {
            if (z || this.P1 != null) {
                this.S1 = z;
                float f = 0.0f;
                if (z) {
                    this.P1.k();
                    this.P1.setVisibility(0);
                    this.P1.setSelectedReaction(this.Q1.getCurrentReaction());
                    this.P1.getParent().bringChildToFront(this.P1);
                    this.T1 = true;
                    this.C1.invalidate();
                    float f2 = this.R1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.P1.setTransitionProgress(this.R1);
                    ofFloat.addUpdateListener(new cz7(this, (byte) 2));
                    ofFloat.addListener(new jg4((byte) 17, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(v43.g);
                    ofFloat.start();
                    return;
                }
                this.Q1 = null;
                if (this.P1.getReactionsWindow() != null) {
                    this.P1.getReactionsWindow().e();
                }
                this.P1.animate().alpha(0.0f).setDuration(150L).setListener(new vz7(this, (byte) 0)).start();
            }
        }
    }

    public final void O0(boolean z) {
        float f;
        if (this.k1 != z) {
            this.k1 = z;
            pta ptaVar = this.l1;
            if (ptaVar != null) {
                ptaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            pta ptaVar2 = new pta(new yl4(f));
            this.l1 = ptaVar2;
            qta qtaVar = new qta();
            if (!z) {
                f2 = 0.0f;
            }
            qtaVar.i = f2;
            qtaVar.b(1250.0f);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            if (z) {
                bz7 bz7Var = this.c1;
                bz7Var.setAlpha(0.0f);
                bz7Var.setVisibility(0);
            }
            this.l1.b(new h10(this, (byte) 9));
            this.l1.a(new fz7(this, z, (byte) 1));
            this.l1.h();
        }
    }

    public final PointF P0(t44 t44Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        mq6 mq6Var = this.v0;
        if (mq6Var != null) {
            f3 = 200.0f / mq6Var.c;
        }
        float f4 = 0.2f;
        if (t44Var != null) {
            PointF position = t44Var.getPosition();
            float min = Math.min(t44Var.getHeight(), t44Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (mq6Var != null) {
            f5 = 100.0f / mq6Var.c;
        }
        PointF b0 = b0();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                c08 c08Var = this.H0;
                if (i2 >= c08Var.getChildCount()) {
                    break;
                }
                View childAt = c08Var.getChildAt(i2);
                if ((childAt instanceof t44) && !(childAt instanceof k67)) {
                    PointF position2 = ((t44) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - b0.y, 2.0d) + Math.pow(position2.x - b0.x, 2.0d))) < f2) {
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
            b0 = new PointF(b0.x + f3, b0.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return b0;
    }

    @Override
    public final int Q() {
        return this.E1.l - this.C1.getBottomPadding2();
    }

    public final void Q0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.O0 != i && this.P0 != i) {
            ValueAnimator valueAnimator = this.R0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.O0;
            ViewGroup viewGroup3 = this.b1;
            ViewGroup viewGroup4 = this.a1;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.P0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.v1;
            fa8 e = fa8.e(i3);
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
            int c = fa8.e(i3).c();
            fkb fkbVar = this.q1;
            fkbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.Z1 = z2;
            D0(fkbVar, null, false);
            this.Z1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.R0 = duration;
            duration.setInterpolator(v43.f);
            this.R0.addUpdateListener(new nk(this, viewGroup, viewGroup2, (byte) 3));
            this.R0.addListener(new gq1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.R0.start();
        }
    }

    public final void R0() {
        boolean z;
        sz7 sz7Var = this.E1;
        qy7 qy7Var = this.b1;
        if (qy7Var != null) {
            if (sz7Var.c()) {
                qy7Var.a(2131231519);
            } else if (this.k2) {
                qy7Var.a(2131231511);
            } else {
                qy7Var.a(2131232050);
            }
        }
        if (!sz7Var.c() && !this.k2) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        hl.P3(1.0f, this.e1, z2, false);
        hl.P3(1.0f, this.d1, z2, false);
        hl.P3(1.0f, this.g1, z, false);
        hl.P3(1.0f, this.f1, z, false);
    }

    public final void S0() {
        float f;
        t44 t44Var;
        ObjectAnimator objectAnimator = this.Y1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.E0.getParent();
        if (view == null) {
            return;
        }
        sz7 sz7Var = this.E1;
        if (((sz7Var.c() && !sz7Var.d) || this.n2 > 0) && (t44Var = this.z0) != null) {
            f = view.getScaleY() * (-(t44Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.Y1 = ofFloat;
        ofFloat.setDuration(350L);
        this.Y1.setInterpolator(v43.h);
        this.Y1.start();
    }

    public final void T0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h08.T0():void");
    }

    @Override
    public final void a() {
        H0(true);
    }

    public final void a0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new co7(this, view, (byte) 18)).start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G8));
        hashSet.add(Integer.valueOf(xrb.h5));
        hashSet.add(Integer.valueOf(xrb.j5));
        hashSet.add(Integer.valueOf(xrb.r5));
        hashSet.add(Integer.valueOf(xrb.zf));
        hashSet.add(Integer.valueOf(xrb.Cf));
        hashSet.add(Integer.valueOf(xrb.Ff));
        hashSet.add(Integer.valueOf(xrb.Jf));
        hashSet.add(Integer.valueOf(xrb.Ef));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.Di));
        hashSet.add(Integer.valueOf(xrb.wi));
        hashSet.add(Integer.valueOf(xrb.vi));
        hashSet.add(Integer.valueOf(xrb.xi));
        hashSet.add(Integer.valueOf(xrb.yi));
        hashSet.add(Integer.valueOf(xrb.Bf));
        hashSet.add(Integer.valueOf(xrb.Af));
        hashSet.add(Integer.valueOf(xrb.a7));
    }

    @Override
    public final void b() {
        setTextType((this.B0 + 1) % 4);
    }

    public final PointF b0() {
        c08 c08Var = this.H0;
        int measuredWidth = c08Var.getMeasuredWidth();
        int measuredHeight = c08Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.H1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.I1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    @Override
    public final void c(int i) {
        t44 t44Var = this.z0;
        if (t44Var instanceof ppb) {
            F0((ppb) t44Var, i);
            fa8 e = fa8.e(this.v1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0() {
        hm[] hmVarArr;
        boolean z = this.M1;
        c08 c08Var = this.H0;
        boolean z2 = true;
        if (!z && !this.O1) {
            int i = 0;
            loop0: while (true) {
                if (i < c08Var.getChildCount()) {
                    View childAt = c08Var.getChildAt(i);
                    boolean z3 = childAt instanceof ppb;
                    int i2 = this.v1;
                    if (z3) {
                        CharSequence text = ((ppb) childAt).getText();
                        if (text instanceof Spanned) {
                            for (hm hmVar : (hm[]) ((Spanned) text).getSpans(0, text.length(), hm.class)) {
                                TLRPC.Document document = hmVar.document;
                                if (document == null) {
                                    document = wl.e(i2, hmVar.getDocumentId());
                                }
                                if (document != null) {
                                    wl.g(i2).e(document);
                                }
                                zc4.H(i2);
                                if (zbb.u(document, zc4.K(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof r7b) {
                        TLRPC.Document sticker = ((r7b) childAt).getSticker();
                        zc4.H(i2);
                        if (zbb.u(sticker, zc4.K(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof gt9) {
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
        for (int i3 = 0; i3 < c08Var.getChildCount(); i3++) {
            View childAt2 = c08Var.getChildAt(i3);
            if (childAt2 instanceof t44) {
                ((t44) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView d0(int i, String str) {
        TextView textView = new TextView(getContext());
        vsb.X(textView, xrb.E8, this.w1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hl.o());
        textView.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.g2) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mq6 mq6Var;
        int i = 0;
        if ((view == this.E0 || view == this.F0 || view == this.H0 || view == this.G0) && (mq6Var = this.v0) != null) {
            canvas.save();
            if (!this.D0) {
                i = hl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = mq6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * mq6Var.e)) / mq6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * mq6Var.f)) / mq6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - hl.M(48.0f))) - scaleY) / 2.0f) + hl.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final nc1 e0() {
        jqa paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        nc1 nc1Var = new nc1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new fkb(1.0f, this.q1.c, -1));
        float f = paintingSize.a / 9.0f;
        kz7 kz7Var = new kz7(this, (byte) 2);
        nc1Var.y0 = (int) (0.5f * f);
        nc1Var.z0 = (int) (f * 2.0f);
        nc1Var.A0 = kz7Var;
        nc1Var.B0 = true;
        nc1Var.setStickyX(2);
        nc1Var.setDelegate(this);
        nc1Var.setMaxWidth(this.H1 - hl.M(32.0f));
        nc1Var.setTypeface(fa8.e(this.v1).j);
        nc1Var.setType(3);
        ic1 ic1Var = this.a2;
        if (ic1Var != null) {
            ic1Var.b(nc1Var);
        } else {
            final bj4 bj4Var = this.c2;
            Objects.requireNonNull(bj4Var);
            nc1Var.setPositionProvider(new fp6(bj4Var, (byte) 26));
            nc1Var.setOnEditing(new ngc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            bj4Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            bj4Var.K(((Long) obj).longValue());
                            return;
                    }
                }
            });
            nc1Var.setOnSeek(new ngc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            bj4Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            bj4Var.K(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.H0.addView(nc1Var, rwe.c(-2.0f, -2));
        F0(nc1Var, 1);
        c0();
        mq6 mq6Var = this.v0;
        if (mq6Var != null) {
            nc1Var.j(1.0f / mq6Var.c);
            nc1Var.f(-(mq6Var.k + mq6Var.d));
        }
        return nc1Var;
    }

    public final y86 f0(m86 m86Var) {
        int measuredWidth;
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        c08 c08Var = this.H0;
        if (c08Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.H1;
        } else {
            measuredWidth = c08Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - hl.M(58.0f);
        y86 y86Var = new y86(getContext(), P0, this.v1, m86Var, f / 360.0f, M);
        if (P0.x == c08Var.getMeasuredWidth() / 2.0f) {
            y86Var.setStickyX(2);
        }
        if (P0.y == c08Var.getMeasuredHeight() / 2.0f) {
            y86Var.setStickyY(2);
        }
        fkb fkbVar = this.q1;
        if (fkbVar != null && (i = fkbVar.a) != -47814) {
            y86Var.setColor(i);
        }
        y86Var.setDelegate(this);
        y86Var.setMaxWidth(M);
        c08Var.addView(y86Var, rwe.c(-2.0f, -2));
        c0();
        mq6 mq6Var = this.v0;
        if (mq6Var != null) {
            y86Var.j(1.0f / mq6Var.c);
            y86Var.f(-(mq6Var.k + mq6Var.d));
        }
        return y86Var;
    }

    public final cg6 g0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        c08 c08Var = this.H0;
        if (c08Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.H1;
        } else {
            measuredWidth = c08Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - hl.M(58.0f);
        cg6 cg6Var = new cg6(getContext(), P0, this.v1, messageMedia, mediaArea, f / 240.0f, M);
        if (P0.x == c08Var.getMeasuredWidth() / 2.0f) {
            cg6Var.setStickyX(2);
        }
        if (P0.y == c08Var.getMeasuredHeight() / 2.0f) {
            cg6Var.setStickyY(2);
        }
        fkb fkbVar = this.q1;
        if (fkbVar != null && (i = fkbVar.a) != -47814) {
            cg6Var.setColor(i);
        }
        cg6Var.setDelegate(this);
        cg6Var.setMaxWidth(M);
        c08Var.addView(cg6Var, rwe.c(-2.0f, -2));
        c0();
        mq6 mq6Var = this.v0;
        if (mq6Var != null) {
            cg6Var.j(1.0f / mq6Var.c);
            cg6Var.f(-(mq6Var.k + mq6Var.d));
        }
        return cg6Var;
    }

    public int getAdditionalBottom() {
        return hl.M(24.0f);
    }

    public int getAdditionalTop() {
        return hl.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.E0.c(true, false);
    }

    public View getBottomLayout() {
        return this.J0;
    }

    public View getCancelView() {
        return this.q0;
    }

    public float getCropRotation() {
        mq6 mq6Var = this.v0;
        if (mq6Var != null) {
            return mq6Var.d + mq6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.r0;
    }

    public View getEntitiesView() {
        return this.H0;
    }

    public long getLcm() {
        return this.W0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        hm[] hmVarArr;
        c08 c08Var = this.H0;
        int childCount = c08Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = c08Var.getChildAt(i);
            if (childAt instanceof r7b) {
                TLRPC.Document sticker = ((r7b) childAt).getSticker();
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
            } else if (childAt instanceof ppb) {
                CharSequence text = ((ppb) childAt).getText();
                if ((text instanceof Spanned) && (hmVarArr = (hm[]) ((Spanned) text).getSpans(0, text.length(), hm.class)) != null) {
                    for (hm hmVar : hmVarArr) {
                        if (hmVar != null) {
                            TLRPC.Document document = hmVar.document;
                            if (document == null) {
                                document = wl.e(this.v1, hmVar.getDocumentId());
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
        return Arrays.asList(this.E0, this.F0, this.H0, this.G0);
    }

    public View getRenderInputView() {
        return this.F0;
    }

    public ee9 getRenderView() {
        return this.E0;
    }

    public t44 getSelectedEntity() {
        return this.z0;
    }

    public View getSelectionEntitiesView() {
        return this.G0;
    }

    public View getTextDimView() {
        return this.N0;
    }

    public View getTopLayout() {
        return this.I0;
    }

    public View getWeightChooserView() {
        return this.T0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.g2) {
            return false;
        }
        if (this.z0 != null) {
            C0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.E0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final cd8 h0(String str, boolean z) {
        float f;
        jqa jqaVar;
        this.f2 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ed4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        c08 c08Var = this.H0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.H1, c08Var.getMeasuredWidth()) * 0.5d);
            jqaVar = new jqa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.I1, c08Var.getMeasuredHeight()) * 0.5d);
            jqaVar = new jqa(f * floor2, floor2);
        }
        jqa jqaVar2 = jqaVar;
        Pair O0 = hl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = jqaVar2.a;
            jqaVar2.a = jqaVar2.b;
            jqaVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        cd8 cd8Var = new cd8(context, b0, jqaVar2, str, intValue);
        cd8Var.setDelegate(this);
        c08Var.addView(cd8Var);
        c0();
        return cd8Var;
    }

    @Override
    public final boolean i(t44 t44Var) {
        return C0(t44Var, true);
    }

    public final g79 i0(boolean z) {
        String str;
        jqa jqaVar = new jqa(hl.M(106.0f), hl.M(106.0f));
        PointF b0 = b0();
        c08 c08Var = this.H0;
        if (c08Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < c08Var.getChildCount(); i++) {
                    View childAt = c08Var.getChildAt(i);
                    if (vxe.a(b0.x, b0.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < hl.M(6.0f)) {
                        break;
                    }
                }
                b0.x = (c08Var.getMeasuredWidth() * 0.05f) + b0.x;
                b0.y = (c08Var.getMeasuredHeight() * 0.05f) + b0.y;
                b0.x = Utilities.i(b0.x, c08Var.getMeasuredWidth(), 0.0f);
                b0.y = Utilities.i(b0.y, c08Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? t44Var = new t44(getContext(), b0);
        t44Var.t0 = new xdb(t44Var);
        t44Var.u0 = new xdb(t44Var);
        t44Var.v0 = new d79(t44Var);
        t44Var.w0 = new d79(t44Var);
        mm mmVar = new mm((View) t44Var);
        t44Var.y0 = mmVar;
        mm mmVar2 = new mm((View) t44Var);
        t44Var.z0 = mmVar2;
        t44Var.B0 = 1.0f;
        t44Var.s0 = jqaVar;
        mmVar2.e(true, 1.0f);
        mmVar.e(true, 1.0f);
        ArrayList arrayList = qu6.d0(wec.t0).h;
        d79 d79Var = t44Var.v0;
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
        k89 b = k89.b(str);
        t44Var.x0 = b;
        d79Var.e(b);
        t44Var.k();
        t44Var.setDelegate(this);
        c08Var.addView(t44Var);
        c0();
        if (z) {
            A0(t44Var);
            C0(t44Var, true);
        }
        return t44Var;
    }

    public final gt9 j0(String str, boolean z) {
        float f;
        this.f2 = true;
        this.h2 = true;
        n0();
        c08 c08Var = this.H0;
        int measuredWidth = c08Var.getMeasuredWidth();
        c08Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.H1;
        }
        float floor = (float) Math.floor(0.43f * f);
        jqa jqaVar = new jqa(floor, floor);
        gt9 gt9Var = new gt9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - hl.M(16.0f), (jqaVar.b / 2.0f) + hl.M(72.0f)), jqaVar, str);
        gt9Var.setDelegate(this);
        c08Var.addView(gt9Var);
        c0();
        if (z) {
            A0(gt9Var);
            post(new mz7(this, gt9Var, (byte) 0));
        }
        this.h2 = false;
        return gt9Var;
    }

    public final zz7 k0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        mq6 mq6Var = this.v0;
        if (mq6Var != null) {
            f = -(mq6Var.k + mq6Var.d);
            f2 = 0.75f / mq6Var.c;
        } else {
            f = 0.0f;
        }
        a16 a16Var = new a16(b0(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? r7bVar = new r7b(context, a16Var.a, a16Var.c, a16Var.b, new jqa(floor, floor), document, obj);
        boolean B4 = a77.B4(document);
        ImageReceiver imageReceiver = r7bVar.z0;
        if (B4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        r7bVar.setDelegate(this);
        this.H0.addView(r7bVar);
        c0();
        return r7bVar;
    }

    public final ppb l0(boolean z) {
        jqa paintingSize = getPaintingSize();
        PointF P0 = P0(null);
        ppb ppbVar = new ppb(getContext(), P0, (int) (paintingSize.a / 9.0f), "", this.q1, this.B0);
        float f = paintingSize.a / 9.0f;
        kz7 kz7Var = new kz7(this, (byte) 0);
        ppbVar.y0 = (int) (0.5f * f);
        ppbVar.z0 = (int) (f * 2.0f);
        ppbVar.A0 = kz7Var;
        float f2 = P0.x;
        c08 c08Var = this.H0;
        if (f2 == c08Var.getMeasuredWidth() / 2.0f) {
            ppbVar.setStickyX(2);
        }
        if (P0.y == c08Var.getMeasuredHeight() / 2.0f) {
            ppbVar.setStickyY(2);
        }
        ppbVar.setDelegate(this);
        ppbVar.setMaxWidth(this.H1 - hl.M(32.0f));
        int i = this.v1;
        ppbVar.setTypeface(fa8.e(i).j);
        ppbVar.setType(fa8.e(i).h);
        c08Var.addView(ppbVar, rwe.c(-2.0f, -2));
        c0();
        mq6 mq6Var = this.v0;
        if (mq6Var != null) {
            ppbVar.j(1.0f / mq6Var.c);
            ppbVar.f(-(mq6Var.k + mq6Var.d));
        }
        if (z) {
            A0(ppbVar);
            ppbVar.q();
            C0(ppbVar, false);
            ppbVar.getFocusedView().requestFocus();
            hl.F3(ppbVar.getFocusedView());
            this.A0 = true;
            int i2 = fa8.e(i).g;
            qy7 qy7Var = this.b1;
            qy7Var.d(i2, true);
            qy7Var.setOutlineType(fa8.e(i).h);
        }
        return ppbVar;
    }

    public final j1d m0(g1d g1dVar) {
        int measuredWidth;
        int i;
        this.f2 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        c08 c08Var = this.H0;
        if (c08Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.H1;
        } else {
            measuredWidth = c08Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - hl.M(58.0f);
        j1d j1dVar = new j1d(getContext(), P0, this.v1, g1dVar, f / 240.0f, M);
        if (P0.x == c08Var.getMeasuredWidth() / 2.0f) {
            j1dVar.setStickyX(2);
        }
        if (P0.y == c08Var.getMeasuredHeight() / 2.0f) {
            j1dVar.setStickyY(2);
        }
        fkb fkbVar = this.q1;
        if (fkbVar != null && (i = fkbVar.a) != -47814) {
            j1dVar.setColor(i);
        }
        j1dVar.setDelegate(this);
        j1dVar.setMaxWidth(M);
        c08Var.addView(j1dVar, rwe.c(-2.0f, -2));
        c0();
        mq6 mq6Var = this.v0;
        if (mq6Var != null) {
            j1dVar.j(1.0f / mq6Var.c);
            j1dVar.f(-(mq6Var.k + mq6Var.d));
        }
        return j1dVar;
    }

    public final void n0() {
        int i = 0;
        while (true) {
            c08 c08Var = this.H0;
            if (i < c08Var.getChildCount()) {
                View childAt = c08Var.getChildAt(i);
                if (childAt instanceof gt9) {
                    if (this.z0 == childAt) {
                        C0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(v43.h).withEndAction(new mz7(this, (gt9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean o() {
        return !(this.z0 instanceof k67);
    }

    public abstract void o0();

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        ic1 ic1Var = this.a2;
        if (ic1Var != null) {
            ic1Var.f(null);
            jc1 jc1Var = ic1Var.c;
            if (jc1Var != null) {
                jc1Var.e();
                ic1Var.c = null;
            }
            ic1Var.a.j(false);
        }
        this.c2.j(false);
        w79 w79Var = this.P1;
        if (w79Var != null) {
            hl.C2(w79Var);
            this.P1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dc1 dc1Var;
        this.w0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = hl.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.s0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.x0.a;
        t44 t44Var = this.z0;
        if (t44Var != null) {
            t44Var.m();
        }
        measureChild(this.J0, i, i2);
        measureChild(this.T0, i, i2);
        measureChild(this.L0, i, i2);
        ic1 ic1Var = this.a2;
        if (ic1Var != null && (dc1Var = ic1Var.e) != null) {
            dc1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.K0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.n2 - this.C1.getPaddingUnderContainer(), Q()), 1073741824));
        FrameLayout frameLayout = this.I0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), hl.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.w0 = false;
        if (hl.M(20.0f) >= 0 && !this.k2 && !this.m2) {
            this.w0 = true;
            t0();
            this.w0 = false;
        }
        if (hl.M(20.0f) >= 0) {
            return;
        }
        t0();
    }

    @Override
    public final boolean p() {
        return !this.A0;
    }

    public final k67 p0() {
        int i = 0;
        while (true) {
            c08 c08Var = this.H0;
            if (i < c08Var.getChildCount()) {
                View childAt = c08Var.getChildAt(i);
                if (childAt instanceof k67) {
                    return (k67) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap q0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.zbb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h08.q0(java.util.ArrayList, boolean, boolean, boolean, boolean, zbb):android.graphics.Bitmap");
    }

    public final boolean r0() {
        if (!this.t0.a() && !this.f2) {
            return false;
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.w0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(w01 w01Var) {
        boolean z = w01Var instanceof q01;
        k08 k08Var = this.T0;
        if (!z && !(w01Var instanceof s01)) {
            k08Var.b(0.05f, 1.0f);
        } else {
            k08Var.b(0.4f, 1.75f);
        }
        k08Var.setDrawCenter(!(w01Var instanceof v01));
        b08 b08Var = this.E0;
        if (b08Var.getCurrentBrush() instanceof v01) {
            this.S0 = true;
        }
        b08Var.setBrush(w01Var);
        fkb fkbVar = this.q1;
        int i = fkbVar.a;
        fkbVar.a = fa8.e(this.v1).c();
        fkbVar.c = this.U0.get();
        D0(fkbVar, Integer.valueOf(i), false);
        this.F0.invalidate();
    }

    public final void s0(boolean z) {
        if (this.k2) {
            I0(0);
        }
        if (z) {
            a34 a34Var = this.j2;
            if (a34Var != null && a34Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.j2.getMeasuredHeight());
                ofFloat.addUpdateListener(new cz7(this, (byte) 0));
                this.m2 = true;
                ofFloat.addListener(new vz7(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
                return;
            }
            t0();
        }
    }

    public void setBlurManager(tl0 tl0Var) {
        this.U1 = tl0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.g2 != z) {
            this.g2 = z;
            if (z) {
                C0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            c08 c08Var = this.H0;
            if (i < c08Var.getChildCount()) {
                View childAt = c08Var.getChildAt(i);
                if (childAt instanceof r7b) {
                    ImageReceiver imageReceiver = ((r7b) childAt).z0;
                    p59 y = imageReceiver.y();
                    imageReceiver.m();
                    if (y != null) {
                        y.I(Math.round(((((float) j) % ((float) y.m())) / ((float) y.m())) * y.e[0]), true, false);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.O1) {
            this.O1 = z;
            c0();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.B1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.A1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.l2 && !this.k2) {
            this.f2 = true;
            l0(true);
            return;
        }
        if (this.k2) {
            t44 t44Var = this.z0;
            if (t44Var instanceof ppb) {
                this.E1.e = true;
                hl.F3(((ppb) t44Var).getEditText());
            }
        }
        I0(!this.k2 ? 1 : 0);
    }

    public final void t0() {
        a34 a34Var;
        if (!this.k2 && (a34Var = this.j2) != null && a34Var.getVisibility() != 8) {
            this.j2.setVisibility(8);
        }
        int i = this.n2;
        this.n2 = 0;
        if (i != 0) {
            this.E1.a();
        }
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.E0.getParent();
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

    @Override
    public final void updateColors() {
        this.u1.setColor(-15132391);
    }

    @Override
    public final int[] v(t44 t44Var) {
        int[] iArr = this.i2;
        iArr[0] = (int) t44Var.getPosition().x;
        iArr[1] = (int) t44Var.getPosition().y;
        return iArr;
    }

    public final void v0(fa8 fa8Var, Integer num) {
        fa8Var.h(num.intValue(), true);
        fa8Var.g();
        setNewColor(num.intValue());
        this.m1.setSelectedColorIndex(fa8Var.d());
        this.J1 = null;
    }

    @Override
    public final fa8 w() {
        return fa8.e(this.v1);
    }

    public final void w0(Integer num) {
        setNewColor(num.intValue());
        H0(false);
    }

    public final boolean x0() {
        if (this.S1) {
            if (this.P1.getReactionsWindow() != null && !this.P1.getReactionsWindow().r) {
                this.P1.b();
                return true;
            }
            N0(false);
            return true;
        } else if (this.r1) {
            H0(false);
            return true;
        } else if (this.k2) {
            s0(true);
            return true;
        } else if (!this.A0) {
            return false;
        } else {
            if (this.C0) {
                this.C0 = false;
                this.E1.b(true);
                return false;
            }
            C0(null, true);
            return true;
        }
    }

    public abstract void y0(boolean z);

    @Override
    public final void z() {
        M0(new kz7(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0() {
        int i = this.O0;
        Q0(1);
        postDelayed(new zi6(this, (byte) 13), 350L);
        wz7 wz7Var = new wz7(this, getContext(), this.w1, i);
        this.e2 = wz7Var;
        pfb pfbVar = this.C1;
        Objects.requireNonNull(pfbVar);
        wz7Var.w1 = new iv4(pfbVar, (byte) 27);
        boolean[] zArr = {true};
        wz7Var.setOnDismissListener(new k06(this, zArr, i, (byte) 1));
        wz7Var.y1 = new lz7(this);
        wz7Var.K0(new r(this, zArr, wz7Var, (byte) 2));
        wz7Var.show();
        y0(true);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
