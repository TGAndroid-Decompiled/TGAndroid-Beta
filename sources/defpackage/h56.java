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
public abstract class h56 extends kwa implements y38, c74, t38, iwa, kv7 {
    public final b56 A0;
    public final td1 A1;
    public exb B0;
    public v46 B1;
    public final FrameLayout C0;
    public final t64 C1;
    public final d56 D0;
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
    public m54 K1;
    public boolean L0;
    public boolean L1;
    public final r58 M0;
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
    public final z38 U0;
    public final v38 V0;
    public final h48 W0;
    public final ImageView X0;
    public final LinearLayout Y0;
    public final TextView Z0;
    public final TextView a1;
    public final l38 b0;
    public final TextView b1;
    public final q38 c0;
    public final Paint c1;
    public float d0;
    public final Paint d1;
    public final Bitmap e0;
    public float e1;
    public final Bitmap f0;
    public boolean f1;
    public final zic g0;
    public jza g1;
    public final rr3 h0;
    public final c56 h1;
    public final iu6 i0;
    public final Paint i1;
    public float j0;
    public final Paint j1;
    public float k0;
    public final Paint k1;
    public float l0;
    public final cqb l1;
    public float m0;
    public boolean m1;
    public float n0;
    public jza n1;
    public float o0;
    public float o1;
    public float p0;
    public final Paint p1;
    public boolean q0;
    public final int q1;
    public float r0;
    public final i46 r1;
    public ewa s0;
    public o8 s1;
    public e74 t0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout t1;
    public boolean u0;
    public Rect u1;
    public int v0;
    public Runnable v1;
    public final boolean w0;
    public final nf8 w1;
    public final a56 x0;
    public boolean x1;
    public final wb y0;
    public float y1;
    public final b6 z0;
    public boolean z1;

    public h56(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, iu6 iu6Var, li8 li8Var, final rxb rxbVar) {
        super(context, activity);
        td1 td1Var;
        boolean z;
        int i3;
        int i4;
        ly3[] ly3VarArr;
        yd1 yd1Var;
        ArrayList arrayList2 = arrayList;
        boolean z2 = false;
        this.H0 = 0;
        this.I0 = -1;
        final vk8 vk8Var = (vk8) this;
        this.N0 = new pd3(vk8Var, (byte) 17);
        byte b = 1;
        this.c1 = new Paint(1);
        this.d1 = new Paint(1);
        this.i1 = new Paint(1);
        this.j1 = new Paint(1);
        this.k1 = new Paint(1);
        cqb cqbVar = new cqb(1.0f, 0.016773745f, -1);
        this.l1 = cqbVar;
        this.p1 = new Paint(1);
        t64 t64Var = new t64(vk8Var);
        this.C1 = t64Var;
        this.D1 = false;
        this.E1 = new gn(350L, (View) this, f73.h);
        this.F1 = new Paint(1);
        Paint paint = new Paint(1);
        this.G1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        byte b2 = 2;
        this.I1 = new float[2];
        this.J1 = new int[2];
        new bx3(vk8Var, (byte) 20);
        setDelegate(this);
        this.q1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.I(i)) {
            td1Var = new td1(captionsVideoFile, t64Var);
        } else {
            td1Var = null;
        }
        this.A1 = td1Var;
        if (td1Var != null) {
            td1Var.d = new ub5(vk8Var, (byte) 28);
        }
        this.r1 = new rxb() {
            @Override
            public final boolean a() {
                return vxb.I.o();
            }

            @Override
            public final ColorFilter b() {
                return vxb.p3;
            }

            @Override
            public final Paint c(String str) {
                return vxb.U0(str);
            }

            @Override
            public final sha d() {
                return vxb.X;
            }

            @Override
            public final boolean e() {
                return doa.C0;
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
                if (i5 == vxb.A8) {
                    return -14145495;
                }
                if (i5 != vxb.y8) {
                    if (i5 == vxb.b5) {
                        return -14737633;
                    }
                    if (i5 == vxb.d5) {
                        return -592138;
                    }
                    if (i5 == vxb.l5) {
                        return -8553091;
                    }
                    if (i5 != vxb.tf) {
                        if (i5 == vxb.wf) {
                            return -1610612736;
                        }
                        if (i5 == vxb.zf || i5 == vxb.Df || i5 == vxb.yf) {
                            return -9539985;
                        }
                        if (i5 != vxb.A6) {
                            int i6 = vxb.vi;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == vxb.c6) {
                                return 536870911;
                            }
                            if (i5 != vxb.oi && i5 != vxb.ni && i5 != vxb.pi) {
                                if (i5 == vxb.qi) {
                                    return 352321535;
                                }
                                if (i5 != vxb.vf && i5 != i6) {
                                    if (i5 == vxb.uf) {
                                        return 780633991;
                                    }
                                    if (i5 == vxb.U6) {
                                        return -15921907;
                                    }
                                    if (i5 == vxb.g7) {
                                        return -12500671;
                                    }
                                    if (i5 == vxb.f7) {
                                        return -13133079;
                                    }
                                    if (i5 == vxb.h7) {
                                        return -1;
                                    }
                                    if (i5 == vxb.X5) {
                                        return -15198183;
                                    }
                                    if (i5 == vxb.X6) {
                                        return -16777216;
                                    }
                                    rxb rxbVar2 = rxb.this;
                                    if (rxbVar2 != null) {
                                        return rxbVar2.i(i5);
                                    }
                                    return vxb.v0(null, i5, false);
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
            public final rxb h() {
                return this;
            }

            @Override
            public final void j(int i5, int i6) {
            }
        };
        this.i0 = iu6Var;
        this.w0 = context instanceof BubbleActivity;
        nf8 e = nf8.e(i);
        this.w1 = e;
        e.i(0, true);
        cqbVar.a = e.c();
        cqbVar.c = e.i;
        rr3 rr3Var = new rr3("Paint", true);
        this.h0 = rr3Var;
        this.e0 = bitmap;
        this.f0 = bitmap2;
        this.P0 = i2;
        zic zicVar = new zic();
        this.g0 = zicVar;
        zicVar.a = new x55(vk8Var, (byte) 16);
        a56 a56Var = new a56(vk8Var, context, new y58(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.x0 = a56Var;
        a56Var.setDelegate(new vt4(vk8Var, li8Var, false, (byte) 5));
        a56Var.setUndoStore(zicVar);
        a56Var.setQueue(rr3Var);
        a56Var.setVisibility(4);
        addView(a56Var, x2f.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, vk8Var);
        this.y0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, x2f.e(-1, -1, 51));
        b56 b56Var = new b56(vk8Var, context, new ul4(vk8Var, (byte) 13));
        this.A0 = b56Var;
        addView(b56Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i5 = 0;
            yd1 yd1Var2 = null;
            while (i5 < size) {
                ooc oocVar = (ooc) arrayList2.get(i5);
                byte b3 = oocVar.a;
                if (b3 == 0) {
                    ?? Y = Y(oocVar.C, oocVar.B, z2);
                    if ((oocVar.b & b2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = oocVar.q;
                    layoutParams.height = oocVar.r;
                    i3 = size;
                    i4 = i5;
                    yd1Var = Y;
                } else if (b3 == 11) {
                    if (yd1Var2 != null) {
                        i4 = i5;
                        i3 = size;
                        yd1Var2.u(oocVar.V, oocVar.W, oocVar.j, oocVar.X);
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
                        W.setType(oocVar.b);
                        W.setTypeface(oocVar.n);
                        W.setBaseFontSize(oocVar.m);
                        q0(W, oocVar.p);
                        cqb swatch = W.getSwatch();
                        swatch.a = oocVar.l;
                        W.setSwatch(swatch);
                        W.u(oocVar.V, oocVar.W, oocVar.j, oocVar.X);
                        yd1Var2 = W;
                        yd1Var = W;
                    }
                } else {
                    i3 = size;
                    i4 = i5;
                    if (b3 == b) {
                        ?? Z = Z(false);
                        Z.setType(oocVar.b);
                        Z.setTypeface(oocVar.n);
                        Z.setBaseFontSize(oocVar.m);
                        SpannableString spannableString = new SpannableString(oocVar.j);
                        ArrayList arrayList3 = oocVar.k;
                        int i6 = 0;
                        for (int size2 = arrayList3.size(); i6 < size2; size2 = size2) {
                            Object obj = arrayList3.get(i6);
                            i6++;
                            noc nocVar = (noc) obj;
                            bn bnVar = new bn(nocVar.document_id, Z.getFontMetricsInt());
                            int i7 = nocVar.offset;
                            spannableString.setSpan(bnVar, i7, nocVar.length + i7, 33);
                        }
                        CharSequence m = oy3.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (ly3VarArr = (ly3[]) ((Spanned) m).getSpans(0, m.length(), ly3.class)) != null) {
                            for (ly3 ly3Var : ly3VarArr) {
                                ly3Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, oocVar.p);
                        cqb swatch2 = Z.getSwatch();
                        swatch2.a = oocVar.l;
                        Z.setSwatch(swatch2);
                        yd1Var = Z;
                    } else if (b3 == 2) {
                        ?? X = X(oocVar.j, false);
                        X.D0 = false;
                        if ((oocVar.b & 2) != 0) {
                            X.r(false);
                        }
                        if ((oocVar.b & 16) != 0) {
                            X.t(false);
                        }
                        ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                        layoutParams2.width = oocVar.q;
                        layoutParams2.height = oocVar.r;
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
                yd1Var.setX((oocVar.c * this.s0.a) - (((1.0f - oocVar.v) * oocVar.q) / 2.0f));
                yd1Var.setY((oocVar.d * this.s0.b) - (((1.0f - oocVar.v) * oocVar.r) / 2.0f));
                yd1Var.setPosition(new PointF((oocVar.q / 2.0f) + yd1Var.getX(), (oocVar.r / 2.0f) + yd1Var.getY()));
                yd1Var.setScale(oocVar.v);
                yd1Var.setRotation((float) (((-oocVar.e) / 3.141592653589793d) * 180.0d));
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
        addView(frameLayout, x2f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131232557);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(vxb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                vk8 vk8Var2 = vk8Var;
                switch (b4) {
                    case 0:
                        a56 a56Var2 = vk8Var2.x0;
                        if (a56Var2 != null && (a56Var2.getCurrentBrush() instanceof d21)) {
                            a56Var2.b();
                            vk8Var2.U0.setSelectedIndex(1);
                            vk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        vk8Var2.g0.c();
                        return;
                    case 1:
                        a56 a56Var3 = vk8Var2.x0;
                        zic zicVar2 = vk8Var2.g0;
                        if (zicVar2.a()) {
                            if (a56Var3 != null && (a56Var3.getCurrentBrush() instanceof d21)) {
                                a56Var3.b();
                                vk8Var2.U0.setSelectedIndex(1);
                                vk8Var2.s((e21) e21.a.get(0));
                            }
                            a56Var3.a();
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            vk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        e74 e74Var = vk8Var2.t0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (vk8Var2.L1) {
                            vk8Var2.c0(false);
                        }
                        vk8Var2.m0(vk8Var2.t0);
                        vk8Var2.n0(null, true);
                        return;
                    default:
                        vk8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, x2f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(vxb.c0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(fi6.M0(2131746909, null));
        linearLayout.addView(go4.k(context, 2131232558), x2f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, x2f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 8));
        frameLayout.addView(linearLayout, x2f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.Z0 = textView2;
        textView2.setBackground(vxb.c0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(fi6.M0(2131746921, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                vk8 vk8Var2 = vk8Var;
                switch (b4) {
                    case 0:
                        a56 a56Var2 = vk8Var2.x0;
                        if (a56Var2 != null && (a56Var2.getCurrentBrush() instanceof d21)) {
                            a56Var2.b();
                            vk8Var2.U0.setSelectedIndex(1);
                            vk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        vk8Var2.g0.c();
                        return;
                    case 1:
                        a56 a56Var3 = vk8Var2.x0;
                        zic zicVar2 = vk8Var2.g0;
                        if (zicVar2.a()) {
                            if (a56Var3 != null && (a56Var3.getCurrentBrush() instanceof d21)) {
                                a56Var3.b();
                                vk8Var2.U0.setSelectedIndex(1);
                                vk8Var2.s((e21) e21.a.get(0));
                            }
                            a56Var3.a();
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            vk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        e74 e74Var = vk8Var2.t0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (vk8Var2.L1) {
                            vk8Var2.c0(false);
                        }
                        vk8Var2.m0(vk8Var2.t0);
                        vk8Var2.n0(null, true);
                        return;
                    default:
                        vk8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = zs8.l(frameLayout, textView2, x2f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.a1 = l;
        l.setBackground(vxb.c0(822083583, 7, -1));
        l.setText(fi6.M0(2131752060, null));
        l.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(bm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                vk8 vk8Var2 = vk8Var;
                switch (b4) {
                    case 0:
                        a56 a56Var2 = vk8Var2.x0;
                        if (a56Var2 != null && (a56Var2.getCurrentBrush() instanceof d21)) {
                            a56Var2.b();
                            vk8Var2.U0.setSelectedIndex(1);
                            vk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        vk8Var2.g0.c();
                        return;
                    case 1:
                        a56 a56Var3 = vk8Var2.x0;
                        zic zicVar2 = vk8Var2.g0;
                        if (zicVar2.a()) {
                            if (a56Var3 != null && (a56Var3.getCurrentBrush() instanceof d21)) {
                                a56Var3.b();
                                vk8Var2.U0.setSelectedIndex(1);
                                vk8Var2.s((e21) e21.a.get(0));
                            }
                            a56Var3.a();
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            vk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        e74 e74Var = vk8Var2.t0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (vk8Var2.L1) {
                            vk8Var2.c0(false);
                        }
                        vk8Var2.m0(vk8Var2.t0);
                        vk8Var2.n0(null, true);
                        return;
                    default:
                        vk8Var2.n0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = zs8.l(frameLayout, l, x2f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.b1 = l2;
        l2.setBackground(vxb.c0(822083583, 7, -1));
        l2.setText(fi6.M0(2131751313, null));
        l2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(bm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                vk8 vk8Var2 = vk8Var;
                switch (b4) {
                    case 0:
                        a56 a56Var2 = vk8Var2.x0;
                        if (a56Var2 != null && (a56Var2.getCurrentBrush() instanceof d21)) {
                            a56Var2.b();
                            vk8Var2.U0.setSelectedIndex(1);
                            vk8Var2.s((e21) e21.a.get(0));
                            return;
                        }
                        vk8Var2.g0.c();
                        return;
                    case 1:
                        a56 a56Var3 = vk8Var2.x0;
                        zic zicVar2 = vk8Var2.g0;
                        if (zicVar2.a()) {
                            if (a56Var3 != null && (a56Var3.getCurrentBrush() instanceof d21)) {
                                a56Var3.b();
                                vk8Var2.U0.setSelectedIndex(1);
                                vk8Var2.s((e21) e21.a.get(0));
                            }
                            a56Var3.a();
                            zicVar2.c.clear();
                            zicVar2.b.clear();
                            bm.f3(new vtb(zicVar2, (byte) 25));
                            vk8Var2.A0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        e74 e74Var = vk8Var2.t0;
                        if (e74Var instanceof pvb) {
                            bm.w1(((pvb) e74Var).getFocusedView());
                        }
                        if (vk8Var2.L1) {
                            vk8Var2.c0(false);
                        }
                        vk8Var2.m0(vk8Var2.t0);
                        vk8Var2.n0(null, true);
                        return;
                    default:
                        vk8Var2.n0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, x2f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        d56 d56Var = new d56(vk8Var, context);
        this.D0 = d56Var;
        d56Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        d56Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(d56Var, x2f.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        z38 z38Var = new z38(context, z);
        this.U0 = z38Var;
        z38Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        z38Var.setDelegate(this);
        z38Var.setSelectedIndex(1);
        d56Var.addView(z38Var, x2f.c(48.0f, -1));
        v38 v38Var = new v38(context);
        this.V0 = v38Var;
        v38Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        v38Var.setVisibility(8);
        v38Var.setDelegate(this);
        v38Var.setAlignment(nf8.e(i).g);
        d56Var.addView(v38Var, x2f.c(48.0f, -1));
        kd kdVar = new kd(vk8Var, context);
        this.E0 = kdVar;
        addView(kdVar, x2f.c(-1.0f, -1));
        h48 h48Var = new h48(context);
        this.W0 = h48Var;
        h48Var.setVisibility(8);
        h48Var.setOnItemClickListener(new xk4(vk8Var, (byte) 8));
        v38Var.setTypefaceListView(h48Var);
        kdVar.addView(h48Var, x2f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.c1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.c1.setColor(1728053247);
        this.c1.setStrokeWidth(Math.max(2, bm.M(1.0f)));
        this.d1.setColor(vxb.u0(vxb.A8, this.r1));
        c56 c56Var = new c56(vk8Var, context);
        this.h1 = c56Var;
        c56Var.setVisibility(8);
        c56Var.setColorPalette(nf8.e(i));
        c56Var.setColorListener(new k46(vk8Var, (byte) 0));
        d56Var.addView(c56Var, x2f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        l38 l38Var = new l38(context);
        this.b0 = l38Var;
        l38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        l38Var.setBackground(vxb.c0(1090519039, 1, -1));
        d56Var.addView(l38Var, x2f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        q38 q38Var = new q38(context);
        this.c0 = q38Var;
        q38Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        q38Var.setBackground(vxb.c0(1090519039, 1, -1));
        q38Var.setOnClickListener(new rx4(vk8Var, context, bitmap2, (byte) 6));
        d56Var.addView(q38Var, x2f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        r58 r58Var = new r58(context);
        this.M0 = r58Var;
        r58Var.setColorSwatch(this.l1);
        r58Var.setRenderView(this.x0);
        r58Var.setValueOverride(this.N0);
        this.l1.c = this.N0.get();
        r58Var.setOnUpdate(new f33(vk8Var, i, (byte) 19));
        addView(r58Var, x2f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.F0 = frameLayout2;
        addView(frameLayout2, x2f.c(-1.0f, -1));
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

    private ewa getPaintingSize() {
        int i;
        ewa ewaVar = this.s0;
        if (ewaVar != null) {
            return ewaVar;
        }
        Bitmap bitmap = this.e0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = doa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        ewa ewaVar2 = new ewa(width, height);
        float f = i;
        ewaVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        ewaVar2.b = floor;
        if (floor > f) {
            ewaVar2.b = f;
            ewaVar2.a = (float) Math.floor((f * width) / height);
        }
        this.s0 = ewaVar2;
        return ewaVar2;
    }

    public static void q0(pvb pvbVar, int i) {
        int i2;
        pvbVar.setAlign(i);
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
        pvbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = fi6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        pvbVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        cqb cqbVar = this.l1;
        int i2 = cqbVar.a;
        cqbVar.a = i;
        o0(cqbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.v0 = i;
        e74 e74Var = this.t0;
        if (e74Var instanceof pvb) {
            ((pvb) e74Var).setType(i);
        }
        nf8 e = nf8.e(this.q1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.V0.setOutlineType(i);
    }

    public void setTextWeightRange(e74 e74Var) {
        boolean z = e74Var instanceof yd1;
        r58 r58Var = this.M0;
        if (z) {
            r58Var.b(0.3f, 1.1f);
        } else {
            r58Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.G0 = h7Var;
        h7Var.setClipToPadding(false);
        this.G0.setOrientation(0);
        this.D0.addView(this.G0, x2f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.R0 = textView;
        textView.setText(fi6.M0(2131746919, null).toUpperCase());
        TextView textView2 = this.R0;
        int i = vxb.c6;
        i46 i46Var = this.r1;
        xyb.R(textView2, vxb.c0(vxb.u0(i, i46Var), 7, -1), null, xyb.M(i), i46Var);
        this.R0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(bm.o());
        this.R0.setSingleLine();
        this.R0.setOnClickListener(new h46(this, (byte) 0));
        this.G0.addView(this.R0, x2f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.S0 = textView3;
        textView3.setText(fi6.M0(2131746918, null).toUpperCase());
        xyb.R(this.S0, vxb.c0(vxb.u0(i, i46Var), 7, -1), null, xyb.M(i), i46Var);
        this.S0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.S0.setOnClickListener(new h46(this, (byte) 1));
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(bm.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.G0.addView(this.S0, x2f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.T0 = textView4;
        textView4.setText(fi6.M0(2131746917, null).toUpperCase());
        xyb.R(this.T0, vxb.c0(vxb.u0(i, i46Var), 7, -1), null, xyb.M(i), i46Var);
        this.T0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.T0.setTextColor(-1);
        this.T0.setTextSize(1, 14.0f);
        this.T0.setGravity(1);
        this.T0.setTypeface(bm.o());
        this.T0.setAlpha(0.6f);
        this.T0.setSingleLine();
        this.T0.setOnClickListener(new h46(this, (byte) 4));
        this.G0.addView(this.T0, x2f.l(1.0f, 0, -2));
    }

    @Override
    public final void A(e74 e74Var) {
        int[] b0 = b0(e74Var);
        u0(new s46(this, e74Var, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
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
                ij7.d1().edit().putInt("kbd_height_land3", this.Q1).commit();
            } else {
                this.P1 = i;
                ij7.d1().edit().putInt("kbd_height", this.P1).commit();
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
                b46 b46Var = ((vk8) this).U1.L1;
                if (b46Var != null) {
                    b46Var.a();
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
        e74 e74Var = this.t0;
        if (e74Var instanceof pvb) {
            if (((pvb) e74Var).getEditText().isFocused() && i > 0) {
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
            b46 b46Var2 = ((vk8) this).U1.L1;
            if (b46Var2 != null) {
                b46Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new s46(this, (e74) view, (byte) 1)).start();
    }

    public final PointF V() {
        iu6 iu6Var;
        ewa paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.i0 != null) {
            double radians = (float) Math.toRadians(-(iu6Var.k + iu6Var.d));
            float cos = (float) ((Math.cos(radians) * iu6Var.a) - (Math.sin(radians) * iu6Var.b));
            float d = (float) zs8.d(radians, iu6Var.b, Math.sin(radians) * iu6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final yd1 W() {
        ((vk8) this).U1.h0.isFocusable();
        ewa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        yd1 yd1Var = new yd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new cqb(1.0f, this.l1.c, -1));
        float f = paintingSize.a / 9.0f;
        l46 l46Var = new l46(this, (byte) 2);
        yd1Var.y0 = (int) (0.5f * f);
        yd1Var.z0 = (int) (f * 2.0f);
        yd1Var.A0 = l46Var;
        yd1Var.B0 = true;
        yd1Var.setStickyX(2);
        yd1Var.setDelegate(this);
        yd1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        yd1Var.setTypeface(nf8.e(this.q1).j);
        yd1Var.setType(3);
        td1 td1Var = this.A1;
        if (td1Var != null) {
            td1Var.b(yd1Var);
        } else {
            final t64 t64Var = this.C1;
            Objects.requireNonNull(t64Var);
            yd1Var.setPositionProvider(new x55(t64Var, (byte) 18));
            yd1Var.setOnEditing(new qmc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            t64Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            t64Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            yd1Var.setOnSeek(new qmc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            t64Var.l(((Boolean) obj).booleanValue());
                            return;
                        default:
                            t64Var.d0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.A0.addView(yd1Var, x2f.c(-2.0f, -2));
        q0(yd1Var, 1);
        iu6 iu6Var = this.i0;
        if (iu6Var != null) {
            yd1Var.j(1.0f / iu6Var.c);
            yd1Var.f(-(iu6Var.k + iu6Var.d));
        }
        return yd1Var;
    }

    public final ii8 X(String str, boolean z) {
        float f;
        ewa ewaVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            zf4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        b56 b56Var = this.A0;
        if (i > 0) {
            float floor = (float) Math.floor(b56Var.getMeasuredWidth() * 0.5d);
            ewaVar = new ewa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(b56Var.getMeasuredHeight() * 0.5d);
            ewaVar = new ewa(f * floor2, floor2);
        }
        ewa ewaVar2 = ewaVar;
        Pair O0 = bm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = ewaVar2.a;
            ewaVar2.a = ewaVar2.b;
            ewaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        ii8 ii8Var = new ii8(context, V, ewaVar2, str, intValue);
        ii8Var.setDelegate(this);
        b56Var.addView(ii8Var);
        if (z) {
            l0(ii8Var);
            n0(ii8Var, true);
        }
        return ii8Var;
    }

    public final defpackage.x46 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h56.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):x46");
    }

    public final pvb Z(boolean z) {
        ((vk8) this).U1.h0.isFocusable();
        ewa paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        pvb pvbVar = new pvb(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.l1, this.v0);
        float f = paintingSize.a / 9.0f;
        l46 l46Var = new l46(this, (byte) 3);
        pvbVar.y0 = (int) (0.5f * f);
        pvbVar.z0 = (int) (f * 2.0f);
        pvbVar.A0 = l46Var;
        float f2 = x0.x;
        b56 b56Var = this.A0;
        if (f2 == b56Var.getMeasuredWidth() / 2.0f) {
            pvbVar.setStickyX(2);
        }
        if (x0.y == b56Var.getMeasuredHeight() / 2.0f) {
            pvbVar.setStickyY(2);
        }
        pvbVar.setDelegate(this);
        pvbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.q1;
        pvbVar.setTypeface(nf8.e(i).j);
        pvbVar.setType(nf8.e(i).h);
        b56Var.addView(pvbVar, x2f.c(-2.0f, -2));
        iu6 iu6Var = this.i0;
        if (iu6Var != null) {
            pvbVar.j(1.0f / iu6Var.c);
            pvbVar.f(-(iu6Var.k + iu6Var.d));
        }
        if (z) {
            l0(pvbVar);
            pvbVar.q();
            n0(pvbVar, false);
            pvbVar.getFocusedView().requestFocus();
            bm.H3(pvbVar.getFocusedView());
            this.u0 = true;
            int i2 = nf8.e(i).g;
            v38 v38Var = this.V0;
            v38Var.d(i2, true);
            v38Var.setOutlineType(nf8.e(i).h);
        }
        return pvbVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        e74 e74Var = this.t0;
        if ((e74Var instanceof pvb) && !this.u0) {
            pvb pvbVar = (pvb) e74Var;
            if (pvbVar instanceof yd1) {
                yd1 yd1Var = (yd1) pvbVar;
                yd1Var.z();
                if (yd1Var.E0 == null) {
                    return;
                }
            }
            this.u0 = true;
            pvbVar.q();
            View focusedView = pvbVar.getFocusedView();
            focusedView.requestFocus();
            bm.H3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A8));
        hashSet.add(Integer.valueOf(vxb.b5));
        hashSet.add(Integer.valueOf(vxb.d5));
        hashSet.add(Integer.valueOf(vxb.l5));
        hashSet.add(Integer.valueOf(vxb.tf));
        hashSet.add(Integer.valueOf(vxb.wf));
        hashSet.add(Integer.valueOf(vxb.zf));
        hashSet.add(Integer.valueOf(vxb.Df));
        hashSet.add(Integer.valueOf(vxb.yf));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.vi));
        hashSet.add(Integer.valueOf(vxb.oi));
        hashSet.add(Integer.valueOf(vxb.ni));
        hashSet.add(Integer.valueOf(vxb.pi));
        hashSet.add(Integer.valueOf(vxb.qi));
        hashSet.add(Integer.valueOf(vxb.vf));
        hashSet.add(Integer.valueOf(vxb.uf));
        hashSet.add(Integer.valueOf(vxb.U6));
        hashSet.add(Integer.valueOf(vxb.g7));
        hashSet.add(Integer.valueOf(vxb.f7));
        hashSet.add(Integer.valueOf(vxb.h7));
        hashSet.add(Integer.valueOf(vxb.X5));
        hashSet.add(Integer.valueOf(vxb.X6));
    }

    @Override
    public final void b() {
        setTextType((this.v0 + 1) % 4);
    }

    public final int[] b0(e74 e74Var) {
        float[] fArr = this.I1;
        fArr[0] = e74Var.getWidth() / 2.0f;
        fArr[1] = e74Var.getHeight() / 2.0f;
        e74Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + e74Var.getLeft();
        fArr[1] = fArr[1] + e74Var.getTop();
        ViewParent parent = e74Var.getParent();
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
        iArr[1] = (point.y / 2) + ((int) zs8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        e74 e74Var = this.t0;
        if (e74Var instanceof pvb) {
            q0((pvb) e74Var, i);
            nf8 e = nf8.e(this.q1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        if (this.L1) {
            t0(0);
        }
        if (z) {
            m54 m54Var = this.K1;
            if (m54Var != null && m54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.K1.getMeasuredHeight());
                ofFloat.addUpdateListener(new m46(this, (byte) 0));
                this.N1 = true;
                ofFloat.addListener(new y46(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            d0();
        }
    }

    public final void d0() {
        m54 m54Var;
        b46 b46Var;
        if (this.O1 > 0 && (b46Var = ((vk8) this).U1.L1) != null) {
            b46Var.a();
        }
        if (!this.L1 && (m54Var = this.K1) != null && m54Var.getVisibility() != 8) {
            this.K1.setVisibility(8);
        }
        this.O1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b56 b56Var;
        pvb pvbVar;
        String str;
        if (i == ov7.H5 && (b56Var = this.A0) != null) {
            for (int i3 = 0; i3 < b56Var.getChildCount(); i3++) {
                View childAt = b56Var.getChildAt(i3);
                if ((childAt instanceof pvb) && (str = (pvbVar = (pvb) childAt).C0) != null) {
                    pvbVar.setTypeface(str);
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
        iu6 iu6Var;
        b6 b6Var;
        int i = 0;
        b56 b56Var = this.A0;
        if (view == b56Var) {
            float d = this.E1.d(this.x1);
            if (d > 0.0f) {
                int p1 = vxb.p1(d, 1090519039);
                Paint paint = this.F1;
                paint.setShadowLayer(bm.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(b56Var.getX(), b56Var.getY());
                canvas.scale(b56Var.getScaleX(), b56Var.getScaleY(), b56Var.getWidth() / 2.0f, b56Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, b56Var.getWidth(), b56Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, b56Var.getWidth(), b56Var.getHeight(), this.G1);
                canvas.restore();
            }
        }
        if ((view == this.x0 || view == this.y0 || ((view == b56Var && b56Var.getClipChildren()) || (view == (b6Var = this.z0) && b6Var.getClipChildren()))) && (iu6Var = this.i0) != null) {
            canvas.save();
            if (!this.w0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = iu6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * iu6Var.e)) / iu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * iu6Var.f)) / iu6Var.c);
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
                eb4 eb4Var = new eb4(getContext());
                eb4Var.g(1);
                eb4Var.f(1);
                eb4Var.b = false;
                fb4 a = eb4Var.a();
                if (!a.c.k()) {
                    if (o21.a) {
                        zf4.d("face detection is not operational");
                    }
                } else {
                    jp3 jp3Var = new jp3((byte) 4);
                    ae0 ae0Var = (ae0) jp3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    jp3Var.d = bitmap;
                    ae0Var.a = width;
                    ae0Var.b = height;
                    ae0Var.c = getFrameRotation();
                    if (((ByteBuffer) jp3Var.c) == null && ((Bitmap) jp3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(jp3Var);
                        ArrayList arrayList = new ArrayList();
                        ewa paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            db4 db4Var = (db4) h.get(h.keyAt(i));
                            int i2 = this.P0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            ch8 ch8Var = new ch8(db4Var, bitmap, paintingSize, z);
                            if (ch8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(ch8Var);
                            }
                        }
                        this.O0 = arrayList;
                    } catch (Throwable th) {
                        zf4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                zf4.g(e, true);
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
        nf8 nf8Var = this.w1;
        nf8Var.h(intValue, true);
        nf8Var.g();
        setNewColor(num.intValue());
        int d = nf8Var.d();
        c56 c56Var = this.h1;
        c56Var.setSelectedColorIndex(d);
        c56Var.getAdapter().f();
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
        iu6 iu6Var = this.i0;
        if (iu6Var != null) {
            return iu6Var.d + iu6Var.k;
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
        b56 b56Var = this.A0;
        int childCount = b56Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = b56Var.getChildAt(i);
            if (childAt instanceof qdb) {
                TLRPC.Document sticker = ((qdb) childAt).getSticker();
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
            } else if (childAt instanceof pvb) {
                CharSequence text = ((pvb) childAt).getText();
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

    public lj9 getRenderView() {
        return this.x0;
    }

    public float getSelectedEntityBottom() {
        e74 e74Var = this.t0;
        b56 b56Var = this.A0;
        if (e74Var == null) {
            return getY() + b56Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        e74Var.getLocationInWindow(iArr);
        return (b56Var.getScaleY() * this.t0.getHeight()) + iArr[1];
    }

    public exb getThanosEffect() {
        if (!exb.c()) {
            return null;
        }
        if (this.B0 == null) {
            exb exbVar = new exb(getContext(), new l46(this, (byte) 0));
            this.B0 = exbVar;
            addView(exbVar);
        }
        return this.B0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.t0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        a56 a56Var = this.x0;
        float translationX = ((x - a56Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / a56Var.getScaleX();
        float y = ((((motionEvent.getY() - a56Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + bm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / a56Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-a56Var.getRotation());
        double d2 = y;
        float measuredWidth = (a56Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (a56Var.getMeasuredHeight() / 2.0f) + ((float) zs8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        a56Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        qdb qdbVar;
        e74 e74Var = this.t0;
        if (e74Var != null) {
            PointF x0 = x0(e74Var);
            e74 e74Var2 = this.t0;
            boolean z = e74Var2 instanceof qdb;
            b56 b56Var = this.A0;
            if (z) {
                qdb qdbVar2 = new qdb(getContext(), (qdb) this.t0, x0);
                qdbVar2.setDelegate(this);
                b56Var.addView(qdbVar2);
                qdbVar = qdbVar2;
            } else if (e74Var2 instanceof pvb) {
                pvb pvbVar = new pvb(getContext(), (pvb) this.t0, x0);
                pvbVar.setDelegate(this);
                pvbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                b56Var.addView(pvbVar, x2f.c(-2.0f, -2));
                qdbVar = pvbVar;
            } else {
                qdbVar = null;
            }
            l0(qdbVar);
            n0(qdbVar, true);
        }
        o8 o8Var = this.s1;
        if (o8Var != null && o8Var.isShowing()) {
            this.s1.d(true);
        }
    }

    @Override
    public final boolean i(e74 e74Var) {
        return n0(e74Var, true);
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

    public final void l0(e74 e74Var) {
        if (e74Var == null) {
            return;
        }
        this.g0.b(e74Var.getUUID(), new s46(this, e74Var, (byte) 0));
    }

    public final void m0(e74 e74Var) {
        e74 e74Var2 = this.t0;
        if (e74Var == e74Var2 && e74Var2 != null) {
            e74Var2.l(e74Var2.o0, false);
            this.t0 = null;
            if (e74Var instanceof pvb) {
                ValueAnimator valueAnimator = this.K0;
                if (valueAnimator != null && this.I0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.A0.removeView(e74Var);
        if (e74Var != null) {
            UUID uuid = e74Var.getUUID();
            zic zicVar = this.g0;
            zicVar.b.remove(uuid);
            zicVar.c.remove(uuid);
            bm.f3(new vtb(zicVar, (byte) 25));
        }
        r58 r58Var = this.M0;
        pd3 pd3Var = this.N0;
        r58Var.setValueOverride(pd3Var);
        r58Var.setShowPreview(true);
        float f = pd3Var.get();
        cqb cqbVar = this.l1;
        cqbVar.c = f;
        o0(cqbVar, null);
    }

    public final boolean n0(e74 e74Var, boolean z) {
        h56 h56Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = e74Var instanceof pvb;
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
            pvb pvbVar = (pvb) e74Var;
            int gravity = pvbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            v38 v38Var = this.V0;
            v38Var.setAlignment(i);
            v38Var.setTypeface(pvbVar.getTypeface().a);
            v38Var.e(pvbVar.getType(), true);
            this.E0.invalidate();
        }
        e74 e74Var2 = this.t0;
        if (e74Var2 != null) {
            if (e74Var2 == e74Var) {
                boolean z4 = this.u0;
                if (!z4 && (e74Var2 instanceof yd1) && !e74Var.f0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(e74Var2);
                    u0(new s46(this, e74Var2, (byte) 2), this, 51, b0[0], b0[1] - bm.M(32.0f));
                    return true;
                } else {
                    if (e74Var2 instanceof pvb) {
                        bm.H3(((pvb) e74Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            h56Var = this;
            e74Var2.l(e74Var2.o0, false);
            e74 e74Var3 = h56Var.t0;
            if (e74Var3 instanceof pvb) {
                ((pvb) e74Var3).r();
                if (!z3) {
                    h56Var.u0 = false;
                    bm.w1(((pvb) h56Var.t0).getFocusedView());
                    h56Var.c0(false);
                }
            }
            z2 = true;
        } else {
            h56Var = this;
            z2 = false;
        }
        e74 e74Var4 = h56Var.t0;
        h56Var.t0 = e74Var;
        if ((e74Var4 instanceof pvb) && TextUtils.isEmpty(((pvb) e74Var4).getText()) && !(e74Var4 instanceof yd1)) {
            h56Var.m0(e74Var4);
        }
        e74 e74Var5 = h56Var.t0;
        pd3 pd3Var = h56Var.N0;
        cqb cqbVar = h56Var.l1;
        r58 r58Var = h56Var.M0;
        if (e74Var5 != null) {
            b6 b6Var = h56Var.z0;
            e74Var5.o0 = b6Var;
            e74Var5.l(b6Var, true);
            h56Var.A0.bringChildToFront(h56Var.t0);
            e74 e74Var6 = h56Var.t0;
            if (e74Var6 instanceof pvb) {
                pvb pvbVar2 = (pvb) e74Var6;
                pvbVar2.B0 = false;
                pvbVar2.getSwatch().c = cqbVar.c;
                h56Var.o0(pvbVar2.getSwatch(), null);
                h56Var.setTextWeightRange(pvbVar2);
                r58Var.setValueOverride(new u46(pvbVar2, (int) (h56Var.s0.a / 9.0f), (byte) 0));
                r58Var.setShowPreview(false);
                return true;
            }
            r58Var.setValueOverride(pd3Var);
            r58Var.setShowPreview(true);
            cqbVar.c = pd3Var.get();
            h56Var.o0(cqbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = h56Var.K0;
        if (valueAnimator2 != null && h56Var.I0 != 0) {
            valueAnimator2.cancel();
        }
        if (h56Var.m1) {
            h56Var.s0(false);
        }
        h56Var.y0(0);
        r58Var.setValueOverride(pd3Var);
        r58Var.setShowPreview(true);
        cqbVar.c = pd3Var.get();
        h56Var.o0(cqbVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(cqb cqbVar, Integer num) {
        cqb cqbVar2 = this.l1;
        if (cqbVar2 != cqbVar) {
            cqbVar2.a = cqbVar.a;
            cqbVar2.b = cqbVar.b;
            cqbVar2.c = cqbVar.c;
            int i = this.q1;
            nf8.e(i).h(cqbVar.a, true);
            nf8.e(i).j(cqbVar.c);
        }
        int i2 = cqbVar.a;
        a56 a56Var = this.x0;
        a56Var.setColor(i2);
        a56Var.setBrushSize(cqbVar.c);
        int i3 = cqbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new c64(this, num, i3, (byte) 2));
            duration.start();
        } else {
            d56 d56Var = this.D0;
            if (d56Var != null) {
                d56Var.invalidate();
            }
        }
        e74 e74Var = this.t0;
        if ((e74Var instanceof pvb) && !this.z1) {
            ((pvb) e74Var).setSwatch(new cqb(cqbVar.b, cqbVar.c, cqbVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.e().b(this, ov7.H5);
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
        ov7.e().n(this, ov7.H5);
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
            m54 m54Var = this.K1;
            m54Var.layout(0, J, m54Var.getMeasuredWidth(), this.K1.getMeasuredHeight() + J);
        }
        if (!this.w0) {
            i7 = bm.m;
        }
        a56 a56Var = this.x0;
        int ceil = (int) Math.ceil((i5 - a56Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + ms9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - bm.M(48.0f)) - a56Var.getMeasuredHeight()) / 2, i7);
        a56Var.layout(ceil, additionalTop, a56Var.getMeasuredWidth() + ceil, a56Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.y0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = a56Var.getMeasuredWidth();
        b56 b56Var = this.A0;
        int measuredWidth2 = ((measuredWidth - b56Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((a56Var.getMeasuredHeight() - b56Var.getMeasuredHeight()) / 2) + additionalTop;
        b56Var.layout(measuredWidth2, measuredHeight, b56Var.getMeasuredWidth() + measuredWidth2, b56Var.getMeasuredHeight() + measuredHeight);
        exb exbVar = this.B0;
        if (exbVar != null) {
            exbVar.layout(measuredWidth2, measuredHeight, b56Var.getMeasuredWidth() + measuredWidth2, b56Var.getMeasuredHeight() + measuredHeight);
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
        b56 b56Var = this.A0;
        b56Var.setScaleX(f4);
        b56Var.setScaleY(this.r0);
        b56Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
        exb exbVar = this.B0;
        if (exbVar != null) {
            exbVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.s0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.s0.b, 1073741824));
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
        m54 m54Var = this.K1;
        if (m54Var != null) {
            measureChild(m54Var, i, i2);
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
            iu6 iu6Var = this.i0;
            if (iu6Var != null) {
                float f14 = iu6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = iu6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (iu6Var.e * f11)), f5 / ((int) (iu6Var.f * f12)));
                    f7 = f14 * max;
                    float B = c4c.B(iu6Var.a, measuredWidth, f, max);
                    float f15 = iu6Var.c;
                    f8 = (B * f15) + f2;
                    f6 = 1.0f;
                    f9 = (iu6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = iu6Var.d + i2;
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
        r58 r58Var = this.M0;
        if (!z && !(e21Var instanceof a21)) {
            r58Var.b(0.05f, 1.0f);
        } else {
            r58Var.b(0.4f, 1.75f);
        }
        r58Var.setDrawCenter(!(e21Var instanceof d21));
        a56 a56Var = this.x0;
        if (a56Var.getCurrentBrush() instanceof d21) {
            this.L0 = true;
        }
        a56Var.setBrush(e21Var);
        cqb cqbVar = this.l1;
        int i = cqbVar.a;
        cqbVar.a = nf8.e(this.q1).c();
        cqbVar.c = this.N0.get();
        o0(cqbVar, Integer.valueOf(i));
        this.y0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.m1 != z) {
            this.m1 = z;
            jza jzaVar = this.n1;
            if (jzaVar != null) {
                jzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            jza jzaVar2 = new jza(new so4(f));
            this.n1 = jzaVar2;
            kza kzaVar = new kza();
            if (!z) {
                f2 = 0.0f;
            }
            kzaVar.i = f2;
            kzaVar.b(1250.0f);
            kzaVar.a(1.0f);
            jzaVar2.m = kzaVar;
            if (!this.M1 && !this.L1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.D0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.n1.b(new ov3() {
                @Override
                public final void a(jza jzaVar3, float f3, float f4) {
                    int i;
                    h56 h56Var = h56.this;
                    d56 d56Var = h56Var.D0;
                    float f5 = f3 / 1000.0f;
                    h56Var.o1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(h56Var.o1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(h56Var.o1, 0.25f) / 0.25f));
                    c56 c56Var = h56Var.h1;
                    float f7 = h56Var.o1;
                    boolean z3 = z;
                    c56Var.I1(z3, f7);
                    h56Var.c0.setProgress(h56Var.o1);
                    h56Var.b0.setProgress(h56Var.o1);
                    h56Var.G0.setTranslationY(bm.M(32.0f) * h56Var.o1);
                    if (zArr[0]) {
                        float f8 = h56Var.o1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = bm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        d56Var.setTranslationY(translationY - (M * i));
                    }
                    d56Var.invalidate();
                    if (viewGroup == h56Var.V0) {
                        h56Var.E0.invalidate();
                    }
                }
            });
            this.n1.a(new p46(this, z, (byte) 1));
            this.n1.h();
            if (z) {
                c56 c56Var = this.h1;
                c56Var.setVisibility(0);
                c56Var.setSelectedColorIndex(nf8.e(this.q1).d());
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
        b46 b46Var;
        if (!this.M1 && !this.L1) {
            Z(true);
            return;
        }
        boolean z = this.L1;
        if (z && (b46Var = ((vk8) this).U1.L1) != null) {
            b46Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            e74 e74Var = this.t0;
            if (e74Var instanceof pvb) {
                bm.H3(((pvb) e74Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        v38 v38Var = this.V0;
        if (i == 1) {
            m54 m54Var = this.K1;
            if (m54Var != null && m54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            m54 m54Var2 = this.K1;
            if (m54Var2 != null && m54Var2.d1 != wkc.t0) {
                removeView(m54Var2);
                m54Var2 = null;
                this.K1 = null;
            }
            if (m54Var2 == null) {
                m54 m54Var3 = new m54(null, true, false, false, getContext(), false, null, null, true, this.r1, false, false);
                this.K1 = m54Var3;
                m54Var3.V0 = true;
                m54Var3.setVisibility(8);
                if (bm.R1()) {
                    this.K1.setForseMultiwindowLayout(true);
                }
                this.K1.setDelegate(new z46(this));
                addView(this.K1);
            }
            this.K1.setVisibility(0);
            this.L1 = true;
            m54 m54Var4 = this.K1;
            if (this.P1 <= 0) {
                if (bm.R1()) {
                    this.P1 = bm.M(150.0f);
                } else {
                    this.P1 = ij7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.Q1;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.Q1 = i2;
                } else {
                    i2 = ij7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.Q1 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.P1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m54Var4.getLayoutParams();
            layoutParams.height = i2;
            m54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1()) {
                e74 e74Var = this.t0;
                if (e74Var instanceof pvb) {
                    bm.w1(((pvb) e74Var).getEditText());
                }
            }
            this.O1 = i2;
            requestLayout();
            b46 b46Var = ((vk8) this).U1.L1;
            if (b46Var != null) {
                b46Var.a();
            }
            p02 emojiButton = v38Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(n02.d, true);
            }
            getHeight();
            if (!z && !this.M1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O1, 0.0f);
                ofFloat.addUpdateListener(new m46(this, (byte) 1));
                ofFloat.addListener(new y46(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        p02 emojiButton2 = v38Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(n02.e, true);
        }
        m54 m54Var5 = this.K1;
        if (m54Var5 != null) {
            this.L1 = false;
            if (bm.D || bm.E) {
                m54Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.O1 = 0;
        }
        b46 b46Var2 = ((vk8) this).U1.L1;
        if (b46Var2 != null) {
            b46Var2.a();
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
        fArr[1] = (point.y / 2.0f) + ((float) zs8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, h56 h56Var, int i, int i2, int i3) {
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
            this.t1.setDispatchKeyEventListener(new o46(this));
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
        this.s1.showAtLocation(h56Var, i, i2 - (this.t1.getMeasuredWidth() / 2), i3 - this.t1.getMeasuredHeight());
        o8.i(this.t1);
    }

    @Override
    public final void updateColors() {
        this.p1.setColor(-15132391);
    }

    @Override
    public final int[] v(e74 e74Var) {
        return b0(e74Var);
    }

    public final void v0(boolean z) {
        float f;
        if (this.f1 != z) {
            this.f1 = z;
            jza jzaVar = this.g1;
            if (jzaVar != null) {
                jzaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            jza jzaVar2 = new jza(new so4(f));
            this.g1 = jzaVar2;
            kza kzaVar = new kza();
            if (!z) {
                f2 = 0.0f;
            }
            kzaVar.i = f2;
            kzaVar.b(1250.0f);
            kzaVar.a(1.0f);
            jzaVar2.m = kzaVar;
            if (z) {
                h48 h48Var = this.W0;
                h48Var.setAlpha(0.0f);
                h48Var.setVisibility(0);
            }
            this.g1.b(new p20(this, (byte) 5));
            this.g1.a(new p46(this, z, (byte) 0));
            this.g1.h();
        }
    }

    @Override
    public final nf8 w() {
        return nf8.e(this.q1);
    }

    public final void w0() {
        td1 td1Var = this.A1;
        if (td1Var != null) {
            td1Var.b.c();
            ud1 ud1Var = td1Var.c;
            if (ud1Var != null) {
                ud1Var.e();
                td1Var.c = null;
            }
        }
        this.x0.h();
        this.A0.setVisibility(8);
        this.z0.setVisibility(8);
        this.h0.postRunnable(new cp3((byte) 19));
    }

    public final PointF x0(e74 e74Var) {
        float f = 200.0f;
        iu6 iu6Var = this.i0;
        if (iu6Var != null) {
            f = 200.0f / iu6Var.c;
        }
        if (e74Var != null) {
            PointF position = e74Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (iu6Var != null) {
            f2 = 100.0f / iu6Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                b56 b56Var = this.A0;
                if (i >= b56Var.getChildCount()) {
                    break;
                }
                View childAt = b56Var.getChildAt(i);
                if (childAt instanceof e74) {
                    PointF position2 = ((e74) childAt).getPosition();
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
            cqb cqbVar = this.l1;
            cqbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.z1 = z2;
            o0(cqbVar, null);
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
        u0(new l46(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            b56 b56Var = this.A0;
            if (i < b56Var.getChildCount()) {
                View childAt = b56Var.getChildAt(i);
                if (childAt != this.t0) {
                    if (childAt instanceof e74) {
                        e74 e74Var = (e74) childAt;
                        if (!e74Var.n0 && e74Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((e74) childAt).m();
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
