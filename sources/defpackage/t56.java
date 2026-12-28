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
public abstract class t56 extends ava implements i48, l74, e48, yua, uv7 {
    public final m56 A0;
    public final nf8 A1;
    public final ub B0;
    public boolean B1;
    public final a6 C0;
    public float C1;
    public final n56 D0;
    public boolean D1;
    public jie E0;
    public final vd1 E1;
    public final o56 F0;
    public i56 F1;
    public final p56 G0;
    public final mk4 G1;
    public final o56 H0;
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
    public t54 O1;
    public final b68 P0;
    public boolean P1;
    public final bf3 Q0;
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
    public final j48 X0;
    public final g48 Y0;
    public final r48 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final x38 e0;
    public final TextView e1;
    public final b48 f0;
    public final TextView f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public final Paint h1;
    public final Bitmap i0;
    public float i1;
    public final d4f j0;
    public boolean j1;
    public final js3 k0;
    public xxa k1;
    public final nu6 l0;
    public final g56 l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final Paint o1;
    public float p0;
    public final nob p1;
    public float q0;
    public boolean q1;
    public float r0;
    public xxa r1;
    public float s0;
    public float s1;
    public boolean t0;
    public final Paint t1;
    public float u0;
    public final int u1;
    public uua v0;
    public final u46 v1;
    public n74 w0;
    public m8 w1;
    public boolean x0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout x1;
    public int y0;
    public Rect y1;
    public final boolean z0;
    public Runnable z1;

    public t56(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, nu6 nu6Var, hi8 hi8Var, final wie wieVar) {
        super(context, activity);
        vd1 vd1Var;
        boolean z;
        int i3;
        kz3[] kz3VarArr;
        ae1 ae1Var;
        boolean z2 = false;
        this.K0 = 0;
        this.L0 = -1;
        final rk8 rk8Var = (rk8) this;
        this.Q0 = new bf3(rk8Var, (byte) 15);
        this.g1 = new Paint(1);
        this.h1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        nob nobVar = new nob(1.0f, 0.016773745f, -1);
        this.p1 = nobVar;
        this.t1 = new Paint(1);
        mk4 mk4Var = new mk4(rk8Var);
        this.G1 = mk4Var;
        this.H1 = false;
        this.I1 = new sn(350L, (View) this, h63.h);
        this.J1 = new Paint(1);
        Paint paint = new Paint(1);
        this.K1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.M1 = new float[2];
        this.N1 = new int[2];
        new qu3(rk8Var, (byte) 23);
        setDelegate(this);
        this.u1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.U(i)) {
            vd1Var = new vd1(captionsVideoFile, mk4Var);
        } else {
            vd1Var = null;
        }
        this.E1 = vd1Var;
        if (vd1Var != null) {
            vd1Var.d = new xy5(rk8Var, (byte) 6);
        }
        this.v1 = new wie() {
            @Override
            public final boolean a() {
                return aje.I.o();
            }

            @Override
            public final ColorFilter b() {
                return aje.p3;
            }

            @Override
            public final Paint c(String str) {
                return aje.W0(str);
            }

            @Override
            public final bha d() {
                return aje.X;
            }

            @Override
            public final boolean e() {
                return fna.B0;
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
                if (i4 == aje.A8) {
                    return -14145495;
                }
                if (i4 != aje.y8) {
                    if (i4 == aje.b5) {
                        return -14737633;
                    }
                    if (i4 == aje.d5) {
                        return -592138;
                    }
                    if (i4 == aje.l5) {
                        return -8553091;
                    }
                    if (i4 != aje.tf) {
                        if (i4 == aje.wf) {
                            return -1610612736;
                        }
                        if (i4 == aje.zf || i4 == aje.Df || i4 == aje.yf) {
                            return -9539985;
                        }
                        if (i4 != aje.A6) {
                            int i5 = aje.vi;
                            if (i4 == i5) {
                                return -11754001;
                            }
                            if (i4 == aje.c6) {
                                return 536870911;
                            }
                            if (i4 != aje.oi && i4 != aje.ni && i4 != aje.pi) {
                                if (i4 == aje.qi) {
                                    return 352321535;
                                }
                                if (i4 != aje.vf && i4 != i5) {
                                    if (i4 == aje.uf) {
                                        return 780633991;
                                    }
                                    if (i4 == aje.U6) {
                                        return -15921907;
                                    }
                                    if (i4 == aje.g7) {
                                        return -12500671;
                                    }
                                    if (i4 == aje.f7) {
                                        return -13133079;
                                    }
                                    if (i4 == aje.h7) {
                                        return -1;
                                    }
                                    if (i4 == aje.X5) {
                                        return -15198183;
                                    }
                                    if (i4 == aje.X6) {
                                        return -16777216;
                                    }
                                    wie wieVar2 = wie.this;
                                    if (wieVar2 != null) {
                                        return wieVar2.h(i4);
                                    }
                                    return aje.v0(null, i4, false);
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
        this.l0 = nu6Var;
        this.z0 = context instanceof BubbleActivity;
        nf8 e = nf8.e(i);
        this.A1 = e;
        e.i(0, true);
        nobVar.a = e.c();
        nobVar.c = e.i;
        js3 js3Var = new js3("Paint", true);
        this.k0 = js3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        d4f d4fVar = new d4f();
        this.j0 = d4fVar;
        byte b = 2;
        d4fVar.a = new s15(rk8Var, (byte) 20);
        m56 m56Var = new m56(rk8Var, context, new i68(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = m56Var;
        m56Var.setDelegate(new dy3(rk8Var, hi8Var, false, (byte) 13));
        m56Var.setUndoStore(d4fVar);
        m56Var.setQueue(js3Var);
        m56Var.setVisibility(4);
        addView(m56Var, nqh.e(-1, -1, 51));
        ub ubVar = new ub((byte) 20, context, rk8Var);
        this.B0 = ubVar;
        ubVar.setVisibility(4);
        addView(ubVar, nqh.e(-1, -1, 51));
        n56 n56Var = new n56(rk8Var, context, new yd3(rk8Var, (byte) 22));
        this.D0 = n56Var;
        addView(n56Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            ae1 ae1Var2 = null;
            while (i4 < size) {
                baf bafVar = (baf) arrayList.get(i4);
                byte b2 = bafVar.a;
                if (b2 == 0) {
                    ?? Y = Y(bafVar.C, bafVar.B, z2);
                    if ((bafVar.b & 2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = bafVar.q;
                    layoutParams.height = bafVar.r;
                    i3 = size;
                    ae1Var = Y;
                } else {
                    i3 = size;
                    if (b2 == 11) {
                        if (ae1Var2 != null) {
                            ae1Var2.u(bafVar.V, bafVar.W, bafVar.j, bafVar.X);
                            i4++;
                            size = i3;
                            z2 = false;
                            b = 2;
                        } else {
                            ae1 W = W();
                            W.setType(bafVar.b);
                            W.setTypeface(bafVar.n);
                            W.setBaseFontSize(bafVar.m);
                            q0(W, bafVar.p);
                            nob swatch = W.getSwatch();
                            swatch.a = bafVar.l;
                            W.setSwatch(swatch);
                            W.u(bafVar.V, bafVar.W, bafVar.j, bafVar.X);
                            ae1Var2 = W;
                            ae1Var = W;
                        }
                    } else if (b2 == 1) {
                        ?? Z = Z(z2);
                        Z.setType(bafVar.b);
                        Z.setTypeface(bafVar.n);
                        Z.setBaseFontSize(bafVar.m);
                        SpannableString spannableString = new SpannableString(bafVar.j);
                        ArrayList arrayList2 = bafVar.k;
                        int size2 = arrayList2.size();
                        ArrayList arrayList3 = arrayList2;
                        for (int i5 = z2; i5 < size2; i5++) {
                            aaf aafVar = (aaf) arrayList3.get(i5);
                            ArrayList arrayList4 = arrayList3;
                            nn nnVar = new nn(aafVar.document_id, Z.getFontMetricsInt());
                            int i6 = aafVar.offset;
                            spannableString.setSpan(nnVar, i6, aafVar.length + i6, 33);
                            size2 = size2;
                            arrayList3 = arrayList4;
                        }
                        CharSequence m = nz3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (kz3VarArr = (kz3[]) ((Spanned) m).getSpans(0, m.length(), kz3.class)) != null) {
                            for (kz3 kz3Var : kz3VarArr) {
                                kz3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, bafVar.p);
                        nob swatch2 = Z.getSwatch();
                        swatch2.a = bafVar.l;
                        Z.setSwatch(swatch2);
                        ae1Var = Z;
                    } else {
                        byte b3 = b;
                        if (b2 == b3) {
                            ?? X = X(bafVar.j, false);
                            X.G0 = false;
                            if ((bafVar.b & b3) != 0) {
                                X.r(false);
                            }
                            if ((bafVar.b & 16) != 0) {
                                X.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                            layoutParams2.width = bafVar.q;
                            layoutParams2.height = bafVar.r;
                            ae1Var = X;
                        } else {
                            i4++;
                            size = i3;
                            z2 = false;
                            b = 2;
                        }
                    }
                }
                ae1Var.setX((bafVar.c * this.v0.a) - (((1.0f - bafVar.v) * bafVar.q) / 2.0f));
                ae1Var.setY((bafVar.d * this.v0.b) - (((1.0f - bafVar.v) * bafVar.r) / 2.0f));
                ae1Var.setPosition(new PointF((bafVar.q / 2.0f) + ae1Var.getX(), (bafVar.r / 2.0f) + ae1Var.getY()));
                ae1Var.setScale(bafVar.v);
                ae1Var.setRotation((float) (((-bafVar.e) / 3.141592653589793d) * 180.0d));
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
        ?? o56Var = new o56(rk8Var, context, (byte) 0);
        this.F0 = o56Var;
        o56Var.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        o56Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(o56Var, nqh.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        imageView.setBackground(aje.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                rk8 rk8Var2 = rk8Var;
                switch (b4) {
                    case 0:
                        m56 m56Var2 = rk8Var2.A0;
                        if (m56Var2 != null && (m56Var2.getCurrentBrush() instanceof m21)) {
                            m56Var2.b();
                            rk8Var2.X0.setSelectedIndex(1);
                            rk8Var2.s((n21) n21.a.get(0));
                            return;
                        }
                        rk8Var2.j0.c();
                        return;
                    case 1:
                        m56 m56Var3 = rk8Var2.A0;
                        d4f d4fVar2 = rk8Var2.j0;
                        if (d4fVar2.a()) {
                            if (m56Var3 != null && (m56Var3.getCurrentBrush() instanceof m21)) {
                                m56Var3.b();
                                rk8Var2.X0.setSelectedIndex(1);
                                rk8Var2.s((n21) n21.a.get(0));
                            }
                            m56Var3.a();
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            rk8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        n74 n74Var = rk8Var2.w0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (rk8Var2.P1) {
                            rk8Var2.c0(false);
                        }
                        rk8Var2.m0(rk8Var2.w0);
                        rk8Var2.n0(null, true);
                        return;
                    default:
                        rk8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        o56Var.addView(imageView, nqh.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(aje.d0(822083583, 7, -1));
        linearLayout.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.c1 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, nqh.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, nqh.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new z20((byte) 8));
        o56Var.addView(linearLayout, nqh.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.d1 = textView2;
        textView2.setBackground(aje.d0(822083583, 7, -1));
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setText(ki6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                rk8 rk8Var2 = rk8Var;
                switch (b4) {
                    case 0:
                        m56 m56Var2 = rk8Var2.A0;
                        if (m56Var2 != null && (m56Var2.getCurrentBrush() instanceof m21)) {
                            m56Var2.b();
                            rk8Var2.X0.setSelectedIndex(1);
                            rk8Var2.s((n21) n21.a.get(0));
                            return;
                        }
                        rk8Var2.j0.c();
                        return;
                    case 1:
                        m56 m56Var3 = rk8Var2.A0;
                        d4f d4fVar2 = rk8Var2.j0;
                        if (d4fVar2.a()) {
                            if (m56Var3 != null && (m56Var3.getCurrentBrush() instanceof m21)) {
                                m56Var3.b();
                                rk8Var2.X0.setSelectedIndex(1);
                                rk8Var2.s((n21) n21.a.get(0));
                            }
                            m56Var3.a();
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            rk8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        n74 n74Var = rk8Var2.w0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (rk8Var2.P1) {
                            rk8Var2.c0(false);
                        }
                        rk8Var2.m0(rk8Var2.w0);
                        rk8Var2.n0(null, true);
                        return;
                    default:
                        rk8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        o56Var.addView(textView2, nqh.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e1 = textView3;
        textView3.setBackground(aje.d0(822083583, 7, -1));
        textView3.setText(ki6.M0(2131752024, null));
        textView3.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(nm.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                rk8 rk8Var2 = rk8Var;
                switch (b4) {
                    case 0:
                        m56 m56Var2 = rk8Var2.A0;
                        if (m56Var2 != null && (m56Var2.getCurrentBrush() instanceof m21)) {
                            m56Var2.b();
                            rk8Var2.X0.setSelectedIndex(1);
                            rk8Var2.s((n21) n21.a.get(0));
                            return;
                        }
                        rk8Var2.j0.c();
                        return;
                    case 1:
                        m56 m56Var3 = rk8Var2.A0;
                        d4f d4fVar2 = rk8Var2.j0;
                        if (d4fVar2.a()) {
                            if (m56Var3 != null && (m56Var3.getCurrentBrush() instanceof m21)) {
                                m56Var3.b();
                                rk8Var2.X0.setSelectedIndex(1);
                                rk8Var2.s((n21) n21.a.get(0));
                            }
                            m56Var3.a();
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            rk8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        n74 n74Var = rk8Var2.w0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (rk8Var2.P1) {
                            rk8Var2.c0(false);
                        }
                        rk8Var2.m0(rk8Var2.w0);
                        rk8Var2.n0(null, true);
                        return;
                    default:
                        rk8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        o56Var.addView(textView3, nqh.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.f1 = textView4;
        textView4.setBackground(aje.d0(822083583, 7, -1));
        textView4.setText(ki6.M0(2131751277, null));
        textView4.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(nm.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                rk8 rk8Var2 = rk8Var;
                switch (b4) {
                    case 0:
                        m56 m56Var2 = rk8Var2.A0;
                        if (m56Var2 != null && (m56Var2.getCurrentBrush() instanceof m21)) {
                            m56Var2.b();
                            rk8Var2.X0.setSelectedIndex(1);
                            rk8Var2.s((n21) n21.a.get(0));
                            return;
                        }
                        rk8Var2.j0.c();
                        return;
                    case 1:
                        m56 m56Var3 = rk8Var2.A0;
                        d4f d4fVar2 = rk8Var2.j0;
                        if (d4fVar2.a()) {
                            if (m56Var3 != null && (m56Var3.getCurrentBrush() instanceof m21)) {
                                m56Var3.b();
                                rk8Var2.X0.setSelectedIndex(1);
                                rk8Var2.s((n21) n21.a.get(0));
                            }
                            m56Var3.a();
                            d4fVar2.c.clear();
                            d4fVar2.b.clear();
                            nm.h3(new dwe(d4fVar2, (byte) 8));
                            rk8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        n74 n74Var = rk8Var2.w0;
                        if (n74Var instanceof tge) {
                            nm.x1(((tge) n74Var).getFocusedView());
                        }
                        if (rk8Var2.P1) {
                            rk8Var2.c0(false);
                        }
                        rk8Var2.m0(rk8Var2.w0);
                        rk8Var2.n0(null, true);
                        return;
                    default:
                        rk8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        o56Var.addView(textView4, nqh.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        p56 p56Var = new p56(rk8Var, context);
        this.G0 = p56Var;
        p56Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), 0);
        p56Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(p56Var, nqh.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        j48 j48Var = new j48(context, z);
        this.X0 = j48Var;
        j48Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        j48Var.setDelegate(this);
        j48Var.setSelectedIndex(1);
        p56Var.addView(j48Var, nqh.c(48.0f, -1));
        g48 g48Var = new g48(context);
        this.Y0 = g48Var;
        g48Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        g48Var.setVisibility(8);
        g48Var.setDelegate(this);
        g48Var.setAlignment(nf8.e(i).g);
        p56Var.addView(g48Var, nqh.c(48.0f, -1));
        o56 o56Var2 = new o56(rk8Var, context, (byte) 1);
        this.H0 = o56Var2;
        addView(o56Var2, nqh.c(-1.0f, -1));
        r48 r48Var = new r48(context);
        this.Z0 = r48Var;
        r48Var.setVisibility(8);
        r48Var.setOnItemClickListener(new dl4(rk8Var, (byte) 9));
        g48Var.setTypefaceListView(r48Var);
        o56Var2.addView(r48Var, nqh.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.g1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.g1.setColor(1728053247);
        this.g1.setStrokeWidth(Math.max(2, nm.M(1.0f)));
        this.h1.setColor(aje.u0(aje.A8, this.v1));
        g56 g56Var = new g56(rk8Var, context);
        this.l1 = g56Var;
        g56Var.setVisibility(8);
        g56Var.setColorPalette(nf8.e(i));
        g56Var.setColorListener(new w46(rk8Var, (byte) 0));
        p56Var.addView(g56Var, nqh.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        x38 x38Var = new x38(context);
        this.e0 = x38Var;
        x38Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        x38Var.setBackground(aje.d0(1090519039, 1, -1));
        p56Var.addView(x38Var, nqh.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        b48 b48Var = new b48(context);
        this.f0 = b48Var;
        b48Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        b48Var.setBackground(aje.d0(1090519039, 1, -1));
        b48Var.setOnClickListener(new k35(rk8Var, context, bitmap2, (byte) 5));
        p56Var.addView(b48Var, nqh.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        b68 b68Var = new b68(context);
        this.P0 = b68Var;
        b68Var.setColorSwatch(this.p1);
        b68Var.setRenderView(this.A0);
        b68Var.setValueOverride(this.Q0);
        this.p1.c = this.Q0.get();
        b68Var.setOnUpdate(new k23(rk8Var, i, (byte) 18));
        addView(b68Var, nqh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        addView(frameLayout, nqh.c(-1.0f, -1));
        this.o1.setStyle(style);
        this.o1.setStrokeWidth(nm.M(2.0f));
        o0(this.p1, null);
        s((n21) n21.a.get(0));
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

    private uua getPaintingSize() {
        int i;
        uua uuaVar = this.v0;
        if (uuaVar != null) {
            return uuaVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = fna.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        uua uuaVar2 = new uua(width, height);
        float f = i;
        uuaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        uuaVar2.b = floor;
        if (floor > f) {
            uuaVar2.b = f;
            uuaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = uuaVar2;
        return uuaVar2;
    }

    public static void q0(tge tgeVar, int i) {
        int i2;
        tgeVar.setAlign(i);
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
        tgeVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = ki6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        tgeVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        nob nobVar = this.p1;
        int i2 = nobVar.a;
        nobVar.a = i;
        o0(nobVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new po(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        n74 n74Var = this.w0;
        if (n74Var instanceof tge) {
            ((tge) n74Var).setType(i);
        }
        nf8 e = nf8.e(this.u1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    public void setTextWeightRange(n74 n74Var) {
        boolean z = n74Var instanceof ae1;
        b68 b68Var = this.P0;
        if (z) {
            b68Var.b(0.3f, 1.1f);
        } else {
            b68Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.J0 = f7Var;
        f7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, nqh.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(ki6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = aje.c6;
        u46 u46Var = this.v1;
        cke.R(textView2, aje.d0(aje.u0(i, u46Var), 7, -1), null, cke.M(i), u46Var);
        this.U0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(nm.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new t46(this, (byte) 0));
        this.J0.addView(this.U0, nqh.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(ki6.M0(2131746841, null).toUpperCase());
        cke.R(this.V0, aje.d0(aje.u0(i, u46Var), 7, -1), null, cke.M(i), u46Var);
        this.V0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.V0.setOnClickListener(new t46(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(nm.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, nqh.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(ki6.M0(2131746840, null).toUpperCase());
        cke.R(this.W0, aje.d0(aje.u0(i, u46Var), 7, -1), null, cke.M(i), u46Var);
        this.W0.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(nm.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new t46(this, (byte) 4));
        this.J0.addView(this.W0, nqh.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(n74 n74Var) {
        int[] b0 = b0(n74Var);
        u0(new e56(this, n74Var, (byte) 2), this, 51, b0[0], b0[1] - nm.M(32.0f));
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
                gj7.f1().edit().putInt("kbd_height_land3", this.U1).commit();
            } else {
                this.T1 = i;
                gj7.f1().edit().putInt("kbd_height", this.T1).commit();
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
                n46 n46Var = ((rk8) this).Y1.O1;
                if (n46Var != null) {
                    n46Var.a();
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
        n74 n74Var = this.w0;
        if (n74Var instanceof tge) {
            if (((tge) n74Var).getEditText().isFocused() && i > 0) {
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
            n46 n46Var2 = ((rk8) this).Y1.O1;
            if (n46Var2 != null) {
                n46Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new e56(this, (n74) view, (byte) 1)).start();
    }

    public final PointF V() {
        nu6 nu6Var;
        uua paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(nu6Var.k + nu6Var.d));
            float cos = (float) ((Math.cos(radians) * nu6Var.a) - (Math.sin(radians) * nu6Var.b));
            float d = (float) vs8.d(radians, nu6Var.b, Math.sin(radians) * nu6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final ae1 W() {
        ((rk8) this).Y1.k0.isFocusable();
        uua paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        ae1 ae1Var = new ae1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new nob(1.0f, this.p1.c, -1));
        float f = paintingSize.a / 9.0f;
        x46 x46Var = new x46(this, (byte) 2);
        ae1Var.B0 = (int) (0.5f * f);
        ae1Var.C0 = (int) (f * 2.0f);
        ae1Var.D0 = x46Var;
        ae1Var.E0 = true;
        ae1Var.setStickyX(2);
        ae1Var.setDelegate(this);
        ae1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        ae1Var.setTypeface(nf8.e(this.u1).j);
        ae1Var.setType(3);
        vd1 vd1Var = this.E1;
        if (vd1Var != null) {
            vd1Var.b(ae1Var);
        } else {
            final mk4 mk4Var = this.G1;
            Objects.requireNonNull(mk4Var);
            ae1Var.setPositionProvider(new s15(mk4Var, (byte) 22));
            ae1Var.setOnEditing(new d8f() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            mk4Var.m(((Boolean) obj).booleanValue());
                            return;
                        default:
                            mk4Var.K0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            ae1Var.setOnSeek(new d8f() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            mk4Var.m(((Boolean) obj).booleanValue());
                            return;
                        default:
                            mk4Var.K0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.D0.addView(ae1Var, nqh.c(-2.0f, -2));
        q0(ae1Var, 1);
        nu6 nu6Var = this.l0;
        if (nu6Var != null) {
            ae1Var.j(1.0f / nu6Var.c);
            ae1Var.f(-(nu6Var.k + nu6Var.d));
        }
        return ae1Var;
    }

    public final ei8 X(String str, boolean z) {
        float f;
        uua uuaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            tg4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        n56 n56Var = this.D0;
        if (i > 0) {
            float floor = (float) Math.floor(n56Var.getMeasuredWidth() * 0.5d);
            uuaVar = new uua(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(n56Var.getMeasuredHeight() * 0.5d);
            uuaVar = new uua(f * floor2, floor2);
        }
        uua uuaVar2 = uuaVar;
        Pair P0 = nm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = uuaVar2.a;
            uuaVar2.a = uuaVar2.b;
            uuaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        ei8 ei8Var = new ei8(context, V, uuaVar2, str, intValue);
        ei8Var.setDelegate(this);
        n56Var.addView(ei8Var);
        if (z) {
            l0(ei8Var);
            n0(ei8Var, true);
        }
        return ei8Var;
    }

    public final defpackage.j56 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t56.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):j56");
    }

    public final tge Z(boolean z) {
        ((rk8) this).Y1.k0.isFocusable();
        uua paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        tge tgeVar = new tge(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.p1, this.y0);
        float f = paintingSize.a / 9.0f;
        x46 x46Var = new x46(this, (byte) 3);
        tgeVar.B0 = (int) (0.5f * f);
        tgeVar.C0 = (int) (f * 2.0f);
        tgeVar.D0 = x46Var;
        float f2 = x0.x;
        n56 n56Var = this.D0;
        if (f2 == n56Var.getMeasuredWidth() / 2.0f) {
            tgeVar.setStickyX(2);
        }
        if (x0.y == n56Var.getMeasuredHeight() / 2.0f) {
            tgeVar.setStickyY(2);
        }
        tgeVar.setDelegate(this);
        tgeVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.u1;
        tgeVar.setTypeface(nf8.e(i).j);
        tgeVar.setType(nf8.e(i).h);
        n56Var.addView(tgeVar, nqh.c(-2.0f, -2));
        nu6 nu6Var = this.l0;
        if (nu6Var != null) {
            tgeVar.j(1.0f / nu6Var.c);
            tgeVar.f(-(nu6Var.k + nu6Var.d));
        }
        if (z) {
            l0(tgeVar);
            tgeVar.q();
            n0(tgeVar, false);
            tgeVar.getFocusedView().requestFocus();
            nm.J3(tgeVar.getFocusedView());
            this.x0 = true;
            int i2 = nf8.e(i).g;
            g48 g48Var = this.Y0;
            g48Var.d(i2, true);
            g48Var.setOutlineType(nf8.e(i).h);
        }
        return tgeVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        n74 n74Var = this.w0;
        if ((n74Var instanceof tge) && !this.x0) {
            tge tgeVar = (tge) n74Var;
            if (tgeVar instanceof ae1) {
                ae1 ae1Var = (ae1) tgeVar;
                ae1Var.z();
                if (ae1Var.H0 == null) {
                    return;
                }
            }
            this.x0 = true;
            tgeVar.q();
            View focusedView = tgeVar.getFocusedView();
            focusedView.requestFocus();
            nm.J3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A8));
        hashSet.add(Integer.valueOf(aje.b5));
        hashSet.add(Integer.valueOf(aje.d5));
        hashSet.add(Integer.valueOf(aje.l5));
        hashSet.add(Integer.valueOf(aje.tf));
        hashSet.add(Integer.valueOf(aje.wf));
        hashSet.add(Integer.valueOf(aje.zf));
        hashSet.add(Integer.valueOf(aje.Df));
        hashSet.add(Integer.valueOf(aje.yf));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.vi));
        hashSet.add(Integer.valueOf(aje.oi));
        hashSet.add(Integer.valueOf(aje.ni));
        hashSet.add(Integer.valueOf(aje.pi));
        hashSet.add(Integer.valueOf(aje.qi));
        hashSet.add(Integer.valueOf(aje.vf));
        hashSet.add(Integer.valueOf(aje.uf));
        hashSet.add(Integer.valueOf(aje.U6));
        hashSet.add(Integer.valueOf(aje.g7));
        hashSet.add(Integer.valueOf(aje.f7));
        hashSet.add(Integer.valueOf(aje.h7));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.X6));
    }

    @Override
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(n74 n74Var) {
        float[] fArr = this.M1;
        fArr[0] = n74Var.getWidth() / 2.0f;
        fArr[1] = n74Var.getHeight() / 2.0f;
        n74Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + n74Var.getLeft();
        fArr[1] = fArr[1] + n74Var.getTop();
        ViewParent parent = n74Var.getParent();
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
        iArr[1] = (point.y / 2) + ((int) vs8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        n74 n74Var = this.w0;
        if (n74Var instanceof tge) {
            q0((tge) n74Var, i);
            nf8 e = nf8.e(this.u1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        if (this.P1) {
            t0(0);
        }
        if (z) {
            t54 t54Var = this.O1;
            if (t54Var != null && t54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.O1.getMeasuredHeight());
                ofFloat.addUpdateListener(new y46(this, (byte) 0));
                this.R1 = true;
                ofFloat.addListener(new k56(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(ib.w);
                ofFloat.start();
                return;
            }
            d0();
        }
    }

    public final void d0() {
        t54 t54Var;
        n46 n46Var;
        if (this.S1 > 0 && (n46Var = ((rk8) this).Y1.O1) != null) {
            n46Var.a();
        }
        if (!this.P1 && (t54Var = this.O1) != null && t54Var.getVisibility() != 8) {
            this.O1.setVisibility(8);
        }
        this.S1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n56 n56Var;
        tge tgeVar;
        String str;
        if (i == yv7.L5 && (n56Var = this.D0) != null) {
            for (int i3 = 0; i3 < n56Var.getChildCount(); i3++) {
                View childAt = n56Var.getChildAt(i3);
                if ((childAt instanceof tge) && (str = (tgeVar = (tge) childAt).F0) != null) {
                    tgeVar.setTypeface(str);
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
        nu6 nu6Var;
        a6 a6Var;
        int i = 0;
        n56 n56Var = this.D0;
        if (view == n56Var) {
            float e = this.I1.e(this.B1);
            if (e > 0.0f) {
                int q1 = aje.q1(e, 1090519039);
                Paint paint = this.J1;
                paint.setShadowLayer(nm.M(24.0f * e), 0.0f, 0.0f, q1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(n56Var.getX(), n56Var.getY());
                canvas.scale(n56Var.getScaleX(), n56Var.getScaleY(), n56Var.getWidth() / 2.0f, n56Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, n56Var.getWidth(), n56Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, n56Var.getWidth(), n56Var.getHeight(), this.K1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == n56Var && n56Var.getClipChildren()) || (view == (a6Var = this.C0) && a6Var.getClipChildren()))) && (nu6Var = this.l0) != null) {
            canvas.save();
            if (!this.z0) {
                i = nm.m;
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
        z33 z33Var = null;
        try {
            try {
                bc4 bc4Var = new bc4(getContext());
                bc4Var.g(1);
                bc4Var.f(1);
                bc4Var.b = false;
                cc4 a = bc4Var.a();
                if (!a.c.k()) {
                    if (y21.a) {
                        tg4.d("face detection is not operational");
                    }
                } else {
                    bl2 bl2Var = new bl2((byte) 12);
                    qe0 qe0Var = (qe0) bl2Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    bl2Var.d = bitmap;
                    qe0Var.a = width;
                    qe0Var.b = height;
                    qe0Var.c = getFrameRotation();
                    if (((ByteBuffer) bl2Var.c) == null && ((Bitmap) bl2Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(bl2Var);
                        ArrayList arrayList = new ArrayList();
                        uua paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            ac4 ac4Var = (ac4) h.get(h.keyAt(i));
                            int i2 = this.S0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            xg8 xg8Var = new xg8(ac4Var, bitmap, paintingSize, z);
                            if (xg8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(xg8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        tg4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                tg4.g(e, true);
                if (0 != 0) {
                    z33Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                z33Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        nf8 nf8Var = this.A1;
        nf8Var.h(intValue, true);
        nf8Var.g();
        setNewColor(num.intValue());
        int d = nf8Var.d();
        g56 g56Var = this.l1;
        g56Var.setSelectedColorIndex(d);
        g56Var.getAdapter().f();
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
        nu6 nu6Var = this.l0;
        if (nu6Var != null) {
            return nu6Var.d + nu6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<h3c> getMasks() {
        nn[] nnVarArr;
        n56 n56Var = this.D0;
        int childCount = n56Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = n56Var.getChildAt(i);
            if (childAt instanceof xbb) {
                TLRPC.Document sticker = ((xbb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                i3c i3cVar = new i3c((byte) 0);
                i3cVar.id = sticker.id;
                i3cVar.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                i3cVar.file_reference = bArr;
                if (bArr == null) {
                    i3cVar.file_reference = new byte[0];
                }
                arrayList.add(i3cVar);
            } else if (childAt instanceof tge) {
                CharSequence text = ((tge) childAt).getText();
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
                                i3c i3cVar2 = new i3c((byte) 0);
                                i3cVar2.id = document.id;
                                i3cVar2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                i3cVar2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    i3cVar2.file_reference = new byte[0];
                                }
                                arrayList.add(i3cVar2);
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

    public ui9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        n74 n74Var = this.w0;
        n56 n56Var = this.D0;
        if (n74Var == null) {
            return getY() + n56Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        n74Var.getLocationInWindow(iArr);
        return (n56Var.getScaleY() * this.w0.getHeight()) + iArr[1];
    }

    public jie getThanosEffect() {
        if (!jie.c()) {
            return null;
        }
        if (this.E0 == null) {
            jie jieVar = new jie(getContext(), new x46(this, (byte) 0));
            this.E0 = jieVar;
            addView(jieVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        m56 m56Var = this.A0;
        float translationX = ((x - m56Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / m56Var.getScaleX();
        float y = ((((motionEvent.getY() - m56Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + nm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / m56Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-m56Var.getRotation());
        double d2 = y;
        float measuredWidth = (m56Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (m56Var.getMeasuredHeight() / 2.0f) + ((float) vs8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        m56Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        xbb xbbVar;
        n74 n74Var = this.w0;
        if (n74Var != null) {
            PointF x0 = x0(n74Var);
            n74 n74Var2 = this.w0;
            boolean z = n74Var2 instanceof xbb;
            n56 n56Var = this.D0;
            if (z) {
                xbb xbbVar2 = new xbb(getContext(), (xbb) this.w0, x0);
                xbbVar2.setDelegate(this);
                n56Var.addView(xbbVar2);
                xbbVar = xbbVar2;
            } else if (n74Var2 instanceof tge) {
                tge tgeVar = new tge(getContext(), (tge) this.w0, x0);
                tgeVar.setDelegate(this);
                tgeVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                n56Var.addView(tgeVar, nqh.c(-2.0f, -2));
                xbbVar = tgeVar;
            } else {
                xbbVar = null;
            }
            l0(xbbVar);
            n0(xbbVar, true);
        }
        m8 m8Var = this.w1;
        if (m8Var != null && m8Var.isShowing()) {
            this.w1.d(true);
        }
    }

    @Override
    public final boolean i(n74 n74Var) {
        return n0(n74Var, true);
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

    public final void l0(n74 n74Var) {
        if (n74Var == null) {
            return;
        }
        this.j0.b(n74Var.getUUID(), new e56(this, n74Var, (byte) 0));
    }

    public final void m0(n74 n74Var) {
        n74 n74Var2 = this.w0;
        if (n74Var == n74Var2 && n74Var2 != null) {
            n74Var2.l(n74Var2.r0, false);
            this.w0 = null;
            if (n74Var instanceof tge) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.D0.removeView(n74Var);
        if (n74Var != null) {
            UUID uuid = n74Var.getUUID();
            d4f d4fVar = this.j0;
            d4fVar.b.remove(uuid);
            d4fVar.c.remove(uuid);
            nm.h3(new dwe(d4fVar, (byte) 8));
        }
        b68 b68Var = this.P0;
        bf3 bf3Var = this.Q0;
        b68Var.setValueOverride(bf3Var);
        b68Var.setShowPreview(true);
        float f = bf3Var.get();
        nob nobVar = this.p1;
        nobVar.c = f;
        o0(nobVar, null);
    }

    public final boolean n0(n74 n74Var, boolean z) {
        t56 t56Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = n74Var instanceof tge;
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
            tge tgeVar = (tge) n74Var;
            int gravity = tgeVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            g48 g48Var = this.Y0;
            g48Var.setAlignment(i);
            g48Var.setTypeface(tgeVar.getTypeface().a);
            g48Var.e(tgeVar.getType(), true);
            this.H0.invalidate();
        }
        n74 n74Var2 = this.w0;
        if (n74Var2 != null) {
            if (n74Var2 == n74Var) {
                boolean z4 = this.x0;
                if (!z4 && (n74Var2 instanceof ae1) && !n74Var.i0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(n74Var2);
                    u0(new e56(this, n74Var2, (byte) 2), this, 51, b0[0], b0[1] - nm.M(32.0f));
                    return true;
                } else {
                    if (n74Var2 instanceof tge) {
                        nm.J3(((tge) n74Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            t56Var = this;
            n74Var2.l(n74Var2.r0, false);
            n74 n74Var3 = t56Var.w0;
            if (n74Var3 instanceof tge) {
                ((tge) n74Var3).r();
                if (!z3) {
                    t56Var.x0 = false;
                    nm.x1(((tge) t56Var.w0).getFocusedView());
                    t56Var.c0(false);
                }
            }
            z2 = true;
        } else {
            t56Var = this;
            z2 = false;
        }
        n74 n74Var4 = t56Var.w0;
        t56Var.w0 = n74Var;
        if ((n74Var4 instanceof tge) && TextUtils.isEmpty(((tge) n74Var4).getText()) && !(n74Var4 instanceof ae1)) {
            t56Var.m0(n74Var4);
        }
        n74 n74Var5 = t56Var.w0;
        bf3 bf3Var = t56Var.Q0;
        nob nobVar = t56Var.p1;
        b68 b68Var = t56Var.P0;
        if (n74Var5 != null) {
            a6 a6Var = t56Var.C0;
            n74Var5.r0 = a6Var;
            n74Var5.l(a6Var, true);
            t56Var.D0.bringChildToFront(t56Var.w0);
            n74 n74Var6 = t56Var.w0;
            if (n74Var6 instanceof tge) {
                tge tgeVar2 = (tge) n74Var6;
                tgeVar2.E0 = false;
                tgeVar2.getSwatch().c = nobVar.c;
                t56Var.o0(tgeVar2.getSwatch(), null);
                t56Var.setTextWeightRange(tgeVar2);
                b68Var.setValueOverride(new h56(tgeVar2, (int) (t56Var.v0.a / 9.0f), (byte) 0));
                b68Var.setShowPreview(false);
                return true;
            }
            b68Var.setValueOverride(bf3Var);
            b68Var.setShowPreview(true);
            nobVar.c = bf3Var.get();
            t56Var.o0(nobVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = t56Var.N0;
        if (valueAnimator2 != null && t56Var.L0 != 0) {
            valueAnimator2.cancel();
        }
        if (t56Var.q1) {
            t56Var.s0(false);
        }
        t56Var.y0(0);
        b68Var.setValueOverride(bf3Var);
        b68Var.setShowPreview(true);
        nobVar.c = bf3Var.get();
        t56Var.o0(nobVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(nob nobVar, Integer num) {
        nob nobVar2 = this.p1;
        if (nobVar2 != nobVar) {
            nobVar2.a = nobVar.a;
            nobVar2.b = nobVar.b;
            nobVar2.c = nobVar.c;
            int i = this.u1;
            nf8.e(i).h(nobVar.a, true);
            nf8.e(i).j(nobVar.c);
        }
        int i2 = nobVar.a;
        m56 m56Var = this.A0;
        m56Var.setColor(i2);
        m56Var.setBrushSize(nobVar.c);
        int i3 = nobVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new j64(this, num, i3, (byte) 2));
            duration.start();
        } else {
            p56 p56Var = this.G0;
            if (p56Var != null) {
                p56Var.invalidate();
            }
        }
        n74 n74Var = this.w0;
        if ((n74Var instanceof tge) && !this.D1) {
            ((tge) n74Var).setSwatch(new nob(nobVar.b, nobVar.c, nobVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        vd1 vd1Var = this.E1;
        if (vd1Var != null) {
            vd1Var.f(null);
            wd1 wd1Var = vd1Var.c;
            if (wd1Var != null) {
                wd1Var.e();
                vd1Var.c = null;
            }
            vd1Var.a.m(false);
        }
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.L5);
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
            t54 t54Var = this.O1;
            t54Var.layout(0, J, t54Var.getMeasuredWidth(), this.O1.getMeasuredHeight() + J);
        }
        if (!this.z0) {
            i7 = nm.m;
        }
        m56 m56Var = this.A0;
        int ceil = (int) Math.ceil((i5 - m56Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + g59.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - nm.M(48.0f)) - m56Var.getMeasuredHeight()) / 2, i7);
        m56Var.layout(ceil, additionalTop, m56Var.getMeasuredWidth() + ceil, m56Var.getMeasuredHeight() + additionalTop);
        ub ubVar = this.B0;
        ubVar.layout(ceil, additionalTop, ubVar.getMeasuredWidth() + ceil, ubVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = m56Var.getMeasuredWidth();
        n56 n56Var = this.D0;
        int measuredWidth2 = ((measuredWidth - n56Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((m56Var.getMeasuredHeight() - n56Var.getMeasuredHeight()) / 2) + additionalTop;
        n56Var.layout(measuredWidth2, measuredHeight, n56Var.getMeasuredWidth() + measuredWidth2, n56Var.getMeasuredHeight() + measuredHeight);
        jie jieVar = this.E0;
        if (jieVar != null) {
            jieVar.layout(measuredWidth2, measuredHeight, n56Var.getMeasuredWidth() + measuredWidth2, n56Var.getMeasuredHeight() + measuredHeight);
        }
        a6 a6Var = this.C0;
        a6Var.layout(ceil, additionalTop, a6Var.getMeasuredWidth() + ceil, a6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        qd1 qd1Var;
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
        n56 n56Var = this.D0;
        n56Var.setScaleX(f4);
        n56Var.setScaleY(this.u0);
        n56Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
        jie jieVar = this.E0;
        if (jieVar != null) {
            jieVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        z0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        vd1 vd1Var = this.E1;
        if (vd1Var != null && (qd1Var = vd1Var.e) != null) {
            qd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.S1), 1073741824));
        o56 o56Var = this.F0;
        o56Var.setPadding(o56Var.getPaddingLeft(), nm.M(12.0f) + nm.m, o56Var.getPaddingRight(), o56Var.getPaddingBottom());
        measureChild(o56Var, i, i2);
        this.t0 = false;
        if (nm.M(20.0f) >= 0 && !this.P1 && !this.R1) {
            this.t0 = true;
            d0();
            this.t0 = false;
        }
        if (nm.M(20.0f) < 0) {
            d0();
        }
        t54 t54Var = this.O1;
        if (t54Var != null) {
            measureChild(t54Var, i, i2);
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
            nu6 nu6Var = this.l0;
            if (nu6Var != null) {
                float f14 = nu6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = nu6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (nu6Var.e * f11)), f5 / ((int) (nu6Var.f * f12)));
                    f7 = f14 * max;
                    float C = emb.C(nu6Var.a, measuredWidth, f, max);
                    float f15 = nu6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (nu6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = nu6Var.d + i2;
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
    public final void s(n21 n21Var) {
        boolean z = n21Var instanceof h21;
        b68 b68Var = this.P0;
        if (!z && !(n21Var instanceof j21)) {
            b68Var.b(0.05f, 1.0f);
        } else {
            b68Var.b(0.4f, 1.75f);
        }
        b68Var.setDrawCenter(!(n21Var instanceof m21));
        m56 m56Var = this.A0;
        if (m56Var.getCurrentBrush() instanceof m21) {
            this.O0 = true;
        }
        m56Var.setBrush(n21Var);
        nob nobVar = this.p1;
        int i = nobVar.a;
        nobVar.a = nf8.e(this.u1).c();
        nobVar.c = this.Q0.get();
        o0(nobVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.q1 != z) {
            this.q1 = z;
            xxa xxaVar = this.r1;
            if (xxaVar != null) {
                xxaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            xxa xxaVar2 = new xxa(new op4(f));
            this.r1 = xxaVar2;
            yxa yxaVar = new yxa();
            if (!z) {
                f2 = 0.0f;
            }
            yxaVar.i = f2;
            yxaVar.b(1250.0f);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            if (!this.Q1 && !this.P1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.r1.b(new fw3() {
                @Override
                public final void a(xxa xxaVar3, float f3, float f4) {
                    int i;
                    t56 t56Var = t56.this;
                    p56 p56Var = t56Var.G0;
                    float f5 = f3 / 1000.0f;
                    t56Var.s1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(t56Var.s1, 0.25f) * nm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(t56Var.s1, 0.25f) / 0.25f));
                    g56 g56Var = t56Var.l1;
                    float f7 = t56Var.s1;
                    boolean z3 = z;
                    g56Var.K1(z3, f7);
                    t56Var.f0.setProgress(t56Var.s1);
                    t56Var.e0.setProgress(t56Var.s1);
                    t56Var.J0.setTranslationY(nm.M(32.0f) * t56Var.s1);
                    if (zArr[0]) {
                        float f8 = t56Var.s1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = nm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        p56Var.setTranslationY(translationY - (M * i));
                    }
                    p56Var.invalidate();
                    if (viewGroup == t56Var.Y0) {
                        t56Var.H0.invalidate();
                    }
                }
            });
            this.r1.a(new b56(this, z, (byte) 1));
            this.r1.h();
            if (z) {
                g56 g56Var = this.l1;
                g56Var.setVisibility(0);
                g56Var.setSelectedColorIndex(nf8.e(this.u1).d());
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
        n46 n46Var;
        if (!this.Q1 && !this.P1) {
            Z(true);
            return;
        }
        boolean z = this.P1;
        if (z && (n46Var = ((rk8) this).Y1.O1) != null) {
            n46Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            n74 n74Var = this.w0;
            if (n74Var instanceof tge) {
                nm.J3(((tge) n74Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        g48 g48Var = this.Y0;
        if (i == 1) {
            t54 t54Var = this.O1;
            if (t54Var != null && t54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            t54 t54Var2 = this.O1;
            if (t54Var2 != null && t54Var2.g1 != b6f.w0) {
                removeView(t54Var2);
                t54Var2 = null;
                this.O1 = null;
            }
            if (t54Var2 == null) {
                t54 t54Var3 = new t54(null, true, false, false, getContext(), false, null, null, true, this.v1, false, false);
                this.O1 = t54Var3;
                t54Var3.Y0 = true;
                t54Var3.setVisibility(8);
                if (nm.S1()) {
                    this.O1.setForseMultiwindowLayout(true);
                }
                this.O1.setDelegate(new l56(this));
                addView(this.O1);
            }
            this.O1.setVisibility(0);
            this.P1 = true;
            t54 t54Var4 = this.O1;
            if (this.T1 <= 0) {
                if (nm.S1()) {
                    this.T1 = nm.M(150.0f);
                } else {
                    this.T1 = gj7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            int i2 = this.U1;
            if (i2 <= 0) {
                if (nm.S1()) {
                    i2 = nm.M(150.0f);
                    this.U1 = i2;
                } else {
                    i2 = gj7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    this.U1 = i2;
                }
            }
            Point point = nm.q;
            if (point.x <= point.y) {
                i2 = this.T1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t54Var4.getLayoutParams();
            layoutParams.height = i2;
            t54Var4.setLayoutParams(layoutParams);
            if (!nm.E && !nm.S1()) {
                n74 n74Var = this.w0;
                if (n74Var instanceof tge) {
                    nm.x1(((tge) n74Var).getEditText());
                }
            }
            this.S1 = i2;
            requestLayout();
            n46 n46Var = ((rk8) this).Y1.O1;
            if (n46Var != null) {
                n46Var.a();
            }
            m02 emojiButton = g48Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(k02.d, true);
            }
            getHeight();
            if (!z && !this.Q1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S1, 0.0f);
                ofFloat.addUpdateListener(new y46(this, (byte) 1));
                ofFloat.addListener(new k56(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        m02 emojiButton2 = g48Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(k02.e, true);
        }
        t54 t54Var5 = this.O1;
        if (t54Var5 != null) {
            this.P1 = false;
            if (nm.D || nm.E) {
                t54Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.S1 = 0;
        }
        n46 n46Var2 = ((rk8) this).Y1.O1;
        if (n46Var2 != null) {
            n46Var2.a();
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
        fArr[1] = (point.y / 2.0f) + ((float) vs8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, t56 t56Var, int i, int i2, int i3) {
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
            this.x1.setDispatchKeyEventListener(new a56(this));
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
        this.w1.showAtLocation(t56Var, i, i2 - (this.x1.getMeasuredWidth() / 2), i3 - this.x1.getMeasuredHeight());
        m8.i(this.x1);
    }

    @Override
    public final void updateColors() {
        this.t1.setColor(-15132391);
    }

    @Override
    public final int[] v(n74 n74Var) {
        return b0(n74Var);
    }

    public final void v0(boolean z) {
        float f;
        if (this.j1 != z) {
            this.j1 = z;
            xxa xxaVar = this.k1;
            if (xxaVar != null) {
                xxaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            xxa xxaVar2 = new xxa(new op4(f));
            this.k1 = xxaVar2;
            yxa yxaVar = new yxa();
            if (!z) {
                f2 = 0.0f;
            }
            yxaVar.i = f2;
            yxaVar.b(1250.0f);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            if (z) {
                r48 r48Var = this.Z0;
                r48Var.setAlpha(0.0f);
                r48Var.setVisibility(0);
            }
            this.k1.b(new j30(this, (byte) 5));
            this.k1.a(new b56(this, z, (byte) 0));
            this.k1.h();
        }
    }

    @Override
    public final nf8 w() {
        return nf8.e(this.u1);
    }

    public final void w0() {
        vd1 vd1Var = this.E1;
        if (vd1Var != null) {
            vd1Var.b.e();
            wd1 wd1Var = vd1Var.c;
            if (wd1Var != null) {
                wd1Var.e();
                vd1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new wq3((byte) 18));
    }

    public final PointF x0(n74 n74Var) {
        float f = 200.0f;
        nu6 nu6Var = this.l0;
        if (nu6Var != null) {
            f = 200.0f / nu6Var.c;
        }
        if (n74Var != null) {
            PointF position = n74Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (nu6Var != null) {
            f2 = 100.0f / nu6Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                n56 n56Var = this.D0;
                if (i >= n56Var.getChildCount()) {
                    break;
                }
                View childAt = n56Var.getChildAt(i);
                if (childAt instanceof n74) {
                    PointF position2 = ((n74) childAt).getPosition();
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
            nf8 e = nf8.e(i3);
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
            int c = nf8.e(i3).c();
            nob nobVar = this.p1;
            nobVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.D1 = z2;
            o0(nobVar, null);
            this.D1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.N0 = duration;
            duration.setInterpolator(h63.f);
            this.N0.addUpdateListener(new tl(this, viewGroup, viewGroup2, (byte) 2));
            this.N0.addListener(new mr1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.N0.start();
        }
    }

    @Override
    public final void z() {
        u0(new x46(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            n56 n56Var = this.D0;
            if (i < n56Var.getChildCount()) {
                View childAt = n56Var.getChildAt(i);
                if (childAt != this.w0) {
                    if (childAt instanceof n74) {
                        n74 n74Var = (n74) childAt;
                        if (!n74Var.q0 && n74Var.o0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((n74) childAt).m();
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
