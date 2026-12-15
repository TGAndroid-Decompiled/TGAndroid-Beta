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
public abstract class j56 extends nwa implements c48, e74, x38, lwa, nv7 {
    public final d56 A0;
    public final td1 A1;
    public lxb B0;
    public x46 B1;
    public final FrameLayout C0;
    public final v64 C1;
    public final f56 D0;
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
    public o54 K1;
    public boolean L0;
    public boolean L1;
    public final u58 M0;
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
    public final d48 U0;
    public final z38 V0;
    public final l48 W0;
    public final ImageView X0;
    public final LinearLayout Y0;
    public final TextView Z0;
    public final TextView a1;
    public final p38 b0;
    public final TextView b1;
    public final u38 c0;
    public final Paint c1;
    public float d0;
    public final Paint d1;
    public final Bitmap e0;
    public float e1;
    public final Bitmap f0;
    public boolean f1;
    public final gjc g0;
    public mza g1;
    public final tr3 h0;
    public final e56 h1;
    public final ku6 i0;
    public final Paint i1;
    public float j0;
    public final Paint j1;
    public float k0;
    public final Paint k1;
    public float l0;
    public final jqb l1;
    public float m0;
    public boolean m1;
    public float n0;
    public mza n1;
    public float o0;
    public float o1;
    public float p0;
    public final Paint p1;
    public boolean q0;
    public final int q1;
    public float r0;
    public final k46 r1;
    public hwa s0;
    public o8 s1;
    public g74 t0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout t1;
    public boolean u0;
    public Rect u1;
    public int v0;
    public Runnable v1;
    public final boolean w0;
    public final qf8 w1;
    public final c56 x0;
    public boolean x1;
    public final wb y0;
    public float y1;
    public final b6 z0;
    public boolean z1;

    public j56(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ku6 ku6Var, oi8 oi8Var, final yxb yxbVar) {
        super(context, activity);
        td1 td1Var;
        boolean z;
        int i3;
        int i4;
        ny3[] ny3VarArr;
        yd1 yd1Var;
        ArrayList arrayList2 = arrayList;
        boolean z2 = false;
        this.H0 = 0;
        this.I0 = -1;
        final yk8 yk8Var = (yk8) this;
        this.N0 = new pd3(yk8Var, (byte) 17);
        byte b = 1;
        this.c1 = new Paint(1);
        this.d1 = new Paint(1);
        this.i1 = new Paint(1);
        this.j1 = new Paint(1);
        this.k1 = new Paint(1);
        jqb jqbVar = new jqb(1.0f, 0.016773745f, -1);
        this.l1 = jqbVar;
        this.p1 = new Paint(1);
        v64 v64Var = new v64(yk8Var);
        this.C1 = v64Var;
        this.D1 = false;
        this.E1 = new gn(350L, (View) this, f73.h);
        this.F1 = new Paint(1);
        Paint paint = new Paint(1);
        this.G1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        byte b2 = 2;
        this.I1 = new float[2];
        this.J1 = new int[2];
        new dx3(yk8Var, (byte) 20);
        setDelegate(this);
        this.q1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.J(i)) {
            td1Var = new td1(captionsVideoFile, v64Var);
        } else {
            td1Var = null;
        }
        this.A1 = td1Var;
        if (td1Var != null) {
            td1Var.d = new wb5(yk8Var, (byte) 28);
        }
        this.r1 = new yxb() {
            @Override
            public final boolean a() {
                return cyb.I.o();
            }

            @Override
            public final ColorFilter b() {
                return cyb.p3;
            }

            @Override
            public final Paint c(String str) {
                return cyb.U0(str);
            }

            @Override
            public final vha d() {
                return cyb.X;
            }

            @Override
            public final boolean e() {
                return goa.C0;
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
                if (i5 == cyb.A8) {
                    return -14145495;
                }
                if (i5 != cyb.y8) {
                    if (i5 == cyb.b5) {
                        return -14737633;
                    }
                    if (i5 == cyb.d5) {
                        return -592138;
                    }
                    if (i5 == cyb.l5) {
                        return -8553091;
                    }
                    if (i5 != cyb.tf) {
                        if (i5 == cyb.wf) {
                            return -1610612736;
                        }
                        if (i5 == cyb.zf || i5 == cyb.Df || i5 == cyb.yf) {
                            return -9539985;
                        }
                        if (i5 != cyb.A6) {
                            int i6 = cyb.vi;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == cyb.c6) {
                                return 536870911;
                            }
                            if (i5 != cyb.oi && i5 != cyb.ni && i5 != cyb.pi) {
                                if (i5 == cyb.qi) {
                                    return 352321535;
                                }
                                if (i5 != cyb.vf && i5 != i6) {
                                    if (i5 == cyb.uf) {
                                        return 780633991;
                                    }
                                    if (i5 == cyb.U6) {
                                        return -15921907;
                                    }
                                    if (i5 == cyb.g7) {
                                        return -12500671;
                                    }
                                    if (i5 == cyb.f7) {
                                        return -13133079;
                                    }
                                    if (i5 == cyb.h7) {
                                        return -1;
                                    }
                                    if (i5 == cyb.X5) {
                                        return -15198183;
                                    }
                                    if (i5 == cyb.X6) {
                                        return -16777216;
                                    }
                                    yxb yxbVar2 = yxb.this;
                                    if (yxbVar2 != null) {
                                        return yxbVar2.i(i5);
                                    }
                                    return cyb.v0(null, i5, false);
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
            public final yxb h() {
                return this;
            }

            @Override
            public final void j(int i5, int i6) {
            }
        };
        this.i0 = ku6Var;
        this.w0 = context instanceof BubbleActivity;
        qf8 e = qf8.e(i);
        this.w1 = e;
        e.i(0, true);
        jqbVar.a = e.c();
        jqbVar.c = e.i;
        tr3 tr3Var = new tr3("Paint", true);
        this.h0 = tr3Var;
        this.e0 = bitmap;
        this.f0 = bitmap2;
        this.P0 = i2;
        gjc gjcVar = new gjc();
        this.g0 = gjcVar;
        gjcVar.a = new z55(yk8Var, (byte) 16);
        c56 c56Var = new c56(yk8Var, context, new b68(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.x0 = c56Var;
        c56Var.setDelegate(new xt4(yk8Var, oi8Var, false, (byte) 5));
        c56Var.setUndoStore(gjcVar);
        c56Var.setQueue(tr3Var);
        c56Var.setVisibility(4);
        addView(c56Var, h3f.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, yk8Var);
        this.y0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, h3f.e(-1, -1, 51));
        d56 d56Var = new d56(yk8Var, context, new wl4(yk8Var, (byte) 13));
        this.A0 = d56Var;
        addView(d56Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i5 = 0;
            yd1 yd1Var2 = null;
            while (i5 < size) {
                voc vocVar = (voc) arrayList2.get(i5);
                byte b3 = vocVar.a;
                if (b3 == 0) {
                    ?? Y = Y(vocVar.C, vocVar.B, z2);
                    if ((vocVar.b & b2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = vocVar.q;
                    layoutParams.height = vocVar.r;
                    i3 = size;
                    i4 = i5;
                    yd1Var = Y;
                } else if (b3 == 11) {
                    if (yd1Var2 != null) {
                        i4 = i5;
                        i3 = size;
                        yd1Var2.u(vocVar.V, vocVar.W, vocVar.j, vocVar.X);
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
                        W.setType(vocVar.b);
                        W.setTypeface(vocVar.n);
                        W.setBaseFontSize(vocVar.m);
                        q0(W, vocVar.p);
                        jqb swatch = W.getSwatch();
                        swatch.a = vocVar.l;
                        W.setSwatch(swatch);
                        W.u(vocVar.V, vocVar.W, vocVar.j, vocVar.X);
                        yd1Var2 = W;
                        yd1Var = W;
                    }
                } else {
                    i3 = size;
                    i4 = i5;
                    if (b3 == b) {
                        ?? Z = Z(false);
                        Z.setType(vocVar.b);
                        Z.setTypeface(vocVar.n);
                        Z.setBaseFontSize(vocVar.m);
                        SpannableString spannableString = new SpannableString(vocVar.j);
                        ArrayList arrayList3 = vocVar.k;
                        int i6 = 0;
                        for (int size2 = arrayList3.size(); i6 < size2; size2 = size2) {
                            Object obj = arrayList3.get(i6);
                            i6++;
                            uoc uocVar = (uoc) obj;
                            bn bnVar = new bn(uocVar.document_id, Z.getFontMetricsInt());
                            int i7 = uocVar.offset;
                            spannableString.setSpan(bnVar, i7, uocVar.length + i7, 33);
                        }
                        CharSequence m = qy3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (ny3VarArr = (ny3[]) ((Spanned) m).getSpans(0, m.length(), ny3.class)) != null) {
                            for (ny3 ny3Var : ny3VarArr) {
                                ny3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, vocVar.p);
                        jqb swatch2 = Z.getSwatch();
                        swatch2.a = vocVar.l;
                        Z.setSwatch(swatch2);
                        yd1Var = Z;
                    } else if (b3 == 2) {
                        ?? X = X(vocVar.j, false);
                        X.D0 = false;
                        if ((vocVar.b & 2) != 0) {
                            X.r(false);
                        }
                        if ((vocVar.b & 16) != 0) {
                            X.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                        layoutParams2.width = vocVar.q;
                        layoutParams2.height = vocVar.r;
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
                yd1Var.setX((vocVar.c * this.s0.a) - (((1.0f - vocVar.v) * vocVar.q) / 2.0f));
                yd1Var.setY((vocVar.d * this.s0.b) - (((1.0f - vocVar.v) * vocVar.r) / 2.0f));
                yd1Var.setPosition(new PointF((vocVar.q / 2.0f) + yd1Var.getX(), (vocVar.r / 2.0f) + yd1Var.getY()));
                yd1Var.setScale(vocVar.v);
                yd1Var.setRotation((float) (((-vocVar.e) / 3.141592653589793d) * 180.0d));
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
        addView(frameLayout, h3f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(cyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                yk8 yk8Var2 = yk8Var;
                switch (b4) {
                    case 0:
                        c56 c56Var2 = yk8Var2.x0;
                        if (c56Var2 != null && (c56Var2.getCurrentBrush() instanceof d21)) {
                            c56Var2.b();
                            yk8Var2.U0.setSelectedIndex(1);
                            yk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        yk8Var2.g0.c();
                        return;
                    case 1:
                        c56 c56Var3 = yk8Var2.x0;
                        gjc gjcVar2 = yk8Var2.g0;
                        if (gjcVar2.a()) {
                            if (c56Var3 != null && (c56Var3.getCurrentBrush() instanceof d21)) {
                                c56Var3.b();
                                yk8Var2.U0.setSelectedIndex(1);
                                yk8Var2.s((e21) e21.a.get(0));
                            }
                            c56Var3.a();
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            yk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        g74 g74Var = yk8Var2.t0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (yk8Var2.L1) {
                            yk8Var2.c0(false);
                        }
                        yk8Var2.m0(yk8Var2.t0);
                        yk8Var2.n0(null, true);
                        return;
                    default:
                        yk8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, h3f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(cyb.c0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(hi6.M0(2131746909, null));
        linearLayout.addView(io4.k(context, 2131232558), h3f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, h3f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 8));
        frameLayout.addView(linearLayout, h3f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.Z0 = textView2;
        textView2.setBackground(cyb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(hi6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                yk8 yk8Var2 = yk8Var;
                switch (b4) {
                    case 0:
                        c56 c56Var2 = yk8Var2.x0;
                        if (c56Var2 != null && (c56Var2.getCurrentBrush() instanceof d21)) {
                            c56Var2.b();
                            yk8Var2.U0.setSelectedIndex(1);
                            yk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        yk8Var2.g0.c();
                        return;
                    case 1:
                        c56 c56Var3 = yk8Var2.x0;
                        gjc gjcVar2 = yk8Var2.g0;
                        if (gjcVar2.a()) {
                            if (c56Var3 != null && (c56Var3.getCurrentBrush() instanceof d21)) {
                                c56Var3.b();
                                yk8Var2.U0.setSelectedIndex(1);
                                yk8Var2.s((e21) e21.a.get(0));
                            }
                            c56Var3.a();
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            yk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        g74 g74Var = yk8Var2.t0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (yk8Var2.L1) {
                            yk8Var2.c0(false);
                        }
                        yk8Var2.m0(yk8Var2.t0);
                        yk8Var2.n0(null, true);
                        return;
                    default:
                        yk8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = ct8.l(frameLayout, textView2, h3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.a1 = l;
        l.setBackground(cyb.c0(822083583, 7, -1));
        l.setText(hi6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                yk8 yk8Var2 = yk8Var;
                switch (b4) {
                    case 0:
                        c56 c56Var2 = yk8Var2.x0;
                        if (c56Var2 != null && (c56Var2.getCurrentBrush() instanceof d21)) {
                            c56Var2.b();
                            yk8Var2.U0.setSelectedIndex(1);
                            yk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        yk8Var2.g0.c();
                        return;
                    case 1:
                        c56 c56Var3 = yk8Var2.x0;
                        gjc gjcVar2 = yk8Var2.g0;
                        if (gjcVar2.a()) {
                            if (c56Var3 != null && (c56Var3.getCurrentBrush() instanceof d21)) {
                                c56Var3.b();
                                yk8Var2.U0.setSelectedIndex(1);
                                yk8Var2.s((e21) e21.a.get(0));
                            }
                            c56Var3.a();
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            yk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        g74 g74Var = yk8Var2.t0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (yk8Var2.L1) {
                            yk8Var2.c0(false);
                        }
                        yk8Var2.m0(yk8Var2.t0);
                        yk8Var2.n0(null, true);
                        return;
                    default:
                        yk8Var2.n0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = ct8.l(frameLayout, l, h3f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.b1 = l2;
        l2.setBackground(cyb.c0(822083583, 7, -1));
        l2.setText(hi6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                yk8 yk8Var2 = yk8Var;
                switch (b4) {
                    case 0:
                        c56 c56Var2 = yk8Var2.x0;
                        if (c56Var2 != null && (c56Var2.getCurrentBrush() instanceof d21)) {
                            c56Var2.b();
                            yk8Var2.U0.setSelectedIndex(1);
                            yk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        yk8Var2.g0.c();
                        return;
                    case 1:
                        c56 c56Var3 = yk8Var2.x0;
                        gjc gjcVar2 = yk8Var2.g0;
                        if (gjcVar2.a()) {
                            if (c56Var3 != null && (c56Var3.getCurrentBrush() instanceof d21)) {
                                c56Var3.b();
                                yk8Var2.U0.setSelectedIndex(1);
                                yk8Var2.s((e21) e21.a.get(0));
                            }
                            c56Var3.a();
                            gjcVar2.c.clear();
                            gjcVar2.b.clear();
                            bm.f3(new cub(gjcVar2, (byte) 25));
                            yk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        g74 g74Var = yk8Var2.t0;
                        if (g74Var instanceof wvb) {
                            bm.w1(((wvb) g74Var).getFocusedView());
                        }
                        if (yk8Var2.L1) {
                            yk8Var2.c0(false);
                        }
                        yk8Var2.m0(yk8Var2.t0);
                        yk8Var2.n0(null, true);
                        return;
                    default:
                        yk8Var2.n0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, h3f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        f56 f56Var = new f56(yk8Var, context);
        this.D0 = f56Var;
        f56Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        f56Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(f56Var, h3f.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        d48 d48Var = new d48(context, z);
        this.U0 = d48Var;
        d48Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        d48Var.setDelegate(this);
        d48Var.setSelectedIndex(1);
        f56Var.addView(d48Var, h3f.c(48.0f, -1));
        z38 z38Var = new z38(context);
        this.V0 = z38Var;
        z38Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        z38Var.setVisibility(8);
        z38Var.setDelegate(this);
        z38Var.setAlignment(qf8.e(i).g);
        f56Var.addView(z38Var, h3f.c(48.0f, -1));
        kd kdVar = new kd(yk8Var, context);
        this.E0 = kdVar;
        addView(kdVar, h3f.c(-1.0f, -1));
        l48 l48Var = new l48(context);
        this.W0 = l48Var;
        l48Var.setVisibility(8);
        l48Var.setOnItemClickListener(new zk4(yk8Var, (byte) 8));
        z38Var.setTypefaceListView(l48Var);
        kdVar.addView(l48Var, h3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.c1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.c1.setColor(1728053247);
        this.c1.setStrokeWidth(Math.max(2, bm.M(1.0f)));
        this.d1.setColor(cyb.u0(cyb.A8, this.r1));
        e56 e56Var = new e56(yk8Var, context);
        this.h1 = e56Var;
        e56Var.setVisibility(8);
        e56Var.setColorPalette(qf8.e(i));
        e56Var.setColorListener(new m46(yk8Var, (byte) 0));
        f56Var.addView(e56Var, h3f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        p38 p38Var = new p38(context);
        this.b0 = p38Var;
        p38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        p38Var.setBackground(cyb.c0(1090519039, 1, -1));
        f56Var.addView(p38Var, h3f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        u38 u38Var = new u38(context);
        this.c0 = u38Var;
        u38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        u38Var.setBackground(cyb.c0(1090519039, 1, -1));
        u38Var.setOnClickListener(new tx4(yk8Var, context, bitmap2, (byte) 6));
        f56Var.addView(u38Var, h3f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        u58 u58Var = new u58(context);
        this.M0 = u58Var;
        u58Var.setColorSwatch(this.l1);
        u58Var.setRenderView(this.x0);
        u58Var.setValueOverride(this.N0);
        this.l1.c = this.N0.get();
        u58Var.setOnUpdate(new f33(yk8Var, i, (byte) 19));
        addView(u58Var, h3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.F0 = frameLayout2;
        addView(frameLayout2, h3f.c(-1.0f, -1));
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

    private hwa getPaintingSize() {
        int i;
        hwa hwaVar = this.s0;
        if (hwaVar != null) {
            return hwaVar;
        }
        Bitmap bitmap = this.e0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = goa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        hwa hwaVar2 = new hwa(width, height);
        float f = i;
        hwaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        hwaVar2.b = floor;
        if (floor > f) {
            hwaVar2.b = f;
            hwaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.s0 = hwaVar2;
        return hwaVar2;
    }

    public static void q0(wvb wvbVar, int i) {
        int i2;
        wvbVar.setAlign(i);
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
        wvbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = hi6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        wvbVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        jqb jqbVar = this.l1;
        int i2 = jqbVar.a;
        jqbVar.a = i;
        o0(jqbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.v0 = i;
        g74 g74Var = this.t0;
        if (g74Var instanceof wvb) {
            ((wvb) g74Var).setType(i);
        }
        qf8 e = qf8.e(this.q1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.V0.setOutlineType(i);
    }

    public void setTextWeightRange(g74 g74Var) {
        boolean z = g74Var instanceof yd1;
        u58 u58Var = this.M0;
        if (z) {
            u58Var.b(0.3f, 1.1f);
        } else {
            u58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.G0 = h7Var;
        h7Var.setClipToPadding(false);
        this.G0.setOrientation(0);
        this.D0.addView(this.G0, h3f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.R0 = textView;
        textView.setText(hi6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.R0;
        int i = cyb.c6;
        k46 k46Var = this.r1;
        ezb.R(textView2, cyb.c0(cyb.u0(i, k46Var), 7, -1), null, ezb.M(i), k46Var);
        this.R0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(bm.o());
        this.R0.setSingleLine();
        this.R0.setOnClickListener(new j46(this, (byte) 0));
        this.G0.addView(this.R0, h3f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.S0 = textView3;
        textView3.setText(hi6.M0(2131746918, null).toUpperCase());
        ezb.R(this.S0, cyb.c0(cyb.u0(i, k46Var), 7, -1), null, ezb.M(i), k46Var);
        this.S0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.S0.setOnClickListener(new j46(this, (byte) 1));
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(bm.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.G0.addView(this.S0, h3f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.T0 = textView4;
        textView4.setText(hi6.M0(2131746917, null).toUpperCase());
        ezb.R(this.T0, cyb.c0(cyb.u0(i, k46Var), 7, -1), null, ezb.M(i), k46Var);
        this.T0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.T0.setTextColor(-1);
        this.T0.setTextSize(1, 14.0f);
        this.T0.setGravity(1);
        this.T0.setTypeface(bm.o());
        this.T0.setAlpha(0.6f);
        this.T0.setSingleLine();
        this.T0.setOnClickListener(new j46(this, (byte) 4));
        this.G0.addView(this.T0, h3f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(g74 g74Var) {
        int[] b0 = b0(g74Var);
        u0(new u46(this, g74Var, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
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
                lj7.d1().edit().putInt("kbd_height_land3", this.Q1).commit();
            } else {
                this.P1 = i;
                lj7.d1().edit().putInt("kbd_height", this.P1).commit();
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
                d46 d46Var = ((yk8) this).U1.L1;
                if (d46Var != null) {
                    d46Var.a();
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
        g74 g74Var = this.t0;
        if (g74Var instanceof wvb) {
            if (((wvb) g74Var).getEditText().isFocused() && i > 0) {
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
            d46 d46Var2 = ((yk8) this).U1.L1;
            if (d46Var2 != null) {
                d46Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new u46(this, (g74) view, (byte) 1)).start();
    }

    public final PointF V() {
        ku6 ku6Var;
        hwa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.i0 != null) {
            double radians = (float) Math.toRadians(-(ku6Var.k + ku6Var.d));
            float cos = (float) ((Math.cos(radians) * ku6Var.a) - (Math.sin(radians) * ku6Var.b));
            float d = (float) ct8.d(radians, ku6Var.b, Math.sin(radians) * ku6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final yd1 W() {
        ((yk8) this).U1.h0.isFocusable();
        hwa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new jqb(1.0f, this.l1.c, -1));
        float f = paintingSize.a / 9.0f;
        n46 n46Var = new n46(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = n46Var;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        yd1Var.setTypeface(qf8.e(this.q1).j);
        yd1Var.setType(3);
        td1 td1Var = this.A1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final v64 v64Var = this.C1;
            Objects.requireNonNull(v64Var);
            yd1Var.setPositionProvider(new z55(v64Var, (byte) 18));
            yd1Var.setOnEditing(new xmc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            v64Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            v64Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            yd1Var.setOnSeek(new xmc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            v64Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            v64Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.A0.addView(yd1Var, h3f.c(-2.0f, -2));
        q0(yd1Var, 1);
        ku6 ku6Var = this.i0;
        if (ku6Var != null) {
            yd1Var.j(1.0f / ku6Var.c);
            yd1Var.f(-(ku6Var.k + ku6Var.d));
        }
        return yd1Var;
    }

    public final li8 X(String str, boolean z) {
        float f;
        hwa hwaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            bg4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        d56 d56Var = this.A0;
        if (i > 0) {
            float floor = (float) Math.floor(d56Var.getMeasuredWidth() * 0.5d);
            hwaVar = new hwa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(d56Var.getMeasuredHeight() * 0.5d);
            hwaVar = new hwa(f * floor2, floor2);
        }
        hwa hwaVar2 = hwaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = hwaVar2.a;
            hwaVar2.a = hwaVar2.b;
            hwaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        li8 li8Var = new li8(context, V, hwaVar2, str, intValue);
        li8Var.setDelegate(this);
        d56Var.addView(li8Var);
        if (z) {
            l0(li8Var);
            n0(li8Var, true);
        }
        return li8Var;
    }

    public final defpackage.z46 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j56.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):z46");
    }

    public final wvb Z(boolean z) {
        ((yk8) this).U1.h0.isFocusable();
        hwa paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        wvb wvbVar = new wvb(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.l1, this.v0);
        float f = paintingSize.a / 9.0f;
        n46 n46Var = new n46(this, (byte) 3);
        wvbVar.y0 = (int) (0.5f * f);
        wvbVar.z0 = (int) (f * 2.0f);
        wvbVar.A0 = n46Var;
        float f2 = x0.x;
        d56 d56Var = this.A0;
        if (f2 == d56Var.getMeasuredWidth() / 2.0f) {
            wvbVar.setStickyX(2);
        }
        if (x0.y == d56Var.getMeasuredHeight() / 2.0f) {
            wvbVar.setStickyY(2);
        }
        wvbVar.setDelegate(this);
        wvbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.q1;
        wvbVar.setTypeface(qf8.e(i).j);
        wvbVar.setType(qf8.e(i).h);
        d56Var.addView(wvbVar, h3f.c(-2.0f, -2));
        ku6 ku6Var = this.i0;
        if (ku6Var != null) {
            wvbVar.j(1.0f / ku6Var.c);
            wvbVar.f(-(ku6Var.k + ku6Var.d));
        }
        if (z) {
            l0(wvbVar);
            wvbVar.q();
            n0(wvbVar, false);
            wvbVar.getFocusedView().requestFocus();
            bm.H3(wvbVar.getFocusedView());
            this.u0 = true;
            int i2 = qf8.e(i).g;
            z38 z38Var = this.V0;
            z38Var.d(i2, true);
            z38Var.setOutlineType(qf8.e(i).h);
        }
        return wvbVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        g74 g74Var = this.t0;
        if ((g74Var instanceof wvb) && !this.u0) {
            wvb wvbVar = (wvb) g74Var;
            if (wvbVar instanceof yd1) {
                yd1 yd1Var = (yd1) wvbVar;
                yd1Var.z();
                if (yd1Var.E0 == null) {
                    return;
                }
            }
            this.u0 = true;
            wvbVar.q();
            View focusedView = wvbVar.getFocusedView();
            focusedView.requestFocus();
            bm.H3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A8));
        hashSet.add(Integer.valueOf(cyb.b5));
        hashSet.add(Integer.valueOf(cyb.d5));
        hashSet.add(Integer.valueOf(cyb.l5));
        hashSet.add(Integer.valueOf(cyb.tf));
        hashSet.add(Integer.valueOf(cyb.wf));
        hashSet.add(Integer.valueOf(cyb.zf));
        hashSet.add(Integer.valueOf(cyb.Df));
        hashSet.add(Integer.valueOf(cyb.yf));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.vi));
        hashSet.add(Integer.valueOf(cyb.oi));
        hashSet.add(Integer.valueOf(cyb.ni));
        hashSet.add(Integer.valueOf(cyb.pi));
        hashSet.add(Integer.valueOf(cyb.qi));
        hashSet.add(Integer.valueOf(cyb.vf));
        hashSet.add(Integer.valueOf(cyb.uf));
        hashSet.add(Integer.valueOf(cyb.U6));
        hashSet.add(Integer.valueOf(cyb.g7));
        hashSet.add(Integer.valueOf(cyb.f7));
        hashSet.add(Integer.valueOf(cyb.h7));
        hashSet.add(Integer.valueOf(cyb.X5));
        hashSet.add(Integer.valueOf(cyb.X6));
    }

    @Override
    public final void b() {
        setTextType((this.v0 + 1) % 4);
    }

    public final int[] b0(g74 g74Var) {
        float[] fArr = this.I1;
        fArr[0] = g74Var.getWidth() / 2.0f;
        fArr[1] = g74Var.getHeight() / 2.0f;
        g74Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + g74Var.getLeft();
        fArr[1] = fArr[1] + g74Var.getTop();
        ViewParent parent = g74Var.getParent();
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
        iArr[1] = (point.y / 2) + ((int) ct8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        g74 g74Var = this.t0;
        if (g74Var instanceof wvb) {
            q0((wvb) g74Var, i);
            qf8 e = qf8.e(this.q1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        if (this.L1) {
            t0(0);
        }
        if (z) {
            o54 o54Var = this.K1;
            if (o54Var != null && o54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.K1.getMeasuredHeight());
                ofFloat.addUpdateListener(new o46(this, (byte) 0));
                this.N1 = true;
                ofFloat.addListener(new a56(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            d0();
        }
    }

    public final void d0() {
        o54 o54Var;
        d46 d46Var;
        if (this.O1 > 0 && (d46Var = ((yk8) this).U1.L1) != null) {
            d46Var.a();
        }
        if (!this.L1 && (o54Var = this.K1) != null && o54Var.getVisibility() != 8) {
            this.K1.setVisibility(8);
        }
        this.O1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d56 d56Var;
        wvb wvbVar;
        String str;
        if (i == rv7.H5 && (d56Var = this.A0) != null) {
            for (int i3 = 0; i3 < d56Var.getChildCount(); i3++) {
                View childAt = d56Var.getChildAt(i3);
                if ((childAt instanceof wvb) && (str = (wvbVar = (wvb) childAt).C0) != null) {
                    wvbVar.setTypeface(str);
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
        ku6 ku6Var;
        b6 b6Var;
        int i = 0;
        d56 d56Var = this.A0;
        if (view == d56Var) {
            float d = this.E1.d(this.x1);
            if (d > 0.0f) {
                int p1 = cyb.p1(d, 1090519039);
                Paint paint = this.F1;
                paint.setShadowLayer(bm.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(d56Var.getX(), d56Var.getY());
                canvas.scale(d56Var.getScaleX(), d56Var.getScaleY(), d56Var.getWidth() / 2.0f, d56Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, d56Var.getWidth(), d56Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, d56Var.getWidth(), d56Var.getHeight(), this.G1);
                canvas.restore();
            }
        }
        if ((view == this.x0 || view == this.y0 || ((view == d56Var && d56Var.getClipChildren()) || (view == (b6Var = this.z0) && b6Var.getClipChildren()))) && (ku6Var = this.i0) != null) {
            canvas.save();
            if (!this.w0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = ku6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * ku6Var.e)) / ku6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * ku6Var.f)) / ku6Var.c);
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
                gb4 gb4Var = new gb4(getContext());
                gb4Var.g(1);
                gb4Var.f(1);
                gb4Var.b = false;
                hb4 a = gb4Var.a();
                if (!a.c.k()) {
                    if (o21.a) {
                        bg4.d("face detection is not operational");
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
                        hwa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            fb4 fb4Var = (fb4) h.get(h.keyAt(i));
                            int i2 = this.P0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            fh8 fh8Var = new fh8(fb4Var, bitmap, paintingSize, z);
                            if (fh8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(fh8Var);
                            }
                        }
                        this.O0 = arrayList;
                    } catch (Throwable th) {
                        bg4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                bg4.g(e, true);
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
        qf8 qf8Var = this.w1;
        qf8Var.h(intValue, true);
        qf8Var.g();
        setNewColor(num.intValue());
        int d = qf8Var.d();
        e56 e56Var = this.h1;
        e56Var.setSelectedColorIndex(d);
        e56Var.getAdapter().f();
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
        ku6 ku6Var = this.i0;
        if (ku6Var != null) {
            return ku6Var.d + ku6Var.k;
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
        d56 d56Var = this.A0;
        int childCount = d56Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = d56Var.getChildAt(i);
            if (childAt instanceof tdb) {
                TLRPC.Document sticker = ((tdb) childAt).getSticker();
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
            } else if (childAt instanceof wvb) {
                CharSequence text = ((wvb) childAt).getText();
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

    public oj9 getRenderView() {
        return this.x0;
    }

    public float getSelectedEntityBottom() {
        g74 g74Var = this.t0;
        d56 d56Var = this.A0;
        if (g74Var == null) {
            return getY() + d56Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        g74Var.getLocationInWindow(iArr);
        return (d56Var.getScaleY() * this.t0.getHeight()) + iArr[1];
    }

    public lxb getThanosEffect() {
        if (!lxb.c()) {
            return null;
        }
        if (this.B0 == null) {
            lxb lxbVar = new lxb(getContext(), new n46(this, (byte) 0));
            this.B0 = lxbVar;
            addView(lxbVar);
        }
        return this.B0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.t0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        c56 c56Var = this.x0;
        float translationX = ((x - c56Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / c56Var.getScaleX();
        float y = ((((motionEvent.getY() - c56Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + bm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / c56Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-c56Var.getRotation());
        double d2 = y;
        float measuredWidth = (c56Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (c56Var.getMeasuredHeight() / 2.0f) + ((float) ct8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        c56Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        tdb tdbVar;
        g74 g74Var = this.t0;
        if (g74Var != null) {
            PointF x0 = x0(g74Var);
            g74 g74Var2 = this.t0;
            boolean z = g74Var2 instanceof tdb;
            d56 d56Var = this.A0;
            if (z) {
                tdb tdbVar2 = new tdb(getContext(), (tdb) this.t0, x0);
                tdbVar2.setDelegate(this);
                d56Var.addView(tdbVar2);
                tdbVar = tdbVar2;
            } else if (g74Var2 instanceof wvb) {
                wvb wvbVar = new wvb(getContext(), (wvb) this.t0, x0);
                wvbVar.setDelegate(this);
                wvbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                d56Var.addView(wvbVar, h3f.c(-2.0f, -2));
                tdbVar = wvbVar;
            } else {
                tdbVar = null;
            }
            l0(tdbVar);
            n0(tdbVar, true);
        }
        o8 o8Var = this.s1;
        if (o8Var != null && o8Var.isShowing()) {
            this.s1.d(true);
        }
    }

    @Override
    public final boolean i(g74 g74Var) {
        return n0(g74Var, true);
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

    public final void l0(g74 g74Var) {
        if (g74Var == null) {
            return;
        }
        this.g0.b(g74Var.getUUID(), new u46(this, g74Var, (byte) 0));
    }

    public final void m0(g74 g74Var) {
        g74 g74Var2 = this.t0;
        if (g74Var == g74Var2 && g74Var2 != null) {
            g74Var2.l(g74Var2.o0, false);
            this.t0 = null;
            if (g74Var instanceof wvb) {
                ValueAnimator valueAnimator = this.K0;
                if (valueAnimator != null && this.I0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.A0.removeView(g74Var);
        if (g74Var != null) {
            UUID uuid = g74Var.getUUID();
            gjc gjcVar = this.g0;
            gjcVar.b.remove(uuid);
            gjcVar.c.remove(uuid);
            bm.f3(new cub(gjcVar, (byte) 25));
        }
        u58 u58Var = this.M0;
        pd3 pd3Var = this.N0;
        u58Var.setValueOverride(pd3Var);
        u58Var.setShowPreview(true);
        float f = pd3Var.get();
        jqb jqbVar = this.l1;
        jqbVar.c = f;
        o0(jqbVar, null);
    }

    public final boolean n0(g74 g74Var, boolean z) {
        j56 j56Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = g74Var instanceof wvb;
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
            wvb wvbVar = (wvb) g74Var;
            int gravity = wvbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            z38 z38Var = this.V0;
            z38Var.setAlignment(i);
            z38Var.setTypeface(wvbVar.getTypeface().a);
            z38Var.e(wvbVar.getType(), true);
            this.E0.invalidate();
        }
        g74 g74Var2 = this.t0;
        if (g74Var2 != null) {
            if (g74Var2 == g74Var) {
                boolean z4 = this.u0;
                if (!z4 && (g74Var2 instanceof yd1) && !g74Var.f0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(g74Var2);
                    u0(new u46(this, g74Var2, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
                    return true;
                } else {
                    if (g74Var2 instanceof wvb) {
                        bm.H3(((wvb) g74Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            j56Var = this;
            g74Var2.l(g74Var2.o0, false);
            g74 g74Var3 = j56Var.t0;
            if (g74Var3 instanceof wvb) {
                ((wvb) g74Var3).r();
                if (!z3) {
                    j56Var.u0 = false;
                    bm.w1(((wvb) j56Var.t0).getFocusedView());
                    j56Var.c0(false);
                }
            }
            z2 = true;
        } else {
            j56Var = this;
            z2 = false;
        }
        g74 g74Var4 = j56Var.t0;
        j56Var.t0 = g74Var;
        if ((g74Var4 instanceof wvb) && TextUtils.isEmpty(((wvb) g74Var4).getText()) && !(g74Var4 instanceof yd1)) {
            j56Var.m0(g74Var4);
        }
        g74 g74Var5 = j56Var.t0;
        pd3 pd3Var = j56Var.N0;
        jqb jqbVar = j56Var.l1;
        u58 u58Var = j56Var.M0;
        if (g74Var5 != null) {
            b6 b6Var = j56Var.z0;
            g74Var5.o0 = b6Var;
            g74Var5.l(b6Var, true);
            j56Var.A0.bringChildToFront(j56Var.t0);
            g74 g74Var6 = j56Var.t0;
            if (g74Var6 instanceof wvb) {
                wvb wvbVar2 = (wvb) g74Var6;
                wvbVar2.B0 = false;
                wvbVar2.getSwatch().c = jqbVar.c;
                j56Var.o0(wvbVar2.getSwatch(), null);
                j56Var.setTextWeightRange(wvbVar2);
                u58Var.setValueOverride(new w46(wvbVar2, (int) (j56Var.s0.a / 9.0f), (byte) 0));
                u58Var.setShowPreview(false);
                return true;
            }
            u58Var.setValueOverride(pd3Var);
            u58Var.setShowPreview(true);
            jqbVar.c = pd3Var.get();
            j56Var.o0(jqbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = j56Var.K0;
        if (valueAnimator2 != null && j56Var.I0 != 0) {
            valueAnimator2.cancel();
        }
        if (j56Var.m1) {
            j56Var.s0(false);
        }
        j56Var.y0(0);
        u58Var.setValueOverride(pd3Var);
        u58Var.setShowPreview(true);
        jqbVar.c = pd3Var.get();
        j56Var.o0(jqbVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(jqb jqbVar, Integer num) {
        jqb jqbVar2 = this.l1;
        if (jqbVar2 != jqbVar) {
            jqbVar2.a = jqbVar.a;
            jqbVar2.b = jqbVar.b;
            jqbVar2.c = jqbVar.c;
            int i = this.q1;
            qf8.e(i).h(jqbVar.a, true);
            qf8.e(i).j(jqbVar.c);
        }
        int i2 = jqbVar.a;
        c56 c56Var = this.x0;
        c56Var.setColor(i2);
        c56Var.setBrushSize(jqbVar.c);
        int i3 = jqbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new e64(this, num, i3, (byte) 2));
            duration.start();
        } else {
            f56 f56Var = this.D0;
            if (f56Var != null) {
                f56Var.invalidate();
            }
        }
        g74 g74Var = this.t0;
        if ((g74Var instanceof wvb) && !this.z1) {
            ((wvb) g74Var).setSwatch(new jqb(jqbVar.b, jqbVar.c, jqbVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.H5);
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
        rv7.e().n(this, rv7.H5);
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
            o54 o54Var = this.K1;
            o54Var.layout(0, J, o54Var.getMeasuredWidth(), this.K1.getMeasuredHeight() + J);
        }
        if (!this.w0) {
            i7 = bm.m;
        }
        c56 c56Var = this.x0;
        int ceil = (int) Math.ceil((i5 - c56Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + ps9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - bm.M(48.0f)) - c56Var.getMeasuredHeight()) / 2, i7);
        c56Var.layout(ceil, additionalTop, c56Var.getMeasuredWidth() + ceil, c56Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.y0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = c56Var.getMeasuredWidth();
        d56 d56Var = this.A0;
        int measuredWidth2 = ((measuredWidth - d56Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((c56Var.getMeasuredHeight() - d56Var.getMeasuredHeight()) / 2) + additionalTop;
        d56Var.layout(measuredWidth2, measuredHeight, d56Var.getMeasuredWidth() + measuredWidth2, d56Var.getMeasuredHeight() + measuredHeight);
        lxb lxbVar = this.B0;
        if (lxbVar != null) {
            lxbVar.layout(measuredWidth2, measuredHeight, d56Var.getMeasuredWidth() + measuredWidth2, d56Var.getMeasuredHeight() + measuredHeight);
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
        d56 d56Var = this.A0;
        d56Var.setScaleX(f4);
        d56Var.setScaleY(this.r0);
        d56Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
        lxb lxbVar = this.B0;
        if (lxbVar != null) {
            lxbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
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
        o54 o54Var = this.K1;
        if (o54Var != null) {
            measureChild(o54Var, i, i2);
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
            ku6 ku6Var = this.i0;
            if (ku6Var != null) {
                float f14 = ku6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = ku6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (ku6Var.e * f11)), f5 / ((int) (ku6Var.f * f12)));
                    f7 = f14 * max;
                    float B = j4c.B(ku6Var.a, measuredWidth, f, max);
                    float f15 = ku6Var.c;
                    f8 = (B * f15) + f2;
                    f6 = 1.0f;
                    f9 = (ku6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = ku6Var.d + i2;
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
        u58 u58Var = this.M0;
        if (!z && !(e21Var instanceof a21)) {
            u58Var.b(0.05f, 1.0f);
        } else {
            u58Var.b(0.4f, 1.75f);
        }
        u58Var.setDrawCenter(!(e21Var instanceof d21));
        c56 c56Var = this.x0;
        if (c56Var.getCurrentBrush() instanceof d21) {
            this.L0 = true;
        }
        c56Var.setBrush(e21Var);
        jqb jqbVar = this.l1;
        int i = jqbVar.a;
        jqbVar.a = qf8.e(this.q1).c();
        jqbVar.c = this.N0.get();
        o0(jqbVar, Integer.valueOf(i));
        this.y0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.m1 != z) {
            this.m1 = z;
            mza mzaVar = this.n1;
            if (mzaVar != null) {
                mzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            mza mzaVar2 = new mza(new uo4(f));
            this.n1 = mzaVar2;
            nza nzaVar = new nza();
            if (!z) {
                f2 = 0.0f;
            }
            nzaVar.i = f2;
            nzaVar.b(1250.0f);
            nzaVar.a(1.0f);
            mzaVar2.m = nzaVar;
            if (!this.M1 && !this.L1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.D0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.n1.b(new qv3() {
                @Override
                public final void a(mza mzaVar3, float f3, float f4) {
                    int i;
                    j56 j56Var = j56.this;
                    f56 f56Var = j56Var.D0;
                    float f5 = f3 / 1000.0f;
                    j56Var.o1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(j56Var.o1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(j56Var.o1, 0.25f) / 0.25f));
                    e56 e56Var = j56Var.h1;
                    float f7 = j56Var.o1;
                    boolean z3 = z;
                    e56Var.I1(z3, f7);
                    j56Var.c0.setProgress(j56Var.o1);
                    j56Var.b0.setProgress(j56Var.o1);
                    j56Var.G0.setTranslationY(bm.M(32.0f) * j56Var.o1);
                    if (zArr[0]) {
                        float f8 = j56Var.o1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = bm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        f56Var.setTranslationY(translationY - (M * i));
                    }
                    f56Var.invalidate();
                    if (viewGroup == j56Var.V0) {
                        j56Var.E0.invalidate();
                    }
                }
            });
            this.n1.a(new r46(this, z, (byte) 1));
            this.n1.h();
            if (z) {
                e56 e56Var = this.h1;
                e56Var.setVisibility(0);
                e56Var.setSelectedColorIndex(qf8.e(this.q1).d());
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
        d46 d46Var;
        if (!this.M1 && !this.L1) {
            Z(true);
            return;
        }
        boolean z = this.L1;
        if (z && (d46Var = ((yk8) this).U1.L1) != null) {
            d46Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            g74 g74Var = this.t0;
            if (g74Var instanceof wvb) {
                bm.H3(((wvb) g74Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        z38 z38Var = this.V0;
        if (i == 1) {
            o54 o54Var = this.K1;
            if (o54Var != null && o54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            o54 o54Var2 = this.K1;
            if (o54Var2 != null && o54Var2.d1 != dlc.t0) {
                removeView(o54Var2);
                o54Var2 = null;
                this.K1 = null;
            }
            if (o54Var2 == null) {
                o54 o54Var3 = new o54(null, true, false, false, getContext(), false, null, null, true, this.r1, false, false);
                this.K1 = o54Var3;
                o54Var3.V0 = true;
                o54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.K1.setForseMultiwindowLayout(true);
                }
                this.K1.setDelegate(new b56(this));
                addView(this.K1);
            }
            this.K1.setVisibility(0);
            this.L1 = true;
            o54 o54Var4 = this.K1;
            if (this.P1 <= 0) {
                if (bm.R1()) {
                    this.P1 = bm.M(150.0f);
                } else {
                    this.P1 = lj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.Q1;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.Q1 = i2;
                } else {
                    i2 = lj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.Q1 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.P1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o54Var4.getLayoutParams();
            layoutParams.height = i2;
            o54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                g74 g74Var = this.t0;
                if (g74Var instanceof wvb) {
                    bm.w1(((wvb) g74Var).getEditText());
                }
            }
            this.O1 = i2;
            requestLayout();
            d46 d46Var = ((yk8) this).U1.L1;
            if (d46Var != null) {
                d46Var.a();
            }
            p02 emojiButton = z38Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            getHeight();
            if (!z && !this.M1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O1, 0.0f);
                ofFloat.addUpdateListener(new o46(this, (byte) 1));
                ofFloat.addListener(new a56(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        p02 emojiButton2 = z38Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(n02.e, true);
        }
        o54 o54Var5 = this.K1;
        if (o54Var5 != null) {
            this.L1 = false;
            if (bm.D || bm.E) {
                o54Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.O1 = 0;
        }
        d46 d46Var2 = ((yk8) this).U1.L1;
        if (d46Var2 != null) {
            d46Var2.a();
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
        fArr[1] = (point.y / 2.0f) + ((float) ct8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, j56 j56Var, int i, int i2, int i3) {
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
            this.t1.setDispatchKeyEventListener(new q46(this));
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
        this.s1.showAtLocation(j56Var, i, i2 - (this.t1.getMeasuredWidth() / 2), i3 - this.t1.getMeasuredHeight());
        o8.i(this.t1);
    }

    @Override
    public final void updateColors() {
        this.p1.setColor(-15132391);
    }

    @Override
    public final int[] v(g74 g74Var) {
        return b0(g74Var);
    }

    public final void v0(boolean z) {
        float f;
        if (this.f1 != z) {
            this.f1 = z;
            mza mzaVar = this.g1;
            if (mzaVar != null) {
                mzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            mza mzaVar2 = new mza(new uo4(f));
            this.g1 = mzaVar2;
            nza nzaVar = new nza();
            if (!z) {
                f2 = 0.0f;
            }
            nzaVar.i = f2;
            nzaVar.b(1250.0f);
            nzaVar.a(1.0f);
            mzaVar2.m = nzaVar;
            if (z) {
                l48 l48Var = this.W0;
                l48Var.setAlpha(0.0f);
                l48Var.setVisibility(0);
            }
            this.g1.b(new p20(this, (byte) 5));
            this.g1.a(new r46(this, z, (byte) 0));
            this.g1.h();
        }
    }

    @Override
    public final qf8 w() {
        return qf8.e(this.q1);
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

    public final PointF x0(g74 g74Var) {
        float f = 200.0f;
        ku6 ku6Var = this.i0;
        if (ku6Var != null) {
            f = 200.0f / ku6Var.c;
        }
        if (g74Var != null) {
            PointF position = g74Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (ku6Var != null) {
            f2 = 100.0f / ku6Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                d56 d56Var = this.A0;
                if (i >= d56Var.getChildCount()) {
                    break;
                }
                View childAt = d56Var.getChildAt(i);
                if (childAt instanceof g74) {
                    PointF position2 = ((g74) childAt).getPosition();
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
            qf8 e = qf8.e(i3);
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
            int c = qf8.e(i3).c();
            jqb jqbVar = this.l1;
            jqbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.z1 = z2;
            o0(jqbVar, null);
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
        u0(new n46(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            d56 d56Var = this.A0;
            if (i < d56Var.getChildCount()) {
                View childAt = d56Var.getChildAt(i);
                if (childAt != this.t0) {
                    if (childAt instanceof g74) {
                        g74 g74Var = (g74) childAt;
                        if (!g74Var.n0 && g74Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((g74) childAt).m();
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
