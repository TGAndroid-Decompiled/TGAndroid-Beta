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
public abstract class l46 extends cva implements v28, n64, r28, ava, nu7 {
    public rvb A0;
    public z36 A1;
    public final FrameLayout B0;
    public final av4 B1;
    public final h46 C0;
    public boolean C1;
    public final jd D0;
    public final fn D1;
    public final FrameLayout E0;
    public final Paint E1;
    public h7 F0;
    public final Paint F1;
    public int G0;
    public rm0 G1;
    public int H0;
    public final float[] H1;
    public float I0;
    public final int[] I1;
    public ValueAnimator J0;
    public y44 J1;
    public boolean K0;
    public boolean K1;
    public final p48 L0;
    public boolean L1;
    public final w64 M0;
    public boolean M1;
    public ArrayList N0;
    public int N1;
    public final int O0;
    public int O1;
    public BigInteger P0;
    public int P1;
    public TextView Q0;
    public int Q1;
    public TextView R0;
    public boolean R1;
    public TextView S0;
    public final w28 T0;
    public final t28 U0;
    public final e38 V0;
    public final ImageView W0;
    public final LinearLayout X0;
    public final TextView Y0;
    public final TextView Z0;
    public final j28 a0;
    public final TextView a1;
    public final o28 b0;
    public final Paint b1;
    public float c0;
    public final Paint c1;
    public final Bitmap d0;
    public float d1;
    public final Bitmap e0;
    public boolean e1;
    public final ghc f0;
    public zxa f1;
    public final dr3 g0;
    public final g46 g1;
    public final nt6 h0;
    public final Paint h1;
    public float i0;
    public final Paint i1;
    public float j0;
    public final Paint j1;
    public float k0;
    public final rob k1;
    public float l0;
    public boolean l1;
    public float m0;
    public zxa m1;
    public float n0;
    public float n1;
    public float o0;
    public final Paint o1;
    public boolean p0;
    public final int p1;
    public float q0;
    public final m36 q1;
    public wua r0;
    public o8 r1;
    public p64 s0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout s1;
    public boolean t0;
    public Rect t1;
    public int u0;
    public Runnable u1;
    public final boolean v0;
    public final le8 v1;
    public final e46 w0;
    public boolean w1;
    public final vb x0;
    public float x1;
    public final b6 y0;
    public boolean y1;
    public final f46 z0;
    public final qd1 z1;

    public l46(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, nt6 nt6Var, kh8 kh8Var, final ewb ewbVar) {
        super(context, activity);
        qd1 qd1Var;
        float f;
        boolean z;
        int i3;
        xx3[] xx3VarArr;
        vd1 vd1Var;
        boolean z2 = false;
        this.G0 = 0;
        this.H0 = -1;
        final vj8 vj8Var = (vj8) this;
        this.M0 = new w64(vj8Var, (byte) 14);
        this.b1 = new Paint(1);
        this.c1 = new Paint(1);
        this.h1 = new Paint(1);
        this.i1 = new Paint(1);
        this.j1 = new Paint(1);
        rob robVar = new rob(1.0f, 0.016773745f, -1);
        this.k1 = robVar;
        this.o1 = new Paint(1);
        av4 av4Var = new av4(vj8Var);
        this.B1 = av4Var;
        this.C1 = false;
        this.D1 = new fn(350L, (View) this, r63.h);
        this.E1 = new Paint(1);
        Paint paint = new Paint(1);
        this.F1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.H1 = new float[2];
        this.I1 = new int[2];
        new ow3(vj8Var, (byte) 20);
        setDelegate(this);
        this.p1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.H(i)) {
            qd1Var = new qd1(captionsVideoFile, av4Var);
        } else {
            qd1Var = null;
        }
        this.z1 = qd1Var;
        if (qd1Var != null) {
            qd1Var.d = new cb5(vj8Var, (byte) 27);
        }
        this.q1 = new ewb() {
            @Override
            public final boolean b() {
                return jwb.I.o();
            }

            @Override
            public final void c(float f2, float f3, int i4, int i5) {
                jwb.q(f2, f3, i4, i5);
            }

            @Override
            public final ColorFilter d() {
                return jwb.v3;
            }

            @Override
            public final Paint e(String str) {
                return jwb.U0(str);
            }

            @Override
            public final boolean f() {
                return uma.C0;
            }

            @Override
            public final int g(int i4) {
                return j(i4);
            }

            @Override
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override
            public final boolean h() {
                return false;
            }

            @Override
            public final int j(int i4) {
                if (i4 == jwb.G8) {
                    return -14145495;
                }
                if (i4 != jwb.E8) {
                    if (i4 == jwb.h5) {
                        return -14737633;
                    }
                    if (i4 == jwb.j5) {
                        return -592138;
                    }
                    if (i4 == jwb.r5) {
                        return -8553091;
                    }
                    if (i4 != jwb.zf) {
                        if (i4 == jwb.Cf) {
                            return -1610612736;
                        }
                        if (i4 == jwb.Ff || i4 == jwb.Jf || i4 == jwb.Ef) {
                            return -9539985;
                        }
                        if (i4 != jwb.G6) {
                            int i5 = jwb.Bi;
                            if (i4 == i5) {
                                return -11754001;
                            }
                            if (i4 == jwb.i6) {
                                return 536870911;
                            }
                            if (i4 != jwb.ui && i4 != jwb.ti && i4 != jwb.vi) {
                                if (i4 == jwb.wi) {
                                    return 352321535;
                                }
                                if (i4 != jwb.Bf && i4 != i5) {
                                    if (i4 == jwb.Af) {
                                        return 780633991;
                                    }
                                    if (i4 == jwb.a7) {
                                        return -15921907;
                                    }
                                    if (i4 == jwb.m7) {
                                        return -12500671;
                                    }
                                    if (i4 == jwb.l7) {
                                        return -13133079;
                                    }
                                    if (i4 == jwb.n7) {
                                        return -1;
                                    }
                                    if (i4 == jwb.d6) {
                                        return -15198183;
                                    }
                                    if (i4 == jwb.d7) {
                                        return -16777216;
                                    }
                                    ewb ewbVar2 = ewb.this;
                                    if (ewbVar2 != null) {
                                        return ewbVar2.j(i4);
                                    }
                                    return jwb.x0(null, i4, false);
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
            public final int l(int i4) {
                return j(i4);
            }

            @Override
            public final ewb i() {
                return this;
            }

            @Override
            public final void k(int i4, int i5) {
            }
        };
        this.h0 = nt6Var;
        this.v0 = context instanceof BubbleActivity;
        le8 e = le8.e(i);
        this.v1 = e;
        e.i(0, true);
        robVar.a = e.c();
        robVar.c = e.i;
        dr3 dr3Var = new dr3("Paint", true);
        this.g0 = dr3Var;
        this.d0 = bitmap;
        this.e0 = bitmap2;
        this.O0 = i2;
        ghc ghcVar = new ghc();
        this.f0 = ghcVar;
        byte b = 2;
        ghcVar.a = new c35(vj8Var, (byte) 17);
        e46 e46Var = new e46(vj8Var, context, new x48(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.w0 = e46Var;
        e46Var.setDelegate(new it4(vj8Var, kh8Var, false, (byte) 5));
        e46Var.setUndoStore(ghcVar);
        e46Var.setQueue(dr3Var);
        e46Var.setVisibility(4);
        addView(e46Var, b1f.e(-1, -1, 51));
        vb vbVar = new vb((byte) 19, context, vj8Var);
        this.x0 = vbVar;
        vbVar.setVisibility(4);
        addView(vbVar, b1f.e(-1, -1, 51));
        f46 f46Var = new f46(vj8Var, context, new dd3(vj8Var, (byte) 17));
        this.z0 = f46Var;
        addView(f46Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            vd1 vd1Var2 = null;
            f = 2.0f;
            while (i4 < size) {
                umc umcVar = (umc) arrayList.get(i4);
                byte b2 = umcVar.a;
                if (b2 == 0) {
                    ?? Y = Y(umcVar.C, umcVar.B, z2);
                    if ((umcVar.b & 2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = umcVar.q;
                    layoutParams.height = umcVar.r;
                    i3 = i4;
                    vd1Var = Y;
                } else if (b2 == 11) {
                    if (vd1Var2 != null) {
                        vd1Var2.u(umcVar.V, umcVar.W, umcVar.j, umcVar.X);
                        i3 = i4;
                        i4 = i3 + 1;
                        z2 = false;
                        b = 2;
                    } else {
                        vd1 W = W();
                        W.setType(umcVar.b);
                        W.setTypeface(umcVar.n);
                        W.setBaseFontSize(umcVar.m);
                        q0(W, umcVar.p);
                        rob swatch = W.getSwatch();
                        swatch.a = umcVar.l;
                        W.setSwatch(swatch);
                        W.u(umcVar.V, umcVar.W, umcVar.j, umcVar.X);
                        i3 = i4;
                        vd1 vd1Var3 = W;
                        vd1Var2 = vd1Var3;
                        vd1Var = vd1Var3;
                    }
                } else if (b2 == 1) {
                    ?? Z = Z(z2);
                    Z.setType(umcVar.b);
                    Z.setTypeface(umcVar.n);
                    Z.setBaseFontSize(umcVar.m);
                    SpannableString spannableString = new SpannableString(umcVar.j);
                    ArrayList arrayList2 = umcVar.k;
                    int size2 = arrayList2.size();
                    ArrayList arrayList3 = arrayList2;
                    for (int i5 = z2; i5 < size2; i5++) {
                        tmc tmcVar = (tmc) arrayList3.get(i5);
                        int i6 = i4;
                        an anVar = new an(tmcVar.document_id, Z.getFontMetricsInt());
                        int i7 = tmcVar.offset;
                        spannableString.setSpan(anVar, i7, tmcVar.length + i7, 33);
                        arrayList3 = arrayList3;
                        size2 = size2;
                        i4 = i6;
                    }
                    i3 = i4;
                    CharSequence m = ay3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                    if ((m instanceof Spanned) && (xx3VarArr = (xx3[]) ((Spanned) m).getSpans(0, m.length(), xx3.class)) != null) {
                        for (xx3 xx3Var : xx3VarArr) {
                            xx3Var.b = 0.85f;
                        }
                    }
                    Z.setText(m);
                    q0(Z, umcVar.p);
                    rob swatch2 = Z.getSwatch();
                    swatch2.a = umcVar.l;
                    Z.setSwatch(swatch2);
                    vd1Var = Z;
                } else {
                    i3 = i4;
                    byte b3 = b;
                    if (b2 == b3) {
                        ?? X = X(umcVar.j, false);
                        X.D0 = false;
                        if ((umcVar.b & b3) != 0) {
                            X.r(false);
                        }
                        if ((umcVar.b & 16) != 0) {
                            X.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                        layoutParams2.width = umcVar.q;
                        layoutParams2.height = umcVar.r;
                        vd1Var = X;
                    } else {
                        i4 = i3 + 1;
                        z2 = false;
                        b = 2;
                    }
                }
                vd1Var.setX((umcVar.c * this.r0.a) - (((1.0f - umcVar.v) * umcVar.q) / 2.0f));
                vd1Var.setY((umcVar.d * this.r0.b) - (((1.0f - umcVar.v) * umcVar.r) / 2.0f));
                vd1Var.setPosition(new PointF((umcVar.q / 2.0f) + vd1Var.getX(), (umcVar.r / 2.0f) + vd1Var.getY()));
                vd1Var.setScale(umcVar.v);
                vd1Var.setRotation((float) (((-umcVar.e) / 3.141592653589793d) * 180.0d));
                i4 = i3 + 1;
                z2 = false;
                b = 2;
            }
        } else {
            f = 2.0f;
        }
        this.z0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.y0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.B0 = frameLayout;
        frameLayout.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, b1f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
        imageView.setBackground(jwb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                vj8 vj8Var2 = vj8Var;
                switch (b4) {
                    case 0:
                        e46 e46Var2 = vj8Var2.w0;
                        if (e46Var2 != null && (e46Var2.getCurrentBrush() instanceof d21)) {
                            e46Var2.b();
                            vj8Var2.T0.setSelectedIndex(1);
                            vj8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        vj8Var2.f0.c();
                        return;
                    case 1:
                        e46 e46Var3 = vj8Var2.w0;
                        ghc ghcVar2 = vj8Var2.f0;
                        if (ghcVar2.a()) {
                            if (e46Var3 != null && (e46Var3.getCurrentBrush() instanceof d21)) {
                                e46Var3.b();
                                vj8Var2.T0.setSelectedIndex(1);
                                vj8Var2.s((e21) e21.a.get(0));
                            }
                            e46Var3.a();
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            vj8Var2.z0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        p64 p64Var = vj8Var2.s0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (vj8Var2.K1) {
                            vj8Var2.c0(false);
                        }
                        vj8Var2.m0(vj8Var2.s0);
                        vj8Var2.n0(null, true);
                        return;
                    default:
                        vj8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, b1f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.X0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(jwb.f0(822083583, 7, -1));
        linearLayout.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(jh6.M0(2131746925, null));
        linearLayout.addView(ah4.k(context, 2131232558), b1f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, b1f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 8));
        frameLayout.addView(linearLayout, b1f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.Y0 = textView2;
        textView2.setBackground(jwb.f0(822083583, 7, -1));
        textView2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        textView2.setText(jh6.M0(2131746937, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(am.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                vj8 vj8Var2 = vj8Var;
                switch (b4) {
                    case 0:
                        e46 e46Var2 = vj8Var2.w0;
                        if (e46Var2 != null && (e46Var2.getCurrentBrush() instanceof d21)) {
                            e46Var2.b();
                            vj8Var2.T0.setSelectedIndex(1);
                            vj8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        vj8Var2.f0.c();
                        return;
                    case 1:
                        e46 e46Var3 = vj8Var2.w0;
                        ghc ghcVar2 = vj8Var2.f0;
                        if (ghcVar2.a()) {
                            if (e46Var3 != null && (e46Var3.getCurrentBrush() instanceof d21)) {
                                e46Var3.b();
                                vj8Var2.T0.setSelectedIndex(1);
                                vj8Var2.s((e21) e21.a.get(0));
                            }
                            e46Var3.a();
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            vj8Var2.z0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        p64 p64Var = vj8Var2.s0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (vj8Var2.K1) {
                            vj8Var2.c0(false);
                        }
                        vj8Var2.m0(vj8Var2.s0);
                        vj8Var2.n0(null, true);
                        return;
                    default:
                        vj8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = zr8.l(frameLayout, textView2, b1f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Z0 = l;
        l.setBackground(jwb.f0(822083583, 7, -1));
        l.setText(jh6.M0(2131752060, null));
        l.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(am.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                vj8 vj8Var2 = vj8Var;
                switch (b4) {
                    case 0:
                        e46 e46Var2 = vj8Var2.w0;
                        if (e46Var2 != null && (e46Var2.getCurrentBrush() instanceof d21)) {
                            e46Var2.b();
                            vj8Var2.T0.setSelectedIndex(1);
                            vj8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        vj8Var2.f0.c();
                        return;
                    case 1:
                        e46 e46Var3 = vj8Var2.w0;
                        ghc ghcVar2 = vj8Var2.f0;
                        if (ghcVar2.a()) {
                            if (e46Var3 != null && (e46Var3.getCurrentBrush() instanceof d21)) {
                                e46Var3.b();
                                vj8Var2.T0.setSelectedIndex(1);
                                vj8Var2.s((e21) e21.a.get(0));
                            }
                            e46Var3.a();
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            vj8Var2.z0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        p64 p64Var = vj8Var2.s0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (vj8Var2.K1) {
                            vj8Var2.c0(false);
                        }
                        vj8Var2.m0(vj8Var2.s0);
                        vj8Var2.n0(null, true);
                        return;
                    default:
                        vj8Var2.n0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = zr8.l(frameLayout, l, b1f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.a1 = l2;
        l2.setBackground(jwb.f0(822083583, 7, -1));
        l2.setText(jh6.M0(2131751313, null));
        l2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(am.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                vj8 vj8Var2 = vj8Var;
                switch (b4) {
                    case 0:
                        e46 e46Var2 = vj8Var2.w0;
                        if (e46Var2 != null && (e46Var2.getCurrentBrush() instanceof d21)) {
                            e46Var2.b();
                            vj8Var2.T0.setSelectedIndex(1);
                            vj8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        vj8Var2.f0.c();
                        return;
                    case 1:
                        e46 e46Var3 = vj8Var2.w0;
                        ghc ghcVar2 = vj8Var2.f0;
                        if (ghcVar2.a()) {
                            if (e46Var3 != null && (e46Var3.getCurrentBrush() instanceof d21)) {
                                e46Var3.b();
                                vj8Var2.T0.setSelectedIndex(1);
                                vj8Var2.s((e21) e21.a.get(0));
                            }
                            e46Var3.a();
                            ghcVar2.c.clear();
                            ghcVar2.b.clear();
                            am.f3(new hub(ghcVar2, (byte) 22));
                            vj8Var2.z0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        p64 p64Var = vj8Var2.s0;
                        if (p64Var instanceof bub) {
                            am.w1(((bub) p64Var).getFocusedView());
                        }
                        if (vj8Var2.K1) {
                            vj8Var2.c0(false);
                        }
                        vj8Var2.m0(vj8Var2.s0);
                        vj8Var2.n0(null, true);
                        return;
                    default:
                        vj8Var2.n0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, b1f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        h46 h46Var = new h46(vj8Var, context);
        this.C0 = h46Var;
        h46Var.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), 0);
        h46Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(h46Var, b1f.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        w28 w28Var = new w28(context, z);
        this.T0 = w28Var;
        w28Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        w28Var.setDelegate(this);
        w28Var.setSelectedIndex(1);
        h46Var.addView(w28Var, b1f.c(48.0f, -1));
        t28 t28Var = new t28(context);
        this.U0 = t28Var;
        t28Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        t28Var.setVisibility(8);
        t28Var.setDelegate(this);
        t28Var.setAlignment(le8.e(i).g);
        h46Var.addView(t28Var, b1f.c(48.0f, -1));
        jd jdVar = new jd(vj8Var, context);
        this.D0 = jdVar;
        addView(jdVar, b1f.c(-1.0f, -1));
        e38 e38Var = new e38(context);
        this.V0 = e38Var;
        e38Var.setVisibility(8);
        e38Var.setOnItemClickListener(new lk4(vj8Var, (byte) 8));
        t28Var.setTypefaceListView(e38Var);
        jdVar.addView(e38Var, b1f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.b1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b1.setColor(1728053247);
        this.b1.setStrokeWidth(Math.max(2, am.M(1.0f)));
        this.c1.setColor(jwb.w0(jwb.G8, this.q1));
        g46 g46Var = new g46(vj8Var, context);
        this.g1 = g46Var;
        g46Var.setVisibility(8);
        g46Var.setColorPalette(le8.e(i));
        g46Var.setColorListener(new o36(vj8Var, (byte) 0));
        h46Var.addView(g46Var, b1f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        j28 j28Var = new j28(context);
        this.a0 = j28Var;
        j28Var.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        j28Var.setBackground(jwb.f0(1090519039, 1, -1));
        h46Var.addView(j28Var, b1f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        o28 o28Var = new o28(context);
        this.b0 = o28Var;
        o28Var.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        o28Var.setBackground(jwb.f0(1090519039, 1, -1));
        o28Var.setOnClickListener(new n15(vj8Var, context, bitmap2, (byte) 5));
        h46Var.addView(o28Var, b1f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        p48 p48Var = new p48(context);
        this.L0 = p48Var;
        p48Var.setColorSwatch(this.k1);
        p48Var.setRenderView(this.w0);
        p48Var.setValueOverride(this.M0);
        this.k1.c = this.M0.get();
        p48Var.setOnUpdate(new t23(vj8Var, i, (byte) 19));
        addView(p48Var, b1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.E0 = frameLayout2;
        addView(frameLayout2, b1f.c(-1.0f, -1));
        this.j1.setStyle(style);
        this.j1.setStrokeWidth(am.M(f));
        o0(this.k1, null);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = am.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), am.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.G0 == 2) {
            return this.U0;
        }
        return this.T0;
    }

    private int getFrameRotation() {
        int i = this.O0;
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

    private wua getPaintingSize() {
        int i;
        wua wuaVar = this.r0;
        if (wuaVar != null) {
            return wuaVar;
        }
        Bitmap bitmap = this.d0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = uma.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        wua wuaVar2 = new wua(width, height);
        float f = i;
        wuaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        wuaVar2.b = floor;
        if (floor > f) {
            wuaVar2.b = f;
            wuaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.r0 = wuaVar2;
        return wuaVar2;
    }

    public static void q0(bub bubVar, int i) {
        int i2;
        bubVar.setAlign(i);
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
        bubVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = jh6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        bubVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        rob robVar = this.k1;
        int i2 = robVar.a;
        robVar.a = i;
        o0(robVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bo(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.u0 = i;
        p64 p64Var = this.s0;
        if (p64Var instanceof bub) {
            ((bub) p64Var).setType(i);
        }
        le8 e = le8.e(this.p1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.U0.setOutlineType(i);
    }

    public void setTextWeightRange(p64 p64Var) {
        boolean z = p64Var instanceof vd1;
        p48 p48Var = this.L0;
        if (z) {
            p48Var.b(0.3f, 1.1f);
        } else {
            p48Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.F0 = h7Var;
        h7Var.setClipToPadding(false);
        this.F0.setOrientation(0);
        this.C0.addView(this.F0, b1f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.Q0 = textView;
        textView.setText(jh6.M0(2131746935, null).toUpperCase());
        TextView textView2 = this.Q0;
        int i = jwb.i6;
        m36 m36Var = this.q1;
        hxb.R(textView2, jwb.f0(jwb.w0(i, m36Var), 7, -1), null, hxb.M(i), m36Var);
        this.Q0.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        this.Q0.setTextColor(-1);
        this.Q0.setTextSize(1, 14.0f);
        this.Q0.setGravity(1);
        this.Q0.setTypeface(am.o());
        this.Q0.setSingleLine();
        this.Q0.setOnClickListener(new l36(this, (byte) 0));
        this.F0.addView(this.Q0, b1f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.R0 = textView3;
        textView3.setText(jh6.M0(2131746934, null).toUpperCase());
        hxb.R(this.R0, jwb.f0(jwb.w0(i, m36Var), 7, -1), null, hxb.M(i), m36Var);
        this.R0.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        this.R0.setOnClickListener(new l36(this, (byte) 1));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(am.o());
        this.R0.setAlpha(0.6f);
        this.R0.setSingleLine();
        this.F0.addView(this.R0, b1f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.S0 = textView4;
        textView4.setText(jh6.M0(2131746933, null).toUpperCase());
        hxb.R(this.S0, jwb.f0(jwb.w0(i, m36Var), 7, -1), null, hxb.M(i), m36Var);
        this.S0.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(am.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.S0.setOnClickListener(new l36(this, (byte) 4));
        this.F0.addView(this.S0, b1f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(p64 p64Var) {
        int[] b0 = b0(p64Var);
        u0(new w36(this, p64Var, (byte) 2), this, 51, b0[0], b0[1] - am.M(32.0f));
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
        if (i > am.M(50.0f) && this.L1 && !am.E && !am.R1()) {
            if (z) {
                this.P1 = i;
                li7.d1().edit().putInt("kbd_height_land3", this.P1).commit();
            } else {
                this.O1 = i;
                li7.d1().edit().putInt("kbd_height", this.O1).commit();
            }
        }
        if (this.K1) {
            if (z) {
                i2 = this.P1;
            } else {
                i2 = this.O1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.J1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = am.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.J1.setLayoutParams(layoutParams);
                this.N1 = layoutParams.height;
                requestLayout();
                f36 f36Var = ((vj8) this).T1.L1;
                if (f36Var != null) {
                    f36Var.a();
                }
                getHeight();
            }
        }
        if (this.Q1 == i && this.R1 == z) {
            getHeight();
            return;
        }
        this.Q1 = i;
        this.R1 = z;
        boolean z4 = this.L1;
        p64 p64Var = this.s0;
        if (p64Var instanceof bub) {
            if (((bub) p64Var).getEditText().isFocused() && i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.L1 = z2;
        } else {
            this.L1 = false;
            z2 = false;
        }
        if (z2 && this.K1) {
            t0(0);
        }
        if (this.N1 != 0 && !(z3 = this.L1) && z3 != z4 && !this.K1) {
            this.N1 = 0;
            requestLayout();
            f36 f36Var2 = ((vj8) this).T1.L1;
            if (f36Var2 != null) {
                f36Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new w36(this, (p64) view, (byte) 1)).start();
    }

    public final PointF V() {
        nt6 nt6Var;
        wua paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.h0 != null) {
            double radians = (float) Math.toRadians(-(nt6Var.k + nt6Var.d));
            float cos = (float) ((Math.cos(radians) * nt6Var.a) - (Math.sin(radians) * nt6Var.b));
            float d = (float) zr8.d(radians, nt6Var.b, Math.sin(radians) * nt6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final vd1 W() {
        ((vj8) this).T1.h0.isFocusable();
        wua paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        vd1 vd1Var = new vd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new rob(1.0f, this.k1.c, -1));
        float f = paintingSize.a / 9.0f;
        p36 p36Var = new p36(this, (byte) 2);
        vd1Var.y0 = (int) (0.5f * f);
        vd1Var.z0 = (int) (f * 2.0f);
        vd1Var.A0 = p36Var;
        vd1Var.B0 = true;
        vd1Var.setStickyX(2);
        vd1Var.setDelegate(this);
        vd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        vd1Var.setTypeface(le8.e(this.p1).j);
        vd1Var.setType(3);
        qd1 qd1Var = this.z1;
        if (qd1Var != null) {
            qd1Var.b(vd1Var);
        } else {
            final av4 av4Var = this.B1;
            Objects.requireNonNull(av4Var);
            vd1Var.setPositionProvider(new c35(av4Var, (byte) 19));
            vd1Var.setOnEditing(new xkc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            av4Var.k(((Boolean) obj).booleanValue());
                            return;
                        default:
                            av4Var.Q(((Long) obj).longValue());
                            return;
                    }
                }
            });
            vd1Var.setOnSeek(new xkc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            av4Var.k(((Boolean) obj).booleanValue());
                            return;
                        default:
                            av4Var.Q(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.z0.addView(vd1Var, b1f.c(-2.0f, -2));
        q0(vd1Var, 1);
        nt6 nt6Var = this.h0;
        if (nt6Var != null) {
            vd1Var.j(1.0f / nt6Var.c);
            vd1Var.f(-(nt6Var.k + nt6Var.d));
        }
        return vd1Var;
    }

    public final hh8 X(String str, boolean z) {
        float f;
        wua wuaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            lf4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        f46 f46Var = this.z0;
        if (i > 0) {
            float floor = (float) Math.floor(f46Var.getMeasuredWidth() * 0.5d);
            wuaVar = new wua(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(f46Var.getMeasuredHeight() * 0.5d);
            wuaVar = new wua(f * floor2, floor2);
        }
        wua wuaVar2 = wuaVar;
        Pair O0 = am.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = wuaVar2.a;
            wuaVar2.a = wuaVar2.b;
            wuaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        hh8 hh8Var = new hh8(context, V, wuaVar2, str, intValue);
        hh8Var.setDelegate(this);
        f46Var.addView(hh8Var);
        if (z) {
            l0(hh8Var);
            n0(hh8Var, true);
        }
        return hh8Var;
    }

    public final defpackage.b46 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l46.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):b46");
    }

    public final bub Z(boolean z) {
        ((vj8) this).T1.h0.isFocusable();
        wua paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        bub bubVar = new bub(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.k1, this.u0);
        float f = paintingSize.a / 9.0f;
        p36 p36Var = new p36(this, (byte) 3);
        bubVar.y0 = (int) (0.5f * f);
        bubVar.z0 = (int) (f * 2.0f);
        bubVar.A0 = p36Var;
        float f2 = x0.x;
        f46 f46Var = this.z0;
        if (f2 == f46Var.getMeasuredWidth() / 2.0f) {
            bubVar.setStickyX(2);
        }
        if (x0.y == f46Var.getMeasuredHeight() / 2.0f) {
            bubVar.setStickyY(2);
        }
        bubVar.setDelegate(this);
        bubVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.p1;
        bubVar.setTypeface(le8.e(i).j);
        bubVar.setType(le8.e(i).h);
        f46Var.addView(bubVar, b1f.c(-2.0f, -2));
        nt6 nt6Var = this.h0;
        if (nt6Var != null) {
            bubVar.j(1.0f / nt6Var.c);
            bubVar.f(-(nt6Var.k + nt6Var.d));
        }
        if (z) {
            l0(bubVar);
            bubVar.q();
            n0(bubVar, false);
            bubVar.getFocusedView().requestFocus();
            am.H3(bubVar.getFocusedView());
            this.t0 = true;
            int i2 = le8.e(i).g;
            t28 t28Var = this.U0;
            t28Var.d(i2, true);
            t28Var.setOutlineType(le8.e(i).h);
        }
        return bubVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        p64 p64Var = this.s0;
        if ((p64Var instanceof bub) && !this.t0) {
            bub bubVar = (bub) p64Var;
            if (bubVar instanceof vd1) {
                vd1 vd1Var = (vd1) bubVar;
                vd1Var.z();
                if (vd1Var.E0 == null) {
                    return;
                }
            }
            this.t0 = true;
            bubVar.q();
            View focusedView = bubVar.getFocusedView();
            focusedView.requestFocus();
            am.H3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G8));
        hashSet.add(Integer.valueOf(jwb.h5));
        hashSet.add(Integer.valueOf(jwb.j5));
        hashSet.add(Integer.valueOf(jwb.r5));
        hashSet.add(Integer.valueOf(jwb.zf));
        hashSet.add(Integer.valueOf(jwb.Cf));
        hashSet.add(Integer.valueOf(jwb.Ff));
        hashSet.add(Integer.valueOf(jwb.Jf));
        hashSet.add(Integer.valueOf(jwb.Ef));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.Bi));
        hashSet.add(Integer.valueOf(jwb.ui));
        hashSet.add(Integer.valueOf(jwb.ti));
        hashSet.add(Integer.valueOf(jwb.vi));
        hashSet.add(Integer.valueOf(jwb.wi));
        hashSet.add(Integer.valueOf(jwb.Bf));
        hashSet.add(Integer.valueOf(jwb.Af));
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.m7));
        hashSet.add(Integer.valueOf(jwb.l7));
        hashSet.add(Integer.valueOf(jwb.n7));
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.d7));
    }

    @Override
    public final void b() {
        setTextType((this.u0 + 1) % 4);
    }

    public final int[] b0(p64 p64Var) {
        float[] fArr = this.H1;
        fArr[0] = p64Var.getWidth() / 2.0f;
        fArr[1] = p64Var.getHeight() / 2.0f;
        p64Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + p64Var.getLeft();
        fArr[1] = fArr[1] + p64Var.getTop();
        ViewParent parent = p64Var.getParent();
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
        int[] iArr = this.I1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = am.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.z0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) zr8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        p64 p64Var = this.s0;
        if (p64Var instanceof bub) {
            q0((bub) p64Var, i);
            le8 e = le8.e(this.p1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        if (this.K1) {
            t0(0);
        }
        if (z) {
            y44 y44Var = this.J1;
            if (y44Var != null && y44Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.J1.getMeasuredHeight());
                ofFloat.addUpdateListener(new q36(this, (byte) 0));
                this.M1 = true;
                ofFloat.addListener(new c46(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(jb.w);
                ofFloat.start();
                return;
            }
            d0();
        }
    }

    public final void d0() {
        y44 y44Var;
        f36 f36Var;
        if (this.N1 > 0 && (f36Var = ((vj8) this).T1.L1) != null) {
            f36Var.a();
        }
        if (!this.K1 && (y44Var = this.J1) != null && y44Var.getVisibility() != 8) {
            this.J1.setVisibility(8);
        }
        this.N1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f46 f46Var;
        bub bubVar;
        String str;
        if (i == ru7.H5 && (f46Var = this.z0) != null) {
            for (int i3 = 0; i3 < f46Var.getChildCount(); i3++) {
                View childAt = f46Var.getChildAt(i3);
                if ((childAt instanceof bub) && (str = (bubVar = (bub) childAt).C0) != null) {
                    bubVar.setTypeface(str);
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
        nt6 nt6Var;
        b6 b6Var;
        int i = 0;
        f46 f46Var = this.z0;
        if (view == f46Var) {
            float d = this.D1.d(this.w1);
            if (d > 0.0f) {
                int r1 = jwb.r1(d, 1090519039);
                Paint paint = this.E1;
                paint.setShadowLayer(am.M(24.0f * d), 0.0f, 0.0f, r1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(f46Var.getX(), f46Var.getY());
                canvas.scale(f46Var.getScaleX(), f46Var.getScaleY(), f46Var.getWidth() / 2.0f, f46Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, f46Var.getWidth(), f46Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, f46Var.getWidth(), f46Var.getHeight(), this.F1);
                canvas.restore();
            }
        }
        if ((view == this.w0 || view == this.x0 || ((view == f46Var && f46Var.getClipChildren()) || (view == (b6Var = this.y0) && b6Var.getClipChildren()))) && (nt6Var = this.h0) != null) {
            canvas.save();
            if (!this.v0) {
                i = am.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = nt6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * nt6Var.e)) / nt6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * nt6Var.f)) / nt6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.l0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.N1) - currentActionBarHeight) - am.M(48.0f))) - scaleY) / 2.0f) + am.M(8.0f) + i + this.m0;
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
        Bitmap bitmap = this.e0;
        k43 k43Var = null;
        try {
            try {
                qa4 qa4Var = new qa4(getContext());
                qa4Var.g(1);
                qa4Var.f(1);
                qa4Var.b = false;
                ra4 a = qa4Var.a();
                if (!a.c.k()) {
                    if (o21.a) {
                        lf4.d("face detection is not operational");
                    }
                } else {
                    wo3 wo3Var = new wo3((byte) 4);
                    zd0 zd0Var = (zd0) wo3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    wo3Var.d = bitmap;
                    zd0Var.a = width;
                    zd0Var.b = height;
                    zd0Var.c = getFrameRotation();
                    if (((ByteBuffer) wo3Var.c) == null && ((Bitmap) wo3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(wo3Var);
                        ArrayList arrayList = new ArrayList();
                        wua paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            pa4 pa4Var = (pa4) h.get(h.keyAt(i));
                            int i2 = this.O0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            bg8 bg8Var = new bg8(pa4Var, bitmap, paintingSize, z);
                            if (bg8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(bg8Var);
                            }
                        }
                        this.N0 = arrayList;
                    } catch (Throwable th) {
                        lf4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                lf4.g(e, true);
                if (0 != 0) {
                    k43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                k43Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        le8 le8Var = this.v1;
        le8Var.h(intValue, true);
        le8Var.g();
        setNewColor(num.intValue());
        int d = le8Var.d();
        g46 g46Var = this.g1;
        g46Var.setSelectedColorIndex(d);
        g46Var.getAdapter().f();
    }

    public final void g0(Integer num) {
        setNewColor(num.intValue());
        s0(false);
    }

    public int getAdditionalBottom() {
        return am.M(24.0f);
    }

    public int getAdditionalTop() {
        return am.M(48.0f);
    }

    public View getCancelView() {
        return this.a0;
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
        nt6 nt6Var = this.h0;
        if (nt6Var != null) {
            return nt6Var.d + nt6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.b0;
    }

    public long getLcm() {
        return this.P0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        an[] anVarArr;
        f46 f46Var = this.z0;
        int childCount = f46Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = f46Var.getChildAt(i);
            if (childAt instanceof dcb) {
                TLRPC.Document sticker = ((dcb) childAt).getSticker();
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
            } else if (childAt instanceof bub) {
                CharSequence text = ((bub) childAt).getText();
                if ((text instanceof Spanned) && (anVarArr = (an[]) ((Spanned) text).getSpans(0, text.length(), an.class)) != null) {
                    for (an anVar : anVarArr) {
                        if (anVar != null) {
                            TLRPC.Document document = anVar.document;
                            if (document == null) {
                                document = pm.e(this.p1, anVar.getDocumentId());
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
        return this.c0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public ji9 getRenderView() {
        return this.w0;
    }

    public float getSelectedEntityBottom() {
        p64 p64Var = this.s0;
        f46 f46Var = this.z0;
        if (p64Var == null) {
            return getY() + f46Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        p64Var.getLocationInWindow(iArr);
        return (f46Var.getScaleY() * this.s0.getHeight()) + iArr[1];
    }

    public rvb getThanosEffect() {
        if (!rvb.c()) {
            return null;
        }
        if (this.A0 == null) {
            rvb rvbVar = new rvb(getContext(), new p36(this, (byte) 0));
            this.A0 = rvbVar;
            addView(rvbVar);
        }
        return this.A0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.s0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        e46 e46Var = this.w0;
        float translationX = ((x - e46Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / e46Var.getScaleX();
        float y = ((((motionEvent.getY() - e46Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + am.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / e46Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-e46Var.getRotation());
        double d2 = y;
        float measuredWidth = (e46Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (e46Var.getMeasuredHeight() / 2.0f) + ((float) zr8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        e46Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        dcb dcbVar;
        p64 p64Var = this.s0;
        if (p64Var != null) {
            PointF x0 = x0(p64Var);
            p64 p64Var2 = this.s0;
            boolean z = p64Var2 instanceof dcb;
            f46 f46Var = this.z0;
            if (z) {
                dcb dcbVar2 = new dcb(getContext(), (dcb) this.s0, x0);
                dcbVar2.setDelegate(this);
                f46Var.addView(dcbVar2);
                dcbVar = dcbVar2;
            } else if (p64Var2 instanceof bub) {
                bub bubVar = new bub(getContext(), (bub) this.s0, x0);
                bubVar.setDelegate(this);
                bubVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                f46Var.addView(bubVar, b1f.c(-2.0f, -2));
                dcbVar = bubVar;
            } else {
                dcbVar = null;
            }
            l0(dcbVar);
            n0(dcbVar, true);
        }
        o8 o8Var = this.r1;
        if (o8Var != null && o8Var.isShowing()) {
            this.r1.d(true);
        }
    }

    @Override
    public final boolean i(p64 p64Var) {
        return n0(p64Var, true);
    }

    public final void i0(boolean z) {
        int i;
        int i2;
        if (this.G0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.L0.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.C0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.B0.setLayerType(i3, null);
        }
    }

    public final boolean j0() {
        if (this.l1) {
            s0(false);
            return true;
        } else if (this.K1) {
            c0(true);
            return true;
        } else if (!this.t0) {
            return false;
        } else {
            n0(null, true);
            return true;
        }
    }

    public abstract void k0(boolean z);

    public final void l0(p64 p64Var) {
        if (p64Var == null) {
            return;
        }
        this.f0.b(p64Var.getUUID(), new w36(this, p64Var, (byte) 0));
    }

    public final void m0(p64 p64Var) {
        p64 p64Var2 = this.s0;
        if (p64Var == p64Var2 && p64Var2 != null) {
            p64Var2.l(p64Var2.o0, false);
            this.s0 = null;
            if (p64Var instanceof bub) {
                ValueAnimator valueAnimator = this.J0;
                if (valueAnimator != null && this.H0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.z0.removeView(p64Var);
        if (p64Var != null) {
            UUID uuid = p64Var.getUUID();
            ghc ghcVar = this.f0;
            ghcVar.b.remove(uuid);
            ghcVar.c.remove(uuid);
            am.f3(new hub(ghcVar, (byte) 22));
        }
        p48 p48Var = this.L0;
        w64 w64Var = this.M0;
        p48Var.setValueOverride(w64Var);
        p48Var.setShowPreview(true);
        float f = w64Var.get();
        rob robVar = this.k1;
        robVar.c = f;
        o0(robVar, null);
    }

    public final boolean n0(p64 p64Var, boolean z) {
        l46 l46Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = p64Var instanceof bub;
        if (z3 && ((i2 = this.H0) != -1 ? i2 != 2 : this.G0 != 2)) {
            ValueAnimator valueAnimator = this.J0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.l1) {
                s0(false);
            }
            y0(2);
        }
        if (z3 && z) {
            bub bubVar = (bub) p64Var;
            int gravity = bubVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            t28 t28Var = this.U0;
            t28Var.setAlignment(i);
            t28Var.setTypeface(bubVar.getTypeface().a);
            t28Var.e(bubVar.getType(), true);
            this.D0.invalidate();
        }
        p64 p64Var2 = this.s0;
        if (p64Var2 != null) {
            if (p64Var2 == p64Var) {
                boolean z4 = this.t0;
                if (!z4 && (p64Var2 instanceof vd1) && !p64Var.f0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(p64Var2);
                    u0(new w36(this, p64Var2, (byte) 2), this, 51, b0[0], b0[1] - am.M(32.0f));
                    return true;
                } else {
                    if (p64Var2 instanceof bub) {
                        am.H3(((bub) p64Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            l46Var = this;
            p64Var2.l(p64Var2.o0, false);
            p64 p64Var3 = l46Var.s0;
            if (p64Var3 instanceof bub) {
                ((bub) p64Var3).r();
                if (!z3) {
                    l46Var.t0 = false;
                    am.w1(((bub) l46Var.s0).getFocusedView());
                    l46Var.c0(false);
                }
            }
            z2 = true;
        } else {
            l46Var = this;
            z2 = false;
        }
        p64 p64Var4 = l46Var.s0;
        l46Var.s0 = p64Var;
        if ((p64Var4 instanceof bub) && TextUtils.isEmpty(((bub) p64Var4).getText()) && !(p64Var4 instanceof vd1)) {
            l46Var.m0(p64Var4);
        }
        p64 p64Var5 = l46Var.s0;
        w64 w64Var = l46Var.M0;
        rob robVar = l46Var.k1;
        p48 p48Var = l46Var.L0;
        if (p64Var5 != null) {
            b6 b6Var = l46Var.y0;
            p64Var5.o0 = b6Var;
            p64Var5.l(b6Var, true);
            l46Var.z0.bringChildToFront(l46Var.s0);
            p64 p64Var6 = l46Var.s0;
            if (p64Var6 instanceof bub) {
                bub bubVar2 = (bub) p64Var6;
                bubVar2.B0 = false;
                bubVar2.getSwatch().c = robVar.c;
                l46Var.o0(bubVar2.getSwatch(), null);
                l46Var.setTextWeightRange(bubVar2);
                p48Var.setValueOverride(new y36(bubVar2, (int) (l46Var.r0.a / 9.0f), (byte) 0));
                p48Var.setShowPreview(false);
                return true;
            }
            p48Var.setValueOverride(w64Var);
            p48Var.setShowPreview(true);
            robVar.c = w64Var.get();
            l46Var.o0(robVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = l46Var.J0;
        if (valueAnimator2 != null && l46Var.H0 != 0) {
            valueAnimator2.cancel();
        }
        if (l46Var.l1) {
            l46Var.s0(false);
        }
        l46Var.y0(0);
        p48Var.setValueOverride(w64Var);
        p48Var.setShowPreview(true);
        robVar.c = w64Var.get();
        l46Var.o0(robVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(rob robVar, Integer num) {
        rob robVar2 = this.k1;
        if (robVar2 != robVar) {
            robVar2.a = robVar.a;
            robVar2.b = robVar.b;
            robVar2.c = robVar.c;
            int i = this.p1;
            le8.e(i).h(robVar.a, true);
            le8.e(i).j(robVar.c);
        }
        int i2 = robVar.a;
        e46 e46Var = this.w0;
        e46Var.setColor(i2);
        e46Var.setBrushSize(robVar.c);
        int i3 = robVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new o54(this, num, i3, (byte) 2));
            duration.start();
        } else {
            h46 h46Var = this.C0;
            if (h46Var != null) {
                h46Var.invalidate();
            }
        }
        p64 p64Var = this.s0;
        if ((p64Var instanceof bub) && !this.y1) {
            ((bub) p64Var).setSwatch(new rob(robVar.b, robVar.c, robVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        qd1 qd1Var = this.z1;
        if (qd1Var != null) {
            qd1Var.f(null);
            rd1 rd1Var = qd1Var.c;
            if (rd1Var != null) {
                rd1Var.e();
                qd1Var.c = null;
            }
            qd1Var.a.k(false);
        }
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int J;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.J1 != null) {
            if (am.R1()) {
                J = i6 - this.J1.getMeasuredHeight();
            } else {
                J = (J() + i6) - this.J1.getMeasuredHeight();
            }
            y44 y44Var = this.J1;
            y44Var.layout(0, J, y44Var.getMeasuredWidth(), this.J1.getMeasuredHeight() + J);
        }
        if (!this.v0) {
            i7 = am.m;
        }
        e46 e46Var = this.w0;
        int ceil = (int) Math.ceil((i5 - e46Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + gp9.w(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - am.M(48.0f)) - e46Var.getMeasuredHeight()) / 2, i7);
        e46Var.layout(ceil, additionalTop, e46Var.getMeasuredWidth() + ceil, e46Var.getMeasuredHeight() + additionalTop);
        vb vbVar = this.x0;
        vbVar.layout(ceil, additionalTop, vbVar.getMeasuredWidth() + ceil, vbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = e46Var.getMeasuredWidth();
        f46 f46Var = this.z0;
        int measuredWidth2 = ((measuredWidth - f46Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((e46Var.getMeasuredHeight() - f46Var.getMeasuredHeight()) / 2) + additionalTop;
        f46Var.layout(measuredWidth2, measuredHeight, f46Var.getMeasuredWidth() + measuredWidth2, f46Var.getMeasuredHeight() + measuredHeight);
        rvb rvbVar = this.A0;
        if (rvbVar != null) {
            rvbVar.layout(measuredWidth2, measuredHeight, f46Var.getMeasuredWidth() + measuredWidth2, f46Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.y0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        ld1 ld1Var;
        this.p0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((am.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - am.M(48.0f);
        Bitmap bitmap = this.d0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - am.M(48.0f);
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
        this.w0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.x0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.r0.a;
        this.q0 = f4;
        f46 f46Var = this.z0;
        f46Var.setScaleX(f4);
        f46Var.setScaleY(this.q0);
        f46Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.r0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.r0.b, 1073741824));
        rvb rvbVar = this.A0;
        if (rvbVar != null) {
            rvbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.r0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.r0.b, 1073741824));
            this.A0.setScaleX(this.q0);
            this.A0.setScaleY(this.q0);
        }
        z0();
        this.y0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.C0, i, i2);
        measureChild(this.L0, i, i2);
        qd1 qd1Var = this.z1;
        if (qd1Var != null && (ld1Var = qd1Var.e) != null) {
            ld1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.E0, i, i2);
        measureChild(this.D0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.N1), 1073741824));
        FrameLayout frameLayout = this.B0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), am.M(12.0f) + am.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.p0 = false;
        if (am.M(20.0f) >= 0 && !this.K1 && !this.M1) {
            this.p0 = true;
            d0();
            this.p0 = false;
        }
        if (am.M(20.0f) < 0) {
            d0();
        }
        y44 y44Var = this.J1;
        if (y44Var != null) {
            measureChild(y44Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.t0;
    }

    public final void p0(float f) {
        this.c0 = f;
        this.B0.setTranslationY(-f);
        this.C0.setTranslationY(f);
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
        this.i0 = f;
        this.n0 = f4;
        this.o0 = f5;
        this.j0 = f2;
        this.k0 = f3;
        this.l0 = f2;
        float f13 = f3 + 0.0f;
        this.m0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.z0;
            } else if (i == 1) {
                view = this.y0;
            } else if (i == 2) {
                view = this.w0;
            } else {
                view = this.x0;
            }
            nt6 nt6Var = this.h0;
            if (nt6Var != null) {
                float f14 = nt6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = nt6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (nt6Var.e * f11)), f5 / ((int) (nt6Var.f * f12)));
                    f7 = f14 * max;
                    float C = gwb.C(nt6Var.a, measuredWidth, f, max);
                    float f15 = nt6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (nt6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = nt6Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.q0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.N1) / 2.0f) + f9;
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
        if (this.p0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(e21 e21Var) {
        boolean z = e21Var instanceof y11;
        p48 p48Var = this.L0;
        if (!z && !(e21Var instanceof a21)) {
            p48Var.b(0.05f, 1.0f);
        } else {
            p48Var.b(0.4f, 1.75f);
        }
        p48Var.setDrawCenter(!(e21Var instanceof d21));
        e46 e46Var = this.w0;
        if (e46Var.getCurrentBrush() instanceof d21) {
            this.K0 = true;
        }
        e46Var.setBrush(e21Var);
        rob robVar = this.k1;
        int i = robVar.a;
        robVar.a = le8.e(this.p1).c();
        robVar.c = this.M0.get();
        o0(robVar, Integer.valueOf(i));
        this.x0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.l1 != z) {
            this.l1 = z;
            zxa zxaVar = this.m1;
            if (zxaVar != null) {
                zxaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            zxa zxaVar2 = new zxa(new eo4(f));
            this.m1 = zxaVar2;
            aya ayaVar = new aya();
            if (!z) {
                f2 = 0.0f;
            }
            ayaVar.i = f2;
            ayaVar.b(1250.0f);
            ayaVar.a(1.0f);
            zxaVar2.m = ayaVar;
            if (!this.L1 && !this.K1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.C0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.m1.b(new av3() {
                @Override
                public final void a(zxa zxaVar3, float f3, float f4) {
                    int i;
                    l46 l46Var = l46.this;
                    h46 h46Var = l46Var.C0;
                    float f5 = f3 / 1000.0f;
                    l46Var.n1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(l46Var.n1, 0.25f) * am.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(l46Var.n1, 0.25f) / 0.25f));
                    g46 g46Var = l46Var.g1;
                    float f7 = l46Var.n1;
                    boolean z3 = z;
                    g46Var.I1(z3, f7);
                    l46Var.b0.setProgress(l46Var.n1);
                    l46Var.a0.setProgress(l46Var.n1);
                    l46Var.F0.setTranslationY(am.M(32.0f) * l46Var.n1);
                    if (zArr[0]) {
                        float f8 = l46Var.n1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = am.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        h46Var.setTranslationY(translationY - (M * i));
                    }
                    h46Var.invalidate();
                    if (viewGroup == l46Var.U0) {
                        l46Var.D0.invalidate();
                    }
                }
            });
            this.m1.a(new t36(this, z, (byte) 1));
            this.m1.h();
            if (z) {
                g46 g46Var = this.g1;
                g46Var.setVisibility(0);
                g46Var.setSelectedColorIndex(le8.e(this.p1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(rm0 rm0Var) {
        rm0Var.r(am.M(4.0f));
        this.G1 = rm0Var;
    }

    public void setDrawShadow(boolean z) {
        this.w1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.G0 == 0) {
            this.L0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.u1 = runnable;
    }

    @Override
    public final void t() {
        f36 f36Var;
        if (!this.L1 && !this.K1) {
            Z(true);
            return;
        }
        boolean z = this.K1;
        if (z && (f36Var = ((vj8) this).T1.L1) != null) {
            f36Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            p64 p64Var = this.s0;
            if (p64Var instanceof bub) {
                am.H3(((bub) p64Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        t28 t28Var = this.U0;
        if (i == 1) {
            y44 y44Var = this.J1;
            if (y44Var != null && y44Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            y44 y44Var2 = this.J1;
            if (y44Var2 != null && y44Var2.d1 != djc.t0) {
                removeView(y44Var2);
                y44Var2 = null;
                this.J1 = null;
            }
            if (y44Var2 == null) {
                y44 y44Var3 = new y44(null, true, false, false, getContext(), false, null, null, true, this.q1, false, false);
                this.J1 = y44Var3;
                y44Var3.V0 = true;
                y44Var3.setVisibility(8);
                if (am.R1()) {
                    this.J1.setForseMultiwindowLayout(true);
                }
                this.J1.setDelegate(new d46(this));
                addView(this.J1);
            }
            this.J1.setVisibility(0);
            this.K1 = true;
            y44 y44Var4 = this.J1;
            if (this.O1 <= 0) {
                if (am.R1()) {
                    this.O1 = am.M(150.0f);
                } else {
                    this.O1 = li7.d1().getInt("kbd_height", am.M(200.0f));
                }
            }
            int i2 = this.P1;
            if (i2 <= 0) {
                if (am.R1()) {
                    i2 = am.M(150.0f);
                    this.P1 = i2;
                } else {
                    i2 = li7.d1().getInt("kbd_height_land3", am.M(200.0f));
                    this.P1 = i2;
                }
            }
            Point point = am.q;
            if (point.x <= point.y) {
                i2 = this.O1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) y44Var4.getLayoutParams();
            layoutParams.height = i2;
            y44Var4.setLayoutParams(layoutParams);
            if (!am.E && !am.R1()) {
                p64 p64Var = this.s0;
                if (p64Var instanceof bub) {
                    am.w1(((bub) p64Var).getEditText());
                }
            }
            this.N1 = i2;
            requestLayout();
            f36 f36Var = ((vj8) this).T1.L1;
            if (f36Var != null) {
                f36Var.a();
            }
            p02 emojiButton = t28Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            getHeight();
            if (!z && !this.L1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N1, 0.0f);
                ofFloat.addUpdateListener(new q36(this, (byte) 1));
                ofFloat.addListener(new c46(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        p02 emojiButton2 = t28Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(n02.e, true);
        }
        y44 y44Var5 = this.J1;
        if (y44Var5 != null) {
            this.K1 = false;
            if (am.D || am.E) {
                y44Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.N1 = 0;
        }
        f36 f36Var2 = ((vj8) this).T1.L1;
        if (f36Var2 != null) {
            f36Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = am.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.z0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) zr8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, l46 l46Var, int i, int i2, int i3) {
        o8 o8Var = this.r1;
        if (o8Var != null && o8Var.isShowing()) {
            this.r1.d(true);
            return;
        }
        if (this.s1 == null) {
            this.t1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.q1);
            this.s1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.s1.setBackgroundColor(-14145495);
            this.s1.setOnTouchListener(new c7(this, (byte) 8));
            this.s1.setDispatchKeyEventListener(new s36(this));
            this.s1.setShownFromBottom(true);
        }
        this.s1.d();
        runnable.run();
        if (this.r1 == null) {
            o8 o8Var2 = new o8(this.s1, -2, -2);
            this.r1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.r1.setOutsideTouchable(true);
            this.r1.setClippingEnabled(true);
            this.r1.setInputMethodMode(2);
            this.r1.setSoftInputMode(0);
            this.r1.getContentView().setFocusableInTouchMode(true);
            this.r1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.s1.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE));
        this.r1.setFocusable(true);
        this.r1.showAtLocation(l46Var, i, i2 - (this.s1.getMeasuredWidth() / 2), i3 - this.s1.getMeasuredHeight());
        o8.i(this.s1);
    }

    @Override
    public final void updateColors() {
        this.o1.setColor(-15132391);
    }

    @Override
    public final int[] v(p64 p64Var) {
        return b0(p64Var);
    }

    public final void v0(boolean z) {
        float f;
        if (this.e1 != z) {
            this.e1 = z;
            zxa zxaVar = this.f1;
            if (zxaVar != null) {
                zxaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            zxa zxaVar2 = new zxa(new eo4(f));
            this.f1 = zxaVar2;
            aya ayaVar = new aya();
            if (!z) {
                f2 = 0.0f;
            }
            ayaVar.i = f2;
            ayaVar.b(1250.0f);
            ayaVar.a(1.0f);
            zxaVar2.m = ayaVar;
            if (z) {
                e38 e38Var = this.V0;
                e38Var.setAlpha(0.0f);
                e38Var.setVisibility(0);
            }
            this.f1.b(new p20(this, (byte) 5));
            this.f1.a(new t36(this, z, (byte) 0));
            this.f1.h();
        }
    }

    @Override
    public final le8 w() {
        return le8.e(this.p1);
    }

    public final void w0() {
        qd1 qd1Var = this.z1;
        if (qd1Var != null) {
            qd1Var.b.c();
            rd1 rd1Var = qd1Var.c;
            if (rd1Var != null) {
                rd1Var.e();
                qd1Var.c = null;
            }
        }
        this.w0.h();
        this.z0.setVisibility(8);
        this.y0.setVisibility(8);
        this.g0.postRunnable(new po3((byte) 20));
    }

    public final PointF x0(p64 p64Var) {
        float f = 200.0f;
        nt6 nt6Var = this.h0;
        if (nt6Var != null) {
            f = 200.0f / nt6Var.c;
        }
        if (p64Var != null) {
            PointF position = p64Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (nt6Var != null) {
            f2 = 100.0f / nt6Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                f46 f46Var = this.z0;
                if (i >= f46Var.getChildCount()) {
                    break;
                }
                View childAt = f46Var.getChildAt(i);
                if (childAt instanceof p64) {
                    PointF position2 = ((p64) childAt).getPosition();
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
        if (this.G0 != i && this.H0 != i) {
            ValueAnimator valueAnimator = this.J0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.G0;
            ViewGroup viewGroup3 = this.U0;
            ViewGroup viewGroup4 = this.T0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.H0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.p1;
            le8 e = le8.e(i3);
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
            int c = le8.e(i3).c();
            rob robVar = this.k1;
            robVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.y1 = z2;
            o0(robVar, null);
            this.y1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.J0 = duration;
            duration.setInterpolator(r63.f);
            this.J0.addUpdateListener(new gl(this, viewGroup, viewGroup2, (byte) 2));
            this.J0.addListener(new or1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.J0.start();
        }
    }

    @Override
    public final void z() {
        u0(new p36(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            f46 f46Var = this.z0;
            if (i < f46Var.getChildCount()) {
                View childAt = f46Var.getChildAt(i);
                if (childAt != this.s0) {
                    if (childAt instanceof p64) {
                        p64 p64Var = (p64) childAt;
                        if (!p64Var.n0 && p64Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((p64) childAt).m();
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
