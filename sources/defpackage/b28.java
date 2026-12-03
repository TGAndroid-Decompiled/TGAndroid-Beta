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
public abstract class b28 extends psa implements m08, h64, i08, nsa, jhb {
    public boolean A0;
    public final oo5 A1;
    public fsa B0;
    public m8 B1;
    public boolean C0;
    public a28 C1;
    public j64 D0;
    public Rect D1;
    public boolean E0;
    public Runnable E1;
    public int F0;
    public Runnable F1;
    public boolean G0;
    public final mhb G1;
    public final boolean H0;
    public AnimatorSet H1;
    public final v18 I0;
    public final m18 I1;
    public final tb J0;
    public vdb J1;
    public final k18 K0;
    public ArrayList K1;
    public final w18 L0;
    public int L1;
    public final FrameLayout M0;
    public int M1;
    public final x18 N0;
    public jo2 N1;
    public final k18 O0;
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
    public q99 T1;
    public float U0;
    public b99 U1;
    public ValueAnimator V0;
    public float V1;
    public boolean W0;
    public boolean W1;
    public final e28 X0;
    public boolean X1;
    public final fj4 Y0;
    public qm0 Y1;
    public final int Z0;
    public final l10 Z1;
    public BigInteger a1;
    public final chb a2;
    public TextView b1;
    public boolean b2;
    public TextView c1;
    public ObjectAnimator c2;
    public TextView d1;
    public boolean d2;
    public final n08 e1;
    public final fd1 e2;
    public final k08 f1;
    public final vdb f2;
    public final v08 g1;
    public final bo4 g2;
    public final ImageView h1;
    public final float[] h2;
    public final TextView i1;
    public q18 i2;
    public final TextView j1;
    public boolean j2;
    public final TextView k1;
    public boolean k2;
    public final Paint l1;
    public boolean l2;
    public final Paint m1;
    public final int[] m2;
    public float n1;
    public r44 n2;
    public boolean o1;
    public boolean o2;
    public mva p1;
    public boolean p2;
    public final l18 q1;
    public boolean q2;
    public final Paint r1;
    public int r2;
    public final Paint s1;
    public boolean s2;
    public final Paint t1;
    public int t2;
    public final a08 u0;
    public final dmb u1;
    public int u2;
    public final f08 v0;
    public boolean v1;
    public int v2;
    public final Bitmap w0;
    public mva w1;
    public boolean w2;
    public final afc x0;
    public float x1;
    public final vq3 y0;
    public final Paint y1;
    public final cs6 z0;
    public final int z1;

    public b28(Context context, boolean z, File file, boolean z2, boolean z3, mhb mhbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, vdb vdbVar, int i3, int i4, cs6 cs6Var, qm0 qm0Var, w73 w73Var, l10 l10Var, chb chbVar) {
        super(context, activity);
        vq3 vq3Var;
        qm0 qm0Var2;
        int i5;
        this.S0 = 0;
        this.T0 = -1;
        final rgb rgbVar = (rgb) this;
        fj4 fj4Var = new fj4(rgbVar, (byte) 21);
        this.Y0 = fj4Var;
        Paint paint = new Paint(1);
        this.l1 = paint;
        Paint paint2 = new Paint(1);
        this.m1 = paint2;
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.t1 = paint3;
        dmb dmbVar = new dmb(1.0f, 0.016773745f, -1);
        this.u1 = dmbVar;
        this.y1 = new Paint(1);
        bo4 bo4Var = new bo4(rgbVar, (byte) 22);
        this.g2 = bo4Var;
        this.h2 = new float[2];
        this.k2 = false;
        this.m2 = new int[2];
        new y87(rgbVar, (byte) 5);
        setDelegate(this);
        this.Y1 = qm0Var;
        this.Z1 = l10Var;
        this.O1 = z;
        this.P1 = file;
        this.Q1 = z2;
        this.R1 = z3;
        this.G1 = mhbVar;
        this.L1 = i3;
        this.M1 = i4;
        this.a2 = chbVar;
        this.z1 = i;
        if (z2 && !z3 && vdbVar != null && vdbVar.L != null && !vdbVar.v()) {
            this.f2 = vdbVar;
            File file2 = vdbVar.L;
            fd1 fd1Var = (file2 != null && file2.exists() && DictationAsr.x(i) && qp3.h()) ? new fd1(file2, bo4Var) : null;
            this.e2 = fd1Var;
            if (fd1Var != null) {
                fd1Var.d = new a18(rgbVar, (byte) 0);
            }
        }
        oo5 oo5Var = new oo5(w73Var);
        this.A1 = oo5Var;
        this.z0 = cs6Var;
        this.H0 = context instanceof BubbleActivity;
        zb8 e = zb8.e(i);
        e.i(0, true);
        dmbVar.a = e.c();
        dmbVar.c = e.i;
        vq3 vq3Var2 = new vq3("Paint", true);
        this.y0 = vq3Var2;
        this.w0 = bitmap;
        this.Z0 = i2;
        afc afcVar = new afc();
        this.x0 = afcVar;
        afcVar.a = new zp6(rgbVar, (byte) 25);
        View view = new View(context);
        this.R0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        l28 l28Var = new l28(getPaintingSize(), null, i2, qm0Var);
        if (vdbVar == null || !vdbVar.u) {
            vq3Var = vq3Var2;
            qm0Var2 = qm0Var;
        } else {
            vq3Var = vq3Var2;
            qm0Var2 = null;
        }
        v18 v18Var = new v18(rgbVar, context, l28Var, bitmap, bitmap2, qm0Var2);
        this.I0 = v18Var;
        v18Var.setDelegate(new zo3(rgbVar, (byte) 20));
        v18Var.setUndoStore(afcVar);
        v18Var.setQueue(vq3Var);
        v18Var.setVisibility(4);
        tb tbVar = new tb((byte) 24, context, rgbVar);
        this.J0 = tbVar;
        tbVar.setVisibility(4);
        w18 w18Var = new w18(rgbVar, context, new nz3(rgbVar, (byte) 24));
        this.L0 = w18Var;
        this.J1 = vdbVar;
        this.K1 = arrayList;
        if (this.L1 > 0 && this.M1 > 0) {
            I0();
        }
        w18Var.setVisibility(4);
        this.K0 = new k18(rgbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M0 = frameLayout;
        frameLayout.setPadding(ol.M(4.0f), ol.M(12.0f), ol.M(4.0f), ol.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, sye.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.h1 = imageView;
        imageView.setImageResource(2131232551);
        imageView.setPadding(ol.M(3.0f), ol.M(3.0f), ol.M(3.0f), ol.M(3.0f));
        imageView.setBackground(wtb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rgb rgbVar2 = rgbVar;
                switch (b) {
                    case 0:
                        if (rgbVar2.v1) {
                            rgbVar2.J0(false);
                            return;
                        } else if (rgbVar2.o2) {
                            rgbVar2.u0(true);
                            return;
                        } else if (rgbVar2.E0) {
                            rgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = rgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        v18 v18Var2 = rgbVar2.I0;
                        if (v18Var2 != null && (v18Var2.getCurrentBrush() instanceof s11)) {
                            v18Var2.b();
                            rgbVar2.e1.setSelectedIndex(1);
                            rgbVar2.s((t11) t11.a.get(0));
                            return;
                        }
                        rgbVar2.x0.c();
                        return;
                    case 2:
                        v18 v18Var3 = rgbVar2.I0;
                        afc afcVar2 = rgbVar2.x0;
                        if (afcVar2.a()) {
                            if (v18Var3 != null && (v18Var3.getCurrentBrush() instanceof s11)) {
                                v18Var3.b();
                                rgbVar2.e1.setSelectedIndex(1);
                                rgbVar2.s((t11) t11.a.get(0));
                            }
                            if (v18Var3 != null) {
                                v18Var3.a();
                            }
                            afcVar2.c.clear();
                            afcVar2.b.clear();
                            ol.d3(new cyb(afcVar2, (byte) 12));
                            rgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = rgbVar2.D0;
                        if (j64Var instanceof prb) {
                            ol.u1(((prb) j64Var).getFocusedView());
                        }
                        if (rgbVar2.o2) {
                            rgbVar2.u0(false);
                        }
                        rgbVar2.D0(rgbVar2.D0);
                        rgbVar2.E0(null, true);
                        return;
                    default:
                        rgbVar2.E0(null, true);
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
        linearLayout.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(of6.M0(2131746981, null));
        linearLayout.addView(ig4.k(context, 2131232552), sye.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, sye.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new v10((byte) 12));
        frameLayout.addView(linearLayout, sye.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.i1 = textView2;
        textView2.setBackground(wtb.f0(822083583, 7, -1));
        textView2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        textView2.setText(of6.M0(2131746993, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(ol.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rgb rgbVar2 = rgbVar;
                switch (b) {
                    case 0:
                        if (rgbVar2.v1) {
                            rgbVar2.J0(false);
                            return;
                        } else if (rgbVar2.o2) {
                            rgbVar2.u0(true);
                            return;
                        } else if (rgbVar2.E0) {
                            rgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = rgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        v18 v18Var2 = rgbVar2.I0;
                        if (v18Var2 != null && (v18Var2.getCurrentBrush() instanceof s11)) {
                            v18Var2.b();
                            rgbVar2.e1.setSelectedIndex(1);
                            rgbVar2.s((t11) t11.a.get(0));
                            return;
                        }
                        rgbVar2.x0.c();
                        return;
                    case 2:
                        v18 v18Var3 = rgbVar2.I0;
                        afc afcVar2 = rgbVar2.x0;
                        if (afcVar2.a()) {
                            if (v18Var3 != null && (v18Var3.getCurrentBrush() instanceof s11)) {
                                v18Var3.b();
                                rgbVar2.e1.setSelectedIndex(1);
                                rgbVar2.s((t11) t11.a.get(0));
                            }
                            if (v18Var3 != null) {
                                v18Var3.a();
                            }
                            afcVar2.c.clear();
                            afcVar2.b.clear();
                            ol.d3(new cyb(afcVar2, (byte) 12));
                            rgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = rgbVar2.D0;
                        if (j64Var instanceof prb) {
                            ol.u1(((prb) j64Var).getFocusedView());
                        }
                        if (rgbVar2.o2) {
                            rgbVar2.u0(false);
                        }
                        rgbVar2.D0(rgbVar2.D0);
                        rgbVar2.E0(null, true);
                        return;
                    default:
                        rgbVar2.E0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = np8.l(frameLayout, textView2, sye.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.j1 = l;
        l.setBackground(wtb.f0(822083583, 7, -1));
        l.setText(of6.M0(2131752058, null));
        l.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(ol.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rgb rgbVar2 = rgbVar;
                switch (b) {
                    case 0:
                        if (rgbVar2.v1) {
                            rgbVar2.J0(false);
                            return;
                        } else if (rgbVar2.o2) {
                            rgbVar2.u0(true);
                            return;
                        } else if (rgbVar2.E0) {
                            rgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = rgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        v18 v18Var2 = rgbVar2.I0;
                        if (v18Var2 != null && (v18Var2.getCurrentBrush() instanceof s11)) {
                            v18Var2.b();
                            rgbVar2.e1.setSelectedIndex(1);
                            rgbVar2.s((t11) t11.a.get(0));
                            return;
                        }
                        rgbVar2.x0.c();
                        return;
                    case 2:
                        v18 v18Var3 = rgbVar2.I0;
                        afc afcVar2 = rgbVar2.x0;
                        if (afcVar2.a()) {
                            if (v18Var3 != null && (v18Var3.getCurrentBrush() instanceof s11)) {
                                v18Var3.b();
                                rgbVar2.e1.setSelectedIndex(1);
                                rgbVar2.s((t11) t11.a.get(0));
                            }
                            if (v18Var3 != null) {
                                v18Var3.a();
                            }
                            afcVar2.c.clear();
                            afcVar2.b.clear();
                            ol.d3(new cyb(afcVar2, (byte) 12));
                            rgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = rgbVar2.D0;
                        if (j64Var instanceof prb) {
                            ol.u1(((prb) j64Var).getFocusedView());
                        }
                        if (rgbVar2.o2) {
                            rgbVar2.u0(false);
                        }
                        rgbVar2.D0(rgbVar2.D0);
                        rgbVar2.E0(null, true);
                        return;
                    default:
                        rgbVar2.E0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = np8.l(frameLayout, l, sye.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.k1 = l2;
        l2.setBackground(wtb.f0(822083583, 7, -1));
        l2.setText(of6.M0(2131751311, null));
        l2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(ol.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rgb rgbVar2 = rgbVar;
                switch (b) {
                    case 0:
                        if (rgbVar2.v1) {
                            rgbVar2.J0(false);
                            return;
                        } else if (rgbVar2.o2) {
                            rgbVar2.u0(true);
                            return;
                        } else if (rgbVar2.E0) {
                            rgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = rgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        v18 v18Var2 = rgbVar2.I0;
                        if (v18Var2 != null && (v18Var2.getCurrentBrush() instanceof s11)) {
                            v18Var2.b();
                            rgbVar2.e1.setSelectedIndex(1);
                            rgbVar2.s((t11) t11.a.get(0));
                            return;
                        }
                        rgbVar2.x0.c();
                        return;
                    case 2:
                        v18 v18Var3 = rgbVar2.I0;
                        afc afcVar2 = rgbVar2.x0;
                        if (afcVar2.a()) {
                            if (v18Var3 != null && (v18Var3.getCurrentBrush() instanceof s11)) {
                                v18Var3.b();
                                rgbVar2.e1.setSelectedIndex(1);
                                rgbVar2.s((t11) t11.a.get(0));
                            }
                            if (v18Var3 != null) {
                                v18Var3.a();
                            }
                            afcVar2.c.clear();
                            afcVar2.b.clear();
                            ol.d3(new cyb(afcVar2, (byte) 12));
                            rgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = rgbVar2.D0;
                        if (j64Var instanceof prb) {
                            ol.u1(((prb) j64Var).getFocusedView());
                        }
                        if (rgbVar2.o2) {
                            rgbVar2.u0(false);
                        }
                        rgbVar2.D0(rgbVar2.D0);
                        rgbVar2.E0(null, true);
                        return;
                    default:
                        rgbVar2.E0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, sye.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        x18 x18Var = new x18(rgbVar, context, e);
        this.N0 = x18Var;
        x18Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), 0);
        x18Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(x18Var, sye.e(-1, 104, 80));
        n08 n08Var = new n08(context, (vdbVar == null || vdbVar.v() || vdbVar.u || qm0Var == null) ? false : true);
        this.e1 = n08Var;
        n08Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        n08Var.setDelegate(this);
        n08Var.setSelectedIndex(1);
        x18Var.addView(n08Var, sye.c(48.0f, -1));
        k08 k08Var = new k08(context);
        this.f1 = k08Var;
        k08Var.setPadding(ol.M(16.0f), 0, ol.M(8.0f), 0);
        k08Var.setVisibility(8);
        k08Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                rgb rgbVar2 = rgbVar;
                switch (b) {
                    case 0:
                        dmb dmbVar2 = rgbVar2.u1;
                        rgbVar2.G0(dmbVar2);
                        zb8.e(i6).j(dmbVar2.c);
                        return;
                    default:
                        rgbVar2.f1.setTypeface(zb8.e(i6).j);
                        return;
                }
            }
        });
        k08Var.setAlignment(zb8.e(i).g);
        x18Var.addView(k08Var, sye.c(48.0f, -1));
        k18 k18Var = new k18(rgbVar, context, (byte) 0);
        this.O0 = k18Var;
        addView(k18Var, sye.c(-1.0f, -1));
        v08 v08Var = new v08(context);
        this.g1 = v08Var;
        v08Var.setVisibility(8);
        v08Var.setOnItemClickListener(new uj4(rgbVar, (byte) 15));
        k08Var.setTypefaceListView(v08Var);
        k18Var.addView(v08Var, sye.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(wtb.v0(wtb.G8, oo5Var));
        l18 l18Var = new l18(rgbVar, context);
        this.q1 = l18Var;
        l18Var.setVisibility(8);
        l18Var.setColorPalette(zb8.e(i));
        l18Var.setColorListener(new sw(rgbVar, (byte) 11));
        x18Var.addView(l18Var, sye.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        a08 a08Var = new a08(context);
        this.u0 = a08Var;
        a08Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        a08Var.setBackground(wtb.f0(1090519039, 1, -1));
        x18Var.addView(a08Var, sye.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        a08Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rgb rgbVar2 = rgbVar;
                switch (b) {
                    case 0:
                        if (rgbVar2.v1) {
                            rgbVar2.J0(false);
                            return;
                        } else if (rgbVar2.o2) {
                            rgbVar2.u0(true);
                            return;
                        } else if (rgbVar2.E0) {
                            rgbVar2.E0(null, true);
                            return;
                        } else {
                            Runnable runnable = rgbVar2.F1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        v18 v18Var2 = rgbVar2.I0;
                        if (v18Var2 != null && (v18Var2.getCurrentBrush() instanceof s11)) {
                            v18Var2.b();
                            rgbVar2.e1.setSelectedIndex(1);
                            rgbVar2.s((t11) t11.a.get(0));
                            return;
                        }
                        rgbVar2.x0.c();
                        return;
                    case 2:
                        v18 v18Var3 = rgbVar2.I0;
                        afc afcVar2 = rgbVar2.x0;
                        if (afcVar2.a()) {
                            if (v18Var3 != null && (v18Var3.getCurrentBrush() instanceof s11)) {
                                v18Var3.b();
                                rgbVar2.e1.setSelectedIndex(1);
                                rgbVar2.s((t11) t11.a.get(0));
                            }
                            if (v18Var3 != null) {
                                v18Var3.a();
                            }
                            afcVar2.c.clear();
                            afcVar2.b.clear();
                            ol.d3(new cyb(afcVar2, (byte) 12));
                            rgbVar2.L0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        j64 j64Var = rgbVar2.D0;
                        if (j64Var instanceof prb) {
                            ol.u1(((prb) j64Var).getFocusedView());
                        }
                        if (rgbVar2.o2) {
                            rgbVar2.u0(false);
                        }
                        rgbVar2.D0(rgbVar2.D0);
                        rgbVar2.E0(null, true);
                        return;
                    default:
                        rgbVar2.E0(null, true);
                        return;
                }
            }
        });
        f08 f08Var = new f08(context);
        this.v0 = f08Var;
        f08Var.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        f08Var.setBackground(wtb.f0(1090519039, 1, -1));
        f08Var.setOnClickListener(new tz4(rgbVar, context, e, (byte) 12));
        x18Var.addView(f08Var, sye.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        e28 e28Var = new e28(context);
        this.X0 = e28Var;
        e28Var.setColorSwatch(dmbVar);
        e28Var.setRenderView(v18Var);
        e28Var.setValueOverride(fj4Var);
        dmbVar.c = fj4Var.get();
        e28Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                rgb rgbVar2 = rgbVar;
                switch (b) {
                    case 0:
                        dmb dmbVar2 = rgbVar2.u1;
                        rgbVar2.G0(dmbVar2);
                        zb8.e(i6).j(dmbVar2.c);
                        return;
                    default:
                        rgbVar2.f1.setTypeface(zb8.e(i6).j);
                        return;
                }
            }
        });
        addView(e28Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P0 = frameLayout2;
        addView(frameLayout2, sye.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(ol.M(2.0f));
        F0(dmbVar, null, false);
        s((t11) t11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = ol.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), ol.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.I1 = new m18(rgbVar, mhbVar, new t65(rgbVar, mhbVar, (byte) 16));
        cz3.y1 = i5;
    }

    public static void H0(prb prbVar, int i) {
        int i2;
        prbVar.setAlign(i);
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
        prbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = of6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        prbVar.getEditText().setTextAlignment(i3);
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

    private fsa getPaintingSize() {
        fsa fsaVar = this.B0;
        if (fsaVar != null) {
            return fsaVar;
        }
        fsa fsaVar2 = new fsa(1080.0f, 1920.0f);
        this.B0 = fsaVar2;
        return fsaVar2;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            w18 w18Var = this.L0;
            if (i < w18Var.getChildCount()) {
                View childAt = w18Var.getChildAt(i);
                if (childAt instanceof p9b) {
                    ImageReceiver imageReceiver = ((p9b) childAt).z0;
                    k79 y = imageReceiver.y();
                    sm m = imageReceiver.m();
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
        dmb dmbVar = this.u1;
        int i2 = dmbVar.a;
        dmbVar.a = i;
        F0(dmbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new on(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.F0 = i;
        j64 j64Var = this.D0;
        if (j64Var instanceof prb) {
            ((prb) j64Var).setType(i);
        }
        zb8 e = zb8.e(this.z1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.f1.e(i, true);
    }

    public void setTextWeightRange(j64 j64Var) {
        boolean z = j64Var instanceof kd1;
        e28 e28Var = this.X0;
        if (z) {
            e28Var.b(0.3f, 1.1f);
        } else {
            e28Var.b(0.5f, 2.0f);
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
        textView.setText(of6.M0(2131746991, null).toUpperCase());
        TextView textView2 = this.b1;
        int i = wtb.i6;
        oo5 oo5Var = this.A1;
        uub.R(textView2, wtb.f0(wtb.v0(i, oo5Var), 7, -1), null, uub.M(i), oo5Var);
        this.b1.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        this.b1.setTextColor(-1);
        this.b1.setTextSize(1, 14.0f);
        this.b1.setGravity(1);
        this.b1.setTypeface(ol.o());
        this.b1.setSingleLine();
        this.b1.setOnClickListener(new View.OnClickListener(this) {
            public final b28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b28 b28Var = this.b;
                switch (b) {
                    case 0:
                        b28Var.B0();
                        return;
                    case 1:
                        b28Var.S0(2);
                        if (!(b28Var.D0 instanceof prb)) {
                            b28Var.j2 = true;
                            b28Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (b28Var.E0) {
                            b28Var.E0(null, true);
                            return;
                        } else {
                            b28Var.S0(0);
                            return;
                        }
                }
            }
        });
        this.Q0.addView(this.b1, sye.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.c1 = textView3;
        textView3.setText(of6.M0(2131746990, null).toUpperCase());
        uub.R(this.c1, wtb.f0(wtb.v0(i, oo5Var), 7, -1), null, uub.M(i), oo5Var);
        this.c1.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        this.c1.setOnClickListener(new View.OnClickListener(this) {
            public final b28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b28 b28Var = this.b;
                switch (b) {
                    case 0:
                        b28Var.B0();
                        return;
                    case 1:
                        b28Var.S0(2);
                        if (!(b28Var.D0 instanceof prb)) {
                            b28Var.j2 = true;
                            b28Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (b28Var.E0) {
                            b28Var.E0(null, true);
                            return;
                        } else {
                            b28Var.S0(0);
                            return;
                        }
                }
            }
        });
        this.c1.setTextColor(-1);
        this.c1.setTextSize(1, 14.0f);
        this.c1.setGravity(1);
        this.c1.setTypeface(ol.o());
        this.c1.setAlpha(0.6f);
        this.c1.setSingleLine();
        this.Q0.addView(this.c1, sye.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.d1 = textView4;
        textView4.setText(of6.M0(2131746989, null).toUpperCase());
        uub.R(this.d1, wtb.f0(wtb.v0(i, oo5Var), 7, -1), null, uub.M(i), oo5Var);
        this.d1.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        this.d1.setTextColor(-1);
        this.d1.setTextSize(1, 14.0f);
        this.d1.setGravity(1);
        this.d1.setTypeface(ol.o());
        this.d1.setAlpha(0.6f);
        this.d1.setSingleLine();
        this.d1.setOnClickListener(new View.OnClickListener(this) {
            public final b28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b28 b28Var = this.b;
                switch (b) {
                    case 0:
                        b28Var.B0();
                        return;
                    case 1:
                        b28Var.S0(2);
                        if (!(b28Var.D0 instanceof prb)) {
                            b28Var.j2 = true;
                            b28Var.n0(true);
                            return;
                        }
                        return;
                    default:
                        if (b28Var.E0) {
                            b28Var.E0(null, true);
                            return;
                        } else {
                            b28Var.S0(0);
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
    public final void A(j64 j64Var) {
        P0(false);
        N0(j64Var);
    }

    public abstract void A0(boolean z);

    public final void B0() {
        int i = this.S0;
        S0(1);
        postDelayed(new qk6(this, (byte) 13), 350L);
        q18 q18Var = new q18(this, getContext(), this.A1, i);
        this.i2 = q18Var;
        mhb mhbVar = this.G1;
        Objects.requireNonNull(mhbVar);
        q18Var.s1 = new yw4(mhbVar, (byte) 27);
        boolean[] zArr = {true};
        q18Var.setOnDismissListener(new b26(this, zArr, i, (byte) 1));
        q18Var.u1 = new f18(this);
        q18Var.E0(new r(this, zArr, q18Var, (byte) 2));
        q18Var.show();
        A0(true);
    }

    public final void C0(j64 j64Var) {
        this.x0.b(j64Var.getUUID(), new d18(this, j64Var, (byte) 0));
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
            if (j64Var instanceof prb) {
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
            afc afcVar = this.x0;
            afcVar.b.remove(uuid);
            afcVar.c.remove(uuid);
            ol.d3(new cyb(afcVar, (byte) 12));
        }
        e28 e28Var = this.X0;
        fj4 fj4Var = this.Y0;
        e28Var.setValueOverride(fj4Var);
        e28Var.setShowPreview(true);
        float f = fj4Var.get();
        dmb dmbVar = this.u1;
        dmbVar.c = f;
        F0(dmbVar, null, false);
        if (!this.l2 && (j64Var instanceof yu9)) {
            nhb nhbVar = ((rgb) this).y2;
            chb chbVar = nhbVar.Y0;
            if (chbVar != null) {
                chbVar.s(null, null, true);
            }
            rgb rgbVar = nhbVar.w1;
            if (rgbVar != null) {
                rgbVar.p0();
            }
            dhb dhbVar = nhbVar.d1;
            if (dhbVar != null) {
                dhbVar.setHasRoundVideo(false);
            }
            vdb vdbVar = nhbVar.L1;
            if (vdbVar != null) {
                File file = vdbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    vdbVar = nhbVar.L1;
                    vdbVar.o0 = null;
                }
                if (vdbVar.p0 != null) {
                    try {
                        new File(nhbVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    nhbVar.L1.p0 = null;
                }
            }
        }
    }

    public final boolean E0(j64 j64Var, boolean z) {
        boolean z2;
        hyb hybVar;
        hyb hybVar2;
        q99 q99Var;
        int i;
        int i2;
        boolean z3 = j64Var instanceof prb;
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
            prb prbVar = (prb) j64Var;
            int gravity = prbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            k08 k08Var = this.f1;
            k08Var.setAlignment(i);
            t08 typeface = prbVar.getTypeface();
            if (typeface != null) {
                k08Var.setTypeface(typeface.a);
            }
            k08Var.e(prbVar.getType(), true);
            this.O0.invalidate();
        }
        j64 j64Var2 = this.D0;
        if (j64Var2 != null) {
            if (j64Var2 == j64Var) {
                if (!j64Var.f0) {
                    if (j64Var instanceof th6) {
                        th6 th6Var = (th6) j64Var;
                        th6Var.setType((th6Var.getType() + 1) % th6Var.getTypesCount());
                        return true;
                    } else if (j64Var instanceof l3d) {
                        l3d l3dVar = (l3d) j64Var;
                        l3dVar.setType((l3dVar.getType() + 1) % l3dVar.getTypesCount());
                        return true;
                    } else if (j64Var instanceof pa6) {
                        pa6 pa6Var = (pa6) j64Var;
                        ea6 ea6Var = pa6Var.s0;
                        if (ea6Var.e()) {
                            if (ea6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            ea6Var.setPreviewType(i3);
                            return true;
                        }
                        pa6Var.setType(pa6Var.getNextType());
                        return true;
                    } else if (!this.E0) {
                        if (j64Var instanceof prb) {
                            this.G0 = true;
                            q0();
                            return true;
                        } else if (j64Var instanceof b99) {
                            b99 b99Var = (b99) j64Var;
                            if (this.W1 && this.U1 == j64Var) {
                                b99Var.q(true);
                                return true;
                            }
                            b99 b99Var2 = this.U1;
                            if (b99Var2 != null && b99Var2 != b99Var && (q99Var = this.T1) != null) {
                                q99Var.animate().alpha(0.0f).setListener(new n18(q99Var, (byte) 0));
                                this.T1 = null;
                                this.W1 = false;
                                this.V1 = 0.0f;
                            }
                            if (this.T1 == null) {
                                q99 q99Var2 = new q99(2, this.z1, new nv0(new w73(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.T1 = q99Var2;
                                um0 um0Var = new um0(this.Y1, q99Var2, 0, false);
                                this.T1.setPadding(0, ol.M(22.0f), 0, ol.M(22.0f));
                                this.G1.addView(this.T1, sye.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(lo2.o(-16777216, 120));
                                this.T1.setDelegate(new o18(this, um0Var, paint));
                                this.T1.m(null, null, true);
                            }
                            this.T1.setFragment(LaunchActivity.Q());
                            this.U1 = b99Var;
                            P0(true);
                            return true;
                        } else {
                            N0(j64Var2);
                            return true;
                        }
                    } else if (j64Var2 instanceof prb) {
                        ol.F3(((prb) j64Var2).getFocusedView());
                        u0(false);
                    }
                }
                return true;
            }
            j64Var2.l(j64Var2.o0, false);
            j64 j64Var3 = this.D0;
            if (j64Var3 instanceof prb) {
                ((prb) j64Var3).r();
                if (!z3) {
                    this.E0 = false;
                    ol.u1(((prb) this.D0).getFocusedView());
                    u0(false);
                }
            } else if ((j64Var3 instanceof yu9) && (hybVar2 = ((rgb) this).y2.a1) != null) {
                hybVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        j64 j64Var4 = this.D0;
        this.D0 = j64Var;
        if ((j64Var4 instanceof prb) && TextUtils.isEmpty(((prb) j64Var4).getText()) && !(j64Var4 instanceof kd1)) {
            D0(j64Var4);
        }
        j64 j64Var5 = this.D0;
        if (j64Var4 != j64Var5 && (j64Var5 instanceof yu9) && (hybVar = ((rgb) this).y2.a1) != null) {
            hybVar.l(true);
        }
        j64 j64Var6 = this.D0;
        fj4 fj4Var = this.Y0;
        dmb dmbVar = this.u1;
        e28 e28Var = this.X0;
        if (j64Var6 != null) {
            k18 k18Var = this.K0;
            j64Var6.o0 = k18Var;
            j64Var6.l(k18Var, true);
            j64 j64Var7 = this.D0;
            if (j64Var7 instanceof prb) {
                prb prbVar2 = (prb) j64Var7;
                prbVar2.getSwatch().c = dmbVar.c;
                prbVar2.B0 = false;
                G0(prbVar2.getSwatch());
                setTextWeightRange(prbVar2);
                e28Var.setValueOverride(new f26(prbVar2, (int) (this.B0.a / 9.0f), (byte) 1));
                e28Var.setShowPreview(false);
            } else {
                e28Var.setValueOverride(fj4Var);
                e28Var.setShowPreview(true);
                dmbVar.c = fj4Var.get();
                F0(dmbVar, null, false);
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
            e28Var.setValueOverride(fj4Var);
            e28Var.setShowPreview(true);
            dmbVar.c = fj4Var.get();
            F0(dmbVar, null, false);
            z4 = z2;
        }
        V0();
        return z4;
    }

    public final void F0(dmb dmbVar, Integer num, boolean z) {
        dmb dmbVar2 = this.u1;
        if (dmbVar2 != dmbVar) {
            dmbVar2.a = dmbVar.a;
            dmbVar2.b = dmbVar.b;
            dmbVar2.c = dmbVar.c;
            int i = this.z1;
            zb8.e(i).h(dmbVar.a, true);
            zb8.e(i).j(dmbVar.c);
        }
        int i2 = dmbVar.a;
        v18 v18Var = this.I0;
        v18Var.setColor(i2);
        v18Var.setBrushSize(dmbVar.c);
        int i3 = dmbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new h54(this, num, i3, (byte) 2));
            duration.start();
        } else {
            x18 x18Var = this.N0;
            if (x18Var != null) {
                x18Var.invalidate();
            }
        }
        j64 j64Var = this.D0;
        if (j64Var instanceof prb) {
            if (!this.d2) {
                ((prb) j64Var).setSwatch(new dmb(dmbVar.b, dmbVar.c, dmbVar.a));
            }
        } else if (z) {
            if (j64Var instanceof th6) {
                ((th6) j64Var).setColor(dmbVar.a);
                ((th6) this.D0).setType(3);
            } else if (j64Var instanceof l3d) {
                ((l3d) j64Var).setColor(dmbVar.a);
                ((l3d) this.D0).setType(3);
            } else if (j64Var instanceof pa6) {
                ((pa6) j64Var).setColor(dmbVar.a);
                ((pa6) this.D0).setType(0);
            }
        }
    }

    public final void G0(dmb dmbVar) {
        F0(dmbVar, null, false);
    }

    public final void I0() {
        int i;
        mkc mkcVar;
        float f;
        j64 j64Var;
        j64 j64Var2;
        px3[] px3VarArr;
        j64 j64Var3;
        ArrayList arrayList = this.K1;
        if (arrayList != null) {
            vdb vdbVar = this.J1;
            this.J1 = null;
            this.K1 = null;
            int size = arrayList.size();
            boolean z = false;
            kd1 kd1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.L0;
                if (i2 < size) {
                    mkc mkcVar2 = (mkc) arrayList.get(i2);
                    byte b = mkcVar2.a;
                    if (b == 11) {
                        if (kd1Var != null) {
                            kd1Var.u(mkcVar2.V, mkcVar2.W, mkcVar2.j, mkcVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            kd1 g0 = g0();
                            g0.setType(mkcVar2.b);
                            g0.setTypeface(mkcVar2.n);
                            g0.setBaseFontSize(mkcVar2.m);
                            H0(g0, mkcVar2.p);
                            dmb swatch = g0.getSwatch();
                            swatch.a = mkcVar2.l;
                            g0.setSwatch(swatch);
                            g0.u(mkcVar2.V, mkcVar2.W, mkcVar2.j, mkcVar2.X);
                            f = 1.0f;
                            i = i2;
                            kd1Var = g0;
                            j64Var3 = g0;
                            mkcVar = mkcVar2;
                            j64Var = j64Var3;
                        }
                    } else if (b == 0) {
                        t18 m0 = m0(mkcVar2.C, mkcVar2.B);
                        if ((mkcVar2.b & 2) != 0) {
                            m0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = m0.getLayoutParams();
                        layoutParams.width = mkcVar2.q;
                        layoutParams.height = mkcVar2.r;
                        f = 1.0f;
                        i = i2;
                        j64Var3 = m0;
                        mkcVar = mkcVar2;
                        j64Var = j64Var3;
                    } else {
                        if (b == 1) {
                            prb n0 = n0(z);
                            n0.setType(mkcVar2.b);
                            n0.setTypeface(mkcVar2.n);
                            n0.setBaseFontSize(mkcVar2.m);
                            SpannableString spannableString = new SpannableString(mkcVar2.j);
                            ArrayList arrayList2 = mkcVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                lkc lkcVar = (lkc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                om omVar = new om(lkcVar.document_id, 1.0f, n0.getFontMetricsInt());
                                int i4 = lkcVar.offset;
                                spannableString.setSpan(omVar, i4, lkcVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = sx3.m(spannableString, n0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (px3VarArr = (px3[]) ((Spanned) m).getSpans(0, m.length(), px3.class)) != null) {
                                for (px3 px3Var : px3VarArr) {
                                    px3Var.b = 0.85f;
                                }
                            }
                            n0.setText(m);
                            H0(n0, mkcVar2.p);
                            dmb swatch2 = n0.getSwatch();
                            swatch2.a = mkcVar2.l;
                            n0.setSwatch(swatch2);
                            j64Var2 = n0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                ve8 j0 = j0(mkcVar2.j, false);
                                j0.J0 = mkcVar2.u;
                                j0.D0 = false;
                                if ((mkcVar2.b & 2) != 0) {
                                    j0.r(false);
                                }
                                if ((mkcVar2.b & 16) != 0) {
                                    j0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = j0.getLayoutParams();
                                layoutParams2.width = mkcVar2.q;
                                layoutParams2.height = mkcVar2.r;
                                j64Var2 = j0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = vdbVar.v;
                                boolean z2 = vdbVar.K;
                                this.j2 = true;
                                f = 1.0f;
                                mkcVar = mkcVar2;
                                j64 s18Var = new s18(this, getContext(), d0(), arrayList5, this.Y1, z2, this.Z1);
                                s18Var.setDelegate(this);
                                r15.addView(s18Var);
                                e0();
                                if (mkcVar.q > 0 && mkcVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = s18Var.getLayoutParams();
                                    layoutParams3.width = mkcVar.q;
                                    layoutParams3.height = mkcVar.r;
                                }
                                j64Var = s18Var;
                            } else {
                                mkcVar = mkcVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    th6 i0 = i0(mkcVar.O, mkcVar.N);
                                    int i5 = mkcVar.l;
                                    if (i5 != 0) {
                                        i0.setColor(i5);
                                    }
                                    i0.setType(mkcVar.b);
                                    j64Var = i0;
                                } else {
                                    if (b == 8) {
                                        i3d i3dVar = mkcVar.P;
                                        if (i3dVar != null) {
                                            l3d o0 = o0(i3dVar);
                                            int i6 = mkcVar.l;
                                            if (i6 != 0) {
                                                o0.setColor(i6);
                                            }
                                            o0.setType(mkcVar.b);
                                            j64Var = o0;
                                        }
                                    } else if (b == 7) {
                                        pa6 h0 = h0(mkcVar.a0);
                                        ea6 ea6Var = h0.s0;
                                        int i7 = mkcVar.l;
                                        if (i7 != 0) {
                                            h0.setColor(i7);
                                        }
                                        boolean e = ea6Var.e();
                                        int i8 = ea6Var.h;
                                        int i9 = ea6Var.f;
                                        if (e) {
                                            ea6Var.setPreviewType(mkcVar.b);
                                        }
                                        byte b2 = mkcVar.b;
                                        if (b2 == -1) {
                                            h0.setType(3);
                                            ea6Var.d();
                                            mkcVar.q = ((int) Math.ceil(ea6Var.b0)) + i9 + i9;
                                            mkcVar.r = ((int) Math.ceil(ea6Var.c0)) + i8 + i8;
                                            PointF position = h0.getPosition();
                                            position.y = (this.M1 * 0.3f) + position.y;
                                            h0.setPosition(position);
                                        } else {
                                            h0.setType(b2);
                                            j64Var = h0;
                                        }
                                    } else if (b == 4) {
                                        b99 k0 = k0(false);
                                        k0.s(ea9.d(mkcVar.N.reaction), false);
                                        if (mkcVar.N.flipped) {
                                            k0.r(false);
                                        }
                                        j64Var = k0;
                                        if (mkcVar.N.dark) {
                                            k0.q(false);
                                            j64Var = k0;
                                        }
                                    } else if (b == 5 && vdbVar.o0 != null) {
                                        yu9 l0 = l0(vdbVar.p0, false);
                                        nhb nhbVar = ((rgb) this).y2;
                                        chb chbVar = nhbVar.Y0;
                                        if (chbVar != null) {
                                            chbVar.x = l0;
                                            llc llcVar = chbVar.y;
                                            if (llcVar != null) {
                                                llcVar.z0(l0.w0);
                                            }
                                        }
                                        dhb dhbVar = nhbVar.d1;
                                        if (dhbVar != null) {
                                            dhbVar.setHasRoundVideo(true);
                                        }
                                        j64Var = l0;
                                        if ((mkcVar.b & 2) != 0) {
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
                        mkcVar = mkcVar2;
                        f = 1.0f;
                        j64Var = j64Var2;
                    }
                    j64Var.setX((mkcVar.c * this.L1) - (((f - mkcVar.v) * mkcVar.q) / 2.0f));
                    j64Var.setY((mkcVar.d * this.M1) - (((f - mkcVar.v) * mkcVar.r) / 2.0f));
                    j64Var.setPosition(new PointF((mkcVar.q / 2.0f) + j64Var.getX(), (mkcVar.r / 2.0f) + j64Var.getY()));
                    j64Var.setScale(mkcVar.v);
                    j64Var.setRotation((float) (((-mkcVar.e) / 3.141592653589793d) * 180.0d));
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
            mva mvaVar = this.w1;
            if (mvaVar != null) {
                mvaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            mva mvaVar2 = new mva(new on4(f));
            this.w1 = mvaVar2;
            nva nvaVar = new nva();
            if (!z) {
                f2 = 0.0f;
            }
            nvaVar.i = f2;
            nvaVar.b(1250.0f);
            nvaVar.a(1.0f);
            mvaVar2.m = nvaVar;
            if (!this.I1.c() && this.r2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.N0.getTranslationY();
            final float alpha = this.v0.getAlpha();
            final ViewGroup barView = getBarView();
            this.w1.b(new su3() {
                @Override
                public final void a(mva mvaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    b28 b28Var = b28.this;
                    x18 x18Var = b28Var.N0;
                    float f6 = f3 / 1000.0f;
                    b28Var.x1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(b28Var.x1, 0.25f) * ol.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(b28Var.x1, 0.25f) / 0.25f));
                    l18 l18Var = b28Var.q1;
                    float f9 = b28Var.x1;
                    boolean z3 = z;
                    l18Var.I1(z3, f9);
                    f08 f08Var = b28Var.v0;
                    f08Var.setProgress(b28Var.x1);
                    a08 a08Var = b28Var.u0;
                    a08Var.setProgress(b28Var.x1);
                    b28Var.Q0.setTranslationY(ol.M(32.0f) * b28Var.x1);
                    AnimatorSet animatorSet = b28Var.H1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = b28Var.x1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        f08Var.setAlpha(ol.S1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        a08Var.setAlpha(ol.S1(f11, f7, f10));
                        float M = ol.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        x18Var.setTranslationY(translationY - (M * i));
                    }
                    x18Var.invalidate();
                    if (viewGroup == b28Var.f1) {
                        b28Var.O0.invalidate();
                    }
                }
            });
            this.w1.a(new z08(this, z, (byte) 0));
            this.w1.h();
            if (z) {
                l18 l18Var = this.q1;
                l18Var.setVisibility(0);
                l18Var.setSelectedColorIndex(zb8.e(this.z1).d());
            }
        }
    }

    public final void K0(int i) {
        boolean z;
        k08 k08Var = this.f1;
        m18 m18Var = this.I1;
        if (i == 1) {
            r44 r44Var = this.n2;
            if (r44Var != null && r44Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            r44 r44Var2 = this.n2;
            mhb mhbVar = this.G1;
            if (r44Var2 != null && r44Var2.d1 != xgc.t0) {
                mhbVar.removeView(r44Var2);
                r44Var2 = null;
                this.n2 = null;
            }
            if (r44Var2 == null) {
                r44 r44Var3 = new r44(null, true, false, false, getContext(), false, null, null, true, this.A1, false, false);
                this.n2 = r44Var3;
                r44Var3.x2 = false;
                r44Var3.V0 = true;
                r44Var3.setVisibility(8);
                if (ol.P1()) {
                    this.n2.setForseMultiwindowLayout(true);
                }
                this.n2.setDelegate(new u18(this));
                mhbVar.addView(this.n2);
            }
            this.n2.setVisibility(0);
            this.o2 = true;
            r44 r44Var4 = this.n2;
            if (this.t2 <= 0) {
                if (ol.P1()) {
                    this.t2 = ol.M(150.0f);
                } else {
                    this.t2 = yg7.d1().getInt("kbd_height", ol.M(200.0f));
                }
            }
            int i2 = this.u2;
            if (i2 <= 0) {
                if (ol.P1()) {
                    i2 = ol.M(150.0f);
                    this.u2 = i2;
                } else {
                    i2 = yg7.d1().getInt("kbd_height_land3", ol.M(200.0f));
                    this.u2 = i2;
                }
            }
            Point point = ol.q;
            if (point.x <= point.y) {
                i2 = this.t2;
            }
            int paddingUnderContainer = mhbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r44Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            r44Var4.setLayoutParams(layoutParams);
            if (!ol.E && !ol.P1()) {
                j64 j64Var = this.D0;
                if (j64Var instanceof prb) {
                    ol.u1(((prb) j64Var).getEditText());
                }
            }
            this.r2 = paddingUnderContainer;
            m18Var.a();
            requestLayout();
            j02 emojiButton = k08Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(h02.d, true);
            }
            if (!z) {
                if (this.p2) {
                    this.s2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r2, 0.0f);
                    ofFloat.addUpdateListener(new w08(this, (byte) 1));
                    ofFloat.addListener(new p18(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                }
            }
        } else {
            j02 emojiButton2 = k08Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(h02.e, true);
            }
            r44 r44Var5 = this.n2;
            if (r44Var5 != null) {
                this.o2 = false;
                if (ol.D || ol.E) {
                    r44Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.r2 = 0;
                m18Var.a();
            }
            requestLayout();
        }
        T0();
    }

    public final void L0(pa6 pa6Var) {
        leb lebVar = new leb(getContext(), this.A1, this.a2, new t65(this, pa6Var, (byte) 18));
        if (pa6Var != null) {
            da6 da6Var = pa6Var.w0;
            lebVar.T1 = true;
            bw3 bw3Var = lebVar.Q1;
            bw3 bw3Var2 = lebVar.P1;
            if (da6Var != null) {
                lebVar.X1 = da6Var.d;
                lebVar.Y1 = false;
                bw3Var2.setText(da6Var.c);
                bw3Var.setText(da6Var.b);
                lebVar.d2 = !TextUtils.isEmpty(da6Var.b);
                lebVar.e2 = da6Var.f;
                lebVar.f2 = da6Var.e;
            } else {
                bw3Var2.setText("");
                bw3Var.setText("");
                lebVar.e2 = true;
                lebVar.f2 = false;
            }
            String M0 = of6.M0(2131744281, null);
            a61 a61Var = lebVar.S1;
            a61Var.i(M0, false, true);
            j94 j94Var = lebVar.O1;
            if (j94Var != null) {
                j94Var.O(false);
            }
            a61Var.setEnabled(lebVar.V0(bw3Var2.getText().toString()));
            lebVar.T1 = false;
        }
        lebVar.setOnDismissListener(new j18(this, (byte) 1));
        lebVar.show();
        A0(true);
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > ol.M(50.0f) && this.p2 && !ol.E && !ol.P1()) {
            if (z) {
                this.u2 = i;
                yg7.d1().edit().putInt("kbd_height_land3", this.u2).commit();
            } else {
                this.t2 = i;
                yg7.d1().edit().putInt("kbd_height", this.t2).commit();
            }
        }
        boolean z4 = this.o2;
        m18 m18Var = this.I1;
        if (z4) {
            if (z) {
                i2 = this.u2;
            } else {
                i2 = this.t2;
            }
            int paddingUnderContainer = this.G1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.n2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = ol.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.n2.setLayoutParams(layoutParams);
                this.r2 = layoutParams.height;
                m18Var.a();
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
        if (j64Var instanceof prb) {
            if (((prb) j64Var).getEditText().isFocused() && m18Var.c()) {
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
            m18Var.a();
            requestLayout();
        }
        V0();
        if (z5 && !this.p2 && this.r2 > 0 && this.s2) {
            this.s2 = false;
        }
        T0();
    }

    public final void M0(th6 th6Var, iic iicVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        w22 w22Var = new w22(getContext(), new r18(this, iicVar), false, true, false, this.A1);
        w22Var.d3 = new jqf((byte) 22);
        q12 q12Var = w22Var.B2;
        if (th6Var != null && (messageMedia = th6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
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
        w22Var.setOnDismissListener(new j18(this, (byte) 0));
        w22Var.v0();
        w22Var.show();
    }

    public final void N0(j64 j64Var) {
        if (j64Var instanceof c87) {
            m8 m8Var = this.B1;
            if (m8Var != null && m8Var.isShowing()) {
                this.B1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.m2;
        j64Var.getLocationInWindow(iArr);
        float scaleX = j64Var.getScaleX() * j64Var.getWidth();
        w18 w18Var = this.L0;
        float scaleX2 = w18Var.getScaleX() * scaleX;
        float scaleY = j64Var.getScaleY();
        float scaleY2 = w18Var.getScaleY() * scaleY * j64Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        O0(new d18(this, j64Var, (byte) 1), this, 51, i, i2 - ol.M(32.0f), true);
    }

    public final void O0(Runnable runnable, b28 b28Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.B1;
        if (m8Var != null && m8Var.isShowing()) {
            this.B1.d(true);
            return;
        }
        if (this.C1 == null) {
            this.D1 = new Rect();
            a28 a28Var = new a28(this, getContext());
            this.C1 = a28Var;
            a28Var.setAnimationEnabled(true);
            this.C1.setOnTouchListener(new a7(this, (byte) 12));
            this.C1.setDispatchKeyEventListener(new f18(this));
            this.C1.setShownFromBottom(true);
        }
        a28 a28Var2 = this.C1;
        a28Var2.a0 = z;
        a28Var2.d();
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
        this.C1.measure(View.MeasureSpec.makeMeasureSpec(ol.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(10000.0f), Integer.MIN_VALUE));
        this.B1.setFocusable(true);
        int measuredWidth = i2 - (this.C1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.C1.getMeasuredHeight();
        this.B1.showAtLocation(b28Var, i, measuredWidth, measuredHeight);
        m8.i(this.C1);
        Drawable mutate = getContext().getResources().getDrawable(2131232586).mutate();
        a28 a28Var3 = this.C1;
        if (z) {
            a28Var3.setBackgroundDrawable(new tm0(new um0(this.Y1, a28Var3, 5, false), measuredWidth, measuredHeight, mutate, ol.O(8.3f)));
            return;
        }
        a28Var3.setBackgroundDrawable(mutate);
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
                    ofFloat.addUpdateListener(new w08(this, (byte) 2));
                    ofFloat.addListener(new zh4((byte) 17, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(j63.g);
                    ofFloat.start();
                    return;
                }
                this.U1 = null;
                if (this.T1.getReactionsWindow() != null) {
                    this.T1.getReactionsWindow().e();
                }
                this.T1.animate().alpha(0.0f).setDuration(150L).setListener(new p18(this, (byte) 0)).start();
            }
        }
    }

    public final void Q0(boolean z) {
        float f;
        if (this.o1 != z) {
            this.o1 = z;
            mva mvaVar = this.p1;
            if (mvaVar != null) {
                mvaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            mva mvaVar2 = new mva(new on4(f));
            this.p1 = mvaVar2;
            nva nvaVar = new nva();
            if (!z) {
                f2 = 0.0f;
            }
            nvaVar.i = f2;
            nvaVar.b(1250.0f);
            nvaVar.a(1.0f);
            mvaVar2.m = nvaVar;
            if (z) {
                v08 v08Var = this.g1;
                v08Var.setAlpha(0.0f);
                v08Var.setVisibility(0);
            }
            this.p1.b(new f20(this, (byte) 8));
            this.p1.a(new z08(this, z, (byte) 1));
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
        cs6 cs6Var = this.z0;
        if (cs6Var != null) {
            f3 = 200.0f / cs6Var.c;
        }
        float f4 = 0.2f;
        if (j64Var != null) {
            PointF position = j64Var.getPosition();
            float min = Math.min(j64Var.getHeight(), j64Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (cs6Var != null) {
            f5 = 100.0f / cs6Var.c;
        }
        PointF d0 = d0();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                w18 w18Var = this.L0;
                if (i2 >= w18Var.getChildCount()) {
                    break;
                }
                View childAt = w18Var.getChildAt(i2);
                if ((childAt instanceof j64) && !(childAt instanceof c87)) {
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
            zb8 e = zb8.e(i3);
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
            int c = zb8.e(i3).c();
            dmb dmbVar = this.u1;
            dmbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.d2 = z2;
            F0(dmbVar, null, false);
            this.d2 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.V0 = duration;
            duration.setInterpolator(j63.f);
            this.V0.addUpdateListener(new uk(this, viewGroup, viewGroup2, (byte) 3));
            this.V0.addListener(new fr1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.V0.start();
        }
    }

    public final void T0() {
        boolean z;
        m18 m18Var = this.I1;
        k08 k08Var = this.f1;
        if (k08Var != null) {
            if (m18Var.c()) {
                k08Var.a(2131231519);
            } else if (this.o2) {
                k08Var.a(2131231511);
            } else {
                k08Var.a(2131232050);
            }
        }
        if (!m18Var.c() && !this.o2) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        ol.P3(1.0f, this.i1, z2, false);
        ol.P3(1.0f, this.h1, z2, false);
        ol.P3(1.0f, this.k1, z, false);
        ol.P3(1.0f, this.j1, z, false);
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
        m18 m18Var = this.I1;
        if (((m18Var.c() && !m18Var.d) || this.r2 > 0) && (j64Var = this.D0) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b28.V0():void");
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
        j64 j64Var = this.D0;
        if (j64Var instanceof prb) {
            H0((prb) j64Var, i);
            zb8 e = zb8.e(this.z1);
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new rp7(this, view, (byte) 18)).start();
    }

    public final PointF d0() {
        w18 w18Var = this.L0;
        int measuredWidth = w18Var.getMeasuredWidth();
        int measuredHeight = w18Var.getMeasuredHeight();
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
        cs6 cs6Var;
        int i = 0;
        if ((view == this.I0 || view == this.J0 || view == this.L0 || view == this.K0) && (cs6Var = this.z0) != null) {
            canvas.save();
            if (!this.H0) {
                i = ol.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = cs6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * cs6Var.e)) / cs6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * cs6Var.f)) / cs6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - ol.M(48.0f))) - scaleY) / 2.0f) + ol.M(8.0f) + i + 0.0f;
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
        om[] omVarArr;
        boolean z = this.Q1;
        w18 w18Var = this.L0;
        boolean z2 = true;
        if (!z && !this.S1) {
            int i = 0;
            loop0: while (true) {
                if (i < w18Var.getChildCount()) {
                    View childAt = w18Var.getChildAt(i);
                    boolean z3 = childAt instanceof prb;
                    int i2 = this.z1;
                    if (z3) {
                        CharSequence text = ((prb) childAt).getText();
                        if (text instanceof Spanned) {
                            for (om omVar : (om[]) ((Spanned) text).getSpans(0, text.length(), om.class)) {
                                TLRPC.Document document = omVar.document;
                                if (document == null) {
                                    document = dm.e(i2, omVar.getDocumentId());
                                }
                                if (document != null) {
                                    dm.g(i2).e(document);
                                }
                                pe4.H(i2);
                                if (vdb.u(document, pe4.L(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof p9b) {
                        TLRPC.Document sticker = ((p9b) childAt).getSticker();
                        pe4.H(i2);
                        if (vdb.u(sticker, pe4.L(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof yu9) {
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
        for (int i3 = 0; i3 < w18Var.getChildCount(); i3++) {
            View childAt2 = w18Var.getChildAt(i3);
            if (childAt2 instanceof j64) {
                ((j64) childAt2).setIsVideo(z2);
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
        textView.setTypeface(ol.o());
        textView.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final kd1 g0() {
        fsa paintingSize = getPaintingSize();
        PointF d0 = d0();
        d0.y *= 1.5f;
        kd1 kd1Var = new kd1(getContext(), d0, (int) ((paintingSize.a / 9.0f) * 0.5f), new dmb(1.0f, this.u1.c, -1));
        float f = paintingSize.a / 9.0f;
        e18 e18Var = new e18(this, (byte) 2);
        kd1Var.y0 = (int) (0.5f * f);
        kd1Var.z0 = (int) (f * 2.0f);
        kd1Var.A0 = e18Var;
        kd1Var.B0 = true;
        kd1Var.setStickyX(2);
        kd1Var.setDelegate(this);
        kd1Var.setMaxWidth(this.L1 - ol.M(32.0f));
        kd1Var.setTypeface(zb8.e(this.z1).j);
        kd1Var.setType(3);
        fd1 fd1Var = this.e2;
        if (fd1Var != null) {
            fd1Var.b(kd1Var);
        } else {
            final bo4 bo4Var = this.g2;
            Objects.requireNonNull(bo4Var);
            kd1Var.setPositionProvider(new zp6(bo4Var, (byte) 26));
            kd1Var.setOnEditing(new pic() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            bo4Var.f(((Boolean) obj).booleanValue());
                            return;
                        default:
                            bo4Var.M(((Long) obj).longValue());
                            return;
                    }
                }
            });
            kd1Var.setOnSeek(new pic() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            bo4Var.f(((Boolean) obj).booleanValue());
                            return;
                        default:
                            bo4Var.M(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.L0.addView(kd1Var, sye.c(-2.0f, -2));
        H0(kd1Var, 1);
        e0();
        cs6 cs6Var = this.z0;
        if (cs6Var != null) {
            kd1Var.j(1.0f / cs6Var.c);
            kd1Var.f(-(cs6Var.k + cs6Var.d));
        }
        return kd1Var;
    }

    public int getAdditionalBottom() {
        return ol.M(24.0f);
    }

    public int getAdditionalTop() {
        return ol.M(48.0f);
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
        cs6 cs6Var = this.z0;
        if (cs6Var != null) {
            return cs6Var.d + cs6Var.k;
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
        om[] omVarArr;
        w18 w18Var = this.L0;
        int childCount = w18Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = w18Var.getChildAt(i);
            if (childAt instanceof p9b) {
                TLRPC.Document sticker = ((p9b) childAt).getSticker();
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
            } else if (childAt instanceof prb) {
                CharSequence text = ((prb) childAt).getText();
                if ((text instanceof Spanned) && (omVarArr = (om[]) ((Spanned) text).getSpans(0, text.length(), om.class)) != null) {
                    for (om omVar : omVarArr) {
                        if (omVar != null) {
                            TLRPC.Document document = omVar.document;
                            if (document == null) {
                                document = dm.e(this.z1, omVar.getDocumentId());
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

    public yf9 getRenderView() {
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

    public final pa6 h0(da6 da6Var) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        w18 w18Var = this.L0;
        if (w18Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = w18Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - ol.M(58.0f);
        pa6 pa6Var = new pa6(getContext(), R0, this.z1, da6Var, f / 360.0f, M);
        if (R0.x == w18Var.getMeasuredWidth() / 2.0f) {
            pa6Var.setStickyX(2);
        }
        if (R0.y == w18Var.getMeasuredHeight() / 2.0f) {
            pa6Var.setStickyY(2);
        }
        dmb dmbVar = this.u1;
        if (dmbVar != null && (i = dmbVar.a) != -47814) {
            pa6Var.setColor(i);
        }
        pa6Var.setDelegate(this);
        pa6Var.setMaxWidth(M);
        w18Var.addView(pa6Var, sye.c(-2.0f, -2));
        e0();
        cs6 cs6Var = this.z0;
        if (cs6Var != null) {
            pa6Var.j(1.0f / cs6Var.c);
            pa6Var.f(-(cs6Var.k + cs6Var.d));
        }
        return pa6Var;
    }

    @Override
    public final boolean i(j64 j64Var) {
        return E0(j64Var, true);
    }

    public final th6 i0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        w18 w18Var = this.L0;
        if (w18Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = w18Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - ol.M(58.0f);
        th6 th6Var = new th6(getContext(), R0, this.z1, messageMedia, mediaArea, f / 240.0f, M);
        if (R0.x == w18Var.getMeasuredWidth() / 2.0f) {
            th6Var.setStickyX(2);
        }
        if (R0.y == w18Var.getMeasuredHeight() / 2.0f) {
            th6Var.setStickyY(2);
        }
        dmb dmbVar = this.u1;
        if (dmbVar != null && (i = dmbVar.a) != -47814) {
            th6Var.setColor(i);
        }
        th6Var.setDelegate(this);
        th6Var.setMaxWidth(M);
        w18Var.addView(th6Var, sye.c(-2.0f, -2));
        e0();
        cs6 cs6Var = this.z0;
        if (cs6Var != null) {
            th6Var.j(1.0f / cs6Var.c);
            th6Var.f(-(cs6Var.k + cs6Var.d));
        }
        return th6Var;
    }

    public final ve8 j0(String str, boolean z) {
        float f;
        fsa fsaVar;
        this.j2 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ue4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        w18 w18Var = this.L0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.L1, w18Var.getMeasuredWidth()) * 0.5d);
            fsaVar = new fsa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.M1, w18Var.getMeasuredHeight()) * 0.5d);
            fsaVar = new fsa(f * floor2, floor2);
        }
        fsa fsaVar2 = fsaVar;
        Pair O0 = ol.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = fsaVar2.a;
            fsaVar2.a = fsaVar2.b;
            fsaVar2.b = f2;
        }
        Context context = getContext();
        PointF d0 = d0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        ve8 ve8Var = new ve8(context, d0, fsaVar2, str, intValue);
        ve8Var.setDelegate(this);
        w18Var.addView(ve8Var);
        e0();
        return ve8Var;
    }

    public final b99 k0(boolean z) {
        String str;
        fsa fsaVar = new fsa(ol.M(106.0f), ol.M(106.0f));
        PointF d0 = d0();
        w18 w18Var = this.L0;
        if (w18Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < w18Var.getChildCount(); i++) {
                    View childAt = w18Var.getChildAt(i);
                    if (xze.a(d0.x, d0.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < ol.M(6.0f)) {
                        break;
                    }
                }
                d0.x = (w18Var.getMeasuredWidth() * 0.05f) + d0.x;
                d0.y = (w18Var.getMeasuredHeight() * 0.05f) + d0.y;
                d0.x = Utilities.i(d0.x, w18Var.getMeasuredWidth(), 0.0f);
                d0.y = Utilities.i(d0.y, w18Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? j64Var = new j64(getContext(), d0);
        j64Var.t0 = new ufb(j64Var);
        j64Var.u0 = new ufb(j64Var);
        j64Var.v0 = new y89(j64Var);
        j64Var.w0 = new y89(j64Var);
        tm tmVar = new tm((View) j64Var);
        j64Var.y0 = tmVar;
        tm tmVar2 = new tm((View) j64Var);
        j64Var.z0 = tmVar2;
        j64Var.B0 = 1.0f;
        j64Var.s0 = fsaVar;
        tmVar2.e(true, 1.0f);
        tmVar.e(true, 1.0f);
        ArrayList arrayList = gw6.d0(xgc.t0).h;
        y89 y89Var = j64Var.v0;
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
        ea9 b = ea9.b(str);
        j64Var.x0 = b;
        y89Var.e(b);
        j64Var.k();
        j64Var.setDelegate(this);
        w18Var.addView(j64Var);
        e0();
        if (z) {
            C0(j64Var);
            E0(j64Var, true);
        }
        return j64Var;
    }

    public final yu9 l0(String str, boolean z) {
        float f;
        this.j2 = true;
        this.l2 = true;
        p0();
        w18 w18Var = this.L0;
        int measuredWidth = w18Var.getMeasuredWidth();
        w18Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.L1;
        }
        float floor = (float) Math.floor(0.43f * f);
        fsa fsaVar = new fsa(floor, floor);
        yu9 yu9Var = new yu9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - ol.M(16.0f), (fsaVar.b / 2.0f) + ol.M(72.0f)), fsaVar, str);
        yu9Var.setDelegate(this);
        w18Var.addView(yu9Var);
        e0();
        if (z) {
            C0(yu9Var);
            post(new g18(this, yu9Var, (byte) 0));
        }
        this.l2 = false;
        return yu9Var;
    }

    public final t18 m0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        cs6 cs6Var = this.z0;
        if (cs6Var != null) {
            f = -(cs6Var.k + cs6Var.d);
            f2 = 0.75f / cs6Var.c;
        } else {
            f = 0.0f;
        }
        r26 r26Var = new r26(d0(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? p9bVar = new p9b(context, r26Var.a, r26Var.c, r26Var.b, new fsa(floor, floor), document, obj);
        boolean B4 = s87.B4(document);
        ImageReceiver imageReceiver = p9bVar.z0;
        if (B4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        p9bVar.setDelegate(this);
        this.L0.addView(p9bVar);
        e0();
        return p9bVar;
    }

    public final prb n0(boolean z) {
        fsa paintingSize = getPaintingSize();
        PointF R0 = R0(null);
        prb prbVar = new prb(getContext(), R0, (int) (paintingSize.a / 9.0f), "", this.u1, this.F0);
        float f = paintingSize.a / 9.0f;
        e18 e18Var = new e18(this, (byte) 0);
        prbVar.y0 = (int) (0.5f * f);
        prbVar.z0 = (int) (f * 2.0f);
        prbVar.A0 = e18Var;
        float f2 = R0.x;
        w18 w18Var = this.L0;
        if (f2 == w18Var.getMeasuredWidth() / 2.0f) {
            prbVar.setStickyX(2);
        }
        if (R0.y == w18Var.getMeasuredHeight() / 2.0f) {
            prbVar.setStickyY(2);
        }
        prbVar.setDelegate(this);
        prbVar.setMaxWidth(this.L1 - ol.M(32.0f));
        int i = this.z1;
        prbVar.setTypeface(zb8.e(i).j);
        prbVar.setType(zb8.e(i).h);
        w18Var.addView(prbVar, sye.c(-2.0f, -2));
        e0();
        cs6 cs6Var = this.z0;
        if (cs6Var != null) {
            prbVar.j(1.0f / cs6Var.c);
            prbVar.f(-(cs6Var.k + cs6Var.d));
        }
        if (z) {
            C0(prbVar);
            prbVar.q();
            E0(prbVar, false);
            prbVar.getFocusedView().requestFocus();
            ol.F3(prbVar.getFocusedView());
            this.E0 = true;
            int i2 = zb8.e(i).g;
            k08 k08Var = this.f1;
            k08Var.d(i2, true);
            k08Var.setOutlineType(zb8.e(i).h);
        }
        return prbVar;
    }

    @Override
    public final boolean o() {
        return !(this.D0 instanceof c87);
    }

    public final l3d o0(i3d i3dVar) {
        int measuredWidth;
        int i;
        this.j2 = true;
        getPaintingSize();
        PointF R0 = R0(null);
        w18 w18Var = this.L0;
        if (w18Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.L1;
        } else {
            measuredWidth = w18Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - ol.M(58.0f);
        l3d l3dVar = new l3d(getContext(), R0, this.z1, i3dVar, f / 240.0f, M);
        if (R0.x == w18Var.getMeasuredWidth() / 2.0f) {
            l3dVar.setStickyX(2);
        }
        if (R0.y == w18Var.getMeasuredHeight() / 2.0f) {
            l3dVar.setStickyY(2);
        }
        dmb dmbVar = this.u1;
        if (dmbVar != null && (i = dmbVar.a) != -47814) {
            l3dVar.setColor(i);
        }
        l3dVar.setDelegate(this);
        l3dVar.setMaxWidth(M);
        w18Var.addView(l3dVar, sye.c(-2.0f, -2));
        e0();
        cs6 cs6Var = this.z0;
        if (cs6Var != null) {
            l3dVar.j(1.0f / cs6Var.c);
            l3dVar.f(-(cs6Var.k + cs6Var.d));
        }
        return l3dVar;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        fd1 fd1Var = this.e2;
        if (fd1Var != null) {
            fd1Var.f(null);
            gd1 gd1Var = fd1Var.c;
            if (gd1Var != null) {
                gd1Var.e();
                fd1Var.c = null;
            }
            fd1Var.a.f(false);
        }
        this.g2.f(false);
        q99 q99Var = this.T1;
        if (q99Var != null) {
            ol.C2(q99Var);
            this.T1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ad1 ad1Var;
        this.A0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = ol.q.y;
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
        fd1 fd1Var = this.e2;
        if (fd1Var != null && (ad1Var = fd1Var.e) != null) {
            ad1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.O0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.r2 - this.G1.getPaddingUnderContainer(), R()), 1073741824));
        FrameLayout frameLayout = this.M0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), ol.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.A0 = false;
        if (ol.M(20.0f) >= 0 && !this.o2 && !this.q2) {
            this.A0 = true;
            v0();
            this.A0 = false;
        }
        if (ol.M(20.0f) >= 0) {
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
            w18 w18Var = this.L0;
            if (i < w18Var.getChildCount()) {
                View childAt = w18Var.getChildAt(i);
                if (childAt instanceof yu9) {
                    if (this.D0 == childAt) {
                        E0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(j63.h).withEndAction(new g18(this, (yu9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract void q0();

    public final c87 r0() {
        int i = 0;
        while (true) {
            w18 w18Var = this.L0;
            if (i < w18Var.getChildCount()) {
                View childAt = w18Var.getChildAt(i);
                if (childAt instanceof c87) {
                    return (c87) childAt;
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
    public final void s(t11 t11Var) {
        boolean z = t11Var instanceof n11;
        e28 e28Var = this.X0;
        if (!z && !(t11Var instanceof p11)) {
            e28Var.b(0.05f, 1.0f);
        } else {
            e28Var.b(0.4f, 1.75f);
        }
        e28Var.setDrawCenter(!(t11Var instanceof s11));
        v18 v18Var = this.I0;
        if (v18Var.getCurrentBrush() instanceof s11) {
            this.W0 = true;
        }
        v18Var.setBrush(t11Var);
        dmb dmbVar = this.u1;
        int i = dmbVar.a;
        dmbVar.a = zb8.e(this.z1).c();
        dmbVar.c = this.Y0.get();
        F0(dmbVar, Integer.valueOf(i), false);
        this.J0.invalidate();
    }

    public final android.graphics.Bitmap s0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.vdb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b28.s0(java.util.ArrayList, boolean, boolean, boolean, boolean, vdb):android.graphics.Bitmap");
    }

    public void setBlurManager(qm0 qm0Var) {
        this.Y1 = qm0Var;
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
            w18 w18Var = this.L0;
            if (i < w18Var.getChildCount()) {
                View childAt = w18Var.getChildAt(i);
                if (childAt instanceof p9b) {
                    ImageReceiver imageReceiver = ((p9b) childAt).z0;
                    k79 y = imageReceiver.y();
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
            if (j64Var instanceof prb) {
                this.I1.e = true;
                ol.F3(((prb) j64Var).getEditText());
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
            r44 r44Var = this.n2;
            if (r44Var != null && r44Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.n2.getMeasuredHeight());
                ofFloat.addUpdateListener(new w08(this, (byte) 0));
                this.q2 = true;
                ofFloat.addListener(new p18(this, (byte) 2));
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
        r44 r44Var;
        if (!this.o2 && (r44Var = this.n2) != null && r44Var.getVisibility() != 8) {
            this.n2.setVisibility(8);
        }
        int i = this.r2;
        this.r2 = 0;
        if (i != 0) {
            this.I1.a();
        }
    }

    @Override
    public final zb8 w() {
        return zb8.e(this.z1);
    }

    public final void x0(zb8 zb8Var, Integer num) {
        zb8Var.h(num.intValue(), true);
        zb8Var.g();
        setNewColor(num.intValue());
        this.q1.setSelectedColorIndex(zb8Var.d());
        this.N1 = null;
    }

    public final void y0(Integer num) {
        setNewColor(num.intValue());
        J0(false);
    }

    @Override
    public final void z() {
        O0(new e18(this, (byte) 4), this, 53, 0, getHeight(), false);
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
