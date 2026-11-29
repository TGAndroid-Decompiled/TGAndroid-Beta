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
public abstract class t06 extends spa implements wx7, k54, sx7, qpa, kp7 {
    public float A0;
    public final ijb A1;
    public float B0;
    public boolean B1;
    public float C0;
    public qsa C1;
    public float D0;
    public float D1;
    public float E0;
    public final Paint E1;
    public boolean F0;
    public final int F1;
    public float G0;
    public final uz5 G1;
    public kpa H0;
    public m8 H1;
    public m54 I0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout I1;
    public boolean J0;
    public Rect J1;
    public int K0;
    public Runnable K1;
    public final boolean L0;
    public final j98 L1;
    public final m06 M0;
    public boolean M1;
    public final tb N0;
    public float N1;
    public final b6 O0;
    public boolean O1;
    public final n06 P0;
    public final id1 P1;
    public iqb Q0;
    public h06 Q1;
    public final FrameLayout R0;
    public final a54 R1;
    public final p06 S0;
    public boolean S1;
    public final zd T0;
    public final mn T1;
    public final FrameLayout U0;
    public final Paint U1;
    public f7 V0;
    public final Paint V1;
    public int W0;
    public jm0 W1;
    public int X0;
    public final float[] X1;
    public float Y0;
    public final int[] Y1;
    public ValueAnimator Z0;
    public t34 Z1;
    public boolean a1;
    public boolean a2;
    public final pz7 b1;
    public boolean b2;
    public final ci4 c1;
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
    public final xx7 j1;
    public final ux7 k1;
    public final fy7 l1;
    public final ImageView m1;
    public final LinearLayout n1;
    public final TextView o1;
    public final TextView p1;
    public final kx7 q0;
    public final TextView q1;
    public final px7 r0;
    public final Paint r1;
    public float s0;
    public final Paint s1;
    public final Bitmap t0;
    public float t1;
    public final Bitmap u0;
    public boolean u1;
    public final dcc v0;
    public qsa v1;
    public final bq3 w0;
    public final o06 w1;
    public final dq6 x0;
    public final Paint x1;
    public float y0;
    public final Paint y1;
    public float z0;
    public final Paint z1;

    public t06(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, dq6 dq6Var, hc8 hc8Var, final wqb wqbVar) {
        super(context, activity);
        id1 id1Var;
        boolean z;
        int i3;
        rw3[] rw3VarArr;
        md1 md1Var;
        boolean z2 = false;
        this.W0 = 0;
        this.X0 = -1;
        final re8 re8Var = (re8) this;
        this.c1 = new ci4(re8Var, (byte) 10);
        this.r1 = new Paint(1);
        this.s1 = new Paint(1);
        this.x1 = new Paint(1);
        this.y1 = new Paint(1);
        this.z1 = new Paint(1);
        ijb ijbVar = new ijb(1.0f, 0.016773745f, -1);
        this.A1 = ijbVar;
        this.E1 = new Paint(1);
        a54 a54Var = new a54(re8Var, (byte) 13);
        this.R1 = a54Var;
        this.S1 = false;
        this.T1 = new mn(350L, (View) this, r53.h);
        this.U1 = new Paint(1);
        Paint paint = new Paint(1);
        this.V1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.X1 = new float[2];
        this.Y1 = new int[2];
        new e14(re8Var, (byte) 18);
        setDelegate(this);
        this.F1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.x(i) && xo3.h()) {
            id1Var = new id1(captionsVideoFile, a54Var);
        } else {
            id1Var = null;
        }
        this.P1 = id1Var;
        if (id1Var != null) {
            id1Var.d = new na5(re8Var, (byte) 25);
        }
        this.G1 = new wqb() {
            @Override
            public final boolean a() {
                return brb.I.o();
            }

            @Override
            public final void b(float f, float f2, int i4, int i5) {
                brb.q(f, f2, i4, i5);
            }

            @Override
            public final ColorFilter c() {
                return brb.v3;
            }

            @Override
            public final Paint d(String str) {
                return brb.T0(str);
            }

            @Override
            public final boolean e() {
                return rha.D0;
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
                if (i4 == brb.G8) {
                    return -14145495;
                }
                if (i4 != brb.E8) {
                    if (i4 == brb.h5) {
                        return -14737633;
                    }
                    if (i4 == brb.j5) {
                        return -592138;
                    }
                    if (i4 == brb.r5) {
                        return -8553091;
                    }
                    if (i4 != brb.zf) {
                        if (i4 == brb.Cf) {
                            return -1610612736;
                        }
                        if (i4 == brb.Ff || i4 == brb.Jf || i4 == brb.Ef) {
                            return -9539985;
                        }
                        if (i4 != brb.G6) {
                            int i5 = brb.Di;
                            if (i4 == i5) {
                                return -11754001;
                            }
                            if (i4 == brb.i6) {
                                return 536870911;
                            }
                            if (i4 != brb.wi && i4 != brb.vi && i4 != brb.xi) {
                                if (i4 == brb.yi) {
                                    return 352321535;
                                }
                                if (i4 != brb.Bf && i4 != i5) {
                                    if (i4 == brb.Af) {
                                        return 780633991;
                                    }
                                    if (i4 == brb.a7) {
                                        return -15921907;
                                    }
                                    if (i4 == brb.m7) {
                                        return -12500671;
                                    }
                                    if (i4 == brb.l7) {
                                        return -13133079;
                                    }
                                    if (i4 == brb.n7) {
                                        return -1;
                                    }
                                    if (i4 == brb.d6) {
                                        return -15198183;
                                    }
                                    if (i4 == brb.d7) {
                                        return -16777216;
                                    }
                                    wqb wqbVar2 = wqb.this;
                                    if (wqbVar2 != null) {
                                        return wqbVar2.h(i4);
                                    }
                                    return brb.w0(null, i4, false);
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
        this.x0 = dq6Var;
        this.L0 = context instanceof BubbleActivity;
        j98 e = j98.e(i);
        this.L1 = e;
        e.i(0, true);
        ijbVar.a = e.c();
        ijbVar.c = e.i;
        bq3 bq3Var = new bq3("Paint", true);
        this.w0 = bq3Var;
        this.t0 = bitmap;
        this.u0 = bitmap2;
        this.e1 = i2;
        dcc dccVar = new dcc();
        this.v0 = dccVar;
        byte b = 2;
        dccVar.a = new ux4(re8Var, (byte) 19);
        m06 m06Var = new m06(re8Var, context, new wz7(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.M0 = m06Var;
        m06Var.setDelegate(new do4(re8Var, hc8Var, false, (byte) 6));
        m06Var.setUndoStore(dccVar);
        m06Var.setQueue(bq3Var);
        m06Var.setVisibility(4);
        addView(m06Var, dve.e(-1, -1, 51));
        tb tbVar = new tb((byte) 19, context, re8Var);
        this.N0 = tbVar;
        tbVar.setVisibility(4);
        addView(tbVar, dve.e(-1, -1, 51));
        byte b2 = 11;
        n06 n06Var = new n06(re8Var, context, new dj4(re8Var, (byte) 11));
        this.P0 = n06Var;
        addView(n06Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            md1 md1Var2 = null;
            while (i4 < size) {
                ohc ohcVar = (ohc) arrayList.get(i4);
                byte b3 = ohcVar.a;
                if (b3 == 0) {
                    ?? e0 = e0(ohcVar.C, ohcVar.B, z2);
                    if ((ohcVar.b & 2) != 0) {
                        e0.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                    layoutParams.width = ohcVar.q;
                    layoutParams.height = ohcVar.r;
                    i3 = size;
                    md1Var = e0;
                } else {
                    i3 = size;
                    if (b3 == b2) {
                        if (md1Var2 != null) {
                            md1Var2.u(ohcVar.V, ohcVar.W, ohcVar.j, ohcVar.X);
                            i4++;
                            size = i3;
                            z2 = false;
                            b2 = 11;
                            b = 2;
                        } else {
                            md1 c0 = c0();
                            c0.setType(ohcVar.b);
                            c0.setTypeface(ohcVar.n);
                            c0.setBaseFontSize(ohcVar.m);
                            w0(c0, ohcVar.p);
                            ijb swatch = c0.getSwatch();
                            swatch.a = ohcVar.l;
                            c0.setSwatch(swatch);
                            c0.u(ohcVar.V, ohcVar.W, ohcVar.j, ohcVar.X);
                            md1Var2 = c0;
                            md1Var = c0;
                        }
                    } else if (b3 == 1) {
                        ?? f0 = f0(z2);
                        f0.setType(ohcVar.b);
                        f0.setTypeface(ohcVar.n);
                        f0.setBaseFontSize(ohcVar.m);
                        SpannableString spannableString = new SpannableString(ohcVar.j);
                        ArrayList arrayList2 = ohcVar.k;
                        int size2 = arrayList2.size();
                        ArrayList arrayList3 = arrayList2;
                        for (int i5 = z2; i5 < size2; i5++) {
                            nhc nhcVar = (nhc) arrayList3.get(i5);
                            ArrayList arrayList4 = arrayList3;
                            hn hnVar = new hn(nhcVar.document_id, f0.getFontMetricsInt());
                            int i6 = nhcVar.offset;
                            spannableString.setSpan(hnVar, i6, nhcVar.length + i6, 33);
                            size2 = size2;
                            arrayList3 = arrayList4;
                        }
                        CharSequence m = uw3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (rw3VarArr = (rw3[]) ((Spanned) m).getSpans(0, m.length(), rw3.class)) != null) {
                            for (rw3 rw3Var : rw3VarArr) {
                                rw3Var.b = 0.85f;
                            }
                        }
                        f0.setText(m);
                        w0(f0, ohcVar.p);
                        ijb swatch2 = f0.getSwatch();
                        swatch2.a = ohcVar.l;
                        f0.setSwatch(swatch2);
                        md1Var = f0;
                    } else {
                        byte b4 = b;
                        if (b3 == b4) {
                            ?? d0 = d0(ohcVar.j, false);
                            d0.D0 = false;
                            if ((ohcVar.b & b4) != 0) {
                                d0.r(false);
                            }
                            if ((ohcVar.b & 16) != 0) {
                                d0.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = d0.getLayoutParams();
                            layoutParams2.width = ohcVar.q;
                            layoutParams2.height = ohcVar.r;
                            md1Var = d0;
                        } else {
                            i4++;
                            size = i3;
                            z2 = false;
                            b2 = 11;
                            b = 2;
                        }
                    }
                }
                md1Var.setX((ohcVar.c * this.H0.a) - (((1.0f - ohcVar.v) * ohcVar.q) / 2.0f));
                md1Var.setY((ohcVar.d * this.H0.b) - (((1.0f - ohcVar.v) * ohcVar.r) / 2.0f));
                md1Var.setPosition(new PointF((ohcVar.q / 2.0f) + md1Var.getX(), (ohcVar.r / 2.0f) + md1Var.getY()));
                md1Var.setScale(ohcVar.v);
                md1Var.setRotation((float) (((-ohcVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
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
        frameLayout.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, dve.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.m1 = imageView;
        imageView.setImageResource(2131232548);
        imageView.setPadding(hm.L(3.0f), hm.L(3.0f), hm.L(3.0f), hm.L(3.0f));
        imageView.setBackground(brb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                re8 re8Var2 = re8Var;
                switch (b5) {
                    case 0:
                        m06 m06Var2 = re8Var2.M0;
                        if (m06Var2 != null && (m06Var2.getCurrentBrush() instanceof u11)) {
                            m06Var2.b();
                            re8Var2.j1.setSelectedIndex(1);
                            re8Var2.s((v11) v11.a.get(0));
                            return;
                        }
                        re8Var2.v0.c();
                        return;
                    case 1:
                        m06 m06Var3 = re8Var2.M0;
                        dcc dccVar2 = re8Var2.v0;
                        if (dccVar2.a()) {
                            if (m06Var3 != null && (m06Var3.getCurrentBrush() instanceof u11)) {
                                m06Var3.b();
                                re8Var2.j1.setSelectedIndex(1);
                                re8Var2.s((v11) v11.a.get(0));
                            }
                            m06Var3.a();
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            re8Var2.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        m54 m54Var = re8Var2.I0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (re8Var2.a2) {
                            re8Var2.i0(false);
                        }
                        re8Var2.s0(re8Var2.I0);
                        re8Var2.t0(null, true);
                        return;
                    default:
                        re8Var2.t0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, dve.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(brb.f0(822083583, 7, -1));
        linearLayout.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131746962, null));
        linearLayout.addView(te4.k(context, 2131232549), dve.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, dve.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new x10((byte) 8));
        frameLayout.addView(linearLayout, dve.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.o1 = textView2;
        textView2.setBackground(brb.f0(822083583, 7, -1));
        textView2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        textView2.setText(nd6.M0(2131746974, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(hm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                re8 re8Var2 = re8Var;
                switch (b5) {
                    case 0:
                        m06 m06Var2 = re8Var2.M0;
                        if (m06Var2 != null && (m06Var2.getCurrentBrush() instanceof u11)) {
                            m06Var2.b();
                            re8Var2.j1.setSelectedIndex(1);
                            re8Var2.s((v11) v11.a.get(0));
                            return;
                        }
                        re8Var2.v0.c();
                        return;
                    case 1:
                        m06 m06Var3 = re8Var2.M0;
                        dcc dccVar2 = re8Var2.v0;
                        if (dccVar2.a()) {
                            if (m06Var3 != null && (m06Var3.getCurrentBrush() instanceof u11)) {
                                m06Var3.b();
                                re8Var2.j1.setSelectedIndex(1);
                                re8Var2.s((v11) v11.a.get(0));
                            }
                            m06Var3.a();
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            re8Var2.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        m54 m54Var = re8Var2.I0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (re8Var2.a2) {
                            re8Var2.i0(false);
                        }
                        re8Var2.s0(re8Var2.I0);
                        re8Var2.t0(null, true);
                        return;
                    default:
                        re8Var2.t0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = um8.l(frameLayout, textView2, dve.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.p1 = l;
        l.setBackground(brb.f0(822083583, 7, -1));
        l.setText(nd6.M0(2131752034, null));
        l.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(hm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                re8 re8Var2 = re8Var;
                switch (b5) {
                    case 0:
                        m06 m06Var2 = re8Var2.M0;
                        if (m06Var2 != null && (m06Var2.getCurrentBrush() instanceof u11)) {
                            m06Var2.b();
                            re8Var2.j1.setSelectedIndex(1);
                            re8Var2.s((v11) v11.a.get(0));
                            return;
                        }
                        re8Var2.v0.c();
                        return;
                    case 1:
                        m06 m06Var3 = re8Var2.M0;
                        dcc dccVar2 = re8Var2.v0;
                        if (dccVar2.a()) {
                            if (m06Var3 != null && (m06Var3.getCurrentBrush() instanceof u11)) {
                                m06Var3.b();
                                re8Var2.j1.setSelectedIndex(1);
                                re8Var2.s((v11) v11.a.get(0));
                            }
                            m06Var3.a();
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            re8Var2.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        m54 m54Var = re8Var2.I0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (re8Var2.a2) {
                            re8Var2.i0(false);
                        }
                        re8Var2.s0(re8Var2.I0);
                        re8Var2.t0(null, true);
                        return;
                    default:
                        re8Var2.t0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = um8.l(frameLayout, l, dve.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.q1 = l2;
        l2.setBackground(brb.f0(822083583, 7, -1));
        l2.setText(nd6.M0(2131751287, null));
        l2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(hm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                re8 re8Var2 = re8Var;
                switch (b5) {
                    case 0:
                        m06 m06Var2 = re8Var2.M0;
                        if (m06Var2 != null && (m06Var2.getCurrentBrush() instanceof u11)) {
                            m06Var2.b();
                            re8Var2.j1.setSelectedIndex(1);
                            re8Var2.s((v11) v11.a.get(0));
                            return;
                        }
                        re8Var2.v0.c();
                        return;
                    case 1:
                        m06 m06Var3 = re8Var2.M0;
                        dcc dccVar2 = re8Var2.v0;
                        if (dccVar2.a()) {
                            if (m06Var3 != null && (m06Var3.getCurrentBrush() instanceof u11)) {
                                m06Var3.b();
                                re8Var2.j1.setSelectedIndex(1);
                                re8Var2.s((v11) v11.a.get(0));
                            }
                            m06Var3.a();
                            dccVar2.c.clear();
                            dccVar2.b.clear();
                            hm.c3(new l0c(dccVar2, (byte) 10));
                            re8Var2.P0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        m54 m54Var = re8Var2.I0;
                        if (m54Var instanceof tob) {
                            hm.t1(((tob) m54Var).getFocusedView());
                        }
                        if (re8Var2.a2) {
                            re8Var2.i0(false);
                        }
                        re8Var2.s0(re8Var2.I0);
                        re8Var2.t0(null, true);
                        return;
                    default:
                        re8Var2.t0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, dve.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        p06 p06Var = new p06(re8Var, context);
        this.S0 = p06Var;
        p06Var.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), 0);
        p06Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(p06Var, dve.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        xx7 xx7Var = new xx7(context, z);
        this.j1 = xx7Var;
        xx7Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        xx7Var.setDelegate(this);
        xx7Var.setSelectedIndex(1);
        p06Var.addView(xx7Var, dve.c(48.0f, -1));
        ux7 ux7Var = new ux7(context);
        this.k1 = ux7Var;
        ux7Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        ux7Var.setVisibility(8);
        ux7Var.setDelegate(this);
        ux7Var.setAlignment(j98.e(i).g);
        p06Var.addView(ux7Var, dve.c(48.0f, -1));
        zd zdVar = new zd(re8Var, context);
        this.T0 = zdVar;
        addView(zdVar, dve.c(-1.0f, -1));
        fy7 fy7Var = new fy7(context);
        this.l1 = fy7Var;
        fy7Var.setVisibility(8);
        fy7Var.setOnItemClickListener(new mh4(re8Var, (byte) 8));
        ux7Var.setTypefaceListView(fy7Var);
        zdVar.addView(fy7Var, dve.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.r1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.r1.setColor(1728053247);
        this.r1.setStrokeWidth(Math.max(2, hm.L(1.0f)));
        this.s1.setColor(brb.v0(brb.G8, this.G1));
        o06 o06Var = new o06(re8Var, context);
        this.w1 = o06Var;
        o06Var.setVisibility(8);
        o06Var.setColorPalette(j98.e(i));
        o06Var.setColorListener(new wz5(re8Var, (byte) 0));
        p06Var.addView(o06Var, dve.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        kx7 kx7Var = new kx7(context);
        this.q0 = kx7Var;
        kx7Var.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        kx7Var.setBackground(brb.f0(1090519039, 1, -1));
        p06Var.addView(kx7Var, dve.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        px7 px7Var = new px7(context);
        this.r0 = px7Var;
        px7Var.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        px7Var.setBackground(brb.f0(1090519039, 1, -1));
        px7Var.setOnClickListener(new ey4(re8Var, context, bitmap2, (byte) 5));
        p06Var.addView(px7Var, dve.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        pz7 pz7Var = new pz7(context);
        this.b1 = pz7Var;
        pz7Var.setColorSwatch(this.A1);
        pz7Var.setRenderView(this.M0);
        pz7Var.setValueOverride(this.c1);
        this.A1.c = this.c1.get();
        pz7Var.setOnUpdate(new om3(re8Var, i, (byte) 17));
        addView(pz7Var, dve.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.U0 = frameLayout2;
        addView(frameLayout2, dve.c(-1.0f, -1));
        this.z1.setStyle(style);
        this.z1.setStrokeWidth(hm.L(2.0f));
        u0(this.A1, null);
        s((v11) v11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = hm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), hm.L(100.0f), (int) (point.y * 0.65d))));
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

    private kpa getPaintingSize() {
        int i;
        kpa kpaVar = this.H0;
        if (kpaVar != null) {
            return kpaVar;
        }
        Bitmap bitmap = this.t0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = rha.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        kpa kpaVar2 = new kpa(width, height);
        float f = i;
        kpaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        kpaVar2.b = floor;
        if (floor > f) {
            kpaVar2.b = f;
            kpaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.H0 = kpaVar2;
        return kpaVar2;
    }

    public void setNewColor(int i) {
        ijb ijbVar = this.A1;
        int i2 = ijbVar.a;
        ijbVar.a = i;
        u0(ijbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.K0 = i;
        m54 m54Var = this.I0;
        if (m54Var instanceof tob) {
            ((tob) m54Var).setType(i);
        }
        j98 e = j98.e(this.F1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.k1.setOutlineType(i);
    }

    public void setTextWeightRange(m54 m54Var) {
        boolean z = m54Var instanceof md1;
        pz7 pz7Var = this.b1;
        if (z) {
            pz7Var.b(0.3f, 1.1f);
        } else {
            pz7Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.V0 = f7Var;
        f7Var.setClipToPadding(false);
        this.V0.setOrientation(0);
        this.S0.addView(this.V0, dve.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.g1 = textView;
        textView.setText(nd6.M0(2131746972, null).toUpperCase());
        TextView textView2 = this.g1;
        int i = brb.i6;
        uz5 uz5Var = this.G1;
        asb.R(textView2, brb.f0(brb.v0(i, uz5Var), 7, -1), null, asb.M(i), uz5Var);
        this.g1.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        this.g1.setTextColor(-1);
        this.g1.setTextSize(1, 14.0f);
        this.g1.setGravity(1);
        this.g1.setTypeface(hm.o());
        this.g1.setSingleLine();
        this.g1.setOnClickListener(new tz5(this, (byte) 0));
        this.V0.addView(this.g1, dve.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(nd6.M0(2131746971, null).toUpperCase());
        asb.R(this.h1, brb.f0(brb.v0(i, uz5Var), 7, -1), null, asb.M(i), uz5Var);
        this.h1.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        this.h1.setOnClickListener(new tz5(this, (byte) 1));
        this.h1.setTextColor(-1);
        this.h1.setTextSize(1, 14.0f);
        this.h1.setGravity(1);
        this.h1.setTypeface(hm.o());
        this.h1.setAlpha(0.6f);
        this.h1.setSingleLine();
        this.V0.addView(this.h1, dve.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.i1 = textView4;
        textView4.setText(nd6.M0(2131746970, null).toUpperCase());
        asb.R(this.i1, brb.f0(brb.v0(i, uz5Var), 7, -1), null, asb.M(i), uz5Var);
        this.i1.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        this.i1.setTextColor(-1);
        this.i1.setTextSize(1, 14.0f);
        this.i1.setGravity(1);
        this.i1.setTypeface(hm.o());
        this.i1.setAlpha(0.6f);
        this.i1.setSingleLine();
        this.i1.setOnClickListener(new tz5(this, (byte) 4));
        this.V0.addView(this.i1, dve.l(1.0f, 0, -2));
    }

    public static void w0(tob tobVar, int i) {
        int i2;
        tobVar.setAlign(i);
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
        tobVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = nd6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        tobVar.getEditText().setTextAlignment(i3);
    }

    @Override
    public final void A(m54 m54Var) {
        int[] h0 = h0(m54Var);
        A0(new e06(this, m54Var, (byte) 2), this, 51, h0[0], h0[1] - hm.L(32.0f));
    }

    public final void A0(Runnable runnable, t06 t06Var, int i, int i2, int i3) {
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
            this.I1.setDispatchKeyEventListener(new a06(this));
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
        this.I1.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
        this.H1.setFocusable(true);
        this.H1.showAtLocation(t06Var, i, i2 - (this.I1.getMeasuredWidth() / 2), i3 - this.I1.getMeasuredHeight());
        m8.i(this.I1);
    }

    public final void B0(boolean z) {
        float f;
        if (this.u1 != z) {
            this.u1 = z;
            qsa qsaVar = this.v1;
            if (qsaVar != null) {
                qsaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            qsa qsaVar2 = new qsa(new bm4(f));
            this.v1 = qsaVar2;
            rsa rsaVar = new rsa();
            if (!z) {
                f2 = 0.0f;
            }
            rsaVar.i = f2;
            rsaVar.b(1250.0f);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            if (z) {
                fy7 fy7Var = this.l1;
                fy7Var.setAlpha(0.0f);
                fy7Var.setVisibility(0);
            }
            this.v1.b(new h20(this, (byte) 6));
            this.v1.a(new b06(this, z, (byte) 0));
            this.v1.h();
        }
    }

    public final void C0() {
        id1 id1Var = this.P1;
        if (id1Var != null) {
            id1Var.b.c();
            je4 je4Var = id1Var.c;
            if (je4Var != null) {
                je4Var.f = null;
                v31 v31Var = (v31) je4Var.g;
                if (v31Var != null) {
                    v31Var.b();
                    je4Var.g = null;
                }
                id1Var.c = null;
            }
        }
        this.M0.h();
        this.P0.setVisibility(8);
        this.O0.setVisibility(8);
        this.w0.postRunnable(new qn3((byte) 20));
    }

    @Override
    public final void D() {
        B0(true);
    }

    public final PointF D0(m54 m54Var) {
        float f = 200.0f;
        dq6 dq6Var = this.x0;
        if (dq6Var != null) {
            f = 200.0f / dq6Var.c;
        }
        if (m54Var != null) {
            PointF position = m54Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (dq6Var != null) {
            f2 = 100.0f / dq6Var.c;
        }
        PointF b0 = b0();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                n06 n06Var = this.P0;
                if (i >= n06Var.getChildCount()) {
                    break;
                }
                View childAt = n06Var.getChildAt(i);
                if (childAt instanceof m54) {
                    PointF position2 = ((m54) childAt).getPosition();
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
            j98 e = j98.e(i3);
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
            int c = j98.e(i3).c();
            ijb ijbVar = this.A1;
            ijbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.O1 = z2;
            u0(ijbVar, null);
            this.O1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.Z0 = duration;
            duration.setInterpolator(r53.f);
            this.Z0.addUpdateListener(new nl(this, viewGroup, viewGroup2, (byte) 2));
            this.Z0.addListener(new er1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.Z0.start();
        }
    }

    public final void F0() {
        int i = 0;
        while (true) {
            n06 n06Var = this.P0;
            if (i < n06Var.getChildCount()) {
                View childAt = n06Var.getChildAt(i);
                if (childAt != this.I0) {
                    if (childAt instanceof m54) {
                        m54 m54Var = (m54) childAt;
                        if (!m54Var.n0 && m54Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((m54) childAt).m();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > hm.L(50.0f) && this.b2 && !hm.E && !hm.O1()) {
            if (z) {
                this.f2 = i;
                ye7.e1().edit().putInt("kbd_height_land3", this.f2).commit();
            } else {
                this.e2 = i;
                ye7.e1().edit().putInt("kbd_height", this.e2).commit();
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
            int i4 = hm.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                requestLayout();
                nz5 nz5Var = ((re8) this).j2.L1;
                if (nz5Var != null) {
                    nz5Var.a();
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
        m54 m54Var = this.I0;
        if (m54Var instanceof tob) {
            if (((tob) m54Var).getEditText().isFocused() && i > 0) {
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
            nz5 nz5Var2 = ((re8) this).j2.L1;
            if (nz5Var2 != null) {
                nz5Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new e06(this, (m54) view, (byte) 1)).start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G8));
        hashSet.add(Integer.valueOf(brb.h5));
        hashSet.add(Integer.valueOf(brb.j5));
        hashSet.add(Integer.valueOf(brb.r5));
        hashSet.add(Integer.valueOf(brb.zf));
        hashSet.add(Integer.valueOf(brb.Cf));
        hashSet.add(Integer.valueOf(brb.Ff));
        hashSet.add(Integer.valueOf(brb.Jf));
        hashSet.add(Integer.valueOf(brb.Ef));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Di));
        hashSet.add(Integer.valueOf(brb.wi));
        hashSet.add(Integer.valueOf(brb.vi));
        hashSet.add(Integer.valueOf(brb.xi));
        hashSet.add(Integer.valueOf(brb.yi));
        hashSet.add(Integer.valueOf(brb.Bf));
        hashSet.add(Integer.valueOf(brb.Af));
        hashSet.add(Integer.valueOf(brb.a7));
        hashSet.add(Integer.valueOf(brb.m7));
        hashSet.add(Integer.valueOf(brb.l7));
        hashSet.add(Integer.valueOf(brb.n7));
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.d7));
    }

    @Override
    public final void b() {
        setTextType((this.K0 + 1) % 4);
    }

    public final PointF b0() {
        dq6 dq6Var;
        kpa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.x0 != null) {
            double radians = (float) Math.toRadians(-(dq6Var.k + dq6Var.d));
            float cos = (float) ((Math.cos(radians) * dq6Var.a) - (Math.sin(radians) * dq6Var.b));
            float d = (float) um8.d(radians, dq6Var.b, Math.sin(radians) * dq6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    @Override
    public final void c(int i) {
        m54 m54Var = this.I0;
        if (m54Var instanceof tob) {
            w0((tob) m54Var, i);
            j98 e = j98.e(this.F1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final md1 c0() {
        ((re8) this).j2.h0.isFocusable();
        kpa paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        md1 md1Var = new md1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new ijb(1.0f, this.A1.c, -1));
        float f = paintingSize.a / 9.0f;
        xz5 xz5Var = new xz5(this, (byte) 2);
        md1Var.y0 = (int) (0.5f * f);
        md1Var.z0 = (int) (f * 2.0f);
        md1Var.A0 = xz5Var;
        md1Var.B0 = true;
        md1Var.setStickyX(2);
        md1Var.setDelegate(this);
        md1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        md1Var.setTypeface(j98.e(this.F1).j);
        md1Var.setType(3);
        id1 id1Var = this.P1;
        if (id1Var != null) {
            id1Var.b(md1Var);
        } else {
            final a54 a54Var = this.R1;
            Objects.requireNonNull(a54Var);
            md1Var.setPositionProvider(new ux4(a54Var, (byte) 21));
            md1Var.setOnEditing(new rfc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            a54Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            a54Var.K(((Long) obj).longValue());
                            return;
                    }
                }
            });
            md1Var.setOnSeek(new rfc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            a54Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            a54Var.K(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.P0.addView(md1Var, dve.c(-2.0f, -2));
        w0(md1Var, 1);
        dq6 dq6Var = this.x0;
        if (dq6Var != null) {
            md1Var.j(1.0f / dq6Var.c);
            md1Var.f(-(dq6Var.k + dq6Var.d));
        }
        return md1Var;
    }

    public final ec8 d0(String str, boolean z) {
        float f;
        kpa kpaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            fd4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        n06 n06Var = this.P0;
        if (i > 0) {
            float floor = (float) Math.floor(n06Var.getMeasuredWidth() * 0.5d);
            kpaVar = new kpa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(n06Var.getMeasuredHeight() * 0.5d);
            kpaVar = new kpa(f * floor2, floor2);
        }
        kpa kpaVar2 = kpaVar;
        Pair N0 = hm.N0(str);
        if ((((Integer) N0.first).intValue() / 90) % 2 == 1) {
            float f2 = kpaVar2.a;
            kpaVar2.a = kpaVar2.b;
            kpaVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) N0.first).intValue();
        ((Integer) N0.second).getClass();
        ec8 ec8Var = new ec8(context, b0, kpaVar2, str, intValue);
        ec8Var.setDelegate(this);
        n06Var.addView(ec8Var);
        if (z) {
            r0(ec8Var);
            t0(ec8Var, true);
        }
        return ec8Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n06 n06Var;
        tob tobVar;
        String str;
        if (i == op7.F5 && (n06Var = this.P0) != null) {
            for (int i3 = 0; i3 < n06Var.getChildCount(); i3++) {
                View childAt = n06Var.getChildAt(i3);
                if ((childAt instanceof tob) && (str = (tobVar = (tob) childAt).C0) != null) {
                    tobVar.setTypeface(str);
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
        dq6 dq6Var;
        b6 b6Var;
        int i = 0;
        n06 n06Var = this.P0;
        if (view == n06Var) {
            float d = this.T1.d(this.M1);
            if (d > 0.0f) {
                int p1 = brb.p1(d, 1090519039);
                Paint paint = this.U1;
                paint.setShadowLayer(hm.L(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(n06Var.getX(), n06Var.getY());
                canvas.scale(n06Var.getScaleX(), n06Var.getScaleY(), n06Var.getWidth() / 2.0f, n06Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, n06Var.getWidth(), n06Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, n06Var.getWidth(), n06Var.getHeight(), this.V1);
                canvas.restore();
            }
        }
        if ((view == this.M0 || view == this.N0 || ((view == n06Var && n06Var.getClipChildren()) || (view == (b6Var = this.O0) && b6Var.getClipChildren()))) && (dq6Var = this.x0) != null) {
            canvas.save();
            if (!this.L0) {
                i = hm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = dq6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * dq6Var.e)) / dq6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * dq6Var.f)) / dq6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.B0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.d2) - currentActionBarHeight) - hm.L(48.0f))) - scaleY) / 2.0f) + hm.L(8.0f) + i + this.C0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final defpackage.j06 e0(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t06.e0(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):j06");
    }

    public final tob f0(boolean z) {
        ((re8) this).j2.h0.isFocusable();
        kpa paintingSize = getPaintingSize();
        PointF D0 = D0(null);
        tob tobVar = new tob(getContext(), D0, (int) (paintingSize.a / 9.0f), "", this.A1, this.K0);
        float f = paintingSize.a / 9.0f;
        xz5 xz5Var = new xz5(this, (byte) 3);
        tobVar.y0 = (int) (0.5f * f);
        tobVar.z0 = (int) (f * 2.0f);
        tobVar.A0 = xz5Var;
        float f2 = D0.x;
        n06 n06Var = this.P0;
        if (f2 == n06Var.getMeasuredWidth() / 2.0f) {
            tobVar.setStickyX(2);
        }
        if (D0.y == n06Var.getMeasuredHeight() / 2.0f) {
            tobVar.setStickyY(2);
        }
        tobVar.setDelegate(this);
        tobVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.F1;
        tobVar.setTypeface(j98.e(i).j);
        tobVar.setType(j98.e(i).h);
        n06Var.addView(tobVar, dve.c(-2.0f, -2));
        dq6 dq6Var = this.x0;
        if (dq6Var != null) {
            tobVar.j(1.0f / dq6Var.c);
            tobVar.f(-(dq6Var.k + dq6Var.d));
        }
        if (z) {
            r0(tobVar);
            tobVar.q();
            t0(tobVar, false);
            tobVar.getFocusedView().requestFocus();
            hm.E3(tobVar.getFocusedView());
            this.J0 = true;
            int i2 = j98.e(i).g;
            ux7 ux7Var = this.k1;
            ux7Var.d(i2, true);
            ux7Var.setOutlineType(j98.e(i).h);
        }
        return tobVar;
    }

    public final void g0() {
        m54 m54Var = this.I0;
        if ((m54Var instanceof tob) && !this.J0) {
            tob tobVar = (tob) m54Var;
            if (tobVar instanceof md1) {
                md1 md1Var = (md1) tobVar;
                md1Var.z();
                if (md1Var.E0 == null) {
                    return;
                }
            }
            this.J0 = true;
            tobVar.q();
            View focusedView = tobVar.getFocusedView();
            focusedView.requestFocus();
            hm.E3(focusedView);
        }
    }

    public int getAdditionalBottom() {
        return hm.L(24.0f);
    }

    public int getAdditionalTop() {
        return hm.L(48.0f);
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
        dq6 dq6Var = this.x0;
        if (dq6Var != null) {
            return dq6Var.d + dq6Var.k;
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
        hn[] hnVarArr;
        n06 n06Var = this.P0;
        int childCount = n06Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = n06Var.getChildAt(i);
            if (childAt instanceof s6b) {
                TLRPC.Document sticker = ((s6b) childAt).getSticker();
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
            } else if (childAt instanceof tob) {
                CharSequence text = ((tob) childAt).getText();
                if ((text instanceof Spanned) && (hnVarArr = (hn[]) ((Spanned) text).getSpans(0, text.length(), hn.class)) != null) {
                    for (hn hnVar : hnVarArr) {
                        if (hnVar != null) {
                            TLRPC.Document document = hnVar.document;
                            if (document == null) {
                                document = wm.e(this.F1, hnVar.getDocumentId());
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

    public hd9 getRenderView() {
        return this.M0;
    }

    public float getSelectedEntityBottom() {
        m54 m54Var = this.I0;
        n06 n06Var = this.P0;
        if (m54Var == null) {
            return getY() + n06Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        m54Var.getLocationInWindow(iArr);
        return (n06Var.getScaleY() * this.I0.getHeight()) + iArr[1];
    }

    public iqb getThanosEffect() {
        if (!iqb.c()) {
            return null;
        }
        if (this.Q0 == null) {
            iqb iqbVar = new iqb(getContext(), new xz5(this, (byte) 0));
            this.Q0 = iqbVar;
            addView(iqbVar);
        }
        return this.Q0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.I0 != null) {
            t0(null, true);
        }
        float x = motionEvent.getX();
        m06 m06Var = this.M0;
        float translationX = ((x - m06Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / m06Var.getScaleX();
        float y = ((((motionEvent.getY() - m06Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + hm.L(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / m06Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-m06Var.getRotation());
        double d2 = y;
        float measuredWidth = (m06Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (m06Var.getMeasuredHeight() / 2.0f) + ((float) um8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        m06Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final int[] h0(m54 m54Var) {
        float[] fArr = this.X1;
        fArr[0] = m54Var.getWidth() / 2.0f;
        fArr[1] = m54Var.getHeight() / 2.0f;
        m54Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + m54Var.getLeft();
        fArr[1] = fArr[1] + m54Var.getTop();
        ViewParent parent = m54Var.getParent();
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
        Point point = hm.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.P0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) um8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final boolean i(m54 m54Var) {
        return t0(m54Var, true);
    }

    public final void i0(boolean z) {
        if (this.a2) {
            z0(0);
        }
        if (z) {
            t34 t34Var = this.Z1;
            if (t34Var != null && t34Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new yz5(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new k06(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
                return;
            }
            j0();
        }
    }

    public final void j0() {
        t34 t34Var;
        nz5 nz5Var;
        if (this.d2 > 0 && (nz5Var = ((re8) this).j2.L1) != null) {
            nz5Var.a();
        }
        if (!this.a2 && (t34Var = this.Z1) != null && t34Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        this.d2 = 0;
    }

    public final void k0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.u0;
        k33 k33Var = null;
        try {
            try {
                m94 m94Var = new m94(getContext());
                m94Var.g(1);
                m94Var.f(1);
                m94Var.b = false;
                n94 a = m94Var.a();
                if (!a.c.k()) {
                    if (f21.a) {
                        fd4.d("face detection is not operational");
                    }
                } else {
                    wn3 wn3Var = new wn3((byte) 4);
                    rd0 rd0Var = (rd0) wn3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    wn3Var.d = bitmap;
                    rd0Var.a = width;
                    rd0Var.b = height;
                    rd0Var.c = getFrameRotation();
                    if (((ByteBuffer) wn3Var.c) == null && ((Bitmap) wn3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(wn3Var);
                        ArrayList arrayList = new ArrayList();
                        kpa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            l94 l94Var = (l94) h.get(h.keyAt(i));
                            int i2 = this.e1;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            za8 za8Var = new za8(l94Var, bitmap, paintingSize, z);
                            if (za8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(za8Var);
                            }
                        }
                        this.d1 = arrayList;
                    } catch (Throwable th) {
                        fd4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                fd4.g(e, true);
                if (0 != 0) {
                    k33Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                k33Var.d();
            }
            throw th2;
        }
    }

    public final void l0(Integer num) {
        int intValue = num.intValue();
        j98 j98Var = this.L1;
        j98Var.h(intValue, true);
        j98Var.g();
        setNewColor(num.intValue());
        int d = j98Var.d();
        o06 o06Var = this.w1;
        o06Var.setSelectedColorIndex(d);
        o06Var.getAdapter().f();
    }

    public final void m0(Integer num) {
        setNewColor(num.intValue());
        y0(false);
    }

    public final void n0() {
        s6b s6bVar;
        m54 m54Var = this.I0;
        if (m54Var != null) {
            PointF D0 = D0(m54Var);
            m54 m54Var2 = this.I0;
            boolean z = m54Var2 instanceof s6b;
            n06 n06Var = this.P0;
            if (z) {
                s6b s6bVar2 = new s6b(getContext(), (s6b) this.I0, D0);
                s6bVar2.setDelegate(this);
                n06Var.addView(s6bVar2);
                s6bVar = s6bVar2;
            } else if (m54Var2 instanceof tob) {
                tob tobVar = new tob(getContext(), (tob) this.I0, D0);
                tobVar.setDelegate(this);
                tobVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                n06Var.addView(tobVar, dve.c(-2.0f, -2));
                s6bVar = tobVar;
            } else {
                s6bVar = null;
            }
            r0(s6bVar);
            t0(s6bVar, true);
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
        op7.e().b(this, op7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        id1 id1Var = this.P1;
        if (id1Var != null) {
            id1Var.f(null);
            je4 je4Var = id1Var.c;
            if (je4Var != null) {
                je4Var.f = null;
                v31 v31Var = (v31) je4Var.g;
                if (v31Var != null) {
                    v31Var.b();
                    je4Var.g = null;
                }
                id1Var.c = null;
            }
            id1Var.a.j(false);
        }
        super.onDetachedFromWindow();
        op7.e().n(this, op7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int Q;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.Z1 != null) {
            if (hm.O1()) {
                Q = i6 - this.Z1.getMeasuredHeight();
            } else {
                Q = (Q() + i6) - this.Z1.getMeasuredHeight();
            }
            t34 t34Var = this.Z1;
            t34Var.layout(0, Q, t34Var.getMeasuredWidth(), this.Z1.getMeasuredHeight() + Q);
        }
        if (!this.L0) {
            i7 = hm.m;
        }
        m06 m06Var = this.M0;
        int ceil = (int) Math.ceil((i5 - m06Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + mk9.w(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - hm.L(48.0f)) - m06Var.getMeasuredHeight()) / 2, i7);
        m06Var.layout(ceil, additionalTop, m06Var.getMeasuredWidth() + ceil, m06Var.getMeasuredHeight() + additionalTop);
        tb tbVar = this.N0;
        tbVar.layout(ceil, additionalTop, tbVar.getMeasuredWidth() + ceil, tbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = m06Var.getMeasuredWidth();
        n06 n06Var = this.P0;
        int measuredWidth2 = ((measuredWidth - n06Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((m06Var.getMeasuredHeight() - n06Var.getMeasuredHeight()) / 2) + additionalTop;
        n06Var.layout(measuredWidth2, measuredHeight, n06Var.getMeasuredWidth() + measuredWidth2, n06Var.getMeasuredHeight() + measuredHeight);
        iqb iqbVar = this.Q0;
        if (iqbVar != null) {
            iqbVar.layout(measuredWidth2, measuredHeight, n06Var.getMeasuredWidth() + measuredWidth2, n06Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.O0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        dd1 dd1Var;
        this.F0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((hm.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - hm.L(48.0f);
        Bitmap bitmap = this.t0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - hm.L(48.0f);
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
        n06 n06Var = this.P0;
        n06Var.setScaleX(f4);
        n06Var.setScaleY(this.G0);
        n06Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.H0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.H0.b, 1073741824));
        iqb iqbVar = this.Q0;
        if (iqbVar != null) {
            iqbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.H0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.H0.b, 1073741824));
            this.Q0.setScaleX(this.G0);
            this.Q0.setScaleY(this.G0);
        }
        F0();
        this.O0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.S0, i, i2);
        measureChild(this.b1, i, i2);
        id1 id1Var = this.P1;
        if (id1Var != null && (dd1Var = id1Var.e) != null) {
            dd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.U0, i, i2);
        measureChild(this.T0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.d2), 1073741824));
        FrameLayout frameLayout = this.R0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), hm.L(12.0f) + hm.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.F0 = false;
        if (hm.L(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.F0 = true;
            j0();
            this.F0 = false;
        }
        if (hm.L(20.0f) < 0) {
            j0();
        }
        t34 t34Var = this.Z1;
        if (t34Var != null) {
            measureChild(t34Var, i, i2);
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

    public final void r0(m54 m54Var) {
        if (m54Var == null) {
            return;
        }
        this.v0.b(m54Var.getUUID(), new e06(this, m54Var, (byte) 0));
    }

    @Override
    public final void requestLayout() {
        if (this.F0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(v11 v11Var) {
        boolean z = v11Var instanceof p11;
        pz7 pz7Var = this.b1;
        if (!z && !(v11Var instanceof r11)) {
            pz7Var.b(0.05f, 1.0f);
        } else {
            pz7Var.b(0.4f, 1.75f);
        }
        pz7Var.setDrawCenter(!(v11Var instanceof u11));
        m06 m06Var = this.M0;
        if (m06Var.getCurrentBrush() instanceof u11) {
            this.a1 = true;
        }
        m06Var.setBrush(v11Var);
        ijb ijbVar = this.A1;
        int i = ijbVar.a;
        ijbVar.a = j98.e(this.F1).c();
        ijbVar.c = this.c1.get();
        u0(ijbVar, Integer.valueOf(i));
        this.N0.invalidate();
    }

    public final void s0(m54 m54Var) {
        m54 m54Var2 = this.I0;
        if (m54Var == m54Var2 && m54Var2 != null) {
            m54Var2.l(m54Var2.o0, false);
            this.I0 = null;
            if (m54Var instanceof tob) {
                ValueAnimator valueAnimator = this.Z0;
                if (valueAnimator != null && this.X0 != 0) {
                    valueAnimator.cancel();
                }
                E0(0);
            }
        }
        this.P0.removeView(m54Var);
        if (m54Var != null) {
            UUID uuid = m54Var.getUUID();
            dcc dccVar = this.v0;
            dccVar.b.remove(uuid);
            dccVar.c.remove(uuid);
            hm.c3(new l0c(dccVar, (byte) 10));
        }
        pz7 pz7Var = this.b1;
        ci4 ci4Var = this.c1;
        pz7Var.setValueOverride(ci4Var);
        pz7Var.setShowPreview(true);
        float f = ci4Var.get();
        ijb ijbVar = this.A1;
        ijbVar.c = f;
        u0(ijbVar, null);
    }

    public void setBlurredBackgroundDrawableForTools(jm0 jm0Var) {
        jm0Var.r(hm.L(4.0f));
        this.W1 = jm0Var;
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
        nz5 nz5Var;
        if (!this.b2 && !this.a2) {
            f0(true);
            return;
        }
        boolean z = this.a2;
        if (z && (nz5Var = ((re8) this).j2.L1) != null) {
            nz5Var.e = true;
        }
        z0(!z ? 1 : 0);
        if (z) {
            m54 m54Var = this.I0;
            if (m54Var instanceof tob) {
                hm.E3(((tob) m54Var).getEditText());
            }
        }
    }

    public final boolean t0(m54 m54Var, boolean z) {
        t06 t06Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = m54Var instanceof tob;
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
            tob tobVar = (tob) m54Var;
            int gravity = tobVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            ux7 ux7Var = this.k1;
            ux7Var.setAlignment(i);
            ux7Var.setTypeface(tobVar.getTypeface().a);
            ux7Var.e(tobVar.getType(), true);
            this.T0.invalidate();
        }
        m54 m54Var2 = this.I0;
        if (m54Var2 != null) {
            if (m54Var2 == m54Var) {
                boolean z4 = this.J0;
                if (!z4 && (m54Var2 instanceof md1) && !m54Var.f0) {
                    g0();
                    return true;
                } else if (!z4) {
                    int[] h0 = h0(m54Var2);
                    A0(new e06(this, m54Var2, (byte) 2), this, 51, h0[0], h0[1] - hm.L(32.0f));
                    return true;
                } else {
                    if (m54Var2 instanceof tob) {
                        hm.E3(((tob) m54Var2).getFocusedView());
                        i0(false);
                    }
                    return true;
                }
            }
            t06Var = this;
            m54Var2.l(m54Var2.o0, false);
            m54 m54Var3 = t06Var.I0;
            if (m54Var3 instanceof tob) {
                ((tob) m54Var3).r();
                if (!z3) {
                    t06Var.J0 = false;
                    hm.t1(((tob) t06Var.I0).getFocusedView());
                    t06Var.i0(false);
                }
            }
            z2 = true;
        } else {
            t06Var = this;
            z2 = false;
        }
        m54 m54Var4 = t06Var.I0;
        t06Var.I0 = m54Var;
        if ((m54Var4 instanceof tob) && TextUtils.isEmpty(((tob) m54Var4).getText()) && !(m54Var4 instanceof md1)) {
            t06Var.s0(m54Var4);
        }
        m54 m54Var5 = t06Var.I0;
        ci4 ci4Var = t06Var.c1;
        ijb ijbVar = t06Var.A1;
        pz7 pz7Var = t06Var.b1;
        if (m54Var5 != null) {
            b6 b6Var = t06Var.O0;
            m54Var5.o0 = b6Var;
            m54Var5.l(b6Var, true);
            t06Var.P0.bringChildToFront(t06Var.I0);
            m54 m54Var6 = t06Var.I0;
            if (m54Var6 instanceof tob) {
                tob tobVar2 = (tob) m54Var6;
                tobVar2.B0 = false;
                tobVar2.getSwatch().c = ijbVar.c;
                t06Var.u0(tobVar2.getSwatch(), null);
                t06Var.setTextWeightRange(tobVar2);
                pz7Var.setValueOverride(new g06(tobVar2, (int) (t06Var.H0.a / 9.0f), (byte) 0));
                pz7Var.setShowPreview(false);
                return true;
            }
            pz7Var.setValueOverride(ci4Var);
            pz7Var.setShowPreview(true);
            ijbVar.c = ci4Var.get();
            t06Var.u0(ijbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = t06Var.Z0;
        if (valueAnimator2 != null && t06Var.X0 != 0) {
            valueAnimator2.cancel();
        }
        if (t06Var.B1) {
            t06Var.y0(false);
        }
        t06Var.E0(0);
        pz7Var.setValueOverride(ci4Var);
        pz7Var.setShowPreview(true);
        ijbVar.c = ci4Var.get();
        t06Var.u0(ijbVar, null);
        return z2;
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = hm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.P0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) um8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(ijb ijbVar, Integer num) {
        ijb ijbVar2 = this.A1;
        if (ijbVar2 != ijbVar) {
            ijbVar2.a = ijbVar.a;
            ijbVar2.b = ijbVar.b;
            ijbVar2.c = ijbVar.c;
            int i = this.F1;
            j98.e(i).h(ijbVar.a, true);
            j98.e(i).j(ijbVar.c);
        }
        int i2 = ijbVar.a;
        m06 m06Var = this.M0;
        m06Var.setColor(i2);
        m06Var.setBrushSize(ijbVar.c);
        int i3 = ijbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new j44(this, num, i3, (byte) 1));
            duration.start();
        } else {
            p06 p06Var = this.S0;
            if (p06Var != null) {
                p06Var.invalidate();
            }
        }
        m54 m54Var = this.I0;
        if ((m54Var instanceof tob) && !this.O1) {
            ((tob) m54Var).setSwatch(new ijb(ijbVar.b, ijbVar.c, ijbVar.a));
        }
    }

    @Override
    public final void updateColors() {
        this.E1.setColor(-15132391);
    }

    @Override
    public final int[] v(m54 m54Var) {
        return h0(m54Var);
    }

    public final void v0(float f) {
        this.s0 = f;
        this.R0.setTranslationY(-f);
        this.S0.setTranslationY(f);
    }

    @Override
    public final j98 w() {
        return j98.e(this.F1);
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
            dq6 dq6Var = this.x0;
            if (dq6Var != null) {
                float f14 = dq6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = dq6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (dq6Var.e * f11)), f5 / ((int) (dq6Var.f * f12)));
                    f7 = f14 * max;
                    float C = yqb.C(dq6Var.a, measuredWidth, f, max);
                    float f15 = dq6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (dq6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = dq6Var.d + i2;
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
            qsa qsaVar = this.C1;
            if (qsaVar != null) {
                qsaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            qsa qsaVar2 = new qsa(new bm4(f));
            this.C1 = qsaVar2;
            rsa rsaVar = new rsa();
            if (!z) {
                f2 = 0.0f;
            }
            rsaVar.i = f2;
            rsaVar.b(1250.0f);
            rsaVar.a(1.0f);
            qsaVar2.m = rsaVar;
            if (!this.b2 && !this.a2) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.S0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.C1.b(new zt3() {
                @Override
                public final void a(qsa qsaVar3, float f3, float f4) {
                    int i;
                    t06 t06Var = t06.this;
                    p06 p06Var = t06Var.S0;
                    float f5 = f3 / 1000.0f;
                    t06Var.D1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(t06Var.D1, 0.25f) * hm.L(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(t06Var.D1, 0.25f) / 0.25f));
                    o06 o06Var = t06Var.w1;
                    float f7 = t06Var.D1;
                    boolean z3 = z;
                    o06Var.D1(z3, f7);
                    t06Var.r0.setProgress(t06Var.D1);
                    t06Var.q0.setProgress(t06Var.D1);
                    t06Var.V0.setTranslationY(hm.L(32.0f) * t06Var.D1);
                    if (zArr[0]) {
                        float f8 = t06Var.D1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float L = hm.L(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        p06Var.setTranslationY(translationY - (L * i));
                    }
                    p06Var.invalidate();
                    if (viewGroup == t06Var.k1) {
                        t06Var.T0.invalidate();
                    }
                }
            });
            this.C1.a(new b06(this, z, (byte) 1));
            this.C1.h();
            if (z) {
                o06 o06Var = this.w1;
                o06Var.setVisibility(0);
                o06Var.setSelectedColorIndex(j98.e(this.F1).d());
            }
        }
    }

    @Override
    public final void z() {
        A0(new xz5(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(int i) {
        boolean z;
        ux7 ux7Var = this.k1;
        if (i == 1) {
            t34 t34Var = this.Z1;
            if (t34Var != null && t34Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            t34 t34Var2 = this.Z1;
            if (t34Var2 != null && t34Var2.d1 != aec.t0) {
                removeView(t34Var2);
                t34Var2 = null;
                this.Z1 = null;
            }
            if (t34Var2 == null) {
                t34 t34Var3 = new t34(null, true, false, false, getContext(), false, null, null, true, this.G1, false, false);
                this.Z1 = t34Var3;
                t34Var3.V0 = true;
                t34Var3.setVisibility(8);
                if (hm.O1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new l06(this));
                addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            t34 t34Var4 = this.Z1;
            if (this.e2 <= 0) {
                if (hm.O1()) {
                    this.e2 = hm.L(150.0f);
                } else {
                    this.e2 = ye7.e1().getInt("kbd_height", hm.L(200.0f));
                }
            }
            int i2 = this.f2;
            if (i2 <= 0) {
                if (hm.O1()) {
                    i2 = hm.L(150.0f);
                    this.f2 = i2;
                } else {
                    i2 = ye7.e1().getInt("kbd_height_land3", hm.L(200.0f));
                    this.f2 = i2;
                }
            }
            Point point = hm.q;
            if (point.x <= point.y) {
                i2 = this.e2;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t34Var4.getLayoutParams();
            layoutParams.height = i2;
            t34Var4.setLayoutParams(layoutParams);
            if (!hm.E && !hm.O1()) {
                m54 m54Var = this.I0;
                if (m54Var instanceof tob) {
                    hm.t1(((tob) m54Var).getEditText());
                }
            }
            this.d2 = i2;
            requestLayout();
            nz5 nz5Var = ((re8) this).j2.L1;
            if (nz5Var != null) {
                nz5Var.a();
            }
            h02 emojiButton = ux7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(f02.d, true);
            }
            getHeight();
            if (!z && !this.b2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                ofFloat.addUpdateListener(new yz5(this, (byte) 1));
                ofFloat.addListener(new k06(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        h02 emojiButton2 = ux7Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(f02.e, true);
        }
        t34 t34Var5 = this.Z1;
        if (t34Var5 != null) {
            this.a2 = false;
            if (hm.D || hm.E) {
                t34Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.d2 = 0;
        }
        nz5 nz5Var2 = ((re8) this).j2.L1;
        if (nz5Var2 != null) {
            nz5Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void C() {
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
    public final void x() {
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void j(boolean z) {
    }
}
