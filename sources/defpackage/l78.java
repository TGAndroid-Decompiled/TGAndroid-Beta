package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
public abstract class l78 extends pya implements u58, c74, p58, nya, unb {
    public int A0;
    public final boolean A1;
    public float B0;
    public boolean B1;
    public ValueAnimator C0;
    public hf9 C1;
    public boolean D0;
    public te9 D1;
    public final o78 E0;
    public float E1;
    public final zd3 F0;
    public boolean F1;
    public final int G0;
    public boolean G1;
    public BigInteger H0;
    public an0 H1;
    public TextView I0;
    public final v10 I1;
    public TextView J0;
    public final nnb J1;
    public TextView K0;
    public boolean K1;
    public final v58 L0;
    public ObjectAnimator L1;
    public final r58 M0;
    public boolean M1;
    public final d68 N0;
    public final qd1 N1;
    public final ImageView O0;
    public final hkb O1;
    public final LinearLayout P0;
    public final gm3 P1;
    public final TextView Q0;
    public final float[] Q1;
    public final TextView R0;
    public a78 R1;
    public final TextView S0;
    public boolean S1;
    public final TextView T0;
    public boolean T1;
    public final Paint U0;
    public boolean U1;
    public final Paint V0;
    public final int[] V1;
    public float W0;
    public n54 W1;
    public boolean X0;
    public boolean X1;
    public l1b Y0;
    public boolean Y1;
    public final v68 Z0;
    public boolean Z1;
    public final Paint a1;
    public int a2;
    public final h58 b0;
    public final Paint b1;
    public boolean b2;
    public final m58 c0;
    public final Paint c1;
    public int c2;
    public final Bitmap d0;
    public final vsb d1;
    public int d2;
    public final ylc e0;
    public boolean e1;
    public int e2;
    public final xr3 f0;
    public l1b f1;
    public boolean f2;
    public final ov6 g0;
    public float g1;
    public boolean h0;
    public final Paint h1;
    public jya i0;
    public final int i1;
    public boolean j0;
    public final rr5 j1;
    public e74 k0;
    public o8 k1;
    public boolean l0;
    public k78 l1;
    public int m0;
    public Rect m1;
    public boolean n0;
    public Runnable n1;
    public final boolean o0;
    public Runnable o1;
    public final g78 p0;
    public final wnb p1;
    public final wb q0;
    public AnimatorSet q1;
    public final u68 r0;
    public final w68 r1;
    public final h78 s0;
    public hkb s1;
    public final u68 t0;
    public ArrayList t1;
    public final t68 u0;
    public int u1;
    public final u68 v0;
    public int v1;
    public final FrameLayout w0;
    public dp2 w1;
    public h7 x0;
    public final boolean x1;
    public final View y0;
    public final File y1;
    public int z0;
    public final boolean z1;

    public l78(Context context, boolean z, File file, boolean z2, boolean z3, wnb wnbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, hkb hkbVar, int i3, int i4, ov6 ov6Var, an0 an0Var, n83 n83Var, v10 v10Var, nnb nnbVar) {
        super(context, activity);
        v78 v78Var;
        an0 an0Var2;
        this.z0 = 0;
        this.A0 = -1;
        final bnb bnbVar = (bnb) this;
        zd3 zd3Var = new zd3(bnbVar);
        this.F0 = zd3Var;
        Paint paint = new Paint(1);
        this.U0 = paint;
        Paint paint2 = new Paint(1);
        this.V0 = paint2;
        this.a1 = new Paint(1);
        this.b1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.c1 = paint3;
        vsb vsbVar = new vsb(1.0f, 0.016773745f, -1);
        this.d1 = vsbVar;
        this.h1 = new Paint(1);
        gm3 gm3Var = new gm3(bnbVar, (byte) 25);
        this.P1 = gm3Var;
        this.Q1 = new float[2];
        this.T1 = false;
        this.V1 = new int[2];
        new ke7(bnbVar, (byte) 4);
        setDelegate(this);
        this.H1 = an0Var;
        this.I1 = v10Var;
        this.x1 = z;
        this.y1 = file;
        this.z1 = z2;
        this.A1 = z3;
        this.p1 = wnbVar;
        this.u1 = i3;
        this.v1 = i4;
        this.J1 = nnbVar;
        this.i1 = i;
        if (z2 && !z3 && hkbVar != null && hkbVar.L != null && !hkbVar.v()) {
            this.O1 = hkbVar;
            File file2 = hkbVar.L;
            qd1 qd1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new qd1(file2, gm3Var) : null;
            this.N1 = qd1Var;
            if (qd1Var != null) {
                qd1Var.d = new i68(bnbVar, (byte) 0);
            }
        }
        rr5 rr5Var = new rr5(n83Var);
        this.j1 = rr5Var;
        this.g0 = ov6Var;
        this.o0 = context instanceof BubbleActivity;
        hh8 e = hh8.e(i);
        e.i(0, true);
        vsbVar.a = e.c();
        vsbVar.c = e.i;
        xr3 xr3Var = new xr3("Paint", true);
        this.f0 = xr3Var;
        this.d0 = bitmap;
        this.G0 = i2;
        ylc ylcVar = new ylc();
        this.e0 = ylcVar;
        ylcVar.a = new rq6(bnbVar, (byte) 28);
        View view = new View(context);
        this.y0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        v78 v78Var2 = new v78(getPaintingSize(), null, i2, an0Var);
        if (hkbVar == null || !hkbVar.u) {
            v78Var = v78Var2;
            an0Var2 = an0Var;
        } else {
            v78Var = v78Var2;
            an0Var2 = null;
        }
        g78 g78Var = new g78(bnbVar, context, v78Var, bitmap, bitmap2, an0Var2);
        this.p0 = g78Var;
        g78Var.setDelegate(new en4(bnbVar, (byte) 18));
        g78Var.setUndoStore(ylcVar);
        g78Var.setQueue(xr3Var);
        g78Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, bnbVar);
        this.q0 = wbVar;
        wbVar.setVisibility(4);
        h78 h78Var = new h78(bnbVar, context, new pr4(bnbVar, (byte) 22));
        this.s0 = h78Var;
        this.s1 = hkbVar;
        this.t1 = arrayList;
        if (this.u1 > 0 && this.v1 > 0) {
            B0();
        }
        h78Var.setVisibility(4);
        this.r0 = new u68(bnbVar, context, (byte) 1);
        u68 u68Var = new u68(bnbVar, context, (byte) 2);
        this.t0 = u68Var;
        u68Var.setPadding(bm.M(4.0f), bm.M(12.0f), bm.M(4.0f), bm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        u68Var.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(u68Var, n6f.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.O0 = imageView;
        imageView.setImageResource(2131232561);
        imageView.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        imageView.setBackground(p0c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                bnb bnbVar2 = bnbVar;
                switch (b) {
                    case 0:
                        if (bnbVar2.e1) {
                            bnbVar2.C0(false);
                            return;
                        } else if (bnbVar2.X1) {
                            bnbVar2.m0(true);
                            return;
                        } else if (bnbVar2.l0) {
                            bnbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = bnbVar2.o1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            return;
                        }
                        bnbVar2.e0.c();
                        return;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        return;
                    default:
                        bnbVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        u68Var.addView(imageView, n6f.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(p0c.d0(822083583, 7, -1));
        linearLayout.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.Q0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131746860, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232562);
        linearLayout.addView(imageView2, n6f.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, n6f.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new f20((byte) 13));
        u68Var.addView(linearLayout, n6f.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.R0 = textView2;
        textView2.setBackground(p0c.d0(822083583, 7, -1));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setText(wi6.M0(2131746872, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                bnb bnbVar2 = bnbVar;
                switch (b) {
                    case 0:
                        if (bnbVar2.e1) {
                            bnbVar2.C0(false);
                            return;
                        } else if (bnbVar2.X1) {
                            bnbVar2.m0(true);
                            return;
                        } else if (bnbVar2.l0) {
                            bnbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = bnbVar2.o1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            return;
                        }
                        bnbVar2.e0.c();
                        return;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        return;
                    default:
                        bnbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        u68Var.addView(textView2, n6f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.S0 = textView3;
        textView3.setBackground(p0c.d0(822083583, 7, -1));
        textView3.setText(wi6.M0(2131752057, null));
        textView3.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                bnb bnbVar2 = bnbVar;
                switch (b) {
                    case 0:
                        if (bnbVar2.e1) {
                            bnbVar2.C0(false);
                            return;
                        } else if (bnbVar2.X1) {
                            bnbVar2.m0(true);
                            return;
                        } else if (bnbVar2.l0) {
                            bnbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = bnbVar2.o1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            return;
                        }
                        bnbVar2.e0.c();
                        return;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        return;
                    default:
                        bnbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        u68Var.addView(textView3, n6f.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.T0 = textView4;
        textView4.setBackground(p0c.d0(822083583, 7, -1));
        textView4.setText(wi6.M0(2131751310, null));
        textView4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                bnb bnbVar2 = bnbVar;
                switch (b) {
                    case 0:
                        if (bnbVar2.e1) {
                            bnbVar2.C0(false);
                            return;
                        } else if (bnbVar2.X1) {
                            bnbVar2.m0(true);
                            return;
                        } else if (bnbVar2.l0) {
                            bnbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = bnbVar2.o1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            return;
                        }
                        bnbVar2.e0.c();
                        return;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        return;
                    default:
                        bnbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        u68Var.addView(textView4, n6f.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        t68 t68Var = new t68(bnbVar, context, e);
        this.u0 = t68Var;
        t68Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), 0);
        t68Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(t68Var, n6f.e(-1, 104, 80));
        v58 v58Var = new v58(context, (hkbVar == null || hkbVar.v() || hkbVar.u || an0Var == null) ? false : true);
        this.L0 = v58Var;
        v58Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        v58Var.setDelegate(this);
        v58Var.setSelectedIndex(1);
        t68Var.addView(v58Var, n6f.c(48.0f, -1));
        r58 r58Var = new r58(context);
        this.M0 = r58Var;
        r58Var.setPadding(bm.M(16.0f), 0, bm.M(8.0f), 0);
        r58Var.setVisibility(8);
        r58Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                bnb bnbVar2 = bnbVar;
                switch (b) {
                    case 0:
                        vsb vsbVar2 = bnbVar2.d1;
                        bnbVar2.z0(vsbVar2);
                        hh8.e(i5).j(vsbVar2.c);
                        return;
                    default:
                        bnbVar2.M0.setTypeface(hh8.e(i5).j);
                        return;
                }
            }
        });
        r58Var.setAlignment(hh8.e(i).g);
        t68Var.addView(r58Var, n6f.c(48.0f, -1));
        u68 u68Var2 = new u68(bnbVar, context);
        this.v0 = u68Var2;
        addView(u68Var2, n6f.c(-1.0f, -1));
        d68 d68Var = new d68(context);
        this.N0 = d68Var;
        d68Var.setVisibility(8);
        d68Var.setOnItemClickListener(new wk4(bnbVar, (byte) 16));
        r58Var.setTypefaceListView(d68Var);
        u68Var2.addView(d68Var, n6f.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(p0c.u0(p0c.A8, rr5Var));
        v68 v68Var = new v68(bnbVar, context);
        this.Z0 = v68Var;
        v68Var.setVisibility(8);
        v68Var.setColorPalette(hh8.e(i));
        v68Var.setColorListener(new dx(bnbVar, (byte) 11));
        t68Var.addView(v68Var, n6f.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        h58 h58Var = new h58(context);
        this.b0 = h58Var;
        h58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        h58Var.setBackground(p0c.d0(1090519039, 1, -1));
        t68Var.addView(h58Var, n6f.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        h58Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                bnb bnbVar2 = bnbVar;
                switch (b) {
                    case 0:
                        if (bnbVar2.e1) {
                            bnbVar2.C0(false);
                            return;
                        } else if (bnbVar2.X1) {
                            bnbVar2.m0(true);
                            return;
                        } else if (bnbVar2.l0) {
                            bnbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = bnbVar2.o1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        g78 g78Var2 = bnbVar2.p0;
                        if (g78Var2 != null && (g78Var2.getCurrentBrush() instanceof a21)) {
                            g78Var2.b();
                            bnbVar2.L0.setSelectedIndex(1);
                            bnbVar2.s((b21) b21.a.get(0));
                            return;
                        }
                        bnbVar2.e0.c();
                        return;
                    case 2:
                        g78 g78Var3 = bnbVar2.p0;
                        ylc ylcVar2 = bnbVar2.e0;
                        if (ylcVar2.a()) {
                            if (g78Var3 != null && (g78Var3.getCurrentBrush() instanceof a21)) {
                                g78Var3.b();
                                bnbVar2.L0.setSelectedIndex(1);
                                bnbVar2.s((b21) b21.a.get(0));
                            }
                            if (g78Var3 != null) {
                                g78Var3.a();
                            }
                            ylcVar2.c.clear();
                            ylcVar2.b.clear();
                            bm.g3(new eyb(ylcVar2, (byte) 23));
                            bnbVar2.s0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        e74 e74Var = bnbVar2.k0;
                        if (e74Var instanceof hyb) {
                            bm.x1(((hyb) e74Var).getFocusedView());
                        }
                        if (bnbVar2.X1) {
                            bnbVar2.m0(false);
                        }
                        bnbVar2.v0(bnbVar2.k0);
                        bnbVar2.x0(null, true);
                        return;
                    default:
                        bnbVar2.x0(null, true);
                        return;
                }
            }
        });
        m58 m58Var = new m58(context);
        this.c0 = m58Var;
        m58Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        m58Var.setBackground(p0c.d0(1090519039, 1, -1));
        m58Var.setOnClickListener(new p25(bnbVar, context, e, (byte) 12));
        t68Var.addView(m58Var, n6f.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        o78 o78Var = new o78(context);
        this.E0 = o78Var;
        o78Var.setColorSwatch(vsbVar);
        o78Var.setRenderView(g78Var);
        o78Var.setValueOverride(zd3Var);
        vsbVar.c = zd3Var.get();
        o78Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                bnb bnbVar2 = bnbVar;
                switch (b) {
                    case 0:
                        vsb vsbVar2 = bnbVar2.d1;
                        bnbVar2.z0(vsbVar2);
                        hh8.e(i5).j(vsbVar2.c);
                        return;
                    default:
                        bnbVar2.M0.setTypeface(hh8.e(i5).j);
                        return;
                }
            }
        });
        addView(o78Var, n6f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w0 = frameLayout;
        addView(frameLayout, n6f.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(bm.M(2.0f));
        y0(vsbVar, null, false);
        s((b21) b21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = bm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), bm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.r1 = new w68(bnbVar, wnbVar, new w85(bnbVar, wnbVar, (byte) 20));
        b04.y1 = 1;
    }

    public static void A0(hyb hybVar, int i) {
        int i2;
        hybVar.setAlign(i);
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
        hybVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = wi6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        hybVar.getEditText().setTextAlignment(i3);
    }

    public ViewGroup getBarView() {
        if (this.z0 == 2) {
            return this.M0;
        }
        return this.L0;
    }

    private int getFrameRotation() {
        int i = this.G0;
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

    private jya getPaintingSize() {
        jya jyaVar = this.i0;
        if (jyaVar != null) {
            return jyaVar;
        }
        jya jyaVar2 = new jya(1080.0f, 1920.0f);
        this.i0 = jyaVar2;
        return jyaVar2;
    }

    public static boolean o0(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeSticker) || (documentAttribute instanceof TLRPC.TL_documentAttributeCustomEmoji) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    if (!"video/webm".equals(document.mime_type) && !"video/mp4".equals(document.mime_type)) {
                        return false;
                    } else {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            h78 h78Var = this.s0;
            if (i < h78Var.getChildCount()) {
                View childAt = h78Var.getChildAt(i);
                if (childAt instanceof rfb) {
                    ImageReceiver imageReceiver = ((rfb) childAt).z0;
                    cd9 x = imageReceiver.x();
                    fn l = imageReceiver.l();
                    boolean z2 = !z;
                    imageReceiver.v0 = z2;
                    imageReceiver.u0 = z2;
                    if (x != null) {
                        if (z) {
                            x.stop();
                        } else {
                            x.start();
                        }
                    } else if (l != null) {
                        l.E = z;
                        if (z) {
                            l.x(false);
                            l.stop();
                        } else {
                            l.start();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setNewColor(int i) {
        vsb vsbVar = this.d1;
        int i2 = vsbVar.a;
        vsbVar.a = i;
        y0(vsbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new co(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.m0 = i;
        e74 e74Var = this.k0;
        if (e74Var instanceof hyb) {
            ((hyb) e74Var).setType(i);
        }
        hh8 e = hh8.e(this.i1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.M0.e(i, true);
    }

    public void setTextWeightRange(e74 e74Var) {
        boolean z = e74Var instanceof vd1;
        o78 o78Var = this.E0;
        if (z) {
            o78Var.b(0.3f, 1.1f);
        } else {
            o78Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.x0 = h7Var;
        h7Var.setClipToPadding(false);
        this.x0.setOrientation(0);
        this.u0.addView(this.x0, n6f.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.I0 = textView;
        textView.setText(wi6.M0(2131746870, null).toUpperCase());
        TextView textView2 = this.I0;
        int i = p0c.c6;
        rr5 rr5Var = this.j1;
        r1c.R(textView2, p0c.d0(p0c.u0(i, rr5Var), 7, -1), null, r1c.M(i), rr5Var);
        this.I0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.I0.setTextColor(-1);
        this.I0.setTextSize(1, 14.0f);
        this.I0.setGravity(1);
        this.I0.setTypeface(bm.o());
        this.I0.setSingleLine();
        this.I0.setOnClickListener(new View.OnClickListener(this) {
            public final l78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l78 l78Var = this.b;
                switch (b) {
                    case 0:
                        l78Var.t0();
                        return;
                    case 1:
                        l78Var.L0(2);
                        if (!(l78Var.k0 instanceof hyb)) {
                            l78Var.S1 = true;
                            l78Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (l78Var.l0) {
                            l78Var.x0(null, true);
                            return;
                        } else {
                            l78Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.x0.addView(this.I0, n6f.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.J0 = textView3;
        textView3.setText(wi6.M0(2131746869, null).toUpperCase());
        r1c.R(this.J0, p0c.d0(p0c.u0(i, rr5Var), 7, -1), null, r1c.M(i), rr5Var);
        this.J0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.J0.setOnClickListener(new View.OnClickListener(this) {
            public final l78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l78 l78Var = this.b;
                switch (b) {
                    case 0:
                        l78Var.t0();
                        return;
                    case 1:
                        l78Var.L0(2);
                        if (!(l78Var.k0 instanceof hyb)) {
                            l78Var.S1 = true;
                            l78Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (l78Var.l0) {
                            l78Var.x0(null, true);
                            return;
                        } else {
                            l78Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.J0.setTextColor(-1);
        this.J0.setTextSize(1, 14.0f);
        this.J0.setGravity(1);
        this.J0.setTypeface(bm.o());
        this.J0.setAlpha(0.6f);
        this.J0.setSingleLine();
        this.x0.addView(this.J0, n6f.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.K0 = textView4;
        textView4.setText(wi6.M0(2131746868, null).toUpperCase());
        r1c.R(this.K0, p0c.d0(p0c.u0(i, rr5Var), 7, -1), null, r1c.M(i), rr5Var);
        this.K0.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        this.K0.setTextColor(-1);
        this.K0.setTextSize(1, 14.0f);
        this.K0.setGravity(1);
        this.K0.setTypeface(bm.o());
        this.K0.setAlpha(0.6f);
        this.K0.setSingleLine();
        this.K0.setOnClickListener(new View.OnClickListener(this) {
            public final l78 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l78 l78Var = this.b;
                switch (b) {
                    case 0:
                        l78Var.t0();
                        return;
                    case 1:
                        l78Var.L0(2);
                        if (!(l78Var.k0 instanceof hyb)) {
                            l78Var.S1 = true;
                            l78Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (l78Var.l0) {
                            l78Var.x0(null, true);
                            return;
                        } else {
                            l78Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.x0.addView(this.K0, n6f.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(e74 e74Var) {
        I0(false);
        G0(e74Var);
    }

    public final void B0() {
        int i;
        dsc dscVar;
        float f;
        e74 e74Var;
        e74 e74Var2;
        py3[] py3VarArr;
        e74 e74Var3;
        ArrayList arrayList = this.t1;
        if (arrayList != null) {
            hkb hkbVar = this.s1;
            this.s1 = null;
            this.t1 = null;
            int size = arrayList.size();
            boolean z = false;
            vd1 vd1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.s0;
                if (i2 < size) {
                    dsc dscVar2 = (dsc) arrayList.get(i2);
                    byte b = dscVar2.a;
                    if (b == 11) {
                        if (vd1Var != null) {
                            vd1Var.u(dscVar2.V, dscVar2.W, dscVar2.j, dscVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            vd1 Y = Y();
                            Y.setType(dscVar2.b);
                            Y.setTypeface(dscVar2.n);
                            Y.setBaseFontSize(dscVar2.m);
                            A0(Y, dscVar2.p);
                            vsb swatch = Y.getSwatch();
                            swatch.a = dscVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(dscVar2.V, dscVar2.W, dscVar2.j, dscVar2.X);
                            f = 1.0f;
                            i = i2;
                            vd1Var = Y;
                            e74Var3 = Y;
                            dscVar = dscVar2;
                            e74Var = e74Var3;
                        }
                    } else if (b == 0) {
                        d78 e0 = e0(dscVar2.C, dscVar2.B);
                        if ((dscVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = dscVar2.q;
                        layoutParams.height = dscVar2.r;
                        f = 1.0f;
                        i = i2;
                        e74Var3 = e0;
                        dscVar = dscVar2;
                        e74Var = e74Var3;
                    } else {
                        if (b == 1) {
                            hyb f0 = f0(z);
                            f0.setType(dscVar2.b);
                            f0.setTypeface(dscVar2.n);
                            f0.setBaseFontSize(dscVar2.m);
                            SpannableString spannableString = new SpannableString(dscVar2.j);
                            ArrayList arrayList2 = dscVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                csc cscVar = (csc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                bn bnVar = new bn(cscVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = cscVar.offset;
                                spannableString.setSpan(bnVar, i4, cscVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = sy3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (py3VarArr = (py3[]) ((Spanned) m).getSpans(0, m.length(), py3.class)) != null) {
                                for (py3 py3Var : py3VarArr) {
                                    py3Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, dscVar2.p);
                            vsb swatch2 = f0.getSwatch();
                            swatch2.a = dscVar2.l;
                            f0.setSwatch(swatch2);
                            e74Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                dk8 b0 = b0(dscVar2.j, false);
                                b0.J0 = dscVar2.u;
                                b0.D0 = false;
                                if ((dscVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((dscVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = dscVar2.q;
                                layoutParams2.height = dscVar2.r;
                                e74Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = hkbVar.v;
                                boolean z2 = hkbVar.K;
                                this.S1 = true;
                                f = 1.0f;
                                dscVar = dscVar2;
                                e74 c78Var = new c78(this, getContext(), V(), arrayList5, this.H1, z2, this.I1);
                                c78Var.setDelegate(this);
                                r15.addView(c78Var);
                                W();
                                if (dscVar.q > 0 && dscVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = c78Var.getLayoutParams();
                                    layoutParams3.width = dscVar.q;
                                    layoutParams3.height = dscVar.r;
                                }
                                e74Var = c78Var;
                            } else {
                                dscVar = dscVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    bl6 a0 = a0(dscVar.O, dscVar.N);
                                    int i5 = dscVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(dscVar.b);
                                    e74Var = a0;
                                } else {
                                    if (b == 8) {
                                        fbd fbdVar = dscVar.P;
                                        if (fbdVar != null) {
                                            ibd g0 = g0(fbdVar);
                                            int i6 = dscVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(dscVar.b);
                                            e74Var = g0;
                                        }
                                    } else if (b == 7) {
                                        xd6 Z = Z(dscVar.a0);
                                        md6 md6Var = Z.s0;
                                        int i7 = dscVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = md6Var.e();
                                        int i8 = md6Var.h;
                                        int i9 = md6Var.f;
                                        if (e) {
                                            md6Var.setPreviewType(dscVar.b);
                                        }
                                        byte b2 = dscVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            md6Var.d();
                                            dscVar.q = ((int) Math.ceil(md6Var.b0)) + i9 + i9;
                                            dscVar.r = ((int) Math.ceil(md6Var.c0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.v1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            e74Var = Z;
                                        }
                                    } else if (b == 4) {
                                        te9 c0 = c0(false);
                                        c0.s(vf9.d(dscVar.N.reaction), false);
                                        if (dscVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        e74Var = c0;
                                        if (dscVar.N.dark) {
                                            c0.q(false);
                                            e74Var = c0;
                                        }
                                    } else if (b == 5 && hkbVar.o0 != null) {
                                        k0a d0 = d0(hkbVar.p0, false);
                                        xnb xnbVar = ((bnb) this).h2;
                                        nnb nnbVar = xnbVar.Y0;
                                        if (nnbVar != null) {
                                            nnbVar.x = d0;
                                            ctc ctcVar = nnbVar.y;
                                            if (ctcVar != null) {
                                                ctcVar.z0(d0.w0);
                                            }
                                        }
                                        onb onbVar = xnbVar.d1;
                                        if (onbVar != null) {
                                            onbVar.setHasRoundVideo(true);
                                        }
                                        e74Var = d0;
                                        if ((dscVar.b & 2) != 0) {
                                            boolean z3 = !d0.t0;
                                            d0.t0 = z3;
                                            d0.u0.g(z3, true);
                                            d0.invalidate();
                                            e74Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        dscVar = dscVar2;
                        f = 1.0f;
                        e74Var = e74Var2;
                    }
                    e74Var.setX((dscVar.c * this.u1) - (((f - dscVar.v) * dscVar.q) / 2.0f));
                    e74Var.setY((dscVar.d * this.v1) - (((f - dscVar.v) * dscVar.r) / 2.0f));
                    e74Var.setPosition(new PointF((dscVar.q / 2.0f) + e74Var.getX(), (dscVar.r / 2.0f) + e74Var.getY()));
                    e74Var.setScale(dscVar.v);
                    e74Var.setRotation((float) (((-dscVar.e) / 3.141592653589793d) * 180.0d));
                    i2 = i + 1;
                    z = false;
                } else {
                    r15.setVisibility(z ? 1 : 0);
                    return;
                }
            }
        }
    }

    public final void C0(final boolean z) {
        float f;
        boolean z2;
        if (this.e1 != z) {
            this.e1 = z;
            l1b l1bVar = this.f1;
            if (l1bVar != null) {
                l1bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            l1b l1bVar2 = new l1b(new to4(f));
            this.f1 = l1bVar2;
            m1b m1bVar = new m1b();
            if (!z) {
                f2 = 0.0f;
            }
            m1bVar.i = f2;
            m1bVar.b(1250.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            if (!this.r1.c() && this.a2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.u0.getTranslationY();
            final float alpha = this.c0.getAlpha();
            final ViewGroup barView = getBarView();
            this.f1.b(new sv3() {
                @Override
                public final void a(l1b l1bVar3, float f3, float f4) {
                    float f5;
                    int i;
                    l78 l78Var = l78.this;
                    t68 t68Var = l78Var.u0;
                    float f6 = f3 / 1000.0f;
                    l78Var.g1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(l78Var.g1, 0.25f) * bm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(l78Var.g1, 0.25f) / 0.25f));
                    v68 v68Var = l78Var.Z0;
                    float f9 = l78Var.g1;
                    boolean z3 = z;
                    v68Var.J1(z3, f9);
                    m58 m58Var = l78Var.c0;
                    m58Var.setProgress(l78Var.g1);
                    h58 h58Var = l78Var.b0;
                    h58Var.setProgress(l78Var.g1);
                    l78Var.x0.setTranslationY(bm.M(32.0f) * l78Var.g1);
                    AnimatorSet animatorSet = l78Var.q1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = l78Var.g1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        m58Var.setAlpha(bm.V1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        h58Var.setAlpha(bm.V1(f11, f7, f10));
                        float M = bm.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        t68Var.setTranslationY(translationY - (M * i));
                    }
                    t68Var.invalidate();
                    if (viewGroup == l78Var.M0) {
                        l78Var.v0.invalidate();
                    }
                }
            });
            this.f1.a(new h68(this, z, (byte) 0));
            this.f1.h();
            if (z) {
                v68 v68Var = this.Z0;
                v68Var.setVisibility(0);
                v68Var.setSelectedColorIndex(hh8.e(this.i1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        r58 r58Var = this.M0;
        w68 w68Var = this.r1;
        if (i == 1) {
            n54 n54Var = this.W1;
            if (n54Var != null && n54Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            n54 n54Var2 = this.W1;
            wnb wnbVar = this.p1;
            if (n54Var2 != null && n54Var2.d1 != znc.t0) {
                wnbVar.removeView(n54Var2);
                n54Var2 = null;
                this.W1 = null;
            }
            if (n54Var2 == null) {
                n54 n54Var3 = new n54(null, true, false, false, getContext(), false, null, null, true, this.j1, false, false);
                this.W1 = n54Var3;
                n54Var3.w2 = false;
                n54Var3.V0 = true;
                n54Var3.setVisibility(8);
                if (bm.S1()) {
                    this.W1.setForseMultiwindowLayout(true);
                }
                this.W1.setDelegate(new f78(this));
                wnbVar.addView(this.W1);
            }
            this.W1.setVisibility(0);
            this.X1 = true;
            n54 n54Var4 = this.W1;
            if (this.c2 <= 0) {
                if (bm.S1()) {
                    this.c2 = bm.M(150.0f);
                } else {
                    this.c2 = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.d2;
            if (i2 <= 0) {
                if (bm.S1()) {
                    i2 = bm.M(150.0f);
                    this.d2 = i2;
                } else {
                    i2 = pk7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.d2 = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.c2;
            }
            int paddingUnderContainer = wnbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n54Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            n54Var4.setLayoutParams(layoutParams);
            if (!bm.E && !bm.S1()) {
                e74 e74Var = this.k0;
                if (e74Var instanceof hyb) {
                    bm.x1(((hyb) e74Var).getEditText());
                }
            }
            this.a2 = paddingUnderContainer;
            w68Var.a();
            requestLayout();
            i02 emojiButton = r58Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(g02.d, true);
            }
            if (!z) {
                if (this.Y1) {
                    this.b2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a2, 0.0f);
                    ofFloat.addUpdateListener(new e68(this, (byte) 1));
                    ofFloat.addListener(new z68(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            i02 emojiButton2 = r58Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(g02.e, true);
            }
            n54 n54Var5 = this.W1;
            if (n54Var5 != null) {
                this.X1 = false;
                if (bm.D || bm.E) {
                    n54Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.a2 = 0;
                w68Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(xd6 xd6Var) {
        vkb vkbVar = new vkb(getContext(), this.j1, this.J1, new w85(this, xd6Var, (byte) 22));
        if (xd6Var != null) {
            ld6 ld6Var = xd6Var.w0;
            vkbVar.T1 = true;
            bx3 bx3Var = vkbVar.Q1;
            bx3 bx3Var2 = vkbVar.P1;
            if (ld6Var != null) {
                vkbVar.X1 = ld6Var.d;
                vkbVar.Y1 = false;
                bx3Var2.setText(ld6Var.c);
                bx3Var.setText(ld6Var.b);
                vkbVar.d2 = !TextUtils.isEmpty(ld6Var.b);
                vkbVar.e2 = ld6Var.f;
                vkbVar.f2 = ld6Var.e;
            } else {
                bx3Var2.setText("");
                bx3Var.setText("");
                vkbVar.e2 = true;
                vkbVar.f2 = false;
            }
            String M0 = wi6.M0(2131744119, null);
            l61 l61Var = vkbVar.S1;
            l61Var.i(M0, false, true);
            ea4 ea4Var = vkbVar.O1;
            if (ea4Var != null) {
                ea4Var.O(false);
            }
            l61Var.setEnabled(vkbVar.W0(bx3Var2.getText().toString()));
            vkbVar.T1 = false;
        }
        vkbVar.setOnDismissListener(new s68(this, (byte) 1));
        vkbVar.show();
        s0(true);
    }

    public final void F0(bl6 bl6Var, vpc vpcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        u22 u22Var = new u22(getContext(), new b78(this, vpcVar), false, true, false, this.j1);
        u22Var.d3 = new eyf((byte) 22);
        o12 o12Var = u22Var.B2;
        if (bl6Var != null && (messageMedia = bl6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            u22Var.z4 = new double[]{geoPoint.lat, geoPoint._long};
            u22Var.P0 = true;
            o12Var.setVisibility(8);
        } else if (this.x1) {
            u22Var.x4 = this.z1;
            u22Var.y4 = this.y1;
            u22Var.P0 = true;
            o12Var.setVisibility(8);
        } else {
            u22Var.P0 = true;
            o12Var.setVisibility(8);
        }
        u22Var.setOnDismissListener(new s68(this, (byte) 0));
        u22Var.v0();
        u22Var.show();
    }

    public final void G0(e74 e74Var) {
        if (e74Var instanceof pb7) {
            o8 o8Var = this.k1;
            if (o8Var != null && o8Var.isShowing()) {
                this.k1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.V1;
        e74Var.getLocationInWindow(iArr);
        float scaleX = e74Var.getScaleX() * e74Var.getWidth();
        h78 h78Var = this.s0;
        float scaleX2 = h78Var.getScaleX() * scaleX;
        float scaleY = e74Var.getScaleY();
        float scaleY2 = h78Var.getScaleY() * scaleY * e74Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new l68(this, e74Var, (byte) 1), this, 51, i, i2 - bm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, l78 l78Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.k1;
        if (o8Var != null && o8Var.isShowing()) {
            this.k1.d(true);
            return;
        }
        if (this.l1 == null) {
            this.m1 = new Rect();
            k78 k78Var = new k78(this, getContext());
            this.l1 = k78Var;
            k78Var.setAnimationEnabled(true);
            this.l1.setOnTouchListener(new c7(this, (byte) 12));
            this.l1.setDispatchKeyEventListener(new o68(this));
            this.l1.setShownFromBottom(true);
        }
        k78 k78Var2 = this.l1;
        k78Var2.a0 = z;
        k78Var2.d();
        runnable.run();
        if (this.k1 == null) {
            o8 o8Var2 = new o8(this.l1, -2, -2);
            this.k1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.k1.setOutsideTouchable(true);
            this.k1.setClippingEnabled(true);
            this.k1.setInputMethodMode(2);
            this.k1.setSoftInputMode(0);
            this.k1.getContentView().setFocusableInTouchMode(true);
            this.k1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.l1.measure(View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(10000.0f), Integer.MIN_VALUE));
        this.k1.setFocusable(true);
        int measuredWidth = i2 - (this.l1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.l1.getMeasuredHeight();
        this.k1.showAtLocation(l78Var, i, measuredWidth, measuredHeight);
        o8.i(this.l1);
        Drawable mutate = getContext().getResources().getDrawable(2131232596).mutate();
        k78 k78Var3 = this.l1;
        if (z) {
            k78Var3.setBackgroundDrawable(new dn0(new en0(this.H1, k78Var3, 5, false), measuredWidth, measuredHeight, mutate, bm.O(8.3f)));
            return;
        }
        k78Var3.setBackgroundDrawable(mutate);
        this.l1.setBackgroundColor(-14145495);
    }

    public final void I0(boolean z) {
        if (this.F1 != z) {
            if (z || this.C1 != null) {
                this.F1 = z;
                float f = 0.0f;
                if (z) {
                    this.C1.k();
                    this.C1.setVisibility(0);
                    this.C1.setSelectedReaction(this.D1.getCurrentReaction());
                    this.C1.getParent().bringChildToFront(this.C1);
                    this.G1 = true;
                    this.p1.invalidate();
                    float f2 = this.E1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.C1.setTransitionProgress(this.E1);
                    ofFloat.addUpdateListener(new e68(this, (byte) 2));
                    ofFloat.addListener(new xk4((byte) 16, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(a73.g);
                    ofFloat.start();
                    return;
                }
                this.D1 = null;
                if (this.C1.getReactionsWindow() != null) {
                    this.C1.getReactionsWindow().e();
                }
                this.C1.animate().alpha(0.0f).setDuration(150L).setListener(new z68(this, (byte) 0)).start();
            }
        }
    }

    @Override
    public final int J() {
        return this.r1.l - this.p1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        float f;
        if (this.X0 != z) {
            this.X0 = z;
            l1b l1bVar = this.Y0;
            if (l1bVar != null) {
                l1bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            l1b l1bVar2 = new l1b(new to4(f));
            this.Y0 = l1bVar2;
            m1b m1bVar = new m1b();
            if (!z) {
                f2 = 0.0f;
            }
            m1bVar.i = f2;
            m1bVar.b(1250.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            if (z) {
                d68 d68Var = this.N0;
                d68Var.setAlpha(0.0f);
                d68Var.setVisibility(0);
            }
            this.Y0.b(new p20(this, (byte) 8));
            this.Y0.a(new h68(this, z, (byte) 1));
            this.Y0.h();
        }
    }

    public final PointF K0(e74 e74Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            f3 = 200.0f / ov6Var.c;
        }
        float f4 = 0.2f;
        if (e74Var != null) {
            PointF position = e74Var.getPosition();
            float min = Math.min(e74Var.getHeight(), e74Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (ov6Var != null) {
            f5 = 100.0f / ov6Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                h78 h78Var = this.s0;
                if (i2 >= h78Var.getChildCount()) {
                    break;
                }
                View childAt = h78Var.getChildAt(i2);
                if ((childAt instanceof e74) && !(childAt instanceof pb7)) {
                    PointF position2 = ((e74) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        f3 = Math.min(childAt.getHeight(), childAt.getWidth()) * f;
                        z = true;
                    }
                } else {
                    f = f4;
                    f2 = f5;
                }
                i2++;
                f5 = f2;
                f4 = f;
            }
            float f6 = f4;
            float f7 = f5;
            if (!z) {
                break;
            }
            i++;
            V = new PointF(V.x + f3, V.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return V;
    }

    @Override
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > bm.M(50.0f) && this.Y1 && !bm.E && !bm.S1()) {
            if (z) {
                this.d2 = i;
                pk7.d1().edit().putInt("kbd_height_land3", this.d2).commit();
            } else {
                this.c2 = i;
                pk7.d1().edit().putInt("kbd_height", this.c2).commit();
            }
        }
        boolean z4 = this.X1;
        w68 w68Var = this.r1;
        if (z4) {
            if (z) {
                i2 = this.d2;
            } else {
                i2 = this.c2;
            }
            int paddingUnderContainer = this.p1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = bm.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.W1.setLayoutParams(layoutParams);
                this.a2 = layoutParams.height;
                w68Var.a();
                requestLayout();
            }
        }
        if (this.e2 == i && this.f2 == z) {
            return;
        }
        this.e2 = i;
        this.f2 = z;
        boolean z5 = this.Y1;
        e74 e74Var = this.k0;
        if (e74Var instanceof hyb) {
            if (((hyb) e74Var).getEditText().isFocused() && w68Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Y1 = z2;
        } else {
            this.Y1 = false;
            z2 = false;
        }
        if (z2 && this.X1) {
            D0(0);
        }
        if (this.a2 != 0 && !(z3 = this.Y1) && z3 != z5 && !this.X1) {
            this.a2 = 0;
            w68Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.Y1 && this.a2 > 0 && this.b2) {
            this.b2 = false;
        }
        M0();
    }

    public final void L0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.z0 != i && this.A0 != i) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.z0;
            ViewGroup viewGroup3 = this.M0;
            ViewGroup viewGroup4 = this.L0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.A0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.i1;
            hh8 e = hh8.e(i3);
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
            int c = hh8.e(i3).c();
            vsb vsbVar = this.d1;
            vsbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.M1 = z2;
            y0(vsbVar, null, false);
            this.M1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.C0 = duration;
            duration.setInterpolator(a73.f);
            this.C0.addUpdateListener(new hl(this, viewGroup, viewGroup2, (byte) 3));
            this.C0.addListener(new gr1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.C0.start();
        }
    }

    public final void M0() {
        boolean z;
        w68 w68Var = this.r1;
        r58 r58Var = this.M0;
        if (r58Var != null) {
            if (w68Var.c()) {
                r58Var.a(2131231521);
            } else if (this.X1) {
                r58Var.a(2131231513);
            } else {
                r58Var.a(2131232056);
            }
        }
        if (!w68Var.c() && !this.X1) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        bm.S3(1.0f, this.R0, z2, false);
        bm.S3(1.0f, this.O0, z2, false);
        bm.S3(1.0f, this.T0, z, false);
        bm.S3(1.0f, this.S0, z, false);
    }

    public final void N0() {
        float f;
        e74 e74Var;
        ObjectAnimator objectAnimator = this.L1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.p0.getParent();
        if (view == null) {
            return;
        }
        w68 w68Var = this.r1;
        if (((w68Var.c() && !w68Var.d) || this.a2 > 0) && (e74Var = this.k0) != null) {
            f = view.getScaleY() * (-(e74Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.L1 = ofFloat;
        ofFloat.setDuration(350L);
        this.L1.setInterpolator(a73.h);
        this.L1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l78.O0():void");
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new b08(this, view, (byte) 6)).start();
    }

    public final PointF V() {
        h78 h78Var = this.s0;
        int measuredWidth = h78Var.getMeasuredWidth();
        int measuredHeight = h78Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.u1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.v1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        bn[] bnVarArr;
        boolean z = this.z1;
        h78 h78Var = this.s0;
        boolean z2 = true;
        if (!z && !this.B1) {
            int i = 0;
            loop0: while (true) {
                if (i < h78Var.getChildCount()) {
                    View childAt = h78Var.getChildAt(i);
                    boolean z3 = childAt instanceof hyb;
                    int i2 = this.i1;
                    if (z3) {
                        CharSequence text = ((hyb) childAt).getText();
                        if (text instanceof Spanned) {
                            for (bn bnVar : (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) {
                                TLRPC.Document document = bnVar.document;
                                if (document == null) {
                                    document = qm.e(i2, bnVar.getDocumentId());
                                }
                                if (document != null) {
                                    qm.g(i2).e(document);
                                }
                                uf4.I(i2);
                                if (hkb.u(document, uf4.M(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof rfb) {
                        TLRPC.Document sticker = ((rfb) childAt).getSticker();
                        uf4.I(i2);
                        if (hkb.u(sticker, uf4.M(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof k0a) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        }
        for (int i3 = 0; i3 < h78Var.getChildCount(); i3++) {
            View childAt2 = h78Var.getChildAt(i3);
            if (childAt2 instanceof e74) {
                ((e74) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        r1c.X(textView, p0c.y8, this.j1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        textView.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final vd1 Y() {
        jya paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        vd1 vd1Var = new vd1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new vsb(1.0f, this.d1.c, -1));
        float f = paintingSize.a / 9.0f;
        m68 m68Var = new m68(this, (byte) 2);
        vd1Var.y0 = (int) (0.5f * f);
        vd1Var.z0 = (int) (f * 2.0f);
        vd1Var.A0 = m68Var;
        vd1Var.B0 = true;
        vd1Var.setStickyX(2);
        vd1Var.setDelegate(this);
        vd1Var.setMaxWidth(this.u1 - bm.M(32.0f));
        vd1Var.setTypeface(hh8.e(this.i1).j);
        vd1Var.setType(3);
        qd1 qd1Var = this.N1;
        if (qd1Var != null) {
            qd1Var.b(vd1Var);
        } else {
            final gm3 gm3Var = this.P1;
            Objects.requireNonNull(gm3Var);
            vd1Var.setPositionProvider(new rq6(gm3Var, (byte) 29));
            vd1Var.setOnEditing(new cqc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            gm3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            gm3Var.r0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            vd1Var.setOnSeek(new cqc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            gm3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            gm3Var.r0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.s0.addView(vd1Var, n6f.c(-2.0f, -2));
        A0(vd1Var, 1);
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            vd1Var.j(1.0f / ov6Var.c);
            vd1Var.f(-(ov6Var.k + ov6Var.d));
        }
        return vd1Var;
    }

    public final xd6 Z(ld6 ld6Var) {
        int measuredWidth;
        int i;
        this.S1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        h78 h78Var = this.s0;
        if (h78Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.u1;
        } else {
            measuredWidth = h78Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        xd6 xd6Var = new xd6(getContext(), K0, this.i1, ld6Var, f / 360.0f, M);
        if (K0.x == h78Var.getMeasuredWidth() / 2.0f) {
            xd6Var.setStickyX(2);
        }
        if (K0.y == h78Var.getMeasuredHeight() / 2.0f) {
            xd6Var.setStickyY(2);
        }
        vsb vsbVar = this.d1;
        if (vsbVar != null && (i = vsbVar.a) != -47814) {
            xd6Var.setColor(i);
        }
        xd6Var.setDelegate(this);
        xd6Var.setMaxWidth(M);
        h78Var.addView(xd6Var, n6f.c(-2.0f, -2));
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            xd6Var.j(1.0f / ov6Var.c);
            xd6Var.f(-(ov6Var.k + ov6Var.d));
        }
        return xd6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final bl6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.S1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        h78 h78Var = this.s0;
        if (h78Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.u1;
        } else {
            measuredWidth = h78Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        bl6 bl6Var = new bl6(getContext(), K0, this.i1, messageMedia, mediaArea, f / 240.0f, M);
        if (K0.x == h78Var.getMeasuredWidth() / 2.0f) {
            bl6Var.setStickyX(2);
        }
        if (K0.y == h78Var.getMeasuredHeight() / 2.0f) {
            bl6Var.setStickyY(2);
        }
        vsb vsbVar = this.d1;
        if (vsbVar != null && (i = vsbVar.a) != -47814) {
            bl6Var.setColor(i);
        }
        bl6Var.setDelegate(this);
        bl6Var.setMaxWidth(M);
        h78Var.addView(bl6Var, n6f.c(-2.0f, -2));
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            bl6Var.j(1.0f / ov6Var.c);
            bl6Var.f(-(ov6Var.k + ov6Var.d));
        }
        return bl6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A8));
        hashSet.add(Integer.valueOf(p0c.b5));
        hashSet.add(Integer.valueOf(p0c.d5));
        hashSet.add(Integer.valueOf(p0c.l5));
        hashSet.add(Integer.valueOf(p0c.tf));
        hashSet.add(Integer.valueOf(p0c.wf));
        hashSet.add(Integer.valueOf(p0c.zf));
        hashSet.add(Integer.valueOf(p0c.Df));
        hashSet.add(Integer.valueOf(p0c.yf));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.vi));
        hashSet.add(Integer.valueOf(p0c.oi));
        hashSet.add(Integer.valueOf(p0c.ni));
        hashSet.add(Integer.valueOf(p0c.pi));
        hashSet.add(Integer.valueOf(p0c.qi));
        hashSet.add(Integer.valueOf(p0c.vf));
        hashSet.add(Integer.valueOf(p0c.uf));
        hashSet.add(Integer.valueOf(p0c.U6));
    }

    @Override
    public final void b() {
        setTextType((this.m0 + 1) % 4);
    }

    public final dk8 b0(String str, boolean z) {
        float f;
        jya jyaVar;
        this.S1 = true;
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
        h78 h78Var = this.s0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.u1, h78Var.getMeasuredWidth()) * 0.5d);
            jyaVar = new jya(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.v1, h78Var.getMeasuredHeight()) * 0.5d);
            jyaVar = new jya(f * floor2, floor2);
        }
        jya jyaVar2 = jyaVar;
        Pair P0 = bm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = jyaVar2.a;
            jyaVar2.a = jyaVar2.b;
            jyaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        dk8 dk8Var = new dk8(context, V, jyaVar2, str, intValue);
        dk8Var.setDelegate(this);
        h78Var.addView(dk8Var);
        W();
        return dk8Var;
    }

    @Override
    public final void c(int i) {
        e74 e74Var = this.k0;
        if (e74Var instanceof hyb) {
            A0((hyb) e74Var, i);
            hh8 e = hh8.e(this.i1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final te9 c0(boolean z) {
        String str;
        jya jyaVar = new jya(bm.M(106.0f), bm.M(106.0f));
        PointF V = V();
        h78 h78Var = this.s0;
        if (h78Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < h78Var.getChildCount(); i++) {
                    View childAt = h78Var.getChildAt(i);
                    if (s7f.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < bm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (h78Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (h78Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, h78Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, h78Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? e74Var = new e74(getContext(), V);
        e74Var.t0 = new emb(e74Var);
        e74Var.u0 = new emb(e74Var);
        e74Var.v0 = new qe9(e74Var);
        e74Var.w0 = new qe9(e74Var);
        gn gnVar = new gn((View) e74Var);
        e74Var.y0 = gnVar;
        gn gnVar2 = new gn((View) e74Var);
        e74Var.z0 = gnVar2;
        e74Var.B0 = 1.0f;
        e74Var.s0 = jyaVar;
        gnVar2.f(true, 1.0f);
        gnVar.f(true, 1.0f);
        ArrayList arrayList = uz6.e0(znc.t0).h;
        qe9 qe9Var = e74Var.v0;
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (((TLRPC.TL_availableReaction) arrayList.get(i2)).title.equals("Red Heart")) {
                    str = ((TLRPC.TL_availableReaction) arrayList.get(i2)).reaction;
                    break;
                }
                i2++;
            } else {
                str = ((TLRPC.TL_availableReaction) arrayList.get(0)).reaction;
                break;
            }
        }
        vf9 b = vf9.b(str);
        e74Var.x0 = b;
        qe9Var.e(b);
        e74Var.k();
        e74Var.setDelegate(this);
        h78Var.addView(e74Var);
        W();
        if (z) {
            u0(e74Var);
            w0(e74Var);
        }
        return e74Var;
    }

    public final k0a d0(String str, boolean z) {
        float f;
        this.S1 = true;
        this.U1 = true;
        h0();
        h78 h78Var = this.s0;
        int measuredWidth = h78Var.getMeasuredWidth();
        h78Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.u1;
        }
        float floor = (float) Math.floor(0.43f * f);
        jya jyaVar = new jya(floor, floor);
        k0a k0aVar = new k0a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - bm.M(16.0f), (jyaVar.b / 2.0f) + bm.M(72.0f)), jyaVar, str);
        k0aVar.setDelegate(this);
        h78Var.addView(k0aVar);
        W();
        if (z) {
            u0(k0aVar);
            post(new p68(this, k0aVar, (byte) 0));
        }
        this.U1 = false;
        return k0aVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.T1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ov6 ov6Var;
        int i = 0;
        if ((view == this.p0 || view == this.q0 || view == this.s0 || view == this.r0) && (ov6Var = this.g0) != null) {
            canvas.save();
            if (!this.o0) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = ov6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * ov6Var.e)) / ov6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * ov6Var.f)) / ov6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final d78 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            f = -(ov6Var.k + ov6Var.d);
            f2 = 0.75f / ov6Var.c;
        } else {
            f = 0.0f;
        }
        x56 x56Var = new x56(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? rfbVar = new rfb(context, x56Var.a, x56Var.c, x56Var.b, new jya(floor, floor), document, obj);
        boolean L4 = fc7.L4(document);
        ImageReceiver imageReceiver = rfbVar.z0;
        if (L4) {
            imageReceiver.o1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.k0(12);
        rfbVar.setDelegate(this);
        this.s0.addView(rfbVar);
        W();
        return rfbVar;
    }

    public final hyb f0(boolean z) {
        jya paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        hyb hybVar = new hyb(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.d1, this.m0);
        float f = paintingSize.a / 9.0f;
        m68 m68Var = new m68(this, (byte) 0);
        hybVar.y0 = (int) (0.5f * f);
        hybVar.z0 = (int) (f * 2.0f);
        hybVar.A0 = m68Var;
        float f2 = K0.x;
        h78 h78Var = this.s0;
        if (f2 == h78Var.getMeasuredWidth() / 2.0f) {
            hybVar.setStickyX(2);
        }
        if (K0.y == h78Var.getMeasuredHeight() / 2.0f) {
            hybVar.setStickyY(2);
        }
        hybVar.setDelegate(this);
        hybVar.setMaxWidth(this.u1 - bm.M(32.0f));
        int i = this.i1;
        hybVar.setTypeface(hh8.e(i).j);
        hybVar.setType(hh8.e(i).h);
        h78Var.addView(hybVar, n6f.c(-2.0f, -2));
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            hybVar.j(1.0f / ov6Var.c);
            hybVar.f(-(ov6Var.k + ov6Var.d));
        }
        if (z) {
            u0(hybVar);
            hybVar.q();
            x0(hybVar, false);
            hybVar.getFocusedView().requestFocus();
            bm.I3(hybVar.getFocusedView());
            this.l0 = true;
            int i2 = hh8.e(i).g;
            r58 r58Var = this.M0;
            r58Var.d(i2, true);
            r58Var.setOutlineType(hh8.e(i).h);
        }
        return hybVar;
    }

    public final ibd g0(fbd fbdVar) {
        int measuredWidth;
        int i;
        this.S1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        h78 h78Var = this.s0;
        if (h78Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.u1;
        } else {
            measuredWidth = h78Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - bm.M(58.0f);
        ibd ibdVar = new ibd(getContext(), K0, this.i1, fbdVar, f / 240.0f, M);
        if (K0.x == h78Var.getMeasuredWidth() / 2.0f) {
            ibdVar.setStickyX(2);
        }
        if (K0.y == h78Var.getMeasuredHeight() / 2.0f) {
            ibdVar.setStickyY(2);
        }
        vsb vsbVar = this.d1;
        if (vsbVar != null && (i = vsbVar.a) != -47814) {
            ibdVar.setColor(i);
        }
        ibdVar.setDelegate(this);
        ibdVar.setMaxWidth(M);
        h78Var.addView(ibdVar, n6f.c(-2.0f, -2));
        W();
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            ibdVar.j(1.0f / ov6Var.c);
            ibdVar.f(-(ov6Var.k + ov6Var.d));
        }
        return ibdVar;
    }

    public int getAdditionalBottom() {
        return bm.M(24.0f);
    }

    public int getAdditionalTop() {
        return bm.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.p0.c(true, false);
    }

    public View getBottomLayout() {
        return this.u0;
    }

    public View getCancelView() {
        return this.b0;
    }

    public float getCropRotation() {
        ov6 ov6Var = this.g0;
        if (ov6Var != null) {
            return ov6Var.d + ov6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.c0;
    }

    public View getEntitiesView() {
        return this.s0;
    }

    public long getLcm() {
        return this.H0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        bn[] bnVarArr;
        h78 h78Var = this.s0;
        int childCount = h78Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = h78Var.getChildAt(i);
            if (childAt instanceof rfb) {
                TLRPC.Document sticker = ((rfb) childAt).getSticker();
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
            } else if (childAt instanceof hyb) {
                CharSequence text = ((hyb) childAt).getText();
                if ((text instanceof Spanned) && (bnVarArr = (bn[]) ((Spanned) text).getSpans(0, text.length(), bn.class)) != null) {
                    for (bn bnVar : bnVarArr) {
                        if (bnVar != null) {
                            TLRPC.Document document = bnVar.document;
                            if (document == null) {
                                document = qm.e(this.i1, bnVar.getDocumentId());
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
        return 0.0f;
    }

    public List<View> getPreviewViews() {
        return Arrays.asList(this.p0, this.q0, this.s0, this.r0);
    }

    public View getRenderInputView() {
        return this.q0;
    }

    public ml9 getRenderView() {
        return this.p0;
    }

    public e74 getSelectedEntity() {
        return this.k0;
    }

    public View getSelectionEntitiesView() {
        return this.r0;
    }

    public View getTextDimView() {
        return this.y0;
    }

    public View getTopLayout() {
        return this.t0;
    }

    public View getWeightChooserView() {
        return this.E0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.T1) {
            return false;
        }
        if (this.k0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.p0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            h78 h78Var = this.s0;
            if (i < h78Var.getChildCount()) {
                View childAt = h78Var.getChildAt(i);
                if (childAt instanceof k0a) {
                    if (this.k0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(a73.h).withEndAction(new p68(this, (k0a) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(e74 e74Var) {
        return x0(e74Var, true);
    }

    public abstract void i0();

    public final pb7 j0() {
        int i = 0;
        while (true) {
            h78 h78Var = this.s0;
            if (i < h78Var.getChildCount()) {
                View childAt = h78Var.getChildAt(i);
                if (childAt instanceof pb7) {
                    return (pb7) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.hkb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l78.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, hkb):android.graphics.Bitmap");
    }

    public final boolean l0() {
        if (!this.e0.a() && !this.S1) {
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        if (this.X1) {
            D0(0);
        }
        if (z) {
            n54 n54Var = this.W1;
            if (n54Var != null && n54Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.W1.getMeasuredHeight());
                ofFloat.addUpdateListener(new e68(this, (byte) 0));
                this.Z1 = true;
                ofFloat.addListener(new z68(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        n54 n54Var;
        if (!this.X1 && (n54Var = this.W1) != null && n54Var.getVisibility() != 8) {
            this.W1.setVisibility(8);
        }
        int i = this.a2;
        this.a2 = 0;
        if (i != 0) {
            this.r1.a();
        }
    }

    @Override
    public final boolean o() {
        return !(this.k0 instanceof pb7);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        qd1 qd1Var = this.N1;
        if (qd1Var != null) {
            qd1Var.f(null);
            rd1 rd1Var = qd1Var.c;
            if (rd1Var != null) {
                rd1Var.e();
                qd1Var.c = null;
            }
            qd1Var.a.o(false);
        }
        this.P1.o(false);
        hf9 hf9Var = this.C1;
        if (hf9Var != null) {
            bm.F2(hf9Var);
            this.C1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ld1 ld1Var;
        this.h0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = bm.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.d0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.i0.a;
        e74 e74Var = this.k0;
        if (e74Var != null) {
            e74Var.m();
        }
        measureChild(this.u0, i, i2);
        measureChild(this.E0, i, i2);
        measureChild(this.w0, i, i2);
        qd1 qd1Var = this.N1;
        if (qd1Var != null && (ld1Var = qd1Var.e) != null) {
            ld1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.v0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.a2 - this.p1.getPaddingUnderContainer(), J()), 1073741824));
        u68 u68Var = this.t0;
        u68Var.setPadding(u68Var.getPaddingLeft(), bm.M(12.0f), u68Var.getPaddingRight(), u68Var.getPaddingBottom());
        measureChild(u68Var, i, i2);
        this.h0 = false;
        if (bm.M(20.0f) >= 0 && !this.X1 && !this.Z1) {
            this.h0 = true;
            n0();
            this.h0 = false;
        }
        if (bm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override
    public final boolean p() {
        return !this.l0;
    }

    public final void p0(hh8 hh8Var, Integer num) {
        hh8Var.h(num.intValue(), true);
        hh8Var.g();
        setNewColor(num.intValue());
        this.Z0.setSelectedColorIndex(hh8Var.d());
        this.w1 = null;
    }

    public final void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.F1) {
            if (this.C1.getReactionsWindow() != null && !this.C1.getReactionsWindow().r) {
                this.C1.b();
                return true;
            }
            I0(false);
            return true;
        } else if (this.e1) {
            C0(false);
            return true;
        } else if (this.X1) {
            m0(true);
            return true;
        } else if (!this.l0) {
            return false;
        } else {
            if (this.n0) {
                this.n0 = false;
                this.r1.b(true);
                return false;
            }
            x0(null, true);
            return true;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.h0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(b21 b21Var) {
        boolean z = b21Var instanceof v11;
        o78 o78Var = this.E0;
        if (!z && !(b21Var instanceof x11)) {
            o78Var.b(0.05f, 1.0f);
        } else {
            o78Var.b(0.4f, 1.75f);
        }
        o78Var.setDrawCenter(!(b21Var instanceof a21));
        g78 g78Var = this.p0;
        if (g78Var.getCurrentBrush() instanceof a21) {
            this.D0 = true;
        }
        g78Var.setBrush(b21Var);
        vsb vsbVar = this.d1;
        int i = vsbVar.a;
        vsbVar.a = hh8.e(this.i1).c();
        vsbVar.c = this.F0.get();
        y0(vsbVar, Integer.valueOf(i), false);
        this.q0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(an0 an0Var) {
        this.H1 = an0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.T1 != z) {
            this.T1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            h78 h78Var = this.s0;
            if (i < h78Var.getChildCount()) {
                View childAt = h78Var.getChildAt(i);
                if (childAt instanceof rfb) {
                    ImageReceiver imageReceiver = ((rfb) childAt).z0;
                    cd9 x = imageReceiver.x();
                    imageReceiver.l();
                    if (x != null) {
                        x.J(Math.round(((((float) j) % ((float) x.n())) / ((float) x.n())) * x.e[0]), true, false);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.B1) {
            this.B1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.o1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.n1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.Y1 && !this.X1) {
            this.S1 = true;
            f0(true);
            return;
        }
        if (this.X1) {
            e74 e74Var = this.k0;
            if (e74Var instanceof hyb) {
                this.r1.e = true;
                bm.I3(((hyb) e74Var).getEditText());
            }
        }
        D0(!this.X1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.z0;
        L0(1);
        postDelayed(new ft6(this, (byte) 12), 350L);
        a78 a78Var = new a78(this, getContext(), this.j1, i);
        this.R1 = a78Var;
        wnb wnbVar = this.p1;
        Objects.requireNonNull(wnbVar);
        a78Var.s1 = new ny4(wnbVar, (byte) 28);
        boolean[] zArr = {true};
        a78Var.setOnDismissListener(new g56(this, zArr, i, (byte) 1));
        a78Var.u1 = new o68(this);
        a78Var.F0(new r(this, zArr, a78Var, (byte) 2));
        a78Var.show();
        s0(true);
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.p0.getParent();
        if (view2 == null || (view = (View) view2.getParent()) == null) {
            return;
        }
        float x = (f - view2.getX()) - view.getLeft();
        float y = (f2 - view2.getY()) - view.getTop();
        float pivotX = ((x - view2.getPivotX()) / view2.getScaleX()) + view2.getPivotX();
        float pivotY = view2.getPivotY();
        fArr[0] = pivotX;
        fArr[1] = ((y - view2.getPivotY()) / view2.getScaleY()) + pivotY;
    }

    public final void u0(e74 e74Var) {
        this.e0.b(e74Var.getUUID(), new l68(this, e74Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.h1.setColor(-15132391);
    }

    @Override
    public final int[] v(e74 e74Var) {
        int[] iArr = this.V1;
        iArr[0] = (int) e74Var.getPosition().x;
        iArr[1] = (int) e74Var.getPosition().y;
        return iArr;
    }

    public final void v0(e74 e74Var) {
        e74 e74Var2 = this.k0;
        if (e74Var == e74Var2 && e74Var2 != null) {
            e74Var2.l(e74Var2.o0, false);
            x0(null, true);
            if (e74Var instanceof hyb) {
                ValueAnimator valueAnimator = this.C0;
                if (valueAnimator != null && this.A0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.s0.removeView(e74Var);
        W();
        if (e74Var != null) {
            UUID uuid = e74Var.getUUID();
            ylc ylcVar = this.e0;
            ylcVar.b.remove(uuid);
            ylcVar.c.remove(uuid);
            bm.g3(new eyb(ylcVar, (byte) 23));
        }
        o78 o78Var = this.E0;
        zd3 zd3Var = this.F0;
        o78Var.setValueOverride(zd3Var);
        o78Var.setShowPreview(true);
        float f = zd3Var.get();
        vsb vsbVar = this.d1;
        vsbVar.c = f;
        y0(vsbVar, null, false);
        if (!this.U1 && (e74Var instanceof k0a)) {
            xnb xnbVar = ((bnb) this).h2;
            nnb nnbVar = xnbVar.Y0;
            if (nnbVar != null) {
                nnbVar.s(null, null, true);
            }
            bnb bnbVar = xnbVar.w1;
            if (bnbVar != null) {
                bnbVar.h0();
            }
            onb onbVar = xnbVar.d1;
            if (onbVar != null) {
                onbVar.setHasRoundVideo(false);
            }
            hkb hkbVar = xnbVar.L1;
            if (hkbVar != null) {
                File file = hkbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    hkbVar = xnbVar.L1;
                    hkbVar.o0 = null;
                }
                if (hkbVar.p0 != null) {
                    try {
                        new File(xnbVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    xnbVar.L1.p0 = null;
                }
            }
        }
    }

    @Override
    public final hh8 w() {
        return hh8.e(this.i1);
    }

    public final void w0(e74 e74Var) {
        x0(e74Var, true);
    }

    public final boolean x0(e74 e74Var, boolean z) {
        boolean z2;
        m5c m5cVar;
        m5c m5cVar2;
        hf9 hf9Var;
        int i;
        int i2;
        boolean z3 = e74Var instanceof hyb;
        int i3 = 0;
        if (z3 && ((i2 = this.A0) != -1 ? i2 != 2 : this.z0 != 2)) {
            ValueAnimator valueAnimator = this.C0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.e1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            hyb hybVar = (hyb) e74Var;
            int gravity = hybVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            r58 r58Var = this.M0;
            r58Var.setAlignment(i);
            b68 typeface = hybVar.getTypeface();
            if (typeface != null) {
                r58Var.setTypeface(typeface.a);
            }
            r58Var.e(hybVar.getType(), true);
            this.v0.invalidate();
        }
        e74 e74Var2 = this.k0;
        if (e74Var2 != null) {
            if (e74Var2 == e74Var) {
                if (!e74Var.f0) {
                    if (e74Var instanceof bl6) {
                        bl6 bl6Var = (bl6) e74Var;
                        bl6Var.setType((bl6Var.getType() + 1) % bl6Var.getTypesCount());
                        return true;
                    } else if (e74Var instanceof ibd) {
                        ibd ibdVar = (ibd) e74Var;
                        ibdVar.setType((ibdVar.getType() + 1) % ibdVar.getTypesCount());
                        return true;
                    } else if (e74Var instanceof xd6) {
                        xd6 xd6Var = (xd6) e74Var;
                        md6 md6Var = xd6Var.s0;
                        if (md6Var.e()) {
                            if (md6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            md6Var.setPreviewType(i3);
                            return true;
                        }
                        xd6Var.setType(xd6Var.getNextType());
                        return true;
                    } else if (!this.l0) {
                        if (e74Var instanceof hyb) {
                            this.n0 = true;
                            i0();
                            return true;
                        } else if (e74Var instanceof te9) {
                            te9 te9Var = (te9) e74Var;
                            if (this.F1 && this.D1 == e74Var) {
                                te9Var.q(true);
                                return true;
                            }
                            te9 te9Var2 = this.D1;
                            if (te9Var2 != null && te9Var2 != te9Var && (hf9Var = this.C1) != null) {
                                hf9Var.animate().alpha(0.0f).setListener(new x68(hf9Var, (byte) 0));
                                this.C1 = null;
                                this.F1 = false;
                                this.E1 = 0.0f;
                            }
                            if (this.C1 == null) {
                                hf9 hf9Var2 = new hf9(2, this.i1, new uv0(new n83(), (byte) 2), getContext(), LaunchActivity.R());
                                this.C1 = hf9Var2;
                                en0 en0Var = new en0(this.H1, hf9Var2, 0, false);
                                this.C1.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                                this.p1.addView(this.C1, n6f.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(fp2.p(-16777216, 120));
                                this.C1.setDelegate(new y68(this, en0Var, paint));
                                this.C1.m(null, null, true);
                            }
                            this.C1.setFragment(LaunchActivity.R());
                            this.D1 = te9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(e74Var2);
                            return true;
                        }
                    } else if (e74Var2 instanceof hyb) {
                        bm.I3(((hyb) e74Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            e74Var2.l(e74Var2.o0, false);
            e74 e74Var3 = this.k0;
            if (e74Var3 instanceof hyb) {
                ((hyb) e74Var3).r();
                if (!z3) {
                    this.l0 = false;
                    bm.x1(((hyb) this.k0).getFocusedView());
                    m0(false);
                }
            } else if ((e74Var3 instanceof k0a) && (m5cVar2 = ((bnb) this).h2.a1) != null) {
                m5cVar2.r(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        e74 e74Var4 = this.k0;
        this.k0 = e74Var;
        if ((e74Var4 instanceof hyb) && TextUtils.isEmpty(((hyb) e74Var4).getText()) && !(e74Var4 instanceof vd1)) {
            v0(e74Var4);
        }
        e74 e74Var5 = this.k0;
        if (e74Var4 != e74Var5 && (e74Var5 instanceof k0a) && (m5cVar = ((bnb) this).h2.a1) != null) {
            m5cVar.r(true);
        }
        e74 e74Var6 = this.k0;
        zd3 zd3Var = this.F0;
        vsb vsbVar = this.d1;
        o78 o78Var = this.E0;
        if (e74Var6 != null) {
            u68 u68Var = this.r0;
            e74Var6.o0 = u68Var;
            e74Var6.l(u68Var, true);
            e74 e74Var7 = this.k0;
            if (e74Var7 instanceof hyb) {
                hyb hybVar2 = (hyb) e74Var7;
                hybVar2.getSwatch().c = vsbVar.c;
                hybVar2.B0 = false;
                z0(hybVar2.getSwatch());
                setTextWeightRange(hybVar2);
                o78Var.setValueOverride(new l56(hybVar2, (int) (this.i0.a / 9.0f), (byte) 1));
                o78Var.setShowPreview(false);
            } else {
                o78Var.setValueOverride(zd3Var);
                o78Var.setShowPreview(true);
                vsbVar.c = zd3Var.get();
                y0(vsbVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.C0;
            if (valueAnimator2 != null && this.A0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.e1) {
                C0(false);
            }
            L0(0);
            o78Var.setValueOverride(zd3Var);
            o78Var.setShowPreview(true);
            vsbVar.c = zd3Var.get();
            y0(vsbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(vsb vsbVar, Integer num, boolean z) {
        vsb vsbVar2 = this.d1;
        if (vsbVar2 != vsbVar) {
            vsbVar2.a = vsbVar.a;
            vsbVar2.b = vsbVar.b;
            vsbVar2.c = vsbVar.c;
            int i = this.i1;
            hh8.e(i).h(vsbVar.a, true);
            hh8.e(i).j(vsbVar.c);
        }
        int i2 = vsbVar.a;
        g78 g78Var = this.p0;
        g78Var.setColor(i2);
        g78Var.setBrushSize(vsbVar.c);
        int i3 = vsbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new d64(this, num, i3, (byte) 3));
            duration.start();
        } else {
            t68 t68Var = this.u0;
            if (t68Var != null) {
                t68Var.invalidate();
            }
        }
        e74 e74Var = this.k0;
        if (e74Var instanceof hyb) {
            if (!this.M1) {
                ((hyb) e74Var).setSwatch(new vsb(vsbVar.b, vsbVar.c, vsbVar.a));
            }
        } else if (z) {
            if (e74Var instanceof bl6) {
                ((bl6) e74Var).setColor(vsbVar.a);
                ((bl6) this.k0).setType(3);
            } else if (e74Var instanceof ibd) {
                ((ibd) e74Var).setColor(vsbVar.a);
                ((ibd) this.k0).setType(3);
            } else if (e74Var instanceof xd6) {
                ((xd6) e74Var).setColor(vsbVar.a);
                ((xd6) this.k0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new m68(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(vsb vsbVar) {
        y0(vsbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
