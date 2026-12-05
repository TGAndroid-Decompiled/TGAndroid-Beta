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
public abstract class j38 extends cua implements u18, h64, q18, aua, xib {
    public boolean A0;
    public final xo5 A1;
    public sta B0;
    public n8 B1;
    public boolean C0;
    public i38 C1;
    public j64 D0;
    public Rect D1;
    public boolean E0;
    public Runnable E1;
    public int F0;
    public Runnable F1;
    public boolean G0;
    public final ajb G1;
    public final boolean H0;
    public AnimatorSet H1;
    public final d38 I0;
    public final u28 I1;
    public final tb J0;
    public lfb J1;
    public final s28 K0;
    public ArrayList K1;
    public final e38 L0;
    public int L1;
    public final FrameLayout M0;
    public int M1;
    public final f38 N0;
    public ko2 N1;
    public final s28 O0;
    public final boolean O1;
    public final FrameLayout P0;
    public final File P1;
    public g7 Q0;
    public final boolean Q1;
    public final View R0;
    public final boolean R1;
    public int S0;
    public boolean S1;
    public int T0;
    public za9 T1;
    public float U0;
    public ka9 U1;
    public ValueAnimator V0;
    public float V1;
    public boolean W0;
    public boolean W1;
    public final m38 X0;
    public boolean X1;
    public final ap3 Y0;
    public rm0 Y1;
    public final int Z0;
    public final m10 Z1;
    public BigInteger a1;
    public final qib a2;
    public TextView b1;
    public boolean b2;
    public TextView c1;
    public ObjectAnimator c2;
    public TextView d1;
    public boolean d2;
    public final v18 e1;
    public final gd1 e2;
    public final s18 f1;
    public final lfb f2;
    public final d28 g1;
    public final qj4 g2;
    public final ImageView h1;
    public final float[] h2;
    public final TextView i1;
    public y28 i2;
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
    public axa p1;
    public boolean p2;
    public final t28 q1;
    public boolean q2;
    public final Paint r1;
    public int r2;
    public final Paint s1;
    public boolean s2;
    public final Paint t1;
    public int t2;
    public final i18 u0;
    public final rnb u1;
    public int u2;
    public final n18 v0;
    public boolean v1;
    public int v2;
    public final Bitmap w0;
    public axa w1;
    public boolean w2;
    public final qgc x0;
    public float x1;
    public final wq3 y0;
    public final Paint y1;
    public final os6 z0;
    public final int z1;

    public j38(Context context, boolean z, File file, boolean z2, boolean z3, ajb ajbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, lfb lfbVar, int i3, int i4, os6 os6Var, rm0 rm0Var, w73 w73Var, m10 m10Var, qib qibVar) {
        super(context, activity);
        wq3 wq3Var;
        rm0 rm0Var2;
        int i5;
        this.S0 = 0;
        this.T0 = -1;
        final fib fibVar = (fib) this;
        ap3 ap3Var = new ap3(fibVar);
        this.Y0 = ap3Var;
        Paint paint = new Paint(1);
        this.l1 = paint;
        Paint paint2 = new Paint(1);
        this.m1 = paint2;
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.t1 = paint3;
        rnb rnbVar = new rnb(1.0f, 0.016773745f, -1);
        this.u1 = rnbVar;
        this.y1 = new Paint(1);
        qj4 qj4Var = new qj4(fibVar, (byte) 21);
        this.g2 = qj4Var;
        this.h2 = new float[2];
        this.k2 = false;
        this.m2 = new int[2];
        new k97(fibVar, (byte) 5);
        setDelegate(this);
        this.Y1 = rm0Var;
        this.Z1 = m10Var;
        this.O1 = z;
        this.P1 = file;
        this.Q1 = z2;
        this.R1 = z3;
        this.G1 = ajbVar;
        this.L1 = i3;
        this.M1 = i4;
        this.a2 = qibVar;
        this.z1 = i;
        if (z2 && !z3 && lfbVar != null && lfbVar.L != null && !lfbVar.v()) {
            this.f2 = lfbVar;
            File file2 = lfbVar.L;
            gd1 gd1Var = (file2 != null && file2.exists() && DictationAsr.H(i)) ? new gd1(file2, qj4Var) : null;
            this.e2 = gd1Var;
            if (gd1Var != null) {
                gd1Var.d = new i28(fibVar, (byte) 0);
            }
        }
        xo5 xo5Var = new xo5(w73Var);
        this.A1 = xo5Var;
        this.z0 = os6Var;
        this.H0 = context instanceof BubbleActivity;
        id8 e = id8.e(i);
        e.i(0, true);
        rnbVar.a = e.c();
        rnbVar.c = e.i;
        wq3 wq3Var2 = new wq3("Paint", true);
        this.y0 = wq3Var2;
        this.w0 = bitmap;
        this.Z0 = i2;
        qgc qgcVar = new qgc();
        this.x0 = qgcVar;
        qgcVar.a = new mq6(fibVar, (byte) 25);
        View view = new View(context);
        this.R0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        u38 u38Var = new u38(getPaintingSize(), null, i2, rm0Var);
        if (lfbVar == null || !lfbVar.u) {
            wq3Var = wq3Var2;
            rm0Var2 = rm0Var;
        } else {
            wq3Var = wq3Var2;
            rm0Var2 = null;
        }
        d38 d38Var = new d38(fibVar, context, u38Var, bitmap, bitmap2, rm0Var2);
        this.I0 = d38Var;
        d38Var.setDelegate(new or3(fibVar));
        d38Var.setUndoStore(qgcVar);
        d38Var.setQueue(wq3Var);
        d38Var.setVisibility(4);
        tb tbVar = new tb((byte) 24, context, fibVar);
        this.J0 = tbVar;
        tbVar.setVisibility(4);
        e38 e38Var = new e38(fibVar, context, new yi4(fibVar, (byte) 24));
        this.L0 = e38Var;
        this.J1 = lfbVar;
        this.K1 = arrayList;
        if (this.L1 > 0 && this.M1 > 0) {
            I0();
        }
        e38Var.setVisibility(4);
        this.K0 = new s28(fibVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M0 = frameLayout;
        frameLayout.setPadding(pl.M(4.0f), pl.M(12.0f), pl.M(4.0f), pl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, j0f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.h1 = imageView;
        imageView.setImageResource(2131232555);
        imageView.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
        imageView.setBackground(lvb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fib fibVar2 = fibVar;
                switch (b) {
                    case 0:
                        if (fibVar2.v1) {
                            fibVar2.J0(false);
                            return;
                        } else if (fibVar2.o2) {
                            fibVar2.u0(true);
                            return;
                        } else if (fibVar2.E0) {
                            fibVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = fibVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        d38 d38Var2 = fibVar2.I0;
                        if (d38Var2 != null && (d38Var2.getCurrentBrush() instanceof t11)) {
                            d38Var2.b();
                            fibVar2.e1.setSelectedIndex(1);
                            fibVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        fibVar2.x0.c();
                        return;
                    case 2:
                        d38 d38Var3 = fibVar2.I0;
                        qgc qgcVar2 = fibVar2.x0;
                        if (qgcVar2.a()) {
                            if (d38Var3 != null && (d38Var3.getCurrentBrush() instanceof t11)) {
                                d38Var3.b();
                                fibVar2.e1.setSelectedIndex(1);
                                fibVar2.s((u11) u11.a.get(0));
                            }
                            if (d38Var3 != null) {
                                d38Var3.a();
                            }
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            fibVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = fibVar2.D0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (fibVar2.o2) {
                            fibVar2.u0(false);
                        }
                        fibVar2.D0(fibVar2.D0);
                        fibVar2.E0(null, true);
                        return;
                    default:
                        fibVar2.E0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, j0f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(lvb.f0(822083583, 7, -1));
        linearLayout.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0(2131746941, null));
        linearLayout.addView(tg4.k(context, 2131232556), j0f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, j0f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new w10((byte) 12));
        frameLayout.addView(linearLayout, j0f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        textView2.setBackground(lvb.f0(822083583, 7, -1));
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        textView2.setText(ag6.M0(2131746953, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fib fibVar2 = fibVar;
                switch (b) {
                    case 0:
                        if (fibVar2.v1) {
                            fibVar2.J0(false);
                            return;
                        } else if (fibVar2.o2) {
                            fibVar2.u0(true);
                            return;
                        } else if (fibVar2.E0) {
                            fibVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = fibVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        d38 d38Var2 = fibVar2.I0;
                        if (d38Var2 != null && (d38Var2.getCurrentBrush() instanceof t11)) {
                            d38Var2.b();
                            fibVar2.e1.setSelectedIndex(1);
                            fibVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        fibVar2.x0.c();
                        return;
                    case 2:
                        d38 d38Var3 = fibVar2.I0;
                        qgc qgcVar2 = fibVar2.x0;
                        if (qgcVar2.a()) {
                            if (d38Var3 != null && (d38Var3.getCurrentBrush() instanceof t11)) {
                                d38Var3.b();
                                fibVar2.e1.setSelectedIndex(1);
                                fibVar2.s((u11) u11.a.get(0));
                            }
                            if (d38Var3 != null) {
                                d38Var3.a();
                            }
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            fibVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = fibVar2.D0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (fibVar2.o2) {
                            fibVar2.u0(false);
                        }
                        fibVar2.D0(fibVar2.D0);
                        fibVar2.E0(null, true);
                        return;
                    default:
                        fibVar2.E0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = xq8.l(frameLayout, textView2, j0f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.j1 = l;
        l.setBackground(lvb.f0(822083583, 7, -1));
        l.setText(ag6.M0(2131752058, null));
        l.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(pl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fib fibVar2 = fibVar;
                switch (b) {
                    case 0:
                        if (fibVar2.v1) {
                            fibVar2.J0(false);
                            return;
                        } else if (fibVar2.o2) {
                            fibVar2.u0(true);
                            return;
                        } else if (fibVar2.E0) {
                            fibVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = fibVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        d38 d38Var2 = fibVar2.I0;
                        if (d38Var2 != null && (d38Var2.getCurrentBrush() instanceof t11)) {
                            d38Var2.b();
                            fibVar2.e1.setSelectedIndex(1);
                            fibVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        fibVar2.x0.c();
                        return;
                    case 2:
                        d38 d38Var3 = fibVar2.I0;
                        qgc qgcVar2 = fibVar2.x0;
                        if (qgcVar2.a()) {
                            if (d38Var3 != null && (d38Var3.getCurrentBrush() instanceof t11)) {
                                d38Var3.b();
                                fibVar2.e1.setSelectedIndex(1);
                                fibVar2.s((u11) u11.a.get(0));
                            }
                            if (d38Var3 != null) {
                                d38Var3.a();
                            }
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            fibVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = fibVar2.D0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (fibVar2.o2) {
                            fibVar2.u0(false);
                        }
                        fibVar2.D0(fibVar2.D0);
                        fibVar2.E0(null, true);
                        return;
                    default:
                        fibVar2.E0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = xq8.l(frameLayout, l, j0f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.k1 = l2;
        l2.setBackground(lvb.f0(822083583, 7, -1));
        l2.setText(ag6.M0(2131751311, null));
        l2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(pl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fib fibVar2 = fibVar;
                switch (b) {
                    case 0:
                        if (fibVar2.v1) {
                            fibVar2.J0(false);
                            return;
                        } else if (fibVar2.o2) {
                            fibVar2.u0(true);
                            return;
                        } else if (fibVar2.E0) {
                            fibVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = fibVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        d38 d38Var2 = fibVar2.I0;
                        if (d38Var2 != null && (d38Var2.getCurrentBrush() instanceof t11)) {
                            d38Var2.b();
                            fibVar2.e1.setSelectedIndex(1);
                            fibVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        fibVar2.x0.c();
                        return;
                    case 2:
                        d38 d38Var3 = fibVar2.I0;
                        qgc qgcVar2 = fibVar2.x0;
                        if (qgcVar2.a()) {
                            if (d38Var3 != null && (d38Var3.getCurrentBrush() instanceof t11)) {
                                d38Var3.b();
                                fibVar2.e1.setSelectedIndex(1);
                                fibVar2.s((u11) u11.a.get(0));
                            }
                            if (d38Var3 != null) {
                                d38Var3.a();
                            }
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            fibVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = fibVar2.D0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (fibVar2.o2) {
                            fibVar2.u0(false);
                        }
                        fibVar2.D0(fibVar2.D0);
                        fibVar2.E0(null, true);
                        return;
                    default:
                        fibVar2.E0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, j0f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        f38 f38Var = new f38(fibVar, context, e);
        this.N0 = f38Var;
        f38Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), 0);
        f38Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(f38Var, j0f.e(-1, 104, 80));
        v18 v18Var = new v18(context, (lfbVar == null || lfbVar.v() || lfbVar.u || rm0Var == null) ? false : true);
        this.e1 = v18Var;
        v18Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        v18Var.setDelegate(this);
        v18Var.setSelectedIndex(1);
        f38Var.addView(v18Var, j0f.c(48.0f, -1));
        s18 s18Var = new s18(context);
        this.f1 = s18Var;
        s18Var.setPadding(pl.M(16.0f), 0, pl.M(8.0f), 0);
        s18Var.setVisibility(8);
        s18Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                fib fibVar2 = fibVar;
                switch (b) {
                    case 0:
                        rnb rnbVar2 = fibVar2.u1;
                        fibVar2.G0(rnbVar2);
                        id8.e(i6).j(rnbVar2.c);
                        return;
                    default:
                        fibVar2.f1.setTypeface(id8.e(i6).j);
                        return;
                }
            }
        });
        s18Var.setAlignment(id8.e(i).g);
        f38Var.addView(s18Var, j0f.c(48.0f, -1));
        s28 s28Var = new s28(fibVar, context, (byte) 0);
        this.O0 = s28Var;
        addView(s28Var, j0f.c(-1.0f, -1));
        d28 d28Var = new d28(context);
        this.g1 = d28Var;
        d28Var.setVisibility(8);
        d28Var.setOnItemClickListener(new fk4(fibVar, (byte) 15));
        s18Var.setTypefaceListView(d28Var);
        s28Var.addView(d28Var, j0f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(lvb.v0(lvb.G8, xo5Var));
        t28 t28Var = new t28(fibVar, context);
        this.q1 = t28Var;
        t28Var.setVisibility(8);
        t28Var.setColorPalette(id8.e(i));
        t28Var.setColorListener(new tw(fibVar, (byte) 11));
        f38Var.addView(t28Var, j0f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        i18 i18Var = new i18(context);
        this.u0 = i18Var;
        i18Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        i18Var.setBackground(lvb.f0(1090519039, 1, -1));
        f38Var.addView(i18Var, j0f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        i18Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                fib fibVar2 = fibVar;
                switch (b) {
                    case 0:
                        if (fibVar2.v1) {
                            fibVar2.J0(false);
                            return;
                        } else if (fibVar2.o2) {
                            fibVar2.u0(true);
                            return;
                        } else if (fibVar2.E0) {
                            fibVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = fibVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        d38 d38Var2 = fibVar2.I0;
                        if (d38Var2 != null && (d38Var2.getCurrentBrush() instanceof t11)) {
                            d38Var2.b();
                            fibVar2.e1.setSelectedIndex(1);
                            fibVar2.s((u11) u11.a.get(0));
                            return;
                        }
                        fibVar2.x0.c();
                        return;
                    case 2:
                        d38 d38Var3 = fibVar2.I0;
                        qgc qgcVar2 = fibVar2.x0;
                        if (qgcVar2.a()) {
                            if (d38Var3 != null && (d38Var3.getCurrentBrush() instanceof t11)) {
                                d38Var3.b();
                                fibVar2.e1.setSelectedIndex(1);
                                fibVar2.s((u11) u11.a.get(0));
                            }
                            if (d38Var3 != null) {
                                d38Var3.a();
                            }
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            fibVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = fibVar2.D0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (fibVar2.o2) {
                            fibVar2.u0(false);
                        }
                        fibVar2.D0(fibVar2.D0);
                        fibVar2.E0(null, true);
                        return;
                    default:
                        fibVar2.E0(null, true);
                        return;
                }
            }
        });
        n18 n18Var = new n18(context);
        this.v0 = n18Var;
        n18Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        n18Var.setBackground(lvb.f0(1090519039, 1, -1));
        n18Var.setOnClickListener(new d05(fibVar, context, e, (byte) 12));
        f38Var.addView(n18Var, j0f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        m38 m38Var = new m38(context);
        this.X0 = m38Var;
        m38Var.setColorSwatch(rnbVar);
        m38Var.setRenderView(d38Var);
        m38Var.setValueOverride(ap3Var);
        rnbVar.c = ap3Var.get();
        m38Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                fib fibVar2 = fibVar;
                switch (b) {
                    case 0:
                        rnb rnbVar2 = fibVar2.u1;
                        fibVar2.G0(rnbVar2);
                        id8.e(i6).j(rnbVar2.c);
                        return;
                    default:
                        fibVar2.f1.setTypeface(id8.e(i6).j);
                        return;
                }
            }
        });
        addView(m38Var, j0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P0 = frameLayout2;
        addView(frameLayout2, j0f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pl.M(2.0f));
        F0(rnbVar, null, false);
        s((u11) u11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = pl.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), pl.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.I1 = new u28(fibVar, ajbVar, new d75(fibVar, ajbVar, (byte) 16));
        ez3.y1 = i5;
    }

    public static void H0(dtb dtbVar, int i) {
        int i2;
        dtbVar.setAlign(i);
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
        dtbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = ag6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        dtbVar.getEditText().setTextAlignment(i3);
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

    private sta getPaintingSize() {
        sta staVar = this.B0;
        if (staVar != null) {
            return staVar;
        }
        sta staVar2 = new sta(1080.0f, 1920.0f);
        this.B0 = staVar2;
        return staVar2;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            e38 e38Var = this.L0;
            if (i < e38Var.getChildCount()) {
                View childAt = e38Var.getChildAt(i);
                if (childAt instanceof dbb) {
                    ImageReceiver imageReceiver = ((dbb) childAt).z0;
                    u89 y = imageReceiver.y();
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
        rnb rnbVar = this.u1;
        int i2 = rnbVar.a;
        rnbVar.a = i;
        F0(rnbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new pn(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.F0 = i;
        j64 j64Var = this.D0;
        if (j64Var instanceof dtb) {
            ((dtb) j64Var).setType(i);
        }
        id8 e = id8.e(this.z1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.f1.e(i, true);
    }

    public void setTextWeightRange(j64 j64Var) {
        boolean z = j64Var instanceof ld1;
        m38 m38Var = this.X0;
        if (z) {
            m38Var.b(0.3f, 1.1f);
        } else {
            m38Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        g7 g7Var = new g7(this, context);
        this.Q0 = g7Var;
        g7Var.setClipToPadding(false);
        this.Q0.setOrientation(0);
        this.N0.addView(this.Q0, j0f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b1 = textView;
        textView.setText(ag6.M0(2131746951, null).toUpperCase());
        TextView textView2 = this.b1;
        int i = lvb.i6;
        xo5 xo5Var = this.A1;
        jwb.R(textView2, lvb.f0(lvb.v0(i, xo5Var), 7, -1), null, jwb.M(i), xo5Var);
        this.b1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.b1.setTextColor(-1);
        this.b1.setTextSize(1, 14.0f);
        this.b1.setGravity(1);
        this.b1.setTypeface(pl.o());
        this.b1.setSingleLine();
        this.b1.setOnClickListener(new View.OnClickListener(this) {
            public final j38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j38 j38Var = this.b;
                switch (b) {
                    case 0:
                        j38Var.B0();
                        return;
                    case 1:
                        j38Var.S0(2);
                        if (!(j38Var.D0 instanceof dtb)) {
                            j38Var.j2 = true;
                            j38Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (j38Var.E0) {
                            j38Var.E0(null, true);
                            return;
                        } else {
                            j38Var.S0(0);
                            return;
                        }
                }
            }
        });
        this.Q0.addView(this.b1, j0f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.c1 = textView3;
        textView3.setText(ag6.M0(2131746950, null).toUpperCase());
        jwb.R(this.c1, lvb.f0(lvb.v0(i, xo5Var), 7, -1), null, jwb.M(i), xo5Var);
        this.c1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.c1.setOnClickListener(new View.OnClickListener(this) {
            public final j38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j38 j38Var = this.b;
                switch (b) {
                    case 0:
                        j38Var.B0();
                        return;
                    case 1:
                        j38Var.S0(2);
                        if (!(j38Var.D0 instanceof dtb)) {
                            j38Var.j2 = true;
                            j38Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (j38Var.E0) {
                            j38Var.E0(null, true);
                            return;
                        } else {
                            j38Var.S0(0);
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
        this.Q0.addView(this.c1, j0f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.d1 = textView4;
        textView4.setText(ag6.M0(2131746949, null).toUpperCase());
        jwb.R(this.d1, lvb.f0(lvb.v0(i, xo5Var), 7, -1), null, jwb.M(i), xo5Var);
        this.d1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.d1.setTextColor(-1);
        this.d1.setTextSize(1, 14.0f);
        this.d1.setGravity(1);
        this.d1.setTypeface(pl.o());
        this.d1.setAlpha(0.6f);
        this.d1.setSingleLine();
        this.d1.setOnClickListener(new View.OnClickListener(this) {
            public final j38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j38 j38Var = this.b;
                switch (b) {
                    case 0:
                        j38Var.B0();
                        return;
                    case 1:
                        j38Var.S0(2);
                        if (!(j38Var.D0 instanceof dtb)) {
                            j38Var.j2 = true;
                            j38Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (j38Var.E0) {
                            j38Var.E0(null, true);
                            return;
                        } else {
                            j38Var.S0(0);
                            return;
                        }
                }
            }
        });
        this.Q0.addView(this.d1, j0f.l(1.0f, 0, -2));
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
    public final void A(j64 j64Var) {
        P0(false);
        N0(j64Var);
    }

    public abstract void A0(boolean z);

    public final void B0() {
        int i = this.S0;
        S0(1);
        postDelayed(new cl6(this, (byte) 13), 350L);
        y28 y28Var = new y28(this, getContext(), this.A1, i);
        this.i2 = y28Var;
        ajb ajbVar = this.G1;
        Objects.requireNonNull(ajbVar);
        y28Var.s1 = new ix4(ajbVar, (byte) 28);
        boolean[] zArr = {true};
        y28Var.setOnDismissListener(new m26(this, zArr, i, (byte) 1));
        y28Var.u1 = new n28(this);
        y28Var.E0(new r(this, zArr, y28Var, (byte) 2));
        y28Var.show();
        A0(true);
    }

    public final void C0(j64 j64Var) {
        this.x0.b(j64Var.getUUID(), new l28(this, j64Var, (byte) 0));
    }

    @Override
    public final void D() {
        Q0(true);
    }

    public final void D0(j64 j64Var) {
        j64 j64Var2 = this.D0;
        if (j64Var == j64Var2 && j64Var2 != null) {
            j64Var2.l(j64Var2.o0, false);
            E0(null, true);
            if (j64Var instanceof dtb) {
                ValueAnimator valueAnimator = this.V0;
                if (valueAnimator != null && this.T0 != 0) {
                    valueAnimator.cancel();
                }
                S0(0);
            }
        }
        this.L0.removeView(j64Var);
        e0();
        if (j64Var != null) {
            UUID uuid = j64Var.getUUID();
            qgc qgcVar = this.x0;
            qgcVar.b.remove(uuid);
            qgcVar.c.remove(uuid);
            pl.e3(new pub(qgcVar, (byte) 18));
        }
        m38 m38Var = this.X0;
        ap3 ap3Var = this.Y0;
        m38Var.setValueOverride(ap3Var);
        m38Var.setShowPreview(true);
        float f = ap3Var.get();
        rnb rnbVar = this.u1;
        rnbVar.c = f;
        F0(rnbVar, null, false);
        if (!this.l2 && (j64Var instanceof gw9)) {
            bjb bjbVar = ((fib) this).y2;
            qib qibVar = bjbVar.Y0;
            if (qibVar != null) {
                qibVar.s(null, null, true);
            }
            fib fibVar = bjbVar.w1;
            if (fibVar != null) {
                fibVar.p0();
            }
            rib ribVar = bjbVar.d1;
            if (ribVar != null) {
                ribVar.setHasRoundVideo(false);
            }
            lfb lfbVar = bjbVar.L1;
            if (lfbVar != null) {
                File file = lfbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    lfbVar = bjbVar.L1;
                    lfbVar.o0 = null;
                }
                if (lfbVar.p0 != null) {
                    try {
                        new File(bjbVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    bjbVar.L1.p0 = null;
                }
            }
        }
    }

    public final boolean E0(j64 j64Var, boolean z) {
        boolean z2;
        xzb xzbVar;
        xzb xzbVar2;
        za9 za9Var;
        int i;
        int i2;
        boolean z3 = j64Var instanceof dtb;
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
            dtb dtbVar = (dtb) j64Var;
            int gravity = dtbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            s18 s18Var = this.f1;
            s18Var.setAlignment(i);
            b28 typeface = dtbVar.getTypeface();
            if (typeface != null) {
                s18Var.setTypeface(typeface.a);
            }
            s18Var.e(dtbVar.getType(), true);
            this.O0.invalidate();
        }
        j64 j64Var2 = this.D0;
        if (j64Var2 != null) {
            if (j64Var2 == j64Var) {
                if (!j64Var.f0) {
                    if (j64Var instanceof fi6) {
                        fi6 fi6Var = (fi6) j64Var;
                        fi6Var.setType((fi6Var.getType() + 1) % fi6Var.getTypesCount());
                        return true;
                    } else if (j64Var instanceof b5d) {
                        b5d b5dVar = (b5d) j64Var;
                        b5dVar.setType((b5dVar.getType() + 1) % b5dVar.getTypesCount());
                        return true;
                    } else if (j64Var instanceof bb6) {
                        bb6 bb6Var = (bb6) j64Var;
                        qa6 qa6Var = bb6Var.s0;
                        if (qa6Var.e()) {
                            if (qa6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            qa6Var.setPreviewType(i3);
                            return true;
                        }
                        bb6Var.setType(bb6Var.getNextType());
                        return true;
                    } else if (!this.E0) {
                        if (j64Var instanceof dtb) {
                            this.G0 = true;
                            q0();
                            return true;
                        } else if (j64Var instanceof ka9) {
                            ka9 ka9Var = (ka9) j64Var;
                            if (this.W1 && this.U1 == j64Var) {
                                ka9Var.q(true);
                                return true;
                            }
                            ka9 ka9Var2 = this.U1;
                            if (ka9Var2 != null && ka9Var2 != ka9Var && (za9Var = this.T1) != null) {
                                za9Var.animate().alpha(0.0f).setListener(new v28(za9Var, (byte) 0));
                                this.T1 = null;
                                this.W1 = false;
                                this.V1 = 0.0f;
                            }
                            if (this.T1 == null) {
                                za9 za9Var2 = new za9(2, this.z1, new ov0(new w73(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.T1 = za9Var2;
                                vm0 vm0Var = new vm0(this.Y1, za9Var2, 0, false);
                                this.T1.setPadding(0, pl.M(22.0f), 0, pl.M(22.0f));
                                this.G1.addView(this.T1, j0f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(mo2.o(-16777216, 120));
                                this.T1.setDelegate(new w28(this, vm0Var, paint));
                                this.T1.m(null, null, true);
                            }
                            this.T1.setFragment(LaunchActivity.Q());
                            this.U1 = ka9Var;
                            P0(true);
                            return true;
                        } else {
                            N0(j64Var2);
                            return true;
                        }
                    } else if (j64Var2 instanceof dtb) {
                        pl.G3(((dtb) j64Var2).getFocusedView());
                        u0(false);
                    }
                }
                return true;
            }
            j64Var2.l(j64Var2.o0, false);
            j64 j64Var3 = this.D0;
            if (j64Var3 instanceof dtb) {
                ((dtb) j64Var3).r();
                if (!z3) {
                    this.E0 = false;
                    pl.v1(((dtb) this.D0).getFocusedView());
                    u0(false);
                }
            } else if ((j64Var3 instanceof gw9) && (xzbVar2 = ((fib) this).y2.a1) != null) {
                xzbVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        j64 j64Var4 = this.D0;
        this.D0 = j64Var;
        if ((j64Var4 instanceof dtb) && TextUtils.isEmpty(((dtb) j64Var4).getText()) && !(j64Var4 instanceof ld1)) {
            D0(j64Var4);
        }
        j64 j64Var5 = this.D0;
        if (j64Var4 != j64Var5 && (j64Var5 instanceof gw9) && (xzbVar = ((fib) this).y2.a1) != null) {
            xzbVar.l(true);
        }
        j64 j64Var6 = this.D0;
        ap3 ap3Var = this.Y0;
        rnb rnbVar = this.u1;
        m38 m38Var = this.X0;
        if (j64Var6 != null) {
            s28 s28Var = this.K0;
            j64Var6.o0 = s28Var;
            j64Var6.l(s28Var, true);
            j64 j64Var7 = this.D0;
            if (j64Var7 instanceof dtb) {
                dtb dtbVar2 = (dtb) j64Var7;
                dtbVar2.getSwatch().c = rnbVar.c;
                dtbVar2.B0 = false;
                G0(dtbVar2.getSwatch());
                setTextWeightRange(dtbVar2);
                m38Var.setValueOverride(new q26(dtbVar2, (int) (this.B0.a / 9.0f), (byte) 1));
                m38Var.setShowPreview(false);
            } else {
                m38Var.setValueOverride(ap3Var);
                m38Var.setShowPreview(true);
                rnbVar.c = ap3Var.get();
                F0(rnbVar, null, false);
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
            m38Var.setValueOverride(ap3Var);
            m38Var.setShowPreview(true);
            rnbVar.c = ap3Var.get();
            F0(rnbVar, null, false);
            z4 = z2;
        }
        V0();
        return z4;
    }

    public final void F0(rnb rnbVar, Integer num, boolean z) {
        rnb rnbVar2 = this.u1;
        if (rnbVar2 != rnbVar) {
            rnbVar2.a = rnbVar.a;
            rnbVar2.b = rnbVar.b;
            rnbVar2.c = rnbVar.c;
            int i = this.z1;
            id8.e(i).h(rnbVar.a, true);
            id8.e(i).j(rnbVar.c);
        }
        int i2 = rnbVar.a;
        d38 d38Var = this.I0;
        d38Var.setColor(i2);
        d38Var.setBrushSize(rnbVar.c);
        int i3 = rnbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new i54(this, num, i3, (byte) 2));
            duration.start();
        } else {
            f38 f38Var = this.N0;
            if (f38Var != null) {
                f38Var.invalidate();
            }
        }
        j64 j64Var = this.D0;
        if (j64Var instanceof dtb) {
            if (!this.d2) {
                ((dtb) j64Var).setSwatch(new rnb(rnbVar.b, rnbVar.c, rnbVar.a));
            }
        } else if (z) {
            if (j64Var instanceof fi6) {
                ((fi6) j64Var).setColor(rnbVar.a);
                ((fi6) this.D0).setType(3);
            } else if (j64Var instanceof b5d) {
                ((b5d) j64Var).setColor(rnbVar.a);
                ((b5d) this.D0).setType(3);
            } else if (j64Var instanceof bb6) {
                ((bb6) j64Var).setColor(rnbVar.a);
                ((bb6) this.D0).setType(0);
            }
        }
    }

    public final void G0(rnb rnbVar) {
        F0(rnbVar, null, false);
    }

    public final void I0() {
        int i;
        cmc cmcVar;
        float f;
        j64 j64Var;
        j64 j64Var2;
        rx3[] rx3VarArr;
        j64 j64Var3;
        ArrayList arrayList = this.K1;
        if (arrayList != null) {
            lfb lfbVar = this.J1;
            this.J1 = null;
            this.K1 = null;
            int size = arrayList.size();
            boolean z = false;
            ld1 ld1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.L0;
                if (i2 < size) {
                    cmc cmcVar2 = (cmc) arrayList.get(i2);
                    byte b = cmcVar2.a;
                    if (b == 11) {
                        if (ld1Var != null) {
                            ld1Var.u(cmcVar2.V, cmcVar2.W, cmcVar2.j, cmcVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            ld1 g0 = g0();
                            g0.setType(cmcVar2.b);
                            g0.setTypeface(cmcVar2.n);
                            g0.setBaseFontSize(cmcVar2.m);
                            H0(g0, cmcVar2.p);
                            rnb swatch = g0.getSwatch();
                            swatch.a = cmcVar2.l;
                            g0.setSwatch(swatch);
                            g0.u(cmcVar2.V, cmcVar2.W, cmcVar2.j, cmcVar2.X);
                            f = 1.0f;
                            i = i2;
                            ld1Var = g0;
                            j64Var3 = g0;
                            cmcVar = cmcVar2;
                            j64Var = j64Var3;
                        }
                    } else if (b == 0) {
                        b38 m0 = m0(cmcVar2.C, cmcVar2.B);
                        if ((cmcVar2.b & 2) != 0) {
                            m0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = m0.getLayoutParams();
                        layoutParams.width = cmcVar2.q;
                        layoutParams.height = cmcVar2.r;
                        f = 1.0f;
                        i = i2;
                        j64Var3 = m0;
                        cmcVar = cmcVar2;
                        j64Var = j64Var3;
                    } else {
                        if (b == 1) {
                            dtb n0 = n0(z);
                            n0.setType(cmcVar2.b);
                            n0.setTypeface(cmcVar2.n);
                            n0.setBaseFontSize(cmcVar2.m);
                            SpannableString spannableString = new SpannableString(cmcVar2.j);
                            ArrayList arrayList2 = cmcVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                bmc bmcVar = (bmc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                pm pmVar = new pm(bmcVar.document_id, 1.0f, n0.getFontMetricsInt());
                                int i4 = bmcVar.offset;
                                spannableString.setSpan(pmVar, i4, bmcVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = ux3.m(spannableString, n0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (rx3VarArr = (rx3[]) ((Spanned) m).getSpans(0, m.length(), rx3.class)) != null) {
                                for (rx3 rx3Var : rx3VarArr) {
                                    rx3Var.b = 0.85f;
                                }
                            }
                            n0.setText(m);
                            H0(n0, cmcVar2.p);
                            rnb swatch2 = n0.getSwatch();
                            swatch2.a = cmcVar2.l;
                            n0.setSwatch(swatch2);
                            j64Var2 = n0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                eg8 j0 = j0(cmcVar2.j, false);
                                j0.J0 = cmcVar2.u;
                                j0.D0 = false;
                                if ((cmcVar2.b & 2) != 0) {
                                    j0.r(false);
                                }
                                if ((cmcVar2.b & 16) != 0) {
                                    j0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = j0.getLayoutParams();
                                layoutParams2.width = cmcVar2.q;
                                layoutParams2.height = cmcVar2.r;
                                j64Var2 = j0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = lfbVar.v;
                                boolean z2 = lfbVar.K;
                                this.j2 = true;
                                f = 1.0f;
                                cmcVar = cmcVar2;
                                j64 a38Var = new a38(this, getContext(), d0(), arrayList5, this.Y1, z2, this.Z1);
                                a38Var.setDelegate(this);
                                r15.addView(a38Var);
                                e0();
                                if (cmcVar.q > 0 && cmcVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = a38Var.getLayoutParams();
                                    layoutParams3.width = cmcVar.q;
                                    layoutParams3.height = cmcVar.r;
                                }
                                j64Var = a38Var;
                            } else {
                                cmcVar = cmcVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    fi6 i0 = i0(cmcVar.O, cmcVar.N);
                                    int i5 = cmcVar.l;
                                    if (i5 != 0) {
                                        i0.setColor(i5);
                                    }
                                    i0.setType(cmcVar.b);
                                    j64Var = i0;
                                } else {
                                    if (b == 8) {
                                        y4d y4dVar = cmcVar.P;
                                        if (y4dVar != null) {
                                            b5d o0 = o0(y4dVar);
                                            int i6 = cmcVar.l;
                                            if (i6 != 0) {
                                                o0.setColor(i6);
                                            }
                                            o0.setType(cmcVar.b);
                                            j64Var = o0;
                                        }
                                    } else if (b == 7) {
                                        bb6 h0 = h0(cmcVar.a0);
                                        qa6 qa6Var = h0.s0;
                                        int i7 = cmcVar.l;
                                        if (i7 != 0) {
                                            h0.setColor(i7);
                                        }
                                        boolean e = qa6Var.e();
                                        int i8 = qa6Var.h;
                                        int i9 = qa6Var.f;
                                        if (e) {
                                            qa6Var.setPreviewType(cmcVar.b);
                                        }
                                        byte b2 = cmcVar.b;
                                        if (b2 == -1) {
                                            h0.setType(3);
                                            qa6Var.d();
                                            cmcVar.q = ((int) Math.ceil(qa6Var.b0)) + i9 + i9;
                                            cmcVar.r = ((int) Math.ceil(qa6Var.c0)) + i8 + i8;
                                            PointF position = h0.getPosition();
                                            position.y = (this.M1 * 0.3f) + position.y;
                                            h0.setPosition(position);
                                        } else {
                                            h0.setType(b2);
                                            j64Var = h0;
                                        }
                                    } else if (b == 4) {
                                        ka9 k0 = k0(false);
                                        k0.s(nb9.d(cmcVar.N.reaction), false);
                                        if (cmcVar.N.flipped) {
                                            k0.r(false);
                                        }
                                        j64Var = k0;
                                        if (cmcVar.N.dark) {
                                            k0.q(false);
                                            j64Var = k0;
                                        }
                                    } else if (b == 5 && lfbVar.o0 != null) {
                                        gw9 l0 = l0(lfbVar.p0, false);
                                        bjb bjbVar = ((fib) this).y2;
                                        qib qibVar = bjbVar.Y0;
                                        if (qibVar != null) {
                                            qibVar.x = l0;
                                            bnc bncVar = qibVar.y;
                                            if (bncVar != null) {
                                                bncVar.z0(l0.w0);
                                            }
                                        }
                                        rib ribVar = bjbVar.d1;
                                        if (ribVar != null) {
                                            ribVar.setHasRoundVideo(true);
                                        }
                                        j64Var = l0;
                                        if ((cmcVar.b & 2) != 0) {
                                            boolean z3 = !l0.t0;
                                            l0.t0 = z3;
                                            l0.u0.f(z3, true);
                                            l0.invalidate();
                                            j64Var = l0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        cmcVar = cmcVar2;
                        f = 1.0f;
                        j64Var = j64Var2;
                    }
                    j64Var.setX((cmcVar.c * this.L1) - (((f - cmcVar.v) * cmcVar.q) / 2.0f));
                    j64Var.setY((cmcVar.d * this.M1) - (((f - cmcVar.v) * cmcVar.r) / 2.0f));
                    j64Var.setPosition(new PointF((cmcVar.q / 2.0f) + j64Var.getX(), (cmcVar.r / 2.0f) + j64Var.getY()));
                    j64Var.setScale(cmcVar.v);
                    j64Var.setRotation((float) (((-cmcVar.e) / 3.141592653589793d) * 180.0d));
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
            axa axaVar = this.w1;
            if (axaVar != null) {
                axaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            axa axaVar2 = new axa(new zn4(f));
            this.w1 = axaVar2;
            bxa bxaVar = new bxa();
            if (!z) {
                f2 = 0.0f;
            }
            bxaVar.i = f2;
            bxaVar.b(1250.0f);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            if (!this.I1.c() && this.r2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.N0.getTranslationY();
            final float alpha = this.v0.getAlpha();
            final ViewGroup barView = getBarView();
            this.w1.b(new uu3() {
                @Override
                public final void a(axa axaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    j38 j38Var = j38.this;
                    f38 f38Var = j38Var.N0;
                    float f6 = f3 / 1000.0f;
                    j38Var.x1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(j38Var.x1, 0.25f) * pl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(j38Var.x1, 0.25f) / 0.25f));
                    t28 t28Var = j38Var.q1;
                    float f9 = j38Var.x1;
                    boolean z3 = z;
                    t28Var.H1(z3, f9);
                    n18 n18Var = j38Var.v0;
                    n18Var.setProgress(j38Var.x1);
                    i18 i18Var = j38Var.u0;
                    i18Var.setProgress(j38Var.x1);
                    j38Var.Q0.setTranslationY(pl.M(32.0f) * j38Var.x1);
                    AnimatorSet animatorSet = j38Var.H1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = j38Var.x1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        n18Var.setAlpha(pl.T1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        i18Var.setAlpha(pl.T1(f11, f7, f10));
                        float M = pl.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        f38Var.setTranslationY(translationY - (M * i));
                    }
                    f38Var.invalidate();
                    if (viewGroup == j38Var.f1) {
                        j38Var.O0.invalidate();
                    }
                }
            });
            this.w1.a(new h28(this, z, (byte) 0));
            this.w1.h();
            if (z) {
                t28 t28Var = this.q1;
                t28Var.setVisibility(0);
                t28Var.setSelectedColorIndex(id8.e(this.z1).d());
            }
        }
    }

    public final void K0(int i) {
        boolean z;
        s18 s18Var = this.f1;
        u28 u28Var = this.I1;
        if (i == 1) {
            s44 s44Var = this.n2;
            if (s44Var != null && s44Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            s44 s44Var2 = this.n2;
            ajb ajbVar = this.G1;
            if (s44Var2 != null && s44Var2.d1 != nic.t0) {
                ajbVar.removeView(s44Var2);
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
                this.n2.setDelegate(new c38(this));
                ajbVar.addView(this.n2);
            }
            this.n2.setVisibility(0);
            this.o2 = true;
            s44 s44Var4 = this.n2;
            if (this.t2 <= 0) {
                if (pl.Q1()) {
                    this.t2 = pl.M(150.0f);
                } else {
                    this.t2 = kh7.d1().getInt("kbd_height", pl.M(200.0f));
                }
            }
            int i2 = this.u2;
            if (i2 <= 0) {
                if (pl.Q1()) {
                    i2 = pl.M(150.0f);
                    this.u2 = i2;
                } else {
                    i2 = kh7.d1().getInt("kbd_height_land3", pl.M(200.0f));
                    this.u2 = i2;
                }
            }
            Point point = pl.q;
            if (point.x <= point.y) {
                i2 = this.t2;
            }
            int paddingUnderContainer = ajbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s44Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            s44Var4.setLayoutParams(layoutParams);
            if (!pl.E && !pl.Q1()) {
                j64 j64Var = this.D0;
                if (j64Var instanceof dtb) {
                    pl.v1(((dtb) j64Var).getEditText());
                }
            }
            this.r2 = paddingUnderContainer;
            u28Var.a();
            requestLayout();
            j02 emojiButton = s18Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(h02.d, true);
            }
            if (!z) {
                if (this.p2) {
                    this.s2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r2, 0.0f);
                    ofFloat.addUpdateListener(new e28(this, (byte) 1));
                    ofFloat.addListener(new x28(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                }
            }
        } else {
            j02 emojiButton2 = s18Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(h02.e, true);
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
                u28Var.a();
            }
            requestLayout();
        }
        T0();
    }

    public final void L0(bb6 bb6Var) {
        agb agbVar = new agb(getContext(), this.A1, this.a2, new d75(this, bb6Var, (byte) 18));
        if (bb6Var != null) {
            pa6 pa6Var = bb6Var.w0;
            agbVar.T1 = true;
            dw3 dw3Var = agbVar.Q1;
            dw3 dw3Var2 = agbVar.P1;
            if (pa6Var != null) {
                agbVar.X1 = pa6Var.d;
                agbVar.Y1 = false;
                dw3Var2.setText(pa6Var.c);
                dw3Var.setText(pa6Var.b);
                agbVar.d2 = !TextUtils.isEmpty(pa6Var.b);
                agbVar.e2 = pa6Var.f;
                agbVar.f2 = pa6Var.e;
            } else {
                dw3Var2.setText("");
                dw3Var.setText("");
                agbVar.e2 = true;
                agbVar.f2 = false;
            }
            String M0 = ag6.M0(2131744236, null);
            b61 b61Var = agbVar.S1;
            b61Var.i(M0, false, true);
            j94 j94Var = agbVar.O1;
            if (j94Var != null) {
                j94Var.O(false);
            }
            b61Var.setEnabled(agbVar.V0(dw3Var2.getText().toString()));
            agbVar.T1 = false;
        }
        agbVar.setOnDismissListener(new r28(this, (byte) 1));
        agbVar.show();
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
                kh7.d1().edit().putInt("kbd_height_land3", this.u2).commit();
            } else {
                this.t2 = i;
                kh7.d1().edit().putInt("kbd_height", this.t2).commit();
            }
        }
        boolean z4 = this.o2;
        u28 u28Var = this.I1;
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
                u28Var.a();
                requestLayout();
            }
        }
        if (this.v2 == i && this.w2 == z) {
            return;
        }
        this.v2 = i;
        this.w2 = z;
        boolean z5 = this.p2;
        j64 j64Var = this.D0;
        if (j64Var instanceof dtb) {
            if (((dtb) j64Var).getEditText().isFocused() && u28Var.c()) {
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
            u28Var.a();
            requestLayout();
        }
        V0();
        if (z5 && !this.p2 && this.r2 > 0 && this.s2) {
            this.s2 = false;
        }
        T0();
    }

    public final void M0(fi6 fi6Var, yjc yjcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        w22 w22Var = new w22(getContext(), new z28(this, yjcVar), false, true, false, this.A1);
        w22Var.d3 = new yrf((byte) 22);
        q12 q12Var = w22Var.B2;
        if (fi6Var != null && (messageMedia = fi6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            w22Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            w22Var.P0 = true;
            q12Var.setVisibility(8);
        } else if (this.O1) {
            w22Var.x4 = this.Q1;
            w22Var.y4 = this.P1;
            w22Var.P0 = true;
            q12Var.setVisibility(8);
        } else {
            w22Var.P0 = true;
            q12Var.setVisibility(8);
        }
        w22Var.setOnDismissListener(new r28(this, (byte) 0));
        w22Var.v0();
        w22Var.show();
    }

    public final void N0(j64 j64Var) {
        if (j64Var instanceof o87) {
            n8 n8Var = this.B1;
            if (n8Var != null && n8Var.isShowing()) {
                this.B1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.m2;
        j64Var.getLocationInWindow(iArr);
        float scaleX = j64Var.getScaleX() * j64Var.getWidth();
        e38 e38Var = this.L0;
        float scaleX2 = e38Var.getScaleX() * scaleX;
        float scaleY = j64Var.getScaleY();
        float scaleY2 = e38Var.getScaleY() * scaleY * j64Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        O0(new l28(this, j64Var, (byte) 1), this, 51, i, i2 - pl.M(32.0f), true);
    }

    public final void O0(Runnable runnable, j38 j38Var, int i, int i2, int i3, boolean z) {
        n8 n8Var = this.B1;
        if (n8Var != null && n8Var.isShowing()) {
            this.B1.d(true);
            return;
        }
        if (this.C1 == null) {
            this.D1 = new Rect();
            i38 i38Var = new i38(this, getContext());
            this.C1 = i38Var;
            i38Var.setAnimationEnabled(true);
            this.C1.setOnTouchListener(new b7(this, (byte) 12));
            this.C1.setDispatchKeyEventListener(new n28(this));
            this.C1.setShownFromBottom(true);
        }
        i38 i38Var2 = this.C1;
        i38Var2.a0 = z;
        i38Var2.d();
        runnable.run();
        if (this.B1 == null) {
            n8 n8Var2 = new n8(this.C1, -2, -2);
            this.B1 = n8Var2;
            n8Var2.b = true;
            n8Var2.setAnimationStyle(2131755191);
            this.B1.setOutsideTouchable(true);
            this.B1.setClippingEnabled(true);
            this.B1.setInputMethodMode(2);
            this.B1.setSoftInputMode(0);
            this.B1.getContentView().setFocusableInTouchMode(true);
            this.B1.setOnDismissListener(new y6(this, (byte) 6));
        }
        this.C1.measure(View.MeasureSpec.makeMeasureSpec(pl.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(10000.0f), Integer.MIN_VALUE));
        this.B1.setFocusable(true);
        int measuredWidth = i2 - (this.C1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.C1.getMeasuredHeight();
        this.B1.showAtLocation(j38Var, i, measuredWidth, measuredHeight);
        n8.i(this.C1);
        Drawable mutate = getContext().getResources().getDrawable(2131232590).mutate();
        i38 i38Var3 = this.C1;
        if (z) {
            i38Var3.setBackgroundDrawable(new um0(new vm0(this.Y1, i38Var3, 5, false), measuredWidth, measuredHeight, mutate, pl.O(8.3f)));
            return;
        }
        i38Var3.setBackgroundDrawable(mutate);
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
                    ofFloat.addUpdateListener(new e28(this, (byte) 2));
                    ofFloat.addListener(new ki4((byte) 17, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(j63.g);
                    ofFloat.start();
                    return;
                }
                this.U1 = null;
                if (this.T1.getReactionsWindow() != null) {
                    this.T1.getReactionsWindow().e();
                }
                this.T1.animate().alpha(0.0f).setDuration(150L).setListener(new x28(this, (byte) 0)).start();
            }
        }
    }

    public final void Q0(boolean z) {
        float f;
        if (this.o1 != z) {
            this.o1 = z;
            axa axaVar = this.p1;
            if (axaVar != null) {
                axaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            axa axaVar2 = new axa(new zn4(f));
            this.p1 = axaVar2;
            bxa bxaVar = new bxa();
            if (!z) {
                f2 = 0.0f;
            }
            bxaVar.i = f2;
            bxaVar.b(1250.0f);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            if (z) {
                d28 d28Var = this.g1;
                d28Var.setAlpha(0.0f);
                d28Var.setVisibility(0);
            }
            this.p1.b(new g20(this, (byte) 8));
            this.p1.a(new h28(this, z, (byte) 1));
            this.p1.h();
        }
    }

    @Override
    public final int R() {
        return this.I1.l - this.G1.getBottomPadding2();
    }

    public final PointF R0(j64 j64Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        os6 os6Var = this.z0;
        if (os6Var != null) {
            f3 = 200.0f / os6Var.c;
        }
        float f4 = 0.2f;
        if (j64Var != null) {
            PointF position = j64Var.getPosition();
            float min = Math.min(j64Var.getHeight(), j64Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (os6Var != null) {
            f5 = 100.0f / os6Var.c;
        }
        PointF d0 = d0();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                e38 e38Var = this.L0;
                if (i2 >= e38Var.getChildCount()) {
                    break;
                }
                View childAt = e38Var.getChildAt(i2);
                if ((childAt instanceof j64) && !(childAt instanceof o87)) {
                    PointF position2 = ((j64) childAt).getPosition();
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
            id8 e = id8.e(i3);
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
            int c = id8.e(i3).c();
            rnb rnbVar = this.u1;
            rnbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.d2 = z2;
            F0(rnbVar, null, false);
            this.d2 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.V0 = duration;
            duration.setInterpolator(j63.f);
            this.V0.addUpdateListener(new vk(this, viewGroup, viewGroup2, (byte) 3));
            this.V0.addListener(new fr1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.V0.start();
        }
    }

    public final void T0() {
        boolean z;
        u28 u28Var = this.I1;
        s18 s18Var = this.f1;
        if (s18Var != null) {
            if (u28Var.c()) {
                s18Var.a(2131231519);
            } else if (this.o2) {
                s18Var.a(2131231511);
            } else {
                s18Var.a(2131232050);
            }
        }
        if (!u28Var.c() && !this.o2) {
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
        j64 j64Var;
        ObjectAnimator objectAnimator = this.c2;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.I0.getParent();
        if (view == null) {
            return;
        }
        u28 u28Var = this.I1;
        if (((u28Var.c() && !u28Var.d) || this.r2 > 0) && (j64Var = this.D0) != null) {
            f = view.getScaleY() * (-(j64Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.c2 = ofFloat;
        ofFloat.setDuration(350L);
        this.c2.setInterpolator(j63.h);
        this.c2.start();
    }

    public final void V0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j38.V0():void");
    }

    @Override
    public final void a() {
        J0(true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G8));
        hashSet.add(Integer.valueOf(lvb.h5));
        hashSet.add(Integer.valueOf(lvb.j5));
        hashSet.add(Integer.valueOf(lvb.r5));
        hashSet.add(Integer.valueOf(lvb.zf));
        hashSet.add(Integer.valueOf(lvb.Cf));
        hashSet.add(Integer.valueOf(lvb.Ff));
        hashSet.add(Integer.valueOf(lvb.Jf));
        hashSet.add(Integer.valueOf(lvb.Ef));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Di));
        hashSet.add(Integer.valueOf(lvb.wi));
        hashSet.add(Integer.valueOf(lvb.vi));
        hashSet.add(Integer.valueOf(lvb.xi));
        hashSet.add(Integer.valueOf(lvb.yi));
        hashSet.add(Integer.valueOf(lvb.Bf));
        hashSet.add(Integer.valueOf(lvb.Af));
        hashSet.add(Integer.valueOf(lvb.a7));
    }

    @Override
    public final void b() {
        setTextType((this.F0 + 1) % 4);
    }

    @Override
    public final void c(int i) {
        j64 j64Var = this.D0;
        if (j64Var instanceof dtb) {
            H0((dtb) j64Var, i);
            id8 e = id8.e(this.z1);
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new mj7(this, view, (byte) 28)).start();
    }

    public final PointF d0() {
        e38 e38Var = this.L0;
        int measuredWidth = e38Var.getMeasuredWidth();
        int measuredHeight = e38Var.getMeasuredHeight();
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
        os6 os6Var;
        int i = 0;
        if ((view == this.I0 || view == this.J0 || view == this.L0 || view == this.K0) && (os6Var = this.z0) != null) {
            canvas.save();
            if (!this.H0) {
                i = pl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = os6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * os6Var.e)) / os6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * os6Var.f)) / os6Var.c);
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
        e38 e38Var = this.L0;
        boolean z2 = true;
        if (!z && !this.S1) {
            int i = 0;
            loop0: while (true) {
                if (i < e38Var.getChildCount()) {
                    View childAt = e38Var.getChildAt(i);
                    boolean z3 = childAt instanceof dtb;
                    int i2 = this.z1;
                    if (z3) {
                        CharSequence text = ((dtb) childAt).getText();
                        if (text instanceof Spanned) {
                            for (pm pmVar : (pm[]) ((Spanned) text).getSpans(0, text.length(), pm.class)) {
                                TLRPC.Document document = pmVar.document;
                                if (document == null) {
                                    document = em.e(i2, pmVar.getDocumentId());
                                }
                                if (document != null) {
                                    em.g(i2).e(document);
                                }
                                ze4.H(i2);
                                if (lfb.u(document, ze4.L(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof dbb) {
                        TLRPC.Document sticker = ((dbb) childAt).getSticker();
                        ze4.H(i2);
                        if (lfb.u(sticker, ze4.L(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof gw9) {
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
        for (int i3 = 0; i3 < e38Var.getChildCount(); i3++) {
            View childAt2 = e38Var.getChildAt(i3);
            if (childAt2 instanceof j64) {
                ((j64) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView f0(int i, String str) {
        TextView textView = new TextView(getContext());
        jwb.X(textView, lvb.E8, this.A1);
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
        sta paintingSize = getPaintingSize();
        PointF d0 = d0();
        d0.y *= 1.5f;
        ld1 ld1Var = new ld1(getContext(), d0, (int) ((paintingSize.a / 9.0f) * 0.5f), new rnb(1.0f, this.u1.c, -1));
        float f = paintingSize.a / 9.0f;
        m28 m28Var = new m28(this, (byte) 2);
        ld1Var.y0 = (int) (0.5f * f);
        ld1Var.z0 = (int) (f * 2.0f);
        ld1Var.A0 = m28Var;
        ld1Var.B0 = true;
        ld1Var.setStickyX(2);
        ld1Var.setDelegate(this);
        ld1Var.setMaxWidth(this.L1 - pl.M(32.0f));
        ld1Var.setTypeface(id8.e(this.z1).j);
        ld1Var.setType(3);
        gd1 gd1Var = this.e2;
        if (gd1Var != null) {
            gd1Var.b(ld1Var);
        } else {
            final qj4 qj4Var = this.g2;
            Objects.requireNonNull(qj4Var);
            ld1Var.setPositionProvider(new mq6(qj4Var, (byte) 26));
            ld1Var.setOnEditing(new fkc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            qj4Var.n(((Boolean) obj).booleanValue());
                            return;
                        default:
                            qj4Var.O(((Long) obj).longValue());
                            return;
                    }
                }
            });
            ld1Var.setOnSeek(new fkc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            qj4Var.n(((Boolean) obj).booleanValue());
                            return;
                        default:
                            qj4Var.O(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.L0.addView(ld1Var, j0f.c(-2.0f, -2));
        H0(ld1Var, 1);
        e0();
        os6 os6Var = this.z0;
        if (os6Var != null) {
            ld1Var.j(1.0f / os6Var.c);
            ld1Var.f(-(os6Var.k + os6Var.d));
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
        os6 os6Var = this.z0;
        if (os6Var != null) {
            return os6Var.d + os6Var.k;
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
        e38 e38Var = this.L0;
        int childCount = e38Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = e38Var.getChildAt(i);
            if (childAt instanceof dbb) {
                TLRPC.Document sticker = ((dbb) childAt).getSticker();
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
            } else if (childAt instanceof dtb) {
                CharSequence text = ((dtb) childAt).getText();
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

    public eh9 getRenderView() {
        return this.I0;
    }

    public j64 getSelectedEntity() {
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

    public final bb6 h0(pa6 pa6Var) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        e38 e38Var = this.L0;
        if (e38Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = e38Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pl.M(58.0f);
        bb6 bb6Var = new bb6(getContext(), R0, this.z1, pa6Var, f / 360.0f, M);
        if (R0.x == e38Var.getMeasuredWidth() / 2.0f) {
            bb6Var.setStickyX(2);
        }
        if (R0.y == e38Var.getMeasuredHeight() / 2.0f) {
            bb6Var.setStickyY(2);
        }
        rnb rnbVar = this.u1;
        if (rnbVar != null && (i = rnbVar.a) != -47814) {
            bb6Var.setColor(i);
        }
        bb6Var.setDelegate(this);
        bb6Var.setMaxWidth(M);
        e38Var.addView(bb6Var, j0f.c(-2.0f, -2));
        e0();
        os6 os6Var = this.z0;
        if (os6Var != null) {
            bb6Var.j(1.0f / os6Var.c);
            bb6Var.f(-(os6Var.k + os6Var.d));
        }
        return bb6Var;
    }

    @Override
    public final boolean i(j64 j64Var) {
        return E0(j64Var, true);
    }

    public final fi6 i0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        e38 e38Var = this.L0;
        if (e38Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = e38Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pl.M(58.0f);
        fi6 fi6Var = new fi6(getContext(), R0, this.z1, messageMedia, mediaArea, f / 240.0f, M);
        if (R0.x == e38Var.getMeasuredWidth() / 2.0f) {
            fi6Var.setStickyX(2);
        }
        if (R0.y == e38Var.getMeasuredHeight() / 2.0f) {
            fi6Var.setStickyY(2);
        }
        rnb rnbVar = this.u1;
        if (rnbVar != null && (i = rnbVar.a) != -47814) {
            fi6Var.setColor(i);
        }
        fi6Var.setDelegate(this);
        fi6Var.setMaxWidth(M);
        e38Var.addView(fi6Var, j0f.c(-2.0f, -2));
        e0();
        os6 os6Var = this.z0;
        if (os6Var != null) {
            fi6Var.j(1.0f / os6Var.c);
            fi6Var.f(-(os6Var.k + os6Var.d));
        }
        return fi6Var;
    }

    public final eg8 j0(String str, boolean z) {
        float f;
        sta staVar;
        this.j2 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ef4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        e38 e38Var = this.L0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.L1, e38Var.getMeasuredWidth()) * 0.5d);
            staVar = new sta(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.M1, e38Var.getMeasuredHeight()) * 0.5d);
            staVar = new sta(f * floor2, floor2);
        }
        sta staVar2 = staVar;
        Pair O0 = pl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = staVar2.a;
            staVar2.a = staVar2.b;
            staVar2.b = f2;
        }
        Context context = getContext();
        PointF d0 = d0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        eg8 eg8Var = new eg8(context, d0, staVar2, str, intValue);
        eg8Var.setDelegate(this);
        e38Var.addView(eg8Var);
        e0();
        return eg8Var;
    }

    public final ka9 k0(boolean z) {
        String str;
        sta staVar = new sta(pl.M(106.0f), pl.M(106.0f));
        PointF d0 = d0();
        e38 e38Var = this.L0;
        if (e38Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < e38Var.getChildCount(); i++) {
                    View childAt = e38Var.getChildAt(i);
                    if (o1f.a(d0.x, d0.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < pl.M(6.0f)) {
                        break;
                    }
                }
                d0.x = (e38Var.getMeasuredWidth() * 0.05f) + d0.x;
                d0.y = (e38Var.getMeasuredHeight() * 0.05f) + d0.y;
                d0.x = Utilities.i(d0.x, e38Var.getMeasuredWidth(), 0.0f);
                d0.y = Utilities.i(d0.y, e38Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? j64Var = new j64(getContext(), d0);
        j64Var.t0 = new ihb(j64Var);
        j64Var.u0 = new ihb(j64Var);
        j64Var.v0 = new ha9(j64Var);
        j64Var.w0 = new ha9(j64Var);
        um umVar = new um((View) j64Var);
        j64Var.y0 = umVar;
        um umVar2 = new um((View) j64Var);
        j64Var.z0 = umVar2;
        j64Var.B0 = 1.0f;
        j64Var.s0 = staVar;
        umVar2.e(true, 1.0f);
        umVar.e(true, 1.0f);
        ArrayList arrayList = sw6.d0(nic.t0).h;
        ha9 ha9Var = j64Var.v0;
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
        nb9 b = nb9.b(str);
        j64Var.x0 = b;
        ha9Var.e(b);
        j64Var.k();
        j64Var.setDelegate(this);
        e38Var.addView(j64Var);
        e0();
        if (z) {
            C0(j64Var);
            E0(j64Var, true);
        }
        return j64Var;
    }

    public final gw9 l0(String str, boolean z) {
        float f;
        this.j2 = true;
        this.l2 = true;
        p0();
        e38 e38Var = this.L0;
        int measuredWidth = e38Var.getMeasuredWidth();
        e38Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.L1;
        }
        float floor = (float) Math.floor(0.43f * f);
        sta staVar = new sta(floor, floor);
        gw9 gw9Var = new gw9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - pl.M(16.0f), (staVar.b / 2.0f) + pl.M(72.0f)), staVar, str);
        gw9Var.setDelegate(this);
        e38Var.addView(gw9Var);
        e0();
        if (z) {
            C0(gw9Var);
            post(new o28(this, gw9Var, (byte) 0));
        }
        this.l2 = false;
        return gw9Var;
    }

    public final b38 m0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        os6 os6Var = this.z0;
        if (os6Var != null) {
            f = -(os6Var.k + os6Var.d);
            f2 = 0.75f / os6Var.c;
        } else {
            f = 0.0f;
        }
        c36 c36Var = new c36(d0(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? dbbVar = new dbb(context, c36Var.a, c36Var.c, c36Var.b, new sta(floor, floor), document, obj);
        boolean C4 = e97.C4(document);
        ImageReceiver imageReceiver = dbbVar.z0;
        if (C4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        dbbVar.setDelegate(this);
        this.L0.addView(dbbVar);
        e0();
        return dbbVar;
    }

    public final dtb n0(boolean z) {
        sta paintingSize = getPaintingSize();
        PointF R0 = R0(null);
        dtb dtbVar = new dtb(getContext(), R0, (int) (paintingSize.a / 9.0f), "", this.u1, this.F0);
        float f = paintingSize.a / 9.0f;
        m28 m28Var = new m28(this, (byte) 0);
        dtbVar.y0 = (int) (0.5f * f);
        dtbVar.z0 = (int) (f * 2.0f);
        dtbVar.A0 = m28Var;
        float f2 = R0.x;
        e38 e38Var = this.L0;
        if (f2 == e38Var.getMeasuredWidth() / 2.0f) {
            dtbVar.setStickyX(2);
        }
        if (R0.y == e38Var.getMeasuredHeight() / 2.0f) {
            dtbVar.setStickyY(2);
        }
        dtbVar.setDelegate(this);
        dtbVar.setMaxWidth(this.L1 - pl.M(32.0f));
        int i = this.z1;
        dtbVar.setTypeface(id8.e(i).j);
        dtbVar.setType(id8.e(i).h);
        e38Var.addView(dtbVar, j0f.c(-2.0f, -2));
        e0();
        os6 os6Var = this.z0;
        if (os6Var != null) {
            dtbVar.j(1.0f / os6Var.c);
            dtbVar.f(-(os6Var.k + os6Var.d));
        }
        if (z) {
            C0(dtbVar);
            dtbVar.q();
            E0(dtbVar, false);
            dtbVar.getFocusedView().requestFocus();
            pl.G3(dtbVar.getFocusedView());
            this.E0 = true;
            int i2 = id8.e(i).g;
            s18 s18Var = this.f1;
            s18Var.d(i2, true);
            s18Var.setOutlineType(id8.e(i).h);
        }
        return dtbVar;
    }

    @Override
    public final boolean o() {
        return !(this.D0 instanceof o87);
    }

    public final b5d o0(y4d y4dVar) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        e38 e38Var = this.L0;
        if (e38Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = e38Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pl.M(58.0f);
        b5d b5dVar = new b5d(getContext(), R0, this.z1, y4dVar, f / 240.0f, M);
        if (R0.x == e38Var.getMeasuredWidth() / 2.0f) {
            b5dVar.setStickyX(2);
        }
        if (R0.y == e38Var.getMeasuredHeight() / 2.0f) {
            b5dVar.setStickyY(2);
        }
        rnb rnbVar = this.u1;
        if (rnbVar != null && (i = rnbVar.a) != -47814) {
            b5dVar.setColor(i);
        }
        b5dVar.setDelegate(this);
        b5dVar.setMaxWidth(M);
        e38Var.addView(b5dVar, j0f.c(-2.0f, -2));
        e0();
        os6 os6Var = this.z0;
        if (os6Var != null) {
            b5dVar.j(1.0f / os6Var.c);
            b5dVar.f(-(os6Var.k + os6Var.d));
        }
        return b5dVar;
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
            gd1Var.a.n(false);
        }
        this.g2.n(false);
        za9 za9Var = this.T1;
        if (za9Var != null) {
            pl.D2(za9Var);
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
        j64 j64Var = this.D0;
        if (j64Var != null) {
            j64Var.m();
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
            e38 e38Var = this.L0;
            if (i < e38Var.getChildCount()) {
                View childAt = e38Var.getChildAt(i);
                if (childAt instanceof gw9) {
                    if (this.D0 == childAt) {
                        E0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(j63.h).withEndAction(new o28(this, (gw9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract void q0();

    public final o87 r0() {
        int i = 0;
        while (true) {
            e38 e38Var = this.L0;
            if (i < e38Var.getChildCount()) {
                View childAt = e38Var.getChildAt(i);
                if (childAt instanceof o87) {
                    return (o87) childAt;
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
        m38 m38Var = this.X0;
        if (!z && !(u11Var instanceof q11)) {
            m38Var.b(0.05f, 1.0f);
        } else {
            m38Var.b(0.4f, 1.75f);
        }
        m38Var.setDrawCenter(!(u11Var instanceof t11));
        d38 d38Var = this.I0;
        if (d38Var.getCurrentBrush() instanceof t11) {
            this.W0 = true;
        }
        d38Var.setBrush(u11Var);
        rnb rnbVar = this.u1;
        int i = rnbVar.a;
        rnbVar.a = id8.e(this.z1).c();
        rnbVar.c = this.Y0.get();
        F0(rnbVar, Integer.valueOf(i), false);
        this.J0.invalidate();
    }

    public final android.graphics.Bitmap s0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.lfb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j38.s0(java.util.ArrayList, boolean, boolean, boolean, boolean, lfb):android.graphics.Bitmap");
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
            e38 e38Var = this.L0;
            if (i < e38Var.getChildCount()) {
                View childAt = e38Var.getChildAt(i);
                if (childAt instanceof dbb) {
                    ImageReceiver imageReceiver = ((dbb) childAt).z0;
                    u89 y = imageReceiver.y();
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
            j64 j64Var = this.D0;
            if (j64Var instanceof dtb) {
                this.I1.e = true;
                pl.G3(((dtb) j64Var).getEditText());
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
                ofFloat.addUpdateListener(new e28(this, (byte) 0));
                this.q2 = true;
                ofFloat.addListener(new x28(this, (byte) 2));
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
    public final int[] v(j64 j64Var) {
        int[] iArr = this.m2;
        iArr[0] = (int) j64Var.getPosition().x;
        iArr[1] = (int) j64Var.getPosition().y;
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
    public final id8 w() {
        return id8.e(this.z1);
    }

    public final void x0(id8 id8Var, Integer num) {
        id8Var.h(num.intValue(), true);
        id8Var.g();
        setNewColor(num.intValue());
        this.q1.setSelectedColorIndex(id8Var.d());
        this.N1 = null;
    }

    public final void y0(Integer num) {
        setNewColor(num.intValue());
        J0(false);
    }

    @Override
    public final void z() {
        O0(new m28(this, (byte) 4), this, 53, 0, getHeight(), false);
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
