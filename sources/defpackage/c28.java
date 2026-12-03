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
public abstract class c28 extends qsa implements n08, i64, j08, osa, khb {
    public boolean A0;
    public final qo5 A1;
    public gsa B0;
    public m8 B1;
    public boolean C0;
    public b28 C1;
    public k64 D0;
    public Rect D1;
    public boolean E0;
    public Runnable E1;
    public int F0;
    public Runnable F1;
    public boolean G0;
    public final nhb G1;
    public final boolean H0;
    public AnimatorSet H1;
    public final w18 I0;
    public final n18 I1;
    public final tb J0;
    public wdb J1;
    public final l18 K0;
    public ArrayList K1;
    public final x18 L0;
    public int L1;
    public final FrameLayout M0;
    public int M1;
    public final y18 N0;
    public ko2 N1;
    public final l18 O0;
    public final boolean O1;
    public final FrameLayout P0;
    public final File P1;
    public f7 Q0;
    public final boolean Q1;
    public final View R0;
    public final boolean R1;
    public int S0;
    public boolean S1;
    public int T0;
    public s99 T1;
    public float U0;
    public c99 U1;
    public ValueAnimator V0;
    public float V1;
    public boolean W0;
    public boolean W1;
    public final f28 X0;
    public boolean X1;
    public final gj4 Y0;
    public rm0 Y1;
    public final int Z0;
    public final m10 Z1;
    public BigInteger a1;
    public final dhb a2;
    public TextView b1;
    public boolean b2;
    public TextView c1;
    public ObjectAnimator c2;
    public TextView d1;
    public boolean d2;
    public final o08 e1;
    public final gd1 e2;
    public final l08 f1;
    public final wdb f2;
    public final w08 g1;
    public final do4 g2;
    public final ImageView h1;
    public final float[] h2;
    public final TextView i1;
    public r18 i2;
    public final TextView j1;
    public boolean j2;
    public final TextView k1;
    public boolean k2;
    public final Paint l1;
    public boolean l2;
    public final Paint m1;
    public final int[] m2;
    public float n1;
    public s44 n2;
    public boolean o1;
    public boolean o2;
    public nva p1;
    public boolean p2;
    public final m18 q1;
    public boolean q2;
    public final Paint r1;
    public int r2;
    public final Paint s1;
    public boolean s2;
    public final Paint t1;
    public int t2;
    public final b08 u0;
    public final emb u1;
    public int u2;
    public final g08 v0;
    public boolean v1;
    public int v2;
    public final Bitmap w0;
    public nva w1;
    public boolean w2;
    public final bfc x0;
    public float x1;
    public final wq3 y0;
    public final Paint y1;
    public final es6 z0;
    public final int z1;

    public c28(Context context, boolean z, File file, boolean z2, boolean z3, nhb nhbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, wdb wdbVar, int i3, int i4, es6 es6Var, rm0 rm0Var, x73 x73Var, m10 m10Var, dhb dhbVar) {
        super(context, activity);
        wq3 wq3Var;
        rm0 rm0Var2;
        int i5;
        this.S0 = 0;
        this.T0 = -1;
        final sgb sgbVar = (sgb) this;
        gj4 gj4Var = new gj4(sgbVar, (byte) 21);
        this.Y0 = gj4Var;
        Paint paint = new Paint(1);
        this.l1 = paint;
        Paint paint2 = new Paint(1);
        this.m1 = paint2;
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.t1 = paint3;
        emb embVar = new emb(1.0f, 0.016773745f, -1);
        this.u1 = embVar;
        this.y1 = new Paint(1);
        do4 do4Var = new do4(sgbVar, (byte) 22);
        this.g2 = do4Var;
        this.h2 = new float[2];
        this.k2 = false;
        this.m2 = new int[2];
        new a97(sgbVar, (byte) 5);
        setDelegate(this);
        this.Y1 = rm0Var;
        this.Z1 = m10Var;
        this.O1 = z;
        this.P1 = file;
        this.Q1 = z2;
        this.R1 = z3;
        this.G1 = nhbVar;
        this.L1 = i3;
        this.M1 = i4;
        this.a2 = dhbVar;
        this.z1 = i;
        if (z2 && !z3 && wdbVar != null && wdbVar.L != null && !wdbVar.v()) {
            this.f2 = wdbVar;
            File file2 = wdbVar.L;
            gd1 gd1Var = (file2 != null && file2.exists() && DictationAsr.F(i)) ? new gd1(file2, do4Var) : null;
            this.e2 = gd1Var;
            if (gd1Var != null) {
                gd1Var.d = new b18(sgbVar, (byte) 0);
            }
        }
        qo5 qo5Var = new qo5(x73Var);
        this.A1 = qo5Var;
        this.z0 = es6Var;
        this.H0 = context instanceof BubbleActivity;
        ac8 e = ac8.e(i);
        e.i(0, true);
        embVar.a = e.c();
        embVar.c = e.i;
        wq3 wq3Var2 = new wq3("Paint", true);
        this.y0 = wq3Var2;
        this.w0 = bitmap;
        this.Z0 = i2;
        bfc bfcVar = new bfc();
        this.x0 = bfcVar;
        bfcVar.a = new bq6(sgbVar, (byte) 25);
        View view = new View(context);
        this.R0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        m28 m28Var = new m28(getPaintingSize(), null, i2, rm0Var);
        if (wdbVar == null || !wdbVar.u) {
            wq3Var = wq3Var2;
            rm0Var2 = rm0Var;
        } else {
            wq3Var = wq3Var2;
            rm0Var2 = null;
        }
        w18 w18Var = new w18(sgbVar, context, m28Var, bitmap, bitmap2, rm0Var2);
        this.I0 = w18Var;
        w18Var.setDelegate(new ap3(sgbVar, (byte) 20));
        w18Var.setUndoStore(bfcVar);
        w18Var.setQueue(wq3Var);
        w18Var.setVisibility(4);
        tb tbVar = new tb((byte) 24, context, sgbVar);
        this.J0 = tbVar;
        tbVar.setVisibility(4);
        x18 x18Var = new x18(sgbVar, context, new oz3(sgbVar, (byte) 24));
        this.L0 = x18Var;
        this.J1 = wdbVar;
        this.K1 = arrayList;
        if (this.L1 > 0 && this.M1 > 0) {
            I0();
        }
        x18Var.setVisibility(4);
        this.K0 = new l18(sgbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M0 = frameLayout;
        frameLayout.setPadding(pl.M(4.0f), pl.M(12.0f), pl.M(4.0f), pl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, sye.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.h1 = imageView;
        imageView.setImageResource(2131232551);
        imageView.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
        imageView.setBackground(wtb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sgb sgbVar2 = sgbVar;
                switch (b) {
                    case 0:
                        if (sgbVar2.v1) {
                            sgbVar2.J0(false);
                            return;
                        } else if (sgbVar2.o2) {
                            sgbVar2.u0(true);
                            return;
                        } else if (sgbVar2.E0) {
                            sgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = sgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        w18 w18Var2 = sgbVar2.I0;
                        if (w18Var2 != null && (w18Var2.getCurrentBrush() instanceof t11)) {
                            w18Var2.b();
                            sgbVar2.e1.setSelectedIndex(1);
                            sgbVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        sgbVar2.x0.c();
                        return;
                    case 2:
                        w18 w18Var3 = sgbVar2.I0;
                        bfc bfcVar2 = sgbVar2.x0;
                        if (bfcVar2.a()) {
                            if (w18Var3 != null && (w18Var3.getCurrentBrush() instanceof t11)) {
                                w18Var3.b();
                                sgbVar2.e1.setSelectedIndex(1);
                                sgbVar2.s((u11) u11.a.get(0));
                            }
                            if (w18Var3 != null) {
                                w18Var3.a();
                            }
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            sgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        k64 k64Var = sgbVar2.D0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (sgbVar2.o2) {
                            sgbVar2.u0(false);
                        }
                        sgbVar2.D0(sgbVar2.D0);
                        sgbVar2.E0(null, true);
                        return;
                    default:
                        sgbVar2.E0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, sye.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(wtb.f0(822083583, 7, -1));
        linearLayout.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(qf6.M0(2131746981, null));
        linearLayout.addView(en4.k(context, 2131232552), sye.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, sye.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new w10((byte) 12));
        frameLayout.addView(linearLayout, sye.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        textView2.setBackground(wtb.f0(822083583, 7, -1));
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        textView2.setText(qf6.M0(2131746993, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sgb sgbVar2 = sgbVar;
                switch (b) {
                    case 0:
                        if (sgbVar2.v1) {
                            sgbVar2.J0(false);
                            return;
                        } else if (sgbVar2.o2) {
                            sgbVar2.u0(true);
                            return;
                        } else if (sgbVar2.E0) {
                            sgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = sgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        w18 w18Var2 = sgbVar2.I0;
                        if (w18Var2 != null && (w18Var2.getCurrentBrush() instanceof t11)) {
                            w18Var2.b();
                            sgbVar2.e1.setSelectedIndex(1);
                            sgbVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        sgbVar2.x0.c();
                        return;
                    case 2:
                        w18 w18Var3 = sgbVar2.I0;
                        bfc bfcVar2 = sgbVar2.x0;
                        if (bfcVar2.a()) {
                            if (w18Var3 != null && (w18Var3.getCurrentBrush() instanceof t11)) {
                                w18Var3.b();
                                sgbVar2.e1.setSelectedIndex(1);
                                sgbVar2.s((u11) u11.a.get(0));
                            }
                            if (w18Var3 != null) {
                                w18Var3.a();
                            }
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            sgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        k64 k64Var = sgbVar2.D0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (sgbVar2.o2) {
                            sgbVar2.u0(false);
                        }
                        sgbVar2.D0(sgbVar2.D0);
                        sgbVar2.E0(null, true);
                        return;
                    default:
                        sgbVar2.E0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = op8.l(frameLayout, textView2, sye.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.j1 = l;
        l.setBackground(wtb.f0(822083583, 7, -1));
        l.setText(qf6.M0(2131752058, null));
        l.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(pl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sgb sgbVar2 = sgbVar;
                switch (b) {
                    case 0:
                        if (sgbVar2.v1) {
                            sgbVar2.J0(false);
                            return;
                        } else if (sgbVar2.o2) {
                            sgbVar2.u0(true);
                            return;
                        } else if (sgbVar2.E0) {
                            sgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = sgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        w18 w18Var2 = sgbVar2.I0;
                        if (w18Var2 != null && (w18Var2.getCurrentBrush() instanceof t11)) {
                            w18Var2.b();
                            sgbVar2.e1.setSelectedIndex(1);
                            sgbVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        sgbVar2.x0.c();
                        return;
                    case 2:
                        w18 w18Var3 = sgbVar2.I0;
                        bfc bfcVar2 = sgbVar2.x0;
                        if (bfcVar2.a()) {
                            if (w18Var3 != null && (w18Var3.getCurrentBrush() instanceof t11)) {
                                w18Var3.b();
                                sgbVar2.e1.setSelectedIndex(1);
                                sgbVar2.s((u11) u11.a.get(0));
                            }
                            if (w18Var3 != null) {
                                w18Var3.a();
                            }
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            sgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        k64 k64Var = sgbVar2.D0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (sgbVar2.o2) {
                            sgbVar2.u0(false);
                        }
                        sgbVar2.D0(sgbVar2.D0);
                        sgbVar2.E0(null, true);
                        return;
                    default:
                        sgbVar2.E0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = op8.l(frameLayout, l, sye.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.k1 = l2;
        l2.setBackground(wtb.f0(822083583, 7, -1));
        l2.setText(qf6.M0(2131751311, null));
        l2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(pl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sgb sgbVar2 = sgbVar;
                switch (b) {
                    case 0:
                        if (sgbVar2.v1) {
                            sgbVar2.J0(false);
                            return;
                        } else if (sgbVar2.o2) {
                            sgbVar2.u0(true);
                            return;
                        } else if (sgbVar2.E0) {
                            sgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = sgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        w18 w18Var2 = sgbVar2.I0;
                        if (w18Var2 != null && (w18Var2.getCurrentBrush() instanceof t11)) {
                            w18Var2.b();
                            sgbVar2.e1.setSelectedIndex(1);
                            sgbVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        sgbVar2.x0.c();
                        return;
                    case 2:
                        w18 w18Var3 = sgbVar2.I0;
                        bfc bfcVar2 = sgbVar2.x0;
                        if (bfcVar2.a()) {
                            if (w18Var3 != null && (w18Var3.getCurrentBrush() instanceof t11)) {
                                w18Var3.b();
                                sgbVar2.e1.setSelectedIndex(1);
                                sgbVar2.s((u11) u11.a.get(0));
                            }
                            if (w18Var3 != null) {
                                w18Var3.a();
                            }
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            sgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        k64 k64Var = sgbVar2.D0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (sgbVar2.o2) {
                            sgbVar2.u0(false);
                        }
                        sgbVar2.D0(sgbVar2.D0);
                        sgbVar2.E0(null, true);
                        return;
                    default:
                        sgbVar2.E0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, sye.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        y18 y18Var = new y18(sgbVar, context, e);
        this.N0 = y18Var;
        y18Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), 0);
        y18Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(y18Var, sye.e(-1, 104, 80));
        o08 o08Var = new o08(context, (wdbVar == null || wdbVar.v() || wdbVar.u || rm0Var == null) ? false : true);
        this.e1 = o08Var;
        o08Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        o08Var.setDelegate(this);
        o08Var.setSelectedIndex(1);
        y18Var.addView(o08Var, sye.c(48.0f, -1));
        l08 l08Var = new l08(context);
        this.f1 = l08Var;
        l08Var.setPadding(pl.M(16.0f), 0, pl.M(8.0f), 0);
        l08Var.setVisibility(8);
        l08Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                sgb sgbVar2 = sgbVar;
                switch (b) {
                    case 0:
                        emb embVar2 = sgbVar2.u1;
                        sgbVar2.G0(embVar2);
                        ac8.e(i6).j(embVar2.c);
                        return;
                    default:
                        sgbVar2.f1.setTypeface(ac8.e(i6).j);
                        return;
                }
            }
        });
        l08Var.setAlignment(ac8.e(i).g);
        y18Var.addView(l08Var, sye.c(48.0f, -1));
        l18 l18Var = new l18(sgbVar, context, (byte) 0);
        this.O0 = l18Var;
        addView(l18Var, sye.c(-1.0f, -1));
        w08 w08Var = new w08(context);
        this.g1 = w08Var;
        w08Var.setVisibility(8);
        w08Var.setOnItemClickListener(new vj4(sgbVar, (byte) 15));
        l08Var.setTypefaceListView(w08Var);
        l18Var.addView(w08Var, sye.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(wtb.v0(wtb.G8, qo5Var));
        m18 m18Var = new m18(sgbVar, context);
        this.q1 = m18Var;
        m18Var.setVisibility(8);
        m18Var.setColorPalette(ac8.e(i));
        m18Var.setColorListener(new tw(sgbVar, (byte) 11));
        y18Var.addView(m18Var, sye.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        b08 b08Var = new b08(context);
        this.u0 = b08Var;
        b08Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        b08Var.setBackground(wtb.f0(1090519039, 1, -1));
        y18Var.addView(b08Var, sye.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        b08Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sgb sgbVar2 = sgbVar;
                switch (b) {
                    case 0:
                        if (sgbVar2.v1) {
                            sgbVar2.J0(false);
                            return;
                        } else if (sgbVar2.o2) {
                            sgbVar2.u0(true);
                            return;
                        } else if (sgbVar2.E0) {
                            sgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = sgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        w18 w18Var2 = sgbVar2.I0;
                        if (w18Var2 != null && (w18Var2.getCurrentBrush() instanceof t11)) {
                            w18Var2.b();
                            sgbVar2.e1.setSelectedIndex(1);
                            sgbVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        sgbVar2.x0.c();
                        return;
                    case 2:
                        w18 w18Var3 = sgbVar2.I0;
                        bfc bfcVar2 = sgbVar2.x0;
                        if (bfcVar2.a()) {
                            if (w18Var3 != null && (w18Var3.getCurrentBrush() instanceof t11)) {
                                w18Var3.b();
                                sgbVar2.e1.setSelectedIndex(1);
                                sgbVar2.s((u11) u11.a.get(0));
                            }
                            if (w18Var3 != null) {
                                w18Var3.a();
                            }
                            bfcVar2.c.clear();
                            bfcVar2.b.clear();
                            pl.e3(new byb(bfcVar2, (byte) 13));
                            sgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        k64 k64Var = sgbVar2.D0;
                        if (k64Var instanceof qrb) {
                            pl.v1(((qrb) k64Var).getFocusedView());
                        }
                        if (sgbVar2.o2) {
                            sgbVar2.u0(false);
                        }
                        sgbVar2.D0(sgbVar2.D0);
                        sgbVar2.E0(null, true);
                        return;
                    default:
                        sgbVar2.E0(null, true);
                        return;
                }
            }
        });
        g08 g08Var = new g08(context);
        this.v0 = g08Var;
        g08Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        g08Var.setBackground(wtb.f0(1090519039, 1, -1));
        g08Var.setOnClickListener(new vz4(sgbVar, context, e, (byte) 12));
        y18Var.addView(g08Var, sye.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        f28 f28Var = new f28(context);
        this.X0 = f28Var;
        f28Var.setColorSwatch(embVar);
        f28Var.setRenderView(w18Var);
        f28Var.setValueOverride(gj4Var);
        embVar.c = gj4Var.get();
        f28Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                sgb sgbVar2 = sgbVar;
                switch (b) {
                    case 0:
                        emb embVar2 = sgbVar2.u1;
                        sgbVar2.G0(embVar2);
                        ac8.e(i6).j(embVar2.c);
                        return;
                    default:
                        sgbVar2.f1.setTypeface(ac8.e(i6).j);
                        return;
                }
            }
        });
        addView(f28Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P0 = frameLayout2;
        addView(frameLayout2, sye.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pl.M(2.0f));
        F0(embVar, null, false);
        s((u11) u11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = pl.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), pl.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.I1 = new n18(sgbVar, nhbVar, new v65(sgbVar, nhbVar, (byte) 16));
        dz3.y1 = i5;
    }

    public static void H0(qrb qrbVar, int i) {
        int i2;
        qrbVar.setAlign(i);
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
        qrbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = qf6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        qrbVar.getEditText().setTextAlignment(i3);
    }

    public ViewGroup getBarView() {
        if (this.S0 == 2) {
            return this.f1;
        }
        return this.e1;
    }

    private int getFrameRotation() {
        int i = this.Z0;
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

    private gsa getPaintingSize() {
        gsa gsaVar = this.B0;
        if (gsaVar != null) {
            return gsaVar;
        }
        gsa gsaVar2 = new gsa(1080.0f, 1920.0f);
        this.B0 = gsaVar2;
        return gsaVar2;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            x18 x18Var = this.L0;
            if (i < x18Var.getChildCount()) {
                View childAt = x18Var.getChildAt(i);
                if (childAt instanceof q9b) {
                    ImageReceiver imageReceiver = ((q9b) childAt).z0;
                    l79 y = imageReceiver.y();
                    tm m = imageReceiver.m();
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
        emb embVar = this.u1;
        int i2 = embVar.a;
        embVar.a = i;
        F0(embVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new pn(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.F0 = i;
        k64 k64Var = this.D0;
        if (k64Var instanceof qrb) {
            ((qrb) k64Var).setType(i);
        }
        ac8 e = ac8.e(this.z1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.f1.e(i, true);
    }

    public void setTextWeightRange(k64 k64Var) {
        boolean z = k64Var instanceof ld1;
        f28 f28Var = this.X0;
        if (z) {
            f28Var.b(0.3f, 1.1f);
        } else {
            f28Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.Q0 = f7Var;
        f7Var.setClipToPadding(false);
        this.Q0.setOrientation(0);
        this.N0.addView(this.Q0, sye.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b1 = textView;
        textView.setText(qf6.M0(2131746991, null).toUpperCase());
        TextView textView2 = this.b1;
        int i = wtb.i6;
        qo5 qo5Var = this.A1;
        uub.R(textView2, wtb.f0(wtb.v0(i, qo5Var), 7, -1), null, uub.M(i), qo5Var);
        this.b1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.b1.setTextColor(-1);
        this.b1.setTextSize(1, 14.0f);
        this.b1.setGravity(1);
        this.b1.setTypeface(pl.o());
        this.b1.setSingleLine();
        this.b1.setOnClickListener(new View.OnClickListener(this) {
            public final c28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c28 c28Var = this.b;
                switch (b) {
                    case 0:
                        c28Var.B0();
                        return;
                    case 1:
                        c28Var.S0(2);
                        if (!(c28Var.D0 instanceof qrb)) {
                            c28Var.j2 = true;
                            c28Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (c28Var.E0) {
                            c28Var.E0(null, true);
                            return;
                        } else {
                            c28Var.S0(0);
                            return;
                        }
                }
            }
        });
        this.Q0.addView(this.b1, sye.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.c1 = textView3;
        textView3.setText(qf6.M0(2131746990, null).toUpperCase());
        uub.R(this.c1, wtb.f0(wtb.v0(i, qo5Var), 7, -1), null, uub.M(i), qo5Var);
        this.c1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.c1.setOnClickListener(new View.OnClickListener(this) {
            public final c28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c28 c28Var = this.b;
                switch (b) {
                    case 0:
                        c28Var.B0();
                        return;
                    case 1:
                        c28Var.S0(2);
                        if (!(c28Var.D0 instanceof qrb)) {
                            c28Var.j2 = true;
                            c28Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (c28Var.E0) {
                            c28Var.E0(null, true);
                            return;
                        } else {
                            c28Var.S0(0);
                            return;
                        }
                }
            }
        });
        this.c1.setTextColor(-1);
        this.c1.setTextSize(1, 14.0f);
        this.c1.setGravity(1);
        this.c1.setTypeface(pl.o());
        this.c1.setAlpha(0.6f);
        this.c1.setSingleLine();
        this.Q0.addView(this.c1, sye.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.d1 = textView4;
        textView4.setText(qf6.M0(2131746989, null).toUpperCase());
        uub.R(this.d1, wtb.f0(wtb.v0(i, qo5Var), 7, -1), null, uub.M(i), qo5Var);
        this.d1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.d1.setTextColor(-1);
        this.d1.setTextSize(1, 14.0f);
        this.d1.setGravity(1);
        this.d1.setTypeface(pl.o());
        this.d1.setAlpha(0.6f);
        this.d1.setSingleLine();
        this.d1.setOnClickListener(new View.OnClickListener(this) {
            public final c28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c28 c28Var = this.b;
                switch (b) {
                    case 0:
                        c28Var.B0();
                        return;
                    case 1:
                        c28Var.S0(2);
                        if (!(c28Var.D0 instanceof qrb)) {
                            c28Var.j2 = true;
                            c28Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (c28Var.E0) {
                            c28Var.E0(null, true);
                            return;
                        } else {
                            c28Var.S0(0);
                            return;
                        }
                }
            }
        });
        this.Q0.addView(this.d1, sye.l(1.0f, 0, -2));
    }

    public static boolean w0(TLRPC.Document document) {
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
    public final void A(k64 k64Var) {
        P0(false);
        N0(k64Var);
    }

    public abstract void A0(boolean z);

    public final void B0() {
        int i = this.S0;
        S0(1);
        postDelayed(new sk6(this, (byte) 13), 350L);
        r18 r18Var = new r18(this, getContext(), this.A1, i);
        this.i2 = r18Var;
        nhb nhbVar = this.G1;
        Objects.requireNonNull(nhbVar);
        r18Var.s1 = new ax4(nhbVar, (byte) 27);
        boolean[] zArr = {true};
        r18Var.setOnDismissListener(new d26(this, zArr, i, (byte) 1));
        r18Var.u1 = new g18(this);
        r18Var.E0(new r(this, zArr, r18Var, (byte) 2));
        r18Var.show();
        A0(true);
    }

    public final void C0(k64 k64Var) {
        this.x0.b(k64Var.getUUID(), new e18(this, k64Var, (byte) 0));
    }

    @Override
    public final void D() {
        Q0(true);
    }

    public final void D0(k64 k64Var) {
        k64 k64Var2 = this.D0;
        if (k64Var == k64Var2 && k64Var2 != null) {
            k64Var2.l(k64Var2.o0, false);
            E0(null, true);
            if (k64Var instanceof qrb) {
                ValueAnimator valueAnimator = this.V0;
                if (valueAnimator != null && this.T0 != 0) {
                    valueAnimator.cancel();
                }
                S0(0);
            }
        }
        this.L0.removeView(k64Var);
        e0();
        if (k64Var != null) {
            UUID uuid = k64Var.getUUID();
            bfc bfcVar = this.x0;
            bfcVar.b.remove(uuid);
            bfcVar.c.remove(uuid);
            pl.e3(new byb(bfcVar, (byte) 13));
        }
        f28 f28Var = this.X0;
        gj4 gj4Var = this.Y0;
        f28Var.setValueOverride(gj4Var);
        f28Var.setShowPreview(true);
        float f = gj4Var.get();
        emb embVar = this.u1;
        embVar.c = f;
        F0(embVar, null, false);
        if (!this.l2 && (k64Var instanceof zu9)) {
            ohb ohbVar = ((sgb) this).y2;
            dhb dhbVar = ohbVar.Y0;
            if (dhbVar != null) {
                dhbVar.s(null, null, true);
            }
            sgb sgbVar = ohbVar.w1;
            if (sgbVar != null) {
                sgbVar.p0();
            }
            ehb ehbVar = ohbVar.d1;
            if (ehbVar != null) {
                ehbVar.setHasRoundVideo(false);
            }
            wdb wdbVar = ohbVar.L1;
            if (wdbVar != null) {
                File file = wdbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    wdbVar = ohbVar.L1;
                    wdbVar.o0 = null;
                }
                if (wdbVar.p0 != null) {
                    try {
                        new File(ohbVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    ohbVar.L1.p0 = null;
                }
            }
        }
    }

    public final boolean E0(k64 k64Var, boolean z) {
        boolean z2;
        hyb hybVar;
        hyb hybVar2;
        s99 s99Var;
        int i;
        int i2;
        boolean z3 = k64Var instanceof qrb;
        int i3 = 0;
        if (z3 && ((i2 = this.T0) != -1 ? i2 != 2 : this.S0 != 2)) {
            ValueAnimator valueAnimator = this.V0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.v1) {
                J0(false);
            }
            S0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            qrb qrbVar = (qrb) k64Var;
            int gravity = qrbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            l08 l08Var = this.f1;
            l08Var.setAlignment(i);
            u08 typeface = qrbVar.getTypeface();
            if (typeface != null) {
                l08Var.setTypeface(typeface.a);
            }
            l08Var.e(qrbVar.getType(), true);
            this.O0.invalidate();
        }
        k64 k64Var2 = this.D0;
        if (k64Var2 != null) {
            if (k64Var2 == k64Var) {
                if (!k64Var.f0) {
                    if (k64Var instanceof vh6) {
                        vh6 vh6Var = (vh6) k64Var;
                        vh6Var.setType((vh6Var.getType() + 1) % vh6Var.getTypesCount());
                        return true;
                    } else if (k64Var instanceof m3d) {
                        m3d m3dVar = (m3d) k64Var;
                        m3dVar.setType((m3dVar.getType() + 1) % m3dVar.getTypesCount());
                        return true;
                    } else if (k64Var instanceof ra6) {
                        ra6 ra6Var = (ra6) k64Var;
                        ga6 ga6Var = ra6Var.s0;
                        if (ga6Var.e()) {
                            if (ga6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            ga6Var.setPreviewType(i3);
                            return true;
                        }
                        ra6Var.setType(ra6Var.getNextType());
                        return true;
                    } else if (!this.E0) {
                        if (k64Var instanceof qrb) {
                            this.G0 = true;
                            q0();
                            return true;
                        } else if (k64Var instanceof c99) {
                            c99 c99Var = (c99) k64Var;
                            if (this.W1 && this.U1 == k64Var) {
                                c99Var.q(true);
                                return true;
                            }
                            c99 c99Var2 = this.U1;
                            if (c99Var2 != null && c99Var2 != c99Var && (s99Var = this.T1) != null) {
                                s99Var.animate().alpha(0.0f).setListener(new o18(s99Var, (byte) 0));
                                this.T1 = null;
                                this.W1 = false;
                                this.V1 = 0.0f;
                            }
                            if (this.T1 == null) {
                                s99 s99Var2 = new s99(2, this.z1, new ov0(new x73(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.T1 = s99Var2;
                                vm0 vm0Var = new vm0(this.Y1, s99Var2, 0, false);
                                this.T1.setPadding(0, pl.M(22.0f), 0, pl.M(22.0f));
                                this.G1.addView(this.T1, sye.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(mo2.o(-16777216, 120));
                                this.T1.setDelegate(new p18(this, vm0Var, paint));
                                this.T1.m(null, null, true);
                            }
                            this.T1.setFragment(LaunchActivity.Q());
                            this.U1 = c99Var;
                            P0(true);
                            return true;
                        } else {
                            N0(k64Var2);
                            return true;
                        }
                    } else if (k64Var2 instanceof qrb) {
                        pl.G3(((qrb) k64Var2).getFocusedView());
                        u0(false);
                    }
                }
                return true;
            }
            k64Var2.l(k64Var2.o0, false);
            k64 k64Var3 = this.D0;
            if (k64Var3 instanceof qrb) {
                ((qrb) k64Var3).r();
                if (!z3) {
                    this.E0 = false;
                    pl.v1(((qrb) this.D0).getFocusedView());
                    u0(false);
                }
            } else if ((k64Var3 instanceof zu9) && (hybVar2 = ((sgb) this).y2.a1) != null) {
                hybVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        k64 k64Var4 = this.D0;
        this.D0 = k64Var;
        if ((k64Var4 instanceof qrb) && TextUtils.isEmpty(((qrb) k64Var4).getText()) && !(k64Var4 instanceof ld1)) {
            D0(k64Var4);
        }
        k64 k64Var5 = this.D0;
        if (k64Var4 != k64Var5 && (k64Var5 instanceof zu9) && (hybVar = ((sgb) this).y2.a1) != null) {
            hybVar.l(true);
        }
        k64 k64Var6 = this.D0;
        gj4 gj4Var = this.Y0;
        emb embVar = this.u1;
        f28 f28Var = this.X0;
        if (k64Var6 != null) {
            l18 l18Var = this.K0;
            k64Var6.o0 = l18Var;
            k64Var6.l(l18Var, true);
            k64 k64Var7 = this.D0;
            if (k64Var7 instanceof qrb) {
                qrb qrbVar2 = (qrb) k64Var7;
                qrbVar2.getSwatch().c = embVar.c;
                qrbVar2.B0 = false;
                G0(qrbVar2.getSwatch());
                setTextWeightRange(qrbVar2);
                f28Var.setValueOverride(new h26(qrbVar2, (int) (this.B0.a / 9.0f), (byte) 1));
                f28Var.setShowPreview(false);
            } else {
                f28Var.setValueOverride(gj4Var);
                f28Var.setShowPreview(true);
                embVar.c = gj4Var.get();
                F0(embVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.V0;
            if (valueAnimator2 != null && this.T0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.v1) {
                J0(false);
            }
            S0(0);
            f28Var.setValueOverride(gj4Var);
            f28Var.setShowPreview(true);
            embVar.c = gj4Var.get();
            F0(embVar, null, false);
            z4 = z2;
        }
        V0();
        return z4;
    }

    public final void F0(emb embVar, Integer num, boolean z) {
        emb embVar2 = this.u1;
        if (embVar2 != embVar) {
            embVar2.a = embVar.a;
            embVar2.b = embVar.b;
            embVar2.c = embVar.c;
            int i = this.z1;
            ac8.e(i).h(embVar.a, true);
            ac8.e(i).j(embVar.c);
        }
        int i2 = embVar.a;
        w18 w18Var = this.I0;
        w18Var.setColor(i2);
        w18Var.setBrushSize(embVar.c);
        int i3 = embVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new i54(this, num, i3, (byte) 2));
            duration.start();
        } else {
            y18 y18Var = this.N0;
            if (y18Var != null) {
                y18Var.invalidate();
            }
        }
        k64 k64Var = this.D0;
        if (k64Var instanceof qrb) {
            if (!this.d2) {
                ((qrb) k64Var).setSwatch(new emb(embVar.b, embVar.c, embVar.a));
            }
        } else if (z) {
            if (k64Var instanceof vh6) {
                ((vh6) k64Var).setColor(embVar.a);
                ((vh6) this.D0).setType(3);
            } else if (k64Var instanceof m3d) {
                ((m3d) k64Var).setColor(embVar.a);
                ((m3d) this.D0).setType(3);
            } else if (k64Var instanceof ra6) {
                ((ra6) k64Var).setColor(embVar.a);
                ((ra6) this.D0).setType(0);
            }
        }
    }

    public final void G0(emb embVar) {
        F0(embVar, null, false);
    }

    public final void I0() {
        int i;
        nkc nkcVar;
        float f;
        k64 k64Var;
        k64 k64Var2;
        qx3[] qx3VarArr;
        k64 k64Var3;
        ArrayList arrayList = this.K1;
        if (arrayList != null) {
            wdb wdbVar = this.J1;
            this.J1 = null;
            this.K1 = null;
            int size = arrayList.size();
            boolean z = false;
            ld1 ld1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.L0;
                if (i2 < size) {
                    nkc nkcVar2 = (nkc) arrayList.get(i2);
                    byte b = nkcVar2.a;
                    if (b == 11) {
                        if (ld1Var != null) {
                            ld1Var.u(nkcVar2.V, nkcVar2.W, nkcVar2.j, nkcVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            ld1 g0 = g0();
                            g0.setType(nkcVar2.b);
                            g0.setTypeface(nkcVar2.n);
                            g0.setBaseFontSize(nkcVar2.m);
                            H0(g0, nkcVar2.p);
                            emb swatch = g0.getSwatch();
                            swatch.a = nkcVar2.l;
                            g0.setSwatch(swatch);
                            g0.u(nkcVar2.V, nkcVar2.W, nkcVar2.j, nkcVar2.X);
                            f = 1.0f;
                            i = i2;
                            ld1Var = g0;
                            k64Var3 = g0;
                            nkcVar = nkcVar2;
                            k64Var = k64Var3;
                        }
                    } else if (b == 0) {
                        u18 m0 = m0(nkcVar2.C, nkcVar2.B);
                        if ((nkcVar2.b & 2) != 0) {
                            m0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = m0.getLayoutParams();
                        layoutParams.width = nkcVar2.q;
                        layoutParams.height = nkcVar2.r;
                        f = 1.0f;
                        i = i2;
                        k64Var3 = m0;
                        nkcVar = nkcVar2;
                        k64Var = k64Var3;
                    } else {
                        if (b == 1) {
                            qrb n0 = n0(z);
                            n0.setType(nkcVar2.b);
                            n0.setTypeface(nkcVar2.n);
                            n0.setBaseFontSize(nkcVar2.m);
                            SpannableString spannableString = new SpannableString(nkcVar2.j);
                            ArrayList arrayList2 = nkcVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                mkc mkcVar = (mkc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                pm pmVar = new pm(mkcVar.document_id, 1.0f, n0.getFontMetricsInt());
                                int i4 = mkcVar.offset;
                                spannableString.setSpan(pmVar, i4, mkcVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = tx3.m(spannableString, n0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (qx3VarArr = (qx3[]) ((Spanned) m).getSpans(0, m.length(), qx3.class)) != null) {
                                for (qx3 qx3Var : qx3VarArr) {
                                    qx3Var.b = 0.85f;
                                }
                            }
                            n0.setText(m);
                            H0(n0, nkcVar2.p);
                            emb swatch2 = n0.getSwatch();
                            swatch2.a = nkcVar2.l;
                            n0.setSwatch(swatch2);
                            k64Var2 = n0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                we8 j0 = j0(nkcVar2.j, false);
                                j0.J0 = nkcVar2.u;
                                j0.D0 = false;
                                if ((nkcVar2.b & 2) != 0) {
                                    j0.r(false);
                                }
                                if ((nkcVar2.b & 16) != 0) {
                                    j0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = j0.getLayoutParams();
                                layoutParams2.width = nkcVar2.q;
                                layoutParams2.height = nkcVar2.r;
                                k64Var2 = j0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = wdbVar.v;
                                boolean z2 = wdbVar.K;
                                this.j2 = true;
                                f = 1.0f;
                                nkcVar = nkcVar2;
                                k64 t18Var = new t18(this, getContext(), d0(), arrayList5, this.Y1, z2, this.Z1);
                                t18Var.setDelegate(this);
                                r15.addView(t18Var);
                                e0();
                                if (nkcVar.q > 0 && nkcVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = t18Var.getLayoutParams();
                                    layoutParams3.width = nkcVar.q;
                                    layoutParams3.height = nkcVar.r;
                                }
                                k64Var = t18Var;
                            } else {
                                nkcVar = nkcVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    vh6 i0 = i0(nkcVar.O, nkcVar.N);
                                    int i5 = nkcVar.l;
                                    if (i5 != 0) {
                                        i0.setColor(i5);
                                    }
                                    i0.setType(nkcVar.b);
                                    k64Var = i0;
                                } else {
                                    if (b == 8) {
                                        j3d j3dVar = nkcVar.P;
                                        if (j3dVar != null) {
                                            m3d o0 = o0(j3dVar);
                                            int i6 = nkcVar.l;
                                            if (i6 != 0) {
                                                o0.setColor(i6);
                                            }
                                            o0.setType(nkcVar.b);
                                            k64Var = o0;
                                        }
                                    } else if (b == 7) {
                                        ra6 h0 = h0(nkcVar.a0);
                                        ga6 ga6Var = h0.s0;
                                        int i7 = nkcVar.l;
                                        if (i7 != 0) {
                                            h0.setColor(i7);
                                        }
                                        boolean e = ga6Var.e();
                                        int i8 = ga6Var.h;
                                        int i9 = ga6Var.f;
                                        if (e) {
                                            ga6Var.setPreviewType(nkcVar.b);
                                        }
                                        byte b2 = nkcVar.b;
                                        if (b2 == -1) {
                                            h0.setType(3);
                                            ga6Var.d();
                                            nkcVar.q = ((int) Math.ceil(ga6Var.b0)) + i9 + i9;
                                            nkcVar.r = ((int) Math.ceil(ga6Var.c0)) + i8 + i8;
                                            PointF position = h0.getPosition();
                                            position.y = (this.M1 * 0.3f) + position.y;
                                            h0.setPosition(position);
                                        } else {
                                            h0.setType(b2);
                                            k64Var = h0;
                                        }
                                    } else if (b == 4) {
                                        c99 k0 = k0(false);
                                        k0.s(ga9.d(nkcVar.N.reaction), false);
                                        if (nkcVar.N.flipped) {
                                            k0.r(false);
                                        }
                                        k64Var = k0;
                                        if (nkcVar.N.dark) {
                                            k0.q(false);
                                            k64Var = k0;
                                        }
                                    } else if (b == 5 && wdbVar.o0 != null) {
                                        zu9 l0 = l0(wdbVar.p0, false);
                                        ohb ohbVar = ((sgb) this).y2;
                                        dhb dhbVar = ohbVar.Y0;
                                        if (dhbVar != null) {
                                            dhbVar.x = l0;
                                            mlc mlcVar = dhbVar.y;
                                            if (mlcVar != null) {
                                                mlcVar.z0(l0.w0);
                                            }
                                        }
                                        ehb ehbVar = ohbVar.d1;
                                        if (ehbVar != null) {
                                            ehbVar.setHasRoundVideo(true);
                                        }
                                        k64Var = l0;
                                        if ((nkcVar.b & 2) != 0) {
                                            boolean z3 = !l0.t0;
                                            l0.t0 = z3;
                                            l0.u0.f(z3, true);
                                            l0.invalidate();
                                            k64Var = l0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        nkcVar = nkcVar2;
                        f = 1.0f;
                        k64Var = k64Var2;
                    }
                    k64Var.setX((nkcVar.c * this.L1) - (((f - nkcVar.v) * nkcVar.q) / 2.0f));
                    k64Var.setY((nkcVar.d * this.M1) - (((f - nkcVar.v) * nkcVar.r) / 2.0f));
                    k64Var.setPosition(new PointF((nkcVar.q / 2.0f) + k64Var.getX(), (nkcVar.r / 2.0f) + k64Var.getY()));
                    k64Var.setScale(nkcVar.v);
                    k64Var.setRotation((float) (((-nkcVar.e) / 3.141592653589793d) * 180.0d));
                    i2 = i + 1;
                    z = false;
                } else {
                    r15.setVisibility(z ? 1 : 0);
                    return;
                }
            }
        }
    }

    public final void J0(final boolean z) {
        float f;
        boolean z2;
        if (this.v1 != z) {
            this.v1 = z;
            nva nvaVar = this.w1;
            if (nvaVar != null) {
                nvaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            nva nvaVar2 = new nva(new qn4(f));
            this.w1 = nvaVar2;
            ova ovaVar = new ova();
            if (!z) {
                f2 = 0.0f;
            }
            ovaVar.i = f2;
            ovaVar.b(1250.0f);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            if (!this.I1.c() && this.r2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.N0.getTranslationY();
            final float alpha = this.v0.getAlpha();
            final ViewGroup barView = getBarView();
            this.w1.b(new tu3() {
                @Override
                public final void a(nva nvaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    c28 c28Var = c28.this;
                    y18 y18Var = c28Var.N0;
                    float f6 = f3 / 1000.0f;
                    c28Var.x1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(c28Var.x1, 0.25f) * pl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(c28Var.x1, 0.25f) / 0.25f));
                    m18 m18Var = c28Var.q1;
                    float f9 = c28Var.x1;
                    boolean z3 = z;
                    m18Var.I1(z3, f9);
                    g08 g08Var = c28Var.v0;
                    g08Var.setProgress(c28Var.x1);
                    b08 b08Var = c28Var.u0;
                    b08Var.setProgress(c28Var.x1);
                    c28Var.Q0.setTranslationY(pl.M(32.0f) * c28Var.x1);
                    AnimatorSet animatorSet = c28Var.H1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = c28Var.x1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        g08Var.setAlpha(pl.T1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        b08Var.setAlpha(pl.T1(f11, f7, f10));
                        float M = pl.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        y18Var.setTranslationY(translationY - (M * i));
                    }
                    y18Var.invalidate();
                    if (viewGroup == c28Var.f1) {
                        c28Var.O0.invalidate();
                    }
                }
            });
            this.w1.a(new a18(this, z, (byte) 0));
            this.w1.h();
            if (z) {
                m18 m18Var = this.q1;
                m18Var.setVisibility(0);
                m18Var.setSelectedColorIndex(ac8.e(this.z1).d());
            }
        }
    }

    public final void K0(int i) {
        boolean z;
        l08 l08Var = this.f1;
        n18 n18Var = this.I1;
        if (i == 1) {
            s44 s44Var = this.n2;
            if (s44Var != null && s44Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            s44 s44Var2 = this.n2;
            nhb nhbVar = this.G1;
            if (s44Var2 != null && s44Var2.d1 != ygc.t0) {
                nhbVar.removeView(s44Var2);
                s44Var2 = null;
                this.n2 = null;
            }
            if (s44Var2 == null) {
                s44 s44Var3 = new s44(null, true, false, false, getContext(), false, null, null, true, this.A1, false, false);
                this.n2 = s44Var3;
                s44Var3.x2 = false;
                s44Var3.V0 = true;
                s44Var3.setVisibility(8);
                if (pl.Q1()) {
                    this.n2.setForseMultiwindowLayout(true);
                }
                this.n2.setDelegate(new v18(this));
                nhbVar.addView(this.n2);
            }
            this.n2.setVisibility(0);
            this.o2 = true;
            s44 s44Var4 = this.n2;
            if (this.t2 <= 0) {
                if (pl.Q1()) {
                    this.t2 = pl.M(150.0f);
                } else {
                    this.t2 = ah7.d1().getInt("kbd_height", pl.M(200.0f));
                }
            }
            int i2 = this.u2;
            if (i2 <= 0) {
                if (pl.Q1()) {
                    i2 = pl.M(150.0f);
                    this.u2 = i2;
                } else {
                    i2 = ah7.d1().getInt("kbd_height_land3", pl.M(200.0f));
                    this.u2 = i2;
                }
            }
            Point point = pl.q;
            if (point.x <= point.y) {
                i2 = this.t2;
            }
            int paddingUnderContainer = nhbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s44Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            s44Var4.setLayoutParams(layoutParams);
            if (!pl.E && !pl.Q1()) {
                k64 k64Var = this.D0;
                if (k64Var instanceof qrb) {
                    pl.v1(((qrb) k64Var).getEditText());
                }
            }
            this.r2 = paddingUnderContainer;
            n18Var.a();
            requestLayout();
            k02 emojiButton = l08Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(i02.d, true);
            }
            if (!z) {
                if (this.p2) {
                    this.s2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r2, 0.0f);
                    ofFloat.addUpdateListener(new x08(this, (byte) 1));
                    ofFloat.addListener(new q18(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                }
            }
        } else {
            k02 emojiButton2 = l08Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(i02.e, true);
            }
            s44 s44Var5 = this.n2;
            if (s44Var5 != null) {
                this.o2 = false;
                if (pl.D || pl.E) {
                    s44Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.r2 = 0;
                n18Var.a();
            }
            requestLayout();
        }
        T0();
    }

    public final void L0(ra6 ra6Var) {
        meb mebVar = new meb(getContext(), this.A1, this.a2, new v65(this, ra6Var, (byte) 18));
        if (ra6Var != null) {
            fa6 fa6Var = ra6Var.w0;
            mebVar.T1 = true;
            cw3 cw3Var = mebVar.Q1;
            cw3 cw3Var2 = mebVar.P1;
            if (fa6Var != null) {
                mebVar.X1 = fa6Var.d;
                mebVar.Y1 = false;
                cw3Var2.setText(fa6Var.c);
                cw3Var.setText(fa6Var.b);
                mebVar.d2 = !TextUtils.isEmpty(fa6Var.b);
                mebVar.e2 = fa6Var.f;
                mebVar.f2 = fa6Var.e;
            } else {
                cw3Var2.setText("");
                cw3Var.setText("");
                mebVar.e2 = true;
                mebVar.f2 = false;
            }
            String M0 = qf6.M0(2131744278, null);
            b61 b61Var = mebVar.S1;
            b61Var.i(M0, false, true);
            k94 k94Var = mebVar.O1;
            if (k94Var != null) {
                k94Var.O(false);
            }
            b61Var.setEnabled(mebVar.V0(cw3Var2.getText().toString()));
            mebVar.T1 = false;
        }
        mebVar.setOnDismissListener(new k18(this, (byte) 1));
        mebVar.show();
        A0(true);
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > pl.M(50.0f) && this.p2 && !pl.E && !pl.Q1()) {
            if (z) {
                this.u2 = i;
                ah7.d1().edit().putInt("kbd_height_land3", this.u2).commit();
            } else {
                this.t2 = i;
                ah7.d1().edit().putInt("kbd_height", this.t2).commit();
            }
        }
        boolean z4 = this.o2;
        n18 n18Var = this.I1;
        if (z4) {
            if (z) {
                i2 = this.u2;
            } else {
                i2 = this.t2;
            }
            int paddingUnderContainer = this.G1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.n2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = pl.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.n2.setLayoutParams(layoutParams);
                this.r2 = layoutParams.height;
                n18Var.a();
                requestLayout();
            }
        }
        if (this.v2 == i && this.w2 == z) {
            return;
        }
        this.v2 = i;
        this.w2 = z;
        boolean z5 = this.p2;
        k64 k64Var = this.D0;
        if (k64Var instanceof qrb) {
            if (((qrb) k64Var).getEditText().isFocused() && n18Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.p2 = z2;
        } else {
            this.p2 = false;
            z2 = false;
        }
        if (z2 && this.o2) {
            K0(0);
        }
        if (this.r2 != 0 && !(z3 = this.p2) && z3 != z5 && !this.o2) {
            this.r2 = 0;
            n18Var.a();
            requestLayout();
        }
        V0();
        if (z5 && !this.p2 && this.r2 > 0 && this.s2) {
            this.s2 = false;
        }
        T0();
    }

    public final void M0(vh6 vh6Var, jic jicVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        x22 x22Var = new x22(getContext(), new s18(this, jicVar), false, true, false, this.A1);
        x22Var.d3 = new jqf((byte) 22);
        r12 r12Var = x22Var.B2;
        if (vh6Var != null && (messageMedia = vh6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            x22Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            x22Var.P0 = true;
            r12Var.setVisibility(8);
        } else if (this.O1) {
            x22Var.x4 = this.Q1;
            x22Var.y4 = this.P1;
            x22Var.P0 = true;
            r12Var.setVisibility(8);
        } else {
            x22Var.P0 = true;
            r12Var.setVisibility(8);
        }
        x22Var.setOnDismissListener(new k18(this, (byte) 0));
        x22Var.v0();
        x22Var.show();
    }

    public final void N0(k64 k64Var) {
        if (k64Var instanceof e87) {
            m8 m8Var = this.B1;
            if (m8Var != null && m8Var.isShowing()) {
                this.B1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.m2;
        k64Var.getLocationInWindow(iArr);
        float scaleX = k64Var.getScaleX() * k64Var.getWidth();
        x18 x18Var = this.L0;
        float scaleX2 = x18Var.getScaleX() * scaleX;
        float scaleY = k64Var.getScaleY();
        float scaleY2 = x18Var.getScaleY() * scaleY * k64Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        O0(new e18(this, k64Var, (byte) 1), this, 51, i, i2 - pl.M(32.0f), true);
    }

    public final void O0(Runnable runnable, c28 c28Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.B1;
        if (m8Var != null && m8Var.isShowing()) {
            this.B1.d(true);
            return;
        }
        if (this.C1 == null) {
            this.D1 = new Rect();
            b28 b28Var = new b28(this, getContext());
            this.C1 = b28Var;
            b28Var.setAnimationEnabled(true);
            this.C1.setOnTouchListener(new a7(this, (byte) 12));
            this.C1.setDispatchKeyEventListener(new g18(this));
            this.C1.setShownFromBottom(true);
        }
        b28 b28Var2 = this.C1;
        b28Var2.a0 = z;
        b28Var2.d();
        runnable.run();
        if (this.B1 == null) {
            m8 m8Var2 = new m8(this.C1, -2, -2);
            this.B1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(2131755191);
            this.B1.setOutsideTouchable(true);
            this.B1.setClippingEnabled(true);
            this.B1.setInputMethodMode(2);
            this.B1.setSoftInputMode(0);
            this.B1.getContentView().setFocusableInTouchMode(true);
            this.B1.setOnDismissListener(new x6(this, (byte) 6));
        }
        this.C1.measure(View.MeasureSpec.makeMeasureSpec(pl.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(10000.0f), Integer.MIN_VALUE));
        this.B1.setFocusable(true);
        int measuredWidth = i2 - (this.C1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.C1.getMeasuredHeight();
        this.B1.showAtLocation(c28Var, i, measuredWidth, measuredHeight);
        m8.i(this.C1);
        Drawable mutate = getContext().getResources().getDrawable(2131232586).mutate();
        b28 b28Var3 = this.C1;
        if (z) {
            b28Var3.setBackgroundDrawable(new um0(new vm0(this.Y1, b28Var3, 5, false), measuredWidth, measuredHeight, mutate, pl.O(8.3f)));
            return;
        }
        b28Var3.setBackgroundDrawable(mutate);
        this.C1.setBackgroundColor(-14145495);
    }

    public final void P0(boolean z) {
        if (this.W1 != z) {
            if (z || this.T1 != null) {
                this.W1 = z;
                float f = 0.0f;
                if (z) {
                    this.T1.k();
                    this.T1.setVisibility(0);
                    this.T1.setSelectedReaction(this.U1.getCurrentReaction());
                    this.T1.getParent().bringChildToFront(this.T1);
                    this.X1 = true;
                    this.G1.invalidate();
                    float f2 = this.V1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.T1.setTransitionProgress(this.V1);
                    ofFloat.addUpdateListener(new x08(this, (byte) 2));
                    ofFloat.addListener(new ai4((byte) 17, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(k63.g);
                    ofFloat.start();
                    return;
                }
                this.U1 = null;
                if (this.T1.getReactionsWindow() != null) {
                    this.T1.getReactionsWindow().e();
                }
                this.T1.animate().alpha(0.0f).setDuration(150L).setListener(new q18(this, (byte) 0)).start();
            }
        }
    }

    public final void Q0(boolean z) {
        float f;
        if (this.o1 != z) {
            this.o1 = z;
            nva nvaVar = this.p1;
            if (nvaVar != null) {
                nvaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            nva nvaVar2 = new nva(new qn4(f));
            this.p1 = nvaVar2;
            ova ovaVar = new ova();
            if (!z) {
                f2 = 0.0f;
            }
            ovaVar.i = f2;
            ovaVar.b(1250.0f);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            if (z) {
                w08 w08Var = this.g1;
                w08Var.setAlpha(0.0f);
                w08Var.setVisibility(0);
            }
            this.p1.b(new g20(this, (byte) 8));
            this.p1.a(new a18(this, z, (byte) 1));
            this.p1.h();
        }
    }

    @Override
    public final int R() {
        return this.I1.l - this.G1.getBottomPadding2();
    }

    public final PointF R0(k64 k64Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        es6 es6Var = this.z0;
        if (es6Var != null) {
            f3 = 200.0f / es6Var.c;
        }
        float f4 = 0.2f;
        if (k64Var != null) {
            PointF position = k64Var.getPosition();
            float min = Math.min(k64Var.getHeight(), k64Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (es6Var != null) {
            f5 = 100.0f / es6Var.c;
        }
        PointF d0 = d0();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                x18 x18Var = this.L0;
                if (i2 >= x18Var.getChildCount()) {
                    break;
                }
                View childAt = x18Var.getChildAt(i2);
                if ((childAt instanceof k64) && !(childAt instanceof e87)) {
                    PointF position2 = ((k64) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - d0.y, 2.0d) + Math.pow(position2.x - d0.x, 2.0d))) < f2) {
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
            d0 = new PointF(d0.x + f3, d0.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return d0;
    }

    public final void S0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.S0 != i && this.T0 != i) {
            ValueAnimator valueAnimator = this.V0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.S0;
            ViewGroup viewGroup3 = this.f1;
            ViewGroup viewGroup4 = this.e1;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.T0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.z1;
            ac8 e = ac8.e(i3);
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
            int c = ac8.e(i3).c();
            emb embVar = this.u1;
            embVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.d2 = z2;
            F0(embVar, null, false);
            this.d2 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.V0 = duration;
            duration.setInterpolator(k63.f);
            this.V0.addUpdateListener(new vk(this, viewGroup, viewGroup2, (byte) 3));
            this.V0.addListener(new gr1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.V0.start();
        }
    }

    public final void T0() {
        boolean z;
        n18 n18Var = this.I1;
        l08 l08Var = this.f1;
        if (l08Var != null) {
            if (n18Var.c()) {
                l08Var.a(2131231519);
            } else if (this.o2) {
                l08Var.a(2131231511);
            } else {
                l08Var.a(2131232050);
            }
        }
        if (!n18Var.c() && !this.o2) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        pl.Q3(1.0f, this.i1, z2, false);
        pl.Q3(1.0f, this.h1, z2, false);
        pl.Q3(1.0f, this.k1, z, false);
        pl.Q3(1.0f, this.j1, z, false);
    }

    public final void U0() {
        float f;
        k64 k64Var;
        ObjectAnimator objectAnimator = this.c2;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.I0.getParent();
        if (view == null) {
            return;
        }
        n18 n18Var = this.I1;
        if (((n18Var.c() && !n18Var.d) || this.r2 > 0) && (k64Var = this.D0) != null) {
            f = view.getScaleY() * (-(k64Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.c2 = ofFloat;
        ofFloat.setDuration(350L);
        this.c2.setInterpolator(k63.h);
        this.c2.start();
    }

    public final void V0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c28.V0():void");
    }

    @Override
    public final void a() {
        J0(true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G8));
        hashSet.add(Integer.valueOf(wtb.h5));
        hashSet.add(Integer.valueOf(wtb.j5));
        hashSet.add(Integer.valueOf(wtb.r5));
        hashSet.add(Integer.valueOf(wtb.zf));
        hashSet.add(Integer.valueOf(wtb.Cf));
        hashSet.add(Integer.valueOf(wtb.Ff));
        hashSet.add(Integer.valueOf(wtb.Jf));
        hashSet.add(Integer.valueOf(wtb.Ef));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Di));
        hashSet.add(Integer.valueOf(wtb.wi));
        hashSet.add(Integer.valueOf(wtb.vi));
        hashSet.add(Integer.valueOf(wtb.xi));
        hashSet.add(Integer.valueOf(wtb.yi));
        hashSet.add(Integer.valueOf(wtb.Bf));
        hashSet.add(Integer.valueOf(wtb.Af));
        hashSet.add(Integer.valueOf(wtb.a7));
    }

    @Override
    public final void b() {
        setTextType((this.F0 + 1) % 4);
    }

    @Override
    public final void c(int i) {
        k64 k64Var = this.D0;
        if (k64Var instanceof qrb) {
            H0((qrb) k64Var, i);
            ac8 e = ac8.e(this.z1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new sp7(this, view, (byte) 18)).start();
    }

    public final PointF d0() {
        x18 x18Var = this.L0;
        int measuredWidth = x18Var.getMeasuredWidth();
        int measuredHeight = x18Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.L1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.M1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.k2) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        es6 es6Var;
        int i = 0;
        if ((view == this.I0 || view == this.J0 || view == this.L0 || view == this.K0) && (es6Var = this.z0) != null) {
            canvas.save();
            if (!this.H0) {
                i = pl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = es6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * es6Var.e)) / es6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * es6Var.f)) / es6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - pl.M(48.0f))) - scaleY) / 2.0f) + pl.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e0() {
        pm[] pmVarArr;
        boolean z = this.Q1;
        x18 x18Var = this.L0;
        boolean z2 = true;
        if (!z && !this.S1) {
            int i = 0;
            loop0: while (true) {
                if (i < x18Var.getChildCount()) {
                    View childAt = x18Var.getChildAt(i);
                    boolean z3 = childAt instanceof qrb;
                    int i2 = this.z1;
                    if (z3) {
                        CharSequence text = ((qrb) childAt).getText();
                        if (text instanceof Spanned) {
                            for (pm pmVar : (pm[]) ((Spanned) text).getSpans(0, text.length(), pm.class)) {
                                TLRPC.Document document = pmVar.document;
                                if (document == null) {
                                    document = em.e(i2, pmVar.getDocumentId());
                                }
                                if (document != null) {
                                    em.g(i2).e(document);
                                }
                                qe4.H(i2);
                                if (wdb.u(document, qe4.L(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof q9b) {
                        TLRPC.Document sticker = ((q9b) childAt).getSticker();
                        qe4.H(i2);
                        if (wdb.u(sticker, qe4.L(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof zu9) {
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
        for (int i3 = 0; i3 < x18Var.getChildCount(); i3++) {
            View childAt2 = x18Var.getChildAt(i3);
            if (childAt2 instanceof k64) {
                ((k64) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView f0(int i, String str) {
        TextView textView = new TextView(getContext());
        uub.X(textView, wtb.E8, this.A1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pl.o());
        textView.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final ld1 g0() {
        gsa paintingSize = getPaintingSize();
        PointF d0 = d0();
        d0.y *= 1.5f;
        ld1 ld1Var = new ld1(getContext(), d0, (int) ((paintingSize.a / 9.0f) * 0.5f), new emb(1.0f, this.u1.c, -1));
        float f = paintingSize.a / 9.0f;
        f18 f18Var = new f18(this, (byte) 2);
        ld1Var.y0 = (int) (0.5f * f);
        ld1Var.z0 = (int) (f * 2.0f);
        ld1Var.A0 = f18Var;
        ld1Var.B0 = true;
        ld1Var.setStickyX(2);
        ld1Var.setDelegate(this);
        ld1Var.setMaxWidth(this.L1 - pl.M(32.0f));
        ld1Var.setTypeface(ac8.e(this.z1).j);
        ld1Var.setType(3);
        gd1 gd1Var = this.e2;
        if (gd1Var != null) {
            gd1Var.b(ld1Var);
        } else {
            final do4 do4Var = this.g2;
            Objects.requireNonNull(do4Var);
            ld1Var.setPositionProvider(new bq6(do4Var, (byte) 26));
            ld1Var.setOnEditing(new qic() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            do4Var.f(((Boolean) obj).booleanValue());
                            return;
                        default:
                            do4Var.M(((Long) obj).longValue());
                            return;
                    }
                }
            });
            ld1Var.setOnSeek(new qic() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            do4Var.f(((Boolean) obj).booleanValue());
                            return;
                        default:
                            do4Var.M(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.L0.addView(ld1Var, sye.c(-2.0f, -2));
        H0(ld1Var, 1);
        e0();
        es6 es6Var = this.z0;
        if (es6Var != null) {
            ld1Var.j(1.0f / es6Var.c);
            ld1Var.f(-(es6Var.k + es6Var.d));
        }
        return ld1Var;
    }

    public int getAdditionalBottom() {
        return pl.M(24.0f);
    }

    public int getAdditionalTop() {
        return pl.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.I0.c(true, false);
    }

    public View getBottomLayout() {
        return this.N0;
    }

    public View getCancelView() {
        return this.u0;
    }

    public float getCropRotation() {
        es6 es6Var = this.z0;
        if (es6Var != null) {
            return es6Var.d + es6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.v0;
    }

    public View getEntitiesView() {
        return this.L0;
    }

    public long getLcm() {
        return this.a1.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        pm[] pmVarArr;
        x18 x18Var = this.L0;
        int childCount = x18Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = x18Var.getChildAt(i);
            if (childAt instanceof q9b) {
                TLRPC.Document sticker = ((q9b) childAt).getSticker();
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
            } else if (childAt instanceof qrb) {
                CharSequence text = ((qrb) childAt).getText();
                if ((text instanceof Spanned) && (pmVarArr = (pm[]) ((Spanned) text).getSpans(0, text.length(), pm.class)) != null) {
                    for (pm pmVar : pmVarArr) {
                        if (pmVar != null) {
                            TLRPC.Document document = pmVar.document;
                            if (document == null) {
                                document = em.e(this.z1, pmVar.getDocumentId());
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
        return Arrays.asList(this.I0, this.J0, this.L0, this.K0);
    }

    public View getRenderInputView() {
        return this.J0;
    }

    public zf9 getRenderView() {
        return this.I0;
    }

    public k64 getSelectedEntity() {
        return this.D0;
    }

    public View getSelectionEntitiesView() {
        return this.K0;
    }

    public View getTextDimView() {
        return this.R0;
    }

    public View getTopLayout() {
        return this.M0;
    }

    public View getWeightChooserView() {
        return this.X0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.k2) {
            return false;
        }
        if (this.D0 != null) {
            E0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.I0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final ra6 h0(fa6 fa6Var) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        x18 x18Var = this.L0;
        if (x18Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = x18Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pl.M(58.0f);
        ra6 ra6Var = new ra6(getContext(), R0, this.z1, fa6Var, f / 360.0f, M);
        if (R0.x == x18Var.getMeasuredWidth() / 2.0f) {
            ra6Var.setStickyX(2);
        }
        if (R0.y == x18Var.getMeasuredHeight() / 2.0f) {
            ra6Var.setStickyY(2);
        }
        emb embVar = this.u1;
        if (embVar != null && (i = embVar.a) != -47814) {
            ra6Var.setColor(i);
        }
        ra6Var.setDelegate(this);
        ra6Var.setMaxWidth(M);
        x18Var.addView(ra6Var, sye.c(-2.0f, -2));
        e0();
        es6 es6Var = this.z0;
        if (es6Var != null) {
            ra6Var.j(1.0f / es6Var.c);
            ra6Var.f(-(es6Var.k + es6Var.d));
        }
        return ra6Var;
    }

    @Override
    public final boolean i(k64 k64Var) {
        return E0(k64Var, true);
    }

    public final vh6 i0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        x18 x18Var = this.L0;
        if (x18Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = x18Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pl.M(58.0f);
        vh6 vh6Var = new vh6(getContext(), R0, this.z1, messageMedia, mediaArea, f / 240.0f, M);
        if (R0.x == x18Var.getMeasuredWidth() / 2.0f) {
            vh6Var.setStickyX(2);
        }
        if (R0.y == x18Var.getMeasuredHeight() / 2.0f) {
            vh6Var.setStickyY(2);
        }
        emb embVar = this.u1;
        if (embVar != null && (i = embVar.a) != -47814) {
            vh6Var.setColor(i);
        }
        vh6Var.setDelegate(this);
        vh6Var.setMaxWidth(M);
        x18Var.addView(vh6Var, sye.c(-2.0f, -2));
        e0();
        es6 es6Var = this.z0;
        if (es6Var != null) {
            vh6Var.j(1.0f / es6Var.c);
            vh6Var.f(-(es6Var.k + es6Var.d));
        }
        return vh6Var;
    }

    public final we8 j0(String str, boolean z) {
        float f;
        gsa gsaVar;
        this.j2 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ve4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        x18 x18Var = this.L0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.L1, x18Var.getMeasuredWidth()) * 0.5d);
            gsaVar = new gsa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.M1, x18Var.getMeasuredHeight()) * 0.5d);
            gsaVar = new gsa(f * floor2, floor2);
        }
        gsa gsaVar2 = gsaVar;
        Pair O0 = pl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = gsaVar2.a;
            gsaVar2.a = gsaVar2.b;
            gsaVar2.b = f2;
        }
        Context context = getContext();
        PointF d0 = d0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        we8 we8Var = new we8(context, d0, gsaVar2, str, intValue);
        we8Var.setDelegate(this);
        x18Var.addView(we8Var);
        e0();
        return we8Var;
    }

    public final c99 k0(boolean z) {
        String str;
        gsa gsaVar = new gsa(pl.M(106.0f), pl.M(106.0f));
        PointF d0 = d0();
        x18 x18Var = this.L0;
        if (x18Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < x18Var.getChildCount(); i++) {
                    View childAt = x18Var.getChildAt(i);
                    if (xze.a(d0.x, d0.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < pl.M(6.0f)) {
                        break;
                    }
                }
                d0.x = (x18Var.getMeasuredWidth() * 0.05f) + d0.x;
                d0.y = (x18Var.getMeasuredHeight() * 0.05f) + d0.y;
                d0.x = Utilities.i(d0.x, x18Var.getMeasuredWidth(), 0.0f);
                d0.y = Utilities.i(d0.y, x18Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? k64Var = new k64(getContext(), d0);
        k64Var.t0 = new vfb(k64Var);
        k64Var.u0 = new vfb(k64Var);
        k64Var.v0 = new z89(k64Var);
        k64Var.w0 = new z89(k64Var);
        um umVar = new um((View) k64Var);
        k64Var.y0 = umVar;
        um umVar2 = new um((View) k64Var);
        k64Var.z0 = umVar2;
        k64Var.B0 = 1.0f;
        k64Var.s0 = gsaVar;
        umVar2.e(true, 1.0f);
        umVar.e(true, 1.0f);
        ArrayList arrayList = iw6.d0(ygc.t0).h;
        z89 z89Var = k64Var.v0;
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
        ga9 b = ga9.b(str);
        k64Var.x0 = b;
        z89Var.e(b);
        k64Var.k();
        k64Var.setDelegate(this);
        x18Var.addView(k64Var);
        e0();
        if (z) {
            C0(k64Var);
            E0(k64Var, true);
        }
        return k64Var;
    }

    public final zu9 l0(String str, boolean z) {
        float f;
        this.j2 = true;
        this.l2 = true;
        p0();
        x18 x18Var = this.L0;
        int measuredWidth = x18Var.getMeasuredWidth();
        x18Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.L1;
        }
        float floor = (float) Math.floor(0.43f * f);
        gsa gsaVar = new gsa(floor, floor);
        zu9 zu9Var = new zu9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - pl.M(16.0f), (gsaVar.b / 2.0f) + pl.M(72.0f)), gsaVar, str);
        zu9Var.setDelegate(this);
        x18Var.addView(zu9Var);
        e0();
        if (z) {
            C0(zu9Var);
            post(new h18(this, zu9Var, (byte) 0));
        }
        this.l2 = false;
        return zu9Var;
    }

    public final u18 m0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        es6 es6Var = this.z0;
        if (es6Var != null) {
            f = -(es6Var.k + es6Var.d);
            f2 = 0.75f / es6Var.c;
        } else {
            f = 0.0f;
        }
        t26 t26Var = new t26(d0(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? q9bVar = new q9b(context, t26Var.a, t26Var.c, t26Var.b, new gsa(floor, floor), document, obj);
        boolean C4 = u87.C4(document);
        ImageReceiver imageReceiver = q9bVar.z0;
        if (C4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        q9bVar.setDelegate(this);
        this.L0.addView(q9bVar);
        e0();
        return q9bVar;
    }

    public final qrb n0(boolean z) {
        gsa paintingSize = getPaintingSize();
        PointF R0 = R0(null);
        qrb qrbVar = new qrb(getContext(), R0, (int) (paintingSize.a / 9.0f), "", this.u1, this.F0);
        float f = paintingSize.a / 9.0f;
        f18 f18Var = new f18(this, (byte) 0);
        qrbVar.y0 = (int) (0.5f * f);
        qrbVar.z0 = (int) (f * 2.0f);
        qrbVar.A0 = f18Var;
        float f2 = R0.x;
        x18 x18Var = this.L0;
        if (f2 == x18Var.getMeasuredWidth() / 2.0f) {
            qrbVar.setStickyX(2);
        }
        if (R0.y == x18Var.getMeasuredHeight() / 2.0f) {
            qrbVar.setStickyY(2);
        }
        qrbVar.setDelegate(this);
        qrbVar.setMaxWidth(this.L1 - pl.M(32.0f));
        int i = this.z1;
        qrbVar.setTypeface(ac8.e(i).j);
        qrbVar.setType(ac8.e(i).h);
        x18Var.addView(qrbVar, sye.c(-2.0f, -2));
        e0();
        es6 es6Var = this.z0;
        if (es6Var != null) {
            qrbVar.j(1.0f / es6Var.c);
            qrbVar.f(-(es6Var.k + es6Var.d));
        }
        if (z) {
            C0(qrbVar);
            qrbVar.q();
            E0(qrbVar, false);
            qrbVar.getFocusedView().requestFocus();
            pl.G3(qrbVar.getFocusedView());
            this.E0 = true;
            int i2 = ac8.e(i).g;
            l08 l08Var = this.f1;
            l08Var.d(i2, true);
            l08Var.setOutlineType(ac8.e(i).h);
        }
        return qrbVar;
    }

    @Override
    public final boolean o() {
        return !(this.D0 instanceof e87);
    }

    public final m3d o0(j3d j3dVar) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        x18 x18Var = this.L0;
        if (x18Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = x18Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pl.M(58.0f);
        m3d m3dVar = new m3d(getContext(), R0, this.z1, j3dVar, f / 240.0f, M);
        if (R0.x == x18Var.getMeasuredWidth() / 2.0f) {
            m3dVar.setStickyX(2);
        }
        if (R0.y == x18Var.getMeasuredHeight() / 2.0f) {
            m3dVar.setStickyY(2);
        }
        emb embVar = this.u1;
        if (embVar != null && (i = embVar.a) != -47814) {
            m3dVar.setColor(i);
        }
        m3dVar.setDelegate(this);
        m3dVar.setMaxWidth(M);
        x18Var.addView(m3dVar, sye.c(-2.0f, -2));
        e0();
        es6 es6Var = this.z0;
        if (es6Var != null) {
            m3dVar.j(1.0f / es6Var.c);
            m3dVar.f(-(es6Var.k + es6Var.d));
        }
        return m3dVar;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        gd1 gd1Var = this.e2;
        if (gd1Var != null) {
            gd1Var.f(null);
            hd1 hd1Var = gd1Var.c;
            if (hd1Var != null) {
                hd1Var.e();
                gd1Var.c = null;
            }
            gd1Var.a.f(false);
        }
        this.g2.f(false);
        s99 s99Var = this.T1;
        if (s99Var != null) {
            pl.D2(s99Var);
            this.T1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bd1 bd1Var;
        this.A0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = pl.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.w0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.B0.a;
        k64 k64Var = this.D0;
        if (k64Var != null) {
            k64Var.m();
        }
        measureChild(this.N0, i, i2);
        measureChild(this.X0, i, i2);
        measureChild(this.P0, i, i2);
        gd1 gd1Var = this.e2;
        if (gd1Var != null && (bd1Var = gd1Var.e) != null) {
            bd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.O0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.r2 - this.G1.getPaddingUnderContainer(), R()), 1073741824));
        FrameLayout frameLayout = this.M0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), pl.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.A0 = false;
        if (pl.M(20.0f) >= 0 && !this.o2 && !this.q2) {
            this.A0 = true;
            v0();
            this.A0 = false;
        }
        if (pl.M(20.0f) >= 0) {
            return;
        }
        v0();
    }

    @Override
    public final boolean p() {
        return !this.E0;
    }

    public final void p0() {
        int i = 0;
        while (true) {
            x18 x18Var = this.L0;
            if (i < x18Var.getChildCount()) {
                View childAt = x18Var.getChildAt(i);
                if (childAt instanceof zu9) {
                    if (this.D0 == childAt) {
                        E0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(k63.h).withEndAction(new h18(this, (zu9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract void q0();

    public final e87 r0() {
        int i = 0;
        while (true) {
            x18 x18Var = this.L0;
            if (i < x18Var.getChildCount()) {
                View childAt = x18Var.getChildAt(i);
                if (childAt instanceof e87) {
                    return (e87) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.A0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(u11 u11Var) {
        boolean z = u11Var instanceof o11;
        f28 f28Var = this.X0;
        if (!z && !(u11Var instanceof q11)) {
            f28Var.b(0.05f, 1.0f);
        } else {
            f28Var.b(0.4f, 1.75f);
        }
        f28Var.setDrawCenter(!(u11Var instanceof t11));
        w18 w18Var = this.I0;
        if (w18Var.getCurrentBrush() instanceof t11) {
            this.W0 = true;
        }
        w18Var.setBrush(u11Var);
        emb embVar = this.u1;
        int i = embVar.a;
        embVar.a = ac8.e(this.z1).c();
        embVar.c = this.Y0.get();
        F0(embVar, Integer.valueOf(i), false);
        this.J0.invalidate();
    }

    public final android.graphics.Bitmap s0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.wdb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c28.s0(java.util.ArrayList, boolean, boolean, boolean, boolean, wdb):android.graphics.Bitmap");
    }

    public void setBlurManager(rm0 rm0Var) {
        this.Y1 = rm0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.k2 != z) {
            this.k2 = z;
            if (z) {
                E0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            x18 x18Var = this.L0;
            if (i < x18Var.getChildCount()) {
                View childAt = x18Var.getChildAt(i);
                if (childAt instanceof q9b) {
                    ImageReceiver imageReceiver = ((q9b) childAt).z0;
                    l79 y = imageReceiver.y();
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
        if (z != this.S1) {
            this.S1 = z;
            e0();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.F1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.E1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.p2 && !this.o2) {
            this.j2 = true;
            n0(true);
            return;
        }
        if (this.o2) {
            k64 k64Var = this.D0;
            if (k64Var instanceof qrb) {
                this.I1.e = true;
                pl.G3(((qrb) k64Var).getEditText());
            }
        }
        K0(!this.o2 ? 1 : 0);
    }

    public final boolean t0() {
        if (!this.x0.a() && !this.j2) {
            return false;
        }
        return true;
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.I0.getParent();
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

    public final void u0(boolean z) {
        if (this.o2) {
            K0(0);
        }
        if (z) {
            s44 s44Var = this.n2;
            if (s44Var != null && s44Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.n2.getMeasuredHeight());
                ofFloat.addUpdateListener(new x08(this, (byte) 0));
                this.q2 = true;
                ofFloat.addListener(new q18(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
                return;
            }
            v0();
        }
    }

    @Override
    public final void updateColors() {
        this.y1.setColor(-15132391);
    }

    @Override
    public final int[] v(k64 k64Var) {
        int[] iArr = this.m2;
        iArr[0] = (int) k64Var.getPosition().x;
        iArr[1] = (int) k64Var.getPosition().y;
        return iArr;
    }

    public final void v0() {
        s44 s44Var;
        if (!this.o2 && (s44Var = this.n2) != null && s44Var.getVisibility() != 8) {
            this.n2.setVisibility(8);
        }
        int i = this.r2;
        this.r2 = 0;
        if (i != 0) {
            this.I1.a();
        }
    }

    @Override
    public final ac8 w() {
        return ac8.e(this.z1);
    }

    public final void x0(ac8 ac8Var, Integer num) {
        ac8Var.h(num.intValue(), true);
        ac8Var.g();
        setNewColor(num.intValue());
        this.q1.setSelectedColorIndex(ac8Var.d());
        this.N1 = null;
    }

    public final void y0(Integer num) {
        setNewColor(num.intValue());
        J0(false);
    }

    @Override
    public final void z() {
        O0(new f18(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final boolean z0() {
        if (this.W1) {
            if (this.T1.getReactionsWindow() != null && !this.T1.getReactionsWindow().r) {
                this.T1.b();
                return true;
            }
            P0(false);
            return true;
        } else if (this.v1) {
            J0(false);
            return true;
        } else if (this.o2) {
            u0(true);
            return true;
        } else if (!this.E0) {
            return false;
        } else {
            if (this.G0) {
                this.G0 = false;
                this.I1.b(true);
                return false;
            }
            E0(null, true);
            return true;
        }
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
