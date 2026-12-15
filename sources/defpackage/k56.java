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
public abstract class k56 extends owa implements d48, f74, y38, mwa, ov7 {
    public final e56 A0;
    public final td1 A1;
    public nxb B0;
    public y46 B1;
    public final FrameLayout C0;
    public final w64 C1;
    public final g56 D0;
    public boolean D1;
    public final kd E0;
    public final gn E1;
    public final FrameLayout F0;
    public final Paint F1;
    public h7 G0;
    public final Paint G1;
    public int H0;
    public rm0 H1;
    public int I0;
    public final float[] I1;
    public float J0;
    public final int[] J1;
    public ValueAnimator K0;
    public p54 K1;
    public boolean L0;
    public boolean L1;
    public final v58 M0;
    public boolean M1;
    public final pd3 N0;
    public boolean N1;
    public ArrayList O0;
    public int O1;
    public final int P0;
    public int P1;
    public BigInteger Q0;
    public int Q1;
    public TextView R0;
    public int R1;
    public TextView S0;
    public boolean S1;
    public TextView T0;
    public final e48 U0;
    public final a48 V0;
    public final m48 W0;
    public final ImageView X0;
    public final LinearLayout Y0;
    public final TextView Z0;
    public final TextView a1;
    public final q38 b0;
    public final TextView b1;
    public final v38 c0;
    public final Paint c1;
    public float d0;
    public final Paint d1;
    public final Bitmap e0;
    public float e1;
    public final Bitmap f0;
    public boolean f1;
    public final ijc g0;
    public nza g1;
    public final ur3 h0;
    public final f56 h1;
    public final lu6 i0;
    public final Paint i1;
    public float j0;
    public final Paint j1;
    public float k0;
    public final Paint k1;
    public float l0;
    public final nqb l1;
    public float m0;
    public boolean m1;
    public float n0;
    public nza n1;
    public float o0;
    public float o1;
    public float p0;
    public final Paint p1;
    public boolean q0;
    public final int q1;
    public float r0;
    public final l46 r1;
    public iwa s0;
    public o8 s1;
    public h74 t0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout t1;
    public boolean u0;
    public Rect u1;
    public int v0;
    public Runnable v1;
    public final boolean w0;
    public final rf8 w1;
    public final d56 x0;
    public boolean x1;
    public final wb y0;
    public float y1;
    public final b6 z0;
    public boolean z1;

    public k56(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, lu6 lu6Var, pi8 pi8Var, final ayb aybVar) {
        super(context, activity);
        td1 td1Var;
        boolean z;
        int i3;
        int i4;
        oy3[] oy3VarArr;
        yd1 yd1Var;
        ArrayList arrayList2 = arrayList;
        boolean z2 = false;
        this.H0 = 0;
        this.I0 = -1;
        final zk8 zk8Var = (zk8) this;
        this.N0 = new pd3(zk8Var, (byte) 17);
        byte b = 1;
        this.c1 = new Paint(1);
        this.d1 = new Paint(1);
        this.i1 = new Paint(1);
        this.j1 = new Paint(1);
        this.k1 = new Paint(1);
        nqb nqbVar = new nqb(1.0f, 0.016773745f, -1);
        this.l1 = nqbVar;
        this.p1 = new Paint(1);
        w64 w64Var = new w64(zk8Var);
        this.C1 = w64Var;
        this.D1 = false;
        this.E1 = new gn(350L, (View) this, f73.h);
        this.F1 = new Paint(1);
        Paint paint = new Paint(1);
        this.G1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        byte b2 = 2;
        this.I1 = new float[2];
        this.J1 = new int[2];
        new ex3(zk8Var, (byte) 20);
        setDelegate(this);
        this.q1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.K(i)) {
            td1Var = new td1(captionsVideoFile, w64Var);
        } else {
            td1Var = null;
        }
        this.A1 = td1Var;
        if (td1Var != null) {
            td1Var.d = new xb5(zk8Var, (byte) 28);
        }
        this.r1 = new ayb() {
            @Override
            public final boolean a() {
                return eyb.I.o();
            }

            @Override
            public final ColorFilter b() {
                return eyb.p3;
            }

            @Override
            public final Paint c(String str) {
                return eyb.U0(str);
            }

            @Override
            public final wha d() {
                return eyb.X;
            }

            @Override
            public final boolean e() {
                return hoa.C0;
            }

            @Override
            public final int f(int i5) {
                return i(i5);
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
            public final int i(int i5) {
                if (i5 == eyb.A8) {
                    return -14145495;
                }
                if (i5 != eyb.y8) {
                    if (i5 == eyb.b5) {
                        return -14737633;
                    }
                    if (i5 == eyb.d5) {
                        return -592138;
                    }
                    if (i5 == eyb.l5) {
                        return -8553091;
                    }
                    if (i5 != eyb.tf) {
                        if (i5 == eyb.wf) {
                            return -1610612736;
                        }
                        if (i5 == eyb.zf || i5 == eyb.Df || i5 == eyb.yf) {
                            return -9539985;
                        }
                        if (i5 != eyb.A6) {
                            int i6 = eyb.vi;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == eyb.c6) {
                                return 536870911;
                            }
                            if (i5 != eyb.oi && i5 != eyb.ni && i5 != eyb.pi) {
                                if (i5 == eyb.qi) {
                                    return 352321535;
                                }
                                if (i5 != eyb.vf && i5 != i6) {
                                    if (i5 == eyb.uf) {
                                        return 780633991;
                                    }
                                    if (i5 == eyb.U6) {
                                        return -15921907;
                                    }
                                    if (i5 == eyb.g7) {
                                        return -12500671;
                                    }
                                    if (i5 == eyb.f7) {
                                        return -13133079;
                                    }
                                    if (i5 == eyb.h7) {
                                        return -1;
                                    }
                                    if (i5 == eyb.X5) {
                                        return -15198183;
                                    }
                                    if (i5 == eyb.X6) {
                                        return -16777216;
                                    }
                                    ayb aybVar2 = ayb.this;
                                    if (aybVar2 != null) {
                                        return aybVar2.i(i5);
                                    }
                                    return eyb.v0(null, i5, false);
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
            public final int k(int i5) {
                return i(i5);
            }

            @Override
            public final ayb h() {
                return this;
            }

            @Override
            public final void j(int i5, int i6) {
            }
        };
        this.i0 = lu6Var;
        this.w0 = context instanceof BubbleActivity;
        rf8 e = rf8.e(i);
        this.w1 = e;
        e.i(0, true);
        nqbVar.a = e.c();
        nqbVar.c = e.i;
        ur3 ur3Var = new ur3("Paint", true);
        this.h0 = ur3Var;
        this.e0 = bitmap;
        this.f0 = bitmap2;
        this.P0 = i2;
        ijc ijcVar = new ijc();
        this.g0 = ijcVar;
        ijcVar.a = new a65(zk8Var, (byte) 16);
        d56 d56Var = new d56(zk8Var, context, new c68(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.x0 = d56Var;
        d56Var.setDelegate(new yt4(zk8Var, pi8Var, false, (byte) 5));
        d56Var.setUndoStore(ijcVar);
        d56Var.setQueue(ur3Var);
        d56Var.setVisibility(4);
        addView(d56Var, j3f.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, zk8Var);
        this.y0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, j3f.e(-1, -1, 51));
        e56 e56Var = new e56(zk8Var, context, new xl4(zk8Var, (byte) 13));
        this.A0 = e56Var;
        addView(e56Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i5 = 0;
            yd1 yd1Var2 = null;
            while (i5 < size) {
                xoc xocVar = (xoc) arrayList2.get(i5);
                byte b3 = xocVar.a;
                if (b3 == 0) {
                    ?? Y = Y(xocVar.C, xocVar.B, z2);
                    if ((xocVar.b & b2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = xocVar.q;
                    layoutParams.height = xocVar.r;
                    i3 = size;
                    i4 = i5;
                    yd1Var = Y;
                } else if (b3 == 11) {
                    if (yd1Var2 != null) {
                        i4 = i5;
                        i3 = size;
                        yd1Var2.u(xocVar.V, xocVar.W, xocVar.j, xocVar.X);
                        i5 = i4 + 1;
                        arrayList2 = arrayList;
                        size = i3;
                        z2 = false;
                        b2 = 2;
                        b = 1;
                    } else {
                        i3 = size;
                        i4 = i5;
                        yd1 W = W();
                        W.setType(xocVar.b);
                        W.setTypeface(xocVar.n);
                        W.setBaseFontSize(xocVar.m);
                        q0(W, xocVar.p);
                        nqb swatch = W.getSwatch();
                        swatch.a = xocVar.l;
                        W.setSwatch(swatch);
                        W.u(xocVar.V, xocVar.W, xocVar.j, xocVar.X);
                        yd1Var2 = W;
                        yd1Var = W;
                    }
                } else {
                    i3 = size;
                    i4 = i5;
                    if (b3 == b) {
                        ?? Z = Z(false);
                        Z.setType(xocVar.b);
                        Z.setTypeface(xocVar.n);
                        Z.setBaseFontSize(xocVar.m);
                        SpannableString spannableString = new SpannableString(xocVar.j);
                        ArrayList arrayList3 = xocVar.k;
                        int i6 = 0;
                        for (int size2 = arrayList3.size(); i6 < size2; size2 = size2) {
                            Object obj = arrayList3.get(i6);
                            i6++;
                            woc wocVar = (woc) obj;
                            bn bnVar = new bn(wocVar.document_id, Z.getFontMetricsInt());
                            int i7 = wocVar.offset;
                            spannableString.setSpan(bnVar, i7, wocVar.length + i7, 33);
                        }
                        CharSequence m = ry3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (oy3VarArr = (oy3[]) ((Spanned) m).getSpans(0, m.length(), oy3.class)) != null) {
                            for (oy3 oy3Var : oy3VarArr) {
                                oy3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, xocVar.p);
                        nqb swatch2 = Z.getSwatch();
                        swatch2.a = xocVar.l;
                        Z.setSwatch(swatch2);
                        yd1Var = Z;
                    } else if (b3 == 2) {
                        ?? X = X(xocVar.j, false);
                        X.D0 = false;
                        if ((xocVar.b & 2) != 0) {
                            X.r(false);
                        }
                        if ((xocVar.b & 16) != 0) {
                            X.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                        layoutParams2.width = xocVar.q;
                        layoutParams2.height = xocVar.r;
                        yd1Var = X;
                    } else {
                        i5 = i4 + 1;
                        arrayList2 = arrayList;
                        size = i3;
                        z2 = false;
                        b2 = 2;
                        b = 1;
                    }
                }
                yd1Var.setX((xocVar.c * this.s0.a) - (((1.0f - xocVar.v) * xocVar.q) / 2.0f));
                yd1Var.setY((xocVar.d * this.s0.b) - (((1.0f - xocVar.v) * xocVar.r) / 2.0f));
                yd1Var.setPosition(new PointF((xocVar.q / 2.0f) + yd1Var.getX(), (xocVar.r / 2.0f) + yd1Var.getY()));
                yd1Var.setScale(xocVar.v);
                yd1Var.setRotation((float) (((-xocVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i4 + 1;
                arrayList2 = arrayList;
                size = i3;
                z2 = false;
                b2 = 2;
                b = 1;
            }
        }
        this.A0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.z0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.C0 = frameLayout;
        frameLayout.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, j3f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(eyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                zk8 zk8Var2 = zk8Var;
                switch (b4) {
                    case 0:
                        d56 d56Var2 = zk8Var2.x0;
                        if (d56Var2 != null && (d56Var2.getCurrentBrush() instanceof d21)) {
                            d56Var2.b();
                            zk8Var2.U0.setSelectedIndex(1);
                            zk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        zk8Var2.g0.c();
                        return;
                    case 1:
                        d56 d56Var3 = zk8Var2.x0;
                        ijc ijcVar2 = zk8Var2.g0;
                        if (ijcVar2.a()) {
                            if (d56Var3 != null && (d56Var3.getCurrentBrush() instanceof d21)) {
                                d56Var3.b();
                                zk8Var2.U0.setSelectedIndex(1);
                                zk8Var2.s((e21) e21.a.get(0));
                            }
                            d56Var3.a();
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            zk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        h74 h74Var = zk8Var2.t0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (zk8Var2.L1) {
                            zk8Var2.c0(false);
                        }
                        zk8Var2.m0(zk8Var2.t0);
                        zk8Var2.n0(null, true);
                        return;
                    default:
                        zk8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, j3f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(eyb.c0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ii6.M0(2131746909, null));
        linearLayout.addView(jo4.k(context, 2131232558), j3f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, j3f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 8));
        frameLayout.addView(linearLayout, j3f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.Z0 = textView2;
        textView2.setBackground(eyb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(ii6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                zk8 zk8Var2 = zk8Var;
                switch (b4) {
                    case 0:
                        d56 d56Var2 = zk8Var2.x0;
                        if (d56Var2 != null && (d56Var2.getCurrentBrush() instanceof d21)) {
                            d56Var2.b();
                            zk8Var2.U0.setSelectedIndex(1);
                            zk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        zk8Var2.g0.c();
                        return;
                    case 1:
                        d56 d56Var3 = zk8Var2.x0;
                        ijc ijcVar2 = zk8Var2.g0;
                        if (ijcVar2.a()) {
                            if (d56Var3 != null && (d56Var3.getCurrentBrush() instanceof d21)) {
                                d56Var3.b();
                                zk8Var2.U0.setSelectedIndex(1);
                                zk8Var2.s((e21) e21.a.get(0));
                            }
                            d56Var3.a();
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            zk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        h74 h74Var = zk8Var2.t0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (zk8Var2.L1) {
                            zk8Var2.c0(false);
                        }
                        zk8Var2.m0(zk8Var2.t0);
                        zk8Var2.n0(null, true);
                        return;
                    default:
                        zk8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = dt8.l(frameLayout, textView2, j3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.a1 = l;
        l.setBackground(eyb.c0(822083583, 7, -1));
        l.setText(ii6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                zk8 zk8Var2 = zk8Var;
                switch (b4) {
                    case 0:
                        d56 d56Var2 = zk8Var2.x0;
                        if (d56Var2 != null && (d56Var2.getCurrentBrush() instanceof d21)) {
                            d56Var2.b();
                            zk8Var2.U0.setSelectedIndex(1);
                            zk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        zk8Var2.g0.c();
                        return;
                    case 1:
                        d56 d56Var3 = zk8Var2.x0;
                        ijc ijcVar2 = zk8Var2.g0;
                        if (ijcVar2.a()) {
                            if (d56Var3 != null && (d56Var3.getCurrentBrush() instanceof d21)) {
                                d56Var3.b();
                                zk8Var2.U0.setSelectedIndex(1);
                                zk8Var2.s((e21) e21.a.get(0));
                            }
                            d56Var3.a();
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            zk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        h74 h74Var = zk8Var2.t0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (zk8Var2.L1) {
                            zk8Var2.c0(false);
                        }
                        zk8Var2.m0(zk8Var2.t0);
                        zk8Var2.n0(null, true);
                        return;
                    default:
                        zk8Var2.n0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = dt8.l(frameLayout, l, j3f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.b1 = l2;
        l2.setBackground(eyb.c0(822083583, 7, -1));
        l2.setText(ii6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                zk8 zk8Var2 = zk8Var;
                switch (b4) {
                    case 0:
                        d56 d56Var2 = zk8Var2.x0;
                        if (d56Var2 != null && (d56Var2.getCurrentBrush() instanceof d21)) {
                            d56Var2.b();
                            zk8Var2.U0.setSelectedIndex(1);
                            zk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        zk8Var2.g0.c();
                        return;
                    case 1:
                        d56 d56Var3 = zk8Var2.x0;
                        ijc ijcVar2 = zk8Var2.g0;
                        if (ijcVar2.a()) {
                            if (d56Var3 != null && (d56Var3.getCurrentBrush() instanceof d21)) {
                                d56Var3.b();
                                zk8Var2.U0.setSelectedIndex(1);
                                zk8Var2.s((e21) e21.a.get(0));
                            }
                            d56Var3.a();
                            ijcVar2.c.clear();
                            ijcVar2.b.clear();
                            bm.f3(new fub(ijcVar2, (byte) 25));
                            zk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        h74 h74Var = zk8Var2.t0;
                        if (h74Var instanceof yvb) {
                            bm.w1(((yvb) h74Var).getFocusedView());
                        }
                        if (zk8Var2.L1) {
                            zk8Var2.c0(false);
                        }
                        zk8Var2.m0(zk8Var2.t0);
                        zk8Var2.n0(null, true);
                        return;
                    default:
                        zk8Var2.n0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, j3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        g56 g56Var = new g56(zk8Var, context);
        this.D0 = g56Var;
        g56Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        g56Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(g56Var, j3f.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        e48 e48Var = new e48(context, z);
        this.U0 = e48Var;
        e48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        e48Var.setDelegate(this);
        e48Var.setSelectedIndex(1);
        g56Var.addView(e48Var, j3f.c(48.0f, -1));
        a48 a48Var = new a48(context);
        this.V0 = a48Var;
        a48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        a48Var.setVisibility(8);
        a48Var.setDelegate(this);
        a48Var.setAlignment(rf8.e(i).g);
        g56Var.addView(a48Var, j3f.c(48.0f, -1));
        kd kdVar = new kd(zk8Var, context);
        this.E0 = kdVar;
        addView(kdVar, j3f.c(-1.0f, -1));
        m48 m48Var = new m48(context);
        this.W0 = m48Var;
        m48Var.setVisibility(8);
        m48Var.setOnItemClickListener(new al4(zk8Var, (byte) 8));
        a48Var.setTypefaceListView(m48Var);
        kdVar.addView(m48Var, j3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.c1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.c1.setColor(1728053247);
        this.c1.setStrokeWidth(Math.max(2, bm.M(1.0f)));
        this.d1.setColor(eyb.u0(eyb.A8, this.r1));
        f56 f56Var = new f56(zk8Var, context);
        this.h1 = f56Var;
        f56Var.setVisibility(8);
        f56Var.setColorPalette(rf8.e(i));
        f56Var.setColorListener(new n46(zk8Var, (byte) 0));
        g56Var.addView(f56Var, j3f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        q38 q38Var = new q38(context);
        this.b0 = q38Var;
        q38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        q38Var.setBackground(eyb.c0(1090519039, 1, -1));
        g56Var.addView(q38Var, j3f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        v38 v38Var = new v38(context);
        this.c0 = v38Var;
        v38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        v38Var.setBackground(eyb.c0(1090519039, 1, -1));
        v38Var.setOnClickListener(new ux4(zk8Var, context, bitmap2, (byte) 6));
        g56Var.addView(v38Var, j3f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        v58 v58Var = new v58(context);
        this.M0 = v58Var;
        v58Var.setColorSwatch(this.l1);
        v58Var.setRenderView(this.x0);
        v58Var.setValueOverride(this.N0);
        this.l1.c = this.N0.get();
        v58Var.setOnUpdate(new f33(zk8Var, i, (byte) 19));
        addView(v58Var, j3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.F0 = frameLayout2;
        addView(frameLayout2, j3f.c(-1.0f, -1));
        this.k1.setStyle(style);
        this.k1.setStrokeWidth(bm.M(2.0f));
        o0(this.l1, null);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.H0 == 2) {
            return this.V0;
        }
        return this.U0;
    }

    private int getFrameRotation() {
        int i = this.P0;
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

    private iwa getPaintingSize() {
        int i;
        iwa iwaVar = this.s0;
        if (iwaVar != null) {
            return iwaVar;
        }
        Bitmap bitmap = this.e0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = hoa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        iwa iwaVar2 = new iwa(width, height);
        float f = i;
        iwaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        iwaVar2.b = floor;
        if (floor > f) {
            iwaVar2.b = f;
            iwaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.s0 = iwaVar2;
        return iwaVar2;
    }

    public static void q0(yvb yvbVar, int i) {
        int i2;
        yvbVar.setAlign(i);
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
        yvbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = ii6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        yvbVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        nqb nqbVar = this.l1;
        int i2 = nqbVar.a;
        nqbVar.a = i;
        o0(nqbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.v0 = i;
        h74 h74Var = this.t0;
        if (h74Var instanceof yvb) {
            ((yvb) h74Var).setType(i);
        }
        rf8 e = rf8.e(this.q1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.V0.setOutlineType(i);
    }

    public void setTextWeightRange(h74 h74Var) {
        boolean z = h74Var instanceof yd1;
        v58 v58Var = this.M0;
        if (z) {
            v58Var.b(0.3f, 1.1f);
        } else {
            v58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.G0 = h7Var;
        h7Var.setClipToPadding(false);
        this.G0.setOrientation(0);
        this.D0.addView(this.G0, j3f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.R0 = textView;
        textView.setText(ii6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.R0;
        int i = eyb.c6;
        l46 l46Var = this.r1;
        gzb.R(textView2, eyb.c0(eyb.u0(i, l46Var), 7, -1), null, gzb.M(i), l46Var);
        this.R0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(bm.o());
        this.R0.setSingleLine();
        this.R0.setOnClickListener(new k46(this, (byte) 0));
        this.G0.addView(this.R0, j3f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.S0 = textView3;
        textView3.setText(ii6.M0(2131746918, null).toUpperCase());
        gzb.R(this.S0, eyb.c0(eyb.u0(i, l46Var), 7, -1), null, gzb.M(i), l46Var);
        this.S0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.S0.setOnClickListener(new k46(this, (byte) 1));
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(bm.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.G0.addView(this.S0, j3f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.T0 = textView4;
        textView4.setText(ii6.M0(2131746917, null).toUpperCase());
        gzb.R(this.T0, eyb.c0(eyb.u0(i, l46Var), 7, -1), null, gzb.M(i), l46Var);
        this.T0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.T0.setTextColor(-1);
        this.T0.setTextSize(1, 14.0f);
        this.T0.setGravity(1);
        this.T0.setTypeface(bm.o());
        this.T0.setAlpha(0.6f);
        this.T0.setSingleLine();
        this.T0.setOnClickListener(new k46(this, (byte) 4));
        this.G0.addView(this.T0, j3f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(h74 h74Var) {
        int[] b0 = b0(h74Var);
        u0(new v46(this, h74Var, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
    }

    @Override
    public final void D() {
        v0(true);
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > bm.M(50.0f) && this.M1 && !bm.E && !bm.R1()) {
            if (z) {
                this.Q1 = i;
                mj7.d1().edit().putInt("kbd_height_land3", this.Q1).commit();
            } else {
                this.P1 = i;
                mj7.d1().edit().putInt("kbd_height", this.P1).commit();
            }
        }
        if (this.L1) {
            if (z) {
                i2 = this.Q1;
            } else {
                i2 = this.P1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.K1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = bm.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.K1.setLayoutParams(layoutParams);
                this.O1 = layoutParams.height;
                requestLayout();
                e46 e46Var = ((zk8) this).U1.L1;
                if (e46Var != null) {
                    e46Var.a();
                }
                getHeight();
            }
        }
        if (this.R1 == i && this.S1 == z) {
            getHeight();
            return;
        }
        this.R1 = i;
        this.S1 = z;
        boolean z4 = this.M1;
        h74 h74Var = this.t0;
        if (h74Var instanceof yvb) {
            if (((yvb) h74Var).getEditText().isFocused() && i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.M1 = z2;
        } else {
            this.M1 = false;
            z2 = false;
        }
        if (z2 && this.L1) {
            t0(0);
        }
        if (this.O1 != 0 && !(z3 = this.M1) && z3 != z4 && !this.L1) {
            this.O1 = 0;
            requestLayout();
            e46 e46Var2 = ((zk8) this).U1.L1;
            if (e46Var2 != null) {
                e46Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new v46(this, (h74) view, (byte) 1)).start();
    }

    public final PointF V() {
        lu6 lu6Var;
        iwa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.i0 != null) {
            double radians = (float) Math.toRadians(-(lu6Var.k + lu6Var.d));
            float cos = (float) ((Math.cos(radians) * lu6Var.a) - (Math.sin(radians) * lu6Var.b));
            float d = (float) dt8.d(radians, lu6Var.b, Math.sin(radians) * lu6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final yd1 W() {
        ((zk8) this).U1.h0.isFocusable();
        iwa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new nqb(1.0f, this.l1.c, -1));
        float f = paintingSize.a / 9.0f;
        o46 o46Var = new o46(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = o46Var;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        yd1Var.setTypeface(rf8.e(this.q1).j);
        yd1Var.setType(3);
        td1 td1Var = this.A1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final w64 w64Var = this.C1;
            Objects.requireNonNull(w64Var);
            yd1Var.setPositionProvider(new a65(w64Var, (byte) 18));
            yd1Var.setOnEditing(new zmc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            w64Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            w64Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            yd1Var.setOnSeek(new zmc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            w64Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            w64Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.A0.addView(yd1Var, j3f.c(-2.0f, -2));
        q0(yd1Var, 1);
        lu6 lu6Var = this.i0;
        if (lu6Var != null) {
            yd1Var.j(1.0f / lu6Var.c);
            yd1Var.f(-(lu6Var.k + lu6Var.d));
        }
        return yd1Var;
    }

    public final mi8 X(String str, boolean z) {
        float f;
        iwa iwaVar;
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
        e56 e56Var = this.A0;
        if (i > 0) {
            float floor = (float) Math.floor(e56Var.getMeasuredWidth() * 0.5d);
            iwaVar = new iwa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(e56Var.getMeasuredHeight() * 0.5d);
            iwaVar = new iwa(f * floor2, floor2);
        }
        iwa iwaVar2 = iwaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = iwaVar2.a;
            iwaVar2.a = iwaVar2.b;
            iwaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        mi8 mi8Var = new mi8(context, V, iwaVar2, str, intValue);
        mi8Var.setDelegate(this);
        e56Var.addView(mi8Var);
        if (z) {
            l0(mi8Var);
            n0(mi8Var, true);
        }
        return mi8Var;
    }

    public final defpackage.a56 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k56.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):a56");
    }

    public final yvb Z(boolean z) {
        ((zk8) this).U1.h0.isFocusable();
        iwa paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        yvb yvbVar = new yvb(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.l1, this.v0);
        float f = paintingSize.a / 9.0f;
        o46 o46Var = new o46(this, (byte) 3);
        yvbVar.y0 = (int) (0.5f * f);
        yvbVar.z0 = (int) (f * 2.0f);
        yvbVar.A0 = o46Var;
        float f2 = x0.x;
        e56 e56Var = this.A0;
        if (f2 == e56Var.getMeasuredWidth() / 2.0f) {
            yvbVar.setStickyX(2);
        }
        if (x0.y == e56Var.getMeasuredHeight() / 2.0f) {
            yvbVar.setStickyY(2);
        }
        yvbVar.setDelegate(this);
        yvbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.q1;
        yvbVar.setTypeface(rf8.e(i).j);
        yvbVar.setType(rf8.e(i).h);
        e56Var.addView(yvbVar, j3f.c(-2.0f, -2));
        lu6 lu6Var = this.i0;
        if (lu6Var != null) {
            yvbVar.j(1.0f / lu6Var.c);
            yvbVar.f(-(lu6Var.k + lu6Var.d));
        }
        if (z) {
            l0(yvbVar);
            yvbVar.q();
            n0(yvbVar, false);
            yvbVar.getFocusedView().requestFocus();
            bm.H3(yvbVar.getFocusedView());
            this.u0 = true;
            int i2 = rf8.e(i).g;
            a48 a48Var = this.V0;
            a48Var.d(i2, true);
            a48Var.setOutlineType(rf8.e(i).h);
        }
        return yvbVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        h74 h74Var = this.t0;
        if ((h74Var instanceof yvb) && !this.u0) {
            yvb yvbVar = (yvb) h74Var;
            if (yvbVar instanceof yd1) {
                yd1 yd1Var = (yd1) yvbVar;
                yd1Var.z();
                if (yd1Var.E0 == null) {
                    return;
                }
            }
            this.u0 = true;
            yvbVar.q();
            View focusedView = yvbVar.getFocusedView();
            focusedView.requestFocus();
            bm.H3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A8));
        hashSet.add(Integer.valueOf(eyb.b5));
        hashSet.add(Integer.valueOf(eyb.d5));
        hashSet.add(Integer.valueOf(eyb.l5));
        hashSet.add(Integer.valueOf(eyb.tf));
        hashSet.add(Integer.valueOf(eyb.wf));
        hashSet.add(Integer.valueOf(eyb.zf));
        hashSet.add(Integer.valueOf(eyb.Df));
        hashSet.add(Integer.valueOf(eyb.yf));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.vi));
        hashSet.add(Integer.valueOf(eyb.oi));
        hashSet.add(Integer.valueOf(eyb.ni));
        hashSet.add(Integer.valueOf(eyb.pi));
        hashSet.add(Integer.valueOf(eyb.qi));
        hashSet.add(Integer.valueOf(eyb.vf));
        hashSet.add(Integer.valueOf(eyb.uf));
        hashSet.add(Integer.valueOf(eyb.U6));
        hashSet.add(Integer.valueOf(eyb.g7));
        hashSet.add(Integer.valueOf(eyb.f7));
        hashSet.add(Integer.valueOf(eyb.h7));
        hashSet.add(Integer.valueOf(eyb.X5));
        hashSet.add(Integer.valueOf(eyb.X6));
    }

    @Override
    public final void b() {
        setTextType((this.v0 + 1) % 4);
    }

    public final int[] b0(h74 h74Var) {
        float[] fArr = this.I1;
        fArr[0] = h74Var.getWidth() / 2.0f;
        fArr[1] = h74Var.getHeight() / 2.0f;
        h74Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + h74Var.getLeft();
        fArr[1] = fArr[1] + h74Var.getTop();
        ViewParent parent = h74Var.getParent();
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
        int[] iArr = this.J1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = bm.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.A0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) dt8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        h74 h74Var = this.t0;
        if (h74Var instanceof yvb) {
            q0((yvb) h74Var, i);
            rf8 e = rf8.e(this.q1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        if (this.L1) {
            t0(0);
        }
        if (z) {
            p54 p54Var = this.K1;
            if (p54Var != null && p54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.K1.getMeasuredHeight());
                ofFloat.addUpdateListener(new p46(this, (byte) 0));
                this.N1 = true;
                ofFloat.addListener(new b56(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            d0();
        }
    }

    public final void d0() {
        p54 p54Var;
        e46 e46Var;
        if (this.O1 > 0 && (e46Var = ((zk8) this).U1.L1) != null) {
            e46Var.a();
        }
        if (!this.L1 && (p54Var = this.K1) != null && p54Var.getVisibility() != 8) {
            this.K1.setVisibility(8);
        }
        this.O1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e56 e56Var;
        yvb yvbVar;
        String str;
        if (i == sv7.H5 && (e56Var = this.A0) != null) {
            for (int i3 = 0; i3 < e56Var.getChildCount(); i3++) {
                View childAt = e56Var.getChildAt(i3);
                if ((childAt instanceof yvb) && (str = (yvbVar = (yvb) childAt).C0) != null) {
                    yvbVar.setTypeface(str);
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
        lu6 lu6Var;
        b6 b6Var;
        int i = 0;
        e56 e56Var = this.A0;
        if (view == e56Var) {
            float d = this.E1.d(this.x1);
            if (d > 0.0f) {
                int p1 = eyb.p1(d, 1090519039);
                Paint paint = this.F1;
                paint.setShadowLayer(bm.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(e56Var.getX(), e56Var.getY());
                canvas.scale(e56Var.getScaleX(), e56Var.getScaleY(), e56Var.getWidth() / 2.0f, e56Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, e56Var.getWidth(), e56Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, e56Var.getWidth(), e56Var.getHeight(), this.G1);
                canvas.restore();
            }
        }
        if ((view == this.x0 || view == this.y0 || ((view == e56Var && e56Var.getClipChildren()) || (view == (b6Var = this.z0) && b6Var.getClipChildren()))) && (lu6Var = this.i0) != null) {
            canvas.save();
            if (!this.w0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = lu6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * lu6Var.e)) / lu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * lu6Var.f)) / lu6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.m0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.O1) - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + i + this.n0;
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
        Bitmap bitmap = this.f0;
        x43 x43Var = null;
        try {
            try {
                hb4 hb4Var = new hb4(getContext());
                hb4Var.g(1);
                hb4Var.f(1);
                hb4Var.b = false;
                ib4 a = hb4Var.a();
                if (!a.c.k()) {
                    if (o21.a) {
                        cg4.d("face detection is not operational");
                    }
                } else {
                    lp3 lp3Var = new lp3((byte) 4);
                    ae0 ae0Var = (ae0) lp3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    lp3Var.d = bitmap;
                    ae0Var.a = width;
                    ae0Var.b = height;
                    ae0Var.c = getFrameRotation();
                    if (((ByteBuffer) lp3Var.c) == null && ((Bitmap) lp3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(lp3Var);
                        ArrayList arrayList = new ArrayList();
                        iwa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            gb4 gb4Var = (gb4) h.get(h.keyAt(i));
                            int i2 = this.P0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            gh8 gh8Var = new gh8(gb4Var, bitmap, paintingSize, z);
                            if (gh8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(gh8Var);
                            }
                        }
                        this.O0 = arrayList;
                    } catch (Throwable th) {
                        cg4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                cg4.g(e, true);
                if (0 != 0) {
                    x43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                x43Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        rf8 rf8Var = this.w1;
        rf8Var.h(intValue, true);
        rf8Var.g();
        setNewColor(num.intValue());
        int d = rf8Var.d();
        f56 f56Var = this.h1;
        f56Var.setSelectedColorIndex(d);
        f56Var.getAdapter().f();
    }

    public final void g0(Integer num) {
        setNewColor(num.intValue());
        s0(false);
    }

    public int getAdditionalBottom() {
        return bm.M(24.0f);
    }

    public int getAdditionalTop() {
        return bm.M(48.0f);
    }

    public View getCancelView() {
        return this.b0;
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
        lu6 lu6Var = this.i0;
        if (lu6Var != null) {
            return lu6Var.d + lu6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.c0;
    }

    public long getLcm() {
        return this.Q0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        bn[] bnVarArr;
        e56 e56Var = this.A0;
        int childCount = e56Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = e56Var.getChildAt(i);
            if (childAt instanceof udb) {
                TLRPC.Document sticker = ((udb) childAt).getSticker();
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
            } else if (childAt instanceof yvb) {
                CharSequence text = ((yvb) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.q1, bnVar.getDocumentId());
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
        return this.d0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public pj9 getRenderView() {
        return this.x0;
    }

    public float getSelectedEntityBottom() {
        h74 h74Var = this.t0;
        e56 e56Var = this.A0;
        if (h74Var == null) {
            return getY() + e56Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        h74Var.getLocationInWindow(iArr);
        return (e56Var.getScaleY() * this.t0.getHeight()) + iArr[1];
    }

    public nxb getThanosEffect() {
        if (!nxb.c()) {
            return null;
        }
        if (this.B0 == null) {
            nxb nxbVar = new nxb(getContext(), new o46(this, (byte) 0));
            this.B0 = nxbVar;
            addView(nxbVar);
        }
        return this.B0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.t0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        d56 d56Var = this.x0;
        float translationX = ((x - d56Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / d56Var.getScaleX();
        float y = ((((motionEvent.getY() - d56Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + bm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / d56Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-d56Var.getRotation());
        double d2 = y;
        float measuredWidth = (d56Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (d56Var.getMeasuredHeight() / 2.0f) + ((float) dt8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        d56Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        udb udbVar;
        h74 h74Var = this.t0;
        if (h74Var != null) {
            PointF x0 = x0(h74Var);
            h74 h74Var2 = this.t0;
            boolean z = h74Var2 instanceof udb;
            e56 e56Var = this.A0;
            if (z) {
                udb udbVar2 = new udb(getContext(), (udb) this.t0, x0);
                udbVar2.setDelegate(this);
                e56Var.addView(udbVar2);
                udbVar = udbVar2;
            } else if (h74Var2 instanceof yvb) {
                yvb yvbVar = new yvb(getContext(), (yvb) this.t0, x0);
                yvbVar.setDelegate(this);
                yvbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                e56Var.addView(yvbVar, j3f.c(-2.0f, -2));
                udbVar = yvbVar;
            } else {
                udbVar = null;
            }
            l0(udbVar);
            n0(udbVar, true);
        }
        o8 o8Var = this.s1;
        if (o8Var != null && o8Var.isShowing()) {
            this.s1.d(true);
        }
    }

    @Override
    public final boolean i(h74 h74Var) {
        return n0(h74Var, true);
    }

    public final void i0(boolean z) {
        int i;
        int i2;
        if (this.H0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.M0.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.D0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.C0.setLayerType(i3, null);
        }
    }

    public final boolean j0() {
        if (this.m1) {
            s0(false);
            return true;
        } else if (this.L1) {
            c0(true);
            return true;
        } else if (!this.u0) {
            return false;
        } else {
            n0(null, true);
            return true;
        }
    }

    public abstract void k0(boolean z);

    public final void l0(h74 h74Var) {
        if (h74Var == null) {
            return;
        }
        this.g0.b(h74Var.getUUID(), new v46(this, h74Var, (byte) 0));
    }

    public final void m0(h74 h74Var) {
        h74 h74Var2 = this.t0;
        if (h74Var == h74Var2 && h74Var2 != null) {
            h74Var2.l(h74Var2.o0, false);
            this.t0 = null;
            if (h74Var instanceof yvb) {
                ValueAnimator valueAnimator = this.K0;
                if (valueAnimator != null && this.I0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.A0.removeView(h74Var);
        if (h74Var != null) {
            UUID uuid = h74Var.getUUID();
            ijc ijcVar = this.g0;
            ijcVar.b.remove(uuid);
            ijcVar.c.remove(uuid);
            bm.f3(new fub(ijcVar, (byte) 25));
        }
        v58 v58Var = this.M0;
        pd3 pd3Var = this.N0;
        v58Var.setValueOverride(pd3Var);
        v58Var.setShowPreview(true);
        float f = pd3Var.get();
        nqb nqbVar = this.l1;
        nqbVar.c = f;
        o0(nqbVar, null);
    }

    public final boolean n0(h74 h74Var, boolean z) {
        k56 k56Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = h74Var instanceof yvb;
        if (z3 && ((i2 = this.I0) != -1 ? i2 != 2 : this.H0 != 2)) {
            ValueAnimator valueAnimator = this.K0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.m1) {
                s0(false);
            }
            y0(2);
        }
        if (z3 && z) {
            yvb yvbVar = (yvb) h74Var;
            int gravity = yvbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            a48 a48Var = this.V0;
            a48Var.setAlignment(i);
            a48Var.setTypeface(yvbVar.getTypeface().a);
            a48Var.e(yvbVar.getType(), true);
            this.E0.invalidate();
        }
        h74 h74Var2 = this.t0;
        if (h74Var2 != null) {
            if (h74Var2 == h74Var) {
                boolean z4 = this.u0;
                if (!z4 && (h74Var2 instanceof yd1) && !h74Var.f0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(h74Var2);
                    u0(new v46(this, h74Var2, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
                    return true;
                } else {
                    if (h74Var2 instanceof yvb) {
                        bm.H3(((yvb) h74Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            k56Var = this;
            h74Var2.l(h74Var2.o0, false);
            h74 h74Var3 = k56Var.t0;
            if (h74Var3 instanceof yvb) {
                ((yvb) h74Var3).r();
                if (!z3) {
                    k56Var.u0 = false;
                    bm.w1(((yvb) k56Var.t0).getFocusedView());
                    k56Var.c0(false);
                }
            }
            z2 = true;
        } else {
            k56Var = this;
            z2 = false;
        }
        h74 h74Var4 = k56Var.t0;
        k56Var.t0 = h74Var;
        if ((h74Var4 instanceof yvb) && TextUtils.isEmpty(((yvb) h74Var4).getText()) && !(h74Var4 instanceof yd1)) {
            k56Var.m0(h74Var4);
        }
        h74 h74Var5 = k56Var.t0;
        pd3 pd3Var = k56Var.N0;
        nqb nqbVar = k56Var.l1;
        v58 v58Var = k56Var.M0;
        if (h74Var5 != null) {
            b6 b6Var = k56Var.z0;
            h74Var5.o0 = b6Var;
            h74Var5.l(b6Var, true);
            k56Var.A0.bringChildToFront(k56Var.t0);
            h74 h74Var6 = k56Var.t0;
            if (h74Var6 instanceof yvb) {
                yvb yvbVar2 = (yvb) h74Var6;
                yvbVar2.B0 = false;
                yvbVar2.getSwatch().c = nqbVar.c;
                k56Var.o0(yvbVar2.getSwatch(), null);
                k56Var.setTextWeightRange(yvbVar2);
                v58Var.setValueOverride(new x46(yvbVar2, (int) (k56Var.s0.a / 9.0f), (byte) 0));
                v58Var.setShowPreview(false);
                return true;
            }
            v58Var.setValueOverride(pd3Var);
            v58Var.setShowPreview(true);
            nqbVar.c = pd3Var.get();
            k56Var.o0(nqbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = k56Var.K0;
        if (valueAnimator2 != null && k56Var.I0 != 0) {
            valueAnimator2.cancel();
        }
        if (k56Var.m1) {
            k56Var.s0(false);
        }
        k56Var.y0(0);
        v58Var.setValueOverride(pd3Var);
        v58Var.setShowPreview(true);
        nqbVar.c = pd3Var.get();
        k56Var.o0(nqbVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(nqb nqbVar, Integer num) {
        nqb nqbVar2 = this.l1;
        if (nqbVar2 != nqbVar) {
            nqbVar2.a = nqbVar.a;
            nqbVar2.b = nqbVar.b;
            nqbVar2.c = nqbVar.c;
            int i = this.q1;
            rf8.e(i).h(nqbVar.a, true);
            rf8.e(i).j(nqbVar.c);
        }
        int i2 = nqbVar.a;
        d56 d56Var = this.x0;
        d56Var.setColor(i2);
        d56Var.setBrushSize(nqbVar.c);
        int i3 = nqbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new f64(this, num, i3, (byte) 2));
            duration.start();
        } else {
            g56 g56Var = this.D0;
            if (g56Var != null) {
                g56Var.invalidate();
            }
        }
        h74 h74Var = this.t0;
        if ((h74Var instanceof yvb) && !this.z1) {
            ((yvb) h74Var).setSwatch(new nqb(nqbVar.b, nqbVar.c, nqbVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.e().b(this, sv7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        td1 td1Var = this.A1;
        if (td1Var != null) {
            td1Var.f(null);
            ud1 ud1Var = td1Var.c;
            if (ud1Var != null) {
                ud1Var.e();
                td1Var.c = null;
            }
            td1Var.a.l(false);
        }
        super.onDetachedFromWindow();
        sv7.e().n(this, sv7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int J;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.K1 != null) {
            if (bm.R1()) {
                J = i6 - this.K1.getMeasuredHeight();
            } else {
                J = (J() + i6) - this.K1.getMeasuredHeight();
            }
            p54 p54Var = this.K1;
            p54Var.layout(0, J, p54Var.getMeasuredWidth(), this.K1.getMeasuredHeight() + J);
        }
        if (!this.w0) {
            i7 = bm.m;
        }
        d56 d56Var = this.x0;
        int ceil = (int) Math.ceil((i5 - d56Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + qs9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - bm.M(48.0f)) - d56Var.getMeasuredHeight()) / 2, i7);
        d56Var.layout(ceil, additionalTop, d56Var.getMeasuredWidth() + ceil, d56Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.y0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = d56Var.getMeasuredWidth();
        e56 e56Var = this.A0;
        int measuredWidth2 = ((measuredWidth - e56Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((d56Var.getMeasuredHeight() - e56Var.getMeasuredHeight()) / 2) + additionalTop;
        e56Var.layout(measuredWidth2, measuredHeight, e56Var.getMeasuredWidth() + measuredWidth2, e56Var.getMeasuredHeight() + measuredHeight);
        nxb nxbVar = this.B0;
        if (nxbVar != null) {
            nxbVar.layout(measuredWidth2, measuredHeight, e56Var.getMeasuredWidth() + measuredWidth2, e56Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.z0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        od1 od1Var;
        this.q0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((bm.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - bm.M(48.0f);
        Bitmap bitmap = this.e0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - bm.M(48.0f);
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
        this.x0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.y0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.s0.a;
        this.r0 = f4;
        e56 e56Var = this.A0;
        e56Var.setScaleX(f4);
        e56Var.setScaleY(this.r0);
        e56Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
        nxb nxbVar = this.B0;
        if (nxbVar != null) {
            nxbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
            this.B0.setScaleX(this.r0);
            this.B0.setScaleY(this.r0);
        }
        z0();
        this.z0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.D0, i, i2);
        measureChild(this.M0, i, i2);
        td1 td1Var = this.A1;
        if (td1Var != null && (od1Var = td1Var.e) != null) {
            od1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.F0, i, i2);
        measureChild(this.E0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.O1), 1073741824));
        FrameLayout frameLayout = this.C0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), bm.M(12.0f) + bm.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.q0 = false;
        if (bm.M(20.0f) >= 0 && !this.L1 && !this.N1) {
            this.q0 = true;
            d0();
            this.q0 = false;
        }
        if (bm.M(20.0f) < 0) {
            d0();
        }
        p54 p54Var = this.K1;
        if (p54Var != null) {
            measureChild(p54Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.u0;
    }

    public final void p0(float f) {
        this.d0 = f;
        this.C0.setTranslationY(-f);
        this.D0.setTranslationY(f);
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
        this.j0 = f;
        this.o0 = f4;
        this.p0 = f5;
        this.k0 = f2;
        this.l0 = f3;
        this.m0 = f2;
        float f13 = f3 + 0.0f;
        this.n0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.A0;
            } else if (i == 1) {
                view = this.z0;
            } else if (i == 2) {
                view = this.x0;
            } else {
                view = this.y0;
            }
            lu6 lu6Var = this.i0;
            if (lu6Var != null) {
                float f14 = lu6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = lu6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (lu6Var.e * f11)), f5 / ((int) (lu6Var.f * f12)));
                    f7 = f14 * max;
                    float B = l4c.B(lu6Var.a, measuredWidth, f, max);
                    float f15 = lu6Var.c;
                    f8 = (B * f15) + f2;
                    f6 = 1.0f;
                    f9 = (lu6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = lu6Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.r0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.O1) / 2.0f) + f9;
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
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(e21 e21Var) {
        boolean z = e21Var instanceof y11;
        v58 v58Var = this.M0;
        if (!z && !(e21Var instanceof a21)) {
            v58Var.b(0.05f, 1.0f);
        } else {
            v58Var.b(0.4f, 1.75f);
        }
        v58Var.setDrawCenter(!(e21Var instanceof d21));
        d56 d56Var = this.x0;
        if (d56Var.getCurrentBrush() instanceof d21) {
            this.L0 = true;
        }
        d56Var.setBrush(e21Var);
        nqb nqbVar = this.l1;
        int i = nqbVar.a;
        nqbVar.a = rf8.e(this.q1).c();
        nqbVar.c = this.N0.get();
        o0(nqbVar, Integer.valueOf(i));
        this.y0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.m1 != z) {
            this.m1 = z;
            nza nzaVar = this.n1;
            if (nzaVar != null) {
                nzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            nza nzaVar2 = new nza(new vo4(f));
            this.n1 = nzaVar2;
            oza ozaVar = new oza();
            if (!z) {
                f2 = 0.0f;
            }
            ozaVar.i = f2;
            ozaVar.b(1250.0f);
            ozaVar.a(1.0f);
            nzaVar2.m = ozaVar;
            if (!this.M1 && !this.L1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.D0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.n1.b(new rv3() {
                @Override
                public final void a(nza nzaVar3, float f3, float f4) {
                    int i;
                    k56 k56Var = k56.this;
                    g56 g56Var = k56Var.D0;
                    float f5 = f3 / 1000.0f;
                    k56Var.o1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(k56Var.o1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(k56Var.o1, 0.25f) / 0.25f));
                    f56 f56Var = k56Var.h1;
                    float f7 = k56Var.o1;
                    boolean z3 = z;
                    f56Var.I1(z3, f7);
                    k56Var.c0.setProgress(k56Var.o1);
                    k56Var.b0.setProgress(k56Var.o1);
                    k56Var.G0.setTranslationY(bm.M(32.0f) * k56Var.o1);
                    if (zArr[0]) {
                        float f8 = k56Var.o1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = bm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        g56Var.setTranslationY(translationY - (M * i));
                    }
                    g56Var.invalidate();
                    if (viewGroup == k56Var.V0) {
                        k56Var.E0.invalidate();
                    }
                }
            });
            this.n1.a(new s46(this, z, (byte) 1));
            this.n1.h();
            if (z) {
                f56 f56Var = this.h1;
                f56Var.setVisibility(0);
                f56Var.setSelectedColorIndex(rf8.e(this.q1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(rm0 rm0Var) {
        rm0Var.r(bm.M(4.0f));
        this.H1 = rm0Var;
    }

    public void setDrawShadow(boolean z) {
        this.x1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.H0 == 0) {
            this.M0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.v1 = runnable;
    }

    @Override
    public final void t() {
        e46 e46Var;
        if (!this.M1 && !this.L1) {
            Z(true);
            return;
        }
        boolean z = this.L1;
        if (z && (e46Var = ((zk8) this).U1.L1) != null) {
            e46Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            h74 h74Var = this.t0;
            if (h74Var instanceof yvb) {
                bm.H3(((yvb) h74Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        a48 a48Var = this.V0;
        if (i == 1) {
            p54 p54Var = this.K1;
            if (p54Var != null && p54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p54 p54Var2 = this.K1;
            if (p54Var2 != null && p54Var2.d1 != glc.t0) {
                removeView(p54Var2);
                p54Var2 = null;
                this.K1 = null;
            }
            if (p54Var2 == null) {
                p54 p54Var3 = new p54(null, true, false, false, getContext(), false, null, null, true, this.r1, false, false);
                this.K1 = p54Var3;
                p54Var3.V0 = true;
                p54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.K1.setForseMultiwindowLayout(true);
                }
                this.K1.setDelegate(new c56(this));
                addView(this.K1);
            }
            this.K1.setVisibility(0);
            this.L1 = true;
            p54 p54Var4 = this.K1;
            if (this.P1 <= 0) {
                if (bm.R1()) {
                    this.P1 = bm.M(150.0f);
                } else {
                    this.P1 = mj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.Q1;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.Q1 = i2;
                } else {
                    i2 = mj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.Q1 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.P1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p54Var4.getLayoutParams();
            layoutParams.height = i2;
            p54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                h74 h74Var = this.t0;
                if (h74Var instanceof yvb) {
                    bm.w1(((yvb) h74Var).getEditText());
                }
            }
            this.O1 = i2;
            requestLayout();
            e46 e46Var = ((zk8) this).U1.L1;
            if (e46Var != null) {
                e46Var.a();
            }
            p02 emojiButton = a48Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            getHeight();
            if (!z && !this.M1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O1, 0.0f);
                ofFloat.addUpdateListener(new p46(this, (byte) 1));
                ofFloat.addListener(new b56(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        p02 emojiButton2 = a48Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(n02.e, true);
        }
        p54 p54Var5 = this.K1;
        if (p54Var5 != null) {
            this.L1 = false;
            if (bm.D || bm.E) {
                p54Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.O1 = 0;
        }
        e46 e46Var2 = ((zk8) this).U1.L1;
        if (e46Var2 != null) {
            e46Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = bm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.A0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) dt8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, k56 k56Var, int i, int i2, int i3) {
        o8 o8Var = this.s1;
        if (o8Var != null && o8Var.isShowing()) {
            this.s1.d(true);
            return;
        }
        if (this.t1 == null) {
            this.u1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.r1);
            this.t1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.t1.setBackgroundColor(-14145495);
            this.t1.setOnTouchListener(new c7(this, (byte) 8));
            this.t1.setDispatchKeyEventListener(new r46(this));
            this.t1.setShownFromBottom(true);
        }
        this.t1.d();
        runnable.run();
        if (this.s1 == null) {
            o8 o8Var2 = new o8(this.t1, -2, -2);
            this.s1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.s1.setOutsideTouchable(true);
            this.s1.setClippingEnabled(true);
            this.s1.setInputMethodMode(2);
            this.s1.setSoftInputMode(0);
            this.s1.getContentView().setFocusableInTouchMode(true);
            this.s1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.t1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
        this.s1.setFocusable(true);
        this.s1.showAtLocation(k56Var, i, i2 - (this.t1.getMeasuredWidth() / 2), i3 - this.t1.getMeasuredHeight());
        o8.i(this.t1);
    }

    @Override
    public final void updateColors() {
        this.p1.setColor(-15132391);
    }

    @Override
    public final int[] v(h74 h74Var) {
        return b0(h74Var);
    }

    public final void v0(boolean z) {
        float f;
        if (this.f1 != z) {
            this.f1 = z;
            nza nzaVar = this.g1;
            if (nzaVar != null) {
                nzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            nza nzaVar2 = new nza(new vo4(f));
            this.g1 = nzaVar2;
            oza ozaVar = new oza();
            if (!z) {
                f2 = 0.0f;
            }
            ozaVar.i = f2;
            ozaVar.b(1250.0f);
            ozaVar.a(1.0f);
            nzaVar2.m = ozaVar;
            if (z) {
                m48 m48Var = this.W0;
                m48Var.setAlpha(0.0f);
                m48Var.setVisibility(0);
            }
            this.g1.b(new p20(this, (byte) 5));
            this.g1.a(new s46(this, z, (byte) 0));
            this.g1.h();
        }
    }

    @Override
    public final rf8 w() {
        return rf8.e(this.q1);
    }

    public final void w0() {
        td1 td1Var = this.A1;
        if (td1Var != null) {
            td1Var.b.f();
            ud1 ud1Var = td1Var.c;
            if (ud1Var != null) {
                ud1Var.e();
                td1Var.c = null;
            }
        }
        this.x0.h();
        this.A0.setVisibility(8);
        this.z0.setVisibility(8);
        this.h0.postRunnable(new fp3((byte) 19));
    }

    public final PointF x0(h74 h74Var) {
        float f = 200.0f;
        lu6 lu6Var = this.i0;
        if (lu6Var != null) {
            f = 200.0f / lu6Var.c;
        }
        if (h74Var != null) {
            PointF position = h74Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (lu6Var != null) {
            f2 = 100.0f / lu6Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                e56 e56Var = this.A0;
                if (i >= e56Var.getChildCount()) {
                    break;
                }
                View childAt = e56Var.getChildAt(i);
                if (childAt instanceof h74) {
                    PointF position2 = ((h74) childAt).getPosition();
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
        if (this.H0 != i && this.I0 != i) {
            ValueAnimator valueAnimator = this.K0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.H0;
            ViewGroup viewGroup3 = this.V0;
            ViewGroup viewGroup4 = this.U0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.I0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.q1;
            rf8 e = rf8.e(i3);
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
            int c = rf8.e(i3).c();
            nqb nqbVar = this.l1;
            nqbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.z1 = z2;
            o0(nqbVar, null);
            this.z1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.K0 = duration;
            duration.setInterpolator(f73.f);
            this.K0.addUpdateListener(new hl(this, viewGroup, viewGroup2, (byte) 2));
            this.K0.addListener(new mr1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.K0.start();
        }
    }

    @Override
    public final void z() {
        u0(new o46(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            e56 e56Var = this.A0;
            if (i < e56Var.getChildCount()) {
                View childAt = e56Var.getChildAt(i);
                if (childAt != this.t0) {
                    if (childAt instanceof h74) {
                        h74 h74Var = (h74) childAt;
                        if (!h74Var.n0 && h74Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((h74) childAt).m();
                i++;
            } else {
                return;
            }
        }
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
