package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
public abstract class b16 extends sqa implements sy7, r44, oy7, qqa, hq7 {
    public float A0;
    public final fkb A1;
    public float B0;
    public boolean B1;
    public float C0;
    public pta C1;
    public float D0;
    public float D1;
    public float E0;
    public final Paint E1;
    public boolean F0;
    public final int F1;
    public float G0;
    public final c06 G1;
    public jqa H0;
    public m8 H1;
    public t44 I0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout I1;
    public boolean J0;
    public Rect J1;
    public int K0;
    public Runnable K1;
    public final boolean L0;
    public final fa8 L1;
    public final u06 M0;
    public boolean M1;
    public final tb N0;
    public float N1;
    public final b6 O0;
    public boolean O1;
    public final v06 P0;
    public final ic1 P1;
    public frb Q0;
    public p06 Q1;
    public final FrameLayout R0;
    public final h44 R1;
    public final x06 S0;
    public boolean S1;
    public final zc T0;
    public final mm T1;
    public final FrameLayout U0;
    public final Paint U1;
    public f7 V0;
    public final Paint V1;
    public int W0;
    public jl0 W1;
    public int X0;
    public final float[] X1;
    public float Y0;
    public final int[] Y1;
    public ValueAnimator Z0;
    public a34 Z1;
    public boolean a1;
    public boolean a2;
    public final k08 b1;
    public boolean b2;
    public final zh4 c1;
    public boolean c2;
    public ArrayList d1;
    public int d2;
    public final int e1;
    public int e2;
    public BigInteger f1;
    public int f2;
    public TextView g1;
    public int g2;
    public TextView h1;
    public boolean h2;
    public TextView i1;
    public final ty7 j1;
    public final qy7 k1;
    public final bz7 l1;
    public final ImageView m1;
    public final LinearLayout n1;
    public final TextView o1;
    public final TextView p1;
    public final gy7 q0;
    public final TextView q1;
    public final ly7 r0;
    public final Paint r1;
    public float s0;
    public final Paint s1;
    public final Bitmap t0;
    public float t1;
    public final Bitmap u0;
    public boolean u1;
    public final zcc v0;
    public pta v1;
    public final hp3 w0;
    public final w06 w1;
    public final mq6 x0;
    public final Paint x1;
    public float y0;
    public final Paint y1;
    public float z0;
    public final Paint z1;

    public b16(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, mq6 mq6Var, fd8 fd8Var, final trb trbVar) {
        super(context, activity);
        ic1 ic1Var;
        boolean z;
        int i3;
        yv3[] yv3VarArr;
        nc1 nc1Var;
        ArrayList arrayList2 = arrayList;
        boolean z2 = false;
        this.W0 = 0;
        this.X0 = -1;
        final pf8 pf8Var = (pf8) this;
        this.c1 = new zh4(pf8Var, (byte) 10);
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.x1 = new Paint(1);
        this.y1 = new Paint(1);
        this.z1 = new Paint(1);
        fkb fkbVar = new fkb(1.0f, 0.016773745f, -1);
        this.A1 = fkbVar;
        this.E1 = new Paint(1);
        h44 h44Var = new h44(pf8Var, (byte) 13);
        this.R1 = h44Var;
        this.S1 = false;
        this.T1 = new mm(350L, (View) this, v43.h);
        this.U1 = new Paint(1);
        Paint paint = new Paint(1);
        this.V1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.X1 = new float[2];
        this.Y1 = new int[2];
        new l04(pf8Var, (byte) 18);
        setDelegate(this);
        this.F1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.x(i) && do3.h()) {
            ic1Var = new ic1(captionsVideoFile, h44Var);
        } else {
            ic1Var = null;
        }
        this.P1 = ic1Var;
        if (ic1Var != null) {
            ic1Var.d = new ub5(pf8Var, (byte) 22);
        }
        this.G1 = new trb() {
            @Override
            public final boolean a() {
                return xrb.I.o();
            }

            @Override
            public final void b(float f, float f2, int i4, int i5) {
                xrb.q(f, f2, i4, i5);
            }

            @Override
            public final ColorFilter c() {
                return xrb.v3;
            }

            @Override
            public final Paint d(String str) {
                return xrb.T0(str);
            }

            @Override
            public final boolean e() {
                return qia.D0;
            }

            @Override
            public final int f(int i4) {
                return h(i4);
            }

            @Override
            public final boolean g() {
                return false;
            }

            @Override
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override
            public final int h(int i4) {
                if (i4 == xrb.G8) {
                    return -14145495;
                }
                if (i4 != xrb.E8) {
                    if (i4 == xrb.h5) {
                        return -14737633;
                    }
                    if (i4 == xrb.j5) {
                        return -592138;
                    }
                    if (i4 == xrb.r5) {
                        return -8553091;
                    }
                    if (i4 != xrb.zf) {
                        if (i4 == xrb.Cf) {
                            return -1610612736;
                        }
                        if (i4 == xrb.Ff || i4 == xrb.Jf || i4 == xrb.Ef) {
                            return -9539985;
                        }
                        if (i4 != xrb.G6) {
                            int i5 = xrb.Di;
                            if (i4 == i5) {
                                return -11754001;
                            }
                            if (i4 == xrb.i6) {
                                return 536870911;
                            }
                            if (i4 != xrb.wi && i4 != xrb.vi && i4 != xrb.xi) {
                                if (i4 == xrb.yi) {
                                    return 352321535;
                                }
                                if (i4 != xrb.Bf && i4 != i5) {
                                    if (i4 == xrb.Af) {
                                        return 780633991;
                                    }
                                    if (i4 == xrb.a7) {
                                        return -15921907;
                                    }
                                    if (i4 == xrb.m7) {
                                        return -12500671;
                                    }
                                    if (i4 == xrb.l7) {
                                        return -13133079;
                                    }
                                    if (i4 == xrb.n7) {
                                        return -1;
                                    }
                                    if (i4 == xrb.d6) {
                                        return -15198183;
                                    }
                                    if (i4 == xrb.d7) {
                                        return -16777216;
                                    }
                                    trb trbVar2 = trb.this;
                                    if (trbVar2 != null) {
                                        return trbVar2.h(i4);
                                    }
                                    return xrb.w0(null, i4, false);
                                }
                                return -7895161;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    return -16777216;
                }
                return -1;
            }

            @Override
            public final int j(int i4) {
                return h(i4);
            }

            @Override
            public final void i(int i4, int i5) {
            }
        };
        this.x0 = mq6Var;
        this.L0 = context instanceof BubbleActivity;
        fa8 e = fa8.e(i);
        this.L1 = e;
        e.i(0, true);
        fkbVar.a = e.c();
        fkbVar.c = e.i;
        hp3 hp3Var = new hp3("Paint", true);
        this.w0 = hp3Var;
        this.t0 = bitmap;
        this.u0 = bitmap2;
        this.e1 = i2;
        zcc zccVar = new zcc();
        this.v0 = zccVar;
        byte b = 2;
        zccVar.a = new n25(pf8Var, (byte) 15);
        u06 u06Var = new u06(pf8Var, context, new r08(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.M0 = u06Var;
        u06Var.setDelegate(new wn4(pf8Var, fd8Var, false, (byte) 7));
        u06Var.setUndoStore(zccVar);
        u06Var.setQueue(hp3Var);
        u06Var.setVisibility(4);
        addView(u06Var, rwe.e(-1, -1, 51));
        tb tbVar = new tb((byte) 19, context, pf8Var);
        this.N0 = tbVar;
        tbVar.setVisibility(4);
        addView(tbVar, rwe.e(-1, -1, 51));
        byte b2 = 11;
        v06 v06Var = new v06(pf8Var, context, new bj4(pf8Var, (byte) 11));
        this.P0 = v06Var;
        addView(v06Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i4 = 0;
            nc1 nc1Var2 = null;
            while (i4 < size) {
                lic licVar = (lic) arrayList2.get(i4);
                byte b3 = licVar.a;
                if (b3 == 0) {
                    ?? e0 = e0(licVar.C, licVar.B, z2);
                    if ((licVar.b & 2) != 0) {
                        e0.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                    layoutParams.width = licVar.q;
                    layoutParams.height = licVar.r;
                    i3 = size;
                    nc1Var = e0;
                } else if (b3 == b2) {
                    if (nc1Var2 != null) {
                        i3 = size;
                        nc1Var2.u(licVar.V, licVar.W, licVar.j, licVar.X);
                        i4++;
                        arrayList2 = arrayList;
                        size = i3;
                        z2 = false;
                        b2 = 11;
                        b = 2;
                    } else {
                        i3 = size;
                        nc1 c0 = c0();
                        c0.setType(licVar.b);
                        c0.setTypeface(licVar.n);
                        c0.setBaseFontSize(licVar.m);
                        w0(c0, licVar.p);
                        fkb swatch = c0.getSwatch();
                        swatch.a = licVar.l;
                        c0.setSwatch(swatch);
                        c0.u(licVar.V, licVar.W, licVar.j, licVar.X);
                        nc1Var2 = c0;
                        nc1Var = c0;
                    }
                } else {
                    i3 = size;
                    if (b3 == 1) {
                        ?? f0 = f0(z2);
                        f0.setType(licVar.b);
                        f0.setTypeface(licVar.n);
                        f0.setBaseFontSize(licVar.m);
                        SpannableString spannableString = new SpannableString(licVar.j);
                        ArrayList arrayList3 = licVar.k;
                        int size2 = arrayList3.size();
                        ArrayList arrayList4 = arrayList3;
                        for (int i5 = z2; i5 < size2; i5++) {
                            kic kicVar = (kic) arrayList4.get(i5);
                            hm hmVar = new hm(kicVar.document_id, f0.getFontMetricsInt());
                            int i6 = kicVar.offset;
                            spannableString.setSpan(hmVar, i6, kicVar.length + i6, 33);
                            arrayList4 = arrayList4;
                        }
                        CharSequence m = bw3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (yv3VarArr = (yv3[]) ((Spanned) m).getSpans(0, m.length(), yv3.class)) != null) {
                            for (yv3 yv3Var : yv3VarArr) {
                                yv3Var.b = 0.85f;
                            }
                        }
                        f0.setText(m);
                        w0(f0, licVar.p);
                        fkb swatch2 = f0.getSwatch();
                        swatch2.a = licVar.l;
                        f0.setSwatch(swatch2);
                        nc1Var = f0;
                    } else {
                        byte b4 = b;
                        if (b3 == b4) {
                            ?? d0 = d0(licVar.j, false);
                            d0.D0 = false;
                            if ((licVar.b & b4) != 0) {
                                d0.r(false);
                            }
                            if ((licVar.b & 16) != 0) {
                                d0.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = d0.getLayoutParams();
                            layoutParams2.width = licVar.q;
                            layoutParams2.height = licVar.r;
                            nc1Var = d0;
                        } else {
                            i4++;
                            arrayList2 = arrayList;
                            size = i3;
                            z2 = false;
                            b2 = 11;
                            b = 2;
                        }
                    }
                }
                nc1Var.setX((licVar.c * this.H0.a) - (((1.0f - licVar.v) * licVar.q) / 2.0f));
                nc1Var.setY((licVar.d * this.H0.b) - (((1.0f - licVar.v) * licVar.r) / 2.0f));
                nc1Var.setPosition(new PointF((licVar.q / 2.0f) + nc1Var.getX(), (licVar.r / 2.0f) + nc1Var.getY()));
                nc1Var.setScale(licVar.v);
                nc1Var.setRotation((float) (((-licVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
                arrayList2 = arrayList;
                size = i3;
                z2 = false;
                b2 = 11;
                b = 2;
            }
        }
        this.P0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.O0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.R0 = frameLayout;
        frameLayout.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, rwe.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setImageResource(2131232550);
        imageView.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
        imageView.setBackground(xrb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                pf8 pf8Var2 = pf8Var;
                switch (b5) {
                    case 0:
                        u06 u06Var2 = pf8Var2.M0;
                        if (u06Var2 != null && (u06Var2.getCurrentBrush() instanceof v01)) {
                            u06Var2.b();
                            pf8Var2.j1.setSelectedIndex(1);
                            pf8Var2.s((w01) w01.a.get(0));
                            return;
                        }
                        pf8Var2.v0.c();
                        return;
                    case 1:
                        u06 u06Var3 = pf8Var2.M0;
                        zcc zccVar2 = pf8Var2.v0;
                        if (zccVar2.a()) {
                            if (u06Var3 != null && (u06Var3.getCurrentBrush() instanceof v01)) {
                                u06Var3.b();
                                pf8Var2.j1.setSelectedIndex(1);
                                pf8Var2.s((w01) w01.a.get(0));
                            }
                            u06Var3.a();
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            pf8Var2.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        t44 t44Var = pf8Var2.I0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (pf8Var2.a2) {
                            pf8Var2.i0(false);
                        }
                        pf8Var2.s0(pf8Var2.I0);
                        pf8Var2.t0(null, true);
                        return;
                    default:
                        pf8Var2.t0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, rwe.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n1 = linearLayout;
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
        linearLayout.setOnClickListener(new x00((byte) 8));
        frameLayout.addView(linearLayout, rwe.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.o1 = textView2;
        textView2.setBackground(xrb.f0(822083583, 7, -1));
        textView2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        textView2.setText(xd6.M0(2131746998, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(hl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                pf8 pf8Var2 = pf8Var;
                switch (b5) {
                    case 0:
                        u06 u06Var2 = pf8Var2.M0;
                        if (u06Var2 != null && (u06Var2.getCurrentBrush() instanceof v01)) {
                            u06Var2.b();
                            pf8Var2.j1.setSelectedIndex(1);
                            pf8Var2.s((w01) w01.a.get(0));
                            return;
                        }
                        pf8Var2.v0.c();
                        return;
                    case 1:
                        u06 u06Var3 = pf8Var2.M0;
                        zcc zccVar2 = pf8Var2.v0;
                        if (zccVar2.a()) {
                            if (u06Var3 != null && (u06Var3.getCurrentBrush() instanceof v01)) {
                                u06Var3.b();
                                pf8Var2.j1.setSelectedIndex(1);
                                pf8Var2.s((w01) w01.a.get(0));
                            }
                            u06Var3.a();
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            pf8Var2.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        t44 t44Var = pf8Var2.I0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (pf8Var2.a2) {
                            pf8Var2.i0(false);
                        }
                        pf8Var2.s0(pf8Var2.I0);
                        pf8Var2.t0(null, true);
                        return;
                    default:
                        pf8Var2.t0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = tn8.l(frameLayout, textView2, rwe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.p1 = l;
        l.setBackground(xrb.f0(822083583, 7, -1));
        l.setText(xd6.M0(2131752058, null));
        l.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(hl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                pf8 pf8Var2 = pf8Var;
                switch (b5) {
                    case 0:
                        u06 u06Var2 = pf8Var2.M0;
                        if (u06Var2 != null && (u06Var2.getCurrentBrush() instanceof v01)) {
                            u06Var2.b();
                            pf8Var2.j1.setSelectedIndex(1);
                            pf8Var2.s((w01) w01.a.get(0));
                            return;
                        }
                        pf8Var2.v0.c();
                        return;
                    case 1:
                        u06 u06Var3 = pf8Var2.M0;
                        zcc zccVar2 = pf8Var2.v0;
                        if (zccVar2.a()) {
                            if (u06Var3 != null && (u06Var3.getCurrentBrush() instanceof v01)) {
                                u06Var3.b();
                                pf8Var2.j1.setSelectedIndex(1);
                                pf8Var2.s((w01) w01.a.get(0));
                            }
                            u06Var3.a();
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            pf8Var2.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        t44 t44Var = pf8Var2.I0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (pf8Var2.a2) {
                            pf8Var2.i0(false);
                        }
                        pf8Var2.s0(pf8Var2.I0);
                        pf8Var2.t0(null, true);
                        return;
                    default:
                        pf8Var2.t0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = tn8.l(frameLayout, l, rwe.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.q1 = l2;
        l2.setBackground(xrb.f0(822083583, 7, -1));
        l2.setText(xd6.M0(2131751311, null));
        l2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(hl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                pf8 pf8Var2 = pf8Var;
                switch (b5) {
                    case 0:
                        u06 u06Var2 = pf8Var2.M0;
                        if (u06Var2 != null && (u06Var2.getCurrentBrush() instanceof v01)) {
                            u06Var2.b();
                            pf8Var2.j1.setSelectedIndex(1);
                            pf8Var2.s((w01) w01.a.get(0));
                            return;
                        }
                        pf8Var2.v0.c();
                        return;
                    case 1:
                        u06 u06Var3 = pf8Var2.M0;
                        zcc zccVar2 = pf8Var2.v0;
                        if (zccVar2.a()) {
                            if (u06Var3 != null && (u06Var3.getCurrentBrush() instanceof v01)) {
                                u06Var3.b();
                                pf8Var2.j1.setSelectedIndex(1);
                                pf8Var2.s((w01) w01.a.get(0));
                            }
                            u06Var3.a();
                            zccVar2.c.clear();
                            zccVar2.b.clear();
                            hl.d3(new y1c(zccVar2, (byte) 10));
                            pf8Var2.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        t44 t44Var = pf8Var2.I0;
                        if (t44Var instanceof ppb) {
                            hl.u1(((ppb) t44Var).getFocusedView());
                        }
                        if (pf8Var2.a2) {
                            pf8Var2.i0(false);
                        }
                        pf8Var2.s0(pf8Var2.I0);
                        pf8Var2.t0(null, true);
                        return;
                    default:
                        pf8Var2.t0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, rwe.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        x06 x06Var = new x06(pf8Var, context);
        this.S0 = x06Var;
        x06Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), 0);
        x06Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(x06Var, rwe.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        ty7 ty7Var = new ty7(context, z);
        this.j1 = ty7Var;
        ty7Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        ty7Var.setDelegate(this);
        ty7Var.setSelectedIndex(1);
        x06Var.addView(ty7Var, rwe.c(48.0f, -1));
        qy7 qy7Var = new qy7(context);
        this.k1 = qy7Var;
        qy7Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        qy7Var.setVisibility(8);
        qy7Var.setDelegate(this);
        qy7Var.setAlignment(fa8.e(i).g);
        x06Var.addView(qy7Var, rwe.c(48.0f, -1));
        zc zcVar = new zc(pf8Var, context);
        this.T0 = zcVar;
        addView(zcVar, rwe.c(-1.0f, -1));
        bz7 bz7Var = new bz7(context);
        this.l1 = bz7Var;
        bz7Var.setVisibility(8);
        bz7Var.setOnItemClickListener(new di4(pf8Var, (byte) 7));
        qy7Var.setTypefaceListView(bz7Var);
        zcVar.addView(bz7Var, rwe.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.r1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.r1.setColor(1728053247);
        this.r1.setStrokeWidth(Math.max(2, hl.M(1.0f)));
        this.s1.setColor(xrb.v0(xrb.G8, this.G1));
        w06 w06Var = new w06(pf8Var, context);
        this.w1 = w06Var;
        w06Var.setVisibility(8);
        w06Var.setColorPalette(fa8.e(i));
        w06Var.setColorListener(new e06(pf8Var, (byte) 0));
        x06Var.addView(w06Var, rwe.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        gy7 gy7Var = new gy7(context);
        this.q0 = gy7Var;
        gy7Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        gy7Var.setBackground(xrb.f0(1090519039, 1, -1));
        x06Var.addView(gy7Var, rwe.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        ly7 ly7Var = new ly7(context);
        this.r0 = ly7Var;
        ly7Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        ly7Var.setBackground(xrb.f0(1090519039, 1, -1));
        ly7Var.setOnClickListener(new dy4(pf8Var, context, bitmap2, (byte) 5));
        x06Var.addView(ly7Var, rwe.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        k08 k08Var = new k08(context);
        this.b1 = k08Var;
        k08Var.setColorSwatch(this.A1);
        k08Var.setRenderView(this.M0);
        k08Var.setValueOverride(this.c1);
        this.A1.c = this.c1.get();
        k08Var.setOnUpdate(new tl3(pf8Var, i, (byte) 17));
        addView(k08Var, rwe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U0 = frameLayout2;
        addView(frameLayout2, rwe.c(-1.0f, -1));
        this.z1.setStyle(style);
        this.z1.setStrokeWidth(hl.M(2.0f));
        u0(this.A1, null);
        s((w01) w01.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = hl.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), hl.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.W0 == 2) {
            return this.k1;
        }
        return this.j1;
    }

    private int getFrameRotation() {
        int i = this.e1;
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
        int i;
        jqa jqaVar = this.H0;
        if (jqaVar != null) {
            return jqaVar;
        }
        Bitmap bitmap = this.t0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = qia.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        jqa jqaVar2 = new jqa(width, height);
        float f = i;
        jqaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        jqaVar2.b = floor;
        if (floor > f) {
            jqaVar2.b = f;
            jqaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.H0 = jqaVar2;
        return jqaVar2;
    }

    public void setNewColor(int i) {
        fkb fkbVar = this.A1;
        int i2 = fkbVar.a;
        fkbVar.a = i;
        u0(fkbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new cn(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.K0 = i;
        t44 t44Var = this.I0;
        if (t44Var instanceof ppb) {
            ((ppb) t44Var).setType(i);
        }
        fa8 e = fa8.e(this.F1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.k1.setOutlineType(i);
    }

    public void setTextWeightRange(t44 t44Var) {
        boolean z = t44Var instanceof nc1;
        k08 k08Var = this.b1;
        if (z) {
            k08Var.b(0.3f, 1.1f);
        } else {
            k08Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.V0 = f7Var;
        f7Var.setClipToPadding(false);
        this.V0.setOrientation(0);
        this.S0.addView(this.V0, rwe.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.g1 = textView;
        textView.setText(xd6.M0(2131746996, null).toUpperCase());
        TextView textView2 = this.g1;
        int i = xrb.i6;
        c06 c06Var = this.G1;
        vsb.R(textView2, xrb.f0(xrb.v0(i, c06Var), 7, -1), null, vsb.M(i), c06Var);
        this.g1.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        this.g1.setTextColor(-1);
        this.g1.setTextSize(1, 14.0f);
        this.g1.setGravity(1);
        this.g1.setTypeface(hl.o());
        this.g1.setSingleLine();
        this.g1.setOnClickListener(new b06(this, (byte) 0));
        this.V0.addView(this.g1, rwe.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(xd6.M0(2131746995, null).toUpperCase());
        vsb.R(this.h1, xrb.f0(xrb.v0(i, c06Var), 7, -1), null, vsb.M(i), c06Var);
        this.h1.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        this.h1.setOnClickListener(new b06(this, (byte) 1));
        this.h1.setTextColor(-1);
        this.h1.setTextSize(1, 14.0f);
        this.h1.setGravity(1);
        this.h1.setTypeface(hl.o());
        this.h1.setAlpha(0.6f);
        this.h1.setSingleLine();
        this.V0.addView(this.h1, rwe.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.i1 = textView4;
        textView4.setText(xd6.M0(2131746994, null).toUpperCase());
        vsb.R(this.i1, xrb.f0(xrb.v0(i, c06Var), 7, -1), null, vsb.M(i), c06Var);
        this.i1.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        this.i1.setTextColor(-1);
        this.i1.setTextSize(1, 14.0f);
        this.i1.setGravity(1);
        this.i1.setTypeface(hl.o());
        this.i1.setAlpha(0.6f);
        this.i1.setSingleLine();
        this.i1.setOnClickListener(new b06(this, (byte) 4));
        this.V0.addView(this.i1, rwe.l(1.0f, 0, -2));
    }

    public static void w0(ppb ppbVar, int i) {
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

    @Override
    public final void A(t44 t44Var) {
        int[] h0 = h0(t44Var);
        A0(new m06(this, t44Var, (byte) 2), this, 51, h0[0], h0[1] - hl.M(32.0f));
    }

    public final void A0(Runnable runnable, b16 b16Var, int i, int i2, int i3) {
        m8 m8Var = this.H1;
        if (m8Var != null && m8Var.isShowing()) {
            this.H1.d(true);
            return;
        }
        if (this.I1 == null) {
            this.J1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.G1);
            this.I1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.I1.setBackgroundColor(-14145495);
            this.I1.setOnTouchListener(new a7(this, (byte) 8));
            this.I1.setDispatchKeyEventListener(new i06(this));
            this.I1.setShownFromBottom(true);
        }
        this.I1.d();
        runnable.run();
        if (this.H1 == null) {
            m8 m8Var2 = new m8(this.I1, -2, -2);
            this.H1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(2131755191);
            this.H1.setOutsideTouchable(true);
            this.H1.setClippingEnabled(true);
            this.H1.setInputMethodMode(2);
            this.H1.setSoftInputMode(0);
            this.H1.getContentView().setFocusableInTouchMode(true);
            this.H1.setOnDismissListener(new x6(this, (byte) 5));
        }
        this.I1.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE));
        this.H1.setFocusable(true);
        this.H1.showAtLocation(b16Var, i, i2 - (this.I1.getMeasuredWidth() / 2), i3 - this.I1.getMeasuredHeight());
        m8.i(this.I1);
    }

    public final void B0(boolean z) {
        float f;
        if (this.u1 != z) {
            this.u1 = z;
            pta ptaVar = this.v1;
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
            this.v1 = ptaVar2;
            qta qtaVar = new qta();
            if (!z) {
                f2 = 0.0f;
            }
            qtaVar.i = f2;
            qtaVar.b(1250.0f);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            if (z) {
                bz7 bz7Var = this.l1;
                bz7Var.setAlpha(0.0f);
                bz7Var.setVisibility(0);
            }
            this.v1.b(new h10(this, (byte) 6));
            this.v1.a(new j06(this, z, (byte) 0));
            this.v1.h();
        }
    }

    public final void C0() {
        ic1 ic1Var = this.P1;
        if (ic1Var != null) {
            ic1Var.b.c();
            jc1 jc1Var = ic1Var.c;
            if (jc1Var != null) {
                jc1Var.e();
                ic1Var.c = null;
            }
        }
        this.M0.h();
        this.P0.setVisibility(8);
        this.O0.setVisibility(8);
        this.w0.postRunnable(new wm3((byte) 20));
    }

    @Override
    public final void D() {
        B0(true);
    }

    public final PointF D0(t44 t44Var) {
        float f = 200.0f;
        mq6 mq6Var = this.x0;
        if (mq6Var != null) {
            f = 200.0f / mq6Var.c;
        }
        if (t44Var != null) {
            PointF position = t44Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (mq6Var != null) {
            f2 = 100.0f / mq6Var.c;
        }
        PointF b0 = b0();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                v06 v06Var = this.P0;
                if (i >= v06Var.getChildCount()) {
                    break;
                }
                View childAt = v06Var.getChildAt(i);
                if (childAt instanceof t44) {
                    PointF position2 = ((t44) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - b0.y, 2.0d) + Math.pow(position2.x - b0.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return b0;
            }
            b0 = new PointF(b0.x + f, b0.y + f);
        }
    }

    public final void E0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.W0 != i && this.X0 != i) {
            ValueAnimator valueAnimator = this.Z0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.W0;
            ViewGroup viewGroup3 = this.k1;
            ViewGroup viewGroup4 = this.j1;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.X0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.F1;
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
            fkb fkbVar = this.A1;
            fkbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.O1 = z2;
            u0(fkbVar, null);
            this.O1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.Z0 = duration;
            duration.setInterpolator(v43.f);
            this.Z0.addUpdateListener(new nk(this, viewGroup, viewGroup2, (byte) 2));
            this.Z0.addListener(new gq1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.Z0.start();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            v06 v06Var = this.P0;
            if (i < v06Var.getChildCount()) {
                View childAt = v06Var.getChildAt(i);
                if (childAt != this.I0) {
                    if (childAt instanceof t44) {
                        t44 t44Var = (t44) childAt;
                        if (!t44Var.n0 && t44Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((t44) childAt).m();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void K(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > hl.M(50.0f) && this.b2 && !hl.E && !hl.P1()) {
            if (z) {
                this.f2 = i;
                ef7.d1().edit().putInt("kbd_height_land3", this.f2).commit();
            } else {
                this.e2 = i;
                ef7.d1().edit().putInt("kbd_height", this.e2).commit();
            }
        }
        if (this.a2) {
            if (z) {
                i2 = this.f2;
            } else {
                i2 = this.e2;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = hl.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                requestLayout();
                vz5 vz5Var = ((pf8) this).j2.L1;
                if (vz5Var != null) {
                    vz5Var.a();
                }
                getHeight();
            }
        }
        if (this.g2 == i && this.h2 == z) {
            getHeight();
            return;
        }
        this.g2 = i;
        this.h2 = z;
        boolean z4 = this.b2;
        t44 t44Var = this.I0;
        if (t44Var instanceof ppb) {
            if (((ppb) t44Var).getEditText().isFocused() && i > 0) {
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
            z0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z4 && !this.a2) {
            this.d2 = 0;
            requestLayout();
            vz5 vz5Var2 = ((pf8) this).j2.L1;
            if (vz5Var2 != null) {
                vz5Var2.a();
            }
        }
        getHeight();
    }

    @Override
    public final void a() {
        y0(true);
    }

    public final void a0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new m06(this, (t44) view, (byte) 1)).start();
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
        hashSet.add(Integer.valueOf(xrb.m7));
        hashSet.add(Integer.valueOf(xrb.l7));
        hashSet.add(Integer.valueOf(xrb.n7));
        hashSet.add(Integer.valueOf(xrb.d6));
        hashSet.add(Integer.valueOf(xrb.d7));
    }

    @Override
    public final void b() {
        setTextType((this.K0 + 1) % 4);
    }

    public final PointF b0() {
        mq6 mq6Var;
        jqa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.x0 != null) {
            double radians = (float) Math.toRadians(-(mq6Var.k + mq6Var.d));
            float cos = (float) ((Math.cos(radians) * mq6Var.a) - (Math.sin(radians) * mq6Var.b));
            float d = (float) tn8.d(radians, mq6Var.b, Math.sin(radians) * mq6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    @Override
    public final void c(int i) {
        t44 t44Var = this.I0;
        if (t44Var instanceof ppb) {
            w0((ppb) t44Var, i);
            fa8 e = fa8.e(this.F1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final nc1 c0() {
        ((pf8) this).j2.h0.isFocusable();
        jqa paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        nc1 nc1Var = new nc1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new fkb(1.0f, this.A1.c, -1));
        float f = paintingSize.a / 9.0f;
        f06 f06Var = new f06(this, (byte) 2);
        nc1Var.y0 = (int) (0.5f * f);
        nc1Var.z0 = (int) (f * 2.0f);
        nc1Var.A0 = f06Var;
        nc1Var.B0 = true;
        nc1Var.setStickyX(2);
        nc1Var.setDelegate(this);
        nc1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        nc1Var.setTypeface(fa8.e(this.F1).j);
        nc1Var.setType(3);
        ic1 ic1Var = this.P1;
        if (ic1Var != null) {
            ic1Var.b(nc1Var);
        } else {
            final h44 h44Var = this.R1;
            Objects.requireNonNull(h44Var);
            nc1Var.setPositionProvider(new n25(h44Var, (byte) 17));
            nc1Var.setOnEditing(new ngc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            h44Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            h44Var.K(((Long) obj).longValue());
                            return;
                    }
                }
            });
            nc1Var.setOnSeek(new ngc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            h44Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            h44Var.K(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.P0.addView(nc1Var, rwe.c(-2.0f, -2));
        w0(nc1Var, 1);
        mq6 mq6Var = this.x0;
        if (mq6Var != null) {
            nc1Var.j(1.0f / mq6Var.c);
            nc1Var.f(-(mq6Var.k + mq6Var.d));
        }
        return nc1Var;
    }

    public final cd8 d0(String str, boolean z) {
        float f;
        jqa jqaVar;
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
        v06 v06Var = this.P0;
        if (i > 0) {
            float floor = (float) Math.floor(v06Var.getMeasuredWidth() * 0.5d);
            jqaVar = new jqa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(v06Var.getMeasuredHeight() * 0.5d);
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
        v06Var.addView(cd8Var);
        if (z) {
            r0(cd8Var);
            t0(cd8Var, true);
        }
        return cd8Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        v06 v06Var;
        ppb ppbVar;
        String str;
        if (i == lq7.F5 && (v06Var = this.P0) != null) {
            for (int i3 = 0; i3 < v06Var.getChildCount(); i3++) {
                View childAt = v06Var.getChildAt(i3);
                if ((childAt instanceof ppb) && (str = (ppbVar = (ppb) childAt).C0) != null) {
                    ppbVar.setTypeface(str);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mq6 mq6Var;
        b6 b6Var;
        int i = 0;
        v06 v06Var = this.P0;
        if (view == v06Var) {
            float d = this.T1.d(this.M1);
            if (d > 0.0f) {
                int p1 = xrb.p1(d, 1090519039);
                Paint paint = this.U1;
                paint.setShadowLayer(hl.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(v06Var.getX(), v06Var.getY());
                canvas.scale(v06Var.getScaleX(), v06Var.getScaleY(), v06Var.getWidth() / 2.0f, v06Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, v06Var.getWidth(), v06Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, v06Var.getWidth(), v06Var.getHeight(), this.V1);
                canvas.restore();
            }
        }
        if ((view == this.M0 || view == this.N0 || ((view == v06Var && v06Var.getClipChildren()) || (view == (b6Var = this.O0) && b6Var.getClipChildren()))) && (mq6Var = this.x0) != null) {
            canvas.save();
            if (!this.L0) {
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
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.B0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.d2) - currentActionBarHeight) - hl.M(48.0f))) - scaleY) / 2.0f) + hl.M(8.0f) + i + this.C0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final defpackage.r06 e0(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b16.e0(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):r06");
    }

    public final ppb f0(boolean z) {
        ((pf8) this).j2.h0.isFocusable();
        jqa paintingSize = getPaintingSize();
        PointF D0 = D0(null);
        ppb ppbVar = new ppb(getContext(), D0, (int) (paintingSize.a / 9.0f), "", this.A1, this.K0);
        float f = paintingSize.a / 9.0f;
        f06 f06Var = new f06(this, (byte) 3);
        ppbVar.y0 = (int) (0.5f * f);
        ppbVar.z0 = (int) (f * 2.0f);
        ppbVar.A0 = f06Var;
        float f2 = D0.x;
        v06 v06Var = this.P0;
        if (f2 == v06Var.getMeasuredWidth() / 2.0f) {
            ppbVar.setStickyX(2);
        }
        if (D0.y == v06Var.getMeasuredHeight() / 2.0f) {
            ppbVar.setStickyY(2);
        }
        ppbVar.setDelegate(this);
        ppbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.F1;
        ppbVar.setTypeface(fa8.e(i).j);
        ppbVar.setType(fa8.e(i).h);
        v06Var.addView(ppbVar, rwe.c(-2.0f, -2));
        mq6 mq6Var = this.x0;
        if (mq6Var != null) {
            ppbVar.j(1.0f / mq6Var.c);
            ppbVar.f(-(mq6Var.k + mq6Var.d));
        }
        if (z) {
            r0(ppbVar);
            ppbVar.q();
            t0(ppbVar, false);
            ppbVar.getFocusedView().requestFocus();
            hl.F3(ppbVar.getFocusedView());
            this.J0 = true;
            int i2 = fa8.e(i).g;
            qy7 qy7Var = this.k1;
            qy7Var.d(i2, true);
            qy7Var.setOutlineType(fa8.e(i).h);
        }
        return ppbVar;
    }

    public final void g0() {
        t44 t44Var = this.I0;
        if ((t44Var instanceof ppb) && !this.J0) {
            ppb ppbVar = (ppb) t44Var;
            if (ppbVar instanceof nc1) {
                nc1 nc1Var = (nc1) ppbVar;
                nc1Var.z();
                if (nc1Var.E0 == null) {
                    return;
                }
            }
            this.J0 = true;
            ppbVar.q();
            View focusedView = ppbVar.getFocusedView();
            focusedView.requestFocus();
            hl.F3(focusedView);
        }
    }

    public int getAdditionalBottom() {
        return hl.M(24.0f);
    }

    public int getAdditionalTop() {
        return hl.M(48.0f);
    }

    public View getCancelView() {
        return this.q0;
    }

    public long getCaptionsTrimEnd() {
        return 0L;
    }

    public long getCaptionsTrimStart() {
        return 0L;
    }

    public File getCaptionsVideoFile() {
        return null;
    }

    public long getCaptionsVideoPosition() {
        return 0L;
    }

    public float getCropRotation() {
        mq6 mq6Var = this.x0;
        if (mq6Var != null) {
            return mq6Var.d + mq6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.r0;
    }

    public long getLcm() {
        return this.f1.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        hm[] hmVarArr;
        v06 v06Var = this.P0;
        int childCount = v06Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = v06Var.getChildAt(i);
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
                                document = wl.e(this.F1, hmVar.getDocumentId());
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
        return this.s0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public ee9 getRenderView() {
        return this.M0;
    }

    public float getSelectedEntityBottom() {
        t44 t44Var = this.I0;
        v06 v06Var = this.P0;
        if (t44Var == null) {
            return getY() + v06Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        t44Var.getLocationInWindow(iArr);
        return (v06Var.getScaleY() * this.I0.getHeight()) + iArr[1];
    }

    public frb getThanosEffect() {
        if (!frb.c()) {
            return null;
        }
        if (this.Q0 == null) {
            frb frbVar = new frb(getContext(), new f06(this, (byte) 0));
            this.Q0 = frbVar;
            addView(frbVar);
        }
        return this.Q0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.I0 != null) {
            t0(null, true);
        }
        float x = motionEvent.getX();
        u06 u06Var = this.M0;
        float translationX = ((x - u06Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / u06Var.getScaleX();
        float y = ((((motionEvent.getY() - u06Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + hl.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / u06Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-u06Var.getRotation());
        double d2 = y;
        float measuredWidth = (u06Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (u06Var.getMeasuredHeight() / 2.0f) + ((float) tn8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        u06Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final int[] h0(t44 t44Var) {
        float[] fArr = this.X1;
        fArr[0] = t44Var.getWidth() / 2.0f;
        fArr[1] = t44Var.getHeight() / 2.0f;
        t44Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + t44Var.getLeft();
        fArr[1] = fArr[1] + t44Var.getTop();
        ViewParent parent = t44Var.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            fArr[0] = fArr[0] - view.getScrollX();
            fArr[1] = fArr[1] - view.getScrollY();
            view.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            parent = view.getParent();
        }
        int round = Math.round(fArr[0]);
        int[] iArr = this.Y1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = hl.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.P0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) tn8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final boolean i(t44 t44Var) {
        return t0(t44Var, true);
    }

    public final void i0(boolean z) {
        if (this.a2) {
            z0(0);
        }
        if (z) {
            a34 a34Var = this.Z1;
            if (a34Var != null && a34Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new g06(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new s06(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
                return;
            }
            j0();
        }
    }

    public final void j0() {
        a34 a34Var;
        vz5 vz5Var;
        if (this.d2 > 0 && (vz5Var = ((pf8) this).j2.L1) != null) {
            vz5Var.a();
        }
        if (!this.a2 && (a34Var = this.Z1) != null && a34Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        this.d2 = 0;
    }

    public final void k0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.u0;
        o23 o23Var = null;
        try {
            try {
                u84 u84Var = new u84(getContext());
                u84Var.g(1);
                u84Var.f(1);
                u84Var.b = false;
                v84 a = u84Var.a();
                if (!a.c.k()) {
                    if (g11.a) {
                        ed4.d("face detection is not operational");
                    }
                } else {
                    cn3 cn3Var = new cn3((byte) 4);
                    rc0 rc0Var = (rc0) cn3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    cn3Var.d = bitmap;
                    rc0Var.a = width;
                    rc0Var.b = height;
                    rc0Var.c = getFrameRotation();
                    if (((ByteBuffer) cn3Var.c) == null && ((Bitmap) cn3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(cn3Var);
                        ArrayList arrayList = new ArrayList();
                        jqa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            t84 t84Var = (t84) h.get(h.keyAt(i));
                            int i2 = this.e1;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            wb8 wb8Var = new wb8(t84Var, bitmap, paintingSize, z);
                            if (wb8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(wb8Var);
                            }
                        }
                        this.d1 = arrayList;
                    } catch (Throwable th) {
                        ed4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                ed4.g(e, true);
                if (0 != 0) {
                    o23Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                o23Var.d();
            }
            throw th2;
        }
    }

    public final void l0(Integer num) {
        int intValue = num.intValue();
        fa8 fa8Var = this.L1;
        fa8Var.h(intValue, true);
        fa8Var.g();
        setNewColor(num.intValue());
        int d = fa8Var.d();
        w06 w06Var = this.w1;
        w06Var.setSelectedColorIndex(d);
        w06Var.getAdapter().f();
    }

    public final void m0(Integer num) {
        setNewColor(num.intValue());
        y0(false);
    }

    public final void n0() {
        r7b r7bVar;
        t44 t44Var = this.I0;
        if (t44Var != null) {
            PointF D0 = D0(t44Var);
            t44 t44Var2 = this.I0;
            boolean z = t44Var2 instanceof r7b;
            v06 v06Var = this.P0;
            if (z) {
                r7b r7bVar2 = new r7b(getContext(), (r7b) this.I0, D0);
                r7bVar2.setDelegate(this);
                v06Var.addView(r7bVar2);
                r7bVar = r7bVar2;
            } else if (t44Var2 instanceof ppb) {
                ppb ppbVar = new ppb(getContext(), (ppb) this.I0, D0);
                ppbVar.setDelegate(this);
                ppbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                v06Var.addView(ppbVar, rwe.c(-2.0f, -2));
                r7bVar = ppbVar;
            } else {
                r7bVar = null;
            }
            r0(r7bVar);
            t0(r7bVar, true);
        }
        m8 m8Var = this.H1;
        if (m8Var != null && m8Var.isShowing()) {
            this.H1.d(true);
        }
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(boolean z) {
        int i;
        int i2;
        if (this.W0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.b1.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.S0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.R0.setLayerType(i3, null);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        ic1 ic1Var = this.P1;
        if (ic1Var != null) {
            ic1Var.f(null);
            jc1 jc1Var = ic1Var.c;
            if (jc1Var != null) {
                jc1Var.e();
                ic1Var.c = null;
            }
            ic1Var.a.j(false);
        }
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int Q;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.Z1 != null) {
            if (hl.P1()) {
                Q = i6 - this.Z1.getMeasuredHeight();
            } else {
                Q = (Q() + i6) - this.Z1.getMeasuredHeight();
            }
            a34 a34Var = this.Z1;
            a34Var.layout(0, Q, a34Var.getMeasuredWidth(), this.Z1.getMeasuredHeight() + Q);
        }
        if (!this.L0) {
            i7 = hl.m;
        }
        u06 u06Var = this.M0;
        int ceil = (int) Math.ceil((i5 - u06Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + jl9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - hl.M(48.0f)) - u06Var.getMeasuredHeight()) / 2, i7);
        u06Var.layout(ceil, additionalTop, u06Var.getMeasuredWidth() + ceil, u06Var.getMeasuredHeight() + additionalTop);
        tb tbVar = this.N0;
        tbVar.layout(ceil, additionalTop, tbVar.getMeasuredWidth() + ceil, tbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = u06Var.getMeasuredWidth();
        v06 v06Var = this.P0;
        int measuredWidth2 = ((measuredWidth - v06Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((u06Var.getMeasuredHeight() - v06Var.getMeasuredHeight()) / 2) + additionalTop;
        v06Var.layout(measuredWidth2, measuredHeight, v06Var.getMeasuredWidth() + measuredWidth2, v06Var.getMeasuredHeight() + measuredHeight);
        frb frbVar = this.Q0;
        if (frbVar != null) {
            frbVar.layout(measuredWidth2, measuredHeight, v06Var.getMeasuredWidth() + measuredWidth2, v06Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.O0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        dc1 dc1Var;
        this.F0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((hl.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - hl.M(48.0f);
        Bitmap bitmap = this.t0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - hl.M(48.0f);
            f = size;
        }
        float f2 = size;
        float floor = (float) Math.floor((f2 * currentActionBarHeight) / f);
        float f3 = currentActionBarHeight2;
        if (floor > f3) {
            f2 = (float) Math.floor((f * f3) / currentActionBarHeight);
            floor = f3;
        }
        int i3 = (int) f2;
        int i4 = (int) floor;
        this.M0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.N0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.H0.a;
        this.G0 = f4;
        v06 v06Var = this.P0;
        v06Var.setScaleX(f4);
        v06Var.setScaleY(this.G0);
        v06Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.H0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.H0.b, 1073741824));
        frb frbVar = this.Q0;
        if (frbVar != null) {
            frbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.H0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.H0.b, 1073741824));
            this.Q0.setScaleX(this.G0);
            this.Q0.setScaleY(this.G0);
        }
        F0();
        this.O0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.S0, i, i2);
        measureChild(this.b1, i, i2);
        ic1 ic1Var = this.P1;
        if (ic1Var != null && (dc1Var = ic1Var.e) != null) {
            dc1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.U0, i, i2);
        measureChild(this.T0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.d2), 1073741824));
        FrameLayout frameLayout = this.R0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), hl.M(12.0f) + hl.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.F0 = false;
        if (hl.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.F0 = true;
            j0();
            this.F0 = false;
        }
        if (hl.M(20.0f) < 0) {
            j0();
        }
        a34 a34Var = this.Z1;
        if (a34Var != null) {
            measureChild(a34Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.J0;
    }

    public final boolean p0() {
        if (this.B1) {
            y0(false);
            return true;
        } else if (this.a2) {
            i0(true);
            return true;
        } else if (!this.J0) {
            return false;
        } else {
            t0(null, true);
            return true;
        }
    }

    public abstract void q0(boolean z);

    public final void r0(t44 t44Var) {
        if (t44Var == null) {
            return;
        }
        this.v0.b(t44Var.getUUID(), new m06(this, t44Var, (byte) 0));
    }

    @Override
    public final void requestLayout() {
        if (this.F0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(w01 w01Var) {
        boolean z = w01Var instanceof q01;
        k08 k08Var = this.b1;
        if (!z && !(w01Var instanceof s01)) {
            k08Var.b(0.05f, 1.0f);
        } else {
            k08Var.b(0.4f, 1.75f);
        }
        k08Var.setDrawCenter(!(w01Var instanceof v01));
        u06 u06Var = this.M0;
        if (u06Var.getCurrentBrush() instanceof v01) {
            this.a1 = true;
        }
        u06Var.setBrush(w01Var);
        fkb fkbVar = this.A1;
        int i = fkbVar.a;
        fkbVar.a = fa8.e(this.F1).c();
        fkbVar.c = this.c1.get();
        u0(fkbVar, Integer.valueOf(i));
        this.N0.invalidate();
    }

    public final void s0(t44 t44Var) {
        t44 t44Var2 = this.I0;
        if (t44Var == t44Var2 && t44Var2 != null) {
            t44Var2.l(t44Var2.o0, false);
            this.I0 = null;
            if (t44Var instanceof ppb) {
                ValueAnimator valueAnimator = this.Z0;
                if (valueAnimator != null && this.X0 != 0) {
                    valueAnimator.cancel();
                }
                E0(0);
            }
        }
        this.P0.removeView(t44Var);
        if (t44Var != null) {
            UUID uuid = t44Var.getUUID();
            zcc zccVar = this.v0;
            zccVar.b.remove(uuid);
            zccVar.c.remove(uuid);
            hl.d3(new y1c(zccVar, (byte) 10));
        }
        k08 k08Var = this.b1;
        zh4 zh4Var = this.c1;
        k08Var.setValueOverride(zh4Var);
        k08Var.setShowPreview(true);
        float f = zh4Var.get();
        fkb fkbVar = this.A1;
        fkbVar.c = f;
        u0(fkbVar, null);
    }

    public void setBlurredBackgroundDrawableForTools(jl0 jl0Var) {
        jl0Var.r(hl.M(4.0f));
        this.W1 = jl0Var;
    }

    public void setDrawShadow(boolean z) {
        this.M1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.W0 == 0) {
            this.b1.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.K1 = runnable;
    }

    @Override
    public final void t() {
        vz5 vz5Var;
        if (!this.b2 && !this.a2) {
            f0(true);
            return;
        }
        boolean z = this.a2;
        if (z && (vz5Var = ((pf8) this).j2.L1) != null) {
            vz5Var.e = true;
        }
        z0(!z ? 1 : 0);
        if (z) {
            t44 t44Var = this.I0;
            if (t44Var instanceof ppb) {
                hl.F3(((ppb) t44Var).getEditText());
            }
        }
    }

    public final boolean t0(t44 t44Var, boolean z) {
        b16 b16Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = t44Var instanceof ppb;
        if (z3 && ((i2 = this.X0) != -1 ? i2 != 2 : this.W0 != 2)) {
            ValueAnimator valueAnimator = this.Z0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.B1) {
                y0(false);
            }
            E0(2);
        }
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
            qy7 qy7Var = this.k1;
            qy7Var.setAlignment(i);
            qy7Var.setTypeface(ppbVar.getTypeface().a);
            qy7Var.e(ppbVar.getType(), true);
            this.T0.invalidate();
        }
        t44 t44Var2 = this.I0;
        if (t44Var2 != null) {
            if (t44Var2 == t44Var) {
                boolean z4 = this.J0;
                if (!z4 && (t44Var2 instanceof nc1) && !t44Var.f0) {
                    g0();
                    return true;
                } else if (!z4) {
                    int[] h0 = h0(t44Var2);
                    A0(new m06(this, t44Var2, (byte) 2), this, 51, h0[0], h0[1] - hl.M(32.0f));
                    return true;
                } else {
                    if (t44Var2 instanceof ppb) {
                        hl.F3(((ppb) t44Var2).getFocusedView());
                        i0(false);
                    }
                    return true;
                }
            }
            b16Var = this;
            t44Var2.l(t44Var2.o0, false);
            t44 t44Var3 = b16Var.I0;
            if (t44Var3 instanceof ppb) {
                ((ppb) t44Var3).r();
                if (!z3) {
                    b16Var.J0 = false;
                    hl.u1(((ppb) b16Var.I0).getFocusedView());
                    b16Var.i0(false);
                }
            }
            z2 = true;
        } else {
            b16Var = this;
            z2 = false;
        }
        t44 t44Var4 = b16Var.I0;
        b16Var.I0 = t44Var;
        if ((t44Var4 instanceof ppb) && TextUtils.isEmpty(((ppb) t44Var4).getText()) && !(t44Var4 instanceof nc1)) {
            b16Var.s0(t44Var4);
        }
        t44 t44Var5 = b16Var.I0;
        zh4 zh4Var = b16Var.c1;
        fkb fkbVar = b16Var.A1;
        k08 k08Var = b16Var.b1;
        if (t44Var5 != null) {
            b6 b6Var = b16Var.O0;
            t44Var5.o0 = b6Var;
            t44Var5.l(b6Var, true);
            b16Var.P0.bringChildToFront(b16Var.I0);
            t44 t44Var6 = b16Var.I0;
            if (t44Var6 instanceof ppb) {
                ppb ppbVar2 = (ppb) t44Var6;
                ppbVar2.B0 = false;
                ppbVar2.getSwatch().c = fkbVar.c;
                b16Var.u0(ppbVar2.getSwatch(), null);
                b16Var.setTextWeightRange(ppbVar2);
                k08Var.setValueOverride(new o06(ppbVar2, (int) (b16Var.H0.a / 9.0f), (byte) 0));
                k08Var.setShowPreview(false);
                return true;
            }
            k08Var.setValueOverride(zh4Var);
            k08Var.setShowPreview(true);
            fkbVar.c = zh4Var.get();
            b16Var.u0(fkbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = b16Var.Z0;
        if (valueAnimator2 != null && b16Var.X0 != 0) {
            valueAnimator2.cancel();
        }
        if (b16Var.B1) {
            b16Var.y0(false);
        }
        b16Var.E0(0);
        k08Var.setValueOverride(zh4Var);
        k08Var.setShowPreview(true);
        fkbVar.c = zh4Var.get();
        b16Var.u0(fkbVar, null);
        return z2;
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = hl.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.P0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) tn8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(fkb fkbVar, Integer num) {
        fkb fkbVar2 = this.A1;
        if (fkbVar2 != fkbVar) {
            fkbVar2.a = fkbVar.a;
            fkbVar2.b = fkbVar.b;
            fkbVar2.c = fkbVar.c;
            int i = this.F1;
            fa8.e(i).h(fkbVar.a, true);
            fa8.e(i).j(fkbVar.c);
        }
        int i2 = fkbVar.a;
        u06 u06Var = this.M0;
        u06Var.setColor(i2);
        u06Var.setBrushSize(fkbVar.c);
        int i3 = fkbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new q34(this, num, i3, (byte) 1));
            duration.start();
        } else {
            x06 x06Var = this.S0;
            if (x06Var != null) {
                x06Var.invalidate();
            }
        }
        t44 t44Var = this.I0;
        if ((t44Var instanceof ppb) && !this.O1) {
            ((ppb) t44Var).setSwatch(new fkb(fkbVar.b, fkbVar.c, fkbVar.a));
        }
    }

    @Override
    public final void updateColors() {
        this.E1.setColor(-15132391);
    }

    @Override
    public final int[] v(t44 t44Var) {
        return h0(t44Var);
    }

    public final void v0(float f) {
        this.s0 = f;
        this.R0.setTranslationY(-f);
        this.S0.setTranslationY(f);
    }

    @Override
    public final fa8 w() {
        return fa8.e(this.F1);
    }

    public final void x0(float f, float f2, float f3, float f4, float f5) {
        View view;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        this.y0 = f;
        this.D0 = f4;
        this.E0 = f5;
        this.z0 = f2;
        this.A0 = f3;
        this.B0 = f2;
        float f13 = f3 + 0.0f;
        this.C0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.P0;
            } else if (i == 1) {
                view = this.O0;
            } else if (i == 2) {
                view = this.M0;
            } else {
                view = this.N0;
            }
            mq6 mq6Var = this.x0;
            if (mq6Var != null) {
                float f14 = mq6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = mq6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (mq6Var.e * f11)), f5 / ((int) (mq6Var.f * f12)));
                    f7 = f14 * max;
                    float C = irb.C(mq6Var.a, measuredWidth, f, max);
                    float f15 = mq6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (mq6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = mq6Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.G0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.d2) / 2.0f) + f9;
            float f17 = f * f7;
            if (Float.isNaN(f17)) {
                f17 = f6;
            }
            view.setScaleX(f17);
            view.setScaleY(f17);
            view.setTranslationX(f8);
            view.setTranslationY(f16);
            view.setRotation(f10);
            view.invalidate();
        }
        F0();
        invalidate();
    }

    public final void y0(final boolean z) {
        float f;
        boolean z2;
        if (this.B1 != z) {
            this.B1 = z;
            pta ptaVar = this.C1;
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
            this.C1 = ptaVar2;
            qta qtaVar = new qta();
            if (!z) {
                f2 = 0.0f;
            }
            qtaVar.i = f2;
            qtaVar.b(1250.0f);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            if (!this.b2 && !this.a2) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.S0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.C1.b(new et3() {
                @Override
                public final void a(pta ptaVar3, float f3, float f4) {
                    int i;
                    b16 b16Var = b16.this;
                    x06 x06Var = b16Var.S0;
                    float f5 = f3 / 1000.0f;
                    b16Var.D1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(b16Var.D1, 0.25f) * hl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(b16Var.D1, 0.25f) / 0.25f));
                    w06 w06Var = b16Var.w1;
                    float f7 = b16Var.D1;
                    boolean z3 = z;
                    w06Var.E1(z3, f7);
                    b16Var.r0.setProgress(b16Var.D1);
                    b16Var.q0.setProgress(b16Var.D1);
                    b16Var.V0.setTranslationY(hl.M(32.0f) * b16Var.D1);
                    if (zArr[0]) {
                        float f8 = b16Var.D1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = hl.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        x06Var.setTranslationY(translationY - (M * i));
                    }
                    x06Var.invalidate();
                    if (viewGroup == b16Var.k1) {
                        b16Var.T0.invalidate();
                    }
                }
            });
            this.C1.a(new j06(this, z, (byte) 1));
            this.C1.h();
            if (z) {
                w06 w06Var = this.w1;
                w06Var.setVisibility(0);
                w06Var.setSelectedColorIndex(fa8.e(this.F1).d());
            }
        }
    }

    @Override
    public final void z() {
        A0(new f06(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(int i) {
        boolean z;
        qy7 qy7Var = this.k1;
        if (i == 1) {
            a34 a34Var = this.Z1;
            if (a34Var != null && a34Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            a34 a34Var2 = this.Z1;
            if (a34Var2 != null && a34Var2.d1 != wec.t0) {
                removeView(a34Var2);
                a34Var2 = null;
                this.Z1 = null;
            }
            if (a34Var2 == null) {
                a34 a34Var3 = new a34(null, true, false, false, getContext(), false, null, null, true, this.G1, false, false);
                this.Z1 = a34Var3;
                a34Var3.V0 = true;
                a34Var3.setVisibility(8);
                if (hl.P1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new t06(this));
                addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            a34 a34Var4 = this.Z1;
            if (this.e2 <= 0) {
                if (hl.P1()) {
                    this.e2 = hl.M(150.0f);
                } else {
                    this.e2 = ef7.d1().getInt("kbd_height", hl.M(200.0f));
                }
            }
            int i2 = this.f2;
            if (i2 <= 0) {
                if (hl.P1()) {
                    i2 = hl.M(150.0f);
                    this.f2 = i2;
                } else {
                    i2 = ef7.d1().getInt("kbd_height_land3", hl.M(200.0f));
                    this.f2 = i2;
                }
            }
            Point point = hl.q;
            if (point.x <= point.y) {
                i2 = this.e2;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a34Var4.getLayoutParams();
            layoutParams.height = i2;
            a34Var4.setLayoutParams(layoutParams);
            if (!hl.E && !hl.P1()) {
                t44 t44Var = this.I0;
                if (t44Var instanceof ppb) {
                    hl.u1(((ppb) t44Var).getEditText());
                }
            }
            this.d2 = i2;
            requestLayout();
            vz5 vz5Var = ((pf8) this).j2.L1;
            if (vz5Var != null) {
                vz5Var.a();
            }
            lz1 emojiButton = qy7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(jz1.d, true);
            }
            getHeight();
            if (!z && !this.b2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                ofFloat.addUpdateListener(new g06(this, (byte) 1));
                ofFloat.addListener(new s06(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        lz1 emojiButton2 = qy7Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(jz1.e, true);
        }
        a34 a34Var5 = this.Z1;
        if (a34Var5 != null) {
            this.a2 = false;
            if (hl.D || hl.E) {
                a34Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.d2 = 0;
        }
        vz5 vz5Var2 = ((pf8) this).j2.L1;
        if (vz5Var2 != null) {
            vz5Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void x() {
    }
}
