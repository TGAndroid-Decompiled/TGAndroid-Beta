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
public abstract class rb6 extends c6b implements cc8, bb4, yb8, a6b, a38 {
    public final kb6 A0;
    public final rn8 A1;
    public final wb B0;
    public boolean B1;
    public final b6 C0;
    public float C1;
    public final lb6 D0;
    public boolean D1;
    public xqd E0;
    public final ef1 E1;
    public final mb6 F0;
    public fb6 F1;
    public final nb6 G0;
    public final kc5 G1;
    public final mb6 H0;
    public boolean H1;
    public final FrameLayout I0;
    public final go I1;
    public h7 J0;
    public final Paint J1;
    public int K0;
    public final Paint K1;
    public int L0;
    public eo0 L1;
    public float M0;
    public final float[] M1;
    public ValueAnimator N0;
    public final int[] N1;
    public boolean O0;
    public j94 O1;
    public final vd8 P0;
    public boolean P1;
    public final hk3 Q0;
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
    public final dc8 X0;
    public final ac8 Y0;
    public final lc8 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final qb8 e0;
    public final TextView e1;
    public final vb8 f0;
    public final TextView f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public final Paint h1;
    public final Bitmap i0;
    public float i1;
    public final lde j0;
    public boolean j1;
    public final kv3 k0;
    public z8b k1;
    public final l17 l0;
    public final db6 l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final Paint o1;
    public float p0;
    public final l0c p1;
    public float q0;
    public boolean q1;
    public float r0;
    public z8b r1;
    public float s0;
    public float s1;
    public boolean t0;
    public final Paint t1;
    public float u0;
    public final int u1;
    public v5b v0;
    public final ra6 v1;
    public db4 w0;
    public o8 w1;
    public boolean x0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout x1;
    public int y0;
    public Rect y1;
    public final boolean z0;
    public Runnable z1;

    public rb6(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, l17 l17Var, qq8 qq8Var, final krd krdVar) {
        super(context, activity);
        byte b;
        ef1 ef1Var;
        boolean z;
        int i3;
        int i4;
        m24[] m24VarArr;
        jf1 jf1Var;
        boolean z2 = false;
        this.K0 = 0;
        this.L0 = -1;
        final bt8 bt8Var = (bt8) this;
        this.Q0 = new hk3(bt8Var, (byte) 18);
        this.g1 = new Paint(1);
        this.h1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        this.o1 = new Paint(1);
        l0c l0cVar = new l0c(1.0f, 0.016773745f, -1);
        this.p1 = l0cVar;
        this.t1 = new Paint(1);
        kc5 kc5Var = new kc5(bt8Var, (byte) 5);
        this.G1 = kc5Var;
        this.H1 = false;
        this.I1 = new go(350L, (View) this, d93.h);
        this.J1 = new Paint(1);
        Paint paint = new Paint(1);
        this.K1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.M1 = new float[2];
        this.N1 = new int[2];
        new u04(bt8Var, (byte) 20);
        setDelegate(this);
        this.u1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.U(i)) {
            b = 2;
            ef1Var = new ef1(captionsVideoFile, kc5Var);
        } else {
            b = 2;
            ef1Var = null;
        }
        this.E1 = ef1Var;
        if (ef1Var != null) {
            ef1Var.d = new m46(bt8Var, (byte) 4);
        }
        this.v1 = new krd() {
            @Override
            public final boolean a() {
                return ord.I.o();
            }

            @Override
            public final ColorFilter b() {
                return ord.p3;
            }

            @Override
            public final Paint c(String str) {
                return ord.W0(str);
            }

            @Override
            public final era d() {
                return ord.X;
            }

            @Override
            public final boolean e() {
                return pxa.B0;
            }

            @Override
            public final int f(int i5) {
                return h(i5);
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
            public final int h(int i5) {
                if (i5 == ord.A8) {
                    return -14145495;
                }
                if (i5 != ord.y8) {
                    if (i5 == ord.b5) {
                        return -14737633;
                    }
                    if (i5 == ord.d5) {
                        return -592138;
                    }
                    if (i5 == ord.l5) {
                        return -8553091;
                    }
                    if (i5 != ord.tf) {
                        if (i5 == ord.wf) {
                            return -1610612736;
                        }
                        if (i5 == ord.zf || i5 == ord.Df || i5 == ord.yf) {
                            return -9539985;
                        }
                        if (i5 != ord.A6) {
                            int i6 = ord.vi;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == ord.c6) {
                                return 536870911;
                            }
                            if (i5 != ord.oi && i5 != ord.ni && i5 != ord.pi) {
                                if (i5 == ord.qi) {
                                    return 352321535;
                                }
                                if (i5 != ord.vf && i5 != i6) {
                                    if (i5 == ord.uf) {
                                        return 780633991;
                                    }
                                    if (i5 == ord.U6) {
                                        return -15921907;
                                    }
                                    if (i5 == ord.g7) {
                                        return -12500671;
                                    }
                                    if (i5 == ord.f7) {
                                        return -13133079;
                                    }
                                    if (i5 == ord.h7) {
                                        return -1;
                                    }
                                    if (i5 == ord.X5) {
                                        return -15198183;
                                    }
                                    if (i5 == ord.X6) {
                                        return -16777216;
                                    }
                                    krd krdVar2 = krd.this;
                                    if (krdVar2 != null) {
                                        return krdVar2.h(i5);
                                    }
                                    return ord.v0(null, i5, false);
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
            public final int j(int i5) {
                return h(i5);
            }

            @Override
            public final void i(int i5, int i6) {
            }
        };
        this.l0 = l17Var;
        this.z0 = context instanceof BubbleActivity;
        rn8 e = rn8.e(i);
        this.A1 = e;
        e.i(0, true);
        l0cVar.a = e.c();
        l0cVar.c = e.i;
        kv3 kv3Var = new kv3("Paint", true);
        this.k0 = kv3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        lde ldeVar = new lde();
        this.j0 = ldeVar;
        ldeVar.a = new t55(bt8Var, (byte) 20);
        kb6 kb6Var = new kb6(bt8Var, context, new ce8(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = kb6Var;
        kb6Var.setDelegate(new ti4(bt8Var, qq8Var, false, (byte) 9));
        kb6Var.setUndoStore(ldeVar);
        kb6Var.setQueue(kv3Var);
        kb6Var.setVisibility(4);
        addView(kb6Var, tzg.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, bt8Var);
        this.B0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, tzg.e(-1, -1, 51));
        lb6 lb6Var = new lb6(bt8Var, context, new bl3(bt8Var, (byte) 15));
        this.D0 = lb6Var;
        addView(lb6Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i5 = 0;
            jf1 jf1Var2 = null;
            while (i5 < size) {
                qje qjeVar = (qje) arrayList.get(i5);
                byte b2 = qjeVar.a;
                if (b2 == 0) {
                    ?? Y = Y(qjeVar.C, qjeVar.B, z2);
                    if ((qjeVar.b & 2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = qjeVar.q;
                    layoutParams.height = qjeVar.r;
                    i4 = size;
                    i3 = i5;
                    jf1Var = Y;
                } else if (b2 == 11) {
                    if (jf1Var2 != null) {
                        i3 = i5;
                        jf1Var2.u(qjeVar.V, qjeVar.W, qjeVar.j, qjeVar.X);
                        i4 = size;
                        i5 = i3 + 1;
                        size = i4;
                        z2 = false;
                        b = 2;
                    } else {
                        i3 = i5;
                        jf1 W = W();
                        W.setType(qjeVar.b);
                        W.setTypeface(qjeVar.n);
                        W.setBaseFontSize(qjeVar.m);
                        r0(W, qjeVar.p);
                        l0c swatch = W.getSwatch();
                        swatch.a = qjeVar.l;
                        W.setSwatch(swatch);
                        W.u(qjeVar.V, qjeVar.W, qjeVar.j, qjeVar.X);
                        i4 = size;
                        jf1Var2 = W;
                        jf1Var = W;
                    }
                } else {
                    i3 = i5;
                    if (b2 == 1) {
                        ?? Z = Z(z2);
                        Z.setType(qjeVar.b);
                        Z.setTypeface(qjeVar.n);
                        Z.setBaseFontSize(qjeVar.m);
                        SpannableString spannableString = new SpannableString(qjeVar.j);
                        ArrayList arrayList2 = qjeVar.k;
                        int size2 = arrayList2.size();
                        ArrayList arrayList3 = arrayList2;
                        for (int i6 = z2; i6 < size2; i6++) {
                            pje pjeVar = (pje) arrayList3.get(i6);
                            ArrayList arrayList4 = arrayList3;
                            ao aoVar = new ao(pjeVar.document_id, Z.getFontMetricsInt());
                            int i7 = pjeVar.offset;
                            spannableString.setSpan(aoVar, i7, pjeVar.length + i7, 33);
                            size = size;
                            arrayList3 = arrayList4;
                        }
                        i4 = size;
                        CharSequence m = p24.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (m24VarArr = (m24[]) ((Spanned) m).getSpans(0, m.length(), m24.class)) != null) {
                            for (m24 m24Var : m24VarArr) {
                                m24Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        r0(Z, qjeVar.p);
                        l0c swatch2 = Z.getSwatch();
                        swatch2.a = qjeVar.l;
                        Z.setSwatch(swatch2);
                        jf1Var = Z;
                    } else {
                        i4 = size;
                        byte b3 = b;
                        if (b2 == b3) {
                            ?? X = X(qjeVar.j, false);
                            X.G0 = false;
                            if ((qjeVar.b & b3) != 0) {
                                X.r(false);
                            }
                            if ((qjeVar.b & 16) != 0) {
                                X.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                            layoutParams2.width = qjeVar.q;
                            layoutParams2.height = qjeVar.r;
                            jf1Var = X;
                        } else {
                            i5 = i3 + 1;
                            size = i4;
                            z2 = false;
                            b = 2;
                        }
                    }
                }
                jf1Var.setX((qjeVar.c * this.v0.a) - (((1.0f - qjeVar.v) * qjeVar.q) / 2.0f));
                jf1Var.setY((qjeVar.d * this.v0.b) - (((1.0f - qjeVar.v) * qjeVar.r) / 2.0f));
                jf1Var.setPosition(new PointF((qjeVar.q / 2.0f) + jf1Var.getX(), (qjeVar.r / 2.0f) + jf1Var.getY()));
                jf1Var.setScale(qjeVar.v);
                jf1Var.setRotation((float) (((-qjeVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i3 + 1;
                size = i4;
                z2 = false;
                b = 2;
            }
        }
        this.D0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 19);
        this.C0 = b6Var;
        addView(b6Var);
        ?? mb6Var = new mb6(bt8Var, context, (byte) 0);
        this.F0 = mb6Var;
        mb6Var.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        mb6Var.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(mb6Var, tzg.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        imageView.setBackground(ord.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                bt8 bt8Var2 = bt8Var;
                switch (b4) {
                    case 0:
                        kb6 kb6Var2 = bt8Var2.A0;
                        if (kb6Var2 != null && (kb6Var2.getCurrentBrush() instanceof o31)) {
                            kb6Var2.b();
                            bt8Var2.X0.setSelectedIndex(1);
                            bt8Var2.s((p31) p31.a.get(0));
                            return;
                        }
                        bt8Var2.j0.c();
                        return;
                    case 1:
                        kb6 kb6Var3 = bt8Var2.A0;
                        lde ldeVar2 = bt8Var2.j0;
                        if (ldeVar2.a()) {
                            if (kb6Var3 != null && (kb6Var3.getCurrentBrush() instanceof o31)) {
                                kb6Var3.b();
                                bt8Var2.X0.setSelectedIndex(1);
                                bt8Var2.s((p31) p31.a.get(0));
                            }
                            kb6Var3.a();
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            bt8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        db4 db4Var = bt8Var2.w0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (bt8Var2.P1) {
                            bt8Var2.d0(false);
                        }
                        bt8Var2.n0(bt8Var2.w0);
                        bt8Var2.o0(null, true);
                        return;
                    default:
                        bt8Var2.o0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        mb6Var.addView(imageView, tzg.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ord.d0(822083583, 7, -1));
        linearLayout.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.c1 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, tzg.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, tzg.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new o30((byte) 8));
        mb6Var.addView(linearLayout, tzg.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.d1 = textView2;
        textView2.setBackground(ord.d0(822083583, 7, -1));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setText(qo6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                bt8 bt8Var2 = bt8Var;
                switch (b4) {
                    case 0:
                        kb6 kb6Var2 = bt8Var2.A0;
                        if (kb6Var2 != null && (kb6Var2.getCurrentBrush() instanceof o31)) {
                            kb6Var2.b();
                            bt8Var2.X0.setSelectedIndex(1);
                            bt8Var2.s((p31) p31.a.get(0));
                            return;
                        }
                        bt8Var2.j0.c();
                        return;
                    case 1:
                        kb6 kb6Var3 = bt8Var2.A0;
                        lde ldeVar2 = bt8Var2.j0;
                        if (ldeVar2.a()) {
                            if (kb6Var3 != null && (kb6Var3.getCurrentBrush() instanceof o31)) {
                                kb6Var3.b();
                                bt8Var2.X0.setSelectedIndex(1);
                                bt8Var2.s((p31) p31.a.get(0));
                            }
                            kb6Var3.a();
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            bt8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        db4 db4Var = bt8Var2.w0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (bt8Var2.P1) {
                            bt8Var2.d0(false);
                        }
                        bt8Var2.n0(bt8Var2.w0);
                        bt8Var2.o0(null, true);
                        return;
                    default:
                        bt8Var2.o0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        mb6Var.addView(textView2, tzg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e1 = textView3;
        textView3.setBackground(ord.d0(822083583, 7, -1));
        textView3.setText(qo6.M0(2131752024, null));
        textView3.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                bt8 bt8Var2 = bt8Var;
                switch (b4) {
                    case 0:
                        kb6 kb6Var2 = bt8Var2.A0;
                        if (kb6Var2 != null && (kb6Var2.getCurrentBrush() instanceof o31)) {
                            kb6Var2.b();
                            bt8Var2.X0.setSelectedIndex(1);
                            bt8Var2.s((p31) p31.a.get(0));
                            return;
                        }
                        bt8Var2.j0.c();
                        return;
                    case 1:
                        kb6 kb6Var3 = bt8Var2.A0;
                        lde ldeVar2 = bt8Var2.j0;
                        if (ldeVar2.a()) {
                            if (kb6Var3 != null && (kb6Var3.getCurrentBrush() instanceof o31)) {
                                kb6Var3.b();
                                bt8Var2.X0.setSelectedIndex(1);
                                bt8Var2.s((p31) p31.a.get(0));
                            }
                            kb6Var3.a();
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            bt8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        db4 db4Var = bt8Var2.w0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (bt8Var2.P1) {
                            bt8Var2.d0(false);
                        }
                        bt8Var2.n0(bt8Var2.w0);
                        bt8Var2.o0(null, true);
                        return;
                    default:
                        bt8Var2.o0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        mb6Var.addView(textView3, tzg.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.f1 = textView4;
        textView4.setBackground(ord.d0(822083583, 7, -1));
        textView4.setText(qo6.M0(2131751277, null));
        textView4.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(an.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b4 = r2;
                bt8 bt8Var2 = bt8Var;
                switch (b4) {
                    case 0:
                        kb6 kb6Var2 = bt8Var2.A0;
                        if (kb6Var2 != null && (kb6Var2.getCurrentBrush() instanceof o31)) {
                            kb6Var2.b();
                            bt8Var2.X0.setSelectedIndex(1);
                            bt8Var2.s((p31) p31.a.get(0));
                            return;
                        }
                        bt8Var2.j0.c();
                        return;
                    case 1:
                        kb6 kb6Var3 = bt8Var2.A0;
                        lde ldeVar2 = bt8Var2.j0;
                        if (ldeVar2.a()) {
                            if (kb6Var3 != null && (kb6Var3.getCurrentBrush() instanceof o31)) {
                                kb6Var3.b();
                                bt8Var2.X0.setSelectedIndex(1);
                                bt8Var2.s((p31) p31.a.get(0));
                            }
                            kb6Var3.a();
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            bt8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        db4 db4Var = bt8Var2.w0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (bt8Var2.P1) {
                            bt8Var2.d0(false);
                        }
                        bt8Var2.n0(bt8Var2.w0);
                        bt8Var2.o0(null, true);
                        return;
                    default:
                        bt8Var2.o0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        mb6Var.addView(textView4, tzg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        nb6 nb6Var = new nb6(bt8Var, context);
        this.G0 = nb6Var;
        nb6Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), 0);
        nb6Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(nb6Var, tzg.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        dc8 dc8Var = new dc8(context, z);
        this.X0 = dc8Var;
        dc8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        dc8Var.setDelegate(this);
        dc8Var.setSelectedIndex(1);
        nb6Var.addView(dc8Var, tzg.c(48.0f, -1));
        ac8 ac8Var = new ac8(context);
        this.Y0 = ac8Var;
        ac8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        ac8Var.setVisibility(8);
        ac8Var.setDelegate(this);
        ac8Var.setAlignment(rn8.e(i).g);
        nb6Var.addView(ac8Var, tzg.c(48.0f, -1));
        mb6 mb6Var2 = new mb6(bt8Var, context, (byte) 1);
        this.H0 = mb6Var2;
        addView(mb6Var2, tzg.c(-1.0f, -1));
        lc8 lc8Var = new lc8(context);
        this.Z0 = lc8Var;
        lc8Var.setVisibility(8);
        lc8Var.setOnItemClickListener(new uo4(bt8Var, (byte) 9));
        ac8Var.setTypefaceListView(lc8Var);
        mb6Var2.addView(lc8Var, tzg.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.g1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.g1.setColor(1728053247);
        this.g1.setStrokeWidth(Math.max(2, an.M(1.0f)));
        this.h1.setColor(ord.u0(ord.A8, this.v1));
        db6 db6Var = new db6(bt8Var, context);
        this.l1 = db6Var;
        db6Var.setVisibility(8);
        db6Var.setColorPalette(rn8.e(i));
        db6Var.setColorListener(new ta6(bt8Var, (byte) 0));
        nb6Var.addView(db6Var, tzg.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        qb8 qb8Var = new qb8(context);
        this.e0 = qb8Var;
        qb8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        qb8Var.setBackground(ord.d0(1090519039, 1, -1));
        nb6Var.addView(qb8Var, tzg.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        vb8 vb8Var = new vb8(context);
        this.f0 = vb8Var;
        vb8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        vb8Var.setBackground(ord.d0(1090519039, 1, -1));
        vb8Var.setOnClickListener(new l75(bt8Var, context, bitmap2, (byte) 5));
        nb6Var.addView(vb8Var, tzg.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        vd8 vd8Var = new vd8(context);
        this.P0 = vd8Var;
        vd8Var.setColorSwatch(this.p1);
        vd8Var.setRenderView(this.A0);
        vd8Var.setValueOverride(this.Q0);
        this.p1.c = this.Q0.get();
        vd8Var.setOnUpdate(new f53(bt8Var, i, (byte) 18));
        addView(vd8Var, tzg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I0 = frameLayout;
        addView(frameLayout, tzg.c(-1.0f, -1));
        this.o1.setStyle(style);
        this.o1.setStrokeWidth(an.M(2.0f));
        p0(this.p1, null);
        s((p31) p31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = an.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), an.M(100.0f), (int) (point.y * 0.65d))));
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

    private v5b getPaintingSize() {
        int i;
        v5b v5bVar = this.v0;
        if (v5bVar != null) {
            return v5bVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = pxa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        v5b v5bVar2 = new v5b(width, height);
        float f = i;
        v5bVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        v5bVar2.b = floor;
        if (floor > f) {
            v5bVar2.b = f;
            v5bVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = v5bVar2;
        return v5bVar2;
    }

    public static void r0(hpd hpdVar, int i) {
        int i2;
        hpdVar.setAlign(i);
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
        hpdVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = qo6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        hpdVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        l0c l0cVar = this.p1;
        int i2 = l0cVar.a;
        l0cVar.a = i;
        p0(l0cVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new cp(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        db4 db4Var = this.w0;
        if (db4Var instanceof hpd) {
            ((hpd) db4Var).setType(i);
        }
        rn8 e = rn8.e(this.u1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    public void setTextWeightRange(db4 db4Var) {
        boolean z = db4Var instanceof jf1;
        vd8 vd8Var = this.P0;
        if (z) {
            vd8Var.b(0.3f, 1.1f);
        } else {
            vd8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.J0 = h7Var;
        h7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, tzg.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(qo6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = ord.c6;
        ra6 ra6Var = this.v1;
        qsd.R(textView2, ord.d0(ord.u0(i, ra6Var), 7, -1), null, qsd.M(i), ra6Var);
        this.U0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(an.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new qa6(this, (byte) 0));
        this.J0.addView(this.U0, tzg.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(qo6.M0(2131746841, null).toUpperCase());
        qsd.R(this.V0, ord.d0(ord.u0(i, ra6Var), 7, -1), null, qsd.M(i), ra6Var);
        this.V0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.V0.setOnClickListener(new qa6(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(an.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, tzg.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(qo6.M0(2131746840, null).toUpperCase());
        qsd.R(this.W0, ord.d0(ord.u0(i, ra6Var), 7, -1), null, qsd.M(i), ra6Var);
        this.W0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(an.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new qa6(this, (byte) 4));
        this.J0.addView(this.W0, tzg.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(db4 db4Var) {
        int[] b0 = b0(db4Var);
        v0(new bb6(this, db4Var, (byte) 2), this, 51, b0[0], b0[1] - an.M(32.0f));
    }

    public final void A0() {
        int i = 0;
        while (true) {
            lb6 lb6Var = this.D0;
            if (i < lb6Var.getChildCount()) {
                View childAt = lb6Var.getChildAt(i);
                if (childAt != this.w0) {
                    if (childAt instanceof db4) {
                        db4 db4Var = (db4) childAt;
                        if (!db4Var.q0 && db4Var.o0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((db4) childAt).m();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void D() {
        w0(true);
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > an.M(50.0f) && this.Q1 && !an.E && !an.S1()) {
            if (z) {
                this.U1 = i;
                kq7.f1().edit().putInt("kbd_height_land3", this.U1).commit();
            } else {
                this.T1 = i;
                kq7.f1().edit().putInt("kbd_height", this.T1).commit();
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
            int i4 = an.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.O1.setLayoutParams(layoutParams);
                this.S1 = layoutParams.height;
                requestLayout();
                ka6 ka6Var = ((bt8) this).Y1.O1;
                if (ka6Var != null) {
                    ka6Var.a();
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
        db4 db4Var = this.w0;
        if (db4Var instanceof hpd) {
            if (((hpd) db4Var).getEditText().isFocused() && i > 0) {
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
            u0(0);
        }
        if (this.S1 != 0 && !(z3 = this.Q1) && z3 != z4 && !this.P1) {
            this.S1 = 0;
            requestLayout();
            ka6 ka6Var2 = ((bt8) this).Y1.O1;
            if (ka6Var2 != null) {
                ka6Var2.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new bb6(this, (db4) view, (byte) 1)).start();
    }

    public final PointF V() {
        l17 l17Var;
        v5b paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(l17Var.k + l17Var.d));
            float cos = (float) ((Math.cos(radians) * l17Var.a) - (Math.sin(radians) * l17Var.b));
            float d = (float) g19.d(radians, l17Var.b, Math.sin(radians) * l17Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final jf1 W() {
        ((bt8) this).Y1.k0.isFocusable();
        v5b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        jf1 jf1Var = new jf1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new l0c(1.0f, this.p1.c, -1));
        float f = paintingSize.a / 9.0f;
        ua6 ua6Var = new ua6(this, (byte) 2);
        jf1Var.B0 = (int) (0.5f * f);
        jf1Var.C0 = (int) (f * 2.0f);
        jf1Var.D0 = ua6Var;
        jf1Var.E0 = true;
        jf1Var.setStickyX(2);
        jf1Var.setDelegate(this);
        jf1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        jf1Var.setTypeface(rn8.e(this.u1).j);
        jf1Var.setType(3);
        ef1 ef1Var = this.E1;
        if (ef1Var != null) {
            ef1Var.b(jf1Var);
        } else {
            final kc5 kc5Var = this.G1;
            Objects.requireNonNull(kc5Var);
            jf1Var.setPositionProvider(new t55(kc5Var, (byte) 22));
            jf1Var.setOnEditing(new qhe() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            kc5Var.r(((Boolean) obj).booleanValue());
                            return;
                        default:
                            kc5Var.J0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            jf1Var.setOnSeek(new qhe() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            kc5Var.r(((Boolean) obj).booleanValue());
                            return;
                        default:
                            kc5Var.J0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.D0.addView(jf1Var, tzg.c(-2.0f, -2));
        r0(jf1Var, 1);
        l17 l17Var = this.l0;
        if (l17Var != null) {
            jf1Var.j(1.0f / l17Var.c);
            jf1Var.f(-(l17Var.k + l17Var.d));
        }
        return jf1Var;
    }

    public final nq8 X(String str, boolean z) {
        float f;
        v5b v5bVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            mk4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        lb6 lb6Var = this.D0;
        if (i > 0) {
            float floor = (float) Math.floor(lb6Var.getMeasuredWidth() * 0.5d);
            v5bVar = new v5b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(lb6Var.getMeasuredHeight() * 0.5d);
            v5bVar = new v5b(f * floor2, floor2);
        }
        v5b v5bVar2 = v5bVar;
        Pair P0 = an.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = v5bVar2.a;
            v5bVar2.a = v5bVar2.b;
            v5bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        nq8 nq8Var = new nq8(context, V, v5bVar2, str, intValue);
        nq8Var.setDelegate(this);
        lb6Var.addView(nq8Var);
        if (z) {
            m0(nq8Var);
            o0(nq8Var, true);
        }
        return nq8Var;
    }

    public final defpackage.hb6 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb6.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):hb6");
    }

    public final hpd Z(boolean z) {
        ((bt8) this).Y1.k0.isFocusable();
        v5b paintingSize = getPaintingSize();
        PointF y0 = y0(null);
        hpd hpdVar = new hpd(getContext(), y0, (int) (paintingSize.a / 9.0f), "", this.p1, this.y0);
        float f = paintingSize.a / 9.0f;
        ua6 ua6Var = new ua6(this, (byte) 3);
        hpdVar.B0 = (int) (0.5f * f);
        hpdVar.C0 = (int) (f * 2.0f);
        hpdVar.D0 = ua6Var;
        float f2 = y0.x;
        lb6 lb6Var = this.D0;
        if (f2 == lb6Var.getMeasuredWidth() / 2.0f) {
            hpdVar.setStickyX(2);
        }
        if (y0.y == lb6Var.getMeasuredHeight() / 2.0f) {
            hpdVar.setStickyY(2);
        }
        hpdVar.setDelegate(this);
        hpdVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.u1;
        hpdVar.setTypeface(rn8.e(i).j);
        hpdVar.setType(rn8.e(i).h);
        lb6Var.addView(hpdVar, tzg.c(-2.0f, -2));
        l17 l17Var = this.l0;
        if (l17Var != null) {
            hpdVar.j(1.0f / l17Var.c);
            hpdVar.f(-(l17Var.k + l17Var.d));
        }
        if (z) {
            m0(hpdVar);
            hpdVar.q();
            o0(hpdVar, false);
            hpdVar.getFocusedView().requestFocus();
            an.J3(hpdVar.getFocusedView());
            this.x0 = true;
            int i2 = rn8.e(i).g;
            ac8 ac8Var = this.Y0;
            ac8Var.d(i2, true);
            ac8Var.setOutlineType(rn8.e(i).h);
        }
        return hpdVar;
    }

    @Override
    public final void a() {
        t0(true);
    }

    public final void a0() {
        db4 db4Var = this.w0;
        if ((db4Var instanceof hpd) && !this.x0) {
            hpd hpdVar = (hpd) db4Var;
            if (hpdVar instanceof jf1) {
                jf1 jf1Var = (jf1) hpdVar;
                jf1Var.z();
                if (jf1Var.H0 == null) {
                    return;
                }
            }
            this.x0 = true;
            hpdVar.q();
            View focusedView = hpdVar.getFocusedView();
            focusedView.requestFocus();
            an.J3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A8));
        hashSet.add(Integer.valueOf(ord.b5));
        hashSet.add(Integer.valueOf(ord.d5));
        hashSet.add(Integer.valueOf(ord.l5));
        hashSet.add(Integer.valueOf(ord.tf));
        hashSet.add(Integer.valueOf(ord.wf));
        hashSet.add(Integer.valueOf(ord.zf));
        hashSet.add(Integer.valueOf(ord.Df));
        hashSet.add(Integer.valueOf(ord.yf));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.vi));
        hashSet.add(Integer.valueOf(ord.oi));
        hashSet.add(Integer.valueOf(ord.ni));
        hashSet.add(Integer.valueOf(ord.pi));
        hashSet.add(Integer.valueOf(ord.qi));
        hashSet.add(Integer.valueOf(ord.vf));
        hashSet.add(Integer.valueOf(ord.uf));
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.g7));
        hashSet.add(Integer.valueOf(ord.f7));
        hashSet.add(Integer.valueOf(ord.h7));
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.X6));
    }

    @Override
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(db4 db4Var) {
        float[] fArr = this.M1;
        fArr[0] = db4Var.getWidth() / 2.0f;
        fArr[1] = db4Var.getHeight() / 2.0f;
        db4Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + db4Var.getLeft();
        fArr[1] = fArr[1] + db4Var.getTop();
        ViewParent parent = db4Var.getParent();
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
        Point point = an.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) g19.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        db4 db4Var = this.w0;
        if (db4Var instanceof hpd) {
            r0((hpd) db4Var, i);
            rn8 e = rn8.e(this.u1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final int c0(boolean z) {
        return this.S1;
    }

    public final void d0(boolean z) {
        if (this.P1) {
            u0(0);
        }
        if (z) {
            j94 j94Var = this.O1;
            if (j94Var != null && j94Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.O1.getMeasuredHeight());
                ofFloat.addUpdateListener(new va6(this, (byte) 0));
                this.R1 = true;
                ofFloat.addListener(new ib6(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            e0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lb6 lb6Var;
        hpd hpdVar;
        String str;
        if (i == e38.L5 && (lb6Var = this.D0) != null) {
            for (int i3 = 0; i3 < lb6Var.getChildCount(); i3++) {
                View childAt = lb6Var.getChildAt(i3);
                if ((childAt instanceof hpd) && (str = (hpdVar = (hpd) childAt).F0) != null) {
                    hpdVar.setTypeface(str);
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
        l17 l17Var;
        b6 b6Var;
        int i = 0;
        lb6 lb6Var = this.D0;
        if (view == lb6Var) {
            float e = this.I1.e(this.B1);
            if (e > 0.0f) {
                int q1 = ord.q1(e, 1090519039);
                Paint paint = this.J1;
                paint.setShadowLayer(an.M(24.0f * e), 0.0f, 0.0f, q1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(lb6Var.getX(), lb6Var.getY());
                canvas.scale(lb6Var.getScaleX(), lb6Var.getScaleY(), lb6Var.getWidth() / 2.0f, lb6Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, lb6Var.getWidth(), lb6Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, lb6Var.getWidth(), lb6Var.getHeight(), this.K1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == lb6Var && lb6Var.getClipChildren()) || (view == (b6Var = this.C0) && b6Var.getClipChildren()))) && (l17Var = this.l0) != null) {
            canvas.save();
            if (!this.z0) {
                i = an.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = l17Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * l17Var.e)) / l17Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * l17Var.f)) / l17Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.p0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.S1) - currentActionBarHeight) - an.M(48.0f))) - scaleY) / 2.0f) + an.M(8.0f) + i + this.q0;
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
        j94 j94Var;
        ka6 ka6Var;
        if (this.S1 > 0 && (ka6Var = ((bt8) this).Y1.O1) != null) {
            ka6Var.a();
        }
        if (!this.P1 && (j94Var = this.O1) != null && j94Var.getVisibility() != 8) {
            this.O1.setVisibility(8);
        }
        this.S1 = 0;
    }

    public final void f0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.i0;
        x63 x63Var = null;
        try {
            try {
                rf4 rf4Var = new rf4(getContext());
                rf4Var.g(1);
                rf4Var.f(1);
                rf4Var.b = false;
                sf4 a = rf4Var.a();
                if (!a.c.k()) {
                    if (a41.a) {
                        mk4.d("face detection is not operational");
                    }
                } else {
                    t63 t63Var = new t63((byte) 9);
                    jf0 jf0Var = (jf0) t63Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    t63Var.d = bitmap;
                    jf0Var.a = width;
                    jf0Var.b = height;
                    jf0Var.c = getFrameRotation();
                    if (((ByteBuffer) t63Var.c) == null && ((Bitmap) t63Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(t63Var);
                        ArrayList arrayList = new ArrayList();
                        v5b paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            qf4 qf4Var = (qf4) h.get(h.keyAt(i));
                            int i2 = this.S0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            gp8 gp8Var = new gp8(qf4Var, bitmap, paintingSize, z);
                            if (gp8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(gp8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                mk4.g(e, true);
                if (0 != 0) {
                    x63Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                x63Var.d();
            }
            throw th2;
        }
    }

    public final void g0(Integer num) {
        int intValue = num.intValue();
        rn8 rn8Var = this.A1;
        rn8Var.h(intValue, true);
        rn8Var.g();
        setNewColor(num.intValue());
        int d = rn8Var.d();
        db6 db6Var = this.l1;
        db6Var.setSelectedColorIndex(d);
        db6Var.getAdapter().f();
    }

    public int getAdditionalBottom() {
        return an.M(24.0f);
    }

    public int getAdditionalTop() {
        return an.M(48.0f);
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
        l17 l17Var = this.l0;
        if (l17Var != null) {
            return l17Var.d + l17Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        ao[] aoVarArr;
        lb6 lb6Var = this.D0;
        int childCount = lb6Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = lb6Var.getChildAt(i);
            if (childAt instanceof fnb) {
                TLRPC.Document sticker = ((fnb) childAt).getSticker();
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
            } else if (childAt instanceof hpd) {
                CharSequence text = ((hpd) childAt).getText();
                if ((text instanceof Spanned) && (aoVarArr = (ao[]) ((Spanned) text).getSpans(0, text.length(), ao.class)) != null) {
                    for (ao aoVar : aoVarArr) {
                        if (aoVar != null) {
                            TLRPC.Document document = aoVar.document;
                            if (document == null) {
                                document = pn.e(this.u1, aoVar.getDocumentId());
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
        return this.g0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public zr9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        db4 db4Var = this.w0;
        lb6 lb6Var = this.D0;
        if (db4Var == null) {
            return getY() + lb6Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        db4Var.getLocationInWindow(iArr);
        return (lb6Var.getScaleY() * this.w0.getHeight()) + iArr[1];
    }

    public xqd getThanosEffect() {
        if (!xqd.c()) {
            return null;
        }
        if (this.E0 == null) {
            xqd xqdVar = new xqd(getContext(), new ua6(this, (byte) 0));
            this.E0 = xqdVar;
            addView(xqdVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            o0(null, true);
        }
        float x = motionEvent.getX();
        kb6 kb6Var = this.A0;
        float translationX = ((x - kb6Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / kb6Var.getScaleX();
        float y = ((((motionEvent.getY() - kb6Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + an.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / kb6Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-kb6Var.getRotation());
        double d2 = y;
        float measuredWidth = (kb6Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (kb6Var.getMeasuredHeight() / 2.0f) + ((float) g19.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        kb6Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0(Integer num) {
        setNewColor(num.intValue());
        t0(false);
    }

    @Override
    public final boolean i(db4 db4Var) {
        return o0(db4Var, true);
    }

    public final void i0() {
        fnb fnbVar;
        db4 db4Var = this.w0;
        if (db4Var != null) {
            PointF y0 = y0(db4Var);
            db4 db4Var2 = this.w0;
            boolean z = db4Var2 instanceof fnb;
            lb6 lb6Var = this.D0;
            if (z) {
                fnb fnbVar2 = new fnb(getContext(), (fnb) this.w0, y0);
                fnbVar2.setDelegate(this);
                lb6Var.addView(fnbVar2);
                fnbVar = fnbVar2;
            } else if (db4Var2 instanceof hpd) {
                hpd hpdVar = new hpd(getContext(), (hpd) this.w0, y0);
                hpdVar.setDelegate(this);
                hpdVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                lb6Var.addView(hpdVar, tzg.c(-2.0f, -2));
                fnbVar = hpdVar;
            } else {
                fnbVar = null;
            }
            m0(fnbVar);
            o0(fnbVar, true);
        }
        o8 o8Var = this.w1;
        if (o8Var != null && o8Var.isShowing()) {
            this.w1.d(true);
        }
    }

    public final void j0(boolean z) {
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

    public final boolean k0() {
        if (this.q1) {
            t0(false);
            return true;
        } else if (this.P1) {
            d0(true);
            return true;
        } else if (!this.x0) {
            return false;
        } else {
            o0(null, true);
            return true;
        }
    }

    public abstract void l0(boolean z);

    public final void m0(db4 db4Var) {
        if (db4Var == null) {
            return;
        }
        this.j0.b(db4Var.getUUID(), new bb6(this, db4Var, (byte) 0));
    }

    public final void n0(db4 db4Var) {
        db4 db4Var2 = this.w0;
        if (db4Var == db4Var2 && db4Var2 != null) {
            db4Var2.l(db4Var2.r0, false);
            this.w0 = null;
            if (db4Var instanceof hpd) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                z0(0);
            }
        }
        this.D0.removeView(db4Var);
        if (db4Var != null) {
            UUID uuid = db4Var.getUUID();
            lde ldeVar = this.j0;
            ldeVar.b.remove(uuid);
            ldeVar.c.remove(uuid);
            an.h3(new g8e(ldeVar, (byte) 5));
        }
        vd8 vd8Var = this.P0;
        hk3 hk3Var = this.Q0;
        vd8Var.setValueOverride(hk3Var);
        vd8Var.setShowPreview(true);
        float f = hk3Var.get();
        l0c l0cVar = this.p1;
        l0cVar.c = f;
        p0(l0cVar, null);
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final boolean o0(db4 db4Var, boolean z) {
        rb6 rb6Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = db4Var instanceof hpd;
        if (z3 && ((i2 = this.L0) != -1 ? i2 != 2 : this.K0 != 2)) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.q1) {
                t0(false);
            }
            z0(2);
        }
        if (z3 && z) {
            hpd hpdVar = (hpd) db4Var;
            int gravity = hpdVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            ac8 ac8Var = this.Y0;
            ac8Var.setAlignment(i);
            ac8Var.setTypeface(hpdVar.getTypeface().a);
            ac8Var.e(hpdVar.getType(), true);
            this.H0.invalidate();
        }
        db4 db4Var2 = this.w0;
        if (db4Var2 != null) {
            if (db4Var2 == db4Var) {
                boolean z4 = this.x0;
                if (!z4 && (db4Var2 instanceof jf1) && !db4Var.i0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(db4Var2);
                    v0(new bb6(this, db4Var2, (byte) 2), this, 51, b0[0], b0[1] - an.M(32.0f));
                    return true;
                } else {
                    if (db4Var2 instanceof hpd) {
                        an.J3(((hpd) db4Var2).getFocusedView());
                        d0(false);
                    }
                    return true;
                }
            }
            rb6Var = this;
            db4Var2.l(db4Var2.r0, false);
            db4 db4Var3 = rb6Var.w0;
            if (db4Var3 instanceof hpd) {
                ((hpd) db4Var3).r();
                if (!z3) {
                    rb6Var.x0 = false;
                    an.x1(((hpd) rb6Var.w0).getFocusedView());
                    rb6Var.d0(false);
                }
            }
            z2 = true;
        } else {
            rb6Var = this;
            z2 = false;
        }
        db4 db4Var4 = rb6Var.w0;
        rb6Var.w0 = db4Var;
        if ((db4Var4 instanceof hpd) && TextUtils.isEmpty(((hpd) db4Var4).getText()) && !(db4Var4 instanceof jf1)) {
            rb6Var.n0(db4Var4);
        }
        db4 db4Var5 = rb6Var.w0;
        hk3 hk3Var = rb6Var.Q0;
        l0c l0cVar = rb6Var.p1;
        vd8 vd8Var = rb6Var.P0;
        if (db4Var5 != null) {
            b6 b6Var = rb6Var.C0;
            db4Var5.r0 = b6Var;
            db4Var5.l(b6Var, true);
            rb6Var.D0.bringChildToFront(rb6Var.w0);
            db4 db4Var6 = rb6Var.w0;
            if (db4Var6 instanceof hpd) {
                hpd hpdVar2 = (hpd) db4Var6;
                hpdVar2.E0 = false;
                hpdVar2.getSwatch().c = l0cVar.c;
                rb6Var.p0(hpdVar2.getSwatch(), null);
                rb6Var.setTextWeightRange(hpdVar2);
                vd8Var.setValueOverride(new eb6(hpdVar2, (int) (rb6Var.v0.a / 9.0f), (byte) 0));
                vd8Var.setShowPreview(false);
                return true;
            }
            vd8Var.setValueOverride(hk3Var);
            vd8Var.setShowPreview(true);
            l0cVar.c = hk3Var.get();
            rb6Var.p0(l0cVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = rb6Var.N0;
        if (valueAnimator2 != null && rb6Var.L0 != 0) {
            valueAnimator2.cancel();
        }
        if (rb6Var.q1) {
            rb6Var.t0(false);
        }
        rb6Var.z0(0);
        vd8Var.setValueOverride(hk3Var);
        vd8Var.setShowPreview(true);
        l0cVar.c = hk3Var.get();
        rb6Var.p0(l0cVar, null);
        return z2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        ef1 ef1Var = this.E1;
        if (ef1Var != null) {
            ef1Var.f(null);
            ff1 ff1Var = ef1Var.c;
            if (ff1Var != null) {
                ff1Var.e();
                ef1Var.c = null;
            }
            ef1Var.a.r(false);
        }
        super.onDetachedFromWindow();
        e38.e().n(this, e38.L5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int J;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.O1 != null) {
            if (an.S1()) {
                J = i6 - this.O1.getMeasuredHeight();
            } else {
                J = (J() + i6) - this.O1.getMeasuredHeight();
            }
            j94 j94Var = this.O1;
            j94Var.layout(0, J, j94Var.getMeasuredWidth(), this.O1.getMeasuredHeight() + J);
        }
        if (!this.z0) {
            i7 = an.m;
        }
        kb6 kb6Var = this.A0;
        int ceil = (int) Math.ceil((i5 - kb6Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + de9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - an.M(48.0f)) - kb6Var.getMeasuredHeight()) / 2, i7);
        kb6Var.layout(ceil, additionalTop, kb6Var.getMeasuredWidth() + ceil, kb6Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.B0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = kb6Var.getMeasuredWidth();
        lb6 lb6Var = this.D0;
        int measuredWidth2 = ((measuredWidth - lb6Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((kb6Var.getMeasuredHeight() - lb6Var.getMeasuredHeight()) / 2) + additionalTop;
        lb6Var.layout(measuredWidth2, measuredHeight, lb6Var.getMeasuredWidth() + measuredWidth2, lb6Var.getMeasuredHeight() + measuredHeight);
        xqd xqdVar = this.E0;
        if (xqdVar != null) {
            xqdVar.layout(measuredWidth2, measuredHeight, lb6Var.getMeasuredWidth() + measuredWidth2, lb6Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.C0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        ze1 ze1Var;
        this.t0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((an.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - an.M(48.0f);
        Bitmap bitmap = this.h0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - an.M(48.0f);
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
        lb6 lb6Var = this.D0;
        lb6Var.setScaleX(f4);
        lb6Var.setScaleY(this.u0);
        lb6Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
        xqd xqdVar = this.E0;
        if (xqdVar != null) {
            xqdVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        A0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        ef1 ef1Var = this.E1;
        if (ef1Var != null && (ze1Var = ef1Var.e) != null) {
            ze1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.S1), 1073741824));
        mb6 mb6Var = this.F0;
        mb6Var.setPadding(mb6Var.getPaddingLeft(), an.M(12.0f) + an.m, mb6Var.getPaddingRight(), mb6Var.getPaddingBottom());
        measureChild(mb6Var, i, i2);
        this.t0 = false;
        if (an.M(20.0f) >= 0 && !this.P1 && !this.R1) {
            this.t0 = true;
            e0();
            this.t0 = false;
        }
        if (an.M(20.0f) < 0) {
            e0();
        }
        j94 j94Var = this.O1;
        if (j94Var != null) {
            measureChild(j94Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.x0;
    }

    public final void p0(l0c l0cVar, Integer num) {
        l0c l0cVar2 = this.p1;
        if (l0cVar2 != l0cVar) {
            l0cVar2.a = l0cVar.a;
            l0cVar2.b = l0cVar.b;
            l0cVar2.c = l0cVar.c;
            int i = this.u1;
            rn8.e(i).h(l0cVar.a, true);
            rn8.e(i).j(l0cVar.c);
        }
        int i2 = l0cVar.a;
        kb6 kb6Var = this.A0;
        kb6Var.setColor(i2);
        kb6Var.setBrushSize(l0cVar.c);
        int i3 = l0cVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new z94(this, num, i3, (byte) 2));
            duration.start();
        } else {
            nb6 nb6Var = this.G0;
            if (nb6Var != null) {
                nb6Var.invalidate();
            }
        }
        db4 db4Var = this.w0;
        if ((db4Var instanceof hpd) && !this.D1) {
            ((hpd) db4Var).setSwatch(new l0c(l0cVar.b, l0cVar.c, l0cVar.a));
        }
    }

    public final void q0(float f) {
        this.g0 = f;
        this.F0.setTranslationY(-f);
        this.G0.setTranslationY(f);
    }

    @Override
    public final void requestLayout() {
        if (this.t0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(p31 p31Var) {
        boolean z = p31Var instanceof j31;
        vd8 vd8Var = this.P0;
        if (!z && !(p31Var instanceof l31)) {
            vd8Var.b(0.05f, 1.0f);
        } else {
            vd8Var.b(0.4f, 1.75f);
        }
        vd8Var.setDrawCenter(!(p31Var instanceof o31));
        kb6 kb6Var = this.A0;
        if (kb6Var.getCurrentBrush() instanceof o31) {
            this.O0 = true;
        }
        kb6Var.setBrush(p31Var);
        l0c l0cVar = this.p1;
        int i = l0cVar.a;
        l0cVar.a = rn8.e(this.u1).c();
        l0cVar.c = this.Q0.get();
        p0(l0cVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(float f, float f2, float f3, float f4, float f5) {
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
            l17 l17Var = this.l0;
            if (l17Var != null) {
                float f14 = l17Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = l17Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (l17Var.e * f11)), f5 / ((int) (l17Var.f * f12)));
                    f7 = f14 * max;
                    float C = ayb.C(l17Var.a, measuredWidth, f, max);
                    float f15 = l17Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (l17Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = l17Var.d + i2;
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
        A0();
        invalidate();
    }

    public void setBlurredBackgroundDrawableForTools(eo0 eo0Var) {
        eo0Var.r(an.M(4.0f));
        this.L1 = eo0Var;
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
        ka6 ka6Var;
        if (!this.Q1 && !this.P1) {
            Z(true);
            return;
        }
        boolean z = this.P1;
        if (z && (ka6Var = ((bt8) this).Y1.O1) != null) {
            ka6Var.e = true;
        }
        u0(!z ? 1 : 0);
        if (z) {
            db4 db4Var = this.w0;
            if (db4Var instanceof hpd) {
                an.J3(((hpd) db4Var).getEditText());
            }
        }
    }

    public final void t0(final boolean z) {
        float f;
        boolean z2;
        if (this.q1 != z) {
            this.q1 = z;
            z8b z8bVar = this.r1;
            if (z8bVar != null) {
                z8bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            z8b z8bVar2 = new z8b(new mt4(f));
            this.r1 = z8bVar2;
            a9b a9bVar = new a9b();
            if (!z) {
                f2 = 0.0f;
            }
            a9bVar.i = f2;
            a9bVar.b(1250.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            if (!this.Q1 && !this.P1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.r1.b(new gz3() {
                @Override
                public final void a(z8b z8bVar3, float f3, float f4) {
                    int i;
                    rb6 rb6Var = rb6.this;
                    nb6 nb6Var = rb6Var.G0;
                    float f5 = f3 / 1000.0f;
                    rb6Var.s1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(rb6Var.s1, 0.25f) * an.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(rb6Var.s1, 0.25f) / 0.25f));
                    db6 db6Var = rb6Var.l1;
                    float f7 = rb6Var.s1;
                    boolean z3 = z;
                    db6Var.K1(z3, f7);
                    rb6Var.f0.setProgress(rb6Var.s1);
                    rb6Var.e0.setProgress(rb6Var.s1);
                    rb6Var.J0.setTranslationY(an.M(32.0f) * rb6Var.s1);
                    if (zArr[0]) {
                        float f8 = rb6Var.s1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = an.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        nb6Var.setTranslationY(translationY - (M * i));
                    }
                    nb6Var.invalidate();
                    if (viewGroup == rb6Var.Y0) {
                        rb6Var.H0.invalidate();
                    }
                }
            });
            this.r1.a(new ya6(this, z, (byte) 1));
            this.r1.h();
            if (z) {
                db6 db6Var = this.l1;
                db6Var.setVisibility(0);
                db6Var.setSelectedColorIndex(rn8.e(this.u1).d());
            }
        }
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = an.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) g19.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(int i) {
        boolean z;
        ac8 ac8Var = this.Y0;
        if (i == 1) {
            j94 j94Var = this.O1;
            if (j94Var != null && j94Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            j94 j94Var2 = this.O1;
            if (j94Var2 != null && j94Var2.g1 != mfe.w0) {
                removeView(j94Var2);
                j94Var2 = null;
                this.O1 = null;
            }
            if (j94Var2 == null) {
                j94 j94Var3 = new j94(null, true, false, false, getContext(), false, null, null, true, this.v1, false, false);
                this.O1 = j94Var3;
                j94Var3.Y0 = true;
                j94Var3.setVisibility(8);
                if (an.S1()) {
                    this.O1.setForseMultiwindowLayout(true);
                }
                this.O1.setDelegate(new jb6(this));
                addView(this.O1);
            }
            this.O1.setVisibility(0);
            this.P1 = true;
            j94 j94Var4 = this.O1;
            if (this.T1 <= 0) {
                if (an.S1()) {
                    this.T1 = an.M(150.0f);
                } else {
                    this.T1 = kq7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            int i2 = this.U1;
            if (i2 <= 0) {
                if (an.S1()) {
                    i2 = an.M(150.0f);
                    this.U1 = i2;
                } else {
                    i2 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
                    this.U1 = i2;
                }
            }
            Point point = an.q;
            if (point.x <= point.y) {
                i2 = this.T1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j94Var4.getLayoutParams();
            layoutParams.height = i2;
            j94Var4.setLayoutParams(layoutParams);
            if (!an.E && !an.S1()) {
                db4 db4Var = this.w0;
                if (db4Var instanceof hpd) {
                    an.x1(((hpd) db4Var).getEditText());
                }
            }
            this.S1 = i2;
            requestLayout();
            ka6 ka6Var = ((bt8) this).Y1.O1;
            if (ka6Var != null) {
                ka6Var.a();
            }
            h22 emojiButton = ac8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(f22.d, true);
            }
            getHeight();
            if (!z && !this.Q1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S1, 0.0f);
                ofFloat.addUpdateListener(new va6(this, (byte) 1));
                ofFloat.addListener(new ib6(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        h22 emojiButton2 = ac8Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(f22.e, true);
        }
        j94 j94Var5 = this.O1;
        if (j94Var5 != null) {
            this.P1 = false;
            if (an.D || an.E) {
                j94Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.S1 = 0;
        }
        ka6 ka6Var2 = ((bt8) this).Y1.O1;
        if (ka6Var2 != null) {
            ka6Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void updateColors() {
        this.t1.setColor(-15132391);
    }

    @Override
    public final int[] v(db4 db4Var) {
        return b0(db4Var);
    }

    public final void v0(Runnable runnable, rb6 rb6Var, int i, int i2, int i3) {
        o8 o8Var = this.w1;
        if (o8Var != null && o8Var.isShowing()) {
            this.w1.d(true);
            return;
        }
        if (this.x1 == null) {
            this.y1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.v1);
            this.x1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.x1.setBackgroundColor(-14145495);
            this.x1.setOnTouchListener(new c7(this, (byte) 7));
            this.x1.setDispatchKeyEventListener(new xa6(this));
            this.x1.setShownFromBottom(true);
        }
        this.x1.d();
        runnable.run();
        if (this.w1 == null) {
            o8 o8Var2 = new o8(this.x1, -2, -2);
            this.w1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.w1.setOutsideTouchable(true);
            this.w1.setClippingEnabled(true);
            this.w1.setInputMethodMode(2);
            this.w1.setSoftInputMode(0);
            this.w1.getContentView().setFocusableInTouchMode(true);
            this.w1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.x1.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
        this.w1.setFocusable(true);
        this.w1.showAtLocation(rb6Var, i, i2 - (this.x1.getMeasuredWidth() / 2), i3 - this.x1.getMeasuredHeight());
        o8.i(this.x1);
    }

    @Override
    public final rn8 w() {
        return rn8.e(this.u1);
    }

    public final void w0(boolean z) {
        float f;
        if (this.j1 != z) {
            this.j1 = z;
            z8b z8bVar = this.k1;
            if (z8bVar != null) {
                z8bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            z8b z8bVar2 = new z8b(new mt4(f));
            this.k1 = z8bVar2;
            a9b a9bVar = new a9b();
            if (!z) {
                f2 = 0.0f;
            }
            a9bVar.i = f2;
            a9bVar.b(1250.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            if (z) {
                lc8 lc8Var = this.Z0;
                lc8Var.setAlpha(0.0f);
                lc8Var.setVisibility(0);
            }
            this.k1.b(new y30(this, (byte) 5));
            this.k1.a(new ya6(this, z, (byte) 0));
            this.k1.h();
        }
    }

    public final void x0() {
        ef1 ef1Var = this.E1;
        if (ef1Var != null) {
            ef1Var.b.e();
            ff1 ff1Var = ef1Var.c;
            if (ff1Var != null) {
                ff1Var.e();
                ef1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new xt3((byte) 18));
    }

    public final PointF y0(db4 db4Var) {
        float f = 200.0f;
        l17 l17Var = this.l0;
        if (l17Var != null) {
            f = 200.0f / l17Var.c;
        }
        if (db4Var != null) {
            PointF position = db4Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (l17Var != null) {
            f2 = 100.0f / l17Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                lb6 lb6Var = this.D0;
                if (i >= lb6Var.getChildCount()) {
                    break;
                }
                View childAt = lb6Var.getChildAt(i);
                if (childAt instanceof db4) {
                    PointF position2 = ((db4) childAt).getPosition();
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

    @Override
    public final void z() {
        v0(new ua6(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(int i) {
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
            rn8 e = rn8.e(i3);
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
            int c = rn8.e(i3).c();
            l0c l0cVar = this.p1;
            l0cVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.D1 = z2;
            p0(l0cVar, null);
            this.D1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.N0 = duration;
            duration.setInterpolator(d93.f);
            this.N0.addUpdateListener(new gm(this, viewGroup, viewGroup2, (byte) 2));
            this.N0.addListener(new ys1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.N0.start();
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
