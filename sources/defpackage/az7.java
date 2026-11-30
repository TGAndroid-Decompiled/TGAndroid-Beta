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
public abstract class az7 extends kpa implements lx7, o44, hx7, ipa, feb {
    public final jy7 A0;
    public ArrayList A1;
    public final vy7 B0;
    public int B1;
    public final FrameLayout C0;
    public int C1;
    public final wy7 D0;
    public bn2 D1;
    public final jy7 E0;
    public final boolean E1;
    public final FrameLayout F0;
    public final File F1;
    public f7 G0;
    public final boolean G1;
    public final View H0;
    public final boolean H1;
    public int I0;
    public boolean I1;
    public int J0;
    public q69 J1;
    public float K0;
    public a69 K1;
    public ValueAnimator L0;
    public float L1;
    public boolean M0;
    public boolean M1;
    public final dz7 N0;
    public boolean N1;
    public final ui4 O0;
    public tl0 O1;
    public final int P0;
    public final n00 P1;
    public BigInteger Q0;
    public final ydb Q1;
    public TextView R0;
    public boolean R1;
    public TextView S0;
    public ObjectAnimator S1;
    public TextView T0;
    public boolean T1;
    public final mx7 U0;
    public final ic1 U1;
    public final jx7 V0;
    public final rab V1;
    public final ux7 W0;
    public final hk4 W1;
    public final ImageView X0;
    public final float[] X1;
    public final TextView Y0;
    public py7 Y1;
    public final TextView Z0;
    public boolean Z1;
    public final TextView a1;
    public boolean a2;
    public final Paint b1;
    public boolean b2;
    public final Paint c1;
    public final int[] c2;
    public float d1;
    public x24 d2;
    public boolean e1;
    public boolean e2;
    public hsa f1;
    public boolean f2;
    public final ky7 g1;
    public boolean g2;
    public final Paint h1;
    public int h2;
    public final Paint i1;
    public boolean i2;
    public final Paint j1;
    public int j2;
    public final zw7 k0;
    public final yib k1;
    public int k2;
    public final ex7 l0;
    public boolean l1;
    public int l2;
    public final Bitmap m0;
    public hsa m1;
    public boolean m2;
    public final sbc n0;
    public float n1;
    public final ep3 o0;
    public final Paint o1;
    public final jp6 p0;
    public final int p1;
    public boolean q0;
    public final tl5 q1;
    public cpa r0;
    public m8 r1;
    public boolean s0;
    public zy7 s1;
    public q44 t0;
    public Rect t1;
    public boolean u0;
    public Runnable u1;
    public int v0;
    public Runnable v1;
    public boolean w0;
    public final ieb w1;
    public final boolean x0;
    public AnimatorSet x1;
    public final uy7 y0;
    public final ly7 y1;
    public final sb z0;
    public rab z1;

    public az7(Context context, boolean z, File file, boolean z2, boolean z3, ieb iebVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, rab rabVar, int i3, int i4, jp6 jp6Var, tl0 tl0Var, g63 g63Var, n00 n00Var, ydb ydbVar) {
        super(context, activity);
        kz7 kz7Var;
        tl0 tl0Var2;
        int i5;
        this.I0 = 0;
        this.J0 = -1;
        final ndb ndbVar = (ndb) this;
        ui4 ui4Var = new ui4(ndbVar, (byte) 19);
        this.O0 = ui4Var;
        Paint paint = new Paint(1);
        this.b1 = paint;
        Paint paint2 = new Paint(1);
        this.c1 = paint2;
        this.h1 = new Paint(1);
        this.i1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.j1 = paint3;
        yib yibVar = new yib(1.0f, 0.016773745f, -1);
        this.k1 = yibVar;
        this.o1 = new Paint(1);
        hk4 hk4Var = new hk4(ndbVar, (byte) 22);
        this.W1 = hk4Var;
        this.X1 = new float[2];
        this.a2 = false;
        this.c2 = new int[2];
        new uj7(ndbVar, (byte) 3);
        setDelegate(this);
        this.O1 = tl0Var;
        this.P1 = n00Var;
        this.E1 = z;
        this.F1 = file;
        this.G1 = z2;
        this.H1 = z3;
        this.w1 = iebVar;
        this.B1 = i3;
        this.C1 = i4;
        this.Q1 = ydbVar;
        this.p1 = i;
        if (z2 && !z3 && rabVar != null && rabVar.L != null && !rabVar.v()) {
            this.V1 = rabVar;
            File file2 = rabVar.L;
            ic1 ic1Var = (file2 != null && file2.exists() && DictationAsr.x(i) && ao3.h()) ? new ic1(file2, hk4Var) : null;
            this.U1 = ic1Var;
            if (ic1Var != null) {
                ic1Var.d = new zx7(ndbVar, (byte) 0);
            }
        }
        tl5 tl5Var = new tl5(g63Var);
        this.q1 = tl5Var;
        this.p0 = jp6Var;
        this.x0 = context instanceof BubbleActivity;
        y88 e = y88.e(i);
        e.i(0, true);
        yibVar.a = e.c();
        yibVar.c = e.i;
        ep3 ep3Var = new ep3("Paint", true);
        this.o0 = ep3Var;
        this.m0 = bitmap;
        this.P0 = i2;
        sbc sbcVar = new sbc();
        this.n0 = sbcVar;
        sbcVar.a = new gn6(ndbVar, (byte) 26);
        View view = new View(context);
        this.H0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        kz7 kz7Var2 = new kz7(getPaintingSize(), null, i2, tl0Var);
        if (rabVar == null || !rabVar.u) {
            kz7Var = kz7Var2;
            tl0Var2 = tl0Var;
        } else {
            kz7Var = kz7Var2;
            tl0Var2 = null;
        }
        uy7 uy7Var = new uy7(ndbVar, context, kz7Var, bitmap, bitmap2, tl0Var2);
        this.y0 = uy7Var;
        uy7Var.setDelegate(new jj3(ndbVar, (byte) 23));
        uy7Var.setUndoStore(sbcVar);
        uy7Var.setQueue(ep3Var);
        uy7Var.setVisibility(4);
        sb sbVar = new sb((byte) 24, context, ndbVar);
        this.z0 = sbVar;
        sbVar.setVisibility(4);
        vy7 vy7Var = new vy7(ndbVar, context, new e44(ndbVar, (byte) 20));
        this.B0 = vy7Var;
        this.z1 = rabVar;
        this.A1 = arrayList;
        if (this.B1 > 0 && this.C1 > 0) {
            G0();
        }
        vy7Var.setVisibility(4);
        this.A0 = new jy7(ndbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.C0 = frameLayout;
        frameLayout.setPadding(gl.M(4.0f), gl.M(12.0f), gl.M(4.0f), gl.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, que.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.X0 = imageView;
        imageView.setImageResource(2131232550);
        imageView.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        imageView.setBackground(pqb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ndb ndbVar2 = ndbVar;
                switch (b) {
                    case 0:
                        if (ndbVar2.l1) {
                            ndbVar2.H0(false);
                            return;
                        } else if (ndbVar2.e2) {
                            ndbVar2.s0(true);
                            return;
                        } else if (ndbVar2.u0) {
                            ndbVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = ndbVar2.v1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        uy7 uy7Var2 = ndbVar2.y0;
                        if (uy7Var2 != null && (uy7Var2.getCurrentBrush() instanceof v01)) {
                            uy7Var2.b();
                            ndbVar2.U0.setSelectedIndex(1);
                            ndbVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        ndbVar2.n0.c();
                        return;
                    case 2:
                        uy7 uy7Var3 = ndbVar2.y0;
                        sbc sbcVar2 = ndbVar2.n0;
                        if (sbcVar2.a()) {
                            if (uy7Var3 != null && (uy7Var3.getCurrentBrush() instanceof v01)) {
                                uy7Var3.b();
                                ndbVar2.U0.setSelectedIndex(1);
                                ndbVar2.s((w01) w01.a.get(0));
                            }
                            if (uy7Var3 != null) {
                                uy7Var3.a();
                            }
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            ndbVar2.B0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        q44 q44Var = ndbVar2.t0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (ndbVar2.e2) {
                            ndbVar2.s0(false);
                        }
                        ndbVar2.B0(ndbVar2.t0);
                        ndbVar2.C0(null, true);
                        return;
                    default:
                        ndbVar2.C0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, que.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(pqb.f0(822083583, 7, -1));
        linearLayout.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131746986, null));
        linearLayout.addView(me4.k(context, 2131232551), que.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, que.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new x00((byte) 12));
        frameLayout.addView(linearLayout, que.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.Y0 = textView2;
        textView2.setBackground(pqb.f0(822083583, 7, -1));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setText(sc6.M0(2131746998, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ndb ndbVar2 = ndbVar;
                switch (b) {
                    case 0:
                        if (ndbVar2.l1) {
                            ndbVar2.H0(false);
                            return;
                        } else if (ndbVar2.e2) {
                            ndbVar2.s0(true);
                            return;
                        } else if (ndbVar2.u0) {
                            ndbVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = ndbVar2.v1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        uy7 uy7Var2 = ndbVar2.y0;
                        if (uy7Var2 != null && (uy7Var2.getCurrentBrush() instanceof v01)) {
                            uy7Var2.b();
                            ndbVar2.U0.setSelectedIndex(1);
                            ndbVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        ndbVar2.n0.c();
                        return;
                    case 2:
                        uy7 uy7Var3 = ndbVar2.y0;
                        sbc sbcVar2 = ndbVar2.n0;
                        if (sbcVar2.a()) {
                            if (uy7Var3 != null && (uy7Var3.getCurrentBrush() instanceof v01)) {
                                uy7Var3.b();
                                ndbVar2.U0.setSelectedIndex(1);
                                ndbVar2.s((w01) w01.a.get(0));
                            }
                            if (uy7Var3 != null) {
                                uy7Var3.a();
                            }
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            ndbVar2.B0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        q44 q44Var = ndbVar2.t0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (ndbVar2.e2) {
                            ndbVar2.s0(false);
                        }
                        ndbVar2.B0(ndbVar2.t0);
                        ndbVar2.C0(null, true);
                        return;
                    default:
                        ndbVar2.C0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = km8.l(frameLayout, textView2, que.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.Z0 = l;
        l.setBackground(pqb.f0(822083583, 7, -1));
        l.setText(sc6.M0(2131752058, null));
        l.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(gl.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ndb ndbVar2 = ndbVar;
                switch (b) {
                    case 0:
                        if (ndbVar2.l1) {
                            ndbVar2.H0(false);
                            return;
                        } else if (ndbVar2.e2) {
                            ndbVar2.s0(true);
                            return;
                        } else if (ndbVar2.u0) {
                            ndbVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = ndbVar2.v1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        uy7 uy7Var2 = ndbVar2.y0;
                        if (uy7Var2 != null && (uy7Var2.getCurrentBrush() instanceof v01)) {
                            uy7Var2.b();
                            ndbVar2.U0.setSelectedIndex(1);
                            ndbVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        ndbVar2.n0.c();
                        return;
                    case 2:
                        uy7 uy7Var3 = ndbVar2.y0;
                        sbc sbcVar2 = ndbVar2.n0;
                        if (sbcVar2.a()) {
                            if (uy7Var3 != null && (uy7Var3.getCurrentBrush() instanceof v01)) {
                                uy7Var3.b();
                                ndbVar2.U0.setSelectedIndex(1);
                                ndbVar2.s((w01) w01.a.get(0));
                            }
                            if (uy7Var3 != null) {
                                uy7Var3.a();
                            }
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            ndbVar2.B0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        q44 q44Var = ndbVar2.t0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (ndbVar2.e2) {
                            ndbVar2.s0(false);
                        }
                        ndbVar2.B0(ndbVar2.t0);
                        ndbVar2.C0(null, true);
                        return;
                    default:
                        ndbVar2.C0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = km8.l(frameLayout, l, que.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.a1 = l2;
        l2.setBackground(pqb.f0(822083583, 7, -1));
        l2.setText(sc6.M0(2131751311, null));
        l2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(gl.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ndb ndbVar2 = ndbVar;
                switch (b) {
                    case 0:
                        if (ndbVar2.l1) {
                            ndbVar2.H0(false);
                            return;
                        } else if (ndbVar2.e2) {
                            ndbVar2.s0(true);
                            return;
                        } else if (ndbVar2.u0) {
                            ndbVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = ndbVar2.v1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        uy7 uy7Var2 = ndbVar2.y0;
                        if (uy7Var2 != null && (uy7Var2.getCurrentBrush() instanceof v01)) {
                            uy7Var2.b();
                            ndbVar2.U0.setSelectedIndex(1);
                            ndbVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        ndbVar2.n0.c();
                        return;
                    case 2:
                        uy7 uy7Var3 = ndbVar2.y0;
                        sbc sbcVar2 = ndbVar2.n0;
                        if (sbcVar2.a()) {
                            if (uy7Var3 != null && (uy7Var3.getCurrentBrush() instanceof v01)) {
                                uy7Var3.b();
                                ndbVar2.U0.setSelectedIndex(1);
                                ndbVar2.s((w01) w01.a.get(0));
                            }
                            if (uy7Var3 != null) {
                                uy7Var3.a();
                            }
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            ndbVar2.B0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        q44 q44Var = ndbVar2.t0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (ndbVar2.e2) {
                            ndbVar2.s0(false);
                        }
                        ndbVar2.B0(ndbVar2.t0);
                        ndbVar2.C0(null, true);
                        return;
                    default:
                        ndbVar2.C0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, que.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        wy7 wy7Var = new wy7(ndbVar, context, e);
        this.D0 = wy7Var;
        wy7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), 0);
        wy7Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(wy7Var, que.e(-1, 104, 80));
        mx7 mx7Var = new mx7(context, (rabVar == null || rabVar.v() || rabVar.u || tl0Var == null) ? false : true);
        this.U0 = mx7Var;
        mx7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        mx7Var.setDelegate(this);
        mx7Var.setSelectedIndex(1);
        wy7Var.addView(mx7Var, que.c(48.0f, -1));
        jx7 jx7Var = new jx7(context);
        this.V0 = jx7Var;
        jx7Var.setPadding(gl.M(16.0f), 0, gl.M(8.0f), 0);
        jx7Var.setVisibility(8);
        jx7Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                ndb ndbVar2 = ndbVar;
                switch (b) {
                    case 0:
                        yib yibVar2 = ndbVar2.k1;
                        ndbVar2.E0(yibVar2);
                        y88.e(i6).j(yibVar2.c);
                        return;
                    default:
                        ndbVar2.V0.setTypeface(y88.e(i6).j);
                        return;
                }
            }
        });
        jx7Var.setAlignment(y88.e(i).g);
        wy7Var.addView(jx7Var, que.c(48.0f, -1));
        jy7 jy7Var = new jy7(ndbVar, context, (byte) 0);
        this.E0 = jy7Var;
        addView(jy7Var, que.c(-1.0f, -1));
        ux7 ux7Var = new ux7(context);
        this.W0 = ux7Var;
        ux7Var.setVisibility(8);
        ux7Var.setOnItemClickListener(new wh4(ndbVar, (byte) 15));
        jx7Var.setTypefaceListView(ux7Var);
        jy7Var.addView(ux7Var, que.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(pqb.v0(pqb.G8, tl5Var));
        ky7 ky7Var = new ky7(ndbVar, context);
        this.g1 = ky7Var;
        ky7Var.setVisibility(8);
        ky7Var.setColorPalette(y88.e(i));
        ky7Var.setColorListener(new gw(ndbVar, (byte) 11));
        wy7Var.addView(ky7Var, que.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        zw7 zw7Var = new zw7(context);
        this.k0 = zw7Var;
        zw7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        zw7Var.setBackground(pqb.f0(1090519039, 1, -1));
        wy7Var.addView(zw7Var, que.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        zw7Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ndb ndbVar2 = ndbVar;
                switch (b) {
                    case 0:
                        if (ndbVar2.l1) {
                            ndbVar2.H0(false);
                            return;
                        } else if (ndbVar2.e2) {
                            ndbVar2.s0(true);
                            return;
                        } else if (ndbVar2.u0) {
                            ndbVar2.C0(null, true);
                            return;
                        } else {
                            Runnable runnable = ndbVar2.v1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        uy7 uy7Var2 = ndbVar2.y0;
                        if (uy7Var2 != null && (uy7Var2.getCurrentBrush() instanceof v01)) {
                            uy7Var2.b();
                            ndbVar2.U0.setSelectedIndex(1);
                            ndbVar2.s((w01) w01.a.get(0));
                            return;
                        }
                        ndbVar2.n0.c();
                        return;
                    case 2:
                        uy7 uy7Var3 = ndbVar2.y0;
                        sbc sbcVar2 = ndbVar2.n0;
                        if (sbcVar2.a()) {
                            if (uy7Var3 != null && (uy7Var3.getCurrentBrush() instanceof v01)) {
                                uy7Var3.b();
                                ndbVar2.U0.setSelectedIndex(1);
                                ndbVar2.s((w01) w01.a.get(0));
                            }
                            if (uy7Var3 != null) {
                                uy7Var3.a();
                            }
                            sbcVar2.c.clear();
                            sbcVar2.b.clear();
                            gl.d3(new l1c(sbcVar2, (byte) 8));
                            ndbVar2.B0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        q44 q44Var = ndbVar2.t0;
                        if (q44Var instanceof hob) {
                            gl.u1(((hob) q44Var).getFocusedView());
                        }
                        if (ndbVar2.e2) {
                            ndbVar2.s0(false);
                        }
                        ndbVar2.B0(ndbVar2.t0);
                        ndbVar2.C0(null, true);
                        return;
                    default:
                        ndbVar2.C0(null, true);
                        return;
                }
            }
        });
        ex7 ex7Var = new ex7(context);
        this.l0 = ex7Var;
        ex7Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        ex7Var.setBackground(pqb.f0(1090519039, 1, -1));
        ex7Var.setOnClickListener(new ix4(ndbVar, context, e, (byte) 12));
        wy7Var.addView(ex7Var, que.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        dz7 dz7Var = new dz7(context);
        this.N0 = dz7Var;
        dz7Var.setColorSwatch(yibVar);
        dz7Var.setRenderView(uy7Var);
        dz7Var.setValueOverride(ui4Var);
        yibVar.c = ui4Var.get();
        dz7Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i6 = i;
                ndb ndbVar2 = ndbVar;
                switch (b) {
                    case 0:
                        yib yibVar2 = ndbVar2.k1;
                        ndbVar2.E0(yibVar2);
                        y88.e(i6).j(yibVar2.c);
                        return;
                    default:
                        ndbVar2.V0.setTypeface(y88.e(i6).j);
                        return;
                }
            }
        });
        addView(dz7Var, que.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.F0 = frameLayout2;
        addView(frameLayout2, que.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(gl.M(2.0f));
        D0(yibVar, null, false);
        s((w01) w01.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = gl.q;
            i5 = 1;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), gl.M(100.0f), (int) (point.y * 0.65d))));
        } else {
            i5 = 1;
        }
        this.y1 = new ly7(ndbVar, iebVar, new s45(ndbVar, iebVar, (byte) 15));
        ix3.C1 = i5;
    }

    public static void F0(hob hobVar, int i) {
        int i2;
        hobVar.setAlign(i);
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
        hobVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = sc6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        hobVar.getEditText().setTextAlignment(i3);
    }

    public ViewGroup getBarView() {
        if (this.I0 == 2) {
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

    private cpa getPaintingSize() {
        cpa cpaVar = this.r0;
        if (cpaVar != null) {
            return cpaVar;
        }
        cpa cpaVar2 = new cpa(1080.0f, 1920.0f);
        this.r0 = cpaVar2;
        return cpaVar2;
    }

    private void setCoverPause(boolean z) {
        int i = 0;
        while (true) {
            vy7 vy7Var = this.B0;
            if (i < vy7Var.getChildCount()) {
                View childAt = vy7Var.getChildAt(i);
                if (childAt instanceof l6b) {
                    ImageReceiver imageReceiver = ((l6b) childAt).z0;
                    j49 y = imageReceiver.y();
                    km m = imageReceiver.m();
                    boolean z2 = !z;
                    imageReceiver.v0 = z2;
                    imageReceiver.u0 = z2;
                    if (y != null) {
                        if (z) {
                            y.stop();
                        } else {
                            y.start();
                        }
                    } else if (m != null) {
                        m.E = z;
                        if (z) {
                            m.x(false);
                            m.stop();
                        } else {
                            m.start();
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
        yib yibVar = this.k1;
        int i2 = yibVar.a;
        yibVar.a = i;
        D0(yibVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new bn(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.v0 = i;
        q44 q44Var = this.t0;
        if (q44Var instanceof hob) {
            ((hob) q44Var).setType(i);
        }
        y88 e = y88.e(this.p1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.V0.e(i, true);
    }

    public void setTextWeightRange(q44 q44Var) {
        boolean z = q44Var instanceof mc1;
        dz7 dz7Var = this.N0;
        if (z) {
            dz7Var.b(0.3f, 1.1f);
        } else {
            dz7Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        f7 f7Var = new f7(this, context);
        this.G0 = f7Var;
        f7Var.setClipToPadding(false);
        this.G0.setOrientation(0);
        this.D0.addView(this.G0, que.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.R0 = textView;
        textView.setText(sc6.M0(2131746996, null).toUpperCase());
        TextView textView2 = this.R0;
        int i = pqb.i6;
        tl5 tl5Var = this.q1;
        nrb.R(textView2, pqb.f0(pqb.v0(i, tl5Var), 7, -1), null, nrb.M(i), tl5Var);
        this.R0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.R0.setTextColor(-1);
        this.R0.setTextSize(1, 14.0f);
        this.R0.setGravity(1);
        this.R0.setTypeface(gl.o());
        this.R0.setSingleLine();
        this.R0.setOnClickListener(new View.OnClickListener(this) {
            public final az7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                az7 az7Var = this.b;
                switch (b) {
                    case 0:
                        az7Var.z0();
                        return;
                    case 1:
                        az7Var.Q0(2);
                        if (!(az7Var.t0 instanceof hob)) {
                            az7Var.Z1 = true;
                            az7Var.l0(true);
                            return;
                        }
                        return;
                    default:
                        if (az7Var.u0) {
                            az7Var.C0(null, true);
                            return;
                        } else {
                            az7Var.Q0(0);
                            return;
                        }
                }
            }
        });
        this.G0.addView(this.R0, que.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.S0 = textView3;
        textView3.setText(sc6.M0(2131746995, null).toUpperCase());
        nrb.R(this.S0, pqb.f0(pqb.v0(i, tl5Var), 7, -1), null, nrb.M(i), tl5Var);
        this.S0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.S0.setOnClickListener(new View.OnClickListener(this) {
            public final az7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                az7 az7Var = this.b;
                switch (b) {
                    case 0:
                        az7Var.z0();
                        return;
                    case 1:
                        az7Var.Q0(2);
                        if (!(az7Var.t0 instanceof hob)) {
                            az7Var.Z1 = true;
                            az7Var.l0(true);
                            return;
                        }
                        return;
                    default:
                        if (az7Var.u0) {
                            az7Var.C0(null, true);
                            return;
                        } else {
                            az7Var.Q0(0);
                            return;
                        }
                }
            }
        });
        this.S0.setTextColor(-1);
        this.S0.setTextSize(1, 14.0f);
        this.S0.setGravity(1);
        this.S0.setTypeface(gl.o());
        this.S0.setAlpha(0.6f);
        this.S0.setSingleLine();
        this.G0.addView(this.S0, que.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.T0 = textView4;
        textView4.setText(sc6.M0(2131746994, null).toUpperCase());
        nrb.R(this.T0, pqb.f0(pqb.v0(i, tl5Var), 7, -1), null, nrb.M(i), tl5Var);
        this.T0.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        this.T0.setTextColor(-1);
        this.T0.setTextSize(1, 14.0f);
        this.T0.setGravity(1);
        this.T0.setTypeface(gl.o());
        this.T0.setAlpha(0.6f);
        this.T0.setSingleLine();
        this.T0.setOnClickListener(new View.OnClickListener(this) {
            public final az7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                az7 az7Var = this.b;
                switch (b) {
                    case 0:
                        az7Var.z0();
                        return;
                    case 1:
                        az7Var.Q0(2);
                        if (!(az7Var.t0 instanceof hob)) {
                            az7Var.Z1 = true;
                            az7Var.l0(true);
                            return;
                        }
                        return;
                    default:
                        if (az7Var.u0) {
                            az7Var.C0(null, true);
                            return;
                        } else {
                            az7Var.Q0(0);
                            return;
                        }
                }
            }
        });
        this.G0.addView(this.T0, que.l(1.0f, 0, -2));
    }

    public static boolean u0(TLRPC.Document document) {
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

    @Override
    public final void A(q44 q44Var) {
        N0(false);
        L0(q44Var);
    }

    public final void A0(q44 q44Var) {
        this.n0.b(q44Var.getUUID(), new cy7(this, q44Var, (byte) 0));
    }

    public final void B0(q44 q44Var) {
        q44 q44Var2 = this.t0;
        if (q44Var == q44Var2 && q44Var2 != null) {
            q44Var2.l(q44Var2.o0, false);
            C0(null, true);
            if (q44Var instanceof hob) {
                ValueAnimator valueAnimator = this.L0;
                if (valueAnimator != null && this.J0 != 0) {
                    valueAnimator.cancel();
                }
                Q0(0);
            }
        }
        this.B0.removeView(q44Var);
        c0();
        if (q44Var != null) {
            UUID uuid = q44Var.getUUID();
            sbc sbcVar = this.n0;
            sbcVar.b.remove(uuid);
            sbcVar.c.remove(uuid);
            gl.d3(new l1c(sbcVar, (byte) 8));
        }
        dz7 dz7Var = this.N0;
        ui4 ui4Var = this.O0;
        dz7Var.setValueOverride(ui4Var);
        dz7Var.setShowPreview(true);
        float f = ui4Var.get();
        yib yibVar = this.k1;
        yibVar.c = f;
        D0(yibVar, null, false);
        if (!this.b2 && (q44Var instanceof zr9)) {
            jeb jebVar = ((ndb) this).o2;
            ydb ydbVar = jebVar.Y0;
            if (ydbVar != null) {
                ydbVar.s(null, null, true);
            }
            ndb ndbVar = jebVar.w1;
            if (ndbVar != null) {
                ndbVar.n0();
            }
            zdb zdbVar = jebVar.d1;
            if (zdbVar != null) {
                zdbVar.setHasRoundVideo(false);
            }
            rab rabVar = jebVar.L1;
            if (rabVar != null) {
                File file = rabVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    rabVar = jebVar.L1;
                    rabVar.o0 = null;
                }
                if (rabVar.p0 != null) {
                    try {
                        new File(jebVar.L1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    jebVar.L1.p0 = null;
                }
            }
        }
    }

    public final boolean C0(q44 q44Var, boolean z) {
        boolean z2;
        avb avbVar;
        avb avbVar2;
        q69 q69Var;
        int i;
        int i2;
        boolean z3 = q44Var instanceof hob;
        int i3 = 0;
        if (z3 && ((i2 = this.J0) != -1 ? i2 != 2 : this.I0 != 2)) {
            ValueAnimator valueAnimator = this.L0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.l1) {
                H0(false);
            }
            Q0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            hob hobVar = (hob) q44Var;
            int gravity = hobVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            jx7 jx7Var = this.V0;
            jx7Var.setAlignment(i);
            sx7 typeface = hobVar.getTypeface();
            if (typeface != null) {
                jx7Var.setTypeface(typeface.a);
            }
            jx7Var.e(hobVar.getType(), true);
            this.E0.invalidate();
        }
        q44 q44Var2 = this.t0;
        if (q44Var2 != null) {
            if (q44Var2 == q44Var) {
                if (!q44Var.f0) {
                    if (q44Var instanceof xe6) {
                        xe6 xe6Var = (xe6) q44Var;
                        xe6Var.setType((xe6Var.getType() + 1) % xe6Var.getTypesCount());
                        return true;
                    } else if (q44Var instanceof tzc) {
                        tzc tzcVar = (tzc) q44Var;
                        tzcVar.setType((tzcVar.getType() + 1) % tzcVar.getTypesCount());
                        return true;
                    } else if (q44Var instanceof v76) {
                        v76 v76Var = (v76) q44Var;
                        k76 k76Var = v76Var.s0;
                        if (k76Var.e()) {
                            if (k76Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            k76Var.setPreviewType(i3);
                            return true;
                        }
                        v76Var.setType(v76Var.getNextType());
                        return true;
                    } else if (!this.u0) {
                        if (q44Var instanceof hob) {
                            this.w0 = true;
                            o0();
                            return true;
                        } else if (q44Var instanceof a69) {
                            a69 a69Var = (a69) q44Var;
                            if (this.M1 && this.K1 == q44Var) {
                                a69Var.q(true);
                                return true;
                            }
                            a69 a69Var2 = this.K1;
                            if (a69Var2 != null && a69Var2 != a69Var && (q69Var = this.J1) != null) {
                                q69Var.animate().alpha(0.0f).setListener(new my7(q69Var, (byte) 0));
                                this.J1 = null;
                                this.M1 = false;
                                this.L1 = 0.0f;
                            }
                            if (this.J1 == null) {
                                q69 q69Var2 = new q69(2, this.p1, new pu0(new g63(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.J1 = q69Var2;
                                xl0 xl0Var = new xl0(this.O1, q69Var2, 0, false);
                                this.J1.setPadding(0, gl.M(22.0f), 0, gl.M(22.0f));
                                this.w1.addView(this.J1, que.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(en2.o(-16777216, 120));
                                this.J1.setDelegate(new ny7(this, xl0Var, paint));
                                this.J1.m(null, null, true);
                            }
                            this.J1.setFragment(LaunchActivity.Q());
                            this.K1 = a69Var;
                            N0(true);
                            return true;
                        } else {
                            L0(q44Var2);
                            return true;
                        }
                    } else if (q44Var2 instanceof hob) {
                        gl.F3(((hob) q44Var2).getFocusedView());
                        s0(false);
                    }
                }
                return true;
            }
            q44Var2.l(q44Var2.o0, false);
            q44 q44Var3 = this.t0;
            if (q44Var3 instanceof hob) {
                ((hob) q44Var3).r();
                if (!z3) {
                    this.u0 = false;
                    gl.u1(((hob) this.t0).getFocusedView());
                    s0(false);
                }
            } else if ((q44Var3 instanceof zr9) && (avbVar2 = ((ndb) this).o2.a1) != null) {
                avbVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        q44 q44Var4 = this.t0;
        this.t0 = q44Var;
        if ((q44Var4 instanceof hob) && TextUtils.isEmpty(((hob) q44Var4).getText()) && !(q44Var4 instanceof mc1)) {
            B0(q44Var4);
        }
        q44 q44Var5 = this.t0;
        if (q44Var4 != q44Var5 && (q44Var5 instanceof zr9) && (avbVar = ((ndb) this).o2.a1) != null) {
            avbVar.l(true);
        }
        q44 q44Var6 = this.t0;
        ui4 ui4Var = this.O0;
        yib yibVar = this.k1;
        dz7 dz7Var = this.N0;
        if (q44Var6 != null) {
            jy7 jy7Var = this.A0;
            q44Var6.o0 = jy7Var;
            q44Var6.l(jy7Var, true);
            q44 q44Var7 = this.t0;
            if (q44Var7 instanceof hob) {
                hob hobVar2 = (hob) q44Var7;
                hobVar2.getSwatch().c = yibVar.c;
                hobVar2.B0 = false;
                E0(hobVar2.getSwatch());
                setTextWeightRange(hobVar2);
                dz7Var.setValueOverride(new lz5(hobVar2, (int) (this.r0.a / 9.0f), (byte) 1));
                dz7Var.setShowPreview(false);
            } else {
                dz7Var.setValueOverride(ui4Var);
                dz7Var.setShowPreview(true);
                yibVar.c = ui4Var.get();
                D0(yibVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.L0;
            if (valueAnimator2 != null && this.J0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.l1) {
                H0(false);
            }
            Q0(0);
            dz7Var.setValueOverride(ui4Var);
            dz7Var.setShowPreview(true);
            yibVar.c = ui4Var.get();
            D0(yibVar, null, false);
            z4 = z2;
        }
        T0();
        return z4;
    }

    @Override
    public final void D() {
        O0(true);
    }

    public final void D0(yib yibVar, Integer num, boolean z) {
        yib yibVar2 = this.k1;
        if (yibVar2 != yibVar) {
            yibVar2.a = yibVar.a;
            yibVar2.b = yibVar.b;
            yibVar2.c = yibVar.c;
            int i = this.p1;
            y88.e(i).h(yibVar.a, true);
            y88.e(i).j(yibVar.c);
        }
        int i2 = yibVar.a;
        uy7 uy7Var = this.y0;
        uy7Var.setColor(i2);
        uy7Var.setBrushSize(yibVar.c);
        int i3 = yibVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new n34(this, num, i3, (byte) 2));
            duration.start();
        } else {
            wy7 wy7Var = this.D0;
            if (wy7Var != null) {
                wy7Var.invalidate();
            }
        }
        q44 q44Var = this.t0;
        if (q44Var instanceof hob) {
            if (!this.T1) {
                ((hob) q44Var).setSwatch(new yib(yibVar.b, yibVar.c, yibVar.a));
            }
        } else if (z) {
            if (q44Var instanceof xe6) {
                ((xe6) q44Var).setColor(yibVar.a);
                ((xe6) this.t0).setType(3);
            } else if (q44Var instanceof tzc) {
                ((tzc) q44Var).setColor(yibVar.a);
                ((tzc) this.t0).setType(3);
            } else if (q44Var instanceof v76) {
                ((v76) q44Var).setColor(yibVar.a);
                ((v76) this.t0).setType(0);
            }
        }
    }

    public final void E0(yib yibVar) {
        D0(yibVar, null, false);
    }

    public final void G0() {
        int i;
        dhc dhcVar;
        float f;
        q44 q44Var;
        q44 q44Var2;
        vv3[] vv3VarArr;
        q44 q44Var3;
        ArrayList arrayList = this.A1;
        if (arrayList != null) {
            rab rabVar = this.z1;
            this.z1 = null;
            this.A1 = null;
            int size = arrayList.size();
            boolean z = false;
            mc1 mc1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.B0;
                if (i2 < size) {
                    dhc dhcVar2 = (dhc) arrayList.get(i2);
                    byte b = dhcVar2.a;
                    if (b == 11) {
                        if (mc1Var != null) {
                            mc1Var.u(dhcVar2.V, dhcVar2.W, dhcVar2.j, dhcVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            mc1 e0 = e0();
                            e0.setType(dhcVar2.b);
                            e0.setTypeface(dhcVar2.n);
                            e0.setBaseFontSize(dhcVar2.m);
                            F0(e0, dhcVar2.p);
                            yib swatch = e0.getSwatch();
                            swatch.a = dhcVar2.l;
                            e0.setSwatch(swatch);
                            e0.u(dhcVar2.V, dhcVar2.W, dhcVar2.j, dhcVar2.X);
                            f = 1.0f;
                            i = i2;
                            mc1Var = e0;
                            q44Var3 = e0;
                            dhcVar = dhcVar2;
                            q44Var = q44Var3;
                        }
                    } else if (b == 0) {
                        sy7 k0 = k0(dhcVar2.C, dhcVar2.B);
                        if ((dhcVar2.b & 2) != 0) {
                            k0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = k0.getLayoutParams();
                        layoutParams.width = dhcVar2.q;
                        layoutParams.height = dhcVar2.r;
                        f = 1.0f;
                        i = i2;
                        q44Var3 = k0;
                        dhcVar = dhcVar2;
                        q44Var = q44Var3;
                    } else {
                        if (b == 1) {
                            hob l0 = l0(z);
                            l0.setType(dhcVar2.b);
                            l0.setTypeface(dhcVar2.n);
                            l0.setBaseFontSize(dhcVar2.m);
                            SpannableString spannableString = new SpannableString(dhcVar2.j);
                            ArrayList arrayList2 = dhcVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                chc chcVar = (chc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                gm gmVar = new gm(chcVar.document_id, 1.0f, l0.getFontMetricsInt());
                                int i4 = chcVar.offset;
                                spannableString.setSpan(gmVar, i4, chcVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = yv3.m(spannableString, l0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (vv3VarArr = (vv3[]) ((Spanned) m).getSpans(0, m.length(), vv3.class)) != null) {
                                for (vv3 vv3Var : vv3VarArr) {
                                    vv3Var.b = 0.85f;
                                }
                            }
                            l0.setText(m);
                            F0(l0, dhcVar2.p);
                            yib swatch2 = l0.getSwatch();
                            swatch2.a = dhcVar2.l;
                            l0.setSwatch(swatch2);
                            q44Var2 = l0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                vb8 h0 = h0(dhcVar2.j, false);
                                h0.J0 = dhcVar2.u;
                                h0.D0 = false;
                                if ((dhcVar2.b & 2) != 0) {
                                    h0.r(false);
                                }
                                if ((dhcVar2.b & 16) != 0) {
                                    h0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = h0.getLayoutParams();
                                layoutParams2.width = dhcVar2.q;
                                layoutParams2.height = dhcVar2.r;
                                q44Var2 = h0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = rabVar.v;
                                boolean z2 = rabVar.K;
                                this.Z1 = true;
                                f = 1.0f;
                                dhcVar = dhcVar2;
                                q44 ry7Var = new ry7(this, getContext(), b0(), arrayList5, this.O1, z2, this.P1);
                                ry7Var.setDelegate(this);
                                r15.addView(ry7Var);
                                c0();
                                if (dhcVar.q > 0 && dhcVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = ry7Var.getLayoutParams();
                                    layoutParams3.width = dhcVar.q;
                                    layoutParams3.height = dhcVar.r;
                                }
                                q44Var = ry7Var;
                            } else {
                                dhcVar = dhcVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    xe6 g0 = g0(dhcVar.O, dhcVar.N);
                                    int i5 = dhcVar.l;
                                    if (i5 != 0) {
                                        g0.setColor(i5);
                                    }
                                    g0.setType(dhcVar.b);
                                    q44Var = g0;
                                } else {
                                    if (b == 8) {
                                        qzc qzcVar = dhcVar.P;
                                        if (qzcVar != null) {
                                            tzc m0 = m0(qzcVar);
                                            int i6 = dhcVar.l;
                                            if (i6 != 0) {
                                                m0.setColor(i6);
                                            }
                                            m0.setType(dhcVar.b);
                                            q44Var = m0;
                                        }
                                    } else if (b == 7) {
                                        v76 f0 = f0(dhcVar.a0);
                                        k76 k76Var = f0.s0;
                                        int i7 = dhcVar.l;
                                        if (i7 != 0) {
                                            f0.setColor(i7);
                                        }
                                        boolean e = k76Var.e();
                                        int i8 = k76Var.h;
                                        int i9 = k76Var.f;
                                        if (e) {
                                            k76Var.setPreviewType(dhcVar.b);
                                        }
                                        byte b2 = dhcVar.b;
                                        if (b2 == -1) {
                                            f0.setType(3);
                                            k76Var.d();
                                            dhcVar.q = ((int) Math.ceil(k76Var.b0)) + i9 + i9;
                                            dhcVar.r = ((int) Math.ceil(k76Var.c0)) + i8 + i8;
                                            PointF position = f0.getPosition();
                                            position.y = (this.C1 * 0.3f) + position.y;
                                            f0.setPosition(position);
                                        } else {
                                            f0.setType(b2);
                                            q44Var = f0;
                                        }
                                    } else if (b == 4) {
                                        a69 i0 = i0(false);
                                        i0.s(e79.d(dhcVar.N.reaction), false);
                                        if (dhcVar.N.flipped) {
                                            i0.r(false);
                                        }
                                        q44Var = i0;
                                        if (dhcVar.N.dark) {
                                            i0.q(false);
                                            q44Var = i0;
                                        }
                                    } else if (b == 5 && rabVar.o0 != null) {
                                        zr9 j0 = j0(rabVar.p0, false);
                                        jeb jebVar = ((ndb) this).o2;
                                        ydb ydbVar = jebVar.Y0;
                                        if (ydbVar != null) {
                                            ydbVar.x = j0;
                                            bic bicVar = ydbVar.y;
                                            if (bicVar != null) {
                                                bicVar.z0(j0.w0);
                                            }
                                        }
                                        zdb zdbVar = jebVar.d1;
                                        if (zdbVar != null) {
                                            zdbVar.setHasRoundVideo(true);
                                        }
                                        q44Var = j0;
                                        if ((dhcVar.b & 2) != 0) {
                                            boolean z3 = !j0.t0;
                                            j0.t0 = z3;
                                            j0.u0.f(z3, true);
                                            j0.invalidate();
                                            q44Var = j0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        dhcVar = dhcVar2;
                        f = 1.0f;
                        q44Var = q44Var2;
                    }
                    q44Var.setX((dhcVar.c * this.B1) - (((f - dhcVar.v) * dhcVar.q) / 2.0f));
                    q44Var.setY((dhcVar.d * this.C1) - (((f - dhcVar.v) * dhcVar.r) / 2.0f));
                    q44Var.setPosition(new PointF((dhcVar.q / 2.0f) + q44Var.getX(), (dhcVar.r / 2.0f) + q44Var.getY()));
                    q44Var.setScale(dhcVar.v);
                    q44Var.setRotation((float) (((-dhcVar.e) / 3.141592653589793d) * 180.0d));
                    i2 = i + 1;
                    z = false;
                } else {
                    r15.setVisibility(z ? 1 : 0);
                    return;
                }
            }
        }
    }

    public final void H0(final boolean z) {
        float f;
        boolean z2;
        if (this.l1 != z) {
            this.l1 = z;
            hsa hsaVar = this.m1;
            if (hsaVar != null) {
                hsaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            hsa hsaVar2 = new hsa(new tl4(f));
            this.m1 = hsaVar2;
            isa isaVar = new isa();
            if (!z) {
                f2 = 0.0f;
            }
            isaVar.i = f2;
            isaVar.b(1250.0f);
            isaVar.a(1.0f);
            hsaVar2.m = isaVar;
            if (!this.y1.c() && this.h2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.D0.getTranslationY();
            final float alpha = this.l0.getAlpha();
            final ViewGroup barView = getBarView();
            this.m1.b(new at3() {
                @Override
                public final void a(hsa hsaVar3, float f3, float f4) {
                    float f5;
                    int i;
                    az7 az7Var = az7.this;
                    wy7 wy7Var = az7Var.D0;
                    float f6 = f3 / 1000.0f;
                    az7Var.n1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(az7Var.n1, 0.25f) * gl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(az7Var.n1, 0.25f) / 0.25f));
                    ky7 ky7Var = az7Var.g1;
                    float f9 = az7Var.n1;
                    boolean z3 = z;
                    ky7Var.E1(z3, f9);
                    ex7 ex7Var = az7Var.l0;
                    ex7Var.setProgress(az7Var.n1);
                    zw7 zw7Var = az7Var.k0;
                    zw7Var.setProgress(az7Var.n1);
                    az7Var.G0.setTranslationY(gl.M(32.0f) * az7Var.n1);
                    AnimatorSet animatorSet = az7Var.x1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = az7Var.n1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        ex7Var.setAlpha(gl.S1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        zw7Var.setAlpha(gl.S1(f11, f7, f10));
                        float M = gl.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        wy7Var.setTranslationY(translationY - (M * i));
                    }
                    wy7Var.invalidate();
                    if (viewGroup == az7Var.V0) {
                        az7Var.E0.invalidate();
                    }
                }
            });
            this.m1.a(new yx7(this, z, (byte) 0));
            this.m1.h();
            if (z) {
                ky7 ky7Var = this.g1;
                ky7Var.setVisibility(0);
                ky7Var.setSelectedColorIndex(y88.e(this.p1).d());
            }
        }
    }

    public final void I0(int i) {
        boolean z;
        jx7 jx7Var = this.V0;
        ly7 ly7Var = this.y1;
        if (i == 1) {
            x24 x24Var = this.d2;
            if (x24Var != null && x24Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            x24 x24Var2 = this.d2;
            ieb iebVar = this.w1;
            if (x24Var2 != null && x24Var2.d1 != pdc.t0) {
                iebVar.removeView(x24Var2);
                x24Var2 = null;
                this.d2 = null;
            }
            if (x24Var2 == null) {
                x24 x24Var3 = new x24(null, true, false, false, getContext(), false, null, null, true, this.q1, false, false);
                this.d2 = x24Var3;
                x24Var3.x2 = false;
                x24Var3.V0 = true;
                x24Var3.setVisibility(8);
                if (gl.P1()) {
                    this.d2.setForseMultiwindowLayout(true);
                }
                this.d2.setDelegate(new ty7(this));
                iebVar.addView(this.d2);
            }
            this.d2.setVisibility(0);
            this.e2 = true;
            x24 x24Var4 = this.d2;
            if (this.j2 <= 0) {
                if (gl.P1()) {
                    this.j2 = gl.M(150.0f);
                } else {
                    this.j2 = ce7.d1().getInt("kbd_height", gl.M(200.0f));
                }
            }
            int i2 = this.k2;
            if (i2 <= 0) {
                if (gl.P1()) {
                    i2 = gl.M(150.0f);
                    this.k2 = i2;
                } else {
                    i2 = ce7.d1().getInt("kbd_height_land3", gl.M(200.0f));
                    this.k2 = i2;
                }
            }
            Point point = gl.q;
            if (point.x <= point.y) {
                i2 = this.j2;
            }
            int paddingUnderContainer = iebVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x24Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            x24Var4.setLayoutParams(layoutParams);
            if (!gl.E && !gl.P1()) {
                q44 q44Var = this.t0;
                if (q44Var instanceof hob) {
                    gl.u1(((hob) q44Var).getEditText());
                }
            }
            this.h2 = paddingUnderContainer;
            ly7Var.a();
            requestLayout();
            lz1 emojiButton = jx7Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(jz1.d, true);
            }
            if (!z) {
                if (this.f2) {
                    this.i2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h2, 0.0f);
                    ofFloat.addUpdateListener(new vx7(this, (byte) 1));
                    ofFloat.addListener(new oy7(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(gb.w);
                    ofFloat.start();
                }
            }
        } else {
            lz1 emojiButton2 = jx7Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(jz1.e, true);
            }
            x24 x24Var5 = this.d2;
            if (x24Var5 != null) {
                this.e2 = false;
                if (gl.D || gl.E) {
                    x24Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.h2 = 0;
                ly7Var.a();
            }
            requestLayout();
        }
        R0();
    }

    public final void J0(v76 v76Var) {
        hbb hbbVar = new hbb(getContext(), this.q1, this.Q1, new s45(this, v76Var, (byte) 17));
        if (v76Var != null) {
            j76 j76Var = v76Var.w0;
            hbbVar.X1 = true;
            ju3 ju3Var = hbbVar.U1;
            ju3 ju3Var2 = hbbVar.T1;
            if (j76Var != null) {
                hbbVar.b2 = j76Var.d;
                hbbVar.c2 = false;
                ju3Var2.setText(j76Var.c);
                ju3Var.setText(j76Var.b);
                hbbVar.h2 = !TextUtils.isEmpty(j76Var.b);
                hbbVar.i2 = j76Var.f;
                hbbVar.j2 = j76Var.e;
            } else {
                ju3Var2.setText("");
                ju3Var.setText("");
                hbbVar.i2 = true;
                hbbVar.j2 = false;
            }
            String M0 = sc6.M0(2131744287, null);
            d51 d51Var = hbbVar.W1;
            d51Var.i(M0, false, true);
            r74 r74Var = hbbVar.S1;
            if (r74Var != null) {
                r74Var.O(false);
            }
            d51Var.setEnabled(hbbVar.b1(ju3Var2.getText().toString()));
            hbbVar.X1 = false;
        }
        hbbVar.setOnDismissListener(new iy7(this, (byte) 1));
        hbbVar.show();
        y0(true);
    }

    @Override
    public final void K(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > gl.M(50.0f) && this.f2 && !gl.E && !gl.P1()) {
            if (z) {
                this.k2 = i;
                ce7.d1().edit().putInt("kbd_height_land3", this.k2).commit();
            } else {
                this.j2 = i;
                ce7.d1().edit().putInt("kbd_height", this.j2).commit();
            }
        }
        boolean z4 = this.e2;
        ly7 ly7Var = this.y1;
        if (z4) {
            if (z) {
                i2 = this.k2;
            } else {
                i2 = this.j2;
            }
            int paddingUnderContainer = this.w1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = gl.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.d2.setLayoutParams(layoutParams);
                this.h2 = layoutParams.height;
                ly7Var.a();
                requestLayout();
            }
        }
        if (this.l2 == i && this.m2 == z) {
            return;
        }
        this.l2 = i;
        this.m2 = z;
        boolean z5 = this.f2;
        q44 q44Var = this.t0;
        if (q44Var instanceof hob) {
            if (((hob) q44Var).getEditText().isFocused() && ly7Var.c()) {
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
            I0(0);
        }
        if (this.h2 != 0 && !(z3 = this.f2) && z3 != z5 && !this.e2) {
            this.h2 = 0;
            ly7Var.a();
            requestLayout();
        }
        T0();
        if (z5 && !this.f2 && this.h2 > 0 && this.i2) {
            this.i2 = false;
        }
        R0();
    }

    public final void K0(xe6 xe6Var, zec zecVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        s12 s12Var = new s12(getContext(), new qy7(this, zecVar), false, true, false, this.q1);
        s12Var.W3 = new pmf((byte) 22);
        p02 p02Var = s12Var.u3;
        if (xe6Var != null && (messageMedia = xe6Var.w0) != null && (geoPoint = messageMedia.geo) != null) {
            s12Var.x4 = new double[]{geoPoint.lat, geoPoint._long};
            s12Var.I1 = true;
            p02Var.setVisibility(8);
        } else if (this.E1) {
            s12Var.v4 = this.G1;
            s12Var.w4 = this.F1;
            s12Var.I1 = true;
            p02Var.setVisibility(8);
        } else {
            s12Var.I1 = true;
            p02Var.setVisibility(8);
        }
        s12Var.setOnDismissListener(new iy7(this, (byte) 0));
        s12Var.a1();
        s12Var.show();
    }

    public final void L0(q44 q44Var) {
        if (q44Var instanceof i57) {
            m8 m8Var = this.r1;
            if (m8Var != null && m8Var.isShowing()) {
                this.r1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.c2;
        q44Var.getLocationInWindow(iArr);
        float scaleX = q44Var.getScaleX() * q44Var.getWidth();
        vy7 vy7Var = this.B0;
        float scaleX2 = vy7Var.getScaleX() * scaleX;
        float scaleY = q44Var.getScaleY();
        float scaleY2 = vy7Var.getScaleY() * scaleY * q44Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        M0(new cy7(this, q44Var, (byte) 1), this, 51, i, i2 - gl.M(32.0f), true);
    }

    public final void M0(Runnable runnable, az7 az7Var, int i, int i2, int i3, boolean z) {
        m8 m8Var = this.r1;
        if (m8Var != null && m8Var.isShowing()) {
            this.r1.d(true);
            return;
        }
        if (this.s1 == null) {
            this.t1 = new Rect();
            zy7 zy7Var = new zy7(this, getContext());
            this.s1 = zy7Var;
            zy7Var.setAnimationEnabled(true);
            this.s1.setOnTouchListener(new a7(this, (byte) 12));
            this.s1.setDispatchKeyEventListener(new ey7(this));
            this.s1.setShownFromBottom(true);
        }
        zy7 zy7Var2 = this.s1;
        zy7Var2.a0 = z;
        zy7Var2.d();
        runnable.run();
        if (this.r1 == null) {
            m8 m8Var2 = new m8(this.s1, -2, -2);
            this.r1 = m8Var2;
            m8Var2.b = true;
            m8Var2.setAnimationStyle(2131755191);
            this.r1.setOutsideTouchable(true);
            this.r1.setClippingEnabled(true);
            this.r1.setInputMethodMode(2);
            this.r1.setSoftInputMode(0);
            this.r1.getContentView().setFocusableInTouchMode(true);
            this.r1.setOnDismissListener(new x6(this, (byte) 6));
        }
        this.s1.measure(View.MeasureSpec.makeMeasureSpec(gl.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(10000.0f), Integer.MIN_VALUE));
        this.r1.setFocusable(true);
        int measuredWidth = i2 - (this.s1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.s1.getMeasuredHeight();
        this.r1.showAtLocation(az7Var, i, measuredWidth, measuredHeight);
        m8.i(this.s1);
        Drawable mutate = getContext().getResources().getDrawable(2131232585).mutate();
        zy7 zy7Var3 = this.s1;
        if (z) {
            zy7Var3.setBackgroundDrawable(new wl0(new xl0(this.O1, zy7Var3, 5, false), measuredWidth, measuredHeight, mutate, gl.O(8.3f)));
            return;
        }
        zy7Var3.setBackgroundDrawable(mutate);
        this.s1.setBackgroundColor(-14145495);
    }

    public final void N0(boolean z) {
        if (this.M1 != z) {
            if (z || this.J1 != null) {
                this.M1 = z;
                float f = 0.0f;
                if (z) {
                    this.J1.k();
                    this.J1.setVisibility(0);
                    this.J1.setSelectedReaction(this.K1.getCurrentReaction());
                    this.J1.getParent().bringChildToFront(this.J1);
                    this.N1 = true;
                    this.w1.invalidate();
                    float f2 = this.L1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.J1.setTransitionProgress(this.L1);
                    ofFloat.addUpdateListener(new vx7(this, (byte) 2));
                    ofFloat.addListener(new dg4((byte) 17, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t43.g);
                    ofFloat.start();
                    return;
                }
                this.K1 = null;
                if (this.J1.getReactionsWindow() != null) {
                    this.J1.getReactionsWindow().e();
                }
                this.J1.animate().alpha(0.0f).setDuration(150L).setListener(new oy7(this, (byte) 0)).start();
            }
        }
    }

    public final void O0(boolean z) {
        float f;
        if (this.e1 != z) {
            this.e1 = z;
            hsa hsaVar = this.f1;
            if (hsaVar != null) {
                hsaVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            hsa hsaVar2 = new hsa(new tl4(f));
            this.f1 = hsaVar2;
            isa isaVar = new isa();
            if (!z) {
                f2 = 0.0f;
            }
            isaVar.i = f2;
            isaVar.b(1250.0f);
            isaVar.a(1.0f);
            hsaVar2.m = isaVar;
            if (z) {
                ux7 ux7Var = this.W0;
                ux7Var.setAlpha(0.0f);
                ux7Var.setVisibility(0);
            }
            this.f1.b(new h10(this, (byte) 9));
            this.f1.a(new yx7(this, z, (byte) 1));
            this.f1.h();
        }
    }

    public final PointF P0(q44 q44Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        jp6 jp6Var = this.p0;
        if (jp6Var != null) {
            f3 = 200.0f / jp6Var.c;
        }
        float f4 = 0.2f;
        if (q44Var != null) {
            PointF position = q44Var.getPosition();
            float min = Math.min(q44Var.getHeight(), q44Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (jp6Var != null) {
            f5 = 100.0f / jp6Var.c;
        }
        PointF b0 = b0();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                vy7 vy7Var = this.B0;
                if (i2 >= vy7Var.getChildCount()) {
                    break;
                }
                View childAt = vy7Var.getChildAt(i2);
                if ((childAt instanceof q44) && !(childAt instanceof i57)) {
                    PointF position2 = ((q44) childAt).getPosition();
                    f = f4;
                    f2 = f5;
                    if (((float) Math.sqrt(Math.pow(position2.y - b0.y, 2.0d) + Math.pow(position2.x - b0.x, 2.0d))) < f2) {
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
            b0 = new PointF(b0.x + f3, b0.y + f3);
            f4 = f6;
            f5 = f7;
        }
        return b0;
    }

    @Override
    public final int Q() {
        return this.y1.l - this.w1.getBottomPadding2();
    }

    public final void Q0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.I0 != i && this.J0 != i) {
            ValueAnimator valueAnimator = this.L0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.I0;
            ViewGroup viewGroup3 = this.V0;
            ViewGroup viewGroup4 = this.U0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.J0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.p1;
            y88 e = y88.e(i3);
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
            int c = y88.e(i3).c();
            yib yibVar = this.k1;
            yibVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.T1 = z2;
            D0(yibVar, null, false);
            this.T1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.L0 = duration;
            duration.setInterpolator(t43.f);
            this.L0.addUpdateListener(new mk(this, viewGroup, viewGroup2, (byte) 3));
            this.L0.addListener(new gq1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.L0.start();
        }
    }

    public final void R0() {
        boolean z;
        ly7 ly7Var = this.y1;
        jx7 jx7Var = this.V0;
        if (jx7Var != null) {
            if (ly7Var.c()) {
                jx7Var.a(2131231519);
            } else if (this.e2) {
                jx7Var.a(2131231511);
            } else {
                jx7Var.a(2131232050);
            }
        }
        if (!ly7Var.c() && !this.e2) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        gl.P3(1.0f, this.Y0, z2, false);
        gl.P3(1.0f, this.X0, z2, false);
        gl.P3(1.0f, this.a1, z, false);
        gl.P3(1.0f, this.Z0, z, false);
    }

    public final void S0() {
        float f;
        q44 q44Var;
        ObjectAnimator objectAnimator = this.S1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.y0.getParent();
        if (view == null) {
            return;
        }
        ly7 ly7Var = this.y1;
        if (((ly7Var.c() && !ly7Var.d) || this.h2 > 0) && (q44Var = this.t0) != null) {
            f = view.getScaleY() * (-(q44Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.S1 = ofFloat;
        ofFloat.setDuration(350L);
        this.S1.setInterpolator(t43.h);
        this.S1.start();
    }

    public final void T0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az7.T0():void");
    }

    @Override
    public final void a() {
        H0(true);
    }

    public final void a0(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new an7(this, view, (byte) 17)).start();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G8));
        hashSet.add(Integer.valueOf(pqb.h5));
        hashSet.add(Integer.valueOf(pqb.j5));
        hashSet.add(Integer.valueOf(pqb.r5));
        hashSet.add(Integer.valueOf(pqb.zf));
        hashSet.add(Integer.valueOf(pqb.Cf));
        hashSet.add(Integer.valueOf(pqb.Ff));
        hashSet.add(Integer.valueOf(pqb.Jf));
        hashSet.add(Integer.valueOf(pqb.Ef));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Di));
        hashSet.add(Integer.valueOf(pqb.wi));
        hashSet.add(Integer.valueOf(pqb.vi));
        hashSet.add(Integer.valueOf(pqb.xi));
        hashSet.add(Integer.valueOf(pqb.yi));
        hashSet.add(Integer.valueOf(pqb.Bf));
        hashSet.add(Integer.valueOf(pqb.Af));
        hashSet.add(Integer.valueOf(pqb.a7));
    }

    @Override
    public final void b() {
        setTextType((this.v0 + 1) % 4);
    }

    public final PointF b0() {
        vy7 vy7Var = this.B0;
        int measuredWidth = vy7Var.getMeasuredWidth();
        int measuredHeight = vy7Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.B1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.C1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    @Override
    public final void c(int i) {
        q44 q44Var = this.t0;
        if (q44Var instanceof hob) {
            F0((hob) q44Var, i);
            y88 e = y88.e(this.p1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0() {
        gm[] gmVarArr;
        boolean z = this.G1;
        vy7 vy7Var = this.B0;
        boolean z2 = true;
        if (!z && !this.I1) {
            int i = 0;
            loop0: while (true) {
                if (i < vy7Var.getChildCount()) {
                    View childAt = vy7Var.getChildAt(i);
                    boolean z3 = childAt instanceof hob;
                    int i2 = this.p1;
                    if (z3) {
                        CharSequence text = ((hob) childAt).getText();
                        if (text instanceof Spanned) {
                            for (gm gmVar : (gm[]) ((Spanned) text).getSpans(0, text.length(), gm.class)) {
                                TLRPC.Document document = gmVar.document;
                                if (document == null) {
                                    document = vl.e(i2, gmVar.getDocumentId());
                                }
                                if (document != null) {
                                    vl.g(i2).e(document);
                                }
                                tc4.H(i2);
                                if (rab.u(document, tc4.K(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof l6b) {
                        TLRPC.Document sticker = ((l6b) childAt).getSticker();
                        tc4.H(i2);
                        if (rab.u(sticker, tc4.K(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof zr9) {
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
        for (int i3 = 0; i3 < vy7Var.getChildCount(); i3++) {
            View childAt2 = vy7Var.getChildAt(i3);
            if (childAt2 instanceof q44) {
                ((q44) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView d0(int i, String str) {
        TextView textView = new TextView(getContext());
        nrb.X(textView, pqb.E8, this.q1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        textView.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a2) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jp6 jp6Var;
        int i = 0;
        if ((view == this.y0 || view == this.z0 || view == this.B0 || view == this.A0) && (jp6Var = this.p0) != null) {
            canvas.save();
            if (!this.x0) {
                i = gl.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = jp6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * jp6Var.e)) / jp6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * jp6Var.f)) / jp6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - gl.M(48.0f))) - scaleY) / 2.0f) + gl.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final mc1 e0() {
        cpa paintingSize = getPaintingSize();
        PointF b0 = b0();
        b0.y *= 1.5f;
        mc1 mc1Var = new mc1(getContext(), b0, (int) ((paintingSize.a / 9.0f) * 0.5f), new yib(1.0f, this.k1.c, -1));
        float f = paintingSize.a / 9.0f;
        dy7 dy7Var = new dy7(this, (byte) 2);
        mc1Var.y0 = (int) (0.5f * f);
        mc1Var.z0 = (int) (f * 2.0f);
        mc1Var.A0 = dy7Var;
        mc1Var.B0 = true;
        mc1Var.setStickyX(2);
        mc1Var.setDelegate(this);
        mc1Var.setMaxWidth(this.B1 - gl.M(32.0f));
        mc1Var.setTypeface(y88.e(this.p1).j);
        mc1Var.setType(3);
        ic1 ic1Var = this.U1;
        if (ic1Var != null) {
            ic1Var.b(mc1Var);
        } else {
            final hk4 hk4Var = this.W1;
            Objects.requireNonNull(hk4Var);
            mc1Var.setPositionProvider(new gn6(hk4Var, (byte) 27));
            mc1Var.setOnEditing(new gfc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            hk4Var.i(((Boolean) obj).booleanValue());
                            return;
                        default:
                            hk4Var.M(((Long) obj).longValue());
                            return;
                    }
                }
            });
            mc1Var.setOnSeek(new gfc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            hk4Var.i(((Boolean) obj).booleanValue());
                            return;
                        default:
                            hk4Var.M(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.B0.addView(mc1Var, que.c(-2.0f, -2));
        F0(mc1Var, 1);
        c0();
        jp6 jp6Var = this.p0;
        if (jp6Var != null) {
            mc1Var.j(1.0f / jp6Var.c);
            mc1Var.f(-(jp6Var.k + jp6Var.d));
        }
        return mc1Var;
    }

    public final v76 f0(j76 j76Var) {
        int measuredWidth;
        int i;
        this.Z1 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        vy7 vy7Var = this.B0;
        if (vy7Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.B1;
        } else {
            measuredWidth = vy7Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - gl.M(58.0f);
        v76 v76Var = new v76(getContext(), P0, this.p1, j76Var, f / 360.0f, M);
        if (P0.x == vy7Var.getMeasuredWidth() / 2.0f) {
            v76Var.setStickyX(2);
        }
        if (P0.y == vy7Var.getMeasuredHeight() / 2.0f) {
            v76Var.setStickyY(2);
        }
        yib yibVar = this.k1;
        if (yibVar != null && (i = yibVar.a) != -47814) {
            v76Var.setColor(i);
        }
        v76Var.setDelegate(this);
        v76Var.setMaxWidth(M);
        vy7Var.addView(v76Var, que.c(-2.0f, -2));
        c0();
        jp6 jp6Var = this.p0;
        if (jp6Var != null) {
            v76Var.j(1.0f / jp6Var.c);
            v76Var.f(-(jp6Var.k + jp6Var.d));
        }
        return v76Var;
    }

    public final xe6 g0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.Z1 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        vy7 vy7Var = this.B0;
        if (vy7Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.B1;
        } else {
            measuredWidth = vy7Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - gl.M(58.0f);
        xe6 xe6Var = new xe6(getContext(), P0, this.p1, messageMedia, mediaArea, f / 240.0f, M);
        if (P0.x == vy7Var.getMeasuredWidth() / 2.0f) {
            xe6Var.setStickyX(2);
        }
        if (P0.y == vy7Var.getMeasuredHeight() / 2.0f) {
            xe6Var.setStickyY(2);
        }
        yib yibVar = this.k1;
        if (yibVar != null && (i = yibVar.a) != -47814) {
            xe6Var.setColor(i);
        }
        xe6Var.setDelegate(this);
        xe6Var.setMaxWidth(M);
        vy7Var.addView(xe6Var, que.c(-2.0f, -2));
        c0();
        jp6 jp6Var = this.p0;
        if (jp6Var != null) {
            xe6Var.j(1.0f / jp6Var.c);
            xe6Var.f(-(jp6Var.k + jp6Var.d));
        }
        return xe6Var;
    }

    public int getAdditionalBottom() {
        return gl.M(24.0f);
    }

    public int getAdditionalTop() {
        return gl.M(48.0f);
    }

    public Bitmap getBlurBitmap() {
        return this.y0.c(true, false);
    }

    public View getBottomLayout() {
        return this.D0;
    }

    public View getCancelView() {
        return this.k0;
    }

    public float getCropRotation() {
        jp6 jp6Var = this.p0;
        if (jp6Var != null) {
            return jp6Var.d + jp6Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.l0;
    }

    public View getEntitiesView() {
        return this.B0;
    }

    public long getLcm() {
        return this.Q0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        gm[] gmVarArr;
        vy7 vy7Var = this.B0;
        int childCount = vy7Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = vy7Var.getChildAt(i);
            if (childAt instanceof l6b) {
                TLRPC.Document sticker = ((l6b) childAt).getSticker();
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
            } else if (childAt instanceof hob) {
                CharSequence text = ((hob) childAt).getText();
                if ((text instanceof Spanned) && (gmVarArr = (gm[]) ((Spanned) text).getSpans(0, text.length(), gm.class)) != null) {
                    for (gm gmVar : gmVarArr) {
                        if (gmVar != null) {
                            TLRPC.Document document = gmVar.document;
                            if (document == null) {
                                document = vl.e(this.p1, gmVar.getDocumentId());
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
        return Arrays.asList(this.y0, this.z0, this.B0, this.A0);
    }

    public View getRenderInputView() {
        return this.z0;
    }

    public xc9 getRenderView() {
        return this.y0;
    }

    public q44 getSelectedEntity() {
        return this.t0;
    }

    public View getSelectionEntitiesView() {
        return this.A0;
    }

    public View getTextDimView() {
        return this.H0;
    }

    public View getTopLayout() {
        return this.C0;
    }

    public View getWeightChooserView() {
        return this.N0;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (this.a2) {
            return false;
        }
        if (this.t0 != null) {
            C0(null, true);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(x, y);
        this.y0.e(obtain);
        obtain.recycle();
        return true;
    }

    public final vb8 h0(String str, boolean z) {
        float f;
        cpa cpaVar;
        this.Z1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            yc4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        vy7 vy7Var = this.B0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.B1, vy7Var.getMeasuredWidth()) * 0.5d);
            cpaVar = new cpa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.C1, vy7Var.getMeasuredHeight()) * 0.5d);
            cpaVar = new cpa(f * floor2, floor2);
        }
        cpa cpaVar2 = cpaVar;
        Pair O0 = gl.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = cpaVar2.a;
            cpaVar2.a = cpaVar2.b;
            cpaVar2.b = f2;
        }
        Context context = getContext();
        PointF b0 = b0();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        vb8 vb8Var = new vb8(context, b0, cpaVar2, str, intValue);
        vb8Var.setDelegate(this);
        vy7Var.addView(vb8Var);
        c0();
        return vb8Var;
    }

    @Override
    public final boolean i(q44 q44Var) {
        return C0(q44Var, true);
    }

    public final a69 i0(boolean z) {
        String str;
        cpa cpaVar = new cpa(gl.M(106.0f), gl.M(106.0f));
        PointF b0 = b0();
        vy7 vy7Var = this.B0;
        if (vy7Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < vy7Var.getChildCount(); i++) {
                    View childAt = vy7Var.getChildAt(i);
                    if (awe.a(b0.x, b0.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < gl.M(6.0f)) {
                        break;
                    }
                }
                b0.x = (vy7Var.getMeasuredWidth() * 0.05f) + b0.x;
                b0.y = (vy7Var.getMeasuredHeight() * 0.05f) + b0.y;
                b0.x = Utilities.i(b0.x, vy7Var.getMeasuredWidth(), 0.0f);
                b0.y = Utilities.i(b0.y, vy7Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? q44Var = new q44(getContext(), b0);
        q44Var.t0 = new rcb(q44Var);
        q44Var.u0 = new rcb(q44Var);
        q44Var.v0 = new x59(q44Var);
        q44Var.w0 = new x59(q44Var);
        lm lmVar = new lm((View) q44Var);
        q44Var.y0 = lmVar;
        lm lmVar2 = new lm((View) q44Var);
        q44Var.z0 = lmVar2;
        q44Var.B0 = 1.0f;
        q44Var.s0 = cpaVar;
        lmVar2.e(true, 1.0f);
        lmVar.e(true, 1.0f);
        ArrayList arrayList = ot6.d0(pdc.t0).h;
        x59 x59Var = q44Var.v0;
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
        e79 b = e79.b(str);
        q44Var.x0 = b;
        x59Var.e(b);
        q44Var.k();
        q44Var.setDelegate(this);
        vy7Var.addView(q44Var);
        c0();
        if (z) {
            A0(q44Var);
            C0(q44Var, true);
        }
        return q44Var;
    }

    public final zr9 j0(String str, boolean z) {
        float f;
        this.Z1 = true;
        this.b2 = true;
        n0();
        vy7 vy7Var = this.B0;
        int measuredWidth = vy7Var.getMeasuredWidth();
        vy7Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.B1;
        }
        float floor = (float) Math.floor(0.43f * f);
        cpa cpaVar = new cpa(floor, floor);
        zr9 zr9Var = new zr9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - gl.M(16.0f), (cpaVar.b / 2.0f) + gl.M(72.0f)), cpaVar, str);
        zr9Var.setDelegate(this);
        vy7Var.addView(zr9Var);
        c0();
        if (z) {
            A0(zr9Var);
            post(new fy7(this, zr9Var, (byte) 0));
        }
        this.b2 = false;
        return zr9Var;
    }

    public final sy7 k0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        jp6 jp6Var = this.p0;
        if (jp6Var != null) {
            f = -(jp6Var.k + jp6Var.d);
            f2 = 0.75f / jp6Var.c;
        } else {
            f = 0.0f;
        }
        xz5 xz5Var = new xz5(b0(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? l6bVar = new l6b(context, xz5Var.a, xz5Var.c, xz5Var.b, new cpa(floor, floor), document, obj);
        boolean B4 = y57.B4(document);
        ImageReceiver imageReceiver = l6bVar.z0;
        if (B4) {
            imageReceiver.p1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.m0(12);
        l6bVar.setDelegate(this);
        this.B0.addView(l6bVar);
        c0();
        return l6bVar;
    }

    public final hob l0(boolean z) {
        cpa paintingSize = getPaintingSize();
        PointF P0 = P0(null);
        hob hobVar = new hob(getContext(), P0, (int) (paintingSize.a / 9.0f), "", this.k1, this.v0);
        float f = paintingSize.a / 9.0f;
        dy7 dy7Var = new dy7(this, (byte) 0);
        hobVar.y0 = (int) (0.5f * f);
        hobVar.z0 = (int) (f * 2.0f);
        hobVar.A0 = dy7Var;
        float f2 = P0.x;
        vy7 vy7Var = this.B0;
        if (f2 == vy7Var.getMeasuredWidth() / 2.0f) {
            hobVar.setStickyX(2);
        }
        if (P0.y == vy7Var.getMeasuredHeight() / 2.0f) {
            hobVar.setStickyY(2);
        }
        hobVar.setDelegate(this);
        hobVar.setMaxWidth(this.B1 - gl.M(32.0f));
        int i = this.p1;
        hobVar.setTypeface(y88.e(i).j);
        hobVar.setType(y88.e(i).h);
        vy7Var.addView(hobVar, que.c(-2.0f, -2));
        c0();
        jp6 jp6Var = this.p0;
        if (jp6Var != null) {
            hobVar.j(1.0f / jp6Var.c);
            hobVar.f(-(jp6Var.k + jp6Var.d));
        }
        if (z) {
            A0(hobVar);
            hobVar.q();
            C0(hobVar, false);
            hobVar.getFocusedView().requestFocus();
            gl.F3(hobVar.getFocusedView());
            this.u0 = true;
            int i2 = y88.e(i).g;
            jx7 jx7Var = this.V0;
            jx7Var.d(i2, true);
            jx7Var.setOutlineType(y88.e(i).h);
        }
        return hobVar;
    }

    public final tzc m0(qzc qzcVar) {
        int measuredWidth;
        int i;
        this.Z1 = true;
        getPaintingSize();
        PointF P0 = P0(null);
        vy7 vy7Var = this.B0;
        if (vy7Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.B1;
        } else {
            measuredWidth = vy7Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - gl.M(58.0f);
        tzc tzcVar = new tzc(getContext(), P0, this.p1, qzcVar, f / 240.0f, M);
        if (P0.x == vy7Var.getMeasuredWidth() / 2.0f) {
            tzcVar.setStickyX(2);
        }
        if (P0.y == vy7Var.getMeasuredHeight() / 2.0f) {
            tzcVar.setStickyY(2);
        }
        yib yibVar = this.k1;
        if (yibVar != null && (i = yibVar.a) != -47814) {
            tzcVar.setColor(i);
        }
        tzcVar.setDelegate(this);
        tzcVar.setMaxWidth(M);
        vy7Var.addView(tzcVar, que.c(-2.0f, -2));
        c0();
        jp6 jp6Var = this.p0;
        if (jp6Var != null) {
            tzcVar.j(1.0f / jp6Var.c);
            tzcVar.f(-(jp6Var.k + jp6Var.d));
        }
        return tzcVar;
    }

    public final void n0() {
        int i = 0;
        while (true) {
            vy7 vy7Var = this.B0;
            if (i < vy7Var.getChildCount()) {
                View childAt = vy7Var.getChildAt(i);
                if (childAt instanceof zr9) {
                    if (this.t0 == childAt) {
                        C0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(t43.h).withEndAction(new fy7(this, (zr9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean o() {
        return !(this.t0 instanceof i57);
    }

    public abstract void o0();

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        ic1 ic1Var = this.U1;
        if (ic1Var != null) {
            ic1Var.f(null);
            ce4 ce4Var = ic1Var.c;
            if (ce4Var != null) {
                ce4Var.f = null;
                w21 w21Var = (w21) ce4Var.g;
                if (w21Var != null) {
                    w21Var.b();
                    ce4Var.g = null;
                }
                ic1Var.c = null;
            }
            ic1Var.a.i(false);
        }
        this.W1.i(false);
        q69 q69Var = this.J1;
        if (q69Var != null) {
            gl.C2(q69Var);
            this.J1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dc1 dc1Var;
        this.q0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = gl.q.y;
        a.getCurrentActionBarHeight();
        getAdditionalTop();
        getAdditionalBottom();
        Bitmap bitmap = this.m0;
        if (bitmap != null) {
            bitmap.getWidth();
            bitmap.getHeight();
        } else {
            a.getCurrentActionBarHeight();
        }
        float f = this.r0.a;
        q44 q44Var = this.t0;
        if (q44Var != null) {
            q44Var.m();
        }
        measureChild(this.D0, i, i2);
        measureChild(this.N0, i, i2);
        measureChild(this.F0, i, i2);
        ic1 ic1Var = this.U1;
        if (ic1Var != null && (dc1Var = ic1Var.e) != null) {
            dc1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.E0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.h2 - this.w1.getPaddingUnderContainer(), Q()), 1073741824));
        FrameLayout frameLayout = this.C0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), gl.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.q0 = false;
        if (gl.M(20.0f) >= 0 && !this.e2 && !this.g2) {
            this.q0 = true;
            t0();
            this.q0 = false;
        }
        if (gl.M(20.0f) >= 0) {
            return;
        }
        t0();
    }

    @Override
    public final boolean p() {
        return !this.u0;
    }

    public final i57 p0() {
        int i = 0;
        while (true) {
            vy7 vy7Var = this.B0;
            if (i < vy7Var.getChildCount()) {
                View childAt = vy7Var.getChildAt(i);
                if (childAt instanceof i57) {
                    return (i57) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap q0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.rab r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az7.q0(java.util.ArrayList, boolean, boolean, boolean, boolean, rab):android.graphics.Bitmap");
    }

    public final boolean r0() {
        if (!this.n0.a() && !this.Z1) {
            return false;
        }
        return true;
    }

    @Override
    public final void requestLayout() {
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(w01 w01Var) {
        boolean z = w01Var instanceof q01;
        dz7 dz7Var = this.N0;
        if (!z && !(w01Var instanceof s01)) {
            dz7Var.b(0.05f, 1.0f);
        } else {
            dz7Var.b(0.4f, 1.75f);
        }
        dz7Var.setDrawCenter(!(w01Var instanceof v01));
        uy7 uy7Var = this.y0;
        if (uy7Var.getCurrentBrush() instanceof v01) {
            this.M0 = true;
        }
        uy7Var.setBrush(w01Var);
        yib yibVar = this.k1;
        int i = yibVar.a;
        yibVar.a = y88.e(this.p1).c();
        yibVar.c = this.O0.get();
        D0(yibVar, Integer.valueOf(i), false);
        this.z0.invalidate();
    }

    public final void s0(boolean z) {
        if (this.e2) {
            I0(0);
        }
        if (z) {
            x24 x24Var = this.d2;
            if (x24Var != null && x24Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.d2.getMeasuredHeight());
                ofFloat.addUpdateListener(new vx7(this, (byte) 0));
                this.g2 = true;
                ofFloat.addListener(new oy7(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(gb.w);
                ofFloat.start();
                return;
            }
            t0();
        }
    }

    public void setBlurManager(tl0 tl0Var) {
        this.O1 = tl0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.a2 != z) {
            this.a2 = z;
            if (z) {
                C0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            vy7 vy7Var = this.B0;
            if (i < vy7Var.getChildCount()) {
                View childAt = vy7Var.getChildAt(i);
                if (childAt instanceof l6b) {
                    ImageReceiver imageReceiver = ((l6b) childAt).z0;
                    j49 y = imageReceiver.y();
                    imageReceiver.m();
                    if (y != null) {
                        y.I(Math.round(((((float) j) % ((float) y.m())) / ((float) y.m())) * y.e[0]), true, false);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setHasAudio(boolean z) {
        if (z != this.I1) {
            this.I1 = z;
            c0();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.v1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.u1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.f2 && !this.e2) {
            this.Z1 = true;
            l0(true);
            return;
        }
        if (this.e2) {
            q44 q44Var = this.t0;
            if (q44Var instanceof hob) {
                this.y1.e = true;
                gl.F3(((hob) q44Var).getEditText());
            }
        }
        I0(!this.e2 ? 1 : 0);
    }

    public final void t0() {
        x24 x24Var;
        if (!this.e2 && (x24Var = this.d2) != null && x24Var.getVisibility() != 8) {
            this.d2.setVisibility(8);
        }
        int i = this.h2;
        this.h2 = 0;
        if (i != 0) {
            this.y1.a();
        }
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        View view;
        View view2 = (View) this.y0.getParent();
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

    @Override
    public final void updateColors() {
        this.o1.setColor(-15132391);
    }

    @Override
    public final int[] v(q44 q44Var) {
        int[] iArr = this.c2;
        iArr[0] = (int) q44Var.getPosition().x;
        iArr[1] = (int) q44Var.getPosition().y;
        return iArr;
    }

    public final void v0(y88 y88Var, Integer num) {
        y88Var.h(num.intValue(), true);
        y88Var.g();
        setNewColor(num.intValue());
        this.g1.setSelectedColorIndex(y88Var.d());
        this.D1 = null;
    }

    @Override
    public final y88 w() {
        return y88.e(this.p1);
    }

    public final void w0(Integer num) {
        setNewColor(num.intValue());
        H0(false);
    }

    public final boolean x0() {
        if (this.M1) {
            if (this.J1.getReactionsWindow() != null && !this.J1.getReactionsWindow().r) {
                this.J1.b();
                return true;
            }
            N0(false);
            return true;
        } else if (this.l1) {
            H0(false);
            return true;
        } else if (this.e2) {
            s0(true);
            return true;
        } else if (!this.u0) {
            return false;
        } else {
            if (this.w0) {
                this.w0 = false;
                this.y1.b(true);
                return false;
            }
            C0(null, true);
            return true;
        }
    }

    public abstract void y0(boolean z);

    @Override
    public final void z() {
        M0(new dy7(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0() {
        int i = this.I0;
        Q0(1);
        postDelayed(new uh6(this, (byte) 13), 350L);
        py7 py7Var = new py7(this, getContext(), this.q1, i);
        this.Y1 = py7Var;
        ieb iebVar = this.w1;
        Objects.requireNonNull(iebVar);
        py7Var.w1 = new vu4(iebVar, (byte) 26);
        boolean[] zArr = {true};
        py7Var.setOnDismissListener(new hz5(this, zArr, i, (byte) 1));
        py7Var.y1 = new ey7(this);
        py7Var.K0(new r(this, zArr, py7Var, (byte) 2));
        py7Var.show();
        y0(true);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
