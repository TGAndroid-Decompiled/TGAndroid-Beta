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
public abstract class u58 extends qwa implements f48, f74, a48, owa, vlb {
    public int A0;
    public md9 A1;
    public float B0;
    public xc9 B1;
    public ValueAnimator C0;
    public float C1;
    public boolean D0;
    public boolean D1;
    public final x58 E0;
    public boolean E1;
    public final w64 F0;
    public cn0 F1;
    public final int G0;
    public final v10 G1;
    public BigInteger H0;
    public final olb H1;
    public TextView I0;
    public boolean I1;
    public TextView J0;
    public ObjectAnimator J1;
    public TextView K0;
    public boolean K1;
    public final g48 L0;
    public final td1 L1;
    public final c48 M0;
    public final iib M1;
    public final o48 N0;
    public final yl4 N1;
    public final ImageView O0;
    public final float[] O1;
    public final TextView P0;
    public j58 P1;
    public final TextView Q0;
    public boolean Q1;
    public final TextView R0;
    public boolean R1;
    public final Paint S0;
    public boolean S1;
    public final Paint T0;
    public final int[] T1;
    public float U0;
    public p54 U1;
    public boolean V0;
    public boolean V1;
    public pza W0;
    public boolean W1;
    public final e58 X0;
    public boolean X1;
    public final Paint Y0;
    public int Y1;
    public final Paint Z0;
    public boolean Z1;
    public final Paint a1;
    public int a2;
    public final s38 b0;
    public final pqb b1;
    public int b2;
    public final x38 c0;
    public boolean c1;
    public int c2;
    public final Bitmap d0;
    public pza d1;
    public boolean d2;
    public final kjc e0;
    public float e1;
    public final ur3 f0;
    public final Paint f1;
    public final nu6 g0;
    public final int g1;
    public boolean h0;
    public final gr5 h1;
    public kwa i0;
    public o8 i1;
    public boolean j0;
    public t58 j1;
    public h74 k0;
    public Rect k1;
    public boolean l0;
    public Runnable l1;
    public int m0;
    public Runnable m1;
    public boolean n0;
    public final ylb n1;
    public final boolean o0;
    public AnimatorSet o1;
    public final o58 p0;
    public final f58 p1;
    public final wb q0;
    public iib q1;
    public final d58 r0;
    public ArrayList r1;
    public final p58 s0;
    public int s1;
    public final FrameLayout t0;
    public int t1;
    public final q58 u0;
    public fp2 u1;
    public final d58 v0;
    public final boolean v1;
    public final FrameLayout w0;
    public final File w1;
    public h7 x0;
    public final boolean x1;
    public final View y0;
    public final boolean y1;
    public int z0;
    public boolean z1;

    public u58(Context context, boolean z, File file, boolean z2, boolean z3, ylb ylbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, iib iibVar, int i3, int i4, nu6 nu6Var, cn0 cn0Var, s83 s83Var, v10 v10Var, olb olbVar) {
        super(context, activity);
        gr5 gr5Var;
        cn0 cn0Var2;
        this.z0 = 0;
        this.A0 = -1;
        final dlb dlbVar = (dlb) this;
        w64 w64Var = new w64(dlbVar);
        this.F0 = w64Var;
        Paint paint = new Paint(1);
        this.S0 = paint;
        Paint paint2 = new Paint(1);
        this.T0 = paint2;
        this.Y0 = new Paint(1);
        this.Z0 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.a1 = paint3;
        pqb pqbVar = new pqb(1.0f, 0.016773745f, -1);
        this.b1 = pqbVar;
        this.f1 = new Paint(1);
        yl4 yl4Var = new yl4(dlbVar, (byte) 22);
        this.N1 = yl4Var;
        this.O1 = new float[2];
        this.R1 = false;
        this.T1 = new int[2];
        new jd7(dlbVar, (byte) 4);
        setDelegate(this);
        this.F1 = cn0Var;
        this.G1 = v10Var;
        this.v1 = z;
        this.w1 = file;
        this.x1 = z2;
        this.y1 = z3;
        this.n1 = ylbVar;
        this.s1 = i3;
        this.t1 = i4;
        this.H1 = olbVar;
        this.g1 = i;
        if (z2 && !z3 && iibVar != null && iibVar.L != null && !iibVar.v()) {
            this.M1 = iibVar;
            File file2 = iibVar.L;
            td1 td1Var = (file2 != null && file2.exists() && DictationAsr.K(i)) ? new td1(file2, yl4Var) : null;
            this.L1 = td1Var;
            if (td1Var != null) {
                td1Var.d = new t48(dlbVar, (byte) 0);
            }
        }
        gr5 gr5Var2 = new gr5(s83Var);
        this.h1 = gr5Var2;
        this.g0 = nu6Var;
        this.o0 = context instanceof BubbleActivity;
        tf8 e = tf8.e(i);
        e.i(0, true);
        pqbVar.a = e.c();
        pqbVar.c = e.i;
        ur3 ur3Var = new ur3("Paint", true);
        this.f0 = ur3Var;
        this.d0 = bitmap;
        this.G0 = i2;
        kjc kjcVar = new kjc();
        this.e0 = kjcVar;
        kjcVar.a = new ws6(dlbVar, (byte) 25);
        View view = new View(context);
        this.y0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        e68 e68Var = new e68(getPaintingSize(), null, i2, cn0Var);
        if (iibVar == null || !iibVar.u) {
            gr5Var = gr5Var2;
            cn0Var2 = cn0Var;
        } else {
            gr5Var = gr5Var2;
            cn0Var2 = null;
        }
        o58 o58Var = new o58(dlbVar, context, e68Var, bitmap, bitmap2, cn0Var2);
        this.p0 = o58Var;
        o58Var.setDelegate(new pd3(dlbVar, (byte) 25));
        o58Var.setUndoStore(kjcVar);
        o58Var.setQueue(ur3Var);
        o58Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, dlbVar);
        this.q0 = wbVar;
        wbVar.setVisibility(4);
        p58 p58Var = new p58(dlbVar, context, new xl4(dlbVar, (byte) 24));
        this.s0 = p58Var;
        this.q1 = iibVar;
        this.r1 = arrayList;
        if (this.s1 > 0 && this.t1 > 0) {
            B0();
        }
        p58Var.setVisibility(4);
        this.r0 = new d58(dlbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.t0 = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), bm.M(12.0f), bm.M(4.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, l3f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.O0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(gyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dlb dlbVar2 = dlbVar;
                switch (b) {
                    case 0:
                        if (dlbVar2.c1) {
                            dlbVar2.C0(false);
                            return;
                        } else if (dlbVar2.V1) {
                            dlbVar2.m0(true);
                            return;
                        } else if (dlbVar2.l0) {
                            dlbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = dlbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        dlbVar2.e0.c();
                        return;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        return;
                    default:
                        dlbVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, l3f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(gyb.c0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131746909, null));
        linearLayout.addView(jo4.k(context, 2131232558), l3f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, l3f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 12));
        frameLayout.addView(linearLayout, l3f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.P0 = textView2;
        textView2.setBackground(gyb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(ki6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dlb dlbVar2 = dlbVar;
                switch (b) {
                    case 0:
                        if (dlbVar2.c1) {
                            dlbVar2.C0(false);
                            return;
                        } else if (dlbVar2.V1) {
                            dlbVar2.m0(true);
                            return;
                        } else if (dlbVar2.l0) {
                            dlbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = dlbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        dlbVar2.e0.c();
                        return;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        return;
                    default:
                        dlbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = ft8.l(frameLayout, textView2, l3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Q0 = l;
        l.setBackground(gyb.c0(822083583, 7, -1));
        l.setText(ki6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dlb dlbVar2 = dlbVar;
                switch (b) {
                    case 0:
                        if (dlbVar2.c1) {
                            dlbVar2.C0(false);
                            return;
                        } else if (dlbVar2.V1) {
                            dlbVar2.m0(true);
                            return;
                        } else if (dlbVar2.l0) {
                            dlbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = dlbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        dlbVar2.e0.c();
                        return;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        return;
                    default:
                        dlbVar2.x0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = ft8.l(frameLayout, l, l3f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.R0 = l2;
        l2.setBackground(gyb.c0(822083583, 7, -1));
        l2.setText(ki6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dlb dlbVar2 = dlbVar;
                switch (b) {
                    case 0:
                        if (dlbVar2.c1) {
                            dlbVar2.C0(false);
                            return;
                        } else if (dlbVar2.V1) {
                            dlbVar2.m0(true);
                            return;
                        } else if (dlbVar2.l0) {
                            dlbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = dlbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        dlbVar2.e0.c();
                        return;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        return;
                    default:
                        dlbVar2.x0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, l3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        q58 q58Var = new q58(dlbVar, context, e);
        this.u0 = q58Var;
        q58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        q58Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(q58Var, l3f.e(-1, 104, 80));
        g48 g48Var = new g48(context, (iibVar == null || iibVar.v() || iibVar.u || cn0Var == null) ? false : true);
        this.L0 = g48Var;
        g48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        g48Var.setDelegate(this);
        g48Var.setSelectedIndex(1);
        q58Var.addView(g48Var, l3f.c(48.0f, -1));
        c48 c48Var = new c48(context);
        this.M0 = c48Var;
        c48Var.setPadding(bm.M(16.0f), 0, bm.M(8.0f), 0);
        c48Var.setVisibility(8);
        c48Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                dlb dlbVar2 = dlbVar;
                switch (b) {
                    case 0:
                        pqb pqbVar2 = dlbVar2.b1;
                        dlbVar2.z0(pqbVar2);
                        tf8.e(i5).j(pqbVar2.c);
                        return;
                    default:
                        dlbVar2.M0.setTypeface(tf8.e(i5).j);
                        return;
                }
            }
        });
        c48Var.setAlignment(tf8.e(i).g);
        q58Var.addView(c48Var, l3f.c(48.0f, -1));
        d58 d58Var = new d58(dlbVar, context, (byte) 0);
        this.v0 = d58Var;
        addView(d58Var, l3f.c(-1.0f, -1));
        o48 o48Var = new o48(context);
        this.N0 = o48Var;
        o48Var.setVisibility(8);
        o48Var.setOnItemClickListener(new al4(dlbVar, (byte) 16));
        c48Var.setTypefaceListView(o48Var);
        d58Var.addView(o48Var, l3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(gyb.u0(gyb.A8, gr5Var));
        e58 e58Var = new e58(dlbVar, context);
        this.X0 = e58Var;
        e58Var.setVisibility(8);
        e58Var.setColorPalette(tf8.e(i));
        e58Var.setColorListener(new dx(dlbVar, (byte) 11));
        q58Var.addView(e58Var, l3f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        s38 s38Var = new s38(context);
        this.b0 = s38Var;
        s38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        s38Var.setBackground(gyb.c0(1090519039, 1, -1));
        q58Var.addView(s38Var, l3f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        s38Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dlb dlbVar2 = dlbVar;
                switch (b) {
                    case 0:
                        if (dlbVar2.c1) {
                            dlbVar2.C0(false);
                            return;
                        } else if (dlbVar2.V1) {
                            dlbVar2.m0(true);
                            return;
                        } else if (dlbVar2.l0) {
                            dlbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = dlbVar2.m1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        o58 o58Var2 = dlbVar2.p0;
                        if (o58Var2 != null && (o58Var2.getCurrentBrush() instanceof d21)) {
                            o58Var2.b();
                            dlbVar2.L0.setSelectedIndex(1);
                            dlbVar2.s((e21) e21.a.get(0));
                            return;
                        }
                        dlbVar2.e0.c();
                        return;
                    case 2:
                        o58 o58Var3 = dlbVar2.p0;
                        kjc kjcVar2 = dlbVar2.e0;
                        if (kjcVar2.a()) {
                            if (o58Var3 != null && (o58Var3.getCurrentBrush() instanceof d21)) {
                                o58Var3.b();
                                dlbVar2.L0.setSelectedIndex(1);
                                dlbVar2.s((e21) e21.a.get(0));
                            }
                            if (o58Var3 != null) {
                                o58Var3.a();
                            }
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            dlbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        h74 h74Var = dlbVar2.k0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (dlbVar2.V1) {
                            dlbVar2.m0(false);
                        }
                        dlbVar2.v0(dlbVar2.k0);
                        dlbVar2.x0(null, true);
                        return;
                    default:
                        dlbVar2.x0(null, true);
                        return;
                }
            }
        });
        x38 x38Var = new x38(context);
        this.c0 = x38Var;
        x38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        x38Var.setBackground(gyb.c0(1090519039, 1, -1));
        x38Var.setOnClickListener(new wx4(dlbVar, context, e, (byte) 13));
        q58Var.addView(x38Var, l3f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        x58 x58Var = new x58(context);
        this.E0 = x58Var;
        x58Var.setColorSwatch(pqbVar);
        x58Var.setRenderView(o58Var);
        x58Var.setValueOverride(w64Var);
        pqbVar.c = w64Var.get();
        x58Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                dlb dlbVar2 = dlbVar;
                switch (b) {
                    case 0:
                        pqb pqbVar2 = dlbVar2.b1;
                        dlbVar2.z0(pqbVar2);
                        tf8.e(i5).j(pqbVar2.c);
                        return;
                    default:
                        dlbVar2.M0.setTypeface(tf8.e(i5).j);
                        return;
                }
            }
        });
        addView(x58Var, l3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.w0 = frameLayout2;
        addView(frameLayout2, l3f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(2.0f));
        y0(pqbVar, null, false);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.p1 = new f58(dlbVar, ylbVar, new o85(dlbVar, ylbVar, (byte) 18));
        b04.y1 = 1;
    }

    public static void A0(awb awbVar, int i) {
        int i2;
        awbVar.setAlign(i);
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
        awbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = ki6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        awbVar.getEditText().setTextAlignment(i3);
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

    private kwa getPaintingSize() {
        kwa kwaVar = this.i0;
        if (kwaVar != null) {
            return kwaVar;
        }
        kwa kwaVar2 = new kwa(1080.0f, 1920.0f);
        this.i0 = kwaVar2;
        return kwaVar2;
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
            p58 p58Var = this.s0;
            if (i < p58Var.getChildCount()) {
                View childAt = p58Var.getChildAt(i);
                if (childAt instanceof wdb) {
                    ImageReceiver imageReceiver = ((wdb) childAt).z0;
                    gb9 y = imageReceiver.y();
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
        pqb pqbVar = this.b1;
        int i2 = pqbVar.a;
        pqbVar.a = i;
        y0(pqbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.m0 = i;
        h74 h74Var = this.k0;
        if (h74Var instanceof awb) {
            ((awb) h74Var).setType(i);
        }
        tf8 e = tf8.e(this.g1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.M0.e(i, true);
    }

    public void setTextWeightRange(h74 h74Var) {
        boolean z = h74Var instanceof yd1;
        x58 x58Var = this.E0;
        if (z) {
            x58Var.b(0.3f, 1.1f);
        } else {
            x58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.x0 = h7Var;
        h7Var.setClipToPadding(false);
        this.x0.setOrientation(0);
        this.u0.addView(this.x0, l3f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.I0 = textView;
        textView.setText(ki6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.I0;
        int i = gyb.c6;
        gr5 gr5Var = this.h1;
        izb.R(textView2, gyb.c0(gyb.u0(i, gr5Var), 7, -1), null, izb.M(i), gr5Var);
        this.I0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.I0.setTextColor(-1);
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(bm.o());
        this.I0.setSingleLine();
        this.I0.setOnClickListener(new View.OnClickListener(this) {
            public final u58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u58 u58Var = this.b;
                switch (b) {
                    case 0:
                        u58Var.t0();
                        return;
                    case 1:
                        u58Var.L0(2);
                        if (!(u58Var.k0 instanceof awb)) {
                            u58Var.Q1 = true;
                            u58Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (u58Var.l0) {
                            u58Var.x0(null, true);
                            return;
                        } else {
                            u58Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.x0.addView(this.I0, l3f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.J0 = textView3;
        textView3.setText(ki6.M0(2131746918, null).toUpperCase());
        izb.R(this.J0, gyb.c0(gyb.u0(i, gr5Var), 7, -1), null, izb.M(i), gr5Var);
        this.J0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final u58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u58 u58Var = this.b;
                switch (b) {
                    case 0:
                        u58Var.t0();
                        return;
                    case 1:
                        u58Var.L0(2);
                        if (!(u58Var.k0 instanceof awb)) {
                            u58Var.Q1 = true;
                            u58Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (u58Var.l0) {
                            u58Var.x0(null, true);
                            return;
                        } else {
                            u58Var.L0(0);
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
        this.x0.addView(this.J0, l3f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.K0 = textView4;
        textView4.setText(ki6.M0(2131746917, null).toUpperCase());
        izb.R(this.K0, gyb.c0(gyb.u0(i, gr5Var), 7, -1), null, izb.M(i), gr5Var);
        this.K0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.K0.setTextColor(-1);
        this.K0.setTextSize(1, 14.0f);
        this.K0.setGravity(1);
        this.K0.setTypeface(bm.o());
        this.K0.setAlpha(0.6f);
        this.K0.setSingleLine();
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final u58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u58 u58Var = this.b;
                switch (b) {
                    case 0:
                        u58Var.t0();
                        return;
                    case 1:
                        u58Var.L0(2);
                        if (!(u58Var.k0 instanceof awb)) {
                            u58Var.Q1 = true;
                            u58Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (u58Var.l0) {
                            u58Var.x0(null, true);
                            return;
                        } else {
                            u58Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.x0.addView(this.K0, l3f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(h74 h74Var) {
        I0(false);
        G0(h74Var);
    }

    public final void B0() {
        int i;
        zoc zocVar;
        float f;
        h74 h74Var;
        h74 h74Var2;
        oy3[] oy3VarArr;
        h74 h74Var3;
        ArrayList arrayList = this.r1;
        if (arrayList != null) {
            iib iibVar = this.q1;
            this.q1 = null;
            this.r1 = null;
            int size = arrayList.size();
            boolean z = false;
            yd1 yd1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.s0;
                if (i2 < size) {
                    zoc zocVar2 = (zoc) arrayList.get(i2);
                    byte b = zocVar2.a;
                    if (b == 11) {
                        if (yd1Var != null) {
                            yd1Var.u(zocVar2.V, zocVar2.W, zocVar2.j, zocVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            yd1 Y = Y();
                            Y.setType(zocVar2.b);
                            Y.setTypeface(zocVar2.n);
                            Y.setBaseFontSize(zocVar2.m);
                            A0(Y, zocVar2.p);
                            pqb swatch = Y.getSwatch();
                            swatch.a = zocVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(zocVar2.V, zocVar2.W, zocVar2.j, zocVar2.X);
                            f = 1.0f;
                            i = i2;
                            yd1Var = Y;
                            h74Var3 = Y;
                            zocVar = zocVar2;
                            h74Var = h74Var3;
                        }
                    } else if (b == 0) {
                        m58 e0 = e0(zocVar2.C, zocVar2.B);
                        if ((zocVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = zocVar2.q;
                        layoutParams.height = zocVar2.r;
                        f = 1.0f;
                        i = i2;
                        h74Var3 = e0;
                        zocVar = zocVar2;
                        h74Var = h74Var3;
                    } else {
                        if (b == 1) {
                            awb f0 = f0(z);
                            f0.setType(zocVar2.b);
                            f0.setTypeface(zocVar2.n);
                            f0.setBaseFontSize(zocVar2.m);
                            SpannableString spannableString = new SpannableString(zocVar2.j);
                            ArrayList arrayList2 = zocVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                yoc yocVar = (yoc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                bn bnVar = new bn(yocVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = yocVar.offset;
                                spannableString.setSpan(bnVar, i4, yocVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = ry3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (oy3VarArr = (oy3[]) ((Spanned) m).getSpans(0, m.length(), oy3.class)) != null) {
                                for (oy3 oy3Var : oy3VarArr) {
                                    oy3Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, zocVar2.p);
                            pqb swatch2 = f0.getSwatch();
                            swatch2.a = zocVar2.l;
                            f0.setSwatch(swatch2);
                            h74Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                oi8 b0 = b0(zocVar2.j, false);
                                b0.J0 = zocVar2.u;
                                b0.D0 = false;
                                if ((zocVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((zocVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = zocVar2.q;
                                layoutParams2.height = zocVar2.r;
                                h74Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = iibVar.v;
                                boolean z2 = iibVar.K;
                                this.Q1 = true;
                                f = 1.0f;
                                zocVar = zocVar2;
                                h74 l58Var = new l58(this, getContext(), V(), arrayList5, this.F1, z2, this.G1);
                                l58Var.setDelegate(this);
                                r15.addView(l58Var);
                                W();
                                if (zocVar.q > 0 && zocVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = l58Var.getLayoutParams();
                                    layoutParams3.width = zocVar.q;
                                    layoutParams3.height = zocVar.r;
                                }
                                h74Var = l58Var;
                            } else {
                                zocVar = zocVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    pk6 a0 = a0(zocVar.O, zocVar.N);
                                    int i5 = zocVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(zocVar.b);
                                    h74Var = a0;
                                } else {
                                    if (b == 8) {
                                        y7d y7dVar = zocVar.P;
                                        if (y7dVar != null) {
                                            b8d g0 = g0(y7dVar);
                                            int i6 = zocVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(zocVar.b);
                                            h74Var = g0;
                                        }
                                    } else if (b == 7) {
                                        ld6 Z = Z(zocVar.a0);
                                        ad6 ad6Var = Z.s0;
                                        int i7 = zocVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = ad6Var.e();
                                        int i8 = ad6Var.h;
                                        int i9 = ad6Var.f;
                                        if (e) {
                                            ad6Var.setPreviewType(zocVar.b);
                                        }
                                        byte b2 = zocVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            ad6Var.d();
                                            zocVar.q = ((int) Math.ceil(ad6Var.b0)) + i9 + i9;
                                            zocVar.r = ((int) Math.ceil(ad6Var.c0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.t1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            h74Var = Z;
                                        }
                                    } else if (b == 4) {
                                        xc9 c0 = c0(false);
                                        c0.s(ae9.d(zocVar.N.reaction), false);
                                        if (zocVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        h74Var = c0;
                                        if (zocVar.N.dark) {
                                            c0.q(false);
                                            h74Var = c0;
                                        }
                                    } else if (b == 5 && iibVar.o0 != null) {
                                        qy9 d0 = d0(iibVar.p0, false);
                                        zlb zlbVar = ((dlb) this).f2;
                                        olb olbVar = zlbVar.Y0;
                                        if (olbVar != null) {
                                            olbVar.x = d0;
                                            xpc xpcVar = olbVar.y;
                                            if (xpcVar != null) {
                                                xpcVar.z0(d0.w0);
                                            }
                                        }
                                        plb plbVar = zlbVar.d1;
                                        if (plbVar != null) {
                                            plbVar.setHasRoundVideo(true);
                                        }
                                        h74Var = d0;
                                        if ((zocVar.b & 2) != 0) {
                                            boolean z3 = !d0.t0;
                                            d0.t0 = z3;
                                            d0.u0.f(z3, true);
                                            d0.invalidate();
                                            h74Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        zocVar = zocVar2;
                        f = 1.0f;
                        h74Var = h74Var2;
                    }
                    h74Var.setX((zocVar.c * this.s1) - (((f - zocVar.v) * zocVar.q) / 2.0f));
                    h74Var.setY((zocVar.d * this.t1) - (((f - zocVar.v) * zocVar.r) / 2.0f));
                    h74Var.setPosition(new PointF((zocVar.q / 2.0f) + h74Var.getX(), (zocVar.r / 2.0f) + h74Var.getY()));
                    h74Var.setScale(zocVar.v);
                    h74Var.setRotation((float) (((-zocVar.e) / 3.141592653589793d) * 180.0d));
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
            pza pzaVar = this.d1;
            if (pzaVar != null) {
                pzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            pza pzaVar2 = new pza(new vo4(f));
            this.d1 = pzaVar2;
            qza qzaVar = new qza();
            if (!z) {
                f2 = 0.0f;
            }
            qzaVar.i = f2;
            qzaVar.b(1250.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
            if (!this.p1.c() && this.Y1 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.u0.getTranslationY();
            final float alpha = this.c0.getAlpha();
            final ViewGroup barView = getBarView();
            this.d1.b(new rv3() {
                @Override
                public final void a(pza pzaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    u58 u58Var = u58.this;
                    q58 q58Var = u58Var.u0;
                    float f6 = f3 / 1000.0f;
                    u58Var.e1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(u58Var.e1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(u58Var.e1, 0.25f) / 0.25f));
                    e58 e58Var = u58Var.X0;
                    float f9 = u58Var.e1;
                    boolean z3 = z;
                    e58Var.I1(z3, f9);
                    x38 x38Var = u58Var.c0;
                    x38Var.setProgress(u58Var.e1);
                    s38 s38Var = u58Var.b0;
                    s38Var.setProgress(u58Var.e1);
                    u58Var.x0.setTranslationY(bm.M(32.0f) * u58Var.e1);
                    AnimatorSet animatorSet = u58Var.o1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = u58Var.e1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        x38Var.setAlpha(bm.U1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        s38Var.setAlpha(bm.U1(f11, f7, f10));
                        float M = bm.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        q58Var.setTranslationY(translationY - (M * i));
                    }
                    q58Var.invalidate();
                    if (viewGroup == u58Var.M0) {
                        u58Var.v0.invalidate();
                    }
                }
            });
            this.d1.a(new s48(this, z, (byte) 0));
            this.d1.h();
            if (z) {
                e58 e58Var = this.X0;
                e58Var.setVisibility(0);
                e58Var.setSelectedColorIndex(tf8.e(this.g1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        c48 c48Var = this.M0;
        f58 f58Var = this.p1;
        if (i == 1) {
            p54 p54Var = this.U1;
            if (p54Var != null && p54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p54 p54Var2 = this.U1;
            ylb ylbVar = this.n1;
            if (p54Var2 != null && p54Var2.d1 != ilc.t0) {
                ylbVar.removeView(p54Var2);
                p54Var2 = null;
                this.U1 = null;
            }
            if (p54Var2 == null) {
                p54 p54Var3 = new p54(null, true, false, false, getContext(), false, null, null, true, this.h1, false, false);
                this.U1 = p54Var3;
                p54Var3.x2 = false;
                p54Var3.V0 = true;
                p54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.U1.setForseMultiwindowLayout(true);
                }
                this.U1.setDelegate(new n58(this));
                ylbVar.addView(this.U1);
            }
            this.U1.setVisibility(0);
            this.V1 = true;
            p54 p54Var4 = this.U1;
            if (this.a2 <= 0) {
                if (bm.R1()) {
                    this.a2 = bm.M(150.0f);
                } else {
                    this.a2 = oj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.b2;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.b2 = i2;
                } else {
                    i2 = oj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.b2 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.a2;
            }
            int paddingUnderContainer = ylbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            p54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                h74 h74Var = this.k0;
                if (h74Var instanceof awb) {
                    bm.w1(((awb) h74Var).getEditText());
                }
            }
            this.Y1 = paddingUnderContainer;
            f58Var.a();
            requestLayout();
            p02 emojiButton = c48Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            if (!z) {
                if (this.W1) {
                    this.Z1 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y1, 0.0f);
                    ofFloat.addUpdateListener(new p48(this, (byte) 1));
                    ofFloat.addListener(new i58(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            p02 emojiButton2 = c48Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(n02.e, true);
            }
            p54 p54Var5 = this.U1;
            if (p54Var5 != null) {
                this.V1 = false;
                if (bm.D || bm.E) {
                    p54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.Y1 = 0;
                f58Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(ld6 ld6Var) {
        xib xibVar = new xib(getContext(), this.h1, this.H1, new o85(this, ld6Var, (byte) 20));
        if (ld6Var != null) {
            zc6 zc6Var = ld6Var.w0;
            xibVar.T1 = true;
            ax3 ax3Var = xibVar.Q1;
            ax3 ax3Var2 = xibVar.P1;
            if (zc6Var != null) {
                xibVar.X1 = zc6Var.d;
                xibVar.Y1 = false;
                ax3Var2.setText(zc6Var.c);
                ax3Var.setText(zc6Var.b);
                xibVar.d2 = !TextUtils.isEmpty(zc6Var.b);
                xibVar.e2 = zc6Var.f;
                xibVar.f2 = zc6Var.e;
            } else {
                ax3Var2.setText("");
                ax3Var.setText("");
                xibVar.e2 = true;
                xibVar.f2 = false;
            }
            String M0 = ki6.M0(2131744198, null);
            o61 o61Var = xibVar.S1;
            o61Var.i(M0, false, true);
            ha4 ha4Var = xibVar.O1;
            if (ha4Var != null) {
                ha4Var.O(false);
            }
            o61Var.setEnabled(xibVar.V0(ax3Var2.getText().toString()));
            xibVar.T1 = false;
        }
        xibVar.setOnDismissListener(new c58(this, (byte) 1));
        xibVar.show();
        s0(true);
    }

    public final void F0(pk6 pk6Var, vmc vmcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        b32 b32Var = new b32(getContext(), new k58(this, vmcVar), false, true, false, this.h1);
        b32Var.d3 = new wuf((byte) 22);
        v12 v12Var = b32Var.B2;
        if (pk6Var != null && (messageMedia = pk6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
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
        b32Var.setOnDismissListener(new c58(this, (byte) 0));
        b32Var.v0();
        b32Var.show();
    }

    public final void G0(h74 h74Var) {
        if (h74Var instanceof na7) {
            o8 o8Var = this.i1;
            if (o8Var != null && o8Var.isShowing()) {
                this.i1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.T1;
        h74Var.getLocationInWindow(iArr);
        float scaleX = h74Var.getScaleX() * h74Var.getWidth();
        p58 p58Var = this.s0;
        float scaleX2 = p58Var.getScaleX() * scaleX;
        float scaleY = h74Var.getScaleY();
        float scaleY2 = p58Var.getScaleY() * scaleY * h74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new w48(this, h74Var, (byte) 1), this, 51, i, i2 - bm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, u58 u58Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.i1;
        if (o8Var != null && o8Var.isShowing()) {
            this.i1.d(true);
            return;
        }
        if (this.j1 == null) {
            this.k1 = new Rect();
            t58 t58Var = new t58(this, getContext());
            this.j1 = t58Var;
            t58Var.setAnimationEnabled(true);
            this.j1.setOnTouchListener(new c7(this, (byte) 12));
            this.j1.setDispatchKeyEventListener(new y48(this));
            this.j1.setShownFromBottom(true);
        }
        t58 t58Var2 = this.j1;
        t58Var2.a0 = z;
        t58Var2.d();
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
        this.i1.showAtLocation(u58Var, i, measuredWidth, measuredHeight);
        o8.i(this.j1);
        Drawable mutate = getContext().getResources().getDrawable(2131232592).mutate();
        t58 t58Var3 = this.j1;
        if (z) {
            t58Var3.setBackgroundDrawable(new fn0(new gn0(this.F1, t58Var3, 5, false), measuredWidth, measuredHeight, mutate, bm.O(8.3f)));
            return;
        }
        t58Var3.setBackgroundDrawable(mutate);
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
                    ofFloat.addUpdateListener(new p48(this, (byte) 2));
                    ofFloat.addListener(new gj4((byte) 17, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(f73.g);
                    ofFloat.start();
                    return;
                }
                this.B1 = null;
                if (this.A1.getReactionsWindow() != null) {
                    this.A1.getReactionsWindow().e();
                }
                this.A1.animate().alpha(0.0f).setDuration(150L).setListener(new i58(this, (byte) 0)).start();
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
            pza pzaVar = this.W0;
            if (pzaVar != null) {
                pzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            pza pzaVar2 = new pza(new vo4(f));
            this.W0 = pzaVar2;
            qza qzaVar = new qza();
            if (!z) {
                f2 = 0.0f;
            }
            qzaVar.i = f2;
            qzaVar.b(1250.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
            if (z) {
                o48 o48Var = this.N0;
                o48Var.setAlpha(0.0f);
                o48Var.setVisibility(0);
            }
            this.W0.b(new p20(this, (byte) 8));
            this.W0.a(new s48(this, z, (byte) 1));
            this.W0.h();
        }
    }

    public final PointF K0(h74 h74Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            f3 = 200.0f / nu6Var.c;
        }
        float f4 = 0.2f;
        if (h74Var != null) {
            PointF position = h74Var.getPosition();
            float min = Math.min(h74Var.getHeight(), h74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (nu6Var != null) {
            f5 = 100.0f / nu6Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                p58 p58Var = this.s0;
                if (i2 >= p58Var.getChildCount()) {
                    break;
                }
                View childAt = p58Var.getChildAt(i2);
                if ((childAt instanceof h74) && !(childAt instanceof na7)) {
                    PointF position2 = ((h74) childAt).getPosition();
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
            tf8 e = tf8.e(i3);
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
            int c = tf8.e(i3).c();
            pqb pqbVar = this.b1;
            pqbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.K1 = z2;
            y0(pqbVar, null, false);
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
                oj7.d1().edit().putInt("kbd_height_land3", this.b2).commit();
            } else {
                this.a2 = i;
                oj7.d1().edit().putInt("kbd_height", this.a2).commit();
            }
        }
        boolean z4 = this.V1;
        f58 f58Var = this.p1;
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
                f58Var.a();
                requestLayout();
            }
        }
        if (this.c2 == i && this.d2 == z) {
            return;
        }
        this.c2 = i;
        this.d2 = z;
        boolean z5 = this.W1;
        h74 h74Var = this.k0;
        if (h74Var instanceof awb) {
            if (((awb) h74Var).getEditText().isFocused() && f58Var.c()) {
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
            f58Var.a();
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
        f58 f58Var = this.p1;
        c48 c48Var = this.M0;
        if (c48Var != null) {
            if (f58Var.c()) {
                c48Var.a(2131231519);
            } else if (this.V1) {
                c48Var.a(2131231511);
            } else {
                c48Var.a(2131232052);
            }
        }
        if (!f58Var.c() && !this.V1) {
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
        h74 h74Var;
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.p0.getParent();
        if (view == null) {
            return;
        }
        f58 f58Var = this.p1;
        if (((f58Var.c() && !f58Var.d) || this.Y1 > 0) && (h74Var = this.k0) != null) {
            f = view.getScaleY() * (-(h74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u58.O0():void");
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new k28(this, view, (byte) 1)).start();
    }

    public final PointF V() {
        p58 p58Var = this.s0;
        int measuredWidth = p58Var.getMeasuredWidth();
        int measuredHeight = p58Var.getMeasuredHeight();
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
        p58 p58Var = this.s0;
        boolean z2 = true;
        if (!z && !this.z1) {
            int i = 0;
            loop0: while (true) {
                if (i < p58Var.getChildCount()) {
                    View childAt = p58Var.getChildAt(i);
                    boolean z3 = childAt instanceof awb;
                    int i2 = this.g1;
                    if (z3) {
                        CharSequence text = ((awb) childAt).getText();
                        if (text instanceof Spanned) {
                            for (bn bnVar : (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) {
                                TLRPC.Document document = bnVar.document;
                                if (document == null) {
                                    document = qm.e(i2, bnVar.getDocumentId());
                                }
                                if (document != null) {
                                    qm.g(i2).e(document);
                                }
                                xf4.H(i2);
                                if (iib.u(document, xf4.L(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof wdb) {
                        TLRPC.Document sticker = ((wdb) childAt).getSticker();
                        xf4.H(i2);
                        if (iib.u(sticker, xf4.L(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof qy9) {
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
        for (int i3 = 0; i3 < p58Var.getChildCount(); i3++) {
            View childAt2 = p58Var.getChildAt(i3);
            if (childAt2 instanceof h74) {
                ((h74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        izb.X(textView, gyb.y8, this.h1);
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
        kwa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new pqb(1.0f, this.b1.c, -1));
        float f = paintingSize.a / 9.0f;
        x48 x48Var = new x48(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = x48Var;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth(this.s1 - bm.M(32.0f));
        yd1Var.setTypeface(tf8.e(this.g1).j);
        yd1Var.setType(3);
        td1 td1Var = this.L1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final yl4 yl4Var = this.N1;
            Objects.requireNonNull(yl4Var);
            yd1Var.setPositionProvider(new ws6(yl4Var, (byte) 26));
            yd1Var.setOnEditing(new cnc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            yl4Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            yl4Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            yd1Var.setOnSeek(new cnc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            yl4Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            yl4Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.s0.addView(yd1Var, l3f.c(-2.0f, -2));
        A0(yd1Var, 1);
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            yd1Var.j(1.0f / nu6Var.c);
            yd1Var.f(-(nu6Var.k + nu6Var.d));
        }
        return yd1Var;
    }

    public final ld6 Z(zc6 zc6Var) {
        int measuredWidth;
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        p58 p58Var = this.s0;
        if (p58Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.s1;
        } else {
            measuredWidth = p58Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        ld6 ld6Var = new ld6(getContext(), K0, this.g1, zc6Var, f / 360.0f, M);
        if (K0.x == p58Var.getMeasuredWidth() / 2.0f) {
            ld6Var.setStickyX(2);
        }
        if (K0.y == p58Var.getMeasuredHeight() / 2.0f) {
            ld6Var.setStickyY(2);
        }
        pqb pqbVar = this.b1;
        if (pqbVar != null && (i = pqbVar.a) != -47814) {
            ld6Var.setColor(i);
        }
        ld6Var.setDelegate(this);
        ld6Var.setMaxWidth(M);
        p58Var.addView(ld6Var, l3f.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            ld6Var.j(1.0f / nu6Var.c);
            ld6Var.f(-(nu6Var.k + nu6Var.d));
        }
        return ld6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final pk6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        p58 p58Var = this.s0;
        if (p58Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.s1;
        } else {
            measuredWidth = p58Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        pk6 pk6Var = new pk6(getContext(), K0, this.g1, messageMedia, mediaArea, f / 240.0f, M);
        if (K0.x == p58Var.getMeasuredWidth() / 2.0f) {
            pk6Var.setStickyX(2);
        }
        if (K0.y == p58Var.getMeasuredHeight() / 2.0f) {
            pk6Var.setStickyY(2);
        }
        pqb pqbVar = this.b1;
        if (pqbVar != null && (i = pqbVar.a) != -47814) {
            pk6Var.setColor(i);
        }
        pk6Var.setDelegate(this);
        pk6Var.setMaxWidth(M);
        p58Var.addView(pk6Var, l3f.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            pk6Var.j(1.0f / nu6Var.c);
            pk6Var.f(-(nu6Var.k + nu6Var.d));
        }
        return pk6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A8));
        hashSet.add(Integer.valueOf(gyb.b5));
        hashSet.add(Integer.valueOf(gyb.d5));
        hashSet.add(Integer.valueOf(gyb.l5));
        hashSet.add(Integer.valueOf(gyb.tf));
        hashSet.add(Integer.valueOf(gyb.wf));
        hashSet.add(Integer.valueOf(gyb.zf));
        hashSet.add(Integer.valueOf(gyb.Df));
        hashSet.add(Integer.valueOf(gyb.yf));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.vi));
        hashSet.add(Integer.valueOf(gyb.oi));
        hashSet.add(Integer.valueOf(gyb.ni));
        hashSet.add(Integer.valueOf(gyb.pi));
        hashSet.add(Integer.valueOf(gyb.qi));
        hashSet.add(Integer.valueOf(gyb.vf));
        hashSet.add(Integer.valueOf(gyb.uf));
        hashSet.add(Integer.valueOf(gyb.U6));
    }

    @Override
    public final void b() {
        setTextType((this.m0 + 1) % 4);
    }

    public final oi8 b0(String str, boolean z) {
        float f;
        kwa kwaVar;
        this.Q1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            cg4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        p58 p58Var = this.s0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.s1, p58Var.getMeasuredWidth()) * 0.5d);
            kwaVar = new kwa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.t1, p58Var.getMeasuredHeight()) * 0.5d);
            kwaVar = new kwa(f * floor2, floor2);
        }
        kwa kwaVar2 = kwaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = kwaVar2.a;
            kwaVar2.a = kwaVar2.b;
            kwaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        oi8 oi8Var = new oi8(context, V, kwaVar2, str, intValue);
        oi8Var.setDelegate(this);
        p58Var.addView(oi8Var);
        W();
        return oi8Var;
    }

    @Override
    public final void c(int i) {
        h74 h74Var = this.k0;
        if (h74Var instanceof awb) {
            A0((awb) h74Var, i);
            tf8 e = tf8.e(this.g1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final xc9 c0(boolean z) {
        String str;
        kwa kwaVar = new kwa(bm.M(106.0f), bm.M(106.0f));
        PointF V = V();
        p58 p58Var = this.s0;
        if (p58Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < p58Var.getChildCount(); i++) {
                    View childAt = p58Var.getChildAt(i);
                    if (p4f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < bm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (p58Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (p58Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, p58Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, p58Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? h74Var = new h74(getContext(), V);
        h74Var.t0 = new gkb(h74Var);
        h74Var.u0 = new gkb(h74Var);
        h74Var.v0 = new uc9(h74Var);
        h74Var.w0 = new uc9(h74Var);
        gn gnVar = new gn((View) h74Var);
        h74Var.y0 = gnVar;
        gn gnVar2 = new gn((View) h74Var);
        h74Var.z0 = gnVar2;
        h74Var.B0 = 1.0f;
        h74Var.s0 = kwaVar;
        gnVar2.e(true, 1.0f);
        gnVar.e(true, 1.0f);
        ArrayList arrayList = sy6.d0(ilc.t0).h;
        uc9 uc9Var = h74Var.v0;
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
        ae9 b = ae9.b(str);
        h74Var.x0 = b;
        uc9Var.e(b);
        h74Var.k();
        h74Var.setDelegate(this);
        p58Var.addView(h74Var);
        W();
        if (z) {
            u0(h74Var);
            w0(h74Var);
        }
        return h74Var;
    }

    public final qy9 d0(String str, boolean z) {
        float f;
        this.Q1 = true;
        this.S1 = true;
        h0();
        p58 p58Var = this.s0;
        int measuredWidth = p58Var.getMeasuredWidth();
        p58Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.s1;
        }
        float floor = (float) Math.floor(0.43f * f);
        kwa kwaVar = new kwa(floor, floor);
        qy9 qy9Var = new qy9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - bm.M(16.0f), (kwaVar.b / 2.0f) + bm.M(72.0f)), kwaVar, str);
        qy9Var.setDelegate(this);
        p58Var.addView(qy9Var);
        W();
        if (z) {
            u0(qy9Var);
            post(new z48(this, qy9Var, (byte) 0));
        }
        this.S1 = false;
        return qy9Var;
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
        nu6 nu6Var;
        int i = 0;
        if ((view == this.p0 || view == this.q0 || view == this.s0 || view == this.r0) && (nu6Var = this.g0) != null) {
            canvas.save();
            if (!this.o0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = nu6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * nu6Var.e)) / nu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * nu6Var.f)) / nu6Var.c);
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

    public final m58 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            f = -(nu6Var.k + nu6Var.d);
            f2 = 0.75f / nu6Var.c;
        } else {
            f = 0.0f;
        }
        l56 l56Var = new l56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? wdbVar = new wdb(context, l56Var.a, l56Var.c, l56Var.b, new kwa(floor, floor), document, obj);
        boolean D4 = db7.D4(document);
        ImageReceiver imageReceiver = wdbVar.z0;
        if (D4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        wdbVar.setDelegate(this);
        this.s0.addView(wdbVar);
        W();
        return wdbVar;
    }

    public final awb f0(boolean z) {
        kwa paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        awb awbVar = new awb(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.b1, this.m0);
        float f = paintingSize.a / 9.0f;
        x48 x48Var = new x48(this, (byte) 0);
        awbVar.y0 = (int) (0.5f * f);
        awbVar.z0 = (int) (f * 2.0f);
        awbVar.A0 = x48Var;
        float f2 = K0.x;
        p58 p58Var = this.s0;
        if (f2 == p58Var.getMeasuredWidth() / 2.0f) {
            awbVar.setStickyX(2);
        }
        if (K0.y == p58Var.getMeasuredHeight() / 2.0f) {
            awbVar.setStickyY(2);
        }
        awbVar.setDelegate(this);
        awbVar.setMaxWidth(this.s1 - bm.M(32.0f));
        int i = this.g1;
        awbVar.setTypeface(tf8.e(i).j);
        awbVar.setType(tf8.e(i).h);
        p58Var.addView(awbVar, l3f.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            awbVar.j(1.0f / nu6Var.c);
            awbVar.f(-(nu6Var.k + nu6Var.d));
        }
        if (z) {
            u0(awbVar);
            awbVar.q();
            x0(awbVar, false);
            awbVar.getFocusedView().requestFocus();
            bm.H3(awbVar.getFocusedView());
            this.l0 = true;
            int i2 = tf8.e(i).g;
            c48 c48Var = this.M0;
            c48Var.d(i2, true);
            c48Var.setOutlineType(tf8.e(i).h);
        }
        return awbVar;
    }

    public final b8d g0(y7d y7dVar) {
        int measuredWidth;
        int i;
        this.Q1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        p58 p58Var = this.s0;
        if (p58Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.s1;
        } else {
            measuredWidth = p58Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        b8d b8dVar = new b8d(getContext(), K0, this.g1, y7dVar, f / 240.0f, M);
        if (K0.x == p58Var.getMeasuredWidth() / 2.0f) {
            b8dVar.setStickyX(2);
        }
        if (K0.y == p58Var.getMeasuredHeight() / 2.0f) {
            b8dVar.setStickyY(2);
        }
        pqb pqbVar = this.b1;
        if (pqbVar != null && (i = pqbVar.a) != -47814) {
            b8dVar.setColor(i);
        }
        b8dVar.setDelegate(this);
        b8dVar.setMaxWidth(M);
        p58Var.addView(b8dVar, l3f.c(-2.0f, -2));
        W();
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            b8dVar.j(1.0f / nu6Var.c);
            b8dVar.f(-(nu6Var.k + nu6Var.d));
        }
        return b8dVar;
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
        nu6 nu6Var = this.g0;
        if (nu6Var != null) {
            return nu6Var.d + nu6Var.k;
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
        p58 p58Var = this.s0;
        int childCount = p58Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = p58Var.getChildAt(i);
            if (childAt instanceof wdb) {
                TLRPC.Document sticker = ((wdb) childAt).getSticker();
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
            } else if (childAt instanceof awb) {
                CharSequence text = ((awb) childAt).getText();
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

    public rj9 getRenderView() {
        return this.p0;
    }

    public h74 getSelectedEntity() {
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
            p58 p58Var = this.s0;
            if (i < p58Var.getChildCount()) {
                View childAt = p58Var.getChildAt(i);
                if (childAt instanceof qy9) {
                    if (this.k0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(f73.h).withEndAction(new z48(this, (qy9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(h74 h74Var) {
        return x0(h74Var, true);
    }

    public abstract void i0();

    public final na7 j0() {
        int i = 0;
        while (true) {
            p58 p58Var = this.s0;
            if (i < p58Var.getChildCount()) {
                View childAt = p58Var.getChildAt(i);
                if (childAt instanceof na7) {
                    return (na7) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.iib r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u58.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, iib):android.graphics.Bitmap");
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
            p54 p54Var = this.U1;
            if (p54Var != null && p54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.U1.getMeasuredHeight());
                ofFloat.addUpdateListener(new p48(this, (byte) 0));
                this.X1 = true;
                ofFloat.addListener(new i58(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        p54 p54Var;
        if (!this.V1 && (p54Var = this.U1) != null && p54Var.getVisibility() != 8) {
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
        return !(this.k0 instanceof na7);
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
        md9 md9Var = this.A1;
        if (md9Var != null) {
            bm.E2(md9Var);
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
        h74 h74Var = this.k0;
        if (h74Var != null) {
            h74Var.m();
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

    public final void p0(tf8 tf8Var, Integer num) {
        tf8Var.h(num.intValue(), true);
        tf8Var.g();
        setNewColor(num.intValue());
        this.X0.setSelectedColorIndex(tf8Var.d());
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
        x58 x58Var = this.E0;
        if (!z && !(e21Var instanceof a21)) {
            x58Var.b(0.05f, 1.0f);
        } else {
            x58Var.b(0.4f, 1.75f);
        }
        x58Var.setDrawCenter(!(e21Var instanceof d21));
        o58 o58Var = this.p0;
        if (o58Var.getCurrentBrush() instanceof d21) {
            this.D0 = true;
        }
        o58Var.setBrush(e21Var);
        pqb pqbVar = this.b1;
        int i = pqbVar.a;
        pqbVar.a = tf8.e(this.g1).c();
        pqbVar.c = this.F0.get();
        y0(pqbVar, Integer.valueOf(i), false);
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
            p58 p58Var = this.s0;
            if (i < p58Var.getChildCount()) {
                View childAt = p58Var.getChildAt(i);
                if (childAt instanceof wdb) {
                    ImageReceiver imageReceiver = ((wdb) childAt).z0;
                    gb9 y = imageReceiver.y();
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
            h74 h74Var = this.k0;
            if (h74Var instanceof awb) {
                this.p1.e = true;
                bm.H3(((awb) h74Var).getEditText());
            }
        }
        D0(!this.V1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.z0;
        L0(1);
        postDelayed(new nn6(this, (byte) 13), 350L);
        j58 j58Var = new j58(this, getContext(), this.h1, i);
        this.P1 = j58Var;
        ylb ylbVar = this.n1;
        Objects.requireNonNull(ylbVar);
        j58Var.s1 = new jy4(ylbVar, (byte) 28);
        boolean[] zArr = {true};
        j58Var.setOnDismissListener(new v46(this, zArr, i, (byte) 1));
        j58Var.u1 = new y48(this);
        j58Var.E0(new r(this, zArr, j58Var, (byte) 2));
        j58Var.show();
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

    public final void u0(h74 h74Var) {
        this.e0.b(h74Var.getUUID(), new w48(this, h74Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.f1.setColor(-15132391);
    }

    @Override
    public final int[] v(h74 h74Var) {
        int[] iArr = this.T1;
        iArr[0] = (int) h74Var.getPosition().x;
        iArr[1] = (int) h74Var.getPosition().y;
        return iArr;
    }

    public final void v0(h74 h74Var) {
        h74 h74Var2 = this.k0;
        if (h74Var == h74Var2 && h74Var2 != null) {
            h74Var2.l(h74Var2.o0, false);
            x0(null, true);
            if (h74Var instanceof awb) {
                ValueAnimator valueAnimator = this.C0;
                if (valueAnimator != null && this.A0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.s0.removeView(h74Var);
        W();
        if (h74Var != null) {
            UUID uuid = h74Var.getUUID();
            kjc kjcVar = this.e0;
            kjcVar.b.remove(uuid);
            kjcVar.c.remove(uuid);
            bm.f3(new wrb(kjcVar, (byte) 26));
        }
        x58 x58Var = this.E0;
        w64 w64Var = this.F0;
        x58Var.setValueOverride(w64Var);
        x58Var.setShowPreview(true);
        float f = w64Var.get();
        pqb pqbVar = this.b1;
        pqbVar.c = f;
        y0(pqbVar, null, false);
        if (!this.S1 && (h74Var instanceof qy9)) {
            zlb zlbVar = ((dlb) this).f2;
            olb olbVar = zlbVar.Y0;
            if (olbVar != null) {
                olbVar.s(null, null, true);
            }
            dlb dlbVar = zlbVar.w1;
            if (dlbVar != null) {
                dlbVar.h0();
            }
            plb plbVar = zlbVar.d1;
            if (plbVar != null) {
                plbVar.setHasRoundVideo(false);
            }
            iib iibVar = zlbVar.L1;
            if (iibVar != null) {
                File file = iibVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    iibVar = zlbVar.L1;
                    iibVar.o0 = null;
                }
                if (iibVar.p0 != null) {
                    try {
                        new File(zlbVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    zlbVar.L1.p0 = null;
                }
            }
        }
    }

    @Override
    public final tf8 w() {
        return tf8.e(this.g1);
    }

    public final void w0(h74 h74Var) {
        x0(h74Var, true);
    }

    public final boolean x0(h74 h74Var, boolean z) {
        boolean z2;
        w2c w2cVar;
        w2c w2cVar2;
        md9 md9Var;
        int i;
        int i2;
        boolean z3 = h74Var instanceof awb;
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
            awb awbVar = (awb) h74Var;
            int gravity = awbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            c48 c48Var = this.M0;
            c48Var.setAlignment(i);
            m48 typeface = awbVar.getTypeface();
            if (typeface != null) {
                c48Var.setTypeface(typeface.a);
            }
            c48Var.e(awbVar.getType(), true);
            this.v0.invalidate();
        }
        h74 h74Var2 = this.k0;
        if (h74Var2 != null) {
            if (h74Var2 == h74Var) {
                if (!h74Var.f0) {
                    if (h74Var instanceof pk6) {
                        pk6 pk6Var = (pk6) h74Var;
                        pk6Var.setType((pk6Var.getType() + 1) % pk6Var.getTypesCount());
                        return true;
                    } else if (h74Var instanceof b8d) {
                        b8d b8dVar = (b8d) h74Var;
                        b8dVar.setType((b8dVar.getType() + 1) % b8dVar.getTypesCount());
                        return true;
                    } else if (h74Var instanceof ld6) {
                        ld6 ld6Var = (ld6) h74Var;
                        ad6 ad6Var = ld6Var.s0;
                        if (ad6Var.e()) {
                            if (ad6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            ad6Var.setPreviewType(i3);
                            return true;
                        }
                        ld6Var.setType(ld6Var.getNextType());
                        return true;
                    } else if (!this.l0) {
                        if (h74Var instanceof awb) {
                            this.n0 = true;
                            i0();
                            return true;
                        } else if (h74Var instanceof xc9) {
                            xc9 xc9Var = (xc9) h74Var;
                            if (this.D1 && this.B1 == h74Var) {
                                xc9Var.q(true);
                                return true;
                            }
                            xc9 xc9Var2 = this.B1;
                            if (xc9Var2 != null && xc9Var2 != xc9Var && (md9Var = this.A1) != null) {
                                md9Var.animate().alpha(0.0f).setListener(new g58(md9Var, (byte) 0));
                                this.A1 = null;
                                this.D1 = false;
                                this.C1 = 0.0f;
                            }
                            if (this.A1 == null) {
                                md9 md9Var2 = new md9(2, this.g1, new yv0(new s83(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.A1 = md9Var2;
                                gn0 gn0Var = new gn0(this.F1, md9Var2, 0, false);
                                this.A1.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                                this.n1.addView(this.A1, l3f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(hp2.o(-16777216, 120));
                                this.A1.setDelegate(new h58(this, gn0Var, paint));
                                this.A1.m(null, null, true);
                            }
                            this.A1.setFragment(LaunchActivity.Q());
                            this.B1 = xc9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(h74Var2);
                            return true;
                        }
                    } else if (h74Var2 instanceof awb) {
                        bm.H3(((awb) h74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            h74Var2.l(h74Var2.o0, false);
            h74 h74Var3 = this.k0;
            if (h74Var3 instanceof awb) {
                ((awb) h74Var3).r();
                if (!z3) {
                    this.l0 = false;
                    bm.w1(((awb) this.k0).getFocusedView());
                    m0(false);
                }
            } else if ((h74Var3 instanceof qy9) && (w2cVar2 = ((dlb) this).f2.a1) != null) {
                w2cVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        h74 h74Var4 = this.k0;
        this.k0 = h74Var;
        if ((h74Var4 instanceof awb) && TextUtils.isEmpty(((awb) h74Var4).getText()) && !(h74Var4 instanceof yd1)) {
            v0(h74Var4);
        }
        h74 h74Var5 = this.k0;
        if (h74Var4 != h74Var5 && (h74Var5 instanceof qy9) && (w2cVar = ((dlb) this).f2.a1) != null) {
            w2cVar.l(true);
        }
        h74 h74Var6 = this.k0;
        w64 w64Var = this.F0;
        pqb pqbVar = this.b1;
        x58 x58Var = this.E0;
        if (h74Var6 != null) {
            d58 d58Var = this.r0;
            h74Var6.o0 = d58Var;
            h74Var6.l(d58Var, true);
            h74 h74Var7 = this.k0;
            if (h74Var7 instanceof awb) {
                awb awbVar2 = (awb) h74Var7;
                awbVar2.getSwatch().c = pqbVar.c;
                awbVar2.B0 = false;
                z0(awbVar2.getSwatch());
                setTextWeightRange(awbVar2);
                x58Var.setValueOverride(new z46(awbVar2, (int) (this.i0.a / 9.0f), (byte) 1));
                x58Var.setShowPreview(false);
            } else {
                x58Var.setValueOverride(w64Var);
                x58Var.setShowPreview(true);
                pqbVar.c = w64Var.get();
                y0(pqbVar, null, false);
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
            x58Var.setValueOverride(w64Var);
            x58Var.setShowPreview(true);
            pqbVar.c = w64Var.get();
            y0(pqbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(pqb pqbVar, Integer num, boolean z) {
        pqb pqbVar2 = this.b1;
        if (pqbVar2 != pqbVar) {
            pqbVar2.a = pqbVar.a;
            pqbVar2.b = pqbVar.b;
            pqbVar2.c = pqbVar.c;
            int i = this.g1;
            tf8.e(i).h(pqbVar.a, true);
            tf8.e(i).j(pqbVar.c);
        }
        int i2 = pqbVar.a;
        o58 o58Var = this.p0;
        o58Var.setColor(i2);
        o58Var.setBrushSize(pqbVar.c);
        int i3 = pqbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new f64(this, num, i3, (byte) 3));
            duration.start();
        } else {
            q58 q58Var = this.u0;
            if (q58Var != null) {
                q58Var.invalidate();
            }
        }
        h74 h74Var = this.k0;
        if (h74Var instanceof awb) {
            if (!this.K1) {
                ((awb) h74Var).setSwatch(new pqb(pqbVar.b, pqbVar.c, pqbVar.a));
            }
        } else if (z) {
            if (h74Var instanceof pk6) {
                ((pk6) h74Var).setColor(pqbVar.a);
                ((pk6) this.k0).setType(3);
            } else if (h74Var instanceof b8d) {
                ((b8d) h74Var).setColor(pqbVar.a);
                ((b8d) this.k0).setType(3);
            } else if (h74Var instanceof ld6) {
                ((ld6) h74Var).setColor(pqbVar.a);
                ((ld6) this.k0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new x48(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(pqb pqbVar) {
        y0(pqbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
