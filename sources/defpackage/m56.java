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
public abstract class m56 extends qwa implements f48, f74, a48, owa, qv7 {
    public final g56 A0;
    public final td1 A1;
    public pxb B0;
    public a56 B1;
    public final FrameLayout C0;
    public final w64 C1;
    public final i56 D0;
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
    public final x58 M0;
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
    public final g48 U0;
    public final c48 V0;
    public final o48 W0;
    public final ImageView X0;
    public final LinearLayout Y0;
    public final TextView Z0;
    public final TextView a1;
    public final s38 b0;
    public final TextView b1;
    public final x38 c0;
    public final Paint c1;
    public float d0;
    public final Paint d1;
    public final Bitmap e0;
    public float e1;
    public final Bitmap f0;
    public boolean f1;
    public final kjc g0;
    public pza g1;
    public final ur3 h0;
    public final h56 h1;
    public final nu6 i0;
    public final Paint i1;
    public float j0;
    public final Paint j1;
    public float k0;
    public final Paint k1;
    public float l0;
    public final pqb l1;
    public float m0;
    public boolean m1;
    public float n0;
    public pza n1;
    public float o0;
    public float o1;
    public float p0;
    public final Paint p1;
    public boolean q0;
    public final int q1;
    public float r0;
    public final n46 r1;
    public kwa s0;
    public o8 s1;
    public h74 t0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout t1;
    public boolean u0;
    public Rect u1;
    public int v0;
    public Runnable v1;
    public final boolean w0;
    public final tf8 w1;
    public final f56 x0;
    public boolean x1;
    public final wb y0;
    public float y1;
    public final b6 z0;
    public boolean z1;

    public m56(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, nu6 nu6Var, ri8 ri8Var, final cyb cybVar) {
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
        final bl8 bl8Var = (bl8) this;
        this.N0 = new pd3(bl8Var, (byte) 17);
        byte b = 1;
        this.c1 = new Paint(1);
        this.d1 = new Paint(1);
        this.i1 = new Paint(1);
        this.j1 = new Paint(1);
        this.k1 = new Paint(1);
        pqb pqbVar = new pqb(1.0f, 0.016773745f, -1);
        this.l1 = pqbVar;
        this.p1 = new Paint(1);
        w64 w64Var = new w64(bl8Var);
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
        new ex3(bl8Var, (byte) 20);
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
            td1Var.d = new ra5(bl8Var, (byte) 29);
        }
        this.r1 = new cyb() {
            @Override
            public final boolean a() {
                return gyb.I.o();
            }

            @Override
            public final ColorFilter b() {
                return gyb.p3;
            }

            @Override
            public final Paint c(String str) {
                return gyb.U0(str);
            }

            @Override
            public final yha d() {
                return gyb.X;
            }

            @Override
            public final boolean e() {
                return joa.C0;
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
                if (i5 == gyb.A8) {
                    return -14145495;
                }
                if (i5 != gyb.y8) {
                    if (i5 == gyb.b5) {
                        return -14737633;
                    }
                    if (i5 == gyb.d5) {
                        return -592138;
                    }
                    if (i5 == gyb.l5) {
                        return -8553091;
                    }
                    if (i5 != gyb.tf) {
                        if (i5 == gyb.wf) {
                            return -1610612736;
                        }
                        if (i5 == gyb.zf || i5 == gyb.Df || i5 == gyb.yf) {
                            return -9539985;
                        }
                        if (i5 != gyb.A6) {
                            int i6 = gyb.vi;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == gyb.c6) {
                                return 536870911;
                            }
                            if (i5 != gyb.oi && i5 != gyb.ni && i5 != gyb.pi) {
                                if (i5 == gyb.qi) {
                                    return 352321535;
                                }
                                if (i5 != gyb.vf && i5 != i6) {
                                    if (i5 == gyb.uf) {
                                        return 780633991;
                                    }
                                    if (i5 == gyb.U6) {
                                        return -15921907;
                                    }
                                    if (i5 == gyb.g7) {
                                        return -12500671;
                                    }
                                    if (i5 == gyb.f7) {
                                        return -13133079;
                                    }
                                    if (i5 == gyb.h7) {
                                        return -1;
                                    }
                                    if (i5 == gyb.X5) {
                                        return -15198183;
                                    }
                                    if (i5 == gyb.X6) {
                                        return -16777216;
                                    }
                                    cyb cybVar2 = cyb.this;
                                    if (cybVar2 != null) {
                                        return cybVar2.i(i5);
                                    }
                                    return gyb.v0(null, i5, false);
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
            public final cyb h() {
                return this;
            }

            @Override
            public final void j(int i5, int i6) {
            }
        };
        this.i0 = nu6Var;
        this.w0 = context instanceof BubbleActivity;
        tf8 e = tf8.e(i);
        this.w1 = e;
        e.i(0, true);
        pqbVar.a = e.c();
        pqbVar.c = e.i;
        ur3 ur3Var = new ur3("Paint", true);
        this.h0 = ur3Var;
        this.e0 = bitmap;
        this.f0 = bitmap2;
        this.P0 = i2;
        kjc kjcVar = new kjc();
        this.g0 = kjcVar;
        kjcVar.a = new c65(bl8Var, (byte) 16);
        f56 f56Var = new f56(bl8Var, context, new e68(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.x0 = f56Var;
        f56Var.setDelegate(new yt4(bl8Var, ri8Var, false, (byte) 5));
        f56Var.setUndoStore(kjcVar);
        f56Var.setQueue(ur3Var);
        f56Var.setVisibility(4);
        addView(f56Var, l3f.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, bl8Var);
        this.y0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, l3f.e(-1, -1, 51));
        g56 g56Var = new g56(bl8Var, context, new xl4(bl8Var, (byte) 13));
        this.A0 = g56Var;
        addView(g56Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i5 = 0;
            yd1 yd1Var2 = null;
            while (i5 < size) {
                zoc zocVar = (zoc) arrayList2.get(i5);
                byte b3 = zocVar.a;
                if (b3 == 0) {
                    ?? Y = Y(zocVar.C, zocVar.B, z2);
                    if ((zocVar.b & b2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = zocVar.q;
                    layoutParams.height = zocVar.r;
                    i3 = size;
                    i4 = i5;
                    yd1Var = Y;
                } else if (b3 == 11) {
                    if (yd1Var2 != null) {
                        i4 = i5;
                        i3 = size;
                        yd1Var2.u(zocVar.V, zocVar.W, zocVar.j, zocVar.X);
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
                        W.setType(zocVar.b);
                        W.setTypeface(zocVar.n);
                        W.setBaseFontSize(zocVar.m);
                        q0(W, zocVar.p);
                        pqb swatch = W.getSwatch();
                        swatch.a = zocVar.l;
                        W.setSwatch(swatch);
                        W.u(zocVar.V, zocVar.W, zocVar.j, zocVar.X);
                        yd1Var2 = W;
                        yd1Var = W;
                    }
                } else {
                    i3 = size;
                    i4 = i5;
                    if (b3 == b) {
                        ?? Z = Z(false);
                        Z.setType(zocVar.b);
                        Z.setTypeface(zocVar.n);
                        Z.setBaseFontSize(zocVar.m);
                        SpannableString spannableString = new SpannableString(zocVar.j);
                        ArrayList arrayList3 = zocVar.k;
                        int i6 = 0;
                        for (int size2 = arrayList3.size(); i6 < size2; size2 = size2) {
                            Object obj = arrayList3.get(i6);
                            i6++;
                            yoc yocVar = (yoc) obj;
                            bn bnVar = new bn(yocVar.document_id, Z.getFontMetricsInt());
                            int i7 = yocVar.offset;
                            spannableString.setSpan(bnVar, i7, yocVar.length + i7, 33);
                        }
                        CharSequence m = ry3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (oy3VarArr = (oy3[]) ((Spanned) m).getSpans(0, m.length(), oy3.class)) != null) {
                            for (oy3 oy3Var : oy3VarArr) {
                                oy3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, zocVar.p);
                        pqb swatch2 = Z.getSwatch();
                        swatch2.a = zocVar.l;
                        Z.setSwatch(swatch2);
                        yd1Var = Z;
                    } else if (b3 == 2) {
                        ?? X = X(zocVar.j, false);
                        X.D0 = false;
                        if ((zocVar.b & 2) != 0) {
                            X.r(false);
                        }
                        if ((zocVar.b & 16) != 0) {
                            X.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                        layoutParams2.width = zocVar.q;
                        layoutParams2.height = zocVar.r;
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
                yd1Var.setX((zocVar.c * this.s0.a) - (((1.0f - zocVar.v) * zocVar.q) / 2.0f));
                yd1Var.setY((zocVar.d * this.s0.b) - (((1.0f - zocVar.v) * zocVar.r) / 2.0f));
                yd1Var.setPosition(new PointF((zocVar.q / 2.0f) + yd1Var.getX(), (zocVar.r / 2.0f) + yd1Var.getY()));
                yd1Var.setScale(zocVar.v);
                yd1Var.setRotation((float) (((-zocVar.e) / 3.141592653589793d) * 180.0d));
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
        addView(frameLayout, l3f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(gyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                bl8 bl8Var2 = bl8Var;
                switch (b4) {
                    case 0:
                        f56 f56Var2 = bl8Var2.x0;
                        if (f56Var2 != null && (f56Var2.getCurrentBrush() instanceof d21)) {
                            f56Var2.b();
                            bl8Var2.U0.setSelectedIndex(1);
                            bl8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        bl8Var2.g0.c();
                        return;
                    case 1:
                        f56 f56Var3 = bl8Var2.x0;
                        kjc kjcVar2 = bl8Var2.g0;
                        if (kjcVar2.a()) {
                            if (f56Var3 != null && (f56Var3.getCurrentBrush() instanceof d21)) {
                                f56Var3.b();
                                bl8Var2.U0.setSelectedIndex(1);
                                bl8Var2.s((e21) e21.a.get(0));
                            }
                            f56Var3.a();
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            bl8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        h74 h74Var = bl8Var2.t0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (bl8Var2.L1) {
                            bl8Var2.c0(false);
                        }
                        bl8Var2.m0(bl8Var2.t0);
                        bl8Var2.n0(null, true);
                        return;
                    default:
                        bl8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, l3f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y0 = linearLayout;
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
        linearLayout.setOnClickListener(new f20((byte) 8));
        frameLayout.addView(linearLayout, l3f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.Z0 = textView2;
        textView2.setBackground(gyb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(ki6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                bl8 bl8Var2 = bl8Var;
                switch (b4) {
                    case 0:
                        f56 f56Var2 = bl8Var2.x0;
                        if (f56Var2 != null && (f56Var2.getCurrentBrush() instanceof d21)) {
                            f56Var2.b();
                            bl8Var2.U0.setSelectedIndex(1);
                            bl8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        bl8Var2.g0.c();
                        return;
                    case 1:
                        f56 f56Var3 = bl8Var2.x0;
                        kjc kjcVar2 = bl8Var2.g0;
                        if (kjcVar2.a()) {
                            if (f56Var3 != null && (f56Var3.getCurrentBrush() instanceof d21)) {
                                f56Var3.b();
                                bl8Var2.U0.setSelectedIndex(1);
                                bl8Var2.s((e21) e21.a.get(0));
                            }
                            f56Var3.a();
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            bl8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        h74 h74Var = bl8Var2.t0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (bl8Var2.L1) {
                            bl8Var2.c0(false);
                        }
                        bl8Var2.m0(bl8Var2.t0);
                        bl8Var2.n0(null, true);
                        return;
                    default:
                        bl8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = ft8.l(frameLayout, textView2, l3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.a1 = l;
        l.setBackground(gyb.c0(822083583, 7, -1));
        l.setText(ki6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                bl8 bl8Var2 = bl8Var;
                switch (b4) {
                    case 0:
                        f56 f56Var2 = bl8Var2.x0;
                        if (f56Var2 != null && (f56Var2.getCurrentBrush() instanceof d21)) {
                            f56Var2.b();
                            bl8Var2.U0.setSelectedIndex(1);
                            bl8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        bl8Var2.g0.c();
                        return;
                    case 1:
                        f56 f56Var3 = bl8Var2.x0;
                        kjc kjcVar2 = bl8Var2.g0;
                        if (kjcVar2.a()) {
                            if (f56Var3 != null && (f56Var3.getCurrentBrush() instanceof d21)) {
                                f56Var3.b();
                                bl8Var2.U0.setSelectedIndex(1);
                                bl8Var2.s((e21) e21.a.get(0));
                            }
                            f56Var3.a();
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            bl8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        h74 h74Var = bl8Var2.t0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (bl8Var2.L1) {
                            bl8Var2.c0(false);
                        }
                        bl8Var2.m0(bl8Var2.t0);
                        bl8Var2.n0(null, true);
                        return;
                    default:
                        bl8Var2.n0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = ft8.l(frameLayout, l, l3f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.b1 = l2;
        l2.setBackground(gyb.c0(822083583, 7, -1));
        l2.setText(ki6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                bl8 bl8Var2 = bl8Var;
                switch (b4) {
                    case 0:
                        f56 f56Var2 = bl8Var2.x0;
                        if (f56Var2 != null && (f56Var2.getCurrentBrush() instanceof d21)) {
                            f56Var2.b();
                            bl8Var2.U0.setSelectedIndex(1);
                            bl8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        bl8Var2.g0.c();
                        return;
                    case 1:
                        f56 f56Var3 = bl8Var2.x0;
                        kjc kjcVar2 = bl8Var2.g0;
                        if (kjcVar2.a()) {
                            if (f56Var3 != null && (f56Var3.getCurrentBrush() instanceof d21)) {
                                f56Var3.b();
                                bl8Var2.U0.setSelectedIndex(1);
                                bl8Var2.s((e21) e21.a.get(0));
                            }
                            f56Var3.a();
                            kjcVar2.c.clear();
                            kjcVar2.b.clear();
                            bm.f3(new wrb(kjcVar2, (byte) 26));
                            bl8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        h74 h74Var = bl8Var2.t0;
                        if (h74Var instanceof awb) {
                            bm.w1(((awb) h74Var).getFocusedView());
                        }
                        if (bl8Var2.L1) {
                            bl8Var2.c0(false);
                        }
                        bl8Var2.m0(bl8Var2.t0);
                        bl8Var2.n0(null, true);
                        return;
                    default:
                        bl8Var2.n0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, l3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        i56 i56Var = new i56(bl8Var, context);
        this.D0 = i56Var;
        i56Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        i56Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(i56Var, l3f.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        g48 g48Var = new g48(context, z);
        this.U0 = g48Var;
        g48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        g48Var.setDelegate(this);
        g48Var.setSelectedIndex(1);
        i56Var.addView(g48Var, l3f.c(48.0f, -1));
        c48 c48Var = new c48(context);
        this.V0 = c48Var;
        c48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        c48Var.setVisibility(8);
        c48Var.setDelegate(this);
        c48Var.setAlignment(tf8.e(i).g);
        i56Var.addView(c48Var, l3f.c(48.0f, -1));
        kd kdVar = new kd(bl8Var, context);
        this.E0 = kdVar;
        addView(kdVar, l3f.c(-1.0f, -1));
        o48 o48Var = new o48(context);
        this.W0 = o48Var;
        o48Var.setVisibility(8);
        o48Var.setOnItemClickListener(new al4(bl8Var, (byte) 8));
        c48Var.setTypefaceListView(o48Var);
        kdVar.addView(o48Var, l3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.c1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.c1.setColor(1728053247);
        this.c1.setStrokeWidth(Math.max(2, bm.M(1.0f)));
        this.d1.setColor(gyb.u0(gyb.A8, this.r1));
        h56 h56Var = new h56(bl8Var, context);
        this.h1 = h56Var;
        h56Var.setVisibility(8);
        h56Var.setColorPalette(tf8.e(i));
        h56Var.setColorListener(new p46(bl8Var, (byte) 0));
        i56Var.addView(h56Var, l3f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        s38 s38Var = new s38(context);
        this.b0 = s38Var;
        s38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        s38Var.setBackground(gyb.c0(1090519039, 1, -1));
        i56Var.addView(s38Var, l3f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        x38 x38Var = new x38(context);
        this.c0 = x38Var;
        x38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        x38Var.setBackground(gyb.c0(1090519039, 1, -1));
        x38Var.setOnClickListener(new wx4(bl8Var, context, bitmap2, (byte) 6));
        i56Var.addView(x38Var, l3f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        x58 x58Var = new x58(context);
        this.M0 = x58Var;
        x58Var.setColorSwatch(this.l1);
        x58Var.setRenderView(this.x0);
        x58Var.setValueOverride(this.N0);
        this.l1.c = this.N0.get();
        x58Var.setOnUpdate(new f33(bl8Var, i, (byte) 19));
        addView(x58Var, l3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.F0 = frameLayout2;
        addView(frameLayout2, l3f.c(-1.0f, -1));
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

    private kwa getPaintingSize() {
        int i;
        kwa kwaVar = this.s0;
        if (kwaVar != null) {
            return kwaVar;
        }
        Bitmap bitmap = this.e0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = joa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        kwa kwaVar2 = new kwa(width, height);
        float f = i;
        kwaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        kwaVar2.b = floor;
        if (floor > f) {
            kwaVar2.b = f;
            kwaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.s0 = kwaVar2;
        return kwaVar2;
    }

    public static void q0(awb awbVar, int i) {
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

    public void setNewColor(int i) {
        pqb pqbVar = this.l1;
        int i2 = pqbVar.a;
        pqbVar.a = i;
        o0(pqbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.v0 = i;
        h74 h74Var = this.t0;
        if (h74Var instanceof awb) {
            ((awb) h74Var).setType(i);
        }
        tf8 e = tf8.e(this.q1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.V0.setOutlineType(i);
    }

    public void setTextWeightRange(h74 h74Var) {
        boolean z = h74Var instanceof yd1;
        x58 x58Var = this.M0;
        if (z) {
            x58Var.b(0.3f, 1.1f);
        } else {
            x58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.G0 = h7Var;
        h7Var.setClipToPadding(false);
        this.G0.setOrientation(0);
        this.D0.addView(this.G0, l3f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.R0 = textView;
        textView.setText(ki6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.R0;
        int i = gyb.c6;
        n46 n46Var = this.r1;
        izb.R(textView2, gyb.c0(gyb.u0(i, n46Var), 7, -1), null, izb.M(i), n46Var);
        this.R0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(bm.o());
        this.R0.setSingleLine();
        this.R0.setOnClickListener(new m46(this, (byte) 0));
        this.G0.addView(this.R0, l3f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.S0 = textView3;
        textView3.setText(ki6.M0(2131746918, null).toUpperCase());
        izb.R(this.S0, gyb.c0(gyb.u0(i, n46Var), 7, -1), null, izb.M(i), n46Var);
        this.S0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.S0.setOnClickListener(new m46(this, (byte) 1));
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(bm.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.G0.addView(this.S0, l3f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.T0 = textView4;
        textView4.setText(ki6.M0(2131746917, null).toUpperCase());
        izb.R(this.T0, gyb.c0(gyb.u0(i, n46Var), 7, -1), null, izb.M(i), n46Var);
        this.T0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.T0.setTextColor(-1);
        this.T0.setTextSize(1, 14.0f);
        this.T0.setGravity(1);
        this.T0.setTypeface(bm.o());
        this.T0.setAlpha(0.6f);
        this.T0.setSingleLine();
        this.T0.setOnClickListener(new m46(this, (byte) 4));
        this.G0.addView(this.T0, l3f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(h74 h74Var) {
        int[] b0 = b0(h74Var);
        u0(new x46(this, h74Var, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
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
                oj7.d1().edit().putInt("kbd_height_land3", this.Q1).commit();
            } else {
                this.P1 = i;
                oj7.d1().edit().putInt("kbd_height", this.P1).commit();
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
                g46 g46Var = ((bl8) this).U1.L1;
                if (g46Var != null) {
                    g46Var.a();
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
        if (h74Var instanceof awb) {
            if (((awb) h74Var).getEditText().isFocused() && i > 0) {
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
            g46 g46Var2 = ((bl8) this).U1.L1;
            if (g46Var2 != null) {
                g46Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new x46(this, (h74) view, (byte) 1)).start();
    }

    public final PointF V() {
        nu6 nu6Var;
        kwa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.i0 != null) {
            double radians = (float) Math.toRadians(-(nu6Var.k + nu6Var.d));
            float cos = (float) ((Math.cos(radians) * nu6Var.a) - (Math.sin(radians) * nu6Var.b));
            float d = (float) ft8.d(radians, nu6Var.b, Math.sin(radians) * nu6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final yd1 W() {
        ((bl8) this).U1.h0.isFocusable();
        kwa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new pqb(1.0f, this.l1.c, -1));
        float f = paintingSize.a / 9.0f;
        q46 q46Var = new q46(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = q46Var;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        yd1Var.setTypeface(tf8.e(this.q1).j);
        yd1Var.setType(3);
        td1 td1Var = this.A1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final w64 w64Var = this.C1;
            Objects.requireNonNull(w64Var);
            yd1Var.setPositionProvider(new c65(w64Var, (byte) 18));
            yd1Var.setOnEditing(new cnc() {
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
            yd1Var.setOnSeek(new cnc() {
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
        this.A0.addView(yd1Var, l3f.c(-2.0f, -2));
        q0(yd1Var, 1);
        nu6 nu6Var = this.i0;
        if (nu6Var != null) {
            yd1Var.j(1.0f / nu6Var.c);
            yd1Var.f(-(nu6Var.k + nu6Var.d));
        }
        return yd1Var;
    }

    public final oi8 X(String str, boolean z) {
        float f;
        kwa kwaVar;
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
        g56 g56Var = this.A0;
        if (i > 0) {
            float floor = (float) Math.floor(g56Var.getMeasuredWidth() * 0.5d);
            kwaVar = new kwa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(g56Var.getMeasuredHeight() * 0.5d);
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
        g56Var.addView(oi8Var);
        if (z) {
            l0(oi8Var);
            n0(oi8Var, true);
        }
        return oi8Var;
    }

    public final defpackage.c56 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m56.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):c56");
    }

    public final awb Z(boolean z) {
        ((bl8) this).U1.h0.isFocusable();
        kwa paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        awb awbVar = new awb(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.l1, this.v0);
        float f = paintingSize.a / 9.0f;
        q46 q46Var = new q46(this, (byte) 3);
        awbVar.y0 = (int) (0.5f * f);
        awbVar.z0 = (int) (f * 2.0f);
        awbVar.A0 = q46Var;
        float f2 = x0.x;
        g56 g56Var = this.A0;
        if (f2 == g56Var.getMeasuredWidth() / 2.0f) {
            awbVar.setStickyX(2);
        }
        if (x0.y == g56Var.getMeasuredHeight() / 2.0f) {
            awbVar.setStickyY(2);
        }
        awbVar.setDelegate(this);
        awbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.q1;
        awbVar.setTypeface(tf8.e(i).j);
        awbVar.setType(tf8.e(i).h);
        g56Var.addView(awbVar, l3f.c(-2.0f, -2));
        nu6 nu6Var = this.i0;
        if (nu6Var != null) {
            awbVar.j(1.0f / nu6Var.c);
            awbVar.f(-(nu6Var.k + nu6Var.d));
        }
        if (z) {
            l0(awbVar);
            awbVar.q();
            n0(awbVar, false);
            awbVar.getFocusedView().requestFocus();
            bm.H3(awbVar.getFocusedView());
            this.u0 = true;
            int i2 = tf8.e(i).g;
            c48 c48Var = this.V0;
            c48Var.d(i2, true);
            c48Var.setOutlineType(tf8.e(i).h);
        }
        return awbVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        h74 h74Var = this.t0;
        if ((h74Var instanceof awb) && !this.u0) {
            awb awbVar = (awb) h74Var;
            if (awbVar instanceof yd1) {
                yd1 yd1Var = (yd1) awbVar;
                yd1Var.z();
                if (yd1Var.E0 == null) {
                    return;
                }
            }
            this.u0 = true;
            awbVar.q();
            View focusedView = awbVar.getFocusedView();
            focusedView.requestFocus();
            bm.H3(focusedView);
        }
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
        hashSet.add(Integer.valueOf(gyb.g7));
        hashSet.add(Integer.valueOf(gyb.f7));
        hashSet.add(Integer.valueOf(gyb.h7));
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.X6));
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
        iArr[1] = (point.y / 2) + ((int) ft8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        h74 h74Var = this.t0;
        if (h74Var instanceof awb) {
            q0((awb) h74Var, i);
            tf8 e = tf8.e(this.q1);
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
                ofFloat.addUpdateListener(new r46(this, (byte) 0));
                this.N1 = true;
                ofFloat.addListener(new d56(this, (byte) 1));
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
        g46 g46Var;
        if (this.O1 > 0 && (g46Var = ((bl8) this).U1.L1) != null) {
            g46Var.a();
        }
        if (!this.L1 && (p54Var = this.K1) != null && p54Var.getVisibility() != 8) {
            this.K1.setVisibility(8);
        }
        this.O1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        g56 g56Var;
        awb awbVar;
        String str;
        if (i == uv7.H5 && (g56Var = this.A0) != null) {
            for (int i3 = 0; i3 < g56Var.getChildCount(); i3++) {
                View childAt = g56Var.getChildAt(i3);
                if ((childAt instanceof awb) && (str = (awbVar = (awb) childAt).C0) != null) {
                    awbVar.setTypeface(str);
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
        b6 b6Var;
        int i = 0;
        g56 g56Var = this.A0;
        if (view == g56Var) {
            float d = this.E1.d(this.x1);
            if (d > 0.0f) {
                int p1 = gyb.p1(d, 1090519039);
                Paint paint = this.F1;
                paint.setShadowLayer(bm.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(g56Var.getX(), g56Var.getY());
                canvas.scale(g56Var.getScaleX(), g56Var.getScaleY(), g56Var.getWidth() / 2.0f, g56Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, g56Var.getWidth(), g56Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, g56Var.getWidth(), g56Var.getHeight(), this.G1);
                canvas.restore();
            }
        }
        if ((view == this.x0 || view == this.y0 || ((view == g56Var && g56Var.getClipChildren()) || (view == (b6Var = this.z0) && b6Var.getClipChildren()))) && (nu6Var = this.i0) != null) {
            canvas.save();
            if (!this.w0) {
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
                        kwa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            gb4 gb4Var = (gb4) h.get(h.keyAt(i));
                            int i2 = this.P0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            ih8 ih8Var = new ih8(gb4Var, bitmap, paintingSize, z);
                            if (ih8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(ih8Var);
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
        tf8 tf8Var = this.w1;
        tf8Var.h(intValue, true);
        tf8Var.g();
        setNewColor(num.intValue());
        int d = tf8Var.d();
        h56 h56Var = this.h1;
        h56Var.setSelectedColorIndex(d);
        h56Var.getAdapter().f();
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
        nu6 nu6Var = this.i0;
        if (nu6Var != null) {
            return nu6Var.d + nu6Var.k;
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
        g56 g56Var = this.A0;
        int childCount = g56Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = g56Var.getChildAt(i);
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

    public rj9 getRenderView() {
        return this.x0;
    }

    public float getSelectedEntityBottom() {
        h74 h74Var = this.t0;
        g56 g56Var = this.A0;
        if (h74Var == null) {
            return getY() + g56Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        h74Var.getLocationInWindow(iArr);
        return (g56Var.getScaleY() * this.t0.getHeight()) + iArr[1];
    }

    public pxb getThanosEffect() {
        if (!pxb.c()) {
            return null;
        }
        if (this.B0 == null) {
            pxb pxbVar = new pxb(getContext(), new q46(this, (byte) 0));
            this.B0 = pxbVar;
            addView(pxbVar);
        }
        return this.B0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.t0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        f56 f56Var = this.x0;
        float translationX = ((x - f56Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / f56Var.getScaleX();
        float y = ((((motionEvent.getY() - f56Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + bm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / f56Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-f56Var.getRotation());
        double d2 = y;
        float measuredWidth = (f56Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (f56Var.getMeasuredHeight() / 2.0f) + ((float) ft8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        f56Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        wdb wdbVar;
        h74 h74Var = this.t0;
        if (h74Var != null) {
            PointF x0 = x0(h74Var);
            h74 h74Var2 = this.t0;
            boolean z = h74Var2 instanceof wdb;
            g56 g56Var = this.A0;
            if (z) {
                wdb wdbVar2 = new wdb(getContext(), (wdb) this.t0, x0);
                wdbVar2.setDelegate(this);
                g56Var.addView(wdbVar2);
                wdbVar = wdbVar2;
            } else if (h74Var2 instanceof awb) {
                awb awbVar = new awb(getContext(), (awb) this.t0, x0);
                awbVar.setDelegate(this);
                awbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                g56Var.addView(awbVar, l3f.c(-2.0f, -2));
                wdbVar = awbVar;
            } else {
                wdbVar = null;
            }
            l0(wdbVar);
            n0(wdbVar, true);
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
        this.g0.b(h74Var.getUUID(), new x46(this, h74Var, (byte) 0));
    }

    public final void m0(h74 h74Var) {
        h74 h74Var2 = this.t0;
        if (h74Var == h74Var2 && h74Var2 != null) {
            h74Var2.l(h74Var2.o0, false);
            this.t0 = null;
            if (h74Var instanceof awb) {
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
            kjc kjcVar = this.g0;
            kjcVar.b.remove(uuid);
            kjcVar.c.remove(uuid);
            bm.f3(new wrb(kjcVar, (byte) 26));
        }
        x58 x58Var = this.M0;
        pd3 pd3Var = this.N0;
        x58Var.setValueOverride(pd3Var);
        x58Var.setShowPreview(true);
        float f = pd3Var.get();
        pqb pqbVar = this.l1;
        pqbVar.c = f;
        o0(pqbVar, null);
    }

    public final boolean n0(h74 h74Var, boolean z) {
        m56 m56Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = h74Var instanceof awb;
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
            c48 c48Var = this.V0;
            c48Var.setAlignment(i);
            c48Var.setTypeface(awbVar.getTypeface().a);
            c48Var.e(awbVar.getType(), true);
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
                    u0(new x46(this, h74Var2, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
                    return true;
                } else {
                    if (h74Var2 instanceof awb) {
                        bm.H3(((awb) h74Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            m56Var = this;
            h74Var2.l(h74Var2.o0, false);
            h74 h74Var3 = m56Var.t0;
            if (h74Var3 instanceof awb) {
                ((awb) h74Var3).r();
                if (!z3) {
                    m56Var.u0 = false;
                    bm.w1(((awb) m56Var.t0).getFocusedView());
                    m56Var.c0(false);
                }
            }
            z2 = true;
        } else {
            m56Var = this;
            z2 = false;
        }
        h74 h74Var4 = m56Var.t0;
        m56Var.t0 = h74Var;
        if ((h74Var4 instanceof awb) && TextUtils.isEmpty(((awb) h74Var4).getText()) && !(h74Var4 instanceof yd1)) {
            m56Var.m0(h74Var4);
        }
        h74 h74Var5 = m56Var.t0;
        pd3 pd3Var = m56Var.N0;
        pqb pqbVar = m56Var.l1;
        x58 x58Var = m56Var.M0;
        if (h74Var5 != null) {
            b6 b6Var = m56Var.z0;
            h74Var5.o0 = b6Var;
            h74Var5.l(b6Var, true);
            m56Var.A0.bringChildToFront(m56Var.t0);
            h74 h74Var6 = m56Var.t0;
            if (h74Var6 instanceof awb) {
                awb awbVar2 = (awb) h74Var6;
                awbVar2.B0 = false;
                awbVar2.getSwatch().c = pqbVar.c;
                m56Var.o0(awbVar2.getSwatch(), null);
                m56Var.setTextWeightRange(awbVar2);
                x58Var.setValueOverride(new z46(awbVar2, (int) (m56Var.s0.a / 9.0f), (byte) 0));
                x58Var.setShowPreview(false);
                return true;
            }
            x58Var.setValueOverride(pd3Var);
            x58Var.setShowPreview(true);
            pqbVar.c = pd3Var.get();
            m56Var.o0(pqbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = m56Var.K0;
        if (valueAnimator2 != null && m56Var.I0 != 0) {
            valueAnimator2.cancel();
        }
        if (m56Var.m1) {
            m56Var.s0(false);
        }
        m56Var.y0(0);
        x58Var.setValueOverride(pd3Var);
        x58Var.setShowPreview(true);
        pqbVar.c = pd3Var.get();
        m56Var.o0(pqbVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(pqb pqbVar, Integer num) {
        pqb pqbVar2 = this.l1;
        if (pqbVar2 != pqbVar) {
            pqbVar2.a = pqbVar.a;
            pqbVar2.b = pqbVar.b;
            pqbVar2.c = pqbVar.c;
            int i = this.q1;
            tf8.e(i).h(pqbVar.a, true);
            tf8.e(i).j(pqbVar.c);
        }
        int i2 = pqbVar.a;
        f56 f56Var = this.x0;
        f56Var.setColor(i2);
        f56Var.setBrushSize(pqbVar.c);
        int i3 = pqbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new f64(this, num, i3, (byte) 2));
            duration.start();
        } else {
            i56 i56Var = this.D0;
            if (i56Var != null) {
                i56Var.invalidate();
            }
        }
        h74 h74Var = this.t0;
        if ((h74Var instanceof awb) && !this.z1) {
            ((awb) h74Var).setSwatch(new pqb(pqbVar.b, pqbVar.c, pqbVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.e().b(this, uv7.H5);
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
        uv7.e().n(this, uv7.H5);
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
        f56 f56Var = this.x0;
        int ceil = (int) Math.ceil((i5 - f56Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + ss9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - bm.M(48.0f)) - f56Var.getMeasuredHeight()) / 2, i7);
        f56Var.layout(ceil, additionalTop, f56Var.getMeasuredWidth() + ceil, f56Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.y0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = f56Var.getMeasuredWidth();
        g56 g56Var = this.A0;
        int measuredWidth2 = ((measuredWidth - g56Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((f56Var.getMeasuredHeight() - g56Var.getMeasuredHeight()) / 2) + additionalTop;
        g56Var.layout(measuredWidth2, measuredHeight, g56Var.getMeasuredWidth() + measuredWidth2, g56Var.getMeasuredHeight() + measuredHeight);
        pxb pxbVar = this.B0;
        if (pxbVar != null) {
            pxbVar.layout(measuredWidth2, measuredHeight, g56Var.getMeasuredWidth() + measuredWidth2, g56Var.getMeasuredHeight() + measuredHeight);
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
        g56 g56Var = this.A0;
        g56Var.setScaleX(f4);
        g56Var.setScaleY(this.r0);
        g56Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
        pxb pxbVar = this.B0;
        if (pxbVar != null) {
            pxbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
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
            nu6 nu6Var = this.i0;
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
                    float B = n4c.B(nu6Var.a, measuredWidth, f, max);
                    float f15 = nu6Var.c;
                    f8 = (B * f15) + f2;
                    f6 = 1.0f;
                    f9 = (nu6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = nu6Var.d + i2;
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
        x58 x58Var = this.M0;
        if (!z && !(e21Var instanceof a21)) {
            x58Var.b(0.05f, 1.0f);
        } else {
            x58Var.b(0.4f, 1.75f);
        }
        x58Var.setDrawCenter(!(e21Var instanceof d21));
        f56 f56Var = this.x0;
        if (f56Var.getCurrentBrush() instanceof d21) {
            this.L0 = true;
        }
        f56Var.setBrush(e21Var);
        pqb pqbVar = this.l1;
        int i = pqbVar.a;
        pqbVar.a = tf8.e(this.q1).c();
        pqbVar.c = this.N0.get();
        o0(pqbVar, Integer.valueOf(i));
        this.y0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.m1 != z) {
            this.m1 = z;
            pza pzaVar = this.n1;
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
            this.n1 = pzaVar2;
            qza qzaVar = new qza();
            if (!z) {
                f2 = 0.0f;
            }
            qzaVar.i = f2;
            qzaVar.b(1250.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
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
                public final void a(pza pzaVar3, float f3, float f4) {
                    int i;
                    m56 m56Var = m56.this;
                    i56 i56Var = m56Var.D0;
                    float f5 = f3 / 1000.0f;
                    m56Var.o1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(m56Var.o1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(m56Var.o1, 0.25f) / 0.25f));
                    h56 h56Var = m56Var.h1;
                    float f7 = m56Var.o1;
                    boolean z3 = z;
                    h56Var.I1(z3, f7);
                    m56Var.c0.setProgress(m56Var.o1);
                    m56Var.b0.setProgress(m56Var.o1);
                    m56Var.G0.setTranslationY(bm.M(32.0f) * m56Var.o1);
                    if (zArr[0]) {
                        float f8 = m56Var.o1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = bm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        i56Var.setTranslationY(translationY - (M * i));
                    }
                    i56Var.invalidate();
                    if (viewGroup == m56Var.V0) {
                        m56Var.E0.invalidate();
                    }
                }
            });
            this.n1.a(new u46(this, z, (byte) 1));
            this.n1.h();
            if (z) {
                h56 h56Var = this.h1;
                h56Var.setVisibility(0);
                h56Var.setSelectedColorIndex(tf8.e(this.q1).d());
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
        g46 g46Var;
        if (!this.M1 && !this.L1) {
            Z(true);
            return;
        }
        boolean z = this.L1;
        if (z && (g46Var = ((bl8) this).U1.L1) != null) {
            g46Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            h74 h74Var = this.t0;
            if (h74Var instanceof awb) {
                bm.H3(((awb) h74Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        c48 c48Var = this.V0;
        if (i == 1) {
            p54 p54Var = this.K1;
            if (p54Var != null && p54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            p54 p54Var2 = this.K1;
            if (p54Var2 != null && p54Var2.d1 != ilc.t0) {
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
                this.K1.setDelegate(new e56(this));
                addView(this.K1);
            }
            this.K1.setVisibility(0);
            this.L1 = true;
            p54 p54Var4 = this.K1;
            if (this.P1 <= 0) {
                if (bm.R1()) {
                    this.P1 = bm.M(150.0f);
                } else {
                    this.P1 = oj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.Q1;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.Q1 = i2;
                } else {
                    i2 = oj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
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
                if (h74Var instanceof awb) {
                    bm.w1(((awb) h74Var).getEditText());
                }
            }
            this.O1 = i2;
            requestLayout();
            g46 g46Var = ((bl8) this).U1.L1;
            if (g46Var != null) {
                g46Var.a();
            }
            p02 emojiButton = c48Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            getHeight();
            if (!z && !this.M1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O1, 0.0f);
                ofFloat.addUpdateListener(new r46(this, (byte) 1));
                ofFloat.addListener(new d56(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        p02 emojiButton2 = c48Var.getEmojiButton();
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
        g46 g46Var2 = ((bl8) this).U1.L1;
        if (g46Var2 != null) {
            g46Var2.a();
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
        fArr[1] = (point.y / 2.0f) + ((float) ft8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, m56 m56Var, int i, int i2, int i3) {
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
            this.t1.setDispatchKeyEventListener(new t46(this));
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
        this.s1.showAtLocation(m56Var, i, i2 - (this.t1.getMeasuredWidth() / 2), i3 - this.t1.getMeasuredHeight());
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
            pza pzaVar = this.g1;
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
            this.g1 = pzaVar2;
            qza qzaVar = new qza();
            if (!z) {
                f2 = 0.0f;
            }
            qzaVar.i = f2;
            qzaVar.b(1250.0f);
            qzaVar.a(1.0f);
            pzaVar2.m = qzaVar;
            if (z) {
                o48 o48Var = this.W0;
                o48Var.setAlpha(0.0f);
                o48Var.setVisibility(0);
            }
            this.g1.b(new p20(this, (byte) 5));
            this.g1.a(new u46(this, z, (byte) 0));
            this.g1.h();
        }
    }

    @Override
    public final tf8 w() {
        return tf8.e(this.q1);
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
        nu6 nu6Var = this.i0;
        if (nu6Var != null) {
            f = 200.0f / nu6Var.c;
        }
        if (h74Var != null) {
            PointF position = h74Var.getPosition();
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
                g56 g56Var = this.A0;
                if (i >= g56Var.getChildCount()) {
                    break;
                }
                View childAt = g56Var.getChildAt(i);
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
            pqb pqbVar = this.l1;
            pqbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.z1 = z2;
            o0(pqbVar, null);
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
        u0(new q46(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            g56 g56Var = this.A0;
            if (i < g56Var.getChildCount()) {
                View childAt = g56Var.getChildAt(i);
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
