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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
public abstract class q78 extends vwa implements b68, m74, x58, twa, olb {
    public f7 A0;
    public final boolean A1;
    public final View B0;
    public final File B1;
    public int C0;
    public final boolean C1;
    public int D0;
    public final boolean D1;
    public float E0;
    public boolean E1;
    public ValueAnimator F0;
    public ne9 F1;
    public boolean G0;
    public zd9 G1;
    public final t78 H0;
    public float H1;
    public final be3 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public tn0 K1;
    public TextView L0;
    public final p20 L1;
    public TextView M0;
    public final hlb M1;
    public TextView N0;
    public boolean N1;
    public final c68 O0;
    public ObjectAnimator O1;
    public final z58 P0;
    public boolean P1;
    public final k68 Q0;
    public final wd1 Q1;
    public final ImageView R0;
    public final fib R1;
    public final LinearLayout S0;
    public final v87 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public g78 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public u54 Z1;
    public boolean a1;
    public boolean a2;
    public sza b1;
    public boolean b2;
    public final b78 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final q58 e0;
    public final Paint e1;
    public boolean e2;
    public final u58 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final vqb g1;
    public int g2;
    public final u7f h0;
    public boolean h1;
    public int h2;
    public final ks3 i0;
    public sza i1;
    public boolean i2;
    public final tv6 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public owa l0;
    public final int l1;
    public boolean m0;
    public final jr5 m1;
    public o74 n0;
    public m8 n1;
    public boolean o0;
    public p78 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final l78 s0;
    public final qlb s1;
    public final ub t0;
    public AnimatorSet t1;
    public final a78 u0;
    public final c78 u1;
    public final m78 v0;
    public fib v1;
    public final a78 w0;
    public ArrayList w1;
    public final z68 x0;
    public int x1;
    public final a78 y0;
    public int y1;
    public final FrameLayout z0;
    public qo2 z1;

    public q78(Context context, boolean z, File file, boolean z2, boolean z3, qlb qlbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, fib fibVar, int i3, int i4, tv6 tv6Var, tn0 tn0Var, y73 y73Var, p20 p20Var, hlb hlbVar) {
        super(context, activity);
        vqb vqbVar;
        tn0 tn0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final wkb wkbVar = (wkb) this;
        be3 be3Var = new be3(wkbVar, (byte) 29);
        this.I0 = be3Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        vqb vqbVar2 = new vqb(1.0f, 0.016773745f, -1);
        this.g1 = vqbVar2;
        this.k1 = new Paint(1);
        v87 v87Var = new v87(wkbVar, (byte) 4);
        this.S1 = v87Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new hw6(wkbVar, (byte) 8);
        setDelegate(this);
        this.K1 = tn0Var;
        this.L1 = p20Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = qlbVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = hlbVar;
        this.l1 = i;
        if (z2 && !z3 && fibVar != null && fibVar.L != null && !fibVar.v()) {
            this.R1 = fibVar;
            File file2 = fibVar.L;
            wd1 wd1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new wd1(file2, v87Var) : null;
            this.Q1 = wd1Var;
            if (wd1Var != null) {
                wd1Var.d = new p68(wkbVar, (byte) 0);
            }
        }
        jr5 jr5Var = new jr5(y73Var);
        this.m1 = jr5Var;
        this.j0 = tv6Var;
        this.r0 = context instanceof BubbleActivity;
        fh8 e = fh8.e(i);
        e.i(0, true);
        vqbVar2.a = e.c();
        vqbVar2.c = e.i;
        ks3 ks3Var = new ks3("Paint", true);
        this.i0 = ks3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        u7f u7fVar = new u7f();
        this.h0 = u7fVar;
        u7fVar.a = new c18(wkbVar, (byte) 3);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        a88 a88Var = new a88(getPaintingSize(), null, i2, tn0Var);
        if (fibVar == null || !fibVar.u) {
            vqbVar = vqbVar2;
            tn0Var2 = tn0Var;
        } else {
            vqbVar = vqbVar2;
            tn0Var2 = null;
        }
        l78 l78Var = new l78(wkbVar, context, a88Var, bitmap, bitmap2, tn0Var2);
        this.s0 = l78Var;
        l78Var.setDelegate(new nk4(wkbVar));
        l78Var.setUndoStore(u7fVar);
        l78Var.setQueue(ks3Var);
        l78Var.setVisibility(4);
        ub ubVar = new ub((byte) 25, context, wkbVar);
        this.t0 = ubVar;
        ubVar.setVisibility(4);
        m78 m78Var = new m78(wkbVar, context, new cf3(wkbVar, (byte) 28));
        this.v0 = m78Var;
        this.v1 = fibVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        m78Var.setVisibility(4);
        this.u0 = new a78(wkbVar, context, (byte) 1);
        a78 a78Var = new a78(wkbVar, context, (byte) 2);
        this.w0 = a78Var;
        a78Var.setPadding(nm.M(4.0f), nm.M(12.0f), nm.M(4.0f), nm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        a78Var.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(a78Var, euh.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        imageView.setBackground(yle.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wkb wkbVar2 = wkbVar;
                switch (b) {
                    case 0:
                        if (wkbVar2.h1) {
                            wkbVar2.C0(false);
                            return;
                        } else if (wkbVar2.a2) {
                            wkbVar2.m0(true);
                            return;
                        } else if (wkbVar2.o0) {
                            wkbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = wkbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l78 l78Var2 = wkbVar2.s0;
                        if (l78Var2 != null && (l78Var2.getCurrentBrush() instanceof n21)) {
                            l78Var2.b();
                            wkbVar2.O0.setSelectedIndex(1);
                            wkbVar2.s((o21) o21.a.get(0));
                            return;
                        }
                        wkbVar2.h0.c();
                        return;
                    case 2:
                        l78 l78Var3 = wkbVar2.s0;
                        u7f u7fVar2 = wkbVar2.h0;
                        if (u7fVar2.a()) {
                            if (l78Var3 != null && (l78Var3.getCurrentBrush() instanceof n21)) {
                                l78Var3.b();
                                wkbVar2.O0.setSelectedIndex(1);
                                wkbVar2.s((o21) o21.a.get(0));
                            }
                            if (l78Var3 != null) {
                                l78Var3.a();
                            }
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            wkbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        o74 o74Var = wkbVar2.n0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (wkbVar2.a2) {
                            wkbVar2.m0(false);
                        }
                        wkbVar2.v0(wkbVar2.n0);
                        wkbVar2.x0(null, true);
                        return;
                    default:
                        wkbVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        a78Var.addView(imageView, euh.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(yle.d0(822083583, 7, -1));
        linearLayout.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0(2131746799, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, euh.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, euh.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new z20((byte) 13));
        a78Var.addView(linearLayout, euh.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(yle.d0(822083583, 7, -1));
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setText(fj6.M0(2131746811, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wkb wkbVar2 = wkbVar;
                switch (b) {
                    case 0:
                        if (wkbVar2.h1) {
                            wkbVar2.C0(false);
                            return;
                        } else if (wkbVar2.a2) {
                            wkbVar2.m0(true);
                            return;
                        } else if (wkbVar2.o0) {
                            wkbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = wkbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l78 l78Var2 = wkbVar2.s0;
                        if (l78Var2 != null && (l78Var2.getCurrentBrush() instanceof n21)) {
                            l78Var2.b();
                            wkbVar2.O0.setSelectedIndex(1);
                            wkbVar2.s((o21) o21.a.get(0));
                            return;
                        }
                        wkbVar2.h0.c();
                        return;
                    case 2:
                        l78 l78Var3 = wkbVar2.s0;
                        u7f u7fVar2 = wkbVar2.h0;
                        if (u7fVar2.a()) {
                            if (l78Var3 != null && (l78Var3.getCurrentBrush() instanceof n21)) {
                                l78Var3.b();
                                wkbVar2.O0.setSelectedIndex(1);
                                wkbVar2.s((o21) o21.a.get(0));
                            }
                            if (l78Var3 != null) {
                                l78Var3.a();
                            }
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            wkbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        o74 o74Var = wkbVar2.n0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (wkbVar2.a2) {
                            wkbVar2.m0(false);
                        }
                        wkbVar2.v0(wkbVar2.n0);
                        wkbVar2.x0(null, true);
                        return;
                    default:
                        wkbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        a78Var.addView(textView2, euh.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(yle.d0(822083583, 7, -1));
        textView3.setText(fj6.M0(2131752024, null));
        textView3.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wkb wkbVar2 = wkbVar;
                switch (b) {
                    case 0:
                        if (wkbVar2.h1) {
                            wkbVar2.C0(false);
                            return;
                        } else if (wkbVar2.a2) {
                            wkbVar2.m0(true);
                            return;
                        } else if (wkbVar2.o0) {
                            wkbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = wkbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l78 l78Var2 = wkbVar2.s0;
                        if (l78Var2 != null && (l78Var2.getCurrentBrush() instanceof n21)) {
                            l78Var2.b();
                            wkbVar2.O0.setSelectedIndex(1);
                            wkbVar2.s((o21) o21.a.get(0));
                            return;
                        }
                        wkbVar2.h0.c();
                        return;
                    case 2:
                        l78 l78Var3 = wkbVar2.s0;
                        u7f u7fVar2 = wkbVar2.h0;
                        if (u7fVar2.a()) {
                            if (l78Var3 != null && (l78Var3.getCurrentBrush() instanceof n21)) {
                                l78Var3.b();
                                wkbVar2.O0.setSelectedIndex(1);
                                wkbVar2.s((o21) o21.a.get(0));
                            }
                            if (l78Var3 != null) {
                                l78Var3.a();
                            }
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            wkbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        o74 o74Var = wkbVar2.n0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (wkbVar2.a2) {
                            wkbVar2.m0(false);
                        }
                        wkbVar2.v0(wkbVar2.n0);
                        wkbVar2.x0(null, true);
                        return;
                    default:
                        wkbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        a78Var.addView(textView3, euh.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(yle.d0(822083583, 7, -1));
        textView4.setText(fj6.M0(2131751277, null));
        textView4.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(nm.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wkb wkbVar2 = wkbVar;
                switch (b) {
                    case 0:
                        if (wkbVar2.h1) {
                            wkbVar2.C0(false);
                            return;
                        } else if (wkbVar2.a2) {
                            wkbVar2.m0(true);
                            return;
                        } else if (wkbVar2.o0) {
                            wkbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = wkbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l78 l78Var2 = wkbVar2.s0;
                        if (l78Var2 != null && (l78Var2.getCurrentBrush() instanceof n21)) {
                            l78Var2.b();
                            wkbVar2.O0.setSelectedIndex(1);
                            wkbVar2.s((o21) o21.a.get(0));
                            return;
                        }
                        wkbVar2.h0.c();
                        return;
                    case 2:
                        l78 l78Var3 = wkbVar2.s0;
                        u7f u7fVar2 = wkbVar2.h0;
                        if (u7fVar2.a()) {
                            if (l78Var3 != null && (l78Var3.getCurrentBrush() instanceof n21)) {
                                l78Var3.b();
                                wkbVar2.O0.setSelectedIndex(1);
                                wkbVar2.s((o21) o21.a.get(0));
                            }
                            if (l78Var3 != null) {
                                l78Var3.a();
                            }
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            wkbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        o74 o74Var = wkbVar2.n0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (wkbVar2.a2) {
                            wkbVar2.m0(false);
                        }
                        wkbVar2.v0(wkbVar2.n0);
                        wkbVar2.x0(null, true);
                        return;
                    default:
                        wkbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        a78Var.addView(textView4, euh.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        z68 z68Var = new z68(wkbVar, context, e);
        this.x0 = z68Var;
        z68Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), 0);
        z68Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(z68Var, euh.e(-1, 104, 80));
        c68 c68Var = new c68(context, (fibVar == null || fibVar.v() || fibVar.u || tn0Var == null) ? false : true);
        this.O0 = c68Var;
        c68Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        c68Var.setDelegate(this);
        c68Var.setSelectedIndex(1);
        z68Var.addView(c68Var, euh.c(48.0f, -1));
        z58 z58Var = new z58(context);
        this.P0 = z58Var;
        z58Var.setPadding(nm.M(16.0f), 0, nm.M(8.0f), 0);
        z58Var.setVisibility(8);
        z58Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                wkb wkbVar2 = wkbVar;
                switch (b) {
                    case 0:
                        vqb vqbVar3 = wkbVar2.g1;
                        wkbVar2.z0(vqbVar3);
                        fh8.e(i5).j(vqbVar3.c);
                        return;
                    default:
                        wkbVar2.P0.setTypeface(fh8.e(i5).j);
                        return;
                }
            }
        });
        z58Var.setAlignment(fh8.e(i).g);
        z68Var.addView(z58Var, euh.c(48.0f, -1));
        a78 a78Var2 = new a78(wkbVar, context);
        this.y0 = a78Var2;
        addView(a78Var2, euh.c(-1.0f, -1));
        k68 k68Var = new k68(context);
        this.Q0 = k68Var;
        k68Var.setVisibility(8);
        k68Var.setOnItemClickListener(new el4(wkbVar, (byte) 17));
        z58Var.setTypefaceListView(k68Var);
        a78Var2.addView(k68Var, euh.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(yle.u0(yle.A8, jr5Var));
        b78 b78Var = new b78(wkbVar, context);
        this.c1 = b78Var;
        b78Var.setVisibility(8);
        b78Var.setColorPalette(fh8.e(i));
        b78Var.setColorListener(new px(wkbVar, (byte) 11));
        z68Var.addView(b78Var, euh.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        q58 q58Var = new q58(context);
        this.e0 = q58Var;
        q58Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        q58Var.setBackground(yle.d0(1090519039, 1, -1));
        z68Var.addView(q58Var, euh.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        q58Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wkb wkbVar2 = wkbVar;
                switch (b) {
                    case 0:
                        if (wkbVar2.h1) {
                            wkbVar2.C0(false);
                            return;
                        } else if (wkbVar2.a2) {
                            wkbVar2.m0(true);
                            return;
                        } else if (wkbVar2.o0) {
                            wkbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = wkbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        l78 l78Var2 = wkbVar2.s0;
                        if (l78Var2 != null && (l78Var2.getCurrentBrush() instanceof n21)) {
                            l78Var2.b();
                            wkbVar2.O0.setSelectedIndex(1);
                            wkbVar2.s((o21) o21.a.get(0));
                            return;
                        }
                        wkbVar2.h0.c();
                        return;
                    case 2:
                        l78 l78Var3 = wkbVar2.s0;
                        u7f u7fVar2 = wkbVar2.h0;
                        if (u7fVar2.a()) {
                            if (l78Var3 != null && (l78Var3.getCurrentBrush() instanceof n21)) {
                                l78Var3.b();
                                wkbVar2.O0.setSelectedIndex(1);
                                wkbVar2.s((o21) o21.a.get(0));
                            }
                            if (l78Var3 != null) {
                                l78Var3.a();
                            }
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            wkbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        o74 o74Var = wkbVar2.n0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (wkbVar2.a2) {
                            wkbVar2.m0(false);
                        }
                        wkbVar2.v0(wkbVar2.n0);
                        wkbVar2.x0(null, true);
                        return;
                    default:
                        wkbVar2.x0(null, true);
                        return;
                }
            }
        });
        u58 u58Var = new u58(context);
        this.f0 = u58Var;
        u58Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        u58Var.setBackground(yle.d0(1090519039, 1, -1));
        u58Var.setOnClickListener(new l35(wkbVar, context, e, (byte) 12));
        z68Var.addView(u58Var, euh.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        t78 t78Var = new t78(context);
        this.H0 = t78Var;
        vqb vqbVar3 = vqbVar;
        t78Var.setColorSwatch(vqbVar3);
        t78Var.setRenderView(l78Var);
        t78Var.setValueOverride(be3Var);
        vqbVar3.c = be3Var.get();
        t78Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                wkb wkbVar2 = wkbVar;
                switch (b) {
                    case 0:
                        vqb vqbVar32 = wkbVar2.g1;
                        wkbVar2.z0(vqbVar32);
                        fh8.e(i5).j(vqbVar32.c);
                        return;
                    default:
                        wkbVar2.P0.setTypeface(fh8.e(i5).j);
                        return;
                }
            }
        });
        addView(t78Var, euh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, euh.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(nm.M(2.0f));
        y0(vqbVar3, null, false);
        s((o21) o21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = nm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), nm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new c78(wkbVar, qlbVar, new ca5(wkbVar, qlbVar, (byte) 19));
        w04.B1 = 1;
    }

    public static void A0(pje pjeVar, int i) {
        int i2;
        pjeVar.setAlign(i);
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
        pjeVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = fj6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        pjeVar.getEditText().setTextAlignment(i3);
    }

    public ViewGroup getBarView() {
        if (this.C0 == 2) {
            return this.P0;
        }
        return this.O0;
    }

    private int getFrameRotation() {
        int i = this.J0;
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

    private owa getPaintingSize() {
        owa owaVar = this.l0;
        if (owaVar != null) {
            return owaVar;
        }
        owa owaVar2 = new owa(1080.0f, 1920.0f);
        this.l0 = owaVar2;
        return owaVar2;
    }

    public static boolean o0(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                u0c u0cVar = document.attributes.get(i);
                if ((u0cVar instanceof a1c) || (u0cVar instanceof w0c) || (u0cVar instanceof b1c)) {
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
            m78 m78Var = this.v0;
            if (i < m78Var.getChildCount()) {
                View childAt = m78Var.getChildAt(i);
                if (childAt instanceof qdb) {
                    ImageReceiver imageReceiver = ((qdb) childAt).C0;
                    ic9 x = imageReceiver.x();
                    rn l = imageReceiver.l();
                    boolean z2 = !z;
                    imageReceiver.y0 = z2;
                    imageReceiver.x0 = z2;
                    if (x != null) {
                        if (z) {
                            x.stop();
                        } else {
                            x.start();
                        }
                    } else if (l != null) {
                        l.H = z;
                        if (z) {
                            l.x(false);
                            l.stop();
                        } else {
                            l.start();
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
        vqb vqbVar = this.g1;
        int i2 = vqbVar.a;
        vqbVar.a = i;
        y0(vqbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new po(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        o74 o74Var = this.n0;
        if (o74Var instanceof pje) {
            ((pje) o74Var).setType(i);
        }
        fh8 e = fh8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    public void setTextWeightRange(o74 o74Var) {
        boolean z = o74Var instanceof be1;
        t78 t78Var = this.H0;
        if (z) {
            t78Var.b(0.3f, 1.1f);
        } else {
            t78Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.A0 = f7Var;
        f7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, euh.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(fj6.M0(2131746809, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = yle.c6;
        jr5 jr5Var = this.m1;
        ane.R(textView2, yle.d0(yle.u0(i, jr5Var), 7, -1), null, ane.M(i), jr5Var);
        this.L0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.L0.setTextColor(-1);
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(nm.o());
        this.L0.setSingleLine();
        this.L0.setOnClickListener(new View.OnClickListener(this) {
            public final q78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q78 q78Var = this.b;
                switch (b) {
                    case 0:
                        q78Var.t0();
                        return;
                    case 1:
                        q78Var.L0(2);
                        if (!(q78Var.n0 instanceof pje)) {
                            q78Var.V1 = true;
                            q78Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (q78Var.o0) {
                            q78Var.x0(null, true);
                            return;
                        } else {
                            q78Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.L0, euh.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(fj6.M0(2131746808, null).toUpperCase());
        ane.R(this.M0, yle.d0(yle.u0(i, jr5Var), 7, -1), null, ane.M(i), jr5Var);
        this.M0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final q78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q78 q78Var = this.b;
                switch (b) {
                    case 0:
                        q78Var.t0();
                        return;
                    case 1:
                        q78Var.L0(2);
                        if (!(q78Var.n0 instanceof pje)) {
                            q78Var.V1 = true;
                            q78Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (q78Var.o0) {
                            q78Var.x0(null, true);
                            return;
                        } else {
                            q78Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(nm.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, euh.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(fj6.M0(2131746807, null).toUpperCase());
        ane.R(this.N0, yle.d0(yle.u0(i, jr5Var), 7, -1), null, ane.M(i), jr5Var);
        this.N0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(nm.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final q78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q78 q78Var = this.b;
                switch (b) {
                    case 0:
                        q78Var.t0();
                        return;
                    case 1:
                        q78Var.L0(2);
                        if (!(q78Var.n0 instanceof pje)) {
                            q78Var.V1 = true;
                            q78Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (q78Var.o0) {
                            q78Var.x0(null, true);
                            return;
                        } else {
                            q78Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.N0, euh.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(o74 o74Var) {
        I0(false);
        G0(o74Var);
    }

    public final void B0() {
        int i;
        wdf wdfVar;
        float f;
        o74 o74Var;
        o74 o74Var2;
        lz3[] lz3VarArr;
        o74 o74Var3;
        ArrayList arrayList = this.w1;
        if (arrayList != null) {
            fib fibVar = this.v1;
            this.v1 = null;
            this.w1 = null;
            int size = arrayList.size();
            boolean z = false;
            be1 be1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.v0;
                if (i2 < size) {
                    wdf wdfVar2 = (wdf) arrayList.get(i2);
                    byte b = wdfVar2.a;
                    if (b == 11) {
                        if (be1Var != null) {
                            be1Var.u(wdfVar2.V, wdfVar2.W, wdfVar2.j, wdfVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            be1 Y = Y();
                            Y.setType(wdfVar2.b);
                            Y.setTypeface(wdfVar2.n);
                            Y.setBaseFontSize(wdfVar2.m);
                            A0(Y, wdfVar2.p);
                            vqb swatch = Y.getSwatch();
                            swatch.a = wdfVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(wdfVar2.V, wdfVar2.W, wdfVar2.j, wdfVar2.X);
                            f = 1.0f;
                            i = i2;
                            be1Var = Y;
                            o74Var3 = Y;
                            wdfVar = wdfVar2;
                            o74Var = o74Var3;
                        }
                    } else if (b == 0) {
                        j78 e0 = e0(wdfVar2.C, wdfVar2.B);
                        if ((wdfVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = wdfVar2.q;
                        layoutParams.height = wdfVar2.r;
                        f = 1.0f;
                        i = i2;
                        o74Var3 = e0;
                        wdfVar = wdfVar2;
                        o74Var = o74Var3;
                    } else {
                        if (b == 1) {
                            pje f0 = f0(z);
                            f0.setType(wdfVar2.b);
                            f0.setTypeface(wdfVar2.n);
                            f0.setBaseFontSize(wdfVar2.m);
                            SpannableString spannableString = new SpannableString(wdfVar2.j);
                            ArrayList arrayList2 = wdfVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                vdf vdfVar = (vdf) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                nn nnVar = new nn(vdfVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = vdfVar.offset;
                                spannableString.setSpan(nnVar, i4, vdfVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = oz3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (lz3VarArr = (lz3[]) ((Spanned) m).getSpans(0, m.length(), lz3.class)) != null) {
                                for (lz3 lz3Var : lz3VarArr) {
                                    lz3Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, wdfVar2.p);
                            vqb swatch2 = f0.getSwatch();
                            swatch2.a = wdfVar2.l;
                            f0.setSwatch(swatch2);
                            o74Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                wj8 b0 = b0(wdfVar2.j, false);
                                b0.M0 = wdfVar2.u;
                                b0.G0 = false;
                                if ((wdfVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((wdfVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = wdfVar2.q;
                                layoutParams2.height = wdfVar2.r;
                                o74Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = fibVar.v;
                                boolean z2 = fibVar.K;
                                this.V1 = true;
                                f = 1.0f;
                                wdfVar = wdfVar2;
                                o74 i78Var = new i78(this, getContext(), V(), arrayList5, this.K1, z2, this.L1);
                                i78Var.setDelegate(this);
                                r15.addView(i78Var);
                                W();
                                if (wdfVar.q > 0 && wdfVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = i78Var.getLayoutParams();
                                    layoutParams3.width = wdfVar.q;
                                    layoutParams3.height = wdfVar.r;
                                }
                                o74Var = i78Var;
                            } else {
                                wdfVar = wdfVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    kl6 a0 = a0(wdfVar.O, wdfVar.N);
                                    int i5 = wdfVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(wdfVar.b);
                                    o74Var = a0;
                                } else {
                                    if (b == 8) {
                                        hyf hyfVar = wdfVar.P;
                                        if (hyfVar != null) {
                                            kyf g0 = g0(hyfVar);
                                            int i6 = wdfVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(wdfVar.b);
                                            o74Var = g0;
                                        }
                                    } else if (b == 7) {
                                        rd6 Z = Z(wdfVar.a0);
                                        gd6 gd6Var = Z.v0;
                                        int i7 = wdfVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = gd6Var.e();
                                        int i8 = gd6Var.h;
                                        int i9 = gd6Var.f;
                                        if (e) {
                                            gd6Var.setPreviewType(wdfVar.b);
                                        }
                                        byte b2 = wdfVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            gd6Var.d();
                                            wdfVar.q = ((int) Math.ceil(gd6Var.e0)) + i9 + i9;
                                            wdfVar.r = ((int) Math.ceil(gd6Var.f0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.y1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            o74Var = Z;
                                        }
                                    } else if (b == 4) {
                                        zd9 c0 = c0(false);
                                        c0.s(af9.e(wdfVar.N.reaction), false);
                                        if (wdfVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        o74Var = c0;
                                        if (wdfVar.N.dark) {
                                            c0.q(false);
                                            o74Var = c0;
                                        }
                                    } else if (b == 5 && fibVar.o0 != null) {
                                        uz9 d0 = d0(fibVar.p0, false);
                                        rlb rlbVar = ((wkb) this).k2;
                                        hlb hlbVar = rlbVar.b1;
                                        if (hlbVar != null) {
                                            hlbVar.x = d0;
                                            yff yffVar = hlbVar.y;
                                            if (yffVar != null) {
                                                yffVar.z0(d0.z0);
                                            }
                                        }
                                        ilb ilbVar = rlbVar.g1;
                                        if (ilbVar != null) {
                                            ilbVar.setHasRoundVideo(true);
                                        }
                                        o74Var = d0;
                                        if ((wdfVar.b & 2) != 0) {
                                            boolean z3 = !d0.w0;
                                            d0.w0 = z3;
                                            d0.x0.g(z3, true);
                                            d0.invalidate();
                                            o74Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        wdfVar = wdfVar2;
                        f = 1.0f;
                        o74Var = o74Var2;
                    }
                    o74Var.setX((wdfVar.c * this.x1) - (((f - wdfVar.v) * wdfVar.q) / 2.0f));
                    o74Var.setY((wdfVar.d * this.y1) - (((f - wdfVar.v) * wdfVar.r) / 2.0f));
                    o74Var.setPosition(new PointF((wdfVar.q / 2.0f) + o74Var.getX(), (wdfVar.r / 2.0f) + o74Var.getY()));
                    o74Var.setScale(wdfVar.v);
                    o74Var.setRotation((float) (((-wdfVar.e) / 3.141592653589793d) * 180.0d));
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
        if (this.h1 != z) {
            this.h1 = z;
            sza szaVar = this.i1;
            if (szaVar != null) {
                szaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            sza szaVar2 = new sza(new pp4(f));
            this.i1 = szaVar2;
            tza tzaVar = new tza();
            if (!z) {
                f2 = 0.0f;
            }
            tzaVar.i = f2;
            tzaVar.b(1250.0f);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            if (!this.u1.c() && this.d2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new gw3() {
                @Override
                public final void a(sza szaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    q78 q78Var = q78.this;
                    z68 z68Var = q78Var.x0;
                    float f6 = f3 / 1000.0f;
                    q78Var.j1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(q78Var.j1, 0.25f) * nm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(q78Var.j1, 0.25f) / 0.25f));
                    b78 b78Var = q78Var.c1;
                    float f9 = q78Var.j1;
                    boolean z3 = z;
                    b78Var.K1(z3, f9);
                    u58 u58Var = q78Var.f0;
                    u58Var.setProgress(q78Var.j1);
                    q58 q58Var = q78Var.e0;
                    q58Var.setProgress(q78Var.j1);
                    q78Var.A0.setTranslationY(nm.M(32.0f) * q78Var.j1);
                    AnimatorSet animatorSet = q78Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = q78Var.j1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        u58Var.setAlpha(nm.V1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        q58Var.setAlpha(nm.V1(f11, f7, f10));
                        float M = nm.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        z68Var.setTranslationY(translationY - (M * i));
                    }
                    z68Var.invalidate();
                    if (viewGroup == q78Var.P0) {
                        q78Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new o68(this, z, (byte) 0));
            this.i1.h();
            if (z) {
                b78 b78Var = this.c1;
                b78Var.setVisibility(0);
                b78Var.setSelectedColorIndex(fh8.e(this.l1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        z58 z58Var = this.P0;
        c78 c78Var = this.u1;
        if (i == 1) {
            u54 u54Var = this.Z1;
            if (u54Var != null && u54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            u54 u54Var2 = this.Z1;
            qlb qlbVar = this.s1;
            if (u54Var2 != null && u54Var2.g1 != t9f.w0) {
                qlbVar.removeView(u54Var2);
                u54Var2 = null;
                this.Z1 = null;
            }
            if (u54Var2 == null) {
                u54 u54Var3 = new u54(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = u54Var3;
                u54Var3.z2 = false;
                u54Var3.Y0 = true;
                u54Var3.setVisibility(8);
                if (nm.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new k78(this));
                qlbVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            u54 u54Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (nm.S1()) {
                    this.f2 = nm.M(150.0f);
                } else {
                    this.f2 = mk7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (nm.S1()) {
                    i2 = nm.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = mk7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = nm.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = qlbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            u54Var4.setLayoutParams(layoutParams);
            if (!nm.E && !nm.S1()) {
                o74 o74Var = this.n0;
                if (o74Var instanceof pje) {
                    nm.x1(((pje) o74Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            c78Var.a();
            requestLayout();
            n02 emojiButton = z58Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(l02.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new l68(this, (byte) 1));
                    ofFloat.addListener(new f78(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(ib.w);
                    ofFloat.start();
                }
            }
        } else {
            n02 emojiButton2 = z58Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(l02.e, true);
            }
            u54 u54Var5 = this.Z1;
            if (u54Var5 != null) {
                this.a2 = false;
                if (nm.D || nm.E) {
                    u54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                c78Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(rd6 rd6Var) {
        uib uibVar = new uib(getContext(), this.m1, this.M1, new ca5(this, rd6Var, (byte) 21));
        if (rd6Var != null) {
            fd6 fd6Var = rd6Var.z0;
            uibVar.W1 = true;
            qx3 qx3Var = uibVar.T1;
            qx3 qx3Var2 = uibVar.S1;
            if (fd6Var != null) {
                uibVar.a2 = fd6Var.d;
                uibVar.b2 = false;
                qx3Var2.setText(fd6Var.c);
                qx3Var.setText(fd6Var.b);
                uibVar.g2 = !TextUtils.isEmpty(fd6Var.b);
                uibVar.h2 = fd6Var.f;
                uibVar.i2 = fd6Var.e;
            } else {
                qx3Var2.setText("");
                qx3Var.setText("");
                uibVar.h2 = true;
                uibVar.i2 = false;
            }
            String M0 = fj6.M0(2131744057, null);
            w61 w61Var = uibVar.V1;
            w61Var.i(M0, false, true);
            wa4 wa4Var = uibVar.R1;
            if (wa4Var != null) {
                wa4Var.O(false);
            }
            w61Var.setEnabled(uibVar.W0(qx3Var2.getText().toString()));
            uibVar.W1 = false;
        }
        uibVar.setOnDismissListener(new y68(this, (byte) 1));
        uibVar.show();
        s0(true);
    }

    public final void F0(kl6 kl6Var, nbf nbfVar) {
        TLRPC.MessageMedia messageMedia;
        k3c k3cVar;
        w22 w22Var = new w22(getContext(), new h78(this, nbfVar), false, true, false, this.m1);
        w22Var.g3 = new fm5((byte) 24);
        t12 t12Var = w22Var.E2;
        if (kl6Var != null && (messageMedia = kl6Var.z0) != null && (k3cVar = messageMedia.geo) != null) {
            w22Var.C4 = new double[]{k3cVar.lat, k3cVar._long};
            w22Var.S0 = true;
            t12Var.setVisibility(8);
        } else if (this.A1) {
            w22Var.A4 = this.C1;
            w22Var.B4 = this.B1;
            w22Var.S0 = true;
            t12Var.setVisibility(8);
        } else {
            w22Var.S0 = true;
            t12Var.setVisibility(8);
        }
        w22Var.setOnDismissListener(new y68(this, (byte) 0));
        w22Var.v0();
        w22Var.show();
    }

    public final void G0(o74 o74Var) {
        if (o74Var instanceof nb7) {
            m8 m8Var = this.n1;
            if (m8Var != null && m8Var.isShowing()) {
                this.n1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.Y1;
        o74Var.getLocationInWindow(iArr);
        float scaleX = o74Var.getScaleX() * o74Var.getWidth();
        m78 m78Var = this.v0;
        float scaleX2 = m78Var.getScaleX() * scaleX;
        float scaleY = o74Var.getScaleY();
        float scaleY2 = m78Var.getScaleY() * scaleY * o74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new s68(this, o74Var, (byte) 1), this, 51, i, i2 - nm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, q78 q78Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.n1;
        if (m8Var != null && m8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            p78 p78Var = new p78(this, getContext());
            this.o1 = p78Var;
            p78Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new b7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new u68(this));
            this.o1.setShownFromBottom(true);
        }
        p78 p78Var2 = this.o1;
        p78Var2.d0 = z;
        p78Var2.d();
        runnable.run();
        if (this.n1 == null) {
            m8 m8Var2 = new m8(this.o1, -2, -2);
            this.n1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(2131755191);
            this.n1.setOutsideTouchable(true);
            this.n1.setClippingEnabled(true);
            this.n1.setInputMethodMode(2);
            this.n1.setSoftInputMode(0);
            this.n1.getContentView().setFocusableInTouchMode(true);
            this.n1.setOnDismissListener(new y6(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(nm.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(10000.0f), Integer.MIN_VALUE));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(q78Var, i, measuredWidth, measuredHeight);
        m8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(2131232597).mutate();
        p78 p78Var3 = this.o1;
        if (z) {
            p78Var3.setBackgroundDrawable(new wn0(new xn0(this.K1, p78Var3, 5, false), measuredWidth, measuredHeight, mutate, nm.O(8.3f)));
            return;
        }
        p78Var3.setBackgroundDrawable(mutate);
        this.o1.setBackgroundColor(-14145495);
    }

    public final void I0(boolean z) {
        if (this.I1 != z) {
            if (z || this.F1 != null) {
                this.I1 = z;
                float f = 0.0f;
                if (z) {
                    this.F1.k();
                    this.F1.setVisibility(0);
                    this.F1.setSelectedReaction(this.G1.getCurrentReaction());
                    this.F1.getParent().bringChildToFront(this.F1);
                    this.J1 = true;
                    this.s1.invalidate();
                    float f2 = this.H1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.F1.setTransitionProgress(this.H1);
                    ofFloat.addUpdateListener(new l68(this, (byte) 2));
                    ofFloat.addListener(new wl4(this, z, (byte) 16));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(i63.g);
                    ofFloat.start();
                    return;
                }
                this.G1 = null;
                if (this.F1.getReactionsWindow() != null) {
                    this.F1.getReactionsWindow().e();
                }
                this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new f78(this, (byte) 0)).start();
            }
        }
    }

    @Override
    public final int J() {
        return this.u1.l - this.s1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        float f;
        if (this.a1 != z) {
            this.a1 = z;
            sza szaVar = this.b1;
            if (szaVar != null) {
                szaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            sza szaVar2 = new sza(new pp4(f));
            this.b1 = szaVar2;
            tza tzaVar = new tza();
            if (!z) {
                f2 = 0.0f;
            }
            tzaVar.i = f2;
            tzaVar.b(1250.0f);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            if (z) {
                k68 k68Var = this.Q0;
                k68Var.setAlpha(0.0f);
                k68Var.setVisibility(0);
            }
            this.b1.b(new j30(this, (byte) 8));
            this.b1.a(new o68(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(o74 o74Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        tv6 tv6Var = this.j0;
        if (tv6Var != null) {
            f3 = 200.0f / tv6Var.c;
        }
        float f4 = 0.2f;
        if (o74Var != null) {
            PointF position = o74Var.getPosition();
            float min = Math.min(o74Var.getHeight(), o74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (tv6Var != null) {
            f5 = 100.0f / tv6Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                m78 m78Var = this.v0;
                if (i2 >= m78Var.getChildCount()) {
                    break;
                }
                View childAt = m78Var.getChildAt(i2);
                if ((childAt instanceof o74) && !(childAt instanceof nb7)) {
                    PointF position2 = ((o74) childAt).getPosition();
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
        if (this.C0 != i && this.D0 != i) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.C0;
            ViewGroup viewGroup3 = this.P0;
            ViewGroup viewGroup4 = this.O0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.D0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.l1;
            fh8 e = fh8.e(i3);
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
            int c = fh8.e(i3).c();
            vqb vqbVar = this.g1;
            vqbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.P1 = z2;
            y0(vqbVar, null, false);
            this.P1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.F0 = duration;
            duration.setInterpolator(i63.f);
            this.F0.addUpdateListener(new tl(this, viewGroup, viewGroup2, (byte) 3));
            this.F0.addListener(new or1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.F0.start();
        }
    }

    public final void M0() {
        boolean z;
        c78 c78Var = this.u1;
        z58 z58Var = this.P0;
        if (z58Var != null) {
            if (c78Var.c()) {
                z58Var.a(2131231522);
            } else if (this.a2) {
                z58Var.a(2131231514);
            } else {
                z58Var.a(2131232057);
            }
        }
        if (!c78Var.c() && !this.a2) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        nm.T3(1.0f, this.U0, z2, false);
        nm.T3(1.0f, this.R0, z2, false);
        nm.T3(1.0f, this.W0, z, false);
        nm.T3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        float f;
        o74 o74Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        c78 c78Var = this.u1;
        if (((c78Var.c() && !c78Var.d) || this.d2 > 0) && (o74Var = this.n0) != null) {
            f = view.getScaleY() * (-(o74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(i63.h);
        this.O1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q78.O0():void");
    }

    @Override
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > nm.M(50.0f) && this.b2 && !nm.E && !nm.S1()) {
            if (z) {
                this.g2 = i;
                mk7.f1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                mk7.f1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        c78 c78Var = this.u1;
        if (z4) {
            if (z) {
                i2 = this.g2;
            } else {
                i2 = this.f2;
            }
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = nm.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                c78Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        o74 o74Var = this.n0;
        if (o74Var instanceof pje) {
            if (((pje) o74Var).getEditText().isFocused() && c78Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.b2 = z2;
        } else {
            this.b2 = false;
            z2 = false;
        }
        if (z2 && this.a2) {
            D0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z5 && !this.a2) {
            this.d2 = 0;
            c78Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.b2 && this.d2 > 0 && this.e2) {
            this.e2 = false;
        }
        M0();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new lv7(this, view, (byte) 18)).start();
    }

    public final PointF V() {
        m78 m78Var = this.v0;
        int measuredWidth = m78Var.getMeasuredWidth();
        int measuredHeight = m78Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.y1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        nn[] nnVarArr;
        boolean z = this.C1;
        m78 m78Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i < m78Var.getChildCount()) {
                    View childAt = m78Var.getChildAt(i);
                    boolean z3 = childAt instanceof pje;
                    int i2 = this.l1;
                    if (z3) {
                        CharSequence text = ((pje) childAt).getText();
                        if (text instanceof Spanned) {
                            for (nn nnVar : (nn[]) ((Spanned) text).getSpans(0, text.length(), nn.class)) {
                                TLRPC.Document document = nnVar.document;
                                if (document == null) {
                                    document = cn.e(i2, nnVar.getDocumentId());
                                }
                                if (document != null) {
                                    cn.g(i2).e(document);
                                }
                                pg4.I(i2);
                                if (fib.u(document, pg4.M(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof qdb) {
                        TLRPC.Document sticker = ((qdb) childAt).getSticker();
                        pg4.I(i2);
                        if (fib.u(sticker, pg4.M(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof uz9) {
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
        for (int i3 = 0; i3 < m78Var.getChildCount(); i3++) {
            View childAt2 = m78Var.getChildAt(i3);
            if (childAt2 instanceof o74) {
                ((o74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        ane.X(textView, yle.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(nm.o());
        textView.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final be1 Y() {
        owa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        be1 be1Var = new be1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new vqb(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        t68 t68Var = new t68(this, (byte) 2);
        be1Var.B0 = (int) (0.5f * f);
        be1Var.C0 = (int) (f * 2.0f);
        be1Var.D0 = t68Var;
        be1Var.E0 = true;
        be1Var.setStickyX(2);
        be1Var.setDelegate(this);
        be1Var.setMaxWidth(this.x1 - nm.M(32.0f));
        be1Var.setTypeface(fh8.e(this.l1).j);
        be1Var.setType(3);
        wd1 wd1Var = this.Q1;
        if (wd1Var != null) {
            wd1Var.b(be1Var);
        } else {
            final v87 v87Var = this.S1;
            Objects.requireNonNull(v87Var);
            be1Var.setPositionProvider(new c18(v87Var, (byte) 4));
            be1Var.setOnEditing(new ubf() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            v87Var.m(((Boolean) obj).booleanValue());
                            return;
                        default:
                            v87Var.L0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            be1Var.setOnSeek(new ubf() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            v87Var.m(((Boolean) obj).booleanValue());
                            return;
                        default:
                            v87Var.L0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.v0.addView(be1Var, euh.c(-2.0f, -2));
        A0(be1Var, 1);
        W();
        tv6 tv6Var = this.j0;
        if (tv6Var != null) {
            be1Var.j(1.0f / tv6Var.c);
            be1Var.f(-(tv6Var.k + tv6Var.d));
        }
        return be1Var;
    }

    public final rd6 Z(fd6 fd6Var) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m78 m78Var = this.v0;
        if (m78Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = m78Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - nm.M(58.0f);
        rd6 rd6Var = new rd6(getContext(), K0, this.l1, fd6Var, f / 360.0f, M);
        if (K0.x == m78Var.getMeasuredWidth() / 2.0f) {
            rd6Var.setStickyX(2);
        }
        if (K0.y == m78Var.getMeasuredHeight() / 2.0f) {
            rd6Var.setStickyY(2);
        }
        vqb vqbVar = this.g1;
        if (vqbVar != null && (i = vqbVar.a) != -47814) {
            rd6Var.setColor(i);
        }
        rd6Var.setDelegate(this);
        rd6Var.setMaxWidth(M);
        m78Var.addView(rd6Var, euh.c(-2.0f, -2));
        W();
        tv6 tv6Var = this.j0;
        if (tv6Var != null) {
            rd6Var.j(1.0f / tv6Var.c);
            rd6Var.f(-(tv6Var.k + tv6Var.d));
        }
        return rd6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final kl6 a0(TLRPC.MessageMedia messageMedia, mdc mdcVar) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m78 m78Var = this.v0;
        if (m78Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = m78Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - nm.M(58.0f);
        kl6 kl6Var = new kl6(getContext(), K0, this.l1, messageMedia, mdcVar, f / 240.0f, M);
        if (K0.x == m78Var.getMeasuredWidth() / 2.0f) {
            kl6Var.setStickyX(2);
        }
        if (K0.y == m78Var.getMeasuredHeight() / 2.0f) {
            kl6Var.setStickyY(2);
        }
        vqb vqbVar = this.g1;
        if (vqbVar != null && (i = vqbVar.a) != -47814) {
            kl6Var.setColor(i);
        }
        kl6Var.setDelegate(this);
        kl6Var.setMaxWidth(M);
        m78Var.addView(kl6Var, euh.c(-2.0f, -2));
        W();
        tv6 tv6Var = this.j0;
        if (tv6Var != null) {
            kl6Var.j(1.0f / tv6Var.c);
            kl6Var.f(-(tv6Var.k + tv6Var.d));
        }
        return kl6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A8));
        hashSet.add(Integer.valueOf(yle.b5));
        hashSet.add(Integer.valueOf(yle.d5));
        hashSet.add(Integer.valueOf(yle.l5));
        hashSet.add(Integer.valueOf(yle.tf));
        hashSet.add(Integer.valueOf(yle.wf));
        hashSet.add(Integer.valueOf(yle.zf));
        hashSet.add(Integer.valueOf(yle.Df));
        hashSet.add(Integer.valueOf(yle.yf));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.vi));
        hashSet.add(Integer.valueOf(yle.oi));
        hashSet.add(Integer.valueOf(yle.ni));
        hashSet.add(Integer.valueOf(yle.pi));
        hashSet.add(Integer.valueOf(yle.qi));
        hashSet.add(Integer.valueOf(yle.vf));
        hashSet.add(Integer.valueOf(yle.uf));
        hashSet.add(Integer.valueOf(yle.U6));
    }

    @Override
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final wj8 b0(String str, boolean z) {
        float f;
        owa owaVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ug4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        m78 m78Var = this.v0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.x1, m78Var.getMeasuredWidth()) * 0.5d);
            owaVar = new owa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, m78Var.getMeasuredHeight()) * 0.5d);
            owaVar = new owa(f * floor2, floor2);
        }
        owa owaVar2 = owaVar;
        Pair P0 = nm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = owaVar2.a;
            owaVar2.a = owaVar2.b;
            owaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        wj8 wj8Var = new wj8(context, V, owaVar2, str, intValue);
        wj8Var.setDelegate(this);
        m78Var.addView(wj8Var);
        W();
        return wj8Var;
    }

    @Override
    public final void c(int i) {
        o74 o74Var = this.n0;
        if (o74Var instanceof pje) {
            A0((pje) o74Var, i);
            fh8 e = fh8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final zd9 c0(boolean z) {
        String str;
        owa owaVar = new owa(nm.M(106.0f), nm.M(106.0f));
        PointF V = V();
        m78 m78Var = this.v0;
        if (m78Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < m78Var.getChildCount(); i++) {
                    View childAt = m78Var.getChildAt(i);
                    if (lvh.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < nm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (m78Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (m78Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, m78Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, m78Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? o74Var = new o74(getContext(), V);
        o74Var.w0 = new zjb(o74Var);
        o74Var.x0 = new zjb(o74Var);
        o74Var.y0 = new wd9(o74Var);
        o74Var.z0 = new wd9(o74Var);
        sn snVar = new sn((View) o74Var);
        o74Var.B0 = snVar;
        sn snVar2 = new sn((View) o74Var);
        o74Var.C0 = snVar2;
        o74Var.E0 = 1.0f;
        o74Var.v0 = owaVar;
        snVar2.f(true, 1.0f);
        snVar.f(true, 1.0f);
        ArrayList arrayList = zz6.e0(t9f.w0).h;
        wd9 wd9Var = o74Var.y0;
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (((lsb) arrayList.get(i2)).title.equals("Red Heart")) {
                    str = ((lsb) arrayList.get(i2)).reaction;
                    break;
                }
                i2++;
            } else {
                str = ((lsb) arrayList.get(0)).reaction;
                break;
            }
        }
        af9 c = af9.c(str);
        o74Var.A0 = c;
        wd9Var.e(c);
        o74Var.k();
        o74Var.setDelegate(this);
        m78Var.addView(o74Var);
        W();
        if (z) {
            u0(o74Var);
            w0(o74Var);
        }
        return o74Var;
    }

    public final uz9 d0(String str, boolean z) {
        float f;
        this.V1 = true;
        this.X1 = true;
        h0();
        m78 m78Var = this.v0;
        int measuredWidth = m78Var.getMeasuredWidth();
        m78Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * f);
        owa owaVar = new owa(floor, floor);
        uz9 uz9Var = new uz9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - nm.M(16.0f), (owaVar.b / 2.0f) + nm.M(72.0f)), owaVar, str);
        uz9Var.setDelegate(this);
        m78Var.addView(uz9Var);
        W();
        if (z) {
            u0(uz9Var);
            post(new v68(this, uz9Var, (byte) 0));
        }
        this.X1 = false;
        return uz9Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        tv6 tv6Var;
        int i = 0;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (tv6Var = this.j0) != null) {
            canvas.save();
            if (!this.r0) {
                i = nm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = tv6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * tv6Var.e)) / tv6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * tv6Var.f)) / tv6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - nm.M(48.0f))) - scaleY) / 2.0f) + nm.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final j78 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof a1c); i++) {
        }
        float f2 = 0.75f;
        tv6 tv6Var = this.j0;
        if (tv6Var != null) {
            f = -(tv6Var.k + tv6Var.d);
            f2 = 0.75f / tv6Var.c;
        } else {
            f = 0.0f;
        }
        t56 t56Var = new t56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? qdbVar = new qdb(context, t56Var.a, t56Var.c, t56Var.b, new owa(floor, floor), document, obj);
        boolean P4 = dc7.P4(document);
        ImageReceiver imageReceiver = qdbVar.C0;
        if (P4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.k0(12);
        qdbVar.setDelegate(this);
        this.v0.addView(qdbVar);
        W();
        return qdbVar;
    }

    public final pje f0(boolean z) {
        owa paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        pje pjeVar = new pje(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        t68 t68Var = new t68(this, (byte) 0);
        pjeVar.B0 = (int) (0.5f * f);
        pjeVar.C0 = (int) (f * 2.0f);
        pjeVar.D0 = t68Var;
        float f2 = K0.x;
        m78 m78Var = this.v0;
        if (f2 == m78Var.getMeasuredWidth() / 2.0f) {
            pjeVar.setStickyX(2);
        }
        if (K0.y == m78Var.getMeasuredHeight() / 2.0f) {
            pjeVar.setStickyY(2);
        }
        pjeVar.setDelegate(this);
        pjeVar.setMaxWidth(this.x1 - nm.M(32.0f));
        int i = this.l1;
        pjeVar.setTypeface(fh8.e(i).j);
        pjeVar.setType(fh8.e(i).h);
        m78Var.addView(pjeVar, euh.c(-2.0f, -2));
        W();
        tv6 tv6Var = this.j0;
        if (tv6Var != null) {
            pjeVar.j(1.0f / tv6Var.c);
            pjeVar.f(-(tv6Var.k + tv6Var.d));
        }
        if (z) {
            u0(pjeVar);
            pjeVar.q();
            x0(pjeVar, false);
            pjeVar.getFocusedView().requestFocus();
            nm.J3(pjeVar.getFocusedView());
            this.o0 = true;
            int i2 = fh8.e(i).g;
            z58 z58Var = this.P0;
            z58Var.d(i2, true);
            z58Var.setOutlineType(fh8.e(i).h);
        }
        return pjeVar;
    }

    public final kyf g0(hyf hyfVar) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        m78 m78Var = this.v0;
        if (m78Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = m78Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - nm.M(58.0f);
        kyf kyfVar = new kyf(getContext(), K0, this.l1, hyfVar, f / 240.0f, M);
        if (K0.x == m78Var.getMeasuredWidth() / 2.0f) {
            kyfVar.setStickyX(2);
        }
        if (K0.y == m78Var.getMeasuredHeight() / 2.0f) {
            kyfVar.setStickyY(2);
        }
        vqb vqbVar = this.g1;
        if (vqbVar != null && (i = vqbVar.a) != -47814) {
            kyfVar.setColor(i);
        }
        kyfVar.setDelegate(this);
        kyfVar.setMaxWidth(M);
        m78Var.addView(kyfVar, euh.c(-2.0f, -2));
        W();
        tv6 tv6Var = this.j0;
        if (tv6Var != null) {
            kyfVar.j(1.0f / tv6Var.c);
            kyfVar.f(-(tv6Var.k + tv6Var.d));
        }
        return kyfVar;
    }

    public int getAdditionalBottom() {
        return nm.M(24.0f);
    }

    public int getAdditionalTop() {
        return nm.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.s0.c(true, false);
    }

    public View getBottomLayout() {
        return this.x0;
    }

    public View getCancelView() {
        return this.e0;
    }

    public float getCropRotation() {
        tv6 tv6Var = this.j0;
        if (tv6Var != null) {
            return tv6Var.d + tv6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public View getEntitiesView() {
        return this.v0;
    }

    public long getLcm() {
        return this.K0.longValue();
    }

    public List<y5c> getMasks() {
        nn[] nnVarArr;
        m78 m78Var = this.v0;
        int childCount = m78Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = m78Var.getChildAt(i);
            if (childAt instanceof qdb) {
                TLRPC.Document sticker = ((qdb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                z5c z5cVar = new z5c((byte) 0);
                z5cVar.id = sticker.id;
                z5cVar.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                z5cVar.file_reference = bArr;
                if (bArr == null) {
                    z5cVar.file_reference = new byte[0];
                }
                arrayList.add(z5cVar);
            } else if (childAt instanceof pje) {
                CharSequence text = ((pje) childAt).getText();
                if ((text instanceof Spanned) && (nnVarArr = (nn[]) ((Spanned) text).getSpans(0, text.length(), nn.class)) != null) {
                    for (nn nnVar : nnVarArr) {
                        if (nnVar != null) {
                            TLRPC.Document document = nnVar.document;
                            if (document == null) {
                                document = cn.e(this.l1, nnVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                z5c z5cVar2 = new z5c((byte) 0);
                                z5cVar2.id = document.id;
                                z5cVar2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                z5cVar2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    z5cVar2.file_reference = new byte[0];
                                }
                                arrayList.add(z5cVar2);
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
        return Arrays.asList(this.s0, this.t0, this.v0, this.u0);
    }

    public View getRenderInputView() {
        return this.t0;
    }

    public mk9 getRenderView() {
        return this.s0;
    }

    public o74 getSelectedEntity() {
        return this.n0;
    }

    public View getSelectionEntitiesView() {
        return this.u0;
    }

    public View getTextDimView() {
        return this.B0;
    }

    public View getTopLayout() {
        return this.w0;
    }

    public View getWeightChooserView() {
        return this.H0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        if (this.n0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.s0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            m78 m78Var = this.v0;
            if (i < m78Var.getChildCount()) {
                View childAt = m78Var.getChildAt(i);
                if (childAt instanceof uz9) {
                    if (this.n0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(i63.h).withEndAction(new v68(this, (uz9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(o74 o74Var) {
        return x0(o74Var, true);
    }

    public abstract void i0();

    public final nb7 j0() {
        int i = 0;
        while (true) {
            m78 m78Var = this.v0;
            if (i < m78Var.getChildCount()) {
                View childAt = m78Var.getChildAt(i);
                if (childAt instanceof nb7) {
                    return (nb7) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.fib r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q78.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, fib):android.graphics.Bitmap");
    }

    public final boolean l0() {
        if (!this.h0.a() && !this.V1) {
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        if (this.a2) {
            D0(0);
        }
        if (z) {
            u54 u54Var = this.Z1;
            if (u54Var != null && u54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new l68(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new f78(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(ib.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        u54 u54Var;
        if (!this.a2 && (u54Var = this.Z1) != null && u54Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        int i = this.d2;
        this.d2 = 0;
        if (i != 0) {
            this.u1.a();
        }
    }

    @Override
    public final boolean o() {
        return !(this.n0 instanceof nb7);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        wd1 wd1Var = this.Q1;
        if (wd1Var != null) {
            wd1Var.f(null);
            xd1 xd1Var = wd1Var.c;
            if (xd1Var != null) {
                xd1Var.b();
                wd1Var.c = null;
            }
            wd1Var.a.m(false);
        }
        this.S1.m(false);
        ne9 ne9Var = this.F1;
        if (ne9Var != null) {
            nm.F2(ne9Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rd1 rd1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = nm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.g0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.l0.a;
        o74 o74Var = this.n0;
        if (o74Var != null) {
            o74Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        wd1 wd1Var = this.Q1;
        if (wd1Var != null && (rd1Var = wd1Var.e) != null) {
            rd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), 1073741824));
        a78 a78Var = this.w0;
        a78Var.setPadding(a78Var.getPaddingLeft(), nm.M(12.0f), a78Var.getPaddingRight(), a78Var.getPaddingBottom());
        measureChild(a78Var, i, i2);
        this.k0 = false;
        if (nm.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (nm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(fh8 fh8Var, Integer num) {
        fh8Var.h(num.intValue(), true);
        fh8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(fh8Var.d());
        this.z1 = null;
    }

    public final void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.I1) {
            if (this.F1.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
                this.F1.b();
                return true;
            }
            I0(false);
            return true;
        } else if (this.h1) {
            C0(false);
            return true;
        } else if (this.a2) {
            m0(true);
            return true;
        } else if (!this.o0) {
            return false;
        } else {
            if (this.q0) {
                this.q0 = false;
                this.u1.b(true);
                return false;
            }
            x0(null, true);
            return true;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.k0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(o21 o21Var) {
        boolean z = o21Var instanceof i21;
        t78 t78Var = this.H0;
        if (!z && !(o21Var instanceof k21)) {
            t78Var.b(0.05f, 1.0f);
        } else {
            t78Var.b(0.4f, 1.75f);
        }
        t78Var.setDrawCenter(!(o21Var instanceof n21));
        l78 l78Var = this.s0;
        if (l78Var.getCurrentBrush() instanceof n21) {
            this.G0 = true;
        }
        l78Var.setBrush(o21Var);
        vqb vqbVar = this.g1;
        int i = vqbVar.a;
        vqbVar.a = fh8.e(this.l1).c();
        vqbVar.c = this.I0.get();
        y0(vqbVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(tn0 tn0Var) {
        this.K1 = tn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.W1 != z) {
            this.W1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            m78 m78Var = this.v0;
            if (i < m78Var.getChildCount()) {
                View childAt = m78Var.getChildAt(i);
                if (childAt instanceof qdb) {
                    ImageReceiver imageReceiver = ((qdb) childAt).C0;
                    ic9 x = imageReceiver.x();
                    imageReceiver.l();
                    if (x != null) {
                        x.J(Math.round(((((float) j) % ((float) x.n())) / ((float) x.n())) * x.e[0]), true, false);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.E1) {
            this.E1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.r1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.q1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.b2 && !this.a2) {
            this.V1 = true;
            f0(true);
            return;
        }
        if (this.a2) {
            o74 o74Var = this.n0;
            if (o74Var instanceof pje) {
                this.u1.e = true;
                nm.J3(((pje) o74Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new ln6(this, (byte) 15), 350L);
        g78 g78Var = new g78(this, getContext(), this.m1, i);
        this.U1 = g78Var;
        qlb qlbVar = this.s1;
        Objects.requireNonNull(qlbVar);
        g78Var.v1 = new jz4(qlbVar, (byte) 28);
        boolean[] zArr = {true};
        g78Var.setOnDismissListener(new d56(this, zArr, i, (byte) 1));
        g78Var.x1 = new u68(this);
        g78Var.F0(new q(this, zArr, g78Var, (byte) 2));
        g78Var.show();
        s0(true);
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.s0.getParent();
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

    public final void u0(o74 o74Var) {
        this.h0.b(o74Var.getUUID(), new s68(this, o74Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override
    public final int[] v(o74 o74Var) {
        int[] iArr = this.Y1;
        iArr[0] = (int) o74Var.getPosition().x;
        iArr[1] = (int) o74Var.getPosition().y;
        return iArr;
    }

    public final void v0(o74 o74Var) {
        o74 o74Var2 = this.n0;
        if (o74Var == o74Var2 && o74Var2 != null) {
            o74Var2.l(o74Var2.r0, false);
            x0(null, true);
            if (o74Var instanceof pje) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(o74Var);
        W();
        if (o74Var != null) {
            UUID uuid = o74Var.getUUID();
            u7f u7fVar = this.h0;
            u7fVar.b.remove(uuid);
            u7fVar.c.remove(uuid);
            nm.h3(new axe(u7fVar, (byte) 14));
        }
        t78 t78Var = this.H0;
        be3 be3Var = this.I0;
        t78Var.setValueOverride(be3Var);
        t78Var.setShowPreview(true);
        float f = be3Var.get();
        vqb vqbVar = this.g1;
        vqbVar.c = f;
        y0(vqbVar, null, false);
        if (!this.X1 && (o74Var instanceof uz9)) {
            rlb rlbVar = ((wkb) this).k2;
            hlb hlbVar = rlbVar.b1;
            if (hlbVar != null) {
                hlbVar.s(null, null, true);
            }
            wkb wkbVar = rlbVar.z1;
            if (wkbVar != null) {
                wkbVar.h0();
            }
            ilb ilbVar = rlbVar.g1;
            if (ilbVar != null) {
                ilbVar.setHasRoundVideo(false);
            }
            fib fibVar = rlbVar.O1;
            if (fibVar != null) {
                File file = fibVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    fibVar = rlbVar.O1;
                    fibVar.o0 = null;
                }
                if (fibVar.p0 != null) {
                    try {
                        new File(rlbVar.O1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    rlbVar.O1.p0 = null;
                }
            }
        }
    }

    @Override
    public final fh8 w() {
        return fh8.e(this.l1);
    }

    public final void w0(o74 o74Var) {
        x0(o74Var, true);
    }

    public final boolean x0(o74 o74Var, boolean z) {
        boolean z2;
        rqe rqeVar;
        rqe rqeVar2;
        ne9 ne9Var;
        int i;
        int i2;
        boolean z3 = o74Var instanceof pje;
        int i3 = 0;
        if (z3 && ((i2 = this.D0) != -1 ? i2 != 2 : this.C0 != 2)) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            pje pjeVar = (pje) o74Var;
            int gravity = pjeVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            z58 z58Var = this.P0;
            z58Var.setAlignment(i);
            i68 typeface = pjeVar.getTypeface();
            if (typeface != null) {
                z58Var.setTypeface(typeface.a);
            }
            z58Var.e(pjeVar.getType(), true);
            this.y0.invalidate();
        }
        o74 o74Var2 = this.n0;
        if (o74Var2 != null) {
            if (o74Var2 == o74Var) {
                if (!o74Var.i0) {
                    if (o74Var instanceof kl6) {
                        kl6 kl6Var = (kl6) o74Var;
                        kl6Var.setType((kl6Var.getType() + 1) % kl6Var.getTypesCount());
                        return true;
                    } else if (o74Var instanceof kyf) {
                        kyf kyfVar = (kyf) o74Var;
                        kyfVar.setType((kyfVar.getType() + 1) % kyfVar.getTypesCount());
                        return true;
                    } else if (o74Var instanceof rd6) {
                        rd6 rd6Var = (rd6) o74Var;
                        gd6 gd6Var = rd6Var.v0;
                        if (gd6Var.e()) {
                            if (gd6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            gd6Var.setPreviewType(i3);
                            return true;
                        }
                        rd6Var.setType(rd6Var.getNextType());
                        return true;
                    } else if (!this.o0) {
                        if (o74Var instanceof pje) {
                            this.q0 = true;
                            i0();
                            return true;
                        } else if (o74Var instanceof zd9) {
                            zd9 zd9Var = (zd9) o74Var;
                            if (this.I1 && this.G1 == o74Var) {
                                zd9Var.q(true);
                                return true;
                            }
                            zd9 zd9Var2 = this.G1;
                            if (zd9Var2 != null && zd9Var2 != zd9Var && (ne9Var = this.F1) != null) {
                                ne9Var.animate().alpha(0.0f).setListener(new d78(ne9Var, (byte) 0));
                                this.F1 = null;
                                this.I1 = false;
                                this.H1 = 0.0f;
                            }
                            if (this.F1 == null) {
                                ne9 ne9Var2 = new ne9(2, this.l1, new gw0(new y73(), (byte) 2), getContext(), LaunchActivity.R());
                                this.F1 = ne9Var2;
                                xn0 xn0Var = new xn0(this.K1, ne9Var2, 0, false);
                                this.F1.setPadding(0, nm.M(22.0f), 0, nm.M(22.0f));
                                this.s1.addView(this.F1, euh.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(so2.p(-16777216, 120));
                                this.F1.setDelegate(new e78(this, xn0Var, paint));
                                this.F1.m(null, null, true);
                            }
                            this.F1.setFragment(LaunchActivity.R());
                            this.G1 = zd9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(o74Var2);
                            return true;
                        }
                    } else if (o74Var2 instanceof pje) {
                        nm.J3(((pje) o74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            o74Var2.l(o74Var2.r0, false);
            o74 o74Var3 = this.n0;
            if (o74Var3 instanceof pje) {
                ((pje) o74Var3).r();
                if (!z3) {
                    this.o0 = false;
                    nm.x1(((pje) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((o74Var3 instanceof uz9) && (rqeVar2 = ((wkb) this).k2.d1) != null) {
                rqeVar2.r(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        o74 o74Var4 = this.n0;
        this.n0 = o74Var;
        if ((o74Var4 instanceof pje) && TextUtils.isEmpty(((pje) o74Var4).getText()) && !(o74Var4 instanceof be1)) {
            v0(o74Var4);
        }
        o74 o74Var5 = this.n0;
        if (o74Var4 != o74Var5 && (o74Var5 instanceof uz9) && (rqeVar = ((wkb) this).k2.d1) != null) {
            rqeVar.r(true);
        }
        o74 o74Var6 = this.n0;
        be3 be3Var = this.I0;
        vqb vqbVar = this.g1;
        t78 t78Var = this.H0;
        if (o74Var6 != null) {
            a78 a78Var = this.u0;
            o74Var6.r0 = a78Var;
            o74Var6.l(a78Var, true);
            o74 o74Var7 = this.n0;
            if (o74Var7 instanceof pje) {
                pje pjeVar2 = (pje) o74Var7;
                pjeVar2.getSwatch().c = vqbVar.c;
                pjeVar2.E0 = false;
                z0(pjeVar2.getSwatch());
                setTextWeightRange(pjeVar2);
                t78Var.setValueOverride(new i56(pjeVar2, (int) (this.l0.a / 9.0f), (byte) 1));
                t78Var.setShowPreview(false);
            } else {
                t78Var.setValueOverride(be3Var);
                t78Var.setShowPreview(true);
                vqbVar.c = be3Var.get();
                y0(vqbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && this.D0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(0);
            t78Var.setValueOverride(be3Var);
            t78Var.setShowPreview(true);
            vqbVar.c = be3Var.get();
            y0(vqbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(vqb vqbVar, Integer num, boolean z) {
        vqb vqbVar2 = this.g1;
        if (vqbVar2 != vqbVar) {
            vqbVar2.a = vqbVar.a;
            vqbVar2.b = vqbVar.b;
            vqbVar2.c = vqbVar.c;
            int i = this.l1;
            fh8.e(i).h(vqbVar.a, true);
            fh8.e(i).j(vqbVar.c);
        }
        int i2 = vqbVar.a;
        l78 l78Var = this.s0;
        l78Var.setColor(i2);
        l78Var.setBrushSize(vqbVar.c);
        int i3 = vqbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new k64(this, num, i3, (byte) 3));
            duration.start();
        } else {
            z68 z68Var = this.x0;
            if (z68Var != null) {
                z68Var.invalidate();
            }
        }
        o74 o74Var = this.n0;
        if (o74Var instanceof pje) {
            if (!this.P1) {
                ((pje) o74Var).setSwatch(new vqb(vqbVar.b, vqbVar.c, vqbVar.a));
            }
        } else if (z) {
            if (o74Var instanceof kl6) {
                ((kl6) o74Var).setColor(vqbVar.a);
                ((kl6) this.n0).setType(3);
            } else if (o74Var instanceof kyf) {
                ((kyf) o74Var).setColor(vqbVar.a);
                ((kyf) this.n0).setType(3);
            } else if (o74Var instanceof rd6) {
                ((rd6) o74Var).setColor(vqbVar.a);
                ((rd6) this.n0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new t68(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(vqb vqbVar) {
        y0(vqbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
