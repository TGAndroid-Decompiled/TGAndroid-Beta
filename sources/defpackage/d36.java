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
public abstract class d36 extends cua implements u18, h64, q18, aua, nt7 {
    public final wq3 A0;
    public final y26 A1;
    public final os6 B0;
    public final Paint B1;
    public float C0;
    public final Paint C1;
    public float D0;
    public final Paint D1;
    public float E0;
    public final rnb E1;
    public float F0;
    public boolean F1;
    public float G0;
    public axa G1;
    public float H0;
    public float H1;
    public float I0;
    public final Paint I1;
    public boolean J0;
    public final int J1;
    public float K0;
    public final e26 K1;
    public sta L0;
    public n8 L1;
    public j64 M0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M1;
    public boolean N0;
    public Rect N1;
    public int O0;
    public Runnable O1;
    public final boolean P0;
    public final id8 P1;
    public final w26 Q0;
    public boolean Q1;
    public final tb R0;
    public float R1;
    public final b6 S0;
    public boolean S1;
    public final x26 T0;
    public final gd1 T1;
    public tub U0;
    public r26 U1;
    public final FrameLayout V0;
    public final ap3 V1;
    public final z26 W0;
    public boolean W1;
    public final hd X0;
    public final um X1;
    public final FrameLayout Y0;
    public final Paint Y1;
    public g7 Z0;
    public final Paint Z1;
    public int a1;
    public hm0 a2;
    public int b1;
    public final float[] b2;
    public float c1;
    public final int[] c2;
    public ValueAnimator d1;
    public s44 d2;
    public boolean e1;
    public boolean e2;
    public final m38 f1;
    public boolean f2;
    public final or3 g1;
    public boolean g2;
    public ArrayList h1;
    public int h2;
    public final int i1;
    public int i2;
    public BigInteger j1;
    public int j2;
    public TextView k1;
    public int k2;
    public TextView l1;
    public boolean l2;
    public TextView m1;
    public final v18 n1;
    public final s18 o1;
    public final d28 p1;
    public final ImageView q1;
    public final LinearLayout r1;
    public final TextView s1;
    public final TextView t1;
    public final i18 u0;
    public final TextView u1;
    public final n18 v0;
    public final Paint v1;
    public float w0;
    public final Paint w1;
    public final Bitmap x0;
    public float x1;
    public final Bitmap y0;
    public boolean y1;
    public final qgc z0;
    public axa z1;

    public d36(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, os6 os6Var, hg8 hg8Var, final hvb hvbVar) {
        super(context, activity);
        gd1 gd1Var;
        boolean z;
        float f;
        int i3;
        ri8 ri8Var;
        int i4;
        ld1 ld1Var;
        rx3[] rx3VarArr;
        boolean z2 = false;
        this.a1 = 0;
        this.b1 = -1;
        ri8 ri8Var2 = (ri8) this;
        this.g1 = new or3(ri8Var2);
        byte b = 1;
        this.v1 = new Paint(1);
        this.w1 = new Paint(1);
        this.B1 = new Paint(1);
        this.C1 = new Paint(1);
        this.D1 = new Paint(1);
        rnb rnbVar = new rnb(1.0f, 0.016773745f, -1);
        this.E1 = rnbVar;
        this.I1 = new Paint(1);
        ap3 ap3Var = new ap3(ri8Var2);
        this.V1 = ap3Var;
        this.W1 = false;
        this.X1 = new um(350L, (View) this, j63.h);
        this.Y1 = new Paint(1);
        Paint paint = new Paint(1);
        this.Z1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.b2 = new float[2];
        this.c2 = new int[2];
        new hw3(ri8Var2, (byte) 20);
        setDelegate(this);
        this.J1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.H(i)) {
            gd1Var = new gd1(captionsVideoFile, ap3Var);
        } else {
            gd1Var = null;
        }
        this.T1 = gd1Var;
        if (gd1Var != null) {
            gd1Var.d = new xc5(ri8Var2, (byte) 25);
        }
        this.K1 = new hvb() {
            @Override
            public final boolean b() {
                return lvb.I.o();
            }

            @Override
            public final void c(float f2, float f3, int i5, int i6) {
                lvb.q(f2, f3, i5, i6);
            }

            @Override
            public final ColorFilter d() {
                return lvb.v3;
            }

            @Override
            public final Paint e(String str) {
                return lvb.T0(str);
            }

            @Override
            public final boolean f() {
                return tla.C0;
            }

            @Override
            public final int g(int i5) {
                return i(i5);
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
            public final int i(int i5) {
                if (i5 == lvb.G8) {
                    return -14145495;
                }
                if (i5 != lvb.E8) {
                    if (i5 == lvb.h5) {
                        return -14737633;
                    }
                    if (i5 == lvb.j5) {
                        return -592138;
                    }
                    if (i5 == lvb.r5) {
                        return -8553091;
                    }
                    if (i5 != lvb.zf) {
                        if (i5 == lvb.Cf) {
                            return -1610612736;
                        }
                        if (i5 == lvb.Ff || i5 == lvb.Jf || i5 == lvb.Ef) {
                            return -9539985;
                        }
                        if (i5 != lvb.G6) {
                            int i6 = lvb.Di;
                            if (i5 == i6) {
                                return -11754001;
                            }
                            if (i5 == lvb.i6) {
                                return 536870911;
                            }
                            if (i5 != lvb.wi && i5 != lvb.vi && i5 != lvb.xi) {
                                if (i5 == lvb.yi) {
                                    return 352321535;
                                }
                                if (i5 != lvb.Bf && i5 != i6) {
                                    if (i5 == lvb.Af) {
                                        return 780633991;
                                    }
                                    if (i5 == lvb.a7) {
                                        return -15921907;
                                    }
                                    if (i5 == lvb.m7) {
                                        return -12500671;
                                    }
                                    if (i5 == lvb.l7) {
                                        return -13133079;
                                    }
                                    if (i5 == lvb.n7) {
                                        return -1;
                                    }
                                    if (i5 == lvb.d6) {
                                        return -15198183;
                                    }
                                    if (i5 == lvb.d7) {
                                        return -16777216;
                                    }
                                    hvb hvbVar2 = hvb.this;
                                    if (hvbVar2 != null) {
                                        return hvbVar2.i(i5);
                                    }
                                    return lvb.w0(null, i5, false);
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
            public final void j(int i5, int i6) {
            }
        };
        this.B0 = os6Var;
        this.P0 = context instanceof BubbleActivity;
        id8 e = id8.e(i);
        this.P1 = e;
        e.i(0, true);
        rnbVar.a = e.c();
        rnbVar.c = e.i;
        wq3 wq3Var = new wq3("Paint", true);
        this.A0 = wq3Var;
        this.x0 = bitmap;
        this.y0 = bitmap2;
        this.i1 = i2;
        qgc qgcVar = new qgc();
        this.z0 = qgcVar;
        byte b2 = 2;
        qgcVar.a = new x35(ri8Var2, (byte) 16);
        ri8 ri8Var3 = ri8Var2;
        w26 w26Var = new w26(ri8Var3, context, new u38(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.Q0 = w26Var;
        w26Var.setDelegate(new cq4(ri8Var3, hg8Var, false, (byte) 6));
        w26Var.setUndoStore(qgcVar);
        w26Var.setQueue(wq3Var);
        w26Var.setVisibility(4);
        addView(w26Var, j0f.e(-1, -1, 51));
        tb tbVar = new tb((byte) 19, context, ri8Var3);
        this.R0 = tbVar;
        tbVar.setVisibility(4);
        addView(tbVar, j0f.e(-1, -1, 51));
        x26 x26Var = new x26(ri8Var3, context, new yi4(ri8Var3, (byte) 13));
        this.T0 = x26Var;
        addView(x26Var);
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i5 = 0;
            ld1 ld1Var2 = null;
            while (i5 < size) {
                cmc cmcVar = (cmc) arrayList.get(i5);
                byte b3 = cmcVar.a;
                if (b3 == 0) {
                    f = 2.0f;
                    ?? g0 = g0(cmcVar.C, cmcVar.B, z2);
                    if ((cmcVar.b & 2) != 0) {
                        g0.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = g0.getLayoutParams();
                    layoutParams.width = cmcVar.q;
                    layoutParams.height = cmcVar.r;
                    i3 = size;
                    i4 = i5;
                    ri8Var = ri8Var3;
                    ld1Var = g0;
                } else {
                    f = 2.0f;
                    i3 = size;
                    if (b3 == 11) {
                        if (ld1Var2 != null) {
                            ld1Var2.u(cmcVar.V, cmcVar.W, cmcVar.j, cmcVar.X);
                            ri8Var = ri8Var3;
                            i4 = i5;
                            i5 = i4 + 1;
                            ri8Var3 = ri8Var;
                            z2 = false;
                            b = 1;
                            b2 = 2;
                            size = i3;
                        } else {
                            ld1 e0 = e0();
                            e0.setType(cmcVar.b);
                            e0.setTypeface(cmcVar.n);
                            e0.setBaseFontSize(cmcVar.m);
                            y0(e0, cmcVar.p);
                            rnb swatch = e0.getSwatch();
                            swatch.a = cmcVar.l;
                            e0.setSwatch(swatch);
                            ri8Var = ri8Var3;
                            e0.u(cmcVar.V, cmcVar.W, cmcVar.j, cmcVar.X);
                            i4 = i5;
                            ld1 ld1Var3 = e0;
                            ld1Var2 = ld1Var3;
                            ld1Var = ld1Var3;
                        }
                    } else {
                        ri8Var = ri8Var3;
                        if (b3 == b) {
                            ?? h0 = h0(false);
                            h0.setType(cmcVar.b);
                            h0.setTypeface(cmcVar.n);
                            h0.setBaseFontSize(cmcVar.m);
                            SpannableString spannableString = new SpannableString(cmcVar.j);
                            ArrayList arrayList2 = cmcVar.k;
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj = arrayList2.get(i6);
                                i6++;
                                bmc bmcVar = (bmc) obj;
                                ArrayList arrayList3 = arrayList2;
                                pm pmVar = new pm(bmcVar.document_id, h0.getFontMetricsInt());
                                int i7 = bmcVar.offset;
                                spannableString.setSpan(pmVar, i7, bmcVar.length + i7, 33);
                                i5 = i5;
                                arrayList2 = arrayList3;
                            }
                            i4 = i5;
                            CharSequence m = ux3.m(spannableString, h0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (rx3VarArr = (rx3[]) ((Spanned) m).getSpans(0, m.length(), rx3.class)) != null) {
                                for (rx3 rx3Var : rx3VarArr) {
                                    rx3Var.b = 0.85f;
                                }
                            }
                            h0.setText(m);
                            y0(h0, cmcVar.p);
                            rnb swatch2 = h0.getSwatch();
                            swatch2.a = cmcVar.l;
                            h0.setSwatch(swatch2);
                            ld1Var = h0;
                        } else {
                            i4 = i5;
                            byte b4 = b2;
                            if (b3 == b4) {
                                ?? f0 = f0(cmcVar.j, false);
                                f0.D0 = false;
                                if ((cmcVar.b & b4) != 0) {
                                    f0.r(false);
                                }
                                if ((cmcVar.b & 16) != 0) {
                                    f0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = f0.getLayoutParams();
                                layoutParams2.width = cmcVar.q;
                                layoutParams2.height = cmcVar.r;
                                ld1Var = f0;
                            } else {
                                i5 = i4 + 1;
                                ri8Var3 = ri8Var;
                                z2 = false;
                                b = 1;
                                b2 = 2;
                                size = i3;
                            }
                        }
                    }
                }
                ld1Var.setX((cmcVar.c * this.L0.a) - (((1.0f - cmcVar.v) * cmcVar.q) / f));
                ld1Var.setY((cmcVar.d * this.L0.b) - (((1.0f - cmcVar.v) * cmcVar.r) / f));
                ld1Var.setPosition(new PointF((cmcVar.q / f) + ld1Var.getX(), (cmcVar.r / f) + ld1Var.getY()));
                ld1Var.setScale(cmcVar.v);
                ld1Var.setRotation((float) (((-cmcVar.e) / 3.141592653589793d) * 180.0d));
                i5 = i4 + 1;
                ri8Var3 = ri8Var;
                z2 = false;
                b = 1;
                b2 = 2;
                size = i3;
            }
        }
        final ri8 ri8Var4 = ri8Var3;
        this.T0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.S0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.V0 = frameLayout;
        frameLayout.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, j0f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.q1 = imageView;
        imageView.setImageResource(2131232555);
        imageView.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
        imageView.setBackground(lvb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                ri8 ri8Var5 = ri8Var4;
                switch (b5) {
                    case 0:
                        w26 w26Var2 = ri8Var5.Q0;
                        if (w26Var2 != null && (w26Var2.getCurrentBrush() instanceof t11)) {
                            w26Var2.b();
                            ri8Var5.n1.setSelectedIndex(1);
                            ri8Var5.s((u11) u11.a.get(0));
                            return;
                        }
                        ri8Var5.z0.c();
                        return;
                    case 1:
                        w26 w26Var3 = ri8Var5.Q0;
                        qgc qgcVar2 = ri8Var5.z0;
                        if (qgcVar2.a()) {
                            if (w26Var3 != null && (w26Var3.getCurrentBrush() instanceof t11)) {
                                w26Var3.b();
                                ri8Var5.n1.setSelectedIndex(1);
                                ri8Var5.s((u11) u11.a.get(0));
                            }
                            w26Var3.a();
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            ri8Var5.T0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        j64 j64Var = ri8Var5.M0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (ri8Var5.e2) {
                            ri8Var5.k0(false);
                        }
                        ri8Var5.u0(ri8Var5.M0);
                        ri8Var5.v0(null, true);
                        return;
                    default:
                        ri8Var5.v0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, j0f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(lvb.f0(822083583, 7, -1));
        linearLayout.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0(2131746941, null));
        linearLayout.addView(tg4.k(context, 2131232556), j0f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, j0f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new w10((byte) 8));
        frameLayout.addView(linearLayout, j0f.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.s1 = textView2;
        textView2.setBackground(lvb.f0(822083583, 7, -1));
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        textView2.setText(ag6.M0(2131746953, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                ri8 ri8Var5 = ri8Var4;
                switch (b5) {
                    case 0:
                        w26 w26Var2 = ri8Var5.Q0;
                        if (w26Var2 != null && (w26Var2.getCurrentBrush() instanceof t11)) {
                            w26Var2.b();
                            ri8Var5.n1.setSelectedIndex(1);
                            ri8Var5.s((u11) u11.a.get(0));
                            return;
                        }
                        ri8Var5.z0.c();
                        return;
                    case 1:
                        w26 w26Var3 = ri8Var5.Q0;
                        qgc qgcVar2 = ri8Var5.z0;
                        if (qgcVar2.a()) {
                            if (w26Var3 != null && (w26Var3.getCurrentBrush() instanceof t11)) {
                                w26Var3.b();
                                ri8Var5.n1.setSelectedIndex(1);
                                ri8Var5.s((u11) u11.a.get(0));
                            }
                            w26Var3.a();
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            ri8Var5.T0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        j64 j64Var = ri8Var5.M0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (ri8Var5.e2) {
                            ri8Var5.k0(false);
                        }
                        ri8Var5.u0(ri8Var5.M0);
                        ri8Var5.v0(null, true);
                        return;
                    default:
                        ri8Var5.v0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = xq8.l(frameLayout, textView2, j0f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.t1 = l;
        l.setBackground(lvb.f0(822083583, 7, -1));
        l.setText(ag6.M0(2131752058, null));
        l.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(pl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                ri8 ri8Var5 = ri8Var4;
                switch (b5) {
                    case 0:
                        w26 w26Var2 = ri8Var5.Q0;
                        if (w26Var2 != null && (w26Var2.getCurrentBrush() instanceof t11)) {
                            w26Var2.b();
                            ri8Var5.n1.setSelectedIndex(1);
                            ri8Var5.s((u11) u11.a.get(0));
                            return;
                        }
                        ri8Var5.z0.c();
                        return;
                    case 1:
                        w26 w26Var3 = ri8Var5.Q0;
                        qgc qgcVar2 = ri8Var5.z0;
                        if (qgcVar2.a()) {
                            if (w26Var3 != null && (w26Var3.getCurrentBrush() instanceof t11)) {
                                w26Var3.b();
                                ri8Var5.n1.setSelectedIndex(1);
                                ri8Var5.s((u11) u11.a.get(0));
                            }
                            w26Var3.a();
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            ri8Var5.T0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        j64 j64Var = ri8Var5.M0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (ri8Var5.e2) {
                            ri8Var5.k0(false);
                        }
                        ri8Var5.u0(ri8Var5.M0);
                        ri8Var5.v0(null, true);
                        return;
                    default:
                        ri8Var5.v0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = xq8.l(frameLayout, l, j0f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.u1 = l2;
        l2.setBackground(lvb.f0(822083583, 7, -1));
        l2.setText(ag6.M0(2131751311, null));
        l2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(pl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                ri8 ri8Var5 = ri8Var4;
                switch (b5) {
                    case 0:
                        w26 w26Var2 = ri8Var5.Q0;
                        if (w26Var2 != null && (w26Var2.getCurrentBrush() instanceof t11)) {
                            w26Var2.b();
                            ri8Var5.n1.setSelectedIndex(1);
                            ri8Var5.s((u11) u11.a.get(0));
                            return;
                        }
                        ri8Var5.z0.c();
                        return;
                    case 1:
                        w26 w26Var3 = ri8Var5.Q0;
                        qgc qgcVar2 = ri8Var5.z0;
                        if (qgcVar2.a()) {
                            if (w26Var3 != null && (w26Var3.getCurrentBrush() instanceof t11)) {
                                w26Var3.b();
                                ri8Var5.n1.setSelectedIndex(1);
                                ri8Var5.s((u11) u11.a.get(0));
                            }
                            w26Var3.a();
                            qgcVar2.c.clear();
                            qgcVar2.b.clear();
                            pl.e3(new pub(qgcVar2, (byte) 18));
                            ri8Var5.T0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        j64 j64Var = ri8Var5.M0;
                        if (j64Var instanceof dtb) {
                            pl.v1(((dtb) j64Var).getFocusedView());
                        }
                        if (ri8Var5.e2) {
                            ri8Var5.k0(false);
                        }
                        ri8Var5.u0(ri8Var5.M0);
                        ri8Var5.v0(null, true);
                        return;
                    default:
                        ri8Var5.v0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, j0f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        z26 z26Var = new z26(ri8Var4, context);
        this.W0 = z26Var;
        z26Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), 0);
        z26Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(z26Var, j0f.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        v18 v18Var = new v18(context, z);
        this.n1 = v18Var;
        v18Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        v18Var.setDelegate(this);
        v18Var.setSelectedIndex(1);
        z26Var.addView(v18Var, j0f.c(48.0f, -1));
        s18 s18Var = new s18(context);
        this.o1 = s18Var;
        s18Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        s18Var.setVisibility(8);
        s18Var.setDelegate(this);
        s18Var.setAlignment(id8.e(i).g);
        z26Var.addView(s18Var, j0f.c(48.0f, -1));
        hd hdVar = new hd(ri8Var4, context);
        this.X0 = hdVar;
        addView(hdVar, j0f.c(-1.0f, -1));
        d28 d28Var = new d28(context);
        this.p1 = d28Var;
        d28Var.setVisibility(8);
        d28Var.setOnItemClickListener(new fk4(ri8Var4, (byte) 7));
        s18Var.setTypefaceListView(d28Var);
        hdVar.addView(d28Var, j0f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.v1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.v1.setColor(1728053247);
        this.v1.setStrokeWidth(Math.max(2, pl.M(1.0f)));
        this.w1.setColor(lvb.v0(lvb.G8, this.K1));
        y26 y26Var = new y26(ri8Var4, context);
        this.A1 = y26Var;
        y26Var.setVisibility(8);
        y26Var.setColorPalette(id8.e(i));
        y26Var.setColorListener(new g26(ri8Var4, (byte) 0));
        z26Var.addView(y26Var, j0f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        i18 i18Var = new i18(context);
        this.u0 = i18Var;
        i18Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        i18Var.setBackground(lvb.f0(1090519039, 1, -1));
        z26Var.addView(i18Var, j0f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        n18 n18Var = new n18(context);
        this.v0 = n18Var;
        n18Var.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        n18Var.setBackground(lvb.f0(1090519039, 1, -1));
        n18Var.setOnClickListener(new d05(ri8Var4, context, bitmap2, (byte) 5));
        z26Var.addView(n18Var, j0f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        m38 m38Var = new m38(context);
        this.f1 = m38Var;
        m38Var.setColorSwatch(this.E1);
        m38Var.setRenderView(this.Q0);
        m38Var.setValueOverride(this.g1);
        this.E1.c = this.g1.get();
        m38Var.setOnUpdate(new en3(ri8Var4, i, (byte) 18));
        addView(m38Var, j0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Y0 = frameLayout2;
        addView(frameLayout2, j0f.c(-1.0f, -1));
        this.D1.setStyle(style);
        this.D1.setStrokeWidth(pl.M(2.0f));
        w0(this.E1, null);
        s((u11) u11.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = pl.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), pl.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.a1 == 2) {
            return this.o1;
        }
        return this.n1;
    }

    private int getFrameRotation() {
        int i = this.i1;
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

    private sta getPaintingSize() {
        int i;
        sta staVar = this.L0;
        if (staVar != null) {
            return staVar;
        }
        Bitmap bitmap = this.x0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = tla.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        sta staVar2 = new sta(width, height);
        float f = i;
        staVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        staVar2.b = floor;
        if (floor > f) {
            staVar2.b = f;
            staVar2.a = (float) Math.floor((f * width) / height);
        }
        this.L0 = staVar2;
        return staVar2;
    }

    public void setNewColor(int i) {
        rnb rnbVar = this.E1;
        int i2 = rnbVar.a;
        rnbVar.a = i;
        w0(rnbVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new pn(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.O0 = i;
        j64 j64Var = this.M0;
        if (j64Var instanceof dtb) {
            ((dtb) j64Var).setType(i);
        }
        id8 e = id8.e(this.J1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.o1.setOutlineType(i);
    }

    public void setTextWeightRange(j64 j64Var) {
        boolean z = j64Var instanceof ld1;
        m38 m38Var = this.f1;
        if (z) {
            m38Var.b(0.3f, 1.1f);
        } else {
            m38Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        g7 g7Var = new g7(this, context);
        this.Z0 = g7Var;
        g7Var.setClipToPadding(false);
        this.Z0.setOrientation(0);
        this.W0.addView(this.Z0, j0f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.k1 = textView;
        textView.setText(ag6.M0(2131746951, null).toUpperCase());
        TextView textView2 = this.k1;
        int i = lvb.i6;
        e26 e26Var = this.K1;
        jwb.R(textView2, lvb.f0(lvb.v0(i, e26Var), 7, -1), null, jwb.M(i), e26Var);
        this.k1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.k1.setTextColor(-1);
        this.k1.setTextSize(1, 14.0f);
        this.k1.setGravity(1);
        this.k1.setTypeface(pl.o());
        this.k1.setSingleLine();
        this.k1.setOnClickListener(new d26(this, (byte) 0));
        this.Z0.addView(this.k1, j0f.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.l1 = textView3;
        textView3.setText(ag6.M0(2131746950, null).toUpperCase());
        jwb.R(this.l1, lvb.f0(lvb.v0(i, e26Var), 7, -1), null, jwb.M(i), e26Var);
        this.l1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.l1.setOnClickListener(new d26(this, (byte) 1));
        this.l1.setTextColor(-1);
        this.l1.setTextSize(1, 14.0f);
        this.l1.setGravity(1);
        this.l1.setTypeface(pl.o());
        this.l1.setAlpha(0.6f);
        this.l1.setSingleLine();
        this.Z0.addView(this.l1, j0f.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.m1 = textView4;
        textView4.setText(ag6.M0(2131746949, null).toUpperCase());
        jwb.R(this.m1, lvb.f0(lvb.v0(i, e26Var), 7, -1), null, jwb.M(i), e26Var);
        this.m1.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        this.m1.setTextColor(-1);
        this.m1.setTextSize(1, 14.0f);
        this.m1.setGravity(1);
        this.m1.setTypeface(pl.o());
        this.m1.setAlpha(0.6f);
        this.m1.setSingleLine();
        this.m1.setOnClickListener(new d26(this, (byte) 4));
        this.Z0.addView(this.m1, j0f.l(1.0f, 0, -2));
    }

    public static void y0(dtb dtbVar, int i) {
        int i2;
        dtbVar.setAlign(i);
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
        dtbVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = ag6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        dtbVar.getEditText().setTextAlignment(i3);
    }

    @Override
    public final void A(j64 j64Var) {
        int[] j0 = j0(j64Var);
        C0(new o26(this, j64Var, (byte) 2), this, 51, j0[0], j0[1] - pl.M(32.0f));
    }

    public final void A0(final boolean z) {
        float f;
        boolean z2;
        if (this.F1 != z) {
            this.F1 = z;
            axa axaVar = this.G1;
            if (axaVar != null) {
                axaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            axa axaVar2 = new axa(new zn4(f));
            this.G1 = axaVar2;
            bxa bxaVar = new bxa();
            if (!z) {
                f2 = 0.0f;
            }
            bxaVar.i = f2;
            bxaVar.b(1250.0f);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            if (!this.f2 && !this.e2) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.W0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.G1.b(new uu3() {
                @Override
                public final void a(axa axaVar3, float f3, float f4) {
                    int i;
                    d36 d36Var = d36.this;
                    z26 z26Var = d36Var.W0;
                    float f5 = f3 / 1000.0f;
                    d36Var.H1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(d36Var.H1, 0.25f) * pl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(d36Var.H1, 0.25f) / 0.25f));
                    y26 y26Var = d36Var.A1;
                    float f7 = d36Var.H1;
                    boolean z3 = z;
                    y26Var.H1(z3, f7);
                    d36Var.v0.setProgress(d36Var.H1);
                    d36Var.u0.setProgress(d36Var.H1);
                    d36Var.Z0.setTranslationY(pl.M(32.0f) * d36Var.H1);
                    if (zArr[0]) {
                        float f8 = d36Var.H1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = pl.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        z26Var.setTranslationY(translationY - (M * i));
                    }
                    z26Var.invalidate();
                    if (viewGroup == d36Var.o1) {
                        d36Var.X0.invalidate();
                    }
                }
            });
            this.G1.a(new l26(this, z, (byte) 1));
            this.G1.h();
            if (z) {
                y26 y26Var = this.A1;
                y26Var.setVisibility(0);
                y26Var.setSelectedColorIndex(id8.e(this.J1).d());
            }
        }
    }

    public final void B0(int i) {
        boolean z;
        s18 s18Var = this.o1;
        if (i == 1) {
            s44 s44Var = this.d2;
            if (s44Var != null && s44Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            s44 s44Var2 = this.d2;
            if (s44Var2 != null && s44Var2.d1 != nic.t0) {
                removeView(s44Var2);
                s44Var2 = null;
                this.d2 = null;
            }
            if (s44Var2 == null) {
                s44 s44Var3 = new s44(null, true, false, false, getContext(), false, null, null, true, this.K1, false, false);
                this.d2 = s44Var3;
                s44Var3.V0 = true;
                s44Var3.setVisibility(8);
                if (pl.Q1()) {
                    this.d2.setForseMultiwindowLayout(true);
                }
                this.d2.setDelegate(new v26(this));
                addView(this.d2);
            }
            this.d2.setVisibility(0);
            this.e2 = true;
            s44 s44Var4 = this.d2;
            if (this.i2 <= 0) {
                if (pl.Q1()) {
                    this.i2 = pl.M(150.0f);
                } else {
                    this.i2 = kh7.d1().getInt("kbd_height", pl.M(200.0f));
                }
            }
            int i2 = this.j2;
            if (i2 <= 0) {
                if (pl.Q1()) {
                    i2 = pl.M(150.0f);
                    this.j2 = i2;
                } else {
                    i2 = kh7.d1().getInt("kbd_height_land3", pl.M(200.0f));
                    this.j2 = i2;
                }
            }
            Point point = pl.q;
            if (point.x <= point.y) {
                i2 = this.i2;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s44Var4.getLayoutParams();
            layoutParams.height = i2;
            s44Var4.setLayoutParams(layoutParams);
            if (!pl.E && !pl.Q1()) {
                j64 j64Var = this.M0;
                if (j64Var instanceof dtb) {
                    pl.v1(((dtb) j64Var).getEditText());
                }
            }
            this.h2 = i2;
            requestLayout();
            x16 x16Var = ((ri8) this).n2.L1;
            if (x16Var != null) {
                x16Var.a();
            }
            j02 emojiButton = s18Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(h02.d, true);
            }
            getHeight();
            if (!z && !this.f2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h2, 0.0f);
                ofFloat.addUpdateListener(new i26(this, (byte) 1));
                ofFloat.addListener(new u26(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        j02 emojiButton2 = s18Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(h02.e, true);
        }
        s44 s44Var5 = this.d2;
        if (s44Var5 != null) {
            this.e2 = false;
            if (pl.D || pl.E) {
                s44Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.h2 = 0;
        }
        x16 x16Var2 = ((ri8) this).n2.L1;
        if (x16Var2 != null) {
            x16Var2.a();
        }
        requestLayout();
        getHeight();
    }

    public final void C0(Runnable runnable, d36 d36Var, int i, int i2, int i3) {
        n8 n8Var = this.L1;
        if (n8Var != null && n8Var.isShowing()) {
            this.L1.d(true);
            return;
        }
        if (this.M1 == null) {
            this.N1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.K1);
            this.M1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.M1.setBackgroundColor(-14145495);
            this.M1.setOnTouchListener(new b7(this, (byte) 8));
            this.M1.setDispatchKeyEventListener(new k26(this));
            this.M1.setShownFromBottom(true);
        }
        this.M1.d();
        runnable.run();
        if (this.L1 == null) {
            n8 n8Var2 = new n8(this.M1, -2, -2);
            this.L1 = n8Var2;
            n8Var2.b = true;
            n8Var2.setAnimationStyle(2131755191);
            this.L1.setOutsideTouchable(true);
            this.L1.setClippingEnabled(true);
            this.L1.setInputMethodMode(2);
            this.L1.setSoftInputMode(0);
            this.L1.getContentView().setFocusableInTouchMode(true);
            this.L1.setOnDismissListener(new y6(this, (byte) 5));
        }
        this.M1.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
        this.L1.setFocusable(true);
        this.L1.showAtLocation(d36Var, i, i2 - (this.M1.getMeasuredWidth() / 2), i3 - this.M1.getMeasuredHeight());
        n8.i(this.M1);
    }

    @Override
    public final void D() {
        D0(true);
    }

    public final void D0(boolean z) {
        float f;
        if (this.y1 != z) {
            this.y1 = z;
            axa axaVar = this.z1;
            if (axaVar != null) {
                axaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            axa axaVar2 = new axa(new zn4(f));
            this.z1 = axaVar2;
            bxa bxaVar = new bxa();
            if (!z) {
                f2 = 0.0f;
            }
            bxaVar.i = f2;
            bxaVar.b(1250.0f);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            if (z) {
                d28 d28Var = this.p1;
                d28Var.setAlpha(0.0f);
                d28Var.setVisibility(0);
            }
            this.z1.b(new g20(this, (byte) 5));
            this.z1.a(new l26(this, z, (byte) 0));
            this.z1.h();
        }
    }

    public final void E0() {
        gd1 gd1Var = this.T1;
        if (gd1Var != null) {
            gd1Var.b.c();
            hd1 hd1Var = gd1Var.c;
            if (hd1Var != null) {
                hd1Var.e();
                gd1Var.c = null;
            }
        }
        this.Q0.h();
        this.T0.setVisibility(8);
        this.S0.setVisibility(8);
        this.A0.postRunnable(new ho3((byte) 20));
    }

    public final PointF F0(j64 j64Var) {
        float f = 200.0f;
        os6 os6Var = this.B0;
        if (os6Var != null) {
            f = 200.0f / os6Var.c;
        }
        if (j64Var != null) {
            PointF position = j64Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (os6Var != null) {
            f2 = 100.0f / os6Var.c;
        }
        PointF d0 = d0();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                x26 x26Var = this.T0;
                if (i >= x26Var.getChildCount()) {
                    break;
                }
                View childAt = x26Var.getChildAt(i);
                if (childAt instanceof j64) {
                    PointF position2 = ((j64) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - d0.y, 2.0d) + Math.pow(position2.x - d0.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return d0;
            }
            d0 = new PointF(d0.x + f, d0.y + f);
        }
    }

    public final void G0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.a1 != i && this.b1 != i) {
            ValueAnimator valueAnimator = this.d1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.a1;
            ViewGroup viewGroup3 = this.o1;
            ViewGroup viewGroup4 = this.n1;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.b1 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.J1;
            id8 e = id8.e(i3);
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
            int c = id8.e(i3).c();
            rnb rnbVar = this.E1;
            rnbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.S1 = z2;
            w0(rnbVar, null);
            this.S1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d1 = duration;
            duration.setInterpolator(j63.f);
            this.d1.addUpdateListener(new vk(this, viewGroup, viewGroup2, (byte) 2));
            this.d1.addListener(new fr1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.d1.start();
        }
    }

    public final void H0() {
        int i = 0;
        while (true) {
            x26 x26Var = this.T0;
            if (i < x26Var.getChildCount()) {
                View childAt = x26Var.getChildAt(i);
                if (childAt != this.M0) {
                    if (childAt instanceof j64) {
                        j64 j64Var = (j64) childAt;
                        if (!j64Var.n0 && j64Var.l0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((j64) childAt).m();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > pl.M(50.0f) && this.f2 && !pl.E && !pl.Q1()) {
            if (z) {
                this.j2 = i;
                kh7.d1().edit().putInt("kbd_height_land3", this.j2).commit();
            } else {
                this.i2 = i;
                kh7.d1().edit().putInt("kbd_height", this.i2).commit();
            }
        }
        if (this.e2) {
            if (z) {
                i2 = this.j2;
            } else {
                i2 = this.i2;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = pl.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.d2.setLayoutParams(layoutParams);
                this.h2 = layoutParams.height;
                requestLayout();
                x16 x16Var = ((ri8) this).n2.L1;
                if (x16Var != null) {
                    x16Var.a();
                }
                getHeight();
            }
        }
        if (this.k2 == i && this.l2 == z) {
            getHeight();
            return;
        }
        this.k2 = i;
        this.l2 = z;
        boolean z4 = this.f2;
        j64 j64Var = this.M0;
        if (j64Var instanceof dtb) {
            if (((dtb) j64Var).getEditText().isFocused() && i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f2 = z2;
        } else {
            this.f2 = false;
            z2 = false;
        }
        if (z2 && this.e2) {
            B0(0);
        }
        if (this.h2 != 0 && !(z3 = this.f2) && z3 != z4 && !this.e2) {
            this.h2 = 0;
            requestLayout();
            x16 x16Var2 = ((ri8) this).n2.L1;
            if (x16Var2 != null) {
                x16Var2.a();
            }
        }
        getHeight();
    }

    @Override
    public final void a() {
        A0(true);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G8));
        hashSet.add(Integer.valueOf(lvb.h5));
        hashSet.add(Integer.valueOf(lvb.j5));
        hashSet.add(Integer.valueOf(lvb.r5));
        hashSet.add(Integer.valueOf(lvb.zf));
        hashSet.add(Integer.valueOf(lvb.Cf));
        hashSet.add(Integer.valueOf(lvb.Ff));
        hashSet.add(Integer.valueOf(lvb.Jf));
        hashSet.add(Integer.valueOf(lvb.Ef));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Di));
        hashSet.add(Integer.valueOf(lvb.wi));
        hashSet.add(Integer.valueOf(lvb.vi));
        hashSet.add(Integer.valueOf(lvb.xi));
        hashSet.add(Integer.valueOf(lvb.yi));
        hashSet.add(Integer.valueOf(lvb.Bf));
        hashSet.add(Integer.valueOf(lvb.Af));
        hashSet.add(Integer.valueOf(lvb.a7));
        hashSet.add(Integer.valueOf(lvb.m7));
        hashSet.add(Integer.valueOf(lvb.l7));
        hashSet.add(Integer.valueOf(lvb.n7));
        hashSet.add(Integer.valueOf(lvb.d6));
        hashSet.add(Integer.valueOf(lvb.d7));
    }

    @Override
    public final void b() {
        setTextType((this.O0 + 1) % 4);
    }

    @Override
    public final void c(int i) {
        j64 j64Var = this.M0;
        if (j64Var instanceof dtb) {
            y0((dtb) j64Var, i);
            id8 e = id8.e(this.J1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new o26(this, (j64) view, (byte) 1)).start();
    }

    public final PointF d0() {
        os6 os6Var;
        sta paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.B0 != null) {
            double radians = (float) Math.toRadians(-(os6Var.k + os6Var.d));
            float cos = (float) ((Math.cos(radians) * os6Var.a) - (Math.sin(radians) * os6Var.b));
            float d = (float) xq8.d(radians, os6Var.b, Math.sin(radians) * os6Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        x26 x26Var;
        dtb dtbVar;
        String str;
        if (i == rt7.H5 && (x26Var = this.T0) != null) {
            for (int i3 = 0; i3 < x26Var.getChildCount(); i3++) {
                View childAt = x26Var.getChildAt(i3);
                if ((childAt instanceof dtb) && (str = (dtbVar = (dtb) childAt).C0) != null) {
                    dtbVar.setTypeface(str);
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
        os6 os6Var;
        b6 b6Var;
        int i = 0;
        x26 x26Var = this.T0;
        if (view == x26Var) {
            float d = this.X1.d(this.Q1);
            if (d > 0.0f) {
                int p1 = lvb.p1(d, 1090519039);
                Paint paint = this.Y1;
                paint.setShadowLayer(pl.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(x26Var.getX(), x26Var.getY());
                canvas.scale(x26Var.getScaleX(), x26Var.getScaleY(), x26Var.getWidth() / 2.0f, x26Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, x26Var.getWidth(), x26Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, x26Var.getWidth(), x26Var.getHeight(), this.Z1);
                canvas.restore();
            }
        }
        if ((view == this.Q0 || view == this.R0 || ((view == x26Var && x26Var.getClipChildren()) || (view == (b6Var = this.S0) && b6Var.getClipChildren()))) && (os6Var = this.B0) != null) {
            canvas.save();
            if (!this.P0) {
                i = pl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = os6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * os6Var.e)) / os6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * os6Var.f)) / os6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.h2) - currentActionBarHeight) - pl.M(48.0f))) - scaleY) / 2.0f) + pl.M(8.0f) + i + this.G0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final ld1 e0() {
        ((ri8) this).n2.h0.isFocusable();
        sta paintingSize = getPaintingSize();
        PointF d0 = d0();
        d0.y *= 1.5f;
        ld1 ld1Var = new ld1(getContext(), d0, (int) ((paintingSize.a / 9.0f) * 0.5f), new rnb(1.0f, this.E1.c, -1));
        float f = paintingSize.a / 9.0f;
        h26 h26Var = new h26(this, (byte) 2);
        ld1Var.y0 = (int) (0.5f * f);
        ld1Var.z0 = (int) (f * 2.0f);
        ld1Var.A0 = h26Var;
        ld1Var.B0 = true;
        ld1Var.setStickyX(2);
        ld1Var.setDelegate(this);
        ld1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        ld1Var.setTypeface(id8.e(this.J1).j);
        ld1Var.setType(3);
        gd1 gd1Var = this.T1;
        if (gd1Var != null) {
            gd1Var.b(ld1Var);
        } else {
            final ap3 ap3Var = this.V1;
            Objects.requireNonNull(ap3Var);
            ld1Var.setPositionProvider(new x35(ap3Var, (byte) 18));
            ld1Var.setOnEditing(new fkc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            ap3Var.n(((Boolean) obj).booleanValue());
                            return;
                        default:
                            ap3Var.O(((Long) obj).longValue());
                            return;
                    }
                }
            });
            ld1Var.setOnSeek(new fkc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            ap3Var.n(((Boolean) obj).booleanValue());
                            return;
                        default:
                            ap3Var.O(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.T0.addView(ld1Var, j0f.c(-2.0f, -2));
        y0(ld1Var, 1);
        os6 os6Var = this.B0;
        if (os6Var != null) {
            ld1Var.j(1.0f / os6Var.c);
            ld1Var.f(-(os6Var.k + os6Var.d));
        }
        return ld1Var;
    }

    public final eg8 f0(String str, boolean z) {
        float f;
        sta staVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            ef4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        x26 x26Var = this.T0;
        if (i > 0) {
            float floor = (float) Math.floor(x26Var.getMeasuredWidth() * 0.5d);
            staVar = new sta(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(x26Var.getMeasuredHeight() * 0.5d);
            staVar = new sta(f * floor2, floor2);
        }
        sta staVar2 = staVar;
        Pair O0 = pl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = staVar2.a;
            staVar2.a = staVar2.b;
            staVar2.b = f2;
        }
        Context context = getContext();
        PointF d0 = d0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        eg8 eg8Var = new eg8(context, d0, staVar2, str, intValue);
        eg8Var.setDelegate(this);
        x26Var.addView(eg8Var);
        if (z) {
            t0(eg8Var);
            v0(eg8Var, true);
        }
        return eg8Var;
    }

    public final defpackage.t26 g0(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d36.g0(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):t26");
    }

    public int getAdditionalBottom() {
        return pl.M(24.0f);
    }

    public int getAdditionalTop() {
        return pl.M(48.0f);
    }

    public View getCancelView() {
        return this.u0;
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
        os6 os6Var = this.B0;
        if (os6Var != null) {
            return os6Var.d + os6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.v0;
    }

    public long getLcm() {
        return this.j1.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        pm[] pmVarArr;
        x26 x26Var = this.T0;
        int childCount = x26Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = x26Var.getChildAt(i);
            if (childAt instanceof dbb) {
                TLRPC.Document sticker = ((dbb) childAt).getSticker();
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
            } else if (childAt instanceof dtb) {
                CharSequence text = ((dtb) childAt).getText();
                if ((text instanceof Spanned) && (pmVarArr = (pm[]) ((Spanned) text).getSpans(0, text.length(), pm.class)) != null) {
                    for (pm pmVar : pmVarArr) {
                        if (pmVar != null) {
                            TLRPC.Document document = pmVar.document;
                            if (document == null) {
                                document = em.e(this.J1, pmVar.getDocumentId());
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
        return this.w0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public eh9 getRenderView() {
        return this.Q0;
    }

    public float getSelectedEntityBottom() {
        j64 j64Var = this.M0;
        x26 x26Var = this.T0;
        if (j64Var == null) {
            return getY() + x26Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        j64Var.getLocationInWindow(iArr);
        return (x26Var.getScaleY() * this.M0.getHeight()) + iArr[1];
    }

    public tub getThanosEffect() {
        if (!tub.c()) {
            return null;
        }
        if (this.U0 == null) {
            tub tubVar = new tub(getContext(), new h26(this, (byte) 0));
            this.U0 = tubVar;
            addView(tubVar);
        }
        return this.U0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.M0 != null) {
            v0(null, true);
        }
        float x = motionEvent.getX();
        w26 w26Var = this.Q0;
        float translationX = ((x - w26Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / w26Var.getScaleX();
        float y = ((((motionEvent.getY() - w26Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + pl.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / w26Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-w26Var.getRotation());
        double d2 = y;
        float measuredWidth = (w26Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (w26Var.getMeasuredHeight() / 2.0f) + ((float) xq8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        w26Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final dtb h0(boolean z) {
        ((ri8) this).n2.h0.isFocusable();
        sta paintingSize = getPaintingSize();
        PointF F0 = F0(null);
        dtb dtbVar = new dtb(getContext(), F0, (int) (paintingSize.a / 9.0f), "", this.E1, this.O0);
        float f = paintingSize.a / 9.0f;
        h26 h26Var = new h26(this, (byte) 3);
        dtbVar.y0 = (int) (0.5f * f);
        dtbVar.z0 = (int) (f * 2.0f);
        dtbVar.A0 = h26Var;
        float f2 = F0.x;
        x26 x26Var = this.T0;
        if (f2 == x26Var.getMeasuredWidth() / 2.0f) {
            dtbVar.setStickyX(2);
        }
        if (F0.y == x26Var.getMeasuredHeight() / 2.0f) {
            dtbVar.setStickyY(2);
        }
        dtbVar.setDelegate(this);
        dtbVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.J1;
        dtbVar.setTypeface(id8.e(i).j);
        dtbVar.setType(id8.e(i).h);
        x26Var.addView(dtbVar, j0f.c(-2.0f, -2));
        os6 os6Var = this.B0;
        if (os6Var != null) {
            dtbVar.j(1.0f / os6Var.c);
            dtbVar.f(-(os6Var.k + os6Var.d));
        }
        if (z) {
            t0(dtbVar);
            dtbVar.q();
            v0(dtbVar, false);
            dtbVar.getFocusedView().requestFocus();
            pl.G3(dtbVar.getFocusedView());
            this.N0 = true;
            int i2 = id8.e(i).g;
            s18 s18Var = this.o1;
            s18Var.d(i2, true);
            s18Var.setOutlineType(id8.e(i).h);
        }
        return dtbVar;
    }

    @Override
    public final boolean i(j64 j64Var) {
        return v0(j64Var, true);
    }

    public final void i0() {
        j64 j64Var = this.M0;
        if ((j64Var instanceof dtb) && !this.N0) {
            dtb dtbVar = (dtb) j64Var;
            if (dtbVar instanceof ld1) {
                ld1 ld1Var = (ld1) dtbVar;
                ld1Var.z();
                if (ld1Var.E0 == null) {
                    return;
                }
            }
            this.N0 = true;
            dtbVar.q();
            View focusedView = dtbVar.getFocusedView();
            focusedView.requestFocus();
            pl.G3(focusedView);
        }
    }

    public final int[] j0(j64 j64Var) {
        float[] fArr = this.b2;
        fArr[0] = j64Var.getWidth() / 2.0f;
        fArr[1] = j64Var.getHeight() / 2.0f;
        j64Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + j64Var.getLeft();
        fArr[1] = fArr[1] + j64Var.getTop();
        ViewParent parent = j64Var.getParent();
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
        int[] iArr = this.c2;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = pl.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.T0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) xq8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    public final void k0(boolean z) {
        if (this.e2) {
            B0(0);
        }
        if (z) {
            s44 s44Var = this.d2;
            if (s44Var != null && s44Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.d2.getMeasuredHeight());
                ofFloat.addUpdateListener(new i26(this, (byte) 0));
                this.g2 = true;
                ofFloat.addListener(new u26(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
                return;
            }
            l0();
        }
    }

    public final void l0() {
        s44 s44Var;
        x16 x16Var;
        if (this.h2 > 0 && (x16Var = ((ri8) this).n2.L1) != null) {
            x16Var.a();
        }
        if (!this.e2 && (s44Var = this.d2) != null && s44Var.getVisibility() != 8) {
            this.d2.setVisibility(8);
        }
        this.h2 = 0;
    }

    public final void m0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.y0;
        b43 b43Var = null;
        try {
            try {
                ja4 ja4Var = new ja4(getContext());
                ja4Var.g(1);
                ja4Var.f(1);
                ja4Var.b = false;
                ka4 a = ja4Var.a();
                if (!a.c.k()) {
                    if (e21.a) {
                        ef4.d("face detection is not operational");
                    }
                } else {
                    oo3 oo3Var = new oo3((byte) 4);
                    pd0 pd0Var = (pd0) oo3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    oo3Var.d = bitmap;
                    pd0Var.a = width;
                    pd0Var.b = height;
                    pd0Var.c = getFrameRotation();
                    if (((ByteBuffer) oo3Var.c) == null && ((Bitmap) oo3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(oo3Var);
                        ArrayList arrayList = new ArrayList();
                        sta paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            ia4 ia4Var = (ia4) h.get(h.keyAt(i));
                            int i2 = this.i1;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            ye8 ye8Var = new ye8(ia4Var, bitmap, paintingSize, z);
                            if (ye8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(ye8Var);
                            }
                        }
                        this.h1 = arrayList;
                    } catch (Throwable th) {
                        ef4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                ef4.g(e, true);
                if (0 != 0) {
                    b43Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                b43Var.d();
            }
            throw th2;
        }
    }

    public final void n0(Integer num) {
        int intValue = num.intValue();
        id8 id8Var = this.P1;
        id8Var.h(intValue, true);
        id8Var.g();
        setNewColor(num.intValue());
        int d = id8Var.d();
        y26 y26Var = this.A1;
        y26Var.setSelectedColorIndex(d);
        y26Var.getAdapter().f();
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(Integer num) {
        setNewColor(num.intValue());
        A0(false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        gd1 gd1Var = this.T1;
        if (gd1Var != null) {
            gd1Var.f(null);
            hd1 hd1Var = gd1Var.c;
            if (hd1Var != null) {
                hd1Var.e();
                gd1Var.c = null;
            }
            gd1Var.a.n(false);
        }
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int R;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.d2 != null) {
            if (pl.Q1()) {
                R = i6 - this.d2.getMeasuredHeight();
            } else {
                R = (R() + i6) - this.d2.getMeasuredHeight();
            }
            s44 s44Var = this.d2;
            s44Var.layout(0, R, s44Var.getMeasuredWidth(), this.d2.getMeasuredHeight() + R);
        }
        if (!this.P0) {
            i7 = pl.m;
        }
        w26 w26Var = this.Q0;
        int ceil = (int) Math.ceil((i5 - w26Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + io9.v(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - pl.M(48.0f)) - w26Var.getMeasuredHeight()) / 2, i7);
        w26Var.layout(ceil, additionalTop, w26Var.getMeasuredWidth() + ceil, w26Var.getMeasuredHeight() + additionalTop);
        tb tbVar = this.R0;
        tbVar.layout(ceil, additionalTop, tbVar.getMeasuredWidth() + ceil, tbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = w26Var.getMeasuredWidth();
        x26 x26Var = this.T0;
        int measuredWidth2 = ((measuredWidth - x26Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((w26Var.getMeasuredHeight() - x26Var.getMeasuredHeight()) / 2) + additionalTop;
        x26Var.layout(measuredWidth2, measuredHeight, x26Var.getMeasuredWidth() + measuredWidth2, x26Var.getMeasuredHeight() + measuredHeight);
        tub tubVar = this.U0;
        if (tubVar != null) {
            tubVar.layout(measuredWidth2, measuredHeight, x26Var.getMeasuredWidth() + measuredWidth2, x26Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.S0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        bd1 bd1Var;
        this.J0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((pl.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - pl.M(48.0f);
        Bitmap bitmap = this.x0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - pl.M(48.0f);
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
        this.Q0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.R0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.L0.a;
        this.K0 = f4;
        x26 x26Var = this.T0;
        x26Var.setScaleX(f4);
        x26Var.setScaleY(this.K0);
        x26Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.L0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.L0.b, 1073741824));
        tub tubVar = this.U0;
        if (tubVar != null) {
            tubVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.L0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.L0.b, 1073741824));
            this.U0.setScaleX(this.K0);
            this.U0.setScaleY(this.K0);
        }
        H0();
        this.S0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.W0, i, i2);
        measureChild(this.f1, i, i2);
        gd1 gd1Var = this.T1;
        if (gd1Var != null && (bd1Var = gd1Var.e) != null) {
            bd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.Y0, i, i2);
        measureChild(this.X0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.h2), 1073741824));
        FrameLayout frameLayout = this.V0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), pl.M(12.0f) + pl.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.J0 = false;
        if (pl.M(20.0f) >= 0 && !this.e2 && !this.g2) {
            this.J0 = true;
            l0();
            this.J0 = false;
        }
        if (pl.M(20.0f) < 0) {
            l0();
        }
        s44 s44Var = this.d2;
        if (s44Var != null) {
            measureChild(s44Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.N0;
    }

    public final void p0() {
        dbb dbbVar;
        j64 j64Var = this.M0;
        if (j64Var != null) {
            PointF F0 = F0(j64Var);
            j64 j64Var2 = this.M0;
            boolean z = j64Var2 instanceof dbb;
            x26 x26Var = this.T0;
            if (z) {
                dbb dbbVar2 = new dbb(getContext(), (dbb) this.M0, F0);
                dbbVar2.setDelegate(this);
                x26Var.addView(dbbVar2);
                dbbVar = dbbVar2;
            } else if (j64Var2 instanceof dtb) {
                dtb dtbVar = new dtb(getContext(), (dtb) this.M0, F0);
                dtbVar.setDelegate(this);
                dtbVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                x26Var.addView(dtbVar, j0f.c(-2.0f, -2));
                dbbVar = dtbVar;
            } else {
                dbbVar = null;
            }
            t0(dbbVar);
            v0(dbbVar, true);
        }
        n8 n8Var = this.L1;
        if (n8Var != null && n8Var.isShowing()) {
            this.L1.d(true);
        }
    }

    public final void q0(boolean z) {
        int i;
        int i2;
        if (this.a1 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.f1.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.W0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.V0.setLayerType(i3, null);
        }
    }

    public final boolean r0() {
        if (this.F1) {
            A0(false);
            return true;
        } else if (this.e2) {
            k0(true);
            return true;
        } else if (!this.N0) {
            return false;
        } else {
            v0(null, true);
            return true;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.J0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(u11 u11Var) {
        boolean z = u11Var instanceof o11;
        m38 m38Var = this.f1;
        if (!z && !(u11Var instanceof q11)) {
            m38Var.b(0.05f, 1.0f);
        } else {
            m38Var.b(0.4f, 1.75f);
        }
        m38Var.setDrawCenter(!(u11Var instanceof t11));
        w26 w26Var = this.Q0;
        if (w26Var.getCurrentBrush() instanceof t11) {
            this.e1 = true;
        }
        w26Var.setBrush(u11Var);
        rnb rnbVar = this.E1;
        int i = rnbVar.a;
        rnbVar.a = id8.e(this.J1).c();
        rnbVar.c = this.g1.get();
        w0(rnbVar, Integer.valueOf(i));
        this.R0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurredBackgroundDrawableForTools(hm0 hm0Var) {
        hm0Var.r(pl.M(4.0f));
        this.a2 = hm0Var;
    }

    public void setDrawShadow(boolean z) {
        this.Q1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.a1 == 0) {
            this.f1.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.O1 = runnable;
    }

    @Override
    public final void t() {
        x16 x16Var;
        if (!this.f2 && !this.e2) {
            h0(true);
            return;
        }
        boolean z = this.e2;
        if (z && (x16Var = ((ri8) this).n2.L1) != null) {
            x16Var.e = true;
        }
        B0(!z ? 1 : 0);
        if (z) {
            j64 j64Var = this.M0;
            if (j64Var instanceof dtb) {
                pl.G3(((dtb) j64Var).getEditText());
            }
        }
    }

    public final void t0(j64 j64Var) {
        if (j64Var == null) {
            return;
        }
        this.z0.b(j64Var.getUUID(), new o26(this, j64Var, (byte) 0));
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = pl.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.T0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) xq8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(j64 j64Var) {
        j64 j64Var2 = this.M0;
        if (j64Var == j64Var2 && j64Var2 != null) {
            j64Var2.l(j64Var2.o0, false);
            this.M0 = null;
            if (j64Var instanceof dtb) {
                ValueAnimator valueAnimator = this.d1;
                if (valueAnimator != null && this.b1 != 0) {
                    valueAnimator.cancel();
                }
                G0(0);
            }
        }
        this.T0.removeView(j64Var);
        if (j64Var != null) {
            UUID uuid = j64Var.getUUID();
            qgc qgcVar = this.z0;
            qgcVar.b.remove(uuid);
            qgcVar.c.remove(uuid);
            pl.e3(new pub(qgcVar, (byte) 18));
        }
        m38 m38Var = this.f1;
        or3 or3Var = this.g1;
        m38Var.setValueOverride(or3Var);
        m38Var.setShowPreview(true);
        float f = or3Var.get();
        rnb rnbVar = this.E1;
        rnbVar.c = f;
        w0(rnbVar, null);
    }

    @Override
    public final void updateColors() {
        this.I1.setColor(-15132391);
    }

    @Override
    public final int[] v(j64 j64Var) {
        return j0(j64Var);
    }

    public final boolean v0(j64 j64Var, boolean z) {
        d36 d36Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = j64Var instanceof dtb;
        if (z3 && ((i2 = this.b1) != -1 ? i2 != 2 : this.a1 != 2)) {
            ValueAnimator valueAnimator = this.d1;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.F1) {
                A0(false);
            }
            G0(2);
        }
        if (z3 && z) {
            dtb dtbVar = (dtb) j64Var;
            int gravity = dtbVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            s18 s18Var = this.o1;
            s18Var.setAlignment(i);
            s18Var.setTypeface(dtbVar.getTypeface().a);
            s18Var.e(dtbVar.getType(), true);
            this.X0.invalidate();
        }
        j64 j64Var2 = this.M0;
        if (j64Var2 != null) {
            if (j64Var2 == j64Var) {
                boolean z4 = this.N0;
                if (!z4 && (j64Var2 instanceof ld1) && !j64Var.f0) {
                    i0();
                    return true;
                } else if (!z4) {
                    int[] j0 = j0(j64Var2);
                    C0(new o26(this, j64Var2, (byte) 2), this, 51, j0[0], j0[1] - pl.M(32.0f));
                    return true;
                } else {
                    if (j64Var2 instanceof dtb) {
                        pl.G3(((dtb) j64Var2).getFocusedView());
                        k0(false);
                    }
                    return true;
                }
            }
            d36Var = this;
            j64Var2.l(j64Var2.o0, false);
            j64 j64Var3 = d36Var.M0;
            if (j64Var3 instanceof dtb) {
                ((dtb) j64Var3).r();
                if (!z3) {
                    d36Var.N0 = false;
                    pl.v1(((dtb) d36Var.M0).getFocusedView());
                    d36Var.k0(false);
                }
            }
            z2 = true;
        } else {
            d36Var = this;
            z2 = false;
        }
        j64 j64Var4 = d36Var.M0;
        d36Var.M0 = j64Var;
        if ((j64Var4 instanceof dtb) && TextUtils.isEmpty(((dtb) j64Var4).getText()) && !(j64Var4 instanceof ld1)) {
            d36Var.u0(j64Var4);
        }
        j64 j64Var5 = d36Var.M0;
        or3 or3Var = d36Var.g1;
        rnb rnbVar = d36Var.E1;
        m38 m38Var = d36Var.f1;
        if (j64Var5 != null) {
            b6 b6Var = d36Var.S0;
            j64Var5.o0 = b6Var;
            j64Var5.l(b6Var, true);
            d36Var.T0.bringChildToFront(d36Var.M0);
            j64 j64Var6 = d36Var.M0;
            if (j64Var6 instanceof dtb) {
                dtb dtbVar2 = (dtb) j64Var6;
                dtbVar2.B0 = false;
                dtbVar2.getSwatch().c = rnbVar.c;
                d36Var.w0(dtbVar2.getSwatch(), null);
                d36Var.setTextWeightRange(dtbVar2);
                m38Var.setValueOverride(new q26(dtbVar2, (int) (d36Var.L0.a / 9.0f), (byte) 0));
                m38Var.setShowPreview(false);
                return true;
            }
            m38Var.setValueOverride(or3Var);
            m38Var.setShowPreview(true);
            rnbVar.c = or3Var.get();
            d36Var.w0(rnbVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = d36Var.d1;
        if (valueAnimator2 != null && d36Var.b1 != 0) {
            valueAnimator2.cancel();
        }
        if (d36Var.F1) {
            d36Var.A0(false);
        }
        d36Var.G0(0);
        m38Var.setValueOverride(or3Var);
        m38Var.setShowPreview(true);
        rnbVar.c = or3Var.get();
        d36Var.w0(rnbVar, null);
        return z2;
    }

    @Override
    public final id8 w() {
        return id8.e(this.J1);
    }

    public final void w0(rnb rnbVar, Integer num) {
        rnb rnbVar2 = this.E1;
        if (rnbVar2 != rnbVar) {
            rnbVar2.a = rnbVar.a;
            rnbVar2.b = rnbVar.b;
            rnbVar2.c = rnbVar.c;
            int i = this.J1;
            id8.e(i).h(rnbVar.a, true);
            id8.e(i).j(rnbVar.c);
        }
        int i2 = rnbVar.a;
        w26 w26Var = this.Q0;
        w26Var.setColor(i2);
        w26Var.setBrushSize(rnbVar.c);
        int i3 = rnbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new i54(this, num, i3, (byte) 1));
            duration.start();
        } else {
            z26 z26Var = this.W0;
            if (z26Var != null) {
                z26Var.invalidate();
            }
        }
        j64 j64Var = this.M0;
        if ((j64Var instanceof dtb) && !this.S1) {
            ((dtb) j64Var).setSwatch(new rnb(rnbVar.b, rnbVar.c, rnbVar.a));
        }
    }

    public final void x0(float f) {
        this.w0 = f;
        this.V0.setTranslationY(-f);
        this.W0.setTranslationY(f);
    }

    @Override
    public final void z() {
        C0(new h26(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0(float f, float f2, float f3, float f4, float f5) {
        View view;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        this.C0 = f;
        this.H0 = f4;
        this.I0 = f5;
        this.D0 = f2;
        this.E0 = f3;
        this.F0 = f2;
        float f13 = f3 + 0.0f;
        this.G0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.T0;
            } else if (i == 1) {
                view = this.S0;
            } else if (i == 2) {
                view = this.Q0;
            } else {
                view = this.R0;
            }
            os6 os6Var = this.B0;
            if (os6Var != null) {
                float f14 = os6Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = os6Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (os6Var.e * f11)), f5 / ((int) (os6Var.f * f12)));
                    f7 = f14 * max;
                    float C = wub.C(os6Var.a, measuredWidth, f, max);
                    float f15 = os6Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (os6Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = os6Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.K0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.h2) / 2.0f) + f9;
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
        H0();
        invalidate();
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
