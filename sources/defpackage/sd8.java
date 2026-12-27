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
public abstract class sd8 extends c6b implements cc8, bb4, yb8, a6b, ivb {
    public h7 A0;
    public final boolean A1;
    public final View B0;
    public final File B1;
    public int C0;
    public final boolean C1;
    public int D0;
    public final boolean D1;
    public float E0;
    public boolean E1;
    public ValueAnimator F0;
    public vl9 F1;
    public boolean G0;
    public hl9 G1;
    public final vd8 H0;
    public float H1;
    public final zo4 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public po0 K1;
    public TextView L0;
    public final e30 L1;
    public TextView M0;
    public final bvb M1;
    public TextView N0;
    public boolean N1;
    public final dc8 O0;
    public ObjectAnimator O1;
    public final ac8 P0;
    public boolean P1;
    public final lc8 Q0;
    public final ef1 Q1;
    public final ImageView R0;
    public final urb R1;
    public final LinearLayout S0;
    public final bl3 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public id8 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public j94 Z1;
    public boolean a1;
    public boolean a2;
    public z8b b1;
    public boolean b2;
    public final dd8 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final qb8 e0;
    public final Paint e1;
    public boolean e2;
    public final vb8 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final l0c g1;
    public int g2;
    public final lde h0;
    public boolean h1;
    public int h2;
    public final kv3 i0;
    public z8b i1;
    public boolean i2;
    public final l17 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public v5b l0;
    public final int l1;
    public boolean m0;
    public final ww5 m1;
    public db4 n0;
    public o8 n1;
    public boolean o0;
    public rd8 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final nd8 s0;
    public final kvb s1;
    public final wb t0;
    public AnimatorSet t1;
    public final cd8 u0;
    public final ed8 u1;
    public final od8 v0;
    public urb v1;
    public final cd8 w0;
    public ArrayList w1;
    public final bd8 x0;
    public int x1;
    public final cd8 y0;
    public int y1;
    public final FrameLayout z0;
    public er2 z1;

    public sd8(Context context, boolean z, File file, boolean z2, boolean z3, kvb kvbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, urb urbVar, int i3, int i4, l17 l17Var, po0 po0Var, ua3 ua3Var, e30 e30Var, bvb bvbVar) {
        super(context, activity);
        l0c l0cVar;
        po0 po0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final qub qubVar = (qub) this;
        zo4 zo4Var = new zo4(qubVar, (byte) 24);
        this.I0 = zo4Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        l0c l0cVar2 = new l0c(1.0f, 0.016773745f, -1);
        this.g1 = l0cVar2;
        this.k1 = new Paint(1);
        bl3 bl3Var = new bl3(qubVar, (byte) 25);
        this.S1 = bl3Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new ak7(qubVar, (byte) 4);
        setDelegate(this);
        this.K1 = po0Var;
        this.L1 = e30Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = kvbVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = bvbVar;
        this.l1 = i;
        if (z2 && !z3 && urbVar != null && urbVar.L != null && !urbVar.v()) {
            this.R1 = urbVar;
            File file2 = urbVar.L;
            ef1 ef1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new ef1(file2, bl3Var) : null;
            this.Q1 = ef1Var;
            if (ef1Var != null) {
                ef1Var.d = new qc8(qubVar, (byte) 0);
            }
        }
        ww5 ww5Var = new ww5(ua3Var);
        this.m1 = ww5Var;
        this.j0 = l17Var;
        this.r0 = context instanceof BubbleActivity;
        rn8 e = rn8.e(i);
        e.i(0, true);
        l0cVar2.a = e.c();
        l0cVar2.c = e.i;
        kv3 kv3Var = new kv3("Paint", true);
        this.i0 = kv3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        lde ldeVar = new lde();
        this.h0 = ldeVar;
        ldeVar.a = new ha8(qubVar, (byte) 1);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        ce8 ce8Var = new ce8(getPaintingSize(), null, i2, po0Var);
        if (urbVar == null || !urbVar.u) {
            l0cVar = l0cVar2;
            po0Var2 = po0Var;
        } else {
            l0cVar = l0cVar2;
            po0Var2 = null;
        }
        nd8 nd8Var = new nd8(qubVar, context, ce8Var, bitmap, bitmap2, po0Var2);
        this.s0 = nd8Var;
        nd8Var.setDelegate(new kc5(qubVar, (byte) 15));
        nd8Var.setUndoStore(ldeVar);
        nd8Var.setQueue(kv3Var);
        nd8Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, qubVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        od8 od8Var = new od8(qubVar, context, new hk3(qubVar, (byte) 29));
        this.v0 = od8Var;
        this.v1 = urbVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        od8Var.setVisibility(4);
        this.u0 = new cd8(qubVar, context, (byte) 1);
        cd8 cd8Var = new cd8(qubVar, context, (byte) 2);
        this.w0 = cd8Var;
        cd8Var.setPadding(an.M(4.0f), an.M(12.0f), an.M(4.0f), an.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        cd8Var.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(cd8Var, tzg.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        imageView.setBackground(ord.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qub qubVar2 = qubVar;
                switch (b) {
                    case 0:
                        if (qubVar2.h1) {
                            qubVar2.C0(false);
                            return;
                        } else if (qubVar2.a2) {
                            qubVar2.m0(true);
                            return;
                        } else if (qubVar2.o0) {
                            qubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = qubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            return;
                        }
                        qubVar2.h0.c();
                        return;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        return;
                    default:
                        qubVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        cd8Var.addView(imageView, tzg.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ord.d0(822083583, 7, -1));
        linearLayout.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131746832, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, tzg.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, tzg.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new o30((byte) 13));
        cd8Var.addView(linearLayout, tzg.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(ord.d0(822083583, 7, -1));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setText(qo6.M0(2131746844, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qub qubVar2 = qubVar;
                switch (b) {
                    case 0:
                        if (qubVar2.h1) {
                            qubVar2.C0(false);
                            return;
                        } else if (qubVar2.a2) {
                            qubVar2.m0(true);
                            return;
                        } else if (qubVar2.o0) {
                            qubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = qubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            return;
                        }
                        qubVar2.h0.c();
                        return;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        return;
                    default:
                        qubVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        cd8Var.addView(textView2, tzg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(ord.d0(822083583, 7, -1));
        textView3.setText(qo6.M0(2131752024, null));
        textView3.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qub qubVar2 = qubVar;
                switch (b) {
                    case 0:
                        if (qubVar2.h1) {
                            qubVar2.C0(false);
                            return;
                        } else if (qubVar2.a2) {
                            qubVar2.m0(true);
                            return;
                        } else if (qubVar2.o0) {
                            qubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = qubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            return;
                        }
                        qubVar2.h0.c();
                        return;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        return;
                    default:
                        qubVar2.x0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        cd8Var.addView(textView3, tzg.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(ord.d0(822083583, 7, -1));
        textView4.setText(qo6.M0(2131751277, null));
        textView4.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(an.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qub qubVar2 = qubVar;
                switch (b) {
                    case 0:
                        if (qubVar2.h1) {
                            qubVar2.C0(false);
                            return;
                        } else if (qubVar2.a2) {
                            qubVar2.m0(true);
                            return;
                        } else if (qubVar2.o0) {
                            qubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = qubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            return;
                        }
                        qubVar2.h0.c();
                        return;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        return;
                    default:
                        qubVar2.x0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        cd8Var.addView(textView4, tzg.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        bd8 bd8Var = new bd8(qubVar, context, e);
        this.x0 = bd8Var;
        bd8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), 0);
        bd8Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(bd8Var, tzg.e(-1, 104, 80));
        dc8 dc8Var = new dc8(context, (urbVar == null || urbVar.v() || urbVar.u || po0Var == null) ? false : true);
        this.O0 = dc8Var;
        dc8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        dc8Var.setDelegate(this);
        dc8Var.setSelectedIndex(1);
        bd8Var.addView(dc8Var, tzg.c(48.0f, -1));
        ac8 ac8Var = new ac8(context);
        this.P0 = ac8Var;
        ac8Var.setPadding(an.M(16.0f), 0, an.M(8.0f), 0);
        ac8Var.setVisibility(8);
        ac8Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                qub qubVar2 = qubVar;
                switch (b) {
                    case 0:
                        l0c l0cVar3 = qubVar2.g1;
                        qubVar2.z0(l0cVar3);
                        rn8.e(i5).j(l0cVar3.c);
                        return;
                    default:
                        qubVar2.P0.setTypeface(rn8.e(i5).j);
                        return;
                }
            }
        });
        ac8Var.setAlignment(rn8.e(i).g);
        bd8Var.addView(ac8Var, tzg.c(48.0f, -1));
        cd8 cd8Var2 = new cd8(qubVar, context);
        this.y0 = cd8Var2;
        addView(cd8Var2, tzg.c(-1.0f, -1));
        lc8 lc8Var = new lc8(context);
        this.Q0 = lc8Var;
        lc8Var.setVisibility(8);
        lc8Var.setOnItemClickListener(new uo4(qubVar, (byte) 17));
        ac8Var.setTypefaceListView(lc8Var);
        cd8Var2.addView(lc8Var, tzg.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(ord.u0(ord.A8, ww5Var));
        dd8 dd8Var = new dd8(qubVar, context);
        this.c1 = dd8Var;
        dd8Var.setVisibility(8);
        dd8Var.setColorPalette(rn8.e(i));
        dd8Var.setColorListener(new ey(qubVar, (byte) 11));
        bd8Var.addView(dd8Var, tzg.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        qb8 qb8Var = new qb8(context);
        this.e0 = qb8Var;
        qb8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        qb8Var.setBackground(ord.d0(1090519039, 1, -1));
        bd8Var.addView(qb8Var, tzg.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        qb8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qub qubVar2 = qubVar;
                switch (b) {
                    case 0:
                        if (qubVar2.h1) {
                            qubVar2.C0(false);
                            return;
                        } else if (qubVar2.a2) {
                            qubVar2.m0(true);
                            return;
                        } else if (qubVar2.o0) {
                            qubVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = qubVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        nd8 nd8Var2 = qubVar2.s0;
                        if (nd8Var2 != null && (nd8Var2.getCurrentBrush() instanceof o31)) {
                            nd8Var2.b();
                            qubVar2.O0.setSelectedIndex(1);
                            qubVar2.s((p31) p31.a.get(0));
                            return;
                        }
                        qubVar2.h0.c();
                        return;
                    case 2:
                        nd8 nd8Var3 = qubVar2.s0;
                        lde ldeVar2 = qubVar2.h0;
                        if (ldeVar2.a()) {
                            if (nd8Var3 != null && (nd8Var3.getCurrentBrush() instanceof o31)) {
                                nd8Var3.b();
                                qubVar2.O0.setSelectedIndex(1);
                                qubVar2.s((p31) p31.a.get(0));
                            }
                            if (nd8Var3 != null) {
                                nd8Var3.a();
                            }
                            ldeVar2.c.clear();
                            ldeVar2.b.clear();
                            an.h3(new g8e(ldeVar2, (byte) 5));
                            qubVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        db4 db4Var = qubVar2.n0;
                        if (db4Var instanceof hpd) {
                            an.x1(((hpd) db4Var).getFocusedView());
                        }
                        if (qubVar2.a2) {
                            qubVar2.m0(false);
                        }
                        qubVar2.v0(qubVar2.n0);
                        qubVar2.x0(null, true);
                        return;
                    default:
                        qubVar2.x0(null, true);
                        return;
                }
            }
        });
        vb8 vb8Var = new vb8(context);
        this.f0 = vb8Var;
        vb8Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        vb8Var.setBackground(ord.d0(1090519039, 1, -1));
        vb8Var.setOnClickListener(new l75(qubVar, context, e, (byte) 12));
        bd8Var.addView(vb8Var, tzg.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        vd8 vd8Var = new vd8(context);
        this.H0 = vd8Var;
        l0c l0cVar3 = l0cVar;
        vd8Var.setColorSwatch(l0cVar3);
        vd8Var.setRenderView(nd8Var);
        vd8Var.setValueOverride(zo4Var);
        l0cVar3.c = zo4Var.get();
        vd8Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                qub qubVar2 = qubVar;
                switch (b) {
                    case 0:
                        l0c l0cVar32 = qubVar2.g1;
                        qubVar2.z0(l0cVar32);
                        rn8.e(i5).j(l0cVar32.c);
                        return;
                    default:
                        qubVar2.P0.setTypeface(rn8.e(i5).j);
                        return;
                }
            }
        });
        addView(vd8Var, tzg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, tzg.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(an.M(2.0f));
        y0(l0cVar3, null, false);
        s((p31) p31.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = an.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), an.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new ed8(qubVar, kvbVar, new ee5(qubVar, kvbVar, (byte) 20));
        y34.B1 = 1;
    }

    public static void A0(hpd hpdVar, int i) {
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

    public ViewGroup getBarView() {
        if (this.C0 == 2) {
            return this.P0;
        }
        return this.O0;
    }

    private int getFrameRotation() {
        int i = this.J0;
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
        v5b v5bVar = this.l0;
        if (v5bVar != null) {
            return v5bVar;
        }
        v5b v5bVar2 = new v5b(1080.0f, 1920.0f);
        this.l0 = v5bVar2;
        return v5bVar2;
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
            od8 od8Var = this.v0;
            if (i < od8Var.getChildCount()) {
                View childAt = od8Var.getChildAt(i);
                if (childAt instanceof fnb) {
                    ImageReceiver imageReceiver = ((fnb) childAt).C0;
                    qj9 x = imageReceiver.x();
                    fo l = imageReceiver.l();
                    boolean z2 = !z;
                    imageReceiver.y0 = z2;
                    imageReceiver.x0 = z2;
                    if (x != null) {
                        if (z) {
                            x.stop();
                        } else {
                            x.start();
                        }
                    } else if (l != null) {
                        l.H = z;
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
        l0c l0cVar = this.g1;
        int i2 = l0cVar.a;
        l0cVar.a = i;
        y0(l0cVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new cp(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        db4 db4Var = this.n0;
        if (db4Var instanceof hpd) {
            ((hpd) db4Var).setType(i);
        }
        rn8 e = rn8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    public void setTextWeightRange(db4 db4Var) {
        boolean z = db4Var instanceof jf1;
        vd8 vd8Var = this.H0;
        if (z) {
            vd8Var.b(0.3f, 1.1f);
        } else {
            vd8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, tzg.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(qo6.M0(2131746842, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = ord.c6;
        ww5 ww5Var = this.m1;
        qsd.R(textView2, ord.d0(ord.u0(i, ww5Var), 7, -1), null, qsd.M(i), ww5Var);
        this.L0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.L0.setTextColor(-1);
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(an.o());
        this.L0.setSingleLine();
        this.L0.setOnClickListener(new View.OnClickListener(this) {
            public final sd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sd8 sd8Var = this.b;
                switch (b) {
                    case 0:
                        sd8Var.t0();
                        return;
                    case 1:
                        sd8Var.L0(2);
                        if (!(sd8Var.n0 instanceof hpd)) {
                            sd8Var.V1 = true;
                            sd8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (sd8Var.o0) {
                            sd8Var.x0(null, true);
                            return;
                        } else {
                            sd8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.L0, tzg.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(qo6.M0(2131746841, null).toUpperCase());
        qsd.R(this.M0, ord.d0(ord.u0(i, ww5Var), 7, -1), null, qsd.M(i), ww5Var);
        this.M0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final sd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sd8 sd8Var = this.b;
                switch (b) {
                    case 0:
                        sd8Var.t0();
                        return;
                    case 1:
                        sd8Var.L0(2);
                        if (!(sd8Var.n0 instanceof hpd)) {
                            sd8Var.V1 = true;
                            sd8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (sd8Var.o0) {
                            sd8Var.x0(null, true);
                            return;
                        } else {
                            sd8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(an.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, tzg.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(qo6.M0(2131746840, null).toUpperCase());
        qsd.R(this.N0, ord.d0(ord.u0(i, ww5Var), 7, -1), null, qsd.M(i), ww5Var);
        this.N0.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(an.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final sd8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                sd8 sd8Var = this.b;
                switch (b) {
                    case 0:
                        sd8Var.t0();
                        return;
                    case 1:
                        sd8Var.L0(2);
                        if (!(sd8Var.n0 instanceof hpd)) {
                            sd8Var.V1 = true;
                            sd8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (sd8Var.o0) {
                            sd8Var.x0(null, true);
                            return;
                        } else {
                            sd8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.N0, tzg.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(db4 db4Var) {
        I0(false);
        G0(db4Var);
    }

    public final void B0() {
        int i;
        qje qjeVar;
        float f;
        db4 db4Var;
        db4 db4Var2;
        m24[] m24VarArr;
        db4 db4Var3;
        ArrayList arrayList = this.w1;
        if (arrayList != null) {
            urb urbVar = this.v1;
            this.v1 = null;
            this.w1 = null;
            int size = arrayList.size();
            boolean z = false;
            jf1 jf1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.v0;
                if (i2 < size) {
                    qje qjeVar2 = (qje) arrayList.get(i2);
                    byte b = qjeVar2.a;
                    if (b == 11) {
                        if (jf1Var != null) {
                            jf1Var.u(qjeVar2.V, qjeVar2.W, qjeVar2.j, qjeVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            jf1 Y = Y();
                            Y.setType(qjeVar2.b);
                            Y.setTypeface(qjeVar2.n);
                            Y.setBaseFontSize(qjeVar2.m);
                            A0(Y, qjeVar2.p);
                            l0c swatch = Y.getSwatch();
                            swatch.a = qjeVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(qjeVar2.V, qjeVar2.W, qjeVar2.j, qjeVar2.X);
                            f = 1.0f;
                            i = i2;
                            jf1Var = Y;
                            db4Var3 = Y;
                            qjeVar = qjeVar2;
                            db4Var = db4Var3;
                        }
                    } else if (b == 0) {
                        ld8 e0 = e0(qjeVar2.C, qjeVar2.B);
                        if ((qjeVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = qjeVar2.q;
                        layoutParams.height = qjeVar2.r;
                        f = 1.0f;
                        i = i2;
                        db4Var3 = e0;
                        qjeVar = qjeVar2;
                        db4Var = db4Var3;
                    } else {
                        if (b == 1) {
                            hpd f0 = f0(z);
                            f0.setType(qjeVar2.b);
                            f0.setTypeface(qjeVar2.n);
                            f0.setBaseFontSize(qjeVar2.m);
                            SpannableString spannableString = new SpannableString(qjeVar2.j);
                            ArrayList arrayList2 = qjeVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                pje pjeVar = (pje) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                ao aoVar = new ao(pjeVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = pjeVar.offset;
                                spannableString.setSpan(aoVar, i4, pjeVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = p24.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (m24VarArr = (m24[]) ((Spanned) m).getSpans(0, m.length(), m24.class)) != null) {
                                for (m24 m24Var : m24VarArr) {
                                    m24Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, qjeVar2.p);
                            l0c swatch2 = f0.getSwatch();
                            swatch2.a = qjeVar2.l;
                            f0.setSwatch(swatch2);
                            db4Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                nq8 b0 = b0(qjeVar2.j, false);
                                b0.M0 = qjeVar2.u;
                                b0.G0 = false;
                                if ((qjeVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((qjeVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = qjeVar2.q;
                                layoutParams2.height = qjeVar2.r;
                                db4Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = urbVar.v;
                                boolean z2 = urbVar.K;
                                this.V1 = true;
                                f = 1.0f;
                                qjeVar = qjeVar2;
                                db4 kd8Var = new kd8(this, getContext(), V(), arrayList5, this.K1, z2, this.L1);
                                kd8Var.setDelegate(this);
                                r15.addView(kd8Var);
                                W();
                                if (qjeVar.q > 0 && qjeVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = kd8Var.getLayoutParams();
                                    layoutParams3.width = qjeVar.q;
                                    layoutParams3.height = qjeVar.r;
                                }
                                db4Var = kd8Var;
                            } else {
                                qjeVar = qjeVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    wq6 a0 = a0(qjeVar.O, qjeVar.N);
                                    int i5 = qjeVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(qjeVar.b);
                                    db4Var = a0;
                                } else {
                                    if (b == 8) {
                                        a4f a4fVar = qjeVar.P;
                                        if (a4fVar != null) {
                                            d4f g0 = g0(a4fVar);
                                            int i6 = qjeVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(qjeVar.b);
                                            db4Var = g0;
                                        }
                                    } else if (b == 7) {
                                        sj6 Z = Z(qjeVar.a0);
                                        hj6 hj6Var = Z.v0;
                                        int i7 = qjeVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = hj6Var.e();
                                        int i8 = hj6Var.h;
                                        int i9 = hj6Var.f;
                                        if (e) {
                                            hj6Var.setPreviewType(qjeVar.b);
                                        }
                                        byte b2 = qjeVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            hj6Var.d();
                                            qjeVar.q = ((int) Math.ceil(hj6Var.e0)) + i9 + i9;
                                            qjeVar.r = ((int) Math.ceil(hj6Var.f0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.y1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            db4Var = Z;
                                        }
                                    } else if (b == 4) {
                                        hl9 c0 = c0(false);
                                        c0.s(jm9.d(qjeVar.N.reaction), false);
                                        if (qjeVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        db4Var = c0;
                                        if (qjeVar.N.dark) {
                                            c0.q(false);
                                            db4Var = c0;
                                        }
                                    } else if (b == 5 && urbVar.o0 != null) {
                                        k7a d0 = d0(urbVar.p0, false);
                                        lvb lvbVar = ((qub) this).k2;
                                        bvb bvbVar = lvbVar.b1;
                                        if (bvbVar != null) {
                                            bvbVar.x = d0;
                                            rle rleVar = bvbVar.y;
                                            if (rleVar != null) {
                                                rleVar.z0(d0.z0);
                                            }
                                        }
                                        cvb cvbVar = lvbVar.g1;
                                        if (cvbVar != null) {
                                            cvbVar.setHasRoundVideo(true);
                                        }
                                        db4Var = d0;
                                        if ((qjeVar.b & 2) != 0) {
                                            boolean z3 = !d0.w0;
                                            d0.w0 = z3;
                                            d0.x0.g(z3, true);
                                            d0.invalidate();
                                            db4Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        qjeVar = qjeVar2;
                        f = 1.0f;
                        db4Var = db4Var2;
                    }
                    db4Var.setX((qjeVar.c * this.x1) - (((f - qjeVar.v) * qjeVar.q) / 2.0f));
                    db4Var.setY((qjeVar.d * this.y1) - (((f - qjeVar.v) * qjeVar.r) / 2.0f));
                    db4Var.setPosition(new PointF((qjeVar.q / 2.0f) + db4Var.getX(), (qjeVar.r / 2.0f) + db4Var.getY()));
                    db4Var.setScale(qjeVar.v);
                    db4Var.setRotation((float) (((-qjeVar.e) / 3.141592653589793d) * 180.0d));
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
        if (this.h1 != z) {
            this.h1 = z;
            z8b z8bVar = this.i1;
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
            this.i1 = z8bVar2;
            a9b a9bVar = new a9b();
            if (!z) {
                f2 = 0.0f;
            }
            a9bVar.i = f2;
            a9bVar.b(1250.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            if (!this.u1.c() && this.d2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new gz3() {
                @Override
                public final void a(z8b z8bVar3, float f3, float f4) {
                    float f5;
                    int i;
                    sd8 sd8Var = sd8.this;
                    bd8 bd8Var = sd8Var.x0;
                    float f6 = f3 / 1000.0f;
                    sd8Var.j1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(sd8Var.j1, 0.25f) * an.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(sd8Var.j1, 0.25f) / 0.25f));
                    dd8 dd8Var = sd8Var.c1;
                    float f9 = sd8Var.j1;
                    boolean z3 = z;
                    dd8Var.K1(z3, f9);
                    vb8 vb8Var = sd8Var.f0;
                    vb8Var.setProgress(sd8Var.j1);
                    qb8 qb8Var = sd8Var.e0;
                    qb8Var.setProgress(sd8Var.j1);
                    sd8Var.A0.setTranslationY(an.M(32.0f) * sd8Var.j1);
                    AnimatorSet animatorSet = sd8Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = sd8Var.j1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        vb8Var.setAlpha(an.V1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        qb8Var.setAlpha(an.V1(f11, f7, f10));
                        float M = an.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        bd8Var.setTranslationY(translationY - (M * i));
                    }
                    bd8Var.invalidate();
                    if (viewGroup == sd8Var.P0) {
                        sd8Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new pc8(this, z, (byte) 0));
            this.i1.h();
            if (z) {
                dd8 dd8Var = this.c1;
                dd8Var.setVisibility(0);
                dd8Var.setSelectedColorIndex(rn8.e(this.l1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        ac8 ac8Var = this.P0;
        ed8 ed8Var = this.u1;
        if (i == 1) {
            j94 j94Var = this.Z1;
            if (j94Var != null && j94Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            j94 j94Var2 = this.Z1;
            kvb kvbVar = this.s1;
            if (j94Var2 != null && j94Var2.g1 != mfe.w0) {
                kvbVar.removeView(j94Var2);
                j94Var2 = null;
                this.Z1 = null;
            }
            if (j94Var2 == null) {
                j94 j94Var3 = new j94(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = j94Var3;
                j94Var3.z2 = false;
                j94Var3.Y0 = true;
                j94Var3.setVisibility(8);
                if (an.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new md8(this));
                kvbVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            j94 j94Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (an.S1()) {
                    this.f2 = an.M(150.0f);
                } else {
                    this.f2 = kq7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (an.S1()) {
                    i2 = an.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = an.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = kvbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j94Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            j94Var4.setLayoutParams(layoutParams);
            if (!an.E && !an.S1()) {
                db4 db4Var = this.n0;
                if (db4Var instanceof hpd) {
                    an.x1(((hpd) db4Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            ed8Var.a();
            requestLayout();
            h22 emojiButton = ac8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(f22.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new mc8(this, (byte) 1));
                    ofFloat.addListener(new hd8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            h22 emojiButton2 = ac8Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(f22.e, true);
            }
            j94 j94Var5 = this.Z1;
            if (j94Var5 != null) {
                this.a2 = false;
                if (an.D || an.E) {
                    j94Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                ed8Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(sj6 sj6Var) {
        ksb ksbVar = new ksb(getContext(), this.m1, this.M1, new ee5(this, sj6Var, (byte) 22));
        if (sj6Var != null) {
            gj6 gj6Var = sj6Var.z0;
            ksbVar.W1 = true;
            q04 q04Var = ksbVar.T1;
            q04 q04Var2 = ksbVar.S1;
            if (gj6Var != null) {
                ksbVar.a2 = gj6Var.d;
                ksbVar.b2 = false;
                q04Var2.setText(gj6Var.c);
                q04Var.setText(gj6Var.b);
                ksbVar.g2 = !TextUtils.isEmpty(gj6Var.b);
                ksbVar.h2 = gj6Var.f;
                ksbVar.i2 = gj6Var.e;
            } else {
                q04Var2.setText("");
                q04Var.setText("");
                ksbVar.h2 = true;
                ksbVar.i2 = false;
            }
            String M0 = qo6.M0(2131744091, null);
            z71 z71Var = ksbVar.V1;
            z71Var.i(M0, false, true);
            ke4 ke4Var = ksbVar.R1;
            if (ke4Var != null) {
                ke4Var.O(false);
            }
            z71Var.setEnabled(ksbVar.W0(q04Var2.getText().toString()));
            ksbVar.W1 = false;
        }
        ksbVar.setOnDismissListener(new ad8(this, (byte) 1));
        ksbVar.show();
        s0(true);
    }

    public final void F0(wq6 wq6Var, jhe jheVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        t42 t42Var = new t42(getContext(), new jd8(this, jheVar), false, true, false, this.m1);
        t42Var.g3 = new wph((byte) 23);
        n32 n32Var = t42Var.E2;
        if (wq6Var != null && (messageMedia = wq6Var.z0) != null && (geoPoint = messageMedia.geo) != null) {
            t42Var.C4 = new double[]{geoPoint.lat, geoPoint._long};
            t42Var.S0 = true;
            n32Var.setVisibility(8);
        } else if (this.A1) {
            t42Var.A4 = this.C1;
            t42Var.B4 = this.B1;
            t42Var.S0 = true;
            n32Var.setVisibility(8);
        } else {
            t42Var.S0 = true;
            n32Var.setVisibility(8);
        }
        t42Var.setOnDismissListener(new ad8(this, (byte) 0));
        t42Var.v0();
        t42Var.show();
    }

    public final void G0(db4 db4Var) {
        if (db4Var instanceof fh7) {
            o8 o8Var = this.n1;
            if (o8Var != null && o8Var.isShowing()) {
                this.n1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.Y1;
        db4Var.getLocationInWindow(iArr);
        float scaleX = db4Var.getScaleX() * db4Var.getWidth();
        od8 od8Var = this.v0;
        float scaleX2 = od8Var.getScaleX() * scaleX;
        float scaleY = db4Var.getScaleY();
        float scaleY2 = od8Var.getScaleY() * scaleY * db4Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new tc8(this, db4Var, (byte) 1), this, 51, i, i2 - an.M(32.0f), true);
    }

    public final void H0(Runnable runnable, sd8 sd8Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.n1;
        if (o8Var != null && o8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            rd8 rd8Var = new rd8(this, getContext());
            this.o1 = rd8Var;
            rd8Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new c7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new wc8(this));
            this.o1.setShownFromBottom(true);
        }
        rd8 rd8Var2 = this.o1;
        rd8Var2.d0 = z;
        rd8Var2.d();
        runnable.run();
        if (this.n1 == null) {
            o8 o8Var2 = new o8(this.o1, -2, -2);
            this.n1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.n1.setOutsideTouchable(true);
            this.n1.setClippingEnabled(true);
            this.n1.setInputMethodMode(2);
            this.n1.setSoftInputMode(0);
            this.n1.getContentView().setFocusableInTouchMode(true);
            this.n1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(an.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(10000.0f), Integer.MIN_VALUE));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(sd8Var, i, measuredWidth, measuredHeight);
        o8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(2131232597).mutate();
        rd8 rd8Var3 = this.o1;
        if (z) {
            rd8Var3.setBackgroundDrawable(new so0(new to0(this.K1, rd8Var3, 5, false), measuredWidth, measuredHeight, mutate, an.O(8.3f)));
            return;
        }
        rd8Var3.setBackgroundDrawable(mutate);
        this.o1.setBackgroundColor(-14145495);
    }

    public final void I0(boolean z) {
        if (this.I1 != z) {
            if (z || this.F1 != null) {
                this.I1 = z;
                float f = 0.0f;
                if (z) {
                    this.F1.k();
                    this.F1.setVisibility(0);
                    this.F1.setSelectedReaction(this.G1.getCurrentReaction());
                    this.F1.getParent().bringChildToFront(this.F1);
                    this.J1 = true;
                    this.s1.invalidate();
                    float f2 = this.H1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.F1.setTransitionProgress(this.H1);
                    ofFloat.addUpdateListener(new mc8(this, (byte) 2));
                    ofFloat.addListener(new pp4((byte) 16, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(d93.g);
                    ofFloat.start();
                    return;
                }
                this.G1 = null;
                if (this.F1.getReactionsWindow() != null) {
                    this.F1.getReactionsWindow().e();
                }
                this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new hd8(this, (byte) 0)).start();
            }
        }
    }

    @Override
    public final int J() {
        return this.u1.l - this.s1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        float f;
        if (this.a1 != z) {
            this.a1 = z;
            z8b z8bVar = this.b1;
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
            this.b1 = z8bVar2;
            a9b a9bVar = new a9b();
            if (!z) {
                f2 = 0.0f;
            }
            a9bVar.i = f2;
            a9bVar.b(1250.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            if (z) {
                lc8 lc8Var = this.Q0;
                lc8Var.setAlpha(0.0f);
                lc8Var.setVisibility(0);
            }
            this.b1.b(new y30(this, (byte) 8));
            this.b1.a(new pc8(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(db4 db4Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        l17 l17Var = this.j0;
        if (l17Var != null) {
            f3 = 200.0f / l17Var.c;
        }
        float f4 = 0.2f;
        if (db4Var != null) {
            PointF position = db4Var.getPosition();
            float min = Math.min(db4Var.getHeight(), db4Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (l17Var != null) {
            f5 = 100.0f / l17Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                od8 od8Var = this.v0;
                if (i2 >= od8Var.getChildCount()) {
                    break;
                }
                View childAt = od8Var.getChildAt(i2);
                if ((childAt instanceof db4) && !(childAt instanceof fh7)) {
                    PointF position2 = ((db4) childAt).getPosition();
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

    public final void L0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.C0 != i && this.D0 != i) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.C0;
            ViewGroup viewGroup3 = this.P0;
            ViewGroup viewGroup4 = this.O0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.D0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.l1;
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
            l0c l0cVar = this.g1;
            l0cVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.P1 = z2;
            y0(l0cVar, null, false);
            this.P1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.F0 = duration;
            duration.setInterpolator(d93.f);
            this.F0.addUpdateListener(new gm(this, viewGroup, viewGroup2, (byte) 3));
            this.F0.addListener(new ys1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.F0.start();
        }
    }

    public final void M0() {
        boolean z;
        ed8 ed8Var = this.u1;
        ac8 ac8Var = this.P0;
        if (ac8Var != null) {
            if (ed8Var.c()) {
                ac8Var.a(2131231522);
            } else if (this.a2) {
                ac8Var.a(2131231514);
            } else {
                ac8Var.a(2131232057);
            }
        }
        if (!ed8Var.c() && !this.a2) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        an.T3(1.0f, this.U0, z2, false);
        an.T3(1.0f, this.R0, z2, false);
        an.T3(1.0f, this.W0, z, false);
        an.T3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        float f;
        db4 db4Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        ed8 ed8Var = this.u1;
        if (((ed8Var.c() && !ed8Var.d) || this.d2 > 0) && (db4Var = this.n0) != null) {
            f = view.getScaleY() * (-(db4Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(d93.h);
        this.O1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd8.O0():void");
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > an.M(50.0f) && this.b2 && !an.E && !an.S1()) {
            if (z) {
                this.g2 = i;
                kq7.f1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                kq7.f1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        ed8 ed8Var = this.u1;
        if (z4) {
            if (z) {
                i2 = this.g2;
            } else {
                i2 = this.f2;
            }
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = an.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                ed8Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        db4 db4Var = this.n0;
        if (db4Var instanceof hpd) {
            if (((hpd) db4Var).getEditText().isFocused() && ed8Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.b2 = z2;
        } else {
            this.b2 = false;
            z2 = false;
        }
        if (z2 && this.a2) {
            D0(0);
        }
        if (this.d2 != 0 && !(z3 = this.b2) && z3 != z5 && !this.a2) {
            this.d2 = 0;
            ed8Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.b2 && this.d2 > 0 && this.e2) {
            this.e2 = false;
        }
        M0();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new y18(this, view, (byte) 16)).start();
    }

    public final PointF V() {
        od8 od8Var = this.v0;
        int measuredWidth = od8Var.getMeasuredWidth();
        int measuredHeight = od8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.y1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        ao[] aoVarArr;
        boolean z = this.C1;
        od8 od8Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i < od8Var.getChildCount()) {
                    View childAt = od8Var.getChildAt(i);
                    boolean z3 = childAt instanceof hpd;
                    int i2 = this.l1;
                    if (z3) {
                        CharSequence text = ((hpd) childAt).getText();
                        if (text instanceof Spanned) {
                            for (ao aoVar : (ao[]) ((Spanned) text).getSpans(0, text.length(), ao.class)) {
                                TLRPC.Document document = aoVar.document;
                                if (document == null) {
                                    document = pn.e(i2, aoVar.getDocumentId());
                                }
                                if (document != null) {
                                    pn.g(i2).e(document);
                                }
                                hk4.I(i2);
                                if (urb.u(document, hk4.M(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof fnb) {
                        TLRPC.Document sticker = ((fnb) childAt).getSticker();
                        hk4.I(i2);
                        if (urb.u(sticker, hk4.M(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof k7a) {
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
        for (int i3 = 0; i3 < od8Var.getChildCount(); i3++) {
            View childAt2 = od8Var.getChildAt(i3);
            if (childAt2 instanceof db4) {
                ((db4) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        qsd.X(textView, ord.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final jf1 Y() {
        v5b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        jf1 jf1Var = new jf1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new l0c(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        uc8 uc8Var = new uc8(this, (byte) 2);
        jf1Var.B0 = (int) (0.5f * f);
        jf1Var.C0 = (int) (f * 2.0f);
        jf1Var.D0 = uc8Var;
        jf1Var.E0 = true;
        jf1Var.setStickyX(2);
        jf1Var.setDelegate(this);
        jf1Var.setMaxWidth(this.x1 - an.M(32.0f));
        jf1Var.setTypeface(rn8.e(this.l1).j);
        jf1Var.setType(3);
        ef1 ef1Var = this.Q1;
        if (ef1Var != null) {
            ef1Var.b(jf1Var);
        } else {
            final bl3 bl3Var = this.S1;
            Objects.requireNonNull(bl3Var);
            jf1Var.setPositionProvider(new ha8(bl3Var, (byte) 2));
            jf1Var.setOnEditing(new qhe() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            bl3Var.r(((Boolean) obj).booleanValue());
                            return;
                        default:
                            bl3Var.J0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            jf1Var.setOnSeek(new qhe() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            bl3Var.r(((Boolean) obj).booleanValue());
                            return;
                        default:
                            bl3Var.J0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.v0.addView(jf1Var, tzg.c(-2.0f, -2));
        A0(jf1Var, 1);
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            jf1Var.j(1.0f / l17Var.c);
            jf1Var.f(-(l17Var.k + l17Var.d));
        }
        return jf1Var;
    }

    public final sj6 Z(gj6 gj6Var) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        od8 od8Var = this.v0;
        if (od8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = od8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - an.M(58.0f);
        sj6 sj6Var = new sj6(getContext(), K0, this.l1, gj6Var, f / 360.0f, M);
        if (K0.x == od8Var.getMeasuredWidth() / 2.0f) {
            sj6Var.setStickyX(2);
        }
        if (K0.y == od8Var.getMeasuredHeight() / 2.0f) {
            sj6Var.setStickyY(2);
        }
        l0c l0cVar = this.g1;
        if (l0cVar != null && (i = l0cVar.a) != -47814) {
            sj6Var.setColor(i);
        }
        sj6Var.setDelegate(this);
        sj6Var.setMaxWidth(M);
        od8Var.addView(sj6Var, tzg.c(-2.0f, -2));
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            sj6Var.j(1.0f / l17Var.c);
            sj6Var.f(-(l17Var.k + l17Var.d));
        }
        return sj6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final wq6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        od8 od8Var = this.v0;
        if (od8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = od8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - an.M(58.0f);
        wq6 wq6Var = new wq6(getContext(), K0, this.l1, messageMedia, mediaArea, f / 240.0f, M);
        if (K0.x == od8Var.getMeasuredWidth() / 2.0f) {
            wq6Var.setStickyX(2);
        }
        if (K0.y == od8Var.getMeasuredHeight() / 2.0f) {
            wq6Var.setStickyY(2);
        }
        l0c l0cVar = this.g1;
        if (l0cVar != null && (i = l0cVar.a) != -47814) {
            wq6Var.setColor(i);
        }
        wq6Var.setDelegate(this);
        wq6Var.setMaxWidth(M);
        od8Var.addView(wq6Var, tzg.c(-2.0f, -2));
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            wq6Var.j(1.0f / l17Var.c);
            wq6Var.f(-(l17Var.k + l17Var.d));
        }
        return wq6Var;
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
    }

    @Override
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final nq8 b0(String str, boolean z) {
        float f;
        v5b v5bVar;
        this.V1 = true;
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
        od8 od8Var = this.v0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.x1, od8Var.getMeasuredWidth()) * 0.5d);
            v5bVar = new v5b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, od8Var.getMeasuredHeight()) * 0.5d);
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
        od8Var.addView(nq8Var);
        W();
        return nq8Var;
    }

    @Override
    public final void c(int i) {
        db4 db4Var = this.n0;
        if (db4Var instanceof hpd) {
            A0((hpd) db4Var, i);
            rn8 e = rn8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final hl9 c0(boolean z) {
        String str;
        v5b v5bVar = new v5b(an.M(106.0f), an.M(106.0f));
        PointF V = V();
        od8 od8Var = this.v0;
        if (od8Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < od8Var.getChildCount(); i++) {
                    View childAt = od8Var.getChildAt(i);
                    if (w0h.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < an.M(6.0f)) {
                        break;
                    }
                }
                V.x = (od8Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (od8Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, od8Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, od8Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? db4Var = new db4(getContext(), V);
        db4Var.w0 = new stb(db4Var);
        db4Var.x0 = new stb(db4Var);
        db4Var.y0 = new el9(db4Var);
        db4Var.z0 = new el9(db4Var);
        go goVar = new go((View) db4Var);
        db4Var.B0 = goVar;
        go goVar2 = new go((View) db4Var);
        db4Var.C0 = goVar2;
        db4Var.E0 = 1.0f;
        db4Var.v0 = v5bVar;
        goVar2.f(true, 1.0f);
        goVar.f(true, 1.0f);
        ArrayList arrayList = q57.e0(mfe.w0).h;
        el9 el9Var = db4Var.y0;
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
        jm9 b = jm9.b(str);
        db4Var.A0 = b;
        el9Var.e(b);
        db4Var.k();
        db4Var.setDelegate(this);
        od8Var.addView(db4Var);
        W();
        if (z) {
            u0(db4Var);
            w0(db4Var);
        }
        return db4Var;
    }

    public final k7a d0(String str, boolean z) {
        float f;
        this.V1 = true;
        this.X1 = true;
        h0();
        od8 od8Var = this.v0;
        int measuredWidth = od8Var.getMeasuredWidth();
        od8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * f);
        v5b v5bVar = new v5b(floor, floor);
        k7a k7aVar = new k7a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - an.M(16.0f), (v5bVar.b / 2.0f) + an.M(72.0f)), v5bVar, str);
        k7aVar.setDelegate(this);
        od8Var.addView(k7aVar);
        W();
        if (z) {
            u0(k7aVar);
            post(new xc8(this, k7aVar, (byte) 0));
        }
        this.X1 = false;
        return k7aVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        l17 l17Var;
        int i = 0;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (l17Var = this.j0) != null) {
            canvas.save();
            if (!this.r0) {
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
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - an.M(48.0f))) - scaleY) / 2.0f) + an.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final ld8 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        l17 l17Var = this.j0;
        if (l17Var != null) {
            f = -(l17Var.k + l17Var.d);
            f2 = 0.75f / l17Var.c;
        } else {
            f = 0.0f;
        }
        qb6 qb6Var = new qb6(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? fnbVar = new fnb(context, qb6Var.a, qb6Var.c, qb6Var.b, new v5b(floor, floor), document, obj);
        boolean N4 = vh7.N4(document);
        ImageReceiver imageReceiver = fnbVar.C0;
        if (N4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.l0(12);
        fnbVar.setDelegate(this);
        this.v0.addView(fnbVar);
        W();
        return fnbVar;
    }

    public final hpd f0(boolean z) {
        v5b paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        hpd hpdVar = new hpd(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        uc8 uc8Var = new uc8(this, (byte) 0);
        hpdVar.B0 = (int) (0.5f * f);
        hpdVar.C0 = (int) (f * 2.0f);
        hpdVar.D0 = uc8Var;
        float f2 = K0.x;
        od8 od8Var = this.v0;
        if (f2 == od8Var.getMeasuredWidth() / 2.0f) {
            hpdVar.setStickyX(2);
        }
        if (K0.y == od8Var.getMeasuredHeight() / 2.0f) {
            hpdVar.setStickyY(2);
        }
        hpdVar.setDelegate(this);
        hpdVar.setMaxWidth(this.x1 - an.M(32.0f));
        int i = this.l1;
        hpdVar.setTypeface(rn8.e(i).j);
        hpdVar.setType(rn8.e(i).h);
        od8Var.addView(hpdVar, tzg.c(-2.0f, -2));
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            hpdVar.j(1.0f / l17Var.c);
            hpdVar.f(-(l17Var.k + l17Var.d));
        }
        if (z) {
            u0(hpdVar);
            hpdVar.q();
            x0(hpdVar, false);
            hpdVar.getFocusedView().requestFocus();
            an.J3(hpdVar.getFocusedView());
            this.o0 = true;
            int i2 = rn8.e(i).g;
            ac8 ac8Var = this.P0;
            ac8Var.d(i2, true);
            ac8Var.setOutlineType(rn8.e(i).h);
        }
        return hpdVar;
    }

    public final d4f g0(a4f a4fVar) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        od8 od8Var = this.v0;
        if (od8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = od8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - an.M(58.0f);
        d4f d4fVar = new d4f(getContext(), K0, this.l1, a4fVar, f / 240.0f, M);
        if (K0.x == od8Var.getMeasuredWidth() / 2.0f) {
            d4fVar.setStickyX(2);
        }
        if (K0.y == od8Var.getMeasuredHeight() / 2.0f) {
            d4fVar.setStickyY(2);
        }
        l0c l0cVar = this.g1;
        if (l0cVar != null && (i = l0cVar.a) != -47814) {
            d4fVar.setColor(i);
        }
        d4fVar.setDelegate(this);
        d4fVar.setMaxWidth(M);
        od8Var.addView(d4fVar, tzg.c(-2.0f, -2));
        W();
        l17 l17Var = this.j0;
        if (l17Var != null) {
            d4fVar.j(1.0f / l17Var.c);
            d4fVar.f(-(l17Var.k + l17Var.d));
        }
        return d4fVar;
    }

    public int getAdditionalBottom() {
        return an.M(24.0f);
    }

    public int getAdditionalTop() {
        return an.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.s0.c(true, false);
    }

    public View getBottomLayout() {
        return this.x0;
    }

    public View getCancelView() {
        return this.e0;
    }

    public float getCropRotation() {
        l17 l17Var = this.j0;
        if (l17Var != null) {
            return l17Var.d + l17Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public View getEntitiesView() {
        return this.v0;
    }

    public long getLcm() {
        return this.K0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        ao[] aoVarArr;
        od8 od8Var = this.v0;
        int childCount = od8Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = od8Var.getChildAt(i);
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
                                document = pn.e(this.l1, aoVar.getDocumentId());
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
        return Arrays.asList(this.s0, this.t0, this.v0, this.u0);
    }

    public View getRenderInputView() {
        return this.t0;
    }

    public zr9 getRenderView() {
        return this.s0;
    }

    public db4 getSelectedEntity() {
        return this.n0;
    }

    public View getSelectionEntitiesView() {
        return this.u0;
    }

    public View getTextDimView() {
        return this.B0;
    }

    public View getTopLayout() {
        return this.w0;
    }

    public View getWeightChooserView() {
        return this.H0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.W1) {
            return false;
        }
        if (this.n0 != null) {
            x0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.s0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        int i = 0;
        while (true) {
            od8 od8Var = this.v0;
            if (i < od8Var.getChildCount()) {
                View childAt = od8Var.getChildAt(i);
                if (childAt instanceof k7a) {
                    if (this.n0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(d93.h).withEndAction(new xc8(this, (k7a) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(db4 db4Var) {
        return x0(db4Var, true);
    }

    public abstract void i0();

    public final fh7 j0() {
        int i = 0;
        while (true) {
            od8 od8Var = this.v0;
            if (i < od8Var.getChildCount()) {
                View childAt = od8Var.getChildAt(i);
                if (childAt instanceof fh7) {
                    return (fh7) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.urb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sd8.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, urb):android.graphics.Bitmap");
    }

    public final boolean l0() {
        if (!this.h0.a() && !this.V1) {
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        if (this.a2) {
            D0(0);
        }
        if (z) {
            j94 j94Var = this.Z1;
            if (j94Var != null && j94Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new mc8(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new hd8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        j94 j94Var;
        if (!this.a2 && (j94Var = this.Z1) != null && j94Var.getVisibility() != 8) {
            this.Z1.setVisibility(8);
        }
        int i = this.d2;
        this.d2 = 0;
        if (i != 0) {
            this.u1.a();
        }
    }

    @Override
    public final boolean o() {
        return !(this.n0 instanceof fh7);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        ef1 ef1Var = this.Q1;
        if (ef1Var != null) {
            ef1Var.f(null);
            ff1 ff1Var = ef1Var.c;
            if (ff1Var != null) {
                ff1Var.e();
                ef1Var.c = null;
            }
            ef1Var.a.r(false);
        }
        this.S1.r(false);
        vl9 vl9Var = this.F1;
        if (vl9Var != null) {
            an.F2(vl9Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ze1 ze1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = an.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.g0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.l0.a;
        db4 db4Var = this.n0;
        if (db4Var != null) {
            db4Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        ef1 ef1Var = this.Q1;
        if (ef1Var != null && (ze1Var = ef1Var.e) != null) {
            ze1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), 1073741824));
        cd8 cd8Var = this.w0;
        cd8Var.setPadding(cd8Var.getPaddingLeft(), an.M(12.0f), cd8Var.getPaddingRight(), cd8Var.getPaddingBottom());
        measureChild(cd8Var, i, i2);
        this.k0 = false;
        if (an.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (an.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(rn8 rn8Var, Integer num) {
        rn8Var.h(num.intValue(), true);
        rn8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(rn8Var.d());
        this.z1 = null;
    }

    public final void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.I1) {
            if (this.F1.getReactionsWindow() != null && !this.F1.getReactionsWindow().r) {
                this.F1.b();
                return true;
            }
            I0(false);
            return true;
        } else if (this.h1) {
            C0(false);
            return true;
        } else if (this.a2) {
            m0(true);
            return true;
        } else if (!this.o0) {
            return false;
        } else {
            if (this.q0) {
                this.q0 = false;
                this.u1.b(true);
                return false;
            }
            x0(null, true);
            return true;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.k0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(p31 p31Var) {
        boolean z = p31Var instanceof j31;
        vd8 vd8Var = this.H0;
        if (!z && !(p31Var instanceof l31)) {
            vd8Var.b(0.05f, 1.0f);
        } else {
            vd8Var.b(0.4f, 1.75f);
        }
        vd8Var.setDrawCenter(!(p31Var instanceof o31));
        nd8 nd8Var = this.s0;
        if (nd8Var.getCurrentBrush() instanceof o31) {
            this.G0 = true;
        }
        nd8Var.setBrush(p31Var);
        l0c l0cVar = this.g1;
        int i = l0cVar.a;
        l0cVar.a = rn8.e(this.l1).c();
        l0cVar.c = this.I0.get();
        y0(l0cVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(po0 po0Var) {
        this.K1 = po0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.W1 != z) {
            this.W1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            od8 od8Var = this.v0;
            if (i < od8Var.getChildCount()) {
                View childAt = od8Var.getChildAt(i);
                if (childAt instanceof fnb) {
                    ImageReceiver imageReceiver = ((fnb) childAt).C0;
                    qj9 x = imageReceiver.x();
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
        if (z != this.E1) {
            this.E1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.r1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.q1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.b2 && !this.a2) {
            this.V1 = true;
            f0(true);
            return;
        }
        if (this.a2) {
            db4 db4Var = this.n0;
            if (db4Var instanceof hpd) {
                this.u1.e = true;
                an.J3(((hpd) db4Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new w07(this, (byte) 11), 350L);
        id8 id8Var = new id8(this, getContext(), this.m1, i);
        this.U1 = id8Var;
        kvb kvbVar = this.s1;
        Objects.requireNonNull(kvbVar);
        id8Var.v1 = new j35(kvbVar, (byte) 28);
        boolean[] zArr = {true};
        id8Var.setOnDismissListener(new za6(this, zArr, i, (byte) 1));
        id8Var.x1 = new wc8(this);
        id8Var.F0(new q(this, zArr, id8Var, (byte) 2));
        id8Var.show();
        s0(true);
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.s0.getParent();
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

    public final void u0(db4 db4Var) {
        this.h0.b(db4Var.getUUID(), new tc8(this, db4Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override
    public final int[] v(db4 db4Var) {
        int[] iArr = this.Y1;
        iArr[0] = (int) db4Var.getPosition().x;
        iArr[1] = (int) db4Var.getPosition().y;
        return iArr;
    }

    public final void v0(db4 db4Var) {
        db4 db4Var2 = this.n0;
        if (db4Var == db4Var2 && db4Var2 != null) {
            db4Var2.l(db4Var2.r0, false);
            x0(null, true);
            if (db4Var instanceof hpd) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(db4Var);
        W();
        if (db4Var != null) {
            UUID uuid = db4Var.getUUID();
            lde ldeVar = this.h0;
            ldeVar.b.remove(uuid);
            ldeVar.c.remove(uuid);
            an.h3(new g8e(ldeVar, (byte) 5));
        }
        vd8 vd8Var = this.H0;
        zo4 zo4Var = this.I0;
        vd8Var.setValueOverride(zo4Var);
        vd8Var.setShowPreview(true);
        float f = zo4Var.get();
        l0c l0cVar = this.g1;
        l0cVar.c = f;
        y0(l0cVar, null, false);
        if (!this.X1 && (db4Var instanceof k7a)) {
            lvb lvbVar = ((qub) this).k2;
            bvb bvbVar = lvbVar.b1;
            if (bvbVar != null) {
                bvbVar.s(null, null, true);
            }
            qub qubVar = lvbVar.z1;
            if (qubVar != null) {
                qubVar.h0();
            }
            cvb cvbVar = lvbVar.g1;
            if (cvbVar != null) {
                cvbVar.setHasRoundVideo(false);
            }
            urb urbVar = lvbVar.O1;
            if (urbVar != null) {
                File file = urbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    urbVar = lvbVar.O1;
                    urbVar.o0 = null;
                }
                if (urbVar.p0 != null) {
                    try {
                        new File(lvbVar.O1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    lvbVar.O1.p0 = null;
                }
            }
        }
    }

    @Override
    public final rn8 w() {
        return rn8.e(this.l1);
    }

    public final void w0(db4 db4Var) {
        x0(db4Var, true);
    }

    public final boolean x0(db4 db4Var, boolean z) {
        boolean z2;
        owd owdVar;
        owd owdVar2;
        vl9 vl9Var;
        int i;
        int i2;
        boolean z3 = db4Var instanceof hpd;
        int i3 = 0;
        if (z3 && ((i2 = this.D0) != -1 ? i2 != 2 : this.C0 != 2)) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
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
            ac8 ac8Var = this.P0;
            ac8Var.setAlignment(i);
            jc8 typeface = hpdVar.getTypeface();
            if (typeface != null) {
                ac8Var.setTypeface(typeface.a);
            }
            ac8Var.e(hpdVar.getType(), true);
            this.y0.invalidate();
        }
        db4 db4Var2 = this.n0;
        if (db4Var2 != null) {
            if (db4Var2 == db4Var) {
                if (!db4Var.i0) {
                    if (db4Var instanceof wq6) {
                        wq6 wq6Var = (wq6) db4Var;
                        wq6Var.setType((wq6Var.getType() + 1) % wq6Var.getTypesCount());
                        return true;
                    } else if (db4Var instanceof d4f) {
                        d4f d4fVar = (d4f) db4Var;
                        d4fVar.setType((d4fVar.getType() + 1) % d4fVar.getTypesCount());
                        return true;
                    } else if (db4Var instanceof sj6) {
                        sj6 sj6Var = (sj6) db4Var;
                        hj6 hj6Var = sj6Var.v0;
                        if (hj6Var.e()) {
                            if (hj6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            hj6Var.setPreviewType(i3);
                            return true;
                        }
                        sj6Var.setType(sj6Var.getNextType());
                        return true;
                    } else if (!this.o0) {
                        if (db4Var instanceof hpd) {
                            this.q0 = true;
                            i0();
                            return true;
                        } else if (db4Var instanceof hl9) {
                            hl9 hl9Var = (hl9) db4Var;
                            if (this.I1 && this.G1 == db4Var) {
                                hl9Var.q(true);
                                return true;
                            }
                            hl9 hl9Var2 = this.G1;
                            if (hl9Var2 != null && hl9Var2 != hl9Var && (vl9Var = this.F1) != null) {
                                vl9Var.animate().alpha(0.0f).setListener(new fd8(vl9Var, (byte) 0));
                                this.F1 = null;
                                this.I1 = false;
                                this.H1 = 0.0f;
                            }
                            if (this.F1 == null) {
                                vl9 vl9Var2 = new vl9(2, this.l1, new gx0(new ua3(), (byte) 2), getContext(), LaunchActivity.R());
                                this.F1 = vl9Var2;
                                to0 to0Var = new to0(this.K1, vl9Var2, 0, false);
                                this.F1.setPadding(0, an.M(22.0f), 0, an.M(22.0f));
                                this.s1.addView(this.F1, tzg.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(gr2.p(-16777216, 120));
                                this.F1.setDelegate(new gd8(this, to0Var, paint));
                                this.F1.m(null, null, true);
                            }
                            this.F1.setFragment(LaunchActivity.R());
                            this.G1 = hl9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(db4Var2);
                            return true;
                        }
                    } else if (db4Var2 instanceof hpd) {
                        an.J3(((hpd) db4Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            db4Var2.l(db4Var2.r0, false);
            db4 db4Var3 = this.n0;
            if (db4Var3 instanceof hpd) {
                ((hpd) db4Var3).r();
                if (!z3) {
                    this.o0 = false;
                    an.x1(((hpd) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((db4Var3 instanceof k7a) && (owdVar2 = ((qub) this).k2.d1) != null) {
                owdVar2.r(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        db4 db4Var4 = this.n0;
        this.n0 = db4Var;
        if ((db4Var4 instanceof hpd) && TextUtils.isEmpty(((hpd) db4Var4).getText()) && !(db4Var4 instanceof jf1)) {
            v0(db4Var4);
        }
        db4 db4Var5 = this.n0;
        if (db4Var4 != db4Var5 && (db4Var5 instanceof k7a) && (owdVar = ((qub) this).k2.d1) != null) {
            owdVar.r(true);
        }
        db4 db4Var6 = this.n0;
        zo4 zo4Var = this.I0;
        l0c l0cVar = this.g1;
        vd8 vd8Var = this.H0;
        if (db4Var6 != null) {
            cd8 cd8Var = this.u0;
            db4Var6.r0 = cd8Var;
            db4Var6.l(cd8Var, true);
            db4 db4Var7 = this.n0;
            if (db4Var7 instanceof hpd) {
                hpd hpdVar2 = (hpd) db4Var7;
                hpdVar2.getSwatch().c = l0cVar.c;
                hpdVar2.E0 = false;
                z0(hpdVar2.getSwatch());
                setTextWeightRange(hpdVar2);
                vd8Var.setValueOverride(new eb6(hpdVar2, (int) (this.l0.a / 9.0f), (byte) 1));
                vd8Var.setShowPreview(false);
            } else {
                vd8Var.setValueOverride(zo4Var);
                vd8Var.setShowPreview(true);
                l0cVar.c = zo4Var.get();
                y0(l0cVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && this.D0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.h1) {
                C0(false);
            }
            L0(0);
            vd8Var.setValueOverride(zo4Var);
            vd8Var.setShowPreview(true);
            l0cVar.c = zo4Var.get();
            y0(l0cVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(l0c l0cVar, Integer num, boolean z) {
        l0c l0cVar2 = this.g1;
        if (l0cVar2 != l0cVar) {
            l0cVar2.a = l0cVar.a;
            l0cVar2.b = l0cVar.b;
            l0cVar2.c = l0cVar.c;
            int i = this.l1;
            rn8.e(i).h(l0cVar.a, true);
            rn8.e(i).j(l0cVar.c);
        }
        int i2 = l0cVar.a;
        nd8 nd8Var = this.s0;
        nd8Var.setColor(i2);
        nd8Var.setBrushSize(l0cVar.c);
        int i3 = l0cVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new z94(this, num, i3, (byte) 3));
            duration.start();
        } else {
            bd8 bd8Var = this.x0;
            if (bd8Var != null) {
                bd8Var.invalidate();
            }
        }
        db4 db4Var = this.n0;
        if (db4Var instanceof hpd) {
            if (!this.P1) {
                ((hpd) db4Var).setSwatch(new l0c(l0cVar.b, l0cVar.c, l0cVar.a));
            }
        } else if (z) {
            if (db4Var instanceof wq6) {
                ((wq6) db4Var).setColor(l0cVar.a);
                ((wq6) this.n0).setType(3);
            } else if (db4Var instanceof d4f) {
                ((d4f) db4Var).setColor(l0cVar.a);
                ((d4f) this.n0).setType(3);
            } else if (db4Var instanceof sj6) {
                ((sj6) db4Var).setColor(l0cVar.a);
                ((sj6) this.n0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new uc8(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(l0c l0cVar) {
        y0(l0cVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
