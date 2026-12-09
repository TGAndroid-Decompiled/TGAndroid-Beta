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
public abstract class o46 extends iva implements h38, p64, d38, gva, zu7 {
    public vvb A0;
    public b46 A1;
    public final FrameLayout B0;
    public final cv4 B1;
    public final k46 C0;
    public boolean C1;
    public final i46 D0;
    public final gn D1;
    public final FrameLayout E0;
    public final Paint E1;
    public h7 F0;
    public final Paint F1;
    public int G0;
    public qm0 G1;
    public int H0;
    public final float[] H1;
    public float I0;
    public final int[] I1;
    public ValueAnimator J0;
    public a54 J1;
    public boolean K0;
    public boolean K1;
    public final b58 L0;
    public boolean L1;
    public final tm4 M0;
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
    public final i38 T0;
    public final f38 U0;
    public final q38 V0;
    public final ImageView W0;
    public final LinearLayout X0;
    public final TextView Y0;
    public final TextView Z0;
    public final v28 a0;
    public final TextView a1;
    public final a38 b0;
    public final Paint b1;
    public float c0;
    public final Paint c1;
    public final Bitmap d0;
    public float d1;
    public final Bitmap e0;
    public boolean e1;
    public final rhc f0;
    public fya f1;
    public final er3 g0;
    public final j46 g1;
    public final zt6 h0;
    public final Paint h1;
    public float i0;
    public final Paint i1;
    public float j0;
    public final Paint j1;
    public float k0;
    public final vob k1;
    public float l0;
    public boolean l1;
    public float m0;
    public fya m1;
    public float n0;
    public float n1;
    public float o0;
    public final Paint o1;
    public boolean p0;
    public final int p1;
    public float q0;
    public final o36 q1;
    public cva r0;
    public o8 r1;
    public r64 s0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout s1;
    public boolean t0;
    public Rect t1;
    public int u0;
    public Runnable u1;
    public final boolean v0;
    public final ue8 v1;
    public final g46 w0;
    public boolean w1;
    public final wb x0;
    public float x1;
    public final b6 y0;
    public boolean y1;
    public final h46 z0;
    public final qd1 z1;

    public o46(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, zt6 zt6Var, th8 th8Var, final iwb iwbVar) {
        super(context, activity);
        qd1 qd1Var;
        float f;
        boolean z;
        int i3;
        int i4;
        ay3[] ay3VarArr;
        vd1 vd1Var;
        boolean z2 = false;
        this.G0 = 0;
        this.H0 = -1;
        final ek8 ek8Var = (ek8) this;
        this.M0 = new tm4(ek8Var, (byte) 10);
        byte b = 1;
        this.b1 = new Paint(1);
        this.c1 = new Paint(1);
        this.h1 = new Paint(1);
        this.i1 = new Paint(1);
        this.j1 = new Paint(1);
        vob vobVar = new vob(1.0f, 0.016773745f, -1);
        this.k1 = vobVar;
        this.o1 = new Paint(1);
        cv4 cv4Var = new cv4(ek8Var);
        this.B1 = cv4Var;
        this.C1 = false;
        this.D1 = new gn(350L, (View) this, t63.h);
        this.E1 = new Paint(1);
        Paint paint = new Paint(1);
        this.F1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.H1 = new float[2];
        this.I1 = new int[2];
        new qw3(ek8Var, (byte) 20);
        setDelegate(this);
        this.p1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.H(i)) {
            qd1Var = new qd1(captionsVideoFile, cv4Var);
        } else {
            qd1Var = null;
        }
        this.z1 = qd1Var;
        if (qd1Var != null) {
            qd1Var.d = new k75(ek8Var, (byte) 29);
        }
        this.q1 = new iwb() {
            @Override
            public final boolean b() {
                return nwb.I.o();
            }

            @Override
            public final void c(float f2, float f3, int i5, int i6) {
                nwb.q(f2, f3, i5, i6);
            }

            @Override
            public final ColorFilter d() {
                return nwb.v3;
            }

            @Override
            public final Paint e(String str) {
                return nwb.U0(str);
            }

            @Override
            public final boolean f() {
                return bna.C0;
            }

            @Override
            public final int g(int i5) {
                return j(i5);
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
            public final int j(int i5) {
                if (i5 == nwb.G8) {
                    return -14145495;
                }
                if (i5 != nwb.E8) {
                    if (i5 == nwb.h5) {
                        return -14737633;
                    }
                    if (i5 == nwb.j5) {
                        return -592138;
                    }
                    if (i5 == nwb.r5) {
                        return -8553091;
                    }
                    if (i5 != nwb.zf) {
                        if (i5 == nwb.Cf) {
                            return -1610612736;
                        }
                        if (i5 == nwb.Ff || i5 == nwb.Jf || i5 == nwb.Ef) {
                            return -9539985;
                        }
                        if (i5 != nwb.G6) {
                            int i6 = nwb.Bi;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == nwb.i6) {
                                return 536870911;
                            }
                            if (i5 != nwb.ui && i5 != nwb.ti && i5 != nwb.vi) {
                                if (i5 == nwb.wi) {
                                    return 352321535;
                                }
                                if (i5 != nwb.Bf && i5 != i6) {
                                    if (i5 == nwb.Af) {
                                        return 780633991;
                                    }
                                    if (i5 == nwb.a7) {
                                        return -15921907;
                                    }
                                    if (i5 == nwb.m7) {
                                        return -12500671;
                                    }
                                    if (i5 == nwb.l7) {
                                        return -13133079;
                                    }
                                    if (i5 == nwb.n7) {
                                        return -1;
                                    }
                                    if (i5 == nwb.d6) {
                                        return -15198183;
                                    }
                                    if (i5 == nwb.d7) {
                                        return -16777216;
                                    }
                                    iwb iwbVar2 = iwb.this;
                                    if (iwbVar2 != null) {
                                        return iwbVar2.j(i5);
                                    }
                                    return nwb.x0(null, i5, false);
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
            public final int l(int i5) {
                return j(i5);
            }

            @Override
            public final iwb i() {
                return this;
            }

            @Override
            public final void k(int i5, int i6) {
            }
        };
        this.h0 = zt6Var;
        this.v0 = context instanceof BubbleActivity;
        ue8 e = ue8.e(i);
        this.v1 = e;
        e.i(0, true);
        vobVar.a = e.c();
        vobVar.c = e.i;
        er3 er3Var = new er3("Paint", true);
        this.g0 = er3Var;
        this.d0 = bitmap;
        this.e0 = bitmap2;
        this.O0 = i2;
        rhc rhcVar = new rhc();
        this.f0 = rhcVar;
        byte b2 = 2;
        rhcVar.a = new c35(ek8Var, (byte) 17);
        g46 g46Var = new g46(ek8Var, context, new i58(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.w0 = g46Var;
        g46Var.setDelegate(new kt4(ek8Var, th8Var, false, (byte) 5));
        g46Var.setUndoStore(rhcVar);
        g46Var.setQueue(er3Var);
        g46Var.setVisibility(4);
        addView(g46Var, k1f.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, ek8Var);
        this.x0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, k1f.e(-1, -1, 51));
        h46 h46Var = new h46(ek8Var, context, new wr3(ek8Var, (byte) 14));
        this.z0 = h46Var;
        addView(h46Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i5 = 0;
            vd1 vd1Var2 = null;
            f = 2.0f;
            while (i5 < size) {
                enc encVar = (enc) arrayList.get(i5);
                byte b3 = encVar.a;
                if (b3 == 0) {
                    ?? Y = Y(encVar.C, encVar.B, z2);
                    if ((encVar.b & 2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = encVar.q;
                    layoutParams.height = encVar.r;
                    i4 = i5;
                    i3 = size;
                    vd1Var = Y;
                } else if (b3 == 11) {
                    if (vd1Var2 != null) {
                        i3 = size;
                        vd1Var2.u(encVar.V, encVar.W, encVar.j, encVar.X);
                        i4 = i5;
                        i5 = i4 + 1;
                        size = i3;
                        z2 = false;
                        b = 1;
                        b2 = 2;
                    } else {
                        i3 = size;
                        vd1 W = W();
                        W.setType(encVar.b);
                        W.setTypeface(encVar.n);
                        W.setBaseFontSize(encVar.m);
                        q0(W, encVar.p);
                        vob swatch = W.getSwatch();
                        swatch.a = encVar.l;
                        W.setSwatch(swatch);
                        W.u(encVar.V, encVar.W, encVar.j, encVar.X);
                        i4 = i5;
                        vd1 vd1Var3 = W;
                        vd1Var2 = vd1Var3;
                        vd1Var = vd1Var3;
                    }
                } else {
                    i3 = size;
                    if (b3 == b) {
                        ?? Z = Z(false);
                        Z.setType(encVar.b);
                        Z.setTypeface(encVar.n);
                        Z.setBaseFontSize(encVar.m);
                        SpannableString spannableString = new SpannableString(encVar.j);
                        ArrayList arrayList2 = encVar.k;
                        int size2 = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            dnc dncVar = (dnc) arrayList2.get(i6);
                            int i7 = i5;
                            bn bnVar = new bn(dncVar.document_id, Z.getFontMetricsInt());
                            int i8 = dncVar.offset;
                            spannableString.setSpan(bnVar, i8, dncVar.length + i8, 33);
                            i6++;
                            i5 = i7;
                        }
                        i4 = i5;
                        CharSequence m = dy3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (ay3VarArr = (ay3[]) ((Spanned) m).getSpans(0, m.length(), ay3.class)) != null) {
                            for (ay3 ay3Var : ay3VarArr) {
                                ay3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, encVar.p);
                        vob swatch2 = Z.getSwatch();
                        swatch2.a = encVar.l;
                        Z.setSwatch(swatch2);
                        vd1Var = Z;
                    } else {
                        i4 = i5;
                        byte b4 = b2;
                        if (b3 == b4) {
                            ?? X = X(encVar.j, false);
                            X.D0 = false;
                            if ((encVar.b & b4) != 0) {
                                X.r(false);
                            }
                            if ((encVar.b & 16) != 0) {
                                X.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                            layoutParams2.width = encVar.q;
                            layoutParams2.height = encVar.r;
                            vd1Var = X;
                        } else {
                            i5 = i4 + 1;
                            size = i3;
                            z2 = false;
                            b = 1;
                            b2 = 2;
                        }
                    }
                }
                vd1Var.setX((encVar.c * this.r0.a) - (((1.0f - encVar.v) * encVar.q) / 2.0f));
                vd1Var.setY((encVar.d * this.r0.b) - (((1.0f - encVar.v) * encVar.r) / 2.0f));
                vd1Var.setPosition(new PointF((encVar.q / 2.0f) + vd1Var.getX(), (encVar.r / 2.0f) + vd1Var.getY()));
                vd1Var.setScale(encVar.v);
                vd1Var.setRotation((float) (((-encVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i4 + 1;
                size = i3;
                z2 = false;
                b = 1;
                b2 = 2;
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
        frameLayout.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, k1f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(nwb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                ek8 ek8Var2 = ek8Var;
                switch (b5) {
                    case 0:
                        g46 g46Var2 = ek8Var2.w0;
                        if (g46Var2 != null && (g46Var2.getCurrentBrush() instanceof d21)) {
                            g46Var2.b();
                            ek8Var2.T0.setSelectedIndex(1);
                            ek8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        ek8Var2.f0.c();
                        return;
                    case 1:
                        g46 g46Var3 = ek8Var2.w0;
                        rhc rhcVar2 = ek8Var2.f0;
                        if (rhcVar2.a()) {
                            if (g46Var3 != null && (g46Var3.getCurrentBrush() instanceof d21)) {
                                g46Var3.b();
                                ek8Var2.T0.setSelectedIndex(1);
                                ek8Var2.s((e21) e21.a.get(0));
                            }
                            g46Var3.a();
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            ek8Var2.z0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        r64 r64Var = ek8Var2.s0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (ek8Var2.K1) {
                            ek8Var2.c0(false);
                        }
                        ek8Var2.m0(ek8Var2.s0);
                        ek8Var2.n0(null, true);
                        return;
                    default:
                        ek8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, k1f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.X0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(nwb.f0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0(2131746933, null));
        linearLayout.addView(bh4.k(context, 2131232558), k1f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, k1f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new g20((byte) 8));
        frameLayout.addView(linearLayout, k1f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.Y0 = textView2;
        textView2.setBackground(nwb.f0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(kh6.M0(2131746945, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                ek8 ek8Var2 = ek8Var;
                switch (b5) {
                    case 0:
                        g46 g46Var2 = ek8Var2.w0;
                        if (g46Var2 != null && (g46Var2.getCurrentBrush() instanceof d21)) {
                            g46Var2.b();
                            ek8Var2.T0.setSelectedIndex(1);
                            ek8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        ek8Var2.f0.c();
                        return;
                    case 1:
                        g46 g46Var3 = ek8Var2.w0;
                        rhc rhcVar2 = ek8Var2.f0;
                        if (rhcVar2.a()) {
                            if (g46Var3 != null && (g46Var3.getCurrentBrush() instanceof d21)) {
                                g46Var3.b();
                                ek8Var2.T0.setSelectedIndex(1);
                                ek8Var2.s((e21) e21.a.get(0));
                            }
                            g46Var3.a();
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            ek8Var2.z0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        r64 r64Var = ek8Var2.s0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (ek8Var2.K1) {
                            ek8Var2.c0(false);
                        }
                        ek8Var2.m0(ek8Var2.s0);
                        ek8Var2.n0(null, true);
                        return;
                    default:
                        ek8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = js8.l(frameLayout, textView2, k1f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Z0 = l;
        l.setBackground(nwb.f0(822083583, 7, -1));
        l.setText(kh6.M0(2131752059, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                ek8 ek8Var2 = ek8Var;
                switch (b5) {
                    case 0:
                        g46 g46Var2 = ek8Var2.w0;
                        if (g46Var2 != null && (g46Var2.getCurrentBrush() instanceof d21)) {
                            g46Var2.b();
                            ek8Var2.T0.setSelectedIndex(1);
                            ek8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        ek8Var2.f0.c();
                        return;
                    case 1:
                        g46 g46Var3 = ek8Var2.w0;
                        rhc rhcVar2 = ek8Var2.f0;
                        if (rhcVar2.a()) {
                            if (g46Var3 != null && (g46Var3.getCurrentBrush() instanceof d21)) {
                                g46Var3.b();
                                ek8Var2.T0.setSelectedIndex(1);
                                ek8Var2.s((e21) e21.a.get(0));
                            }
                            g46Var3.a();
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            ek8Var2.z0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        r64 r64Var = ek8Var2.s0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (ek8Var2.K1) {
                            ek8Var2.c0(false);
                        }
                        ek8Var2.m0(ek8Var2.s0);
                        ek8Var2.n0(null, true);
                        return;
                    default:
                        ek8Var2.n0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = js8.l(frameLayout, l, k1f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.a1 = l2;
        l2.setBackground(nwb.f0(822083583, 7, -1));
        l2.setText(kh6.M0(2131751312, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                ek8 ek8Var2 = ek8Var;
                switch (b5) {
                    case 0:
                        g46 g46Var2 = ek8Var2.w0;
                        if (g46Var2 != null && (g46Var2.getCurrentBrush() instanceof d21)) {
                            g46Var2.b();
                            ek8Var2.T0.setSelectedIndex(1);
                            ek8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        ek8Var2.f0.c();
                        return;
                    case 1:
                        g46 g46Var3 = ek8Var2.w0;
                        rhc rhcVar2 = ek8Var2.f0;
                        if (rhcVar2.a()) {
                            if (g46Var3 != null && (g46Var3.getCurrentBrush() instanceof d21)) {
                                g46Var3.b();
                                ek8Var2.T0.setSelectedIndex(1);
                                ek8Var2.s((e21) e21.a.get(0));
                            }
                            g46Var3.a();
                            rhcVar2.c.clear();
                            rhcVar2.b.clear();
                            bm.f3(new psb(rhcVar2, (byte) 24));
                            ek8Var2.z0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        r64 r64Var = ek8Var2.s0;
                        if (r64Var instanceof gub) {
                            bm.w1(((gub) r64Var).getFocusedView());
                        }
                        if (ek8Var2.K1) {
                            ek8Var2.c0(false);
                        }
                        ek8Var2.m0(ek8Var2.s0);
                        ek8Var2.n0(null, true);
                        return;
                    default:
                        ek8Var2.n0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, k1f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        k46 k46Var = new k46(ek8Var, context);
        this.C0 = k46Var;
        k46Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        k46Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(k46Var, k1f.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        i38 i38Var = new i38(context, z);
        this.T0 = i38Var;
        i38Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        i38Var.setDelegate(this);
        i38Var.setSelectedIndex(1);
        k46Var.addView(i38Var, k1f.c(48.0f, -1));
        f38 f38Var = new f38(context);
        this.U0 = f38Var;
        f38Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        f38Var.setVisibility(8);
        f38Var.setDelegate(this);
        f38Var.setAlignment(ue8.e(i).g);
        k46Var.addView(f38Var, k1f.c(48.0f, -1));
        i46 i46Var = new i46(ek8Var, context);
        this.D0 = i46Var;
        addView(i46Var, k1f.c(-1.0f, -1));
        q38 q38Var = new q38(context);
        this.V0 = q38Var;
        q38Var.setVisibility(8);
        q38Var.setOnItemClickListener(new lk4(ek8Var, (byte) 8));
        f38Var.setTypefaceListView(q38Var);
        i46Var.addView(q38Var, k1f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.b1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b1.setColor(1728053247);
        this.b1.setStrokeWidth(Math.max(2, bm.M(1.0f)));
        this.c1.setColor(nwb.w0(nwb.G8, this.q1));
        j46 j46Var = new j46(ek8Var, context);
        this.g1 = j46Var;
        j46Var.setVisibility(8);
        j46Var.setColorPalette(ue8.e(i));
        j46Var.setColorListener(new q36(ek8Var, (byte) 0));
        k46Var.addView(j46Var, k1f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        v28 v28Var = new v28(context);
        this.a0 = v28Var;
        v28Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        v28Var.setBackground(nwb.f0(1090519039, 1, -1));
        k46Var.addView(v28Var, k1f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        a38 a38Var = new a38(context);
        this.b0 = a38Var;
        a38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        a38Var.setBackground(nwb.f0(1090519039, 1, -1));
        a38Var.setOnClickListener(new n15(ek8Var, context, bitmap2, (byte) 5));
        k46Var.addView(a38Var, k1f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        b58 b58Var = new b58(context);
        this.L0 = b58Var;
        b58Var.setColorSwatch(this.k1);
        b58Var.setRenderView(this.w0);
        b58Var.setValueOverride(this.M0);
        this.k1.c = this.M0.get();
        b58Var.setOnUpdate(new v23(ek8Var, i, (byte) 19));
        addView(b58Var, k1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.E0 = frameLayout2;
        addView(frameLayout2, k1f.c(-1.0f, -1));
        this.j1.setStyle(style);
        this.j1.setStrokeWidth(bm.M(f));
        o0(this.k1, null);
        s((e21) e21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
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

    private cva getPaintingSize() {
        int i;
        cva cvaVar = this.r0;
        if (cvaVar != null) {
            return cvaVar;
        }
        Bitmap bitmap = this.d0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = bna.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        cva cvaVar2 = new cva(width, height);
        float f = i;
        cvaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        cvaVar2.b = floor;
        if (floor > f) {
            cvaVar2.b = f;
            cvaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.r0 = cvaVar2;
        return cvaVar2;
    }

    public static void q0(gub gubVar, int i) {
        int i2;
        gubVar.setAlign(i);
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
        gubVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = kh6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        gubVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        vob vobVar = this.k1;
        int i2 = vobVar.a;
        vobVar.a = i;
        o0(vobVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bo(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.u0 = i;
        r64 r64Var = this.s0;
        if (r64Var instanceof gub) {
            ((gub) r64Var).setType(i);
        }
        ue8 e = ue8.e(this.p1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.U0.setOutlineType(i);
    }

    public void setTextWeightRange(r64 r64Var) {
        boolean z = r64Var instanceof vd1;
        b58 b58Var = this.L0;
        if (z) {
            b58Var.b(0.3f, 1.1f);
        } else {
            b58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.F0 = h7Var;
        h7Var.setClipToPadding(false);
        this.F0.setOrientation(0);
        this.C0.addView(this.F0, k1f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.Q0 = textView;
        textView.setText(kh6.M0(2131746943, null).toUpperCase());
        TextView textView2 = this.Q0;
        int i = nwb.i6;
        o36 o36Var = this.q1;
        lxb.R(textView2, nwb.f0(nwb.w0(i, o36Var), 7, -1), null, lxb.M(i), o36Var);
        this.Q0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.Q0.setTextColor(-1);
        this.Q0.setTextSize(1, 14.0f);
        this.Q0.setGravity(1);
        this.Q0.setTypeface(bm.o());
        this.Q0.setSingleLine();
        this.Q0.setOnClickListener(new n36(this, (byte) 0));
        this.F0.addView(this.Q0, k1f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.R0 = textView3;
        textView3.setText(kh6.M0(2131746942, null).toUpperCase());
        lxb.R(this.R0, nwb.f0(nwb.w0(i, o36Var), 7, -1), null, lxb.M(i), o36Var);
        this.R0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.R0.setOnClickListener(new n36(this, (byte) 1));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(bm.o());
        this.R0.setAlpha(0.6f);
        this.R0.setSingleLine();
        this.F0.addView(this.R0, k1f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.S0 = textView4;
        textView4.setText(kh6.M0(2131746941, null).toUpperCase());
        lxb.R(this.S0, nwb.f0(nwb.w0(i, o36Var), 7, -1), null, lxb.M(i), o36Var);
        this.S0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(bm.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.S0.setOnClickListener(new n36(this, (byte) 4));
        this.F0.addView(this.S0, k1f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(r64 r64Var) {
        int[] b0 = b0(r64Var);
        u0(new y36(this, r64Var, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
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
        if (i > bm.M(50.0f) && this.L1 && !bm.E && !bm.R1()) {
            if (z) {
                this.P1 = i;
                xi7.d1().edit().putInt("kbd_height_land3", this.P1).commit();
            } else {
                this.O1 = i;
                xi7.d1().edit().putInt("kbd_height", this.O1).commit();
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
            int i4 = bm.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.J1.setLayoutParams(layoutParams);
                this.N1 = layoutParams.height;
                requestLayout();
                h36 h36Var = ((ek8) this).T1.L1;
                if (h36Var != null) {
                    h36Var.a();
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
        r64 r64Var = this.s0;
        if (r64Var instanceof gub) {
            if (((gub) r64Var).getEditText().isFocused() && i > 0) {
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
            h36 h36Var2 = ((ek8) this).T1.L1;
            if (h36Var2 != null) {
                h36Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new y36(this, (r64) view, (byte) 1)).start();
    }

    public final PointF V() {
        zt6 zt6Var;
        cva paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.h0 != null) {
            double radians = (float) Math.toRadians(-(zt6Var.k + zt6Var.d));
            float cos = (float) ((Math.cos(radians) * zt6Var.a) - (Math.sin(radians) * zt6Var.b));
            float d = (float) js8.d(radians, zt6Var.b, Math.sin(radians) * zt6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final vd1 W() {
        ((ek8) this).T1.h0.isFocusable();
        cva paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        vd1 vd1Var = new vd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new vob(1.0f, this.k1.c, -1));
        float f = paintingSize.a / 9.0f;
        r36 r36Var = new r36(this, (byte) 2);
        vd1Var.y0 = (int) (0.5f * f);
        vd1Var.z0 = (int) (f * 2.0f);
        vd1Var.A0 = r36Var;
        vd1Var.B0 = true;
        vd1Var.setStickyX(2);
        vd1Var.setDelegate(this);
        vd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        vd1Var.setTypeface(ue8.e(this.p1).j);
        vd1Var.setType(3);
        qd1 qd1Var = this.z1;
        if (qd1Var != null) {
            qd1Var.b(vd1Var);
        } else {
            final cv4 cv4Var = this.B1;
            Objects.requireNonNull(cv4Var);
            vd1Var.setPositionProvider(new c35(cv4Var, (byte) 19));
            vd1Var.setOnEditing(new glc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            cv4Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            cv4Var.T(((Long) obj).longValue());
                            return;
                    }
                }
            });
            vd1Var.setOnSeek(new glc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            cv4Var.j(((Boolean) obj).booleanValue());
                            return;
                        default:
                            cv4Var.T(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.z0.addView(vd1Var, k1f.c(-2.0f, -2));
        q0(vd1Var, 1);
        zt6 zt6Var = this.h0;
        if (zt6Var != null) {
            vd1Var.j(1.0f / zt6Var.c);
            vd1Var.f(-(zt6Var.k + zt6Var.d));
        }
        return vd1Var;
    }

    public final qh8 X(String str, boolean z) {
        float f;
        cva cvaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            mf4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        h46 h46Var = this.z0;
        if (i > 0) {
            float floor = (float) Math.floor(h46Var.getMeasuredWidth() * 0.5d);
            cvaVar = new cva(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(h46Var.getMeasuredHeight() * 0.5d);
            cvaVar = new cva(f * floor2, floor2);
        }
        cva cvaVar2 = cvaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = cvaVar2.a;
            cvaVar2.a = cvaVar2.b;
            cvaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        qh8 qh8Var = new qh8(context, V, cvaVar2, str, intValue);
        qh8Var.setDelegate(this);
        h46Var.addView(qh8Var);
        if (z) {
            l0(qh8Var);
            n0(qh8Var, true);
        }
        return qh8Var;
    }

    public final defpackage.d46 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o46.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):d46");
    }

    public final gub Z(boolean z) {
        ((ek8) this).T1.h0.isFocusable();
        cva paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        gub gubVar = new gub(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.k1, this.u0);
        float f = paintingSize.a / 9.0f;
        r36 r36Var = new r36(this, (byte) 3);
        gubVar.y0 = (int) (0.5f * f);
        gubVar.z0 = (int) (f * 2.0f);
        gubVar.A0 = r36Var;
        float f2 = x0.x;
        h46 h46Var = this.z0;
        if (f2 == h46Var.getMeasuredWidth() / 2.0f) {
            gubVar.setStickyX(2);
        }
        if (x0.y == h46Var.getMeasuredHeight() / 2.0f) {
            gubVar.setStickyY(2);
        }
        gubVar.setDelegate(this);
        gubVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.p1;
        gubVar.setTypeface(ue8.e(i).j);
        gubVar.setType(ue8.e(i).h);
        h46Var.addView(gubVar, k1f.c(-2.0f, -2));
        zt6 zt6Var = this.h0;
        if (zt6Var != null) {
            gubVar.j(1.0f / zt6Var.c);
            gubVar.f(-(zt6Var.k + zt6Var.d));
        }
        if (z) {
            l0(gubVar);
            gubVar.q();
            n0(gubVar, false);
            gubVar.getFocusedView().requestFocus();
            bm.H3(gubVar.getFocusedView());
            this.t0 = true;
            int i2 = ue8.e(i).g;
            f38 f38Var = this.U0;
            f38Var.d(i2, true);
            f38Var.setOutlineType(ue8.e(i).h);
        }
        return gubVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        r64 r64Var = this.s0;
        if ((r64Var instanceof gub) && !this.t0) {
            gub gubVar = (gub) r64Var;
            if (gubVar instanceof vd1) {
                vd1 vd1Var = (vd1) gubVar;
                vd1Var.z();
                if (vd1Var.E0 == null) {
                    return;
                }
            }
            this.t0 = true;
            gubVar.q();
            View focusedView = gubVar.getFocusedView();
            focusedView.requestFocus();
            bm.H3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G8));
        hashSet.add(Integer.valueOf(nwb.h5));
        hashSet.add(Integer.valueOf(nwb.j5));
        hashSet.add(Integer.valueOf(nwb.r5));
        hashSet.add(Integer.valueOf(nwb.zf));
        hashSet.add(Integer.valueOf(nwb.Cf));
        hashSet.add(Integer.valueOf(nwb.Ff));
        hashSet.add(Integer.valueOf(nwb.Jf));
        hashSet.add(Integer.valueOf(nwb.Ef));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.Bi));
        hashSet.add(Integer.valueOf(nwb.ui));
        hashSet.add(Integer.valueOf(nwb.ti));
        hashSet.add(Integer.valueOf(nwb.vi));
        hashSet.add(Integer.valueOf(nwb.wi));
        hashSet.add(Integer.valueOf(nwb.Bf));
        hashSet.add(Integer.valueOf(nwb.Af));
        hashSet.add(Integer.valueOf(nwb.a7));
        hashSet.add(Integer.valueOf(nwb.m7));
        hashSet.add(Integer.valueOf(nwb.l7));
        hashSet.add(Integer.valueOf(nwb.n7));
        hashSet.add(Integer.valueOf(nwb.d6));
        hashSet.add(Integer.valueOf(nwb.d7));
    }

    @Override
    public final void b() {
        setTextType((this.u0 + 1) % 4);
    }

    public final int[] b0(r64 r64Var) {
        float[] fArr = this.H1;
        fArr[0] = r64Var.getWidth() / 2.0f;
        fArr[1] = r64Var.getHeight() / 2.0f;
        r64Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + r64Var.getLeft();
        fArr[1] = fArr[1] + r64Var.getTop();
        ViewParent parent = r64Var.getParent();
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
        Point point = bm.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.z0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) js8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        r64 r64Var = this.s0;
        if (r64Var instanceof gub) {
            q0((gub) r64Var, i);
            ue8 e = ue8.e(this.p1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        if (this.K1) {
            t0(0);
        }
        if (z) {
            a54 a54Var = this.J1;
            if (a54Var != null && a54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.J1.getMeasuredHeight());
                ofFloat.addUpdateListener(new s36(this, (byte) 0));
                this.M1 = true;
                ofFloat.addListener(new e46(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            d0();
        }
    }

    public final void d0() {
        a54 a54Var;
        h36 h36Var;
        if (this.N1 > 0 && (h36Var = ((ek8) this).T1.L1) != null) {
            h36Var.a();
        }
        if (!this.K1 && (a54Var = this.J1) != null && a54Var.getVisibility() != 8) {
            this.J1.setVisibility(8);
        }
        this.N1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h46 h46Var;
        gub gubVar;
        String str;
        if (i == dv7.H5 && (h46Var = this.z0) != null) {
            for (int i3 = 0; i3 < h46Var.getChildCount(); i3++) {
                View childAt = h46Var.getChildAt(i3);
                if ((childAt instanceof gub) && (str = (gubVar = (gub) childAt).C0) != null) {
                    gubVar.setTypeface(str);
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
        zt6 zt6Var;
        b6 b6Var;
        int i = 0;
        h46 h46Var = this.z0;
        if (view == h46Var) {
            float d = this.D1.d(this.w1);
            if (d > 0.0f) {
                int r1 = nwb.r1(d, 1090519039);
                Paint paint = this.E1;
                paint.setShadowLayer(bm.M(24.0f * d), 0.0f, 0.0f, r1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(h46Var.getX(), h46Var.getY());
                canvas.scale(h46Var.getScaleX(), h46Var.getScaleY(), h46Var.getWidth() / 2.0f, h46Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, h46Var.getWidth(), h46Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, h46Var.getWidth(), h46Var.getHeight(), this.F1);
                canvas.restore();
            }
        }
        if ((view == this.w0 || view == this.x0 || ((view == h46Var && h46Var.getClipChildren()) || (view == (b6Var = this.y0) && b6Var.getClipChildren()))) && (zt6Var = this.h0) != null) {
            canvas.save();
            if (!this.v0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = zt6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * zt6Var.e)) / zt6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * zt6Var.f)) / zt6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.l0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.N1) - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + i + this.m0;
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
        m43 m43Var = null;
        try {
            try {
                ra4 ra4Var = new ra4(getContext());
                ra4Var.g(1);
                ra4Var.f(1);
                ra4Var.b = false;
                sa4 a = ra4Var.a();
                if (!a.c.k()) {
                    if (o21.a) {
                        mf4.d("face detection is not operational");
                    }
                } else {
                    xo3 xo3Var = new xo3((byte) 4);
                    zd0 zd0Var = (zd0) xo3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    xo3Var.d = bitmap;
                    zd0Var.a = width;
                    zd0Var.b = height;
                    zd0Var.c = getFrameRotation();
                    if (((ByteBuffer) xo3Var.c) == null && ((Bitmap) xo3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(xo3Var);
                        ArrayList arrayList = new ArrayList();
                        cva paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            qa4 qa4Var = (qa4) h.get(h.keyAt(i));
                            int i2 = this.O0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            kg8 kg8Var = new kg8(qa4Var, bitmap, paintingSize, z);
                            if (kg8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(kg8Var);
                            }
                        }
                        this.N0 = arrayList;
                    } catch (Throwable th) {
                        mf4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                mf4.g(e, true);
                if (0 != 0) {
                    m43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                m43Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        ue8 ue8Var = this.v1;
        ue8Var.h(intValue, true);
        ue8Var.g();
        setNewColor(num.intValue());
        int d = ue8Var.d();
        j46 j46Var = this.g1;
        j46Var.setSelectedColorIndex(d);
        j46Var.getAdapter().f();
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
        zt6 zt6Var = this.h0;
        if (zt6Var != null) {
            return zt6Var.d + zt6Var.k;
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
        bn[] bnVarArr;
        h46 h46Var = this.z0;
        int childCount = h46Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = h46Var.getChildAt(i);
            if (childAt instanceof hcb) {
                TLRPC.Document sticker = ((hcb) childAt).getSticker();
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
            } else if (childAt instanceof gub) {
                CharSequence text = ((gub) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.p1, bnVar.getDocumentId());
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

    public si9 getRenderView() {
        return this.w0;
    }

    public float getSelectedEntityBottom() {
        r64 r64Var = this.s0;
        h46 h46Var = this.z0;
        if (r64Var == null) {
            return getY() + h46Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        r64Var.getLocationInWindow(iArr);
        return (h46Var.getScaleY() * this.s0.getHeight()) + iArr[1];
    }

    public vvb getThanosEffect() {
        if (!vvb.c()) {
            return null;
        }
        if (this.A0 == null) {
            vvb vvbVar = new vvb(getContext(), new r36(this, (byte) 0));
            this.A0 = vvbVar;
            addView(vvbVar);
        }
        return this.A0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.s0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        g46 g46Var = this.w0;
        float translationX = ((x - g46Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / g46Var.getScaleX();
        float y = ((((motionEvent.getY() - g46Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + bm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / g46Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-g46Var.getRotation());
        double d2 = y;
        float measuredWidth = (g46Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (g46Var.getMeasuredHeight() / 2.0f) + ((float) js8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        g46Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        hcb hcbVar;
        r64 r64Var = this.s0;
        if (r64Var != null) {
            PointF x0 = x0(r64Var);
            r64 r64Var2 = this.s0;
            boolean z = r64Var2 instanceof hcb;
            h46 h46Var = this.z0;
            if (z) {
                hcb hcbVar2 = new hcb(getContext(), (hcb) this.s0, x0);
                hcbVar2.setDelegate(this);
                h46Var.addView(hcbVar2);
                hcbVar = hcbVar2;
            } else if (r64Var2 instanceof gub) {
                gub gubVar = new gub(getContext(), (gub) this.s0, x0);
                gubVar.setDelegate(this);
                gubVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                h46Var.addView(gubVar, k1f.c(-2.0f, -2));
                hcbVar = gubVar;
            } else {
                hcbVar = null;
            }
            l0(hcbVar);
            n0(hcbVar, true);
        }
        o8 o8Var = this.r1;
        if (o8Var != null && o8Var.isShowing()) {
            this.r1.d(true);
        }
    }

    @Override
    public final boolean i(r64 r64Var) {
        return n0(r64Var, true);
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

    public final void l0(r64 r64Var) {
        if (r64Var == null) {
            return;
        }
        this.f0.b(r64Var.getUUID(), new y36(this, r64Var, (byte) 0));
    }

    public final void m0(r64 r64Var) {
        r64 r64Var2 = this.s0;
        if (r64Var == r64Var2 && r64Var2 != null) {
            r64Var2.l(r64Var2.o0, false);
            this.s0 = null;
            if (r64Var instanceof gub) {
                ValueAnimator valueAnimator = this.J0;
                if (valueAnimator != null && this.H0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.z0.removeView(r64Var);
        if (r64Var != null) {
            UUID uuid = r64Var.getUUID();
            rhc rhcVar = this.f0;
            rhcVar.b.remove(uuid);
            rhcVar.c.remove(uuid);
            bm.f3(new psb(rhcVar, (byte) 24));
        }
        b58 b58Var = this.L0;
        tm4 tm4Var = this.M0;
        b58Var.setValueOverride(tm4Var);
        b58Var.setShowPreview(true);
        float f = tm4Var.get();
        vob vobVar = this.k1;
        vobVar.c = f;
        o0(vobVar, null);
    }

    public final boolean n0(r64 r64Var, boolean z) {
        o46 o46Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = r64Var instanceof gub;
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
            gub gubVar = (gub) r64Var;
            int gravity = gubVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            f38 f38Var = this.U0;
            f38Var.setAlignment(i);
            f38Var.setTypeface(gubVar.getTypeface().a);
            f38Var.e(gubVar.getType(), true);
            this.D0.invalidate();
        }
        r64 r64Var2 = this.s0;
        if (r64Var2 != null) {
            if (r64Var2 == r64Var) {
                boolean z4 = this.t0;
                if (!z4 && (r64Var2 instanceof vd1) && !r64Var.f0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(r64Var2);
                    u0(new y36(this, r64Var2, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
                    return true;
                } else {
                    if (r64Var2 instanceof gub) {
                        bm.H3(((gub) r64Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            o46Var = this;
            r64Var2.l(r64Var2.o0, false);
            r64 r64Var3 = o46Var.s0;
            if (r64Var3 instanceof gub) {
                ((gub) r64Var3).r();
                if (!z3) {
                    o46Var.t0 = false;
                    bm.w1(((gub) o46Var.s0).getFocusedView());
                    o46Var.c0(false);
                }
            }
            z2 = true;
        } else {
            o46Var = this;
            z2 = false;
        }
        r64 r64Var4 = o46Var.s0;
        o46Var.s0 = r64Var;
        if ((r64Var4 instanceof gub) && TextUtils.isEmpty(((gub) r64Var4).getText()) && !(r64Var4 instanceof vd1)) {
            o46Var.m0(r64Var4);
        }
        r64 r64Var5 = o46Var.s0;
        tm4 tm4Var = o46Var.M0;
        vob vobVar = o46Var.k1;
        b58 b58Var = o46Var.L0;
        if (r64Var5 != null) {
            b6 b6Var = o46Var.y0;
            r64Var5.o0 = b6Var;
            r64Var5.l(b6Var, true);
            o46Var.z0.bringChildToFront(o46Var.s0);
            r64 r64Var6 = o46Var.s0;
            if (r64Var6 instanceof gub) {
                gub gubVar2 = (gub) r64Var6;
                gubVar2.B0 = false;
                gubVar2.getSwatch().c = vobVar.c;
                o46Var.o0(gubVar2.getSwatch(), null);
                o46Var.setTextWeightRange(gubVar2);
                b58Var.setValueOverride(new a46(gubVar2, (int) (o46Var.r0.a / 9.0f), (byte) 0));
                b58Var.setShowPreview(false);
                return true;
            }
            b58Var.setValueOverride(tm4Var);
            b58Var.setShowPreview(true);
            vobVar.c = tm4Var.get();
            o46Var.o0(vobVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = o46Var.J0;
        if (valueAnimator2 != null && o46Var.H0 != 0) {
            valueAnimator2.cancel();
        }
        if (o46Var.l1) {
            o46Var.s0(false);
        }
        o46Var.y0(0);
        b58Var.setValueOverride(tm4Var);
        b58Var.setShowPreview(true);
        vobVar.c = tm4Var.get();
        o46Var.o0(vobVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(vob vobVar, Integer num) {
        vob vobVar2 = this.k1;
        if (vobVar2 != vobVar) {
            vobVar2.a = vobVar.a;
            vobVar2.b = vobVar.b;
            vobVar2.c = vobVar.c;
            int i = this.p1;
            ue8.e(i).h(vobVar.a, true);
            ue8.e(i).j(vobVar.c);
        }
        int i2 = vobVar.a;
        g46 g46Var = this.w0;
        g46Var.setColor(i2);
        g46Var.setBrushSize(vobVar.c);
        int i3 = vobVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new q54(this, num, i3, (byte) 2));
            duration.start();
        } else {
            k46 k46Var = this.C0;
            if (k46Var != null) {
                k46Var.invalidate();
            }
        }
        r64 r64Var = this.s0;
        if ((r64Var instanceof gub) && !this.y1) {
            ((gub) r64Var).setSwatch(new vob(vobVar.b, vobVar.c, vobVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.H5);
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
            qd1Var.a.j(false);
        }
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int J;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.J1 != null) {
            if (bm.R1()) {
                J = i6 - this.J1.getMeasuredHeight();
            } else {
                J = (J() + i6) - this.J1.getMeasuredHeight();
            }
            a54 a54Var = this.J1;
            a54Var.layout(0, J, a54Var.getMeasuredWidth(), this.J1.getMeasuredHeight() + J);
        }
        if (!this.v0) {
            i7 = bm.m;
        }
        g46 g46Var = this.w0;
        int ceil = (int) Math.ceil((i5 - g46Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + op9.w(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - bm.M(48.0f)) - g46Var.getMeasuredHeight()) / 2, i7);
        g46Var.layout(ceil, additionalTop, g46Var.getMeasuredWidth() + ceil, g46Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.x0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = g46Var.getMeasuredWidth();
        h46 h46Var = this.z0;
        int measuredWidth2 = ((measuredWidth - h46Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((g46Var.getMeasuredHeight() - h46Var.getMeasuredHeight()) / 2) + additionalTop;
        h46Var.layout(measuredWidth2, measuredHeight, h46Var.getMeasuredWidth() + measuredWidth2, h46Var.getMeasuredHeight() + measuredHeight);
        vvb vvbVar = this.A0;
        if (vvbVar != null) {
            vvbVar.layout(measuredWidth2, measuredHeight, h46Var.getMeasuredWidth() + measuredWidth2, h46Var.getMeasuredHeight() + measuredHeight);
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
        int currentActionBarHeight2 = (((bm.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - bm.M(48.0f);
        Bitmap bitmap = this.d0;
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
        this.w0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.x0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.r0.a;
        this.q0 = f4;
        h46 h46Var = this.z0;
        h46Var.setScaleX(f4);
        h46Var.setScaleY(this.q0);
        h46Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.r0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.r0.b, 1073741824));
        vvb vvbVar = this.A0;
        if (vvbVar != null) {
            vvbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.r0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.r0.b, 1073741824));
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
        frameLayout.setPadding(frameLayout.getPaddingLeft(), bm.M(12.0f) + bm.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.p0 = false;
        if (bm.M(20.0f) >= 0 && !this.K1 && !this.M1) {
            this.p0 = true;
            d0();
            this.p0 = false;
        }
        if (bm.M(20.0f) < 0) {
            d0();
        }
        a54 a54Var = this.J1;
        if (a54Var != null) {
            measureChild(a54Var, i, i2);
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
            zt6 zt6Var = this.h0;
            if (zt6Var != null) {
                float f14 = zt6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = zt6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (zt6Var.e * f11)), f5 / ((int) (zt6Var.f * f12)));
                    f7 = f14 * max;
                    float C = kwb.C(zt6Var.a, measuredWidth, f, max);
                    float f15 = zt6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (zt6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = zt6Var.d + i2;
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
        b58 b58Var = this.L0;
        if (!z && !(e21Var instanceof a21)) {
            b58Var.b(0.05f, 1.0f);
        } else {
            b58Var.b(0.4f, 1.75f);
        }
        b58Var.setDrawCenter(!(e21Var instanceof d21));
        g46 g46Var = this.w0;
        if (g46Var.getCurrentBrush() instanceof d21) {
            this.K0 = true;
        }
        g46Var.setBrush(e21Var);
        vob vobVar = this.k1;
        int i = vobVar.a;
        vobVar.a = ue8.e(this.p1).c();
        vobVar.c = this.M0.get();
        o0(vobVar, Integer.valueOf(i));
        this.x0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.l1 != z) {
            this.l1 = z;
            fya fyaVar = this.m1;
            if (fyaVar != null) {
                fyaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            fya fyaVar2 = new fya(new fo4(f));
            this.m1 = fyaVar2;
            gya gyaVar = new gya();
            if (!z) {
                f2 = 0.0f;
            }
            gyaVar.i = f2;
            gyaVar.b(1250.0f);
            gyaVar.a(1.0f);
            fyaVar2.m = gyaVar;
            if (!this.L1 && !this.K1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.C0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.m1.b(new cv3() {
                @Override
                public final void a(fya fyaVar3, float f3, float f4) {
                    int i;
                    o46 o46Var = o46.this;
                    k46 k46Var = o46Var.C0;
                    float f5 = f3 / 1000.0f;
                    o46Var.n1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(o46Var.n1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(o46Var.n1, 0.25f) / 0.25f));
                    j46 j46Var = o46Var.g1;
                    float f7 = o46Var.n1;
                    boolean z3 = z;
                    j46Var.I1(z3, f7);
                    o46Var.b0.setProgress(o46Var.n1);
                    o46Var.a0.setProgress(o46Var.n1);
                    o46Var.F0.setTranslationY(bm.M(32.0f) * o46Var.n1);
                    if (zArr[0]) {
                        float f8 = o46Var.n1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = bm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        k46Var.setTranslationY(translationY - (M * i));
                    }
                    k46Var.invalidate();
                    if (viewGroup == o46Var.U0) {
                        o46Var.D0.invalidate();
                    }
                }
            });
            this.m1.a(new v36(this, z, (byte) 1));
            this.m1.h();
            if (z) {
                j46 j46Var = this.g1;
                j46Var.setVisibility(0);
                j46Var.setSelectedColorIndex(ue8.e(this.p1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(qm0 qm0Var) {
        qm0Var.r(bm.M(4.0f));
        this.G1 = qm0Var;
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
        h36 h36Var;
        if (!this.L1 && !this.K1) {
            Z(true);
            return;
        }
        boolean z = this.K1;
        if (z && (h36Var = ((ek8) this).T1.L1) != null) {
            h36Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            r64 r64Var = this.s0;
            if (r64Var instanceof gub) {
                bm.H3(((gub) r64Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        f38 f38Var = this.U0;
        if (i == 1) {
            a54 a54Var = this.J1;
            if (a54Var != null && a54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            a54 a54Var2 = this.J1;
            if (a54Var2 != null && a54Var2.d1 != njc.t0) {
                removeView(a54Var2);
                a54Var2 = null;
                this.J1 = null;
            }
            if (a54Var2 == null) {
                a54 a54Var3 = new a54(null, true, false, false, getContext(), false, null, null, true, this.q1, false, false);
                this.J1 = a54Var3;
                a54Var3.V0 = true;
                a54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.J1.setForseMultiwindowLayout(true);
                }
                this.J1.setDelegate(new f46(this));
                addView(this.J1);
            }
            this.J1.setVisibility(0);
            this.K1 = true;
            a54 a54Var4 = this.J1;
            if (this.O1 <= 0) {
                if (bm.R1()) {
                    this.O1 = bm.M(150.0f);
                } else {
                    this.O1 = xi7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.P1;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.P1 = i2;
                } else {
                    i2 = xi7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.P1 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.O1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a54Var4.getLayoutParams();
            layoutParams.height = i2;
            a54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                r64 r64Var = this.s0;
                if (r64Var instanceof gub) {
                    bm.w1(((gub) r64Var).getEditText());
                }
            }
            this.N1 = i2;
            requestLayout();
            h36 h36Var = ((ek8) this).T1.L1;
            if (h36Var != null) {
                h36Var.a();
            }
            s02 emojiButton = f38Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(q02.d, true);
            }
            getHeight();
            if (!z && !this.L1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.N1, 0.0f);
                ofFloat.addUpdateListener(new s36(this, (byte) 1));
                ofFloat.addListener(new e46(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        s02 emojiButton2 = f38Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(q02.e, true);
        }
        a54 a54Var5 = this.J1;
        if (a54Var5 != null) {
            this.K1 = false;
            if (bm.D || bm.E) {
                a54Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.N1 = 0;
        }
        h36 h36Var2 = ((ek8) this).T1.L1;
        if (h36Var2 != null) {
            h36Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = bm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.z0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) js8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, o46 o46Var, int i, int i2, int i3) {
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
            this.s1.setDispatchKeyEventListener(new u36(this));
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
        this.s1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
        this.r1.setFocusable(true);
        this.r1.showAtLocation(o46Var, i, i2 - (this.s1.getMeasuredWidth() / 2), i3 - this.s1.getMeasuredHeight());
        o8.i(this.s1);
    }

    @Override
    public final void updateColors() {
        this.o1.setColor(-15132391);
    }

    @Override
    public final int[] v(r64 r64Var) {
        return b0(r64Var);
    }

    public final void v0(boolean z) {
        float f;
        if (this.e1 != z) {
            this.e1 = z;
            fya fyaVar = this.f1;
            if (fyaVar != null) {
                fyaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            fya fyaVar2 = new fya(new fo4(f));
            this.f1 = fyaVar2;
            gya gyaVar = new gya();
            if (!z) {
                f2 = 0.0f;
            }
            gyaVar.i = f2;
            gyaVar.b(1250.0f);
            gyaVar.a(1.0f);
            fyaVar2.m = gyaVar;
            if (z) {
                q38 q38Var = this.V0;
                q38Var.setAlpha(0.0f);
                q38Var.setVisibility(0);
            }
            this.f1.b(new q20(this, (byte) 5));
            this.f1.a(new v36(this, z, (byte) 0));
            this.f1.h();
        }
    }

    @Override
    public final ue8 w() {
        return ue8.e(this.p1);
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
        this.g0.postRunnable(new qo3((byte) 20));
    }

    public final PointF x0(r64 r64Var) {
        float f = 200.0f;
        zt6 zt6Var = this.h0;
        if (zt6Var != null) {
            f = 200.0f / zt6Var.c;
        }
        if (r64Var != null) {
            PointF position = r64Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (zt6Var != null) {
            f2 = 100.0f / zt6Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                h46 h46Var = this.z0;
                if (i >= h46Var.getChildCount()) {
                    break;
                }
                View childAt = h46Var.getChildAt(i);
                if (childAt instanceof r64) {
                    PointF position2 = ((r64) childAt).getPosition();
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
            ue8 e = ue8.e(i3);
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
            int c = ue8.e(i3).c();
            vob vobVar = this.k1;
            vobVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.y1 = z2;
            o0(vobVar, null);
            this.y1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.J0 = duration;
            duration.setInterpolator(t63.f);
            this.J0.addUpdateListener(new hl(this, viewGroup, viewGroup2, (byte) 2));
            this.J0.addListener(new qr1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.J0.start();
        }
    }

    @Override
    public final void z() {
        u0(new r36(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            h46 h46Var = this.z0;
            if (i < h46Var.getChildCount()) {
                View childAt = h46Var.getChildAt(i);
                if (childAt != this.s0) {
                    if (childAt instanceof r64) {
                        r64 r64Var = (r64) childAt;
                        if (!r64Var.n0 && r64Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((r64) childAt).m();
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
