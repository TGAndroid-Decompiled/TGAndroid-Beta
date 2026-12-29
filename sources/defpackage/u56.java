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
public abstract class u56 extends vwa implements b68, m74, x58, twa, ax7 {
    public final n56 A0;
    public final fh8 A1;
    public final ub B0;
    public boolean B1;
    public final a6 C0;
    public float C1;
    public final o56 D0;
    public boolean D1;
    public hle E0;
    public final wd1 E1;
    public final p56 F0;
    public j56 F1;
    public final q56 G0;
    public final nk4 G1;
    public final p56 H0;
    public boolean H1;
    public final FrameLayout I0;
    public final sn I1;
    public f7 J0;
    public final Paint J1;
    public int K0;
    public final Paint K1;
    public int L0;
    public in0 L1;
    public float M0;
    public final float[] M1;
    public ValueAnimator N0;
    public final int[] N1;
    public boolean O0;
    public u54 O1;
    public final t78 P0;
    public boolean P1;
    public final cf3 Q0;
    public boolean Q1;
    public ArrayList R0;
    public boolean R1;
    public final int S0;
    public int S1;
    public BigInteger T0;
    public int T1;
    public TextView U0;
    public int U1;
    public TextView V0;
    public int V1;
    public TextView W0;
    public boolean W1;
    public final c68 X0;
    public final z58 Y0;
    public final k68 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final q58 e0;
    public final TextView e1;
    public final u58 f0;
    public final TextView f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public final Paint h1;
    public final Bitmap i0;
    public float i1;
    public final u7f j0;
    public boolean j1;
    public final ks3 k0;
    public sza k1;
    public final tv6 l0;
    public final h56 l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final Paint o1;
    public float p0;
    public final vqb p1;
    public float q0;
    public boolean q1;
    public float r0;
    public sza r1;
    public float s0;
    public float s1;
    public boolean t0;
    public final Paint t1;
    public float u0;
    public final int u1;
    public owa v0;
    public final v46 v1;
    public o74 w0;
    public m8 w1;
    public boolean x0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout x1;
    public int y0;
    public Rect y1;
    public final boolean z0;
    public Runnable z1;

    public u56(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, tv6 tv6Var, zj8 zj8Var, final ule uleVar) {
        super(context, activity);
        wd1 wd1Var;
        boolean z;
        int i3;
        lz3[] lz3VarArr;
        be1 be1Var;
        boolean z2 = false;
        this.K0 = 0;
        this.L0 = -1;
        final jm8 jm8Var = (jm8) this;
        this.Q0 = new cf3(jm8Var, (byte) 15);
        this.g1 = new Paint(1);
        this.h1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        vqb vqbVar = new vqb(1.0f, 0.016773745f, -1);
        this.p1 = vqbVar;
        this.t1 = new Paint(1);
        nk4 nk4Var = new nk4(jm8Var);
        this.G1 = nk4Var;
        this.H1 = false;
        this.I1 = new sn(350L, (View) this, i63.h);
        this.J1 = new Paint(1);
        Paint paint = new Paint(1);
        this.K1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.M1 = new float[2];
        this.N1 = new int[2];
        new ru3(jm8Var, (byte) 23);
        setDelegate(this);
        this.u1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.U(i)) {
            wd1Var = new wd1(captionsVideoFile, nk4Var);
        } else {
            wd1Var = null;
        }
        this.E1 = wd1Var;
        if (wd1Var != null) {
            wd1Var.d = new yy5(jm8Var, (byte) 6);
        }
        this.v1 = new ule() {
            @Override
            public final boolean a() {
                return yle.I.o();
            }

            @Override
            public final ColorFilter b() {
                return yle.p3;
            }

            @Override
            public final Paint c(String str) {
                return yle.W0(str);
            }

            @Override
            public final via d() {
                return yle.X;
            }

            @Override
            public final boolean e() {
                return apa.B0;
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
                if (i4 == yle.A8) {
                    return -14145495;
                }
                if (i4 != yle.y8) {
                    if (i4 == yle.b5) {
                        return -14737633;
                    }
                    if (i4 == yle.d5) {
                        return -592138;
                    }
                    if (i4 == yle.l5) {
                        return -8553091;
                    }
                    if (i4 != yle.tf) {
                        if (i4 == yle.wf) {
                            return -1610612736;
                        }
                        if (i4 == yle.zf || i4 == yle.Df || i4 == yle.yf) {
                            return -9539985;
                        }
                        if (i4 != yle.A6) {
                            int i5 = yle.vi;
                            if (i4 == i5) {
                                return -11754001;
                            }
                            if (i4 == yle.c6) {
                                return 536870911;
                            }
                            if (i4 != yle.oi && i4 != yle.ni && i4 != yle.pi) {
                                if (i4 == yle.qi) {
                                    return 352321535;
                                }
                                if (i4 != yle.vf && i4 != i5) {
                                    if (i4 == yle.uf) {
                                        return 780633991;
                                    }
                                    if (i4 == yle.U6) {
                                        return -15921907;
                                    }
                                    if (i4 == yle.g7) {
                                        return -12500671;
                                    }
                                    if (i4 == yle.f7) {
                                        return -13133079;
                                    }
                                    if (i4 == yle.h7) {
                                        return -1;
                                    }
                                    if (i4 == yle.X5) {
                                        return -15198183;
                                    }
                                    if (i4 == yle.X6) {
                                        return -16777216;
                                    }
                                    ule uleVar2 = ule.this;
                                    if (uleVar2 != null) {
                                        return uleVar2.h(i4);
                                    }
                                    return yle.v0(null, i4, false);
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
        this.l0 = tv6Var;
        this.z0 = context instanceof BubbleActivity;
        fh8 e = fh8.e(i);
        this.A1 = e;
        e.i(0, true);
        vqbVar.a = e.c();
        vqbVar.c = e.i;
        ks3 ks3Var = new ks3("Paint", true);
        this.k0 = ks3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        u7f u7fVar = new u7f();
        this.j0 = u7fVar;
        byte b = 2;
        u7fVar.a = new t15(jm8Var, (byte) 20);
        n56 n56Var = new n56(jm8Var, context, new a88(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = n56Var;
        n56Var.setDelegate(new ey3(jm8Var, zj8Var, false, (byte) 13));
        n56Var.setUndoStore(u7fVar);
        n56Var.setQueue(ks3Var);
        n56Var.setVisibility(4);
        addView(n56Var, euh.e(-1, -1, 51));
        ub ubVar = new ub((byte) 20, context, jm8Var);
        this.B0 = ubVar;
        ubVar.setVisibility(4);
        addView(ubVar, euh.e(-1, -1, 51));
        o56 o56Var = new o56(jm8Var, context, new zd3(jm8Var, (byte) 22));
        this.D0 = o56Var;
        addView(o56Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            be1 be1Var2 = null;
            while (i4 < size) {
                wdf wdfVar = (wdf) arrayList.get(i4);
                byte b2 = wdfVar.a;
                if (b2 == 0) {
                    ?? Y = Y(wdfVar.C, wdfVar.B, z2);
                    if ((wdfVar.b & 2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = wdfVar.q;
                    layoutParams.height = wdfVar.r;
                    i3 = size;
                    be1Var = Y;
                } else {
                    i3 = size;
                    if (b2 == 11) {
                        if (be1Var2 != null) {
                            be1Var2.u(wdfVar.V, wdfVar.W, wdfVar.j, wdfVar.X);
                            i4++;
                            size = i3;
                            z2 = false;
                            b = 2;
                        } else {
                            be1 W = W();
                            W.setType(wdfVar.b);
                            W.setTypeface(wdfVar.n);
                            W.setBaseFontSize(wdfVar.m);
                            q0(W, wdfVar.p);
                            vqb swatch = W.getSwatch();
                            swatch.a = wdfVar.l;
                            W.setSwatch(swatch);
                            W.u(wdfVar.V, wdfVar.W, wdfVar.j, wdfVar.X);
                            be1Var2 = W;
                            be1Var = W;
                        }
                    } else if (b2 == 1) {
                        ?? Z = Z(z2);
                        Z.setType(wdfVar.b);
                        Z.setTypeface(wdfVar.n);
                        Z.setBaseFontSize(wdfVar.m);
                        SpannableString spannableString = new SpannableString(wdfVar.j);
                        ArrayList arrayList2 = wdfVar.k;
                        int size2 = arrayList2.size();
                        ArrayList arrayList3 = arrayList2;
                        for (int i5 = z2; i5 < size2; i5++) {
                            vdf vdfVar = (vdf) arrayList3.get(i5);
                            ArrayList arrayList4 = arrayList3;
                            nn nnVar = new nn(vdfVar.document_id, Z.getFontMetricsInt());
                            int i6 = vdfVar.offset;
                            spannableString.setSpan(nnVar, i6, vdfVar.length + i6, 33);
                            size2 = size2;
                            arrayList3 = arrayList4;
                        }
                        CharSequence m = oz3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (lz3VarArr = (lz3[]) ((Spanned) m).getSpans(0, m.length(), lz3.class)) != null) {
                            for (lz3 lz3Var : lz3VarArr) {
                                lz3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, wdfVar.p);
                        vqb swatch2 = Z.getSwatch();
                        swatch2.a = wdfVar.l;
                        Z.setSwatch(swatch2);
                        be1Var = Z;
                    } else {
                        byte b3 = b;
                        if (b2 == b3) {
                            ?? X = X(wdfVar.j, false);
                            X.G0 = false;
                            if ((wdfVar.b & b3) != 0) {
                                X.r(false);
                            }
                            if ((wdfVar.b & 16) != 0) {
                                X.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                            layoutParams2.width = wdfVar.q;
                            layoutParams2.height = wdfVar.r;
                            be1Var = X;
                        } else {
                            i4++;
                            size = i3;
                            z2 = false;
                            b = 2;
                        }
                    }
                }
                be1Var.setX((wdfVar.c * this.v0.a) - (((1.0f - wdfVar.v) * wdfVar.q) / 2.0f));
                be1Var.setY((wdfVar.d * this.v0.b) - (((1.0f - wdfVar.v) * wdfVar.r) / 2.0f));
                be1Var.setPosition(new PointF((wdfVar.q / 2.0f) + be1Var.getX(), (wdfVar.r / 2.0f) + be1Var.getY()));
                be1Var.setScale(wdfVar.v);
                be1Var.setRotation((float) (((-wdfVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
                size = i3;
                z2 = false;
                b = 2;
            }
        }
        this.D0.setVisibility(4);
        a6 a6Var = new a6(context, (byte) 22);
        this.C0 = a6Var;
        addView(a6Var);
        ?? p56Var = new p56(jm8Var, context, (byte) 0);
        this.F0 = p56Var;
        p56Var.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        p56Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(p56Var, euh.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        imageView.setBackground(yle.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                jm8 jm8Var2 = jm8Var;
                switch (b4) {
                    case 0:
                        n56 n56Var2 = jm8Var2.A0;
                        if (n56Var2 != null && (n56Var2.getCurrentBrush() instanceof n21)) {
                            n56Var2.b();
                            jm8Var2.X0.setSelectedIndex(1);
                            jm8Var2.s((o21) o21.a.get(0));
                            return;
                        }
                        jm8Var2.j0.c();
                        return;
                    case 1:
                        n56 n56Var3 = jm8Var2.A0;
                        u7f u7fVar2 = jm8Var2.j0;
                        if (u7fVar2.a()) {
                            if (n56Var3 != null && (n56Var3.getCurrentBrush() instanceof n21)) {
                                n56Var3.b();
                                jm8Var2.X0.setSelectedIndex(1);
                                jm8Var2.s((o21) o21.a.get(0));
                            }
                            n56Var3.a();
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            jm8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        o74 o74Var = jm8Var2.w0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (jm8Var2.P1) {
                            jm8Var2.c0(false);
                        }
                        jm8Var2.m0(jm8Var2.w0);
                        jm8Var2.n0(null, true);
                        return;
                    default:
                        jm8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        p56Var.addView(imageView, euh.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(yle.d0(822083583, 7, -1));
        linearLayout.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.c1 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0(2131746799, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, euh.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, euh.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new z20((byte) 8));
        p56Var.addView(linearLayout, euh.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.d1 = textView2;
        textView2.setBackground(yle.d0(822083583, 7, -1));
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setText(fj6.M0(2131746811, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                jm8 jm8Var2 = jm8Var;
                switch (b4) {
                    case 0:
                        n56 n56Var2 = jm8Var2.A0;
                        if (n56Var2 != null && (n56Var2.getCurrentBrush() instanceof n21)) {
                            n56Var2.b();
                            jm8Var2.X0.setSelectedIndex(1);
                            jm8Var2.s((o21) o21.a.get(0));
                            return;
                        }
                        jm8Var2.j0.c();
                        return;
                    case 1:
                        n56 n56Var3 = jm8Var2.A0;
                        u7f u7fVar2 = jm8Var2.j0;
                        if (u7fVar2.a()) {
                            if (n56Var3 != null && (n56Var3.getCurrentBrush() instanceof n21)) {
                                n56Var3.b();
                                jm8Var2.X0.setSelectedIndex(1);
                                jm8Var2.s((o21) o21.a.get(0));
                            }
                            n56Var3.a();
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            jm8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        o74 o74Var = jm8Var2.w0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (jm8Var2.P1) {
                            jm8Var2.c0(false);
                        }
                        jm8Var2.m0(jm8Var2.w0);
                        jm8Var2.n0(null, true);
                        return;
                    default:
                        jm8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        p56Var.addView(textView2, euh.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e1 = textView3;
        textView3.setBackground(yle.d0(822083583, 7, -1));
        textView3.setText(fj6.M0(2131752024, null));
        textView3.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                jm8 jm8Var2 = jm8Var;
                switch (b4) {
                    case 0:
                        n56 n56Var2 = jm8Var2.A0;
                        if (n56Var2 != null && (n56Var2.getCurrentBrush() instanceof n21)) {
                            n56Var2.b();
                            jm8Var2.X0.setSelectedIndex(1);
                            jm8Var2.s((o21) o21.a.get(0));
                            return;
                        }
                        jm8Var2.j0.c();
                        return;
                    case 1:
                        n56 n56Var3 = jm8Var2.A0;
                        u7f u7fVar2 = jm8Var2.j0;
                        if (u7fVar2.a()) {
                            if (n56Var3 != null && (n56Var3.getCurrentBrush() instanceof n21)) {
                                n56Var3.b();
                                jm8Var2.X0.setSelectedIndex(1);
                                jm8Var2.s((o21) o21.a.get(0));
                            }
                            n56Var3.a();
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            jm8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        o74 o74Var = jm8Var2.w0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (jm8Var2.P1) {
                            jm8Var2.c0(false);
                        }
                        jm8Var2.m0(jm8Var2.w0);
                        jm8Var2.n0(null, true);
                        return;
                    default:
                        jm8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        p56Var.addView(textView3, euh.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.f1 = textView4;
        textView4.setBackground(yle.d0(822083583, 7, -1));
        textView4.setText(fj6.M0(2131751277, null));
        textView4.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(nm.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                jm8 jm8Var2 = jm8Var;
                switch (b4) {
                    case 0:
                        n56 n56Var2 = jm8Var2.A0;
                        if (n56Var2 != null && (n56Var2.getCurrentBrush() instanceof n21)) {
                            n56Var2.b();
                            jm8Var2.X0.setSelectedIndex(1);
                            jm8Var2.s((o21) o21.a.get(0));
                            return;
                        }
                        jm8Var2.j0.c();
                        return;
                    case 1:
                        n56 n56Var3 = jm8Var2.A0;
                        u7f u7fVar2 = jm8Var2.j0;
                        if (u7fVar2.a()) {
                            if (n56Var3 != null && (n56Var3.getCurrentBrush() instanceof n21)) {
                                n56Var3.b();
                                jm8Var2.X0.setSelectedIndex(1);
                                jm8Var2.s((o21) o21.a.get(0));
                            }
                            n56Var3.a();
                            u7fVar2.c.clear();
                            u7fVar2.b.clear();
                            nm.h3(new axe(u7fVar2, (byte) 14));
                            jm8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        o74 o74Var = jm8Var2.w0;
                        if (o74Var instanceof pje) {
                            nm.x1(((pje) o74Var).getFocusedView());
                        }
                        if (jm8Var2.P1) {
                            jm8Var2.c0(false);
                        }
                        jm8Var2.m0(jm8Var2.w0);
                        jm8Var2.n0(null, true);
                        return;
                    default:
                        jm8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        p56Var.addView(textView4, euh.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        q56 q56Var = new q56(jm8Var, context);
        this.G0 = q56Var;
        q56Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), 0);
        q56Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(q56Var, euh.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        c68 c68Var = new c68(context, z);
        this.X0 = c68Var;
        c68Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        c68Var.setDelegate(this);
        c68Var.setSelectedIndex(1);
        q56Var.addView(c68Var, euh.c(48.0f, -1));
        z58 z58Var = new z58(context);
        this.Y0 = z58Var;
        z58Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        z58Var.setVisibility(8);
        z58Var.setDelegate(this);
        z58Var.setAlignment(fh8.e(i).g);
        q56Var.addView(z58Var, euh.c(48.0f, -1));
        p56 p56Var2 = new p56(jm8Var, context, (byte) 1);
        this.H0 = p56Var2;
        addView(p56Var2, euh.c(-1.0f, -1));
        k68 k68Var = new k68(context);
        this.Z0 = k68Var;
        k68Var.setVisibility(8);
        k68Var.setOnItemClickListener(new el4(jm8Var, (byte) 9));
        z58Var.setTypefaceListView(k68Var);
        p56Var2.addView(k68Var, euh.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.g1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.g1.setColor(1728053247);
        this.g1.setStrokeWidth(Math.max(2, nm.M(1.0f)));
        this.h1.setColor(yle.u0(yle.A8, this.v1));
        h56 h56Var = new h56(jm8Var, context);
        this.l1 = h56Var;
        h56Var.setVisibility(8);
        h56Var.setColorPalette(fh8.e(i));
        h56Var.setColorListener(new x46(jm8Var, (byte) 0));
        q56Var.addView(h56Var, euh.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        q58 q58Var = new q58(context);
        this.e0 = q58Var;
        q58Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        q58Var.setBackground(yle.d0(1090519039, 1, -1));
        q56Var.addView(q58Var, euh.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        u58 u58Var = new u58(context);
        this.f0 = u58Var;
        u58Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        u58Var.setBackground(yle.d0(1090519039, 1, -1));
        u58Var.setOnClickListener(new l35(jm8Var, context, bitmap2, (byte) 5));
        q56Var.addView(u58Var, euh.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        t78 t78Var = new t78(context);
        this.P0 = t78Var;
        t78Var.setColorSwatch(this.p1);
        t78Var.setRenderView(this.A0);
        t78Var.setValueOverride(this.Q0);
        this.p1.c = this.Q0.get();
        t78Var.setOnUpdate(new l23(jm8Var, i, (byte) 18));
        addView(t78Var, euh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        addView(frameLayout, euh.c(-1.0f, -1));
        this.o1.setStyle(style);
        this.o1.setStrokeWidth(nm.M(2.0f));
        o0(this.p1, null);
        s((o21) o21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = nm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), nm.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.K0 == 2) {
            return this.Y0;
        }
        return this.X0;
    }

    private int getFrameRotation() {
        int i = this.S0;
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
        int i;
        owa owaVar = this.v0;
        if (owaVar != null) {
            return owaVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = apa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        owa owaVar2 = new owa(width, height);
        float f = i;
        owaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        owaVar2.b = floor;
        if (floor > f) {
            owaVar2.b = f;
            owaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = owaVar2;
        return owaVar2;
    }

    public static void q0(pje pjeVar, int i) {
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

    public void setNewColor(int i) {
        vqb vqbVar = this.p1;
        int i2 = vqbVar.a;
        vqbVar.a = i;
        o0(vqbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new po(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        o74 o74Var = this.w0;
        if (o74Var instanceof pje) {
            ((pje) o74Var).setType(i);
        }
        fh8 e = fh8.e(this.u1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    public void setTextWeightRange(o74 o74Var) {
        boolean z = o74Var instanceof be1;
        t78 t78Var = this.P0;
        if (z) {
            t78Var.b(0.3f, 1.1f);
        } else {
            t78Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.J0 = f7Var;
        f7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, euh.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(fj6.M0(2131746809, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = yle.c6;
        v46 v46Var = this.v1;
        ane.R(textView2, yle.d0(yle.u0(i, v46Var), 7, -1), null, ane.M(i), v46Var);
        this.U0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(nm.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new u46(this, (byte) 0));
        this.J0.addView(this.U0, euh.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(fj6.M0(2131746808, null).toUpperCase());
        ane.R(this.V0, yle.d0(yle.u0(i, v46Var), 7, -1), null, ane.M(i), v46Var);
        this.V0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.V0.setOnClickListener(new u46(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(nm.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, euh.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(fj6.M0(2131746807, null).toUpperCase());
        ane.R(this.W0, yle.d0(yle.u0(i, v46Var), 7, -1), null, ane.M(i), v46Var);
        this.W0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(nm.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new u46(this, (byte) 4));
        this.J0.addView(this.W0, euh.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(o74 o74Var) {
        int[] b0 = b0(o74Var);
        u0(new f56(this, o74Var, (byte) 2), this, 51, b0[0], b0[1] - nm.M(32.0f));
    }

    @Override
    public final void D() {
        v0(true);
    }

    @Override
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > nm.M(50.0f) && this.Q1 && !nm.E && !nm.S1()) {
            if (z) {
                this.U1 = i;
                mk7.f1().edit().putInt("kbd_height_land3", this.U1).commit();
            } else {
                this.T1 = i;
                mk7.f1().edit().putInt("kbd_height", this.T1).commit();
            }
        }
        if (this.P1) {
            if (z) {
                i2 = this.U1;
            } else {
                i2 = this.T1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = nm.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.O1.setLayoutParams(layoutParams);
                this.S1 = layoutParams.height;
                requestLayout();
                o46 o46Var = ((jm8) this).Y1.O1;
                if (o46Var != null) {
                    o46Var.a();
                }
                getHeight();
            }
        }
        if (this.V1 == i && this.W1 == z) {
            getHeight();
            return;
        }
        this.V1 = i;
        this.W1 = z;
        boolean z4 = this.Q1;
        o74 o74Var = this.w0;
        if (o74Var instanceof pje) {
            if (((pje) o74Var).getEditText().isFocused() && i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Q1 = z2;
        } else {
            this.Q1 = false;
            z2 = false;
        }
        if (z2 && this.P1) {
            t0(0);
        }
        if (this.S1 != 0 && !(z3 = this.Q1) && z3 != z4 && !this.P1) {
            this.S1 = 0;
            requestLayout();
            o46 o46Var2 = ((jm8) this).Y1.O1;
            if (o46Var2 != null) {
                o46Var2.a();
            }
        }
        getHeight();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new f56(this, (o74) view, (byte) 1)).start();
    }

    public final PointF V() {
        tv6 tv6Var;
        owa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(tv6Var.k + tv6Var.d));
            float cos = (float) ((Math.cos(radians) * tv6Var.a) - (Math.sin(radians) * tv6Var.b));
            float d = (float) nu8.d(radians, tv6Var.b, Math.sin(radians) * tv6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final be1 W() {
        ((jm8) this).Y1.k0.isFocusable();
        owa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        be1 be1Var = new be1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new vqb(1.0f, this.p1.c, -1));
        float f = paintingSize.a / 9.0f;
        y46 y46Var = new y46(this, (byte) 2);
        be1Var.B0 = (int) (0.5f * f);
        be1Var.C0 = (int) (f * 2.0f);
        be1Var.D0 = y46Var;
        be1Var.E0 = true;
        be1Var.setStickyX(2);
        be1Var.setDelegate(this);
        be1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        be1Var.setTypeface(fh8.e(this.u1).j);
        be1Var.setType(3);
        wd1 wd1Var = this.E1;
        if (wd1Var != null) {
            wd1Var.b(be1Var);
        } else {
            final nk4 nk4Var = this.G1;
            Objects.requireNonNull(nk4Var);
            be1Var.setPositionProvider(new t15(nk4Var, (byte) 22));
            be1Var.setOnEditing(new ubf() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            nk4Var.m(((Boolean) obj).booleanValue());
                            return;
                        default:
                            nk4Var.L0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            be1Var.setOnSeek(new ubf() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            nk4Var.m(((Boolean) obj).booleanValue());
                            return;
                        default:
                            nk4Var.L0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.D0.addView(be1Var, euh.c(-2.0f, -2));
        q0(be1Var, 1);
        tv6 tv6Var = this.l0;
        if (tv6Var != null) {
            be1Var.j(1.0f / tv6Var.c);
            be1Var.f(-(tv6Var.k + tv6Var.d));
        }
        return be1Var;
    }

    public final wj8 X(String str, boolean z) {
        float f;
        owa owaVar;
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
        o56 o56Var = this.D0;
        if (i > 0) {
            float floor = (float) Math.floor(o56Var.getMeasuredWidth() * 0.5d);
            owaVar = new owa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(o56Var.getMeasuredHeight() * 0.5d);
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
        o56Var.addView(wj8Var);
        if (z) {
            l0(wj8Var);
            n0(wj8Var, true);
        }
        return wj8Var;
    }

    public final defpackage.k56 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u56.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):k56");
    }

    public final pje Z(boolean z) {
        ((jm8) this).Y1.k0.isFocusable();
        owa paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        pje pjeVar = new pje(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.p1, this.y0);
        float f = paintingSize.a / 9.0f;
        y46 y46Var = new y46(this, (byte) 3);
        pjeVar.B0 = (int) (0.5f * f);
        pjeVar.C0 = (int) (f * 2.0f);
        pjeVar.D0 = y46Var;
        float f2 = x0.x;
        o56 o56Var = this.D0;
        if (f2 == o56Var.getMeasuredWidth() / 2.0f) {
            pjeVar.setStickyX(2);
        }
        if (x0.y == o56Var.getMeasuredHeight() / 2.0f) {
            pjeVar.setStickyY(2);
        }
        pjeVar.setDelegate(this);
        pjeVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.u1;
        pjeVar.setTypeface(fh8.e(i).j);
        pjeVar.setType(fh8.e(i).h);
        o56Var.addView(pjeVar, euh.c(-2.0f, -2));
        tv6 tv6Var = this.l0;
        if (tv6Var != null) {
            pjeVar.j(1.0f / tv6Var.c);
            pjeVar.f(-(tv6Var.k + tv6Var.d));
        }
        if (z) {
            l0(pjeVar);
            pjeVar.q();
            n0(pjeVar, false);
            pjeVar.getFocusedView().requestFocus();
            nm.J3(pjeVar.getFocusedView());
            this.x0 = true;
            int i2 = fh8.e(i).g;
            z58 z58Var = this.Y0;
            z58Var.d(i2, true);
            z58Var.setOutlineType(fh8.e(i).h);
        }
        return pjeVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        o74 o74Var = this.w0;
        if ((o74Var instanceof pje) && !this.x0) {
            pje pjeVar = (pje) o74Var;
            if (pjeVar instanceof be1) {
                be1 be1Var = (be1) pjeVar;
                be1Var.z();
                if (be1Var.H0 == null) {
                    return;
                }
            }
            this.x0 = true;
            pjeVar.q();
            View focusedView = pjeVar.getFocusedView();
            focusedView.requestFocus();
            nm.J3(focusedView);
        }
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
        hashSet.add(Integer.valueOf(yle.g7));
        hashSet.add(Integer.valueOf(yle.f7));
        hashSet.add(Integer.valueOf(yle.h7));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.X6));
    }

    @Override
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(o74 o74Var) {
        float[] fArr = this.M1;
        fArr[0] = o74Var.getWidth() / 2.0f;
        fArr[1] = o74Var.getHeight() / 2.0f;
        o74Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + o74Var.getLeft();
        fArr[1] = fArr[1] + o74Var.getTop();
        ViewParent parent = o74Var.getParent();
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
        int[] iArr = this.N1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = nm.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) nu8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        o74 o74Var = this.w0;
        if (o74Var instanceof pje) {
            q0((pje) o74Var, i);
            fh8 e = fh8.e(this.u1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        if (this.P1) {
            t0(0);
        }
        if (z) {
            u54 u54Var = this.O1;
            if (u54Var != null && u54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.O1.getMeasuredHeight());
                ofFloat.addUpdateListener(new z46(this, (byte) 0));
                this.R1 = true;
                ofFloat.addListener(new l56(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(ib.w);
                ofFloat.start();
                return;
            }
            d0();
        }
    }

    public final void d0() {
        u54 u54Var;
        o46 o46Var;
        if (this.S1 > 0 && (o46Var = ((jm8) this).Y1.O1) != null) {
            o46Var.a();
        }
        if (!this.P1 && (u54Var = this.O1) != null && u54Var.getVisibility() != 8) {
            this.O1.setVisibility(8);
        }
        this.S1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o56 o56Var;
        pje pjeVar;
        String str;
        if (i == ex7.L5 && (o56Var = this.D0) != null) {
            for (int i3 = 0; i3 < o56Var.getChildCount(); i3++) {
                View childAt = o56Var.getChildAt(i3);
                if ((childAt instanceof pje) && (str = (pjeVar = (pje) childAt).F0) != null) {
                    pjeVar.setTypeface(str);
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
        tv6 tv6Var;
        a6 a6Var;
        int i = 0;
        o56 o56Var = this.D0;
        if (view == o56Var) {
            float e = this.I1.e(this.B1);
            if (e > 0.0f) {
                int q1 = yle.q1(e, 1090519039);
                Paint paint = this.J1;
                paint.setShadowLayer(nm.M(24.0f * e), 0.0f, 0.0f, q1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(o56Var.getX(), o56Var.getY());
                canvas.scale(o56Var.getScaleX(), o56Var.getScaleY(), o56Var.getWidth() / 2.0f, o56Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, o56Var.getWidth(), o56Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, o56Var.getWidth(), o56Var.getHeight(), this.K1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == o56Var && o56Var.getClipChildren()) || (view == (a6Var = this.C0) && a6Var.getClipChildren()))) && (tv6Var = this.l0) != null) {
            canvas.save();
            if (!this.z0) {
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
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.p0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.S1) - currentActionBarHeight) - nm.M(48.0f))) - scaleY) / 2.0f) + nm.M(8.0f) + i + this.q0;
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
        boolean z;
        boolean z2;
        Bitmap bitmap = this.i0;
        a43 a43Var = null;
        try {
            try {
                cc4 cc4Var = new cc4(getContext());
                cc4Var.g(1);
                cc4Var.f(1);
                cc4Var.b = false;
                dc4 a = cc4Var.a();
                if (!a.c.k()) {
                    if (z21.a) {
                        ug4.d("face detection is not operational");
                    }
                } else {
                    cl2 cl2Var = new cl2((byte) 12);
                    qe0 qe0Var = (qe0) cl2Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    cl2Var.d = bitmap;
                    qe0Var.a = width;
                    qe0Var.b = height;
                    qe0Var.c = getFrameRotation();
                    if (((ByteBuffer) cl2Var.c) == null && ((Bitmap) cl2Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(cl2Var);
                        ArrayList arrayList = new ArrayList();
                        owa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            bc4 bc4Var = (bc4) h.get(h.keyAt(i));
                            int i2 = this.S0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            qi8 qi8Var = new qi8(bc4Var, bitmap, paintingSize, z);
                            if (qi8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(qi8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                ug4.g(e, true);
                if (0 != 0) {
                    a43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                a43Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        fh8 fh8Var = this.A1;
        fh8Var.h(intValue, true);
        fh8Var.g();
        setNewColor(num.intValue());
        int d = fh8Var.d();
        h56 h56Var = this.l1;
        h56Var.setSelectedColorIndex(d);
        h56Var.getAdapter().f();
    }

    public final void g0(Integer num) {
        setNewColor(num.intValue());
        s0(false);
    }

    public int getAdditionalBottom() {
        return nm.M(24.0f);
    }

    public int getAdditionalTop() {
        return nm.M(48.0f);
    }

    public View getCancelView() {
        return this.e0;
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
        tv6 tv6Var = this.l0;
        if (tv6Var != null) {
            return tv6Var.d + tv6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<y5c> getMasks() {
        nn[] nnVarArr;
        o56 o56Var = this.D0;
        int childCount = o56Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = o56Var.getChildAt(i);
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
                                document = cn.e(this.u1, nnVar.getDocumentId());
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
        return this.g0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public mk9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        o74 o74Var = this.w0;
        o56 o56Var = this.D0;
        if (o74Var == null) {
            return getY() + o56Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        o74Var.getLocationInWindow(iArr);
        return (o56Var.getScaleY() * this.w0.getHeight()) + iArr[1];
    }

    public hle getThanosEffect() {
        if (!hle.c()) {
            return null;
        }
        if (this.E0 == null) {
            hle hleVar = new hle(getContext(), new y46(this, (byte) 0));
            this.E0 = hleVar;
            addView(hleVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        n56 n56Var = this.A0;
        float translationX = ((x - n56Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / n56Var.getScaleX();
        float y = ((((motionEvent.getY() - n56Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + nm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / n56Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-n56Var.getRotation());
        double d2 = y;
        float measuredWidth = (n56Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (n56Var.getMeasuredHeight() / 2.0f) + ((float) nu8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        n56Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        qdb qdbVar;
        o74 o74Var = this.w0;
        if (o74Var != null) {
            PointF x0 = x0(o74Var);
            o74 o74Var2 = this.w0;
            boolean z = o74Var2 instanceof qdb;
            o56 o56Var = this.D0;
            if (z) {
                qdb qdbVar2 = new qdb(getContext(), (qdb) this.w0, x0);
                qdbVar2.setDelegate(this);
                o56Var.addView(qdbVar2);
                qdbVar = qdbVar2;
            } else if (o74Var2 instanceof pje) {
                pje pjeVar = new pje(getContext(), (pje) this.w0, x0);
                pjeVar.setDelegate(this);
                pjeVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                o56Var.addView(pjeVar, euh.c(-2.0f, -2));
                qdbVar = pjeVar;
            } else {
                qdbVar = null;
            }
            l0(qdbVar);
            n0(qdbVar, true);
        }
        m8 m8Var = this.w1;
        if (m8Var != null && m8Var.isShowing()) {
            this.w1.d(true);
        }
    }

    @Override
    public final boolean i(o74 o74Var) {
        return n0(o74Var, true);
    }

    public final void i0(boolean z) {
        int i;
        int i2;
        if (this.K0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.P0.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.G0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.F0.setLayerType(i3, null);
        }
    }

    public final boolean j0() {
        if (this.q1) {
            s0(false);
            return true;
        } else if (this.P1) {
            c0(true);
            return true;
        } else if (!this.x0) {
            return false;
        } else {
            n0(null, true);
            return true;
        }
    }

    public abstract void k0(boolean z);

    public final void l0(o74 o74Var) {
        if (o74Var == null) {
            return;
        }
        this.j0.b(o74Var.getUUID(), new f56(this, o74Var, (byte) 0));
    }

    public final void m0(o74 o74Var) {
        o74 o74Var2 = this.w0;
        if (o74Var == o74Var2 && o74Var2 != null) {
            o74Var2.l(o74Var2.r0, false);
            this.w0 = null;
            if (o74Var instanceof pje) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.D0.removeView(o74Var);
        if (o74Var != null) {
            UUID uuid = o74Var.getUUID();
            u7f u7fVar = this.j0;
            u7fVar.b.remove(uuid);
            u7fVar.c.remove(uuid);
            nm.h3(new axe(u7fVar, (byte) 14));
        }
        t78 t78Var = this.P0;
        cf3 cf3Var = this.Q0;
        t78Var.setValueOverride(cf3Var);
        t78Var.setShowPreview(true);
        float f = cf3Var.get();
        vqb vqbVar = this.p1;
        vqbVar.c = f;
        o0(vqbVar, null);
    }

    public final boolean n0(o74 o74Var, boolean z) {
        u56 u56Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = o74Var instanceof pje;
        if (z3 && ((i2 = this.L0) != -1 ? i2 != 2 : this.K0 != 2)) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.q1) {
                s0(false);
            }
            y0(2);
        }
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
            z58 z58Var = this.Y0;
            z58Var.setAlignment(i);
            z58Var.setTypeface(pjeVar.getTypeface().a);
            z58Var.e(pjeVar.getType(), true);
            this.H0.invalidate();
        }
        o74 o74Var2 = this.w0;
        if (o74Var2 != null) {
            if (o74Var2 == o74Var) {
                boolean z4 = this.x0;
                if (!z4 && (o74Var2 instanceof be1) && !o74Var.i0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(o74Var2);
                    u0(new f56(this, o74Var2, (byte) 2), this, 51, b0[0], b0[1] - nm.M(32.0f));
                    return true;
                } else {
                    if (o74Var2 instanceof pje) {
                        nm.J3(((pje) o74Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            u56Var = this;
            o74Var2.l(o74Var2.r0, false);
            o74 o74Var3 = u56Var.w0;
            if (o74Var3 instanceof pje) {
                ((pje) o74Var3).r();
                if (!z3) {
                    u56Var.x0 = false;
                    nm.x1(((pje) u56Var.w0).getFocusedView());
                    u56Var.c0(false);
                }
            }
            z2 = true;
        } else {
            u56Var = this;
            z2 = false;
        }
        o74 o74Var4 = u56Var.w0;
        u56Var.w0 = o74Var;
        if ((o74Var4 instanceof pje) && TextUtils.isEmpty(((pje) o74Var4).getText()) && !(o74Var4 instanceof be1)) {
            u56Var.m0(o74Var4);
        }
        o74 o74Var5 = u56Var.w0;
        cf3 cf3Var = u56Var.Q0;
        vqb vqbVar = u56Var.p1;
        t78 t78Var = u56Var.P0;
        if (o74Var5 != null) {
            a6 a6Var = u56Var.C0;
            o74Var5.r0 = a6Var;
            o74Var5.l(a6Var, true);
            u56Var.D0.bringChildToFront(u56Var.w0);
            o74 o74Var6 = u56Var.w0;
            if (o74Var6 instanceof pje) {
                pje pjeVar2 = (pje) o74Var6;
                pjeVar2.E0 = false;
                pjeVar2.getSwatch().c = vqbVar.c;
                u56Var.o0(pjeVar2.getSwatch(), null);
                u56Var.setTextWeightRange(pjeVar2);
                t78Var.setValueOverride(new i56(pjeVar2, (int) (u56Var.v0.a / 9.0f), (byte) 0));
                t78Var.setShowPreview(false);
                return true;
            }
            t78Var.setValueOverride(cf3Var);
            t78Var.setShowPreview(true);
            vqbVar.c = cf3Var.get();
            u56Var.o0(vqbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = u56Var.N0;
        if (valueAnimator2 != null && u56Var.L0 != 0) {
            valueAnimator2.cancel();
        }
        if (u56Var.q1) {
            u56Var.s0(false);
        }
        u56Var.y0(0);
        t78Var.setValueOverride(cf3Var);
        t78Var.setShowPreview(true);
        vqbVar.c = cf3Var.get();
        u56Var.o0(vqbVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(vqb vqbVar, Integer num) {
        vqb vqbVar2 = this.p1;
        if (vqbVar2 != vqbVar) {
            vqbVar2.a = vqbVar.a;
            vqbVar2.b = vqbVar.b;
            vqbVar2.c = vqbVar.c;
            int i = this.u1;
            fh8.e(i).h(vqbVar.a, true);
            fh8.e(i).j(vqbVar.c);
        }
        int i2 = vqbVar.a;
        n56 n56Var = this.A0;
        n56Var.setColor(i2);
        n56Var.setBrushSize(vqbVar.c);
        int i3 = vqbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new k64(this, num, i3, (byte) 2));
            duration.start();
        } else {
            q56 q56Var = this.G0;
            if (q56Var != null) {
                q56Var.invalidate();
            }
        }
        o74 o74Var = this.w0;
        if ((o74Var instanceof pje) && !this.D1) {
            ((pje) o74Var).setSwatch(new vqb(vqbVar.b, vqbVar.c, vqbVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        wd1 wd1Var = this.E1;
        if (wd1Var != null) {
            wd1Var.f(null);
            xd1 xd1Var = wd1Var.c;
            if (xd1Var != null) {
                xd1Var.b();
                wd1Var.c = null;
            }
            wd1Var.a.m(false);
        }
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.L5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int J;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.O1 != null) {
            if (nm.S1()) {
                J = i6 - this.O1.getMeasuredHeight();
            } else {
                J = (J() + i6) - this.O1.getMeasuredHeight();
            }
            u54 u54Var = this.O1;
            u54Var.layout(0, J, u54Var.getMeasuredWidth(), this.O1.getMeasuredHeight() + J);
        }
        if (!this.z0) {
            i7 = nm.m;
        }
        n56 n56Var = this.A0;
        int ceil = (int) Math.ceil((i5 - n56Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + y69.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - nm.M(48.0f)) - n56Var.getMeasuredHeight()) / 2, i7);
        n56Var.layout(ceil, additionalTop, n56Var.getMeasuredWidth() + ceil, n56Var.getMeasuredHeight() + additionalTop);
        ub ubVar = this.B0;
        ubVar.layout(ceil, additionalTop, ubVar.getMeasuredWidth() + ceil, ubVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = n56Var.getMeasuredWidth();
        o56 o56Var = this.D0;
        int measuredWidth2 = ((measuredWidth - o56Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((n56Var.getMeasuredHeight() - o56Var.getMeasuredHeight()) / 2) + additionalTop;
        o56Var.layout(measuredWidth2, measuredHeight, o56Var.getMeasuredWidth() + measuredWidth2, o56Var.getMeasuredHeight() + measuredHeight);
        hle hleVar = this.E0;
        if (hleVar != null) {
            hleVar.layout(measuredWidth2, measuredHeight, o56Var.getMeasuredWidth() + measuredWidth2, o56Var.getMeasuredHeight() + measuredHeight);
        }
        a6 a6Var = this.C0;
        a6Var.layout(ceil, additionalTop, a6Var.getMeasuredWidth() + ceil, a6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        rd1 rd1Var;
        this.t0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((nm.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - nm.M(48.0f);
        Bitmap bitmap = this.h0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - nm.M(48.0f);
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
        this.A0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.B0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.v0.a;
        this.u0 = f4;
        o56 o56Var = this.D0;
        o56Var.setScaleX(f4);
        o56Var.setScaleY(this.u0);
        o56Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
        hle hleVar = this.E0;
        if (hleVar != null) {
            hleVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        z0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        wd1 wd1Var = this.E1;
        if (wd1Var != null && (rd1Var = wd1Var.e) != null) {
            rd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.S1), 1073741824));
        p56 p56Var = this.F0;
        p56Var.setPadding(p56Var.getPaddingLeft(), nm.M(12.0f) + nm.m, p56Var.getPaddingRight(), p56Var.getPaddingBottom());
        measureChild(p56Var, i, i2);
        this.t0 = false;
        if (nm.M(20.0f) >= 0 && !this.P1 && !this.R1) {
            this.t0 = true;
            d0();
            this.t0 = false;
        }
        if (nm.M(20.0f) < 0) {
            d0();
        }
        u54 u54Var = this.O1;
        if (u54Var != null) {
            measureChild(u54Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.x0;
    }

    public final void p0(float f) {
        this.g0 = f;
        this.F0.setTranslationY(-f);
        this.G0.setTranslationY(f);
    }

    public final void r0(float f, float f2, float f3, float f4, float f5) {
        View view;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        this.m0 = f;
        this.r0 = f4;
        this.s0 = f5;
        this.n0 = f2;
        this.o0 = f3;
        this.p0 = f2;
        float f13 = f3 + 0.0f;
        this.q0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.D0;
            } else if (i == 1) {
                view = this.C0;
            } else if (i == 2) {
                view = this.A0;
            } else {
                view = this.B0;
            }
            tv6 tv6Var = this.l0;
            if (tv6Var != null) {
                float f14 = tv6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = tv6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (tv6Var.e * f11)), f5 / ((int) (tv6Var.f * f12)));
                    f7 = f14 * max;
                    float C = mob.C(tv6Var.a, measuredWidth, f, max);
                    float f15 = tv6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (tv6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = tv6Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.u0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.S1) / 2.0f) + f9;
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
        z0();
        invalidate();
    }

    @Override
    public final void requestLayout() {
        if (this.t0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(o21 o21Var) {
        boolean z = o21Var instanceof i21;
        t78 t78Var = this.P0;
        if (!z && !(o21Var instanceof k21)) {
            t78Var.b(0.05f, 1.0f);
        } else {
            t78Var.b(0.4f, 1.75f);
        }
        t78Var.setDrawCenter(!(o21Var instanceof n21));
        n56 n56Var = this.A0;
        if (n56Var.getCurrentBrush() instanceof n21) {
            this.O0 = true;
        }
        n56Var.setBrush(o21Var);
        vqb vqbVar = this.p1;
        int i = vqbVar.a;
        vqbVar.a = fh8.e(this.u1).c();
        vqbVar.c = this.Q0.get();
        o0(vqbVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.q1 != z) {
            this.q1 = z;
            sza szaVar = this.r1;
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
            this.r1 = szaVar2;
            tza tzaVar = new tza();
            if (!z) {
                f2 = 0.0f;
            }
            tzaVar.i = f2;
            tzaVar.b(1250.0f);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            if (!this.Q1 && !this.P1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.r1.b(new gw3() {
                @Override
                public final void a(sza szaVar3, float f3, float f4) {
                    int i;
                    u56 u56Var = u56.this;
                    q56 q56Var = u56Var.G0;
                    float f5 = f3 / 1000.0f;
                    u56Var.s1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(u56Var.s1, 0.25f) * nm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(u56Var.s1, 0.25f) / 0.25f));
                    h56 h56Var = u56Var.l1;
                    float f7 = u56Var.s1;
                    boolean z3 = z;
                    h56Var.K1(z3, f7);
                    u56Var.f0.setProgress(u56Var.s1);
                    u56Var.e0.setProgress(u56Var.s1);
                    u56Var.J0.setTranslationY(nm.M(32.0f) * u56Var.s1);
                    if (zArr[0]) {
                        float f8 = u56Var.s1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = nm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        q56Var.setTranslationY(translationY - (M * i));
                    }
                    q56Var.invalidate();
                    if (viewGroup == u56Var.Y0) {
                        u56Var.H0.invalidate();
                    }
                }
            });
            this.r1.a(new c56(this, z, (byte) 1));
            this.r1.h();
            if (z) {
                h56 h56Var = this.l1;
                h56Var.setVisibility(0);
                h56Var.setSelectedColorIndex(fh8.e(this.u1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(in0 in0Var) {
        in0Var.r(nm.M(4.0f));
        this.L1 = in0Var;
    }

    public void setDrawShadow(boolean z) {
        this.B1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.K0 == 0) {
            this.P0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.z1 = runnable;
    }

    @Override
    public final void t() {
        o46 o46Var;
        if (!this.Q1 && !this.P1) {
            Z(true);
            return;
        }
        boolean z = this.P1;
        if (z && (o46Var = ((jm8) this).Y1.O1) != null) {
            o46Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            o74 o74Var = this.w0;
            if (o74Var instanceof pje) {
                nm.J3(((pje) o74Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        z58 z58Var = this.Y0;
        if (i == 1) {
            u54 u54Var = this.O1;
            if (u54Var != null && u54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            u54 u54Var2 = this.O1;
            if (u54Var2 != null && u54Var2.g1 != t9f.w0) {
                removeView(u54Var2);
                u54Var2 = null;
                this.O1 = null;
            }
            if (u54Var2 == null) {
                u54 u54Var3 = new u54(null, true, false, false, getContext(), false, null, null, true, this.v1, false, false);
                this.O1 = u54Var3;
                u54Var3.Y0 = true;
                u54Var3.setVisibility(8);
                if (nm.S1()) {
                    this.O1.setForseMultiwindowLayout(true);
                }
                this.O1.setDelegate(new m56(this));
                addView(this.O1);
            }
            this.O1.setVisibility(0);
            this.P1 = true;
            u54 u54Var4 = this.O1;
            if (this.T1 <= 0) {
                if (nm.S1()) {
                    this.T1 = nm.M(150.0f);
                } else {
                    this.T1 = mk7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            int i2 = this.U1;
            if (i2 <= 0) {
                if (nm.S1()) {
                    i2 = nm.M(150.0f);
                    this.U1 = i2;
                } else {
                    i2 = mk7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    this.U1 = i2;
                }
            }
            Point point = nm.q;
            if (point.x <= point.y) {
                i2 = this.T1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u54Var4.getLayoutParams();
            layoutParams.height = i2;
            u54Var4.setLayoutParams(layoutParams);
            if (!nm.E && !nm.S1()) {
                o74 o74Var = this.w0;
                if (o74Var instanceof pje) {
                    nm.x1(((pje) o74Var).getEditText());
                }
            }
            this.S1 = i2;
            requestLayout();
            o46 o46Var = ((jm8) this).Y1.O1;
            if (o46Var != null) {
                o46Var.a();
            }
            n02 emojiButton = z58Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(l02.d, true);
            }
            getHeight();
            if (!z && !this.Q1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S1, 0.0f);
                ofFloat.addUpdateListener(new z46(this, (byte) 1));
                ofFloat.addListener(new l56(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        n02 emojiButton2 = z58Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(l02.e, true);
        }
        u54 u54Var5 = this.O1;
        if (u54Var5 != null) {
            this.P1 = false;
            if (nm.D || nm.E) {
                u54Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.S1 = 0;
        }
        o46 o46Var2 = ((jm8) this).Y1.O1;
        if (o46Var2 != null) {
            o46Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = nm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) nu8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, u56 u56Var, int i, int i2, int i3) {
        m8 m8Var = this.w1;
        if (m8Var != null && m8Var.isShowing()) {
            this.w1.d(true);
            return;
        }
        if (this.x1 == null) {
            this.y1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.v1);
            this.x1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.x1.setBackgroundColor(-14145495);
            this.x1.setOnTouchListener(new b7(this, (byte) 7));
            this.x1.setDispatchKeyEventListener(new b56(this));
            this.x1.setShownFromBottom(true);
        }
        this.x1.d();
        runnable.run();
        if (this.w1 == null) {
            m8 m8Var2 = new m8(this.x1, -2, -2);
            this.w1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(2131755191);
            this.w1.setOutsideTouchable(true);
            this.w1.setClippingEnabled(true);
            this.w1.setInputMethodMode(2);
            this.w1.setSoftInputMode(0);
            this.w1.getContentView().setFocusableInTouchMode(true);
            this.w1.setOnDismissListener(new y6(this, (byte) 5));
        }
        this.x1.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
        this.w1.setFocusable(true);
        this.w1.showAtLocation(u56Var, i, i2 - (this.x1.getMeasuredWidth() / 2), i3 - this.x1.getMeasuredHeight());
        m8.i(this.x1);
    }

    @Override
    public final void updateColors() {
        this.t1.setColor(-15132391);
    }

    @Override
    public final int[] v(o74 o74Var) {
        return b0(o74Var);
    }

    public final void v0(boolean z) {
        float f;
        if (this.j1 != z) {
            this.j1 = z;
            sza szaVar = this.k1;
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
            this.k1 = szaVar2;
            tza tzaVar = new tza();
            if (!z) {
                f2 = 0.0f;
            }
            tzaVar.i = f2;
            tzaVar.b(1250.0f);
            tzaVar.a(1.0f);
            szaVar2.m = tzaVar;
            if (z) {
                k68 k68Var = this.Z0;
                k68Var.setAlpha(0.0f);
                k68Var.setVisibility(0);
            }
            this.k1.b(new j30(this, (byte) 5));
            this.k1.a(new c56(this, z, (byte) 0));
            this.k1.h();
        }
    }

    @Override
    public final fh8 w() {
        return fh8.e(this.u1);
    }

    public final void w0() {
        wd1 wd1Var = this.E1;
        if (wd1Var != null) {
            wd1Var.b.f();
            xd1 xd1Var = wd1Var.c;
            if (xd1Var != null) {
                xd1Var.b();
                wd1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new xq3((byte) 18));
    }

    public final PointF x0(o74 o74Var) {
        float f = 200.0f;
        tv6 tv6Var = this.l0;
        if (tv6Var != null) {
            f = 200.0f / tv6Var.c;
        }
        if (o74Var != null) {
            PointF position = o74Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (tv6Var != null) {
            f2 = 100.0f / tv6Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                o56 o56Var = this.D0;
                if (i >= o56Var.getChildCount()) {
                    break;
                }
                View childAt = o56Var.getChildAt(i);
                if (childAt instanceof o74) {
                    PointF position2 = ((o74) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return V;
            }
            V = new PointF(V.x + f, V.y + f);
        }
    }

    public final void y0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.K0 != i && this.L0 != i) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.K0;
            ViewGroup viewGroup3 = this.Y0;
            ViewGroup viewGroup4 = this.X0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.L0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.u1;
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
            vqb vqbVar = this.p1;
            vqbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.D1 = z2;
            o0(vqbVar, null);
            this.D1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.N0 = duration;
            duration.setInterpolator(i63.f);
            this.N0.addUpdateListener(new tl(this, viewGroup, viewGroup2, (byte) 2));
            this.N0.addListener(new or1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.N0.start();
        }
    }

    @Override
    public final void z() {
        u0(new y46(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            o56 o56Var = this.D0;
            if (i < o56Var.getChildCount()) {
                View childAt = o56Var.getChildAt(i);
                if (childAt != this.w0) {
                    if (childAt instanceof o74) {
                        o74 o74Var = (o74) childAt;
                        if (!o74Var.q0 && o74Var.o0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((o74) childAt).m();
                i++;
            } else {
                return;
            }
        }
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
