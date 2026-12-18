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
public abstract class ic8 extends m4b implements sa8, aa4, na8, k4b, ntb {
    public h7 A0;
    public final boolean A1;
    public final View B0;
    public final boolean B1;
    public int C0;
    public boolean C1;
    public int D0;
    public hk9 D1;
    public float E0;
    public tj9 E1;
    public ValueAnimator F0;
    public float F1;
    public boolean G0;
    public boolean G1;
    public final lc8 H0;
    public boolean H1;
    public final br4 I0;
    public tn0 I1;
    public final int J0;
    public final f20 J1;
    public BigInteger K0;
    public final gtb K1;
    public TextView L0;
    public boolean L1;
    public TextView M0;
    public ObjectAnimator M1;
    public TextView N0;
    public boolean N1;
    public final ta8 O0;
    public final ke1 O1;
    public final pa8 P0;
    public final aqb P1;
    public final bb8 Q0;
    public final ah3 Q1;
    public final ImageView R0;
    public final float[] R1;
    public final TextView S0;
    public xb8 S1;
    public final TextView T0;
    public boolean T1;
    public final TextView U0;
    public boolean U1;
    public final Paint V0;
    public boolean V1;
    public final Paint W0;
    public final int[] W1;
    public float X0;
    public i84 X1;
    public boolean Y0;
    public boolean Y1;
    public j7b Z0;
    public boolean Z1;
    public final sb8 a1;
    public boolean a2;
    public final Paint b1;
    public int b2;
    public final Paint c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final fa8 e0;
    public final qyb e1;
    public int e2;
    public final ka8 f0;
    public boolean f1;
    public int f2;
    public final Bitmap g0;
    public j7b g1;
    public boolean g2;
    public final zrc h0;
    public float h1;
    public final ju3 i0;
    public final Paint i1;
    public final h07 j0;
    public final int j1;
    public boolean k0;
    public final yv5 k1;
    public g4b l0;
    public o8 l1;
    public boolean m0;
    public hc8 m1;
    public ca4 n0;
    public Rect n1;
    public boolean o0;
    public Runnable o1;
    public int p0;
    public Runnable p1;
    public boolean q0;
    public final ptb q1;
    public final boolean r0;
    public AnimatorSet r1;
    public final cc8 s0;
    public final tb8 s1;
    public final wb t0;
    public aqb t1;
    public final rb8 u0;
    public ArrayList u1;
    public final dc8 v0;
    public int v1;
    public final FrameLayout w0;
    public int w1;
    public final ec8 x0;
    public jq2 x1;
    public final rb8 y0;
    public final boolean y1;
    public final FrameLayout z0;
    public final File z1;

    public ic8(Context context, boolean z, File file, boolean z2, boolean z3, ptb ptbVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, aqb aqbVar, int i3, int i4, h07 h07Var, tn0 tn0Var, y93 y93Var, f20 f20Var, gtb gtbVar) {
        super(context, activity);
        qyb qybVar;
        tn0 tn0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final vsb vsbVar = (vsb) this;
        br4 br4Var = new br4(vsbVar, (byte) 23);
        this.I0 = br4Var;
        Paint paint = new Paint(1);
        this.V0 = paint;
        Paint paint2 = new Paint(1);
        this.W0 = paint2;
        this.b1 = new Paint(1);
        this.c1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.d1 = paint3;
        qyb qybVar2 = new qyb(1.0f, 0.016773745f, -1);
        this.e1 = qybVar2;
        this.i1 = new Paint(1);
        ah3 ah3Var = new ah3(vsbVar);
        this.Q1 = ah3Var;
        this.R1 = new float[2];
        this.U1 = false;
        this.W1 = new int[2];
        new zi7(vsbVar, (byte) 4);
        setDelegate(this);
        this.I1 = tn0Var;
        this.J1 = f20Var;
        this.y1 = z;
        this.z1 = file;
        this.A1 = z2;
        this.B1 = z3;
        this.q1 = ptbVar;
        this.v1 = i3;
        this.w1 = i4;
        this.K1 = gtbVar;
        this.j1 = i;
        if (z2 && !z3 && aqbVar != null && aqbVar.L != null && !aqbVar.v()) {
            this.P1 = aqbVar;
            File file2 = aqbVar.L;
            ke1 ke1Var = (file2 != null && file2.exists() && DictationAsr.K(i)) ? new ke1(file2, ah3Var) : null;
            this.O1 = ke1Var;
            if (ke1Var != null) {
                ke1Var.d = new gb8(vsbVar, (byte) 0);
            }
        }
        yv5 yv5Var = new yv5(y93Var);
        this.k1 = yv5Var;
        this.j0 = h07Var;
        this.r0 = context instanceof BubbleActivity;
        jm8 e = jm8.e(i);
        e.i(0, true);
        qybVar2.a = e.c();
        qybVar2.c = e.i;
        ju3 ju3Var = new ju3("Paint", true);
        this.i0 = ju3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        zrc zrcVar = new zrc();
        this.h0 = zrcVar;
        zrcVar.a = new vw6(vsbVar, (byte) 27);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        sc8 sc8Var = new sc8(getPaintingSize(), null, i2, tn0Var);
        if (aqbVar == null || !aqbVar.u) {
            qybVar = qybVar2;
            tn0Var2 = tn0Var;
        } else {
            qybVar = qybVar2;
            tn0Var2 = null;
        }
        cc8 cc8Var = new cc8(vsbVar, context, sc8Var, bitmap, bitmap2, tn0Var2);
        this.s0 = cc8Var;
        cc8Var.setDelegate(new hn4(vsbVar, (byte) 23));
        cc8Var.setUndoStore(zrcVar);
        cc8Var.setQueue(ju3Var);
        cc8Var.setVisibility(4);
        wb wbVar = new wb((byte) 24, context, vsbVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        dc8 dc8Var = new dc8(vsbVar, context, new kn4(vsbVar));
        this.v0 = dc8Var;
        this.t1 = aqbVar;
        this.u1 = arrayList;
        if (this.v1 > 0 && this.w1 > 0) {
            B0();
        }
        dc8Var.setVisibility(4);
        this.u0 = new rb8(vsbVar, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.w0 = frameLayout;
        frameLayout.setPadding(cm.M(4.0f), cm.M(12.0f), cm.M(4.0f), cm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(frameLayout, zdf.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(2131232561);
        imageView.setPadding(cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
        imageView.setBackground(j6c.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vsb vsbVar2 = vsbVar;
                switch (b) {
                    case 0:
                        if (vsbVar2.f1) {
                            vsbVar2.C0(false);
                            return;
                        } else if (vsbVar2.Y1) {
                            vsbVar2.m0(true);
                            return;
                        } else if (vsbVar2.o0) {
                            vsbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = vsbVar2.p1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        cc8 cc8Var2 = vsbVar2.s0;
                        if (cc8Var2 != null && (cc8Var2.getCurrentBrush() instanceof u21)) {
                            cc8Var2.b();
                            vsbVar2.O0.setSelectedIndex(1);
                            vsbVar2.s((v21) v21.a.get(0));
                            return;
                        }
                        vsbVar2.h0.c();
                        return;
                    case 2:
                        cc8 cc8Var3 = vsbVar2.s0;
                        zrc zrcVar2 = vsbVar2.h0;
                        if (zrcVar2.a()) {
                            if (cc8Var3 != null && (cc8Var3.getCurrentBrush() instanceof u21)) {
                                cc8Var3.b();
                                vsbVar2.O0.setSelectedIndex(1);
                                vsbVar2.s((v21) v21.a.get(0));
                            }
                            if (cc8Var3 != null) {
                                cc8Var3.a();
                            }
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            vsbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        ca4 ca4Var = vsbVar2.n0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (vsbVar2.Y1) {
                            vsbVar2.m0(false);
                        }
                        vsbVar2.v0(vsbVar2.n0);
                        vsbVar2.x0(null, true);
                        return;
                    default:
                        vsbVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, zdf.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackground(j6c.c0(822083583, 7, -1));
        linearLayout.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131746873, null));
        linearLayout.addView(nk4.l(context, 2131232562), zdf.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, zdf.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new p20((byte) 13));
        frameLayout.addView(linearLayout, zdf.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.S0 = textView2;
        textView2.setBackground(j6c.c0(822083583, 7, -1));
        textView2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        textView2.setText(on6.M0(2131746885, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(cm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vsb vsbVar2 = vsbVar;
                switch (b) {
                    case 0:
                        if (vsbVar2.f1) {
                            vsbVar2.C0(false);
                            return;
                        } else if (vsbVar2.Y1) {
                            vsbVar2.m0(true);
                            return;
                        } else if (vsbVar2.o0) {
                            vsbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = vsbVar2.p1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        cc8 cc8Var2 = vsbVar2.s0;
                        if (cc8Var2 != null && (cc8Var2.getCurrentBrush() instanceof u21)) {
                            cc8Var2.b();
                            vsbVar2.O0.setSelectedIndex(1);
                            vsbVar2.s((v21) v21.a.get(0));
                            return;
                        }
                        vsbVar2.h0.c();
                        return;
                    case 2:
                        cc8 cc8Var3 = vsbVar2.s0;
                        zrc zrcVar2 = vsbVar2.h0;
                        if (zrcVar2.a()) {
                            if (cc8Var3 != null && (cc8Var3.getCurrentBrush() instanceof u21)) {
                                cc8Var3.b();
                                vsbVar2.O0.setSelectedIndex(1);
                                vsbVar2.s((v21) v21.a.get(0));
                            }
                            if (cc8Var3 != null) {
                                cc8Var3.a();
                            }
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            vsbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        ca4 ca4Var = vsbVar2.n0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (vsbVar2.Y1) {
                            vsbVar2.m0(false);
                        }
                        vsbVar2.v0(vsbVar2.n0);
                        vsbVar2.x0(null, true);
                        return;
                    default:
                        vsbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = wz8.l(frameLayout, textView2, zdf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.T0 = l;
        l.setBackground(j6c.c0(822083583, 7, -1));
        l.setText(on6.M0(2131752060, null));
        l.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(cm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vsb vsbVar2 = vsbVar;
                switch (b) {
                    case 0:
                        if (vsbVar2.f1) {
                            vsbVar2.C0(false);
                            return;
                        } else if (vsbVar2.Y1) {
                            vsbVar2.m0(true);
                            return;
                        } else if (vsbVar2.o0) {
                            vsbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = vsbVar2.p1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        cc8 cc8Var2 = vsbVar2.s0;
                        if (cc8Var2 != null && (cc8Var2.getCurrentBrush() instanceof u21)) {
                            cc8Var2.b();
                            vsbVar2.O0.setSelectedIndex(1);
                            vsbVar2.s((v21) v21.a.get(0));
                            return;
                        }
                        vsbVar2.h0.c();
                        return;
                    case 2:
                        cc8 cc8Var3 = vsbVar2.s0;
                        zrc zrcVar2 = vsbVar2.h0;
                        if (zrcVar2.a()) {
                            if (cc8Var3 != null && (cc8Var3.getCurrentBrush() instanceof u21)) {
                                cc8Var3.b();
                                vsbVar2.O0.setSelectedIndex(1);
                                vsbVar2.s((v21) v21.a.get(0));
                            }
                            if (cc8Var3 != null) {
                                cc8Var3.a();
                            }
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            vsbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        ca4 ca4Var = vsbVar2.n0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (vsbVar2.Y1) {
                            vsbVar2.m0(false);
                        }
                        vsbVar2.v0(vsbVar2.n0);
                        vsbVar2.x0(null, true);
                        return;
                    default:
                        vsbVar2.x0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = wz8.l(frameLayout, l, zdf.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.U0 = l2;
        l2.setBackground(j6c.c0(822083583, 7, -1));
        l2.setText(on6.M0(2131751313, null));
        l2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(cm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vsb vsbVar2 = vsbVar;
                switch (b) {
                    case 0:
                        if (vsbVar2.f1) {
                            vsbVar2.C0(false);
                            return;
                        } else if (vsbVar2.Y1) {
                            vsbVar2.m0(true);
                            return;
                        } else if (vsbVar2.o0) {
                            vsbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = vsbVar2.p1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        cc8 cc8Var2 = vsbVar2.s0;
                        if (cc8Var2 != null && (cc8Var2.getCurrentBrush() instanceof u21)) {
                            cc8Var2.b();
                            vsbVar2.O0.setSelectedIndex(1);
                            vsbVar2.s((v21) v21.a.get(0));
                            return;
                        }
                        vsbVar2.h0.c();
                        return;
                    case 2:
                        cc8 cc8Var3 = vsbVar2.s0;
                        zrc zrcVar2 = vsbVar2.h0;
                        if (zrcVar2.a()) {
                            if (cc8Var3 != null && (cc8Var3.getCurrentBrush() instanceof u21)) {
                                cc8Var3.b();
                                vsbVar2.O0.setSelectedIndex(1);
                                vsbVar2.s((v21) v21.a.get(0));
                            }
                            if (cc8Var3 != null) {
                                cc8Var3.a();
                            }
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            vsbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        ca4 ca4Var = vsbVar2.n0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (vsbVar2.Y1) {
                            vsbVar2.m0(false);
                        }
                        vsbVar2.v0(vsbVar2.n0);
                        vsbVar2.x0(null, true);
                        return;
                    default:
                        vsbVar2.x0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, zdf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        ec8 ec8Var = new ec8(vsbVar, context, e);
        this.x0 = ec8Var;
        ec8Var.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), 0);
        ec8Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(ec8Var, zdf.e(-1, 104, 80));
        ta8 ta8Var = new ta8(context, (aqbVar == null || aqbVar.v() || aqbVar.u || tn0Var == null) ? false : true);
        this.O0 = ta8Var;
        ta8Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        ta8Var.setDelegate(this);
        ta8Var.setSelectedIndex(1);
        ec8Var.addView(ta8Var, zdf.c(48.0f, -1));
        pa8 pa8Var = new pa8(context);
        this.P0 = pa8Var;
        pa8Var.setPadding(cm.M(16.0f), 0, cm.M(8.0f), 0);
        pa8Var.setVisibility(8);
        pa8Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                vsb vsbVar2 = vsbVar;
                switch (b) {
                    case 0:
                        qyb qybVar3 = vsbVar2.e1;
                        vsbVar2.z0(qybVar3);
                        jm8.e(i5).j(qybVar3.c);
                        return;
                    default:
                        vsbVar2.P0.setTypeface(jm8.e(i5).j);
                        return;
                }
            }
        });
        pa8Var.setAlignment(jm8.e(i).g);
        ec8Var.addView(pa8Var, zdf.c(48.0f, -1));
        rb8 rb8Var = new rb8(vsbVar, context, (byte) 0);
        this.y0 = rb8Var;
        addView(rb8Var, zdf.c(-1.0f, -1));
        bb8 bb8Var = new bb8(context);
        this.Q0 = bb8Var;
        bb8Var.setVisibility(8);
        bb8Var.setOnItemClickListener(new qo4(vsbVar, (byte) 16));
        pa8Var.setTypefaceListView(bb8Var);
        rb8Var.addView(bb8Var, zdf.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(j6c.u0(j6c.A8, yv5Var));
        sb8 sb8Var = new sb8(vsbVar, context);
        this.a1 = sb8Var;
        sb8Var.setVisibility(8);
        sb8Var.setColorPalette(jm8.e(i));
        sb8Var.setColorListener(new fx(vsbVar, (byte) 11));
        ec8Var.addView(sb8Var, zdf.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        fa8 fa8Var = new fa8(context);
        this.e0 = fa8Var;
        fa8Var.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        fa8Var.setBackground(j6c.c0(1090519039, 1, -1));
        ec8Var.addView(fa8Var, zdf.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        fa8Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                vsb vsbVar2 = vsbVar;
                switch (b) {
                    case 0:
                        if (vsbVar2.f1) {
                            vsbVar2.C0(false);
                            return;
                        } else if (vsbVar2.Y1) {
                            vsbVar2.m0(true);
                            return;
                        } else if (vsbVar2.o0) {
                            vsbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = vsbVar2.p1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        cc8 cc8Var2 = vsbVar2.s0;
                        if (cc8Var2 != null && (cc8Var2.getCurrentBrush() instanceof u21)) {
                            cc8Var2.b();
                            vsbVar2.O0.setSelectedIndex(1);
                            vsbVar2.s((v21) v21.a.get(0));
                            return;
                        }
                        vsbVar2.h0.c();
                        return;
                    case 2:
                        cc8 cc8Var3 = vsbVar2.s0;
                        zrc zrcVar2 = vsbVar2.h0;
                        if (zrcVar2.a()) {
                            if (cc8Var3 != null && (cc8Var3.getCurrentBrush() instanceof u21)) {
                                cc8Var3.b();
                                vsbVar2.O0.setSelectedIndex(1);
                                vsbVar2.s((v21) v21.a.get(0));
                            }
                            if (cc8Var3 != null) {
                                cc8Var3.a();
                            }
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            vsbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        ca4 ca4Var = vsbVar2.n0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (vsbVar2.Y1) {
                            vsbVar2.m0(false);
                        }
                        vsbVar2.v0(vsbVar2.n0);
                        vsbVar2.x0(null, true);
                        return;
                    default:
                        vsbVar2.x0(null, true);
                        return;
                }
            }
        });
        ka8 ka8Var = new ka8(context);
        this.f0 = ka8Var;
        ka8Var.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        ka8Var.setBackground(j6c.c0(1090519039, 1, -1));
        ka8Var.setOnClickListener(new i65(vsbVar, context, e, (byte) 12));
        ec8Var.addView(ka8Var, zdf.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        lc8 lc8Var = new lc8(context);
        this.H0 = lc8Var;
        qyb qybVar3 = qybVar;
        lc8Var.setColorSwatch(qybVar3);
        lc8Var.setRenderView(cc8Var);
        lc8Var.setValueOverride(br4Var);
        qybVar3.c = br4Var.get();
        lc8Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                vsb vsbVar2 = vsbVar;
                switch (b) {
                    case 0:
                        qyb qybVar32 = vsbVar2.e1;
                        vsbVar2.z0(qybVar32);
                        jm8.e(i5).j(qybVar32.c);
                        return;
                    default:
                        vsbVar2.P0.setTypeface(jm8.e(i5).j);
                        return;
                }
            }
        });
        addView(lc8Var, zdf.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.z0 = frameLayout2;
        addView(frameLayout2, zdf.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(cm.M(2.0f));
        y0(qybVar3, null, false);
        s((v21) v21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = cm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), cm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.s1 = new tb8(vsbVar, ptbVar, new cd5(vsbVar, ptbVar, (byte) 18));
        v24.B1 = 1;
    }

    public static void A0(b4c b4cVar, int i) {
        int i2;
        b4cVar.setAlign(i);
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
        b4cVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = on6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        b4cVar.getEditText().setTextAlignment(i3);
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

    private g4b getPaintingSize() {
        g4b g4bVar = this.l0;
        if (g4bVar != null) {
            return g4bVar;
        }
        g4b g4bVar2 = new g4b(1080.0f, 1920.0f);
        this.l0 = g4bVar2;
        return g4bVar2;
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
            dc8 dc8Var = this.v0;
            if (i < dc8Var.getChildCount()) {
                View childAt = dc8Var.getChildAt(i);
                if (childAt instanceof olb) {
                    ImageReceiver imageReceiver = ((olb) childAt).C0;
                    bi9 x = imageReceiver.x();
                    gn l = imageReceiver.l();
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
        qyb qybVar = this.e1;
        int i2 = qybVar.a;
        qybVar.a = i;
        y0(qybVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new eo(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        ca4 ca4Var = this.n0;
        if (ca4Var instanceof b4c) {
            ((b4c) ca4Var).setType(i);
        }
        jm8 e = jm8.e(this.j1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    public void setTextWeightRange(ca4 ca4Var) {
        boolean z = ca4Var instanceof pe1;
        lc8 lc8Var = this.H0;
        if (z) {
            lc8Var.b(0.3f, 1.1f);
        } else {
            lc8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, zdf.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(on6.M0(2131746883, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = j6c.c6;
        yv5 yv5Var = this.k1;
        m7c.R(textView2, j6c.c0(j6c.u0(i, yv5Var), 7, -1), null, m7c.M(i), yv5Var);
        this.L0.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        this.L0.setTextColor(-1);
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(cm.o());
        this.L0.setSingleLine();
        this.L0.setOnClickListener(new View.OnClickListener(this) {
            public final ic8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ic8 ic8Var = this.b;
                switch (b) {
                    case 0:
                        ic8Var.t0();
                        return;
                    case 1:
                        ic8Var.L0(2);
                        if (!(ic8Var.n0 instanceof b4c)) {
                            ic8Var.T1 = true;
                            ic8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (ic8Var.o0) {
                            ic8Var.x0(null, true);
                            return;
                        } else {
                            ic8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.L0, zdf.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(on6.M0(2131746882, null).toUpperCase());
        m7c.R(this.M0, j6c.c0(j6c.u0(i, yv5Var), 7, -1), null, m7c.M(i), yv5Var);
        this.M0.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final ic8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ic8 ic8Var = this.b;
                switch (b) {
                    case 0:
                        ic8Var.t0();
                        return;
                    case 1:
                        ic8Var.L0(2);
                        if (!(ic8Var.n0 instanceof b4c)) {
                            ic8Var.T1 = true;
                            ic8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (ic8Var.o0) {
                            ic8Var.x0(null, true);
                            return;
                        } else {
                            ic8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(cm.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, zdf.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(on6.M0(2131746881, null).toUpperCase());
        m7c.R(this.N0, j6c.c0(j6c.u0(i, yv5Var), 7, -1), null, m7c.M(i), yv5Var);
        this.N0.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(cm.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final ic8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ic8 ic8Var = this.b;
                switch (b) {
                    case 0:
                        ic8Var.t0();
                        return;
                    case 1:
                        ic8Var.L0(2);
                        if (!(ic8Var.n0 instanceof b4c)) {
                            ic8Var.T1 = true;
                            ic8Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (ic8Var.o0) {
                            ic8Var.x0(null, true);
                            return;
                        } else {
                            ic8Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.N0, zdf.l(1.0f, 0, -2));
    }

    @Override
    public final void A(ca4 ca4Var) {
        I0(false);
        G0(ca4Var);
    }

    public final void B0() {
        int i;
        zxc zxcVar;
        float f;
        ca4 ca4Var;
        ca4 ca4Var2;
        j14[] j14VarArr;
        ca4 ca4Var3;
        ArrayList arrayList = this.u1;
        if (arrayList != null) {
            aqb aqbVar = this.t1;
            this.t1 = null;
            this.u1 = null;
            int size = arrayList.size();
            boolean z = false;
            pe1 pe1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.v0;
                if (i2 < size) {
                    zxc zxcVar2 = (zxc) arrayList.get(i2);
                    byte b = zxcVar2.a;
                    if (b == 11) {
                        if (pe1Var != null) {
                            pe1Var.u(zxcVar2.V, zxcVar2.W, zxcVar2.j, zxcVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            pe1 Y = Y();
                            Y.setType(zxcVar2.b);
                            Y.setTypeface(zxcVar2.n);
                            Y.setBaseFontSize(zxcVar2.m);
                            A0(Y, zxcVar2.p);
                            qyb swatch = Y.getSwatch();
                            swatch.a = zxcVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(zxcVar2.V, zxcVar2.W, zxcVar2.j, zxcVar2.X);
                            f = 1.0f;
                            i = i2;
                            pe1Var = Y;
                            ca4Var3 = Y;
                            zxcVar = zxcVar2;
                            ca4Var = ca4Var3;
                        }
                    } else if (b == 0) {
                        ac8 e0 = e0(zxcVar2.C, zxcVar2.B);
                        if ((zxcVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = zxcVar2.q;
                        layoutParams.height = zxcVar2.r;
                        f = 1.0f;
                        i = i2;
                        ca4Var3 = e0;
                        zxcVar = zxcVar2;
                        ca4Var = ca4Var3;
                    } else {
                        if (b == 1) {
                            b4c f0 = f0(z);
                            f0.setType(zxcVar2.b);
                            f0.setTypeface(zxcVar2.n);
                            f0.setBaseFontSize(zxcVar2.m);
                            SpannableString spannableString = new SpannableString(zxcVar2.j);
                            ArrayList arrayList2 = zxcVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                yxc yxcVar = (yxc) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                cn cnVar = new cn(yxcVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = yxcVar.offset;
                                spannableString.setSpan(cnVar, i4, yxcVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = m14.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (j14VarArr = (j14[]) ((Spanned) m).getSpans(0, m.length(), j14.class)) != null) {
                                for (j14 j14Var : j14VarArr) {
                                    j14Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, zxcVar2.p);
                            qyb swatch2 = f0.getSwatch();
                            swatch2.a = zxcVar2.l;
                            f0.setSwatch(swatch2);
                            ca4Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                ep8 b0 = b0(zxcVar2.j, false);
                                b0.M0 = zxcVar2.u;
                                b0.G0 = false;
                                if ((zxcVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((zxcVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = zxcVar2.q;
                                layoutParams2.height = zxcVar2.r;
                                ca4Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = aqbVar.v;
                                boolean z2 = aqbVar.K;
                                this.T1 = true;
                                f = 1.0f;
                                zxcVar = zxcVar2;
                                ca4 zb8Var = new zb8(this, getContext(), V(), arrayList5, this.I1, z2, this.J1);
                                zb8Var.setDelegate(this);
                                r15.addView(zb8Var);
                                W();
                                if (zxcVar.q > 0 && zxcVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = zb8Var.getLayoutParams();
                                    layoutParams3.width = zxcVar.q;
                                    layoutParams3.height = zxcVar.r;
                                }
                                ca4Var = zb8Var;
                            } else {
                                zxcVar = zxcVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    up6 a0 = a0(zxcVar.O, zxcVar.N);
                                    int i5 = zxcVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(zxcVar.b);
                                    ca4Var = a0;
                                } else {
                                    if (b == 8) {
                                        fid fidVar = zxcVar.P;
                                        if (fidVar != null) {
                                            iid g0 = g0(fidVar);
                                            int i6 = zxcVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(zxcVar.b);
                                            ca4Var = g0;
                                        }
                                    } else if (b == 7) {
                                        pi6 Z = Z(zxcVar.a0);
                                        ei6 ei6Var = Z.v0;
                                        int i7 = zxcVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = ei6Var.e();
                                        int i8 = ei6Var.h;
                                        int i9 = ei6Var.f;
                                        if (e) {
                                            ei6Var.setPreviewType(zxcVar.b);
                                        }
                                        byte b2 = zxcVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            ei6Var.d();
                                            zxcVar.q = ((int) Math.ceil(ei6Var.e0)) + i9 + i9;
                                            zxcVar.r = ((int) Math.ceil(ei6Var.f0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.w1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            ca4Var = Z;
                                        }
                                    } else if (b == 4) {
                                        tj9 c0 = c0(false);
                                        c0.s(vk9.d(zxcVar.N.reaction), false);
                                        if (zxcVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        ca4Var = c0;
                                        if (zxcVar.N.dark) {
                                            c0.q(false);
                                            ca4Var = c0;
                                        }
                                    } else if (b == 5 && aqbVar.o0 != null) {
                                        d6a d0 = d0(aqbVar.p0, false);
                                        qtb qtbVar = ((vsb) this).i2;
                                        gtb gtbVar = qtbVar.b1;
                                        if (gtbVar != null) {
                                            gtbVar.x = d0;
                                            b0d b0dVar = gtbVar.y;
                                            if (b0dVar != null) {
                                                b0dVar.z0(d0.z0);
                                            }
                                        }
                                        htb htbVar = qtbVar.g1;
                                        if (htbVar != null) {
                                            htbVar.setHasRoundVideo(true);
                                        }
                                        ca4Var = d0;
                                        if ((zxcVar.b & 2) != 0) {
                                            boolean z3 = !d0.w0;
                                            d0.w0 = z3;
                                            d0.x0.f(z3, true);
                                            d0.invalidate();
                                            ca4Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        zxcVar = zxcVar2;
                        f = 1.0f;
                        ca4Var = ca4Var2;
                    }
                    ca4Var.setX((zxcVar.c * this.v1) - (((f - zxcVar.v) * zxcVar.q) / 2.0f));
                    ca4Var.setY((zxcVar.d * this.w1) - (((f - zxcVar.v) * zxcVar.r) / 2.0f));
                    ca4Var.setPosition(new PointF((zxcVar.q / 2.0f) + ca4Var.getX(), (zxcVar.r / 2.0f) + ca4Var.getY()));
                    ca4Var.setScale(zxcVar.v);
                    ca4Var.setRotation((float) (((-zxcVar.e) / 3.141592653589793d) * 180.0d));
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
        if (this.f1 != z) {
            this.f1 = z;
            j7b j7bVar = this.g1;
            if (j7bVar != null) {
                j7bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            j7b j7bVar2 = new j7b(new ns4(f));
            this.g1 = j7bVar2;
            k7b k7bVar = new k7b();
            if (!z) {
                f2 = 0.0f;
            }
            k7bVar.i = f2;
            k7bVar.b(1250.0f);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            if (!this.s1.c() && this.b2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.g1.b(new ey3() {
                @Override
                public final void a(j7b j7bVar3, float f3, float f4) {
                    float f5;
                    int i;
                    ic8 ic8Var = ic8.this;
                    ec8 ec8Var = ic8Var.x0;
                    float f6 = f3 / 1000.0f;
                    ic8Var.h1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(ic8Var.h1, 0.25f) * cm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(ic8Var.h1, 0.25f) / 0.25f));
                    sb8 sb8Var = ic8Var.a1;
                    float f9 = ic8Var.h1;
                    boolean z3 = z;
                    sb8Var.I1(z3, f9);
                    ka8 ka8Var = ic8Var.f0;
                    ka8Var.setProgress(ic8Var.h1);
                    fa8 fa8Var = ic8Var.e0;
                    fa8Var.setProgress(ic8Var.h1);
                    ic8Var.A0.setTranslationY(cm.M(32.0f) * ic8Var.h1);
                    AnimatorSet animatorSet = ic8Var.r1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = ic8Var.h1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        ka8Var.setAlpha(cm.U1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        fa8Var.setAlpha(cm.U1(f11, f7, f10));
                        float M = cm.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        ec8Var.setTranslationY(translationY - (M * i));
                    }
                    ec8Var.invalidate();
                    if (viewGroup == ic8Var.P0) {
                        ic8Var.y0.invalidate();
                    }
                }
            });
            this.g1.a(new fb8(this, z, (byte) 0));
            this.g1.h();
            if (z) {
                sb8 sb8Var = this.a1;
                sb8Var.setVisibility(0);
                sb8Var.setSelectedColorIndex(jm8.e(this.j1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        pa8 pa8Var = this.P0;
        tb8 tb8Var = this.s1;
        if (i == 1) {
            i84 i84Var = this.X1;
            if (i84Var != null && i84Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            i84 i84Var2 = this.X1;
            ptb ptbVar = this.q1;
            if (i84Var2 != null && i84Var2.g1 != ztc.w0) {
                ptbVar.removeView(i84Var2);
                i84Var2 = null;
                this.X1 = null;
            }
            if (i84Var2 == null) {
                i84 i84Var3 = new i84(null, true, false, false, getContext(), false, null, null, true, this.k1, false, false);
                this.X1 = i84Var3;
                i84Var3.z2 = false;
                i84Var3.Y0 = true;
                i84Var3.setVisibility(8);
                if (cm.R1()) {
                    this.X1.setForseMultiwindowLayout(true);
                }
                this.X1.setDelegate(new bc8(this));
                ptbVar.addView(this.X1);
            }
            this.X1.setVisibility(0);
            this.Y1 = true;
            i84 i84Var4 = this.X1;
            if (this.d2 <= 0) {
                if (cm.R1()) {
                    this.d2 = cm.M(150.0f);
                } else {
                    this.d2 = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                }
            }
            int i2 = this.e2;
            if (i2 <= 0) {
                if (cm.R1()) {
                    i2 = cm.M(150.0f);
                    this.e2 = i2;
                } else {
                    i2 = ep7.d1().getInt("kbd_height_land3", cm.M(200.0f));
                    this.e2 = i2;
                }
            }
            Point point = cm.q;
            if (point.x <= point.y) {
                i2 = this.d2;
            }
            int paddingUnderContainer = ptbVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i84Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            i84Var4.setLayoutParams(layoutParams);
            if (!cm.E && !cm.R1()) {
                ca4 ca4Var = this.n0;
                if (ca4Var instanceof b4c) {
                    cm.w1(((b4c) ca4Var).getEditText());
                }
            }
            this.b2 = paddingUnderContainer;
            tb8Var.a();
            requestLayout();
            r12 emojiButton = pa8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(p12.d, true);
            }
            if (!z) {
                if (this.Z1) {
                    this.c2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b2, 0.0f);
                    ofFloat.addUpdateListener(new cb8(this, (byte) 1));
                    ofFloat.addListener(new wb8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            r12 emojiButton2 = pa8Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(p12.e, true);
            }
            i84 i84Var5 = this.X1;
            if (i84Var5 != null) {
                this.Y1 = false;
                if (cm.D || cm.E) {
                    i84Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.b2 = 0;
                tb8Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(pi6 pi6Var) {
        oqb oqbVar = new oqb(getContext(), this.k1, this.K1, new cd5(this, pi6Var, (byte) 20));
        if (pi6Var != null) {
            di6 di6Var = pi6Var.z0;
            oqbVar.W1 = true;
            nz3 nz3Var = oqbVar.T1;
            nz3 nz3Var2 = oqbVar.S1;
            if (di6Var != null) {
                oqbVar.a2 = di6Var.d;
                oqbVar.b2 = false;
                nz3Var2.setText(di6Var.c);
                nz3Var.setText(di6Var.b);
                oqbVar.g2 = !TextUtils.isEmpty(di6Var.b);
                oqbVar.h2 = di6Var.f;
                oqbVar.i2 = di6Var.e;
            } else {
                nz3Var2.setText("");
                nz3Var.setText("");
                oqbVar.h2 = true;
                oqbVar.i2 = false;
            }
            String M0 = on6.M0(2131744162, null);
            f71 f71Var = oqbVar.V1;
            f71Var.i(M0, false, true);
            md4 md4Var = oqbVar.R1;
            if (md4Var != null) {
                md4Var.O(false);
            }
            f71Var.setEnabled(oqbVar.V0(nz3Var2.getText().toString()));
            oqbVar.W1 = false;
        }
        oqbVar.setOnDismissListener(new qb8(this, (byte) 1));
        oqbVar.show();
        s0(true);
    }

    public final void F0(up6 up6Var, rvc rvcVar) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.GeoPoint geoPoint;
        d42 d42Var = new d42(getContext(), new yb8(this, rvcVar), false, true, false, this.k1);
        d42Var.g3 = new e4g((byte) 23);
        x22 x22Var = d42Var.E2;
        if (up6Var != null && (messageMedia = up6Var.z0) != null && (geoPoint = messageMedia.geo) != null) {
            d42Var.C4 = new double[]{geoPoint.lat, geoPoint._long};
            d42Var.S0 = true;
            x22Var.setVisibility(8);
        } else if (this.y1) {
            d42Var.A4 = this.A1;
            d42Var.B4 = this.z1;
            d42Var.S0 = true;
            x22Var.setVisibility(8);
        } else {
            d42Var.S0 = true;
            x22Var.setVisibility(8);
        }
        d42Var.setOnDismissListener(new qb8(this, (byte) 0));
        d42Var.u0();
        d42Var.show();
    }

    public final void G0(ca4 ca4Var) {
        if (ca4Var instanceof dg7) {
            o8 o8Var = this.l1;
            if (o8Var != null && o8Var.isShowing()) {
                this.l1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.W1;
        ca4Var.getLocationInWindow(iArr);
        float scaleX = ca4Var.getScaleX() * ca4Var.getWidth();
        dc8 dc8Var = this.v0;
        float scaleX2 = dc8Var.getScaleX() * scaleX;
        float scaleY = ca4Var.getScaleY();
        float scaleY2 = dc8Var.getScaleY() * scaleY * ca4Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new jb8(this, ca4Var, (byte) 1), this, 51, i, i2 - cm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, ic8 ic8Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.l1;
        if (o8Var != null && o8Var.isShowing()) {
            this.l1.d(true);
            return;
        }
        if (this.m1 == null) {
            this.n1 = new Rect();
            hc8 hc8Var = new hc8(this, getContext());
            this.m1 = hc8Var;
            hc8Var.setAnimationEnabled(true);
            this.m1.setOnTouchListener(new c7(this, (byte) 11));
            this.m1.setDispatchKeyEventListener(new mb8(this));
            this.m1.setShownFromBottom(true);
        }
        hc8 hc8Var2 = this.m1;
        hc8Var2.d0 = z;
        hc8Var2.d();
        runnable.run();
        if (this.l1 == null) {
            o8 o8Var2 = new o8(this.m1, -2, -2);
            this.l1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.l1.setOutsideTouchable(true);
            this.l1.setClippingEnabled(true);
            this.l1.setInputMethodMode(2);
            this.l1.setSoftInputMode(0);
            this.l1.getContentView().setFocusableInTouchMode(true);
            this.l1.setOnDismissListener(new z6(this, (byte) 6));
        }
        this.m1.measure(View.MeasureSpec.makeMeasureSpec(cm.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(10000.0f), Integer.MIN_VALUE));
        this.l1.setFocusable(true);
        int measuredWidth = i2 - (this.m1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.m1.getMeasuredHeight();
        this.l1.showAtLocation(ic8Var, i, measuredWidth, measuredHeight);
        o8.i(this.m1);
        Drawable mutate = getContext().getResources().getDrawable(2131232596).mutate();
        hc8 hc8Var3 = this.m1;
        if (z) {
            hc8Var3.setBackgroundDrawable(new wn0(new xn0(this.I1, hc8Var3, 5, false), measuredWidth, measuredHeight, mutate, cm.O(8.3f)));
            return;
        }
        hc8Var3.setBackgroundDrawable(mutate);
        this.m1.setBackgroundColor(-14145495);
    }

    public final void I0(boolean z) {
        if (this.G1 != z) {
            if (z || this.D1 != null) {
                this.G1 = z;
                float f = 0.0f;
                if (z) {
                    this.D1.k();
                    this.D1.setVisibility(0);
                    this.D1.setSelectedReaction(this.E1.getCurrentReaction());
                    this.D1.getParent().bringChildToFront(this.D1);
                    this.H1 = true;
                    this.q1.invalidate();
                    float f2 = this.F1;
                    if (z) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.D1.setTransitionProgress(this.F1);
                    ofFloat.addUpdateListener(new cb8(this, (byte) 2));
                    ofFloat.addListener(new ro4((byte) 16, this, z));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(i83.g);
                    ofFloat.start();
                    return;
                }
                this.E1 = null;
                if (this.D1.getReactionsWindow() != null) {
                    this.D1.getReactionsWindow().e();
                }
                this.D1.animate().alpha(0.0f).setDuration(150L).setListener(new wb8(this, (byte) 0)).start();
            }
        }
    }

    @Override
    public final int J() {
        return this.s1.l - this.q1.getBottomPadding2();
    }

    public final void J0(boolean z) {
        float f;
        if (this.Y0 != z) {
            this.Y0 = z;
            j7b j7bVar = this.Z0;
            if (j7bVar != null) {
                j7bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            j7b j7bVar2 = new j7b(new ns4(f));
            this.Z0 = j7bVar2;
            k7b k7bVar = new k7b();
            if (!z) {
                f2 = 0.0f;
            }
            k7bVar.i = f2;
            k7bVar.b(1250.0f);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            if (z) {
                bb8 bb8Var = this.Q0;
                bb8Var.setAlpha(0.0f);
                bb8Var.setVisibility(0);
            }
            this.Z0.b(new z20(this, (byte) 8));
            this.Z0.a(new fb8(this, z, (byte) 1));
            this.Z0.h();
        }
    }

    public final PointF K0(ca4 ca4Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        h07 h07Var = this.j0;
        if (h07Var != null) {
            f3 = 200.0f / h07Var.c;
        }
        float f4 = 0.2f;
        if (ca4Var != null) {
            PointF position = ca4Var.getPosition();
            float min = Math.min(ca4Var.getHeight(), ca4Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (h07Var != null) {
            f5 = 100.0f / h07Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                dc8 dc8Var = this.v0;
                if (i2 >= dc8Var.getChildCount()) {
                    break;
                }
                View childAt = dc8Var.getChildAt(i2);
                if ((childAt instanceof ca4) && !(childAt instanceof dg7)) {
                    PointF position2 = ((ca4) childAt).getPosition();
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
            int i3 = this.j1;
            jm8 e = jm8.e(i3);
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
            int c = jm8.e(i3).c();
            qyb qybVar = this.e1;
            qybVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.N1 = z2;
            y0(qybVar, null, false);
            this.N1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.F0 = duration;
            duration.setInterpolator(i83.f);
            this.F0.addUpdateListener(new il(this, viewGroup, viewGroup2, (byte) 3));
            this.F0.addListener(new gs1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.F0.start();
        }
    }

    public final void M0() {
        boolean z;
        tb8 tb8Var = this.s1;
        pa8 pa8Var = this.P0;
        if (pa8Var != null) {
            if (tb8Var.c()) {
                pa8Var.a(2131231521);
            } else if (this.Y1) {
                pa8Var.a(2131231513);
            } else {
                pa8Var.a(2131232056);
            }
        }
        if (!tb8Var.c() && !this.Y1) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        cm.R3(1.0f, this.S0, z2, false);
        cm.R3(1.0f, this.R0, z2, false);
        cm.R3(1.0f, this.U0, z, false);
        cm.R3(1.0f, this.T0, z, false);
    }

    public final void N0() {
        float f;
        ca4 ca4Var;
        ObjectAnimator objectAnimator = this.M1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        tb8 tb8Var = this.s1;
        if (((tb8Var.c() && !tb8Var.d) || this.b2 > 0) && (ca4Var = this.n0) != null) {
            f = view.getScaleY() * (-(ca4Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.M1 = ofFloat;
        ofFloat.setDuration(350L);
        this.M1.setInterpolator(i83.h);
        this.M1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic8.O0():void");
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > cm.M(50.0f) && this.Z1 && !cm.E && !cm.R1()) {
            if (z) {
                this.e2 = i;
                ep7.d1().edit().putInt("kbd_height_land3", this.e2).commit();
            } else {
                this.d2 = i;
                ep7.d1().edit().putInt("kbd_height", this.d2).commit();
            }
        }
        boolean z4 = this.Y1;
        tb8 tb8Var = this.s1;
        if (z4) {
            if (z) {
                i2 = this.e2;
            } else {
                i2 = this.d2;
            }
            int paddingUnderContainer = this.q1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.X1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = cm.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.X1.setLayoutParams(layoutParams);
                this.b2 = layoutParams.height;
                tb8Var.a();
                requestLayout();
            }
        }
        if (this.f2 == i && this.g2 == z) {
            return;
        }
        this.f2 = i;
        this.g2 = z;
        boolean z5 = this.Z1;
        ca4 ca4Var = this.n0;
        if (ca4Var instanceof b4c) {
            if (((b4c) ca4Var).getEditText().isFocused() && tb8Var.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Z1 = z2;
        } else {
            this.Z1 = false;
            z2 = false;
        }
        if (z2 && this.Y1) {
            D0(0);
        }
        if (this.b2 != 0 && !(z3 = this.Z1) && z3 != z5 && !this.Y1) {
            this.b2 = 0;
            tb8Var.a();
            requestLayout();
        }
        O0();
        if (z5 && !this.Z1 && this.b2 > 0 && this.c2) {
            this.c2 = false;
        }
        M0();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new j18(this, view, (byte) 13)).start();
    }

    public final PointF V() {
        dc8 dc8Var = this.v0;
        int measuredWidth = dc8Var.getMeasuredWidth();
        int measuredHeight = dc8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.v1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.w1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        cn[] cnVarArr;
        boolean z = this.A1;
        dc8 dc8Var = this.v0;
        boolean z2 = true;
        if (!z && !this.C1) {
            int i = 0;
            loop0: while (true) {
                if (i < dc8Var.getChildCount()) {
                    View childAt = dc8Var.getChildAt(i);
                    boolean z3 = childAt instanceof b4c;
                    int i2 = this.j1;
                    if (z3) {
                        CharSequence text = ((b4c) childAt).getText();
                        if (text instanceof Spanned) {
                            for (cn cnVar : (cn[]) ((Spanned) text).getSpans(0, text.length(), cn.class)) {
                                TLRPC.Document document = cnVar.document;
                                if (document == null) {
                                    document = rm.e(i2, cnVar.getDocumentId());
                                }
                                if (document != null) {
                                    rm.g(i2).e(document);
                                }
                                kj4.H(i2);
                                if (aqb.u(document, kj4.L(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof olb) {
                        TLRPC.Document sticker = ((olb) childAt).getSticker();
                        kj4.H(i2);
                        if (aqb.u(sticker, kj4.L(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof d6a) {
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
        for (int i3 = 0; i3 < dc8Var.getChildCount(); i3++) {
            View childAt2 = dc8Var.getChildAt(i3);
            if (childAt2 instanceof ca4) {
                ((ca4) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        m7c.X(textView, j6c.y8, this.k1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cm.o());
        textView.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final pe1 Y() {
        g4b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        pe1 pe1Var = new pe1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new qyb(1.0f, this.e1.c, -1));
        float f = paintingSize.a / 9.0f;
        kb8 kb8Var = new kb8(this, (byte) 2);
        pe1Var.B0 = (int) (0.5f * f);
        pe1Var.C0 = (int) (f * 2.0f);
        pe1Var.D0 = kb8Var;
        pe1Var.E0 = true;
        pe1Var.setStickyX(2);
        pe1Var.setDelegate(this);
        pe1Var.setMaxWidth(this.v1 - cm.M(32.0f));
        pe1Var.setTypeface(jm8.e(this.j1).j);
        pe1Var.setType(3);
        ke1 ke1Var = this.O1;
        if (ke1Var != null) {
            ke1Var.b(pe1Var);
        } else {
            final ah3 ah3Var = this.Q1;
            Objects.requireNonNull(ah3Var);
            pe1Var.setPositionProvider(new vw6(ah3Var, (byte) 28));
            pe1Var.setOnEditing(new yvc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            ah3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            ah3Var.v0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            pe1Var.setOnSeek(new yvc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            ah3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            ah3Var.v0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.v0.addView(pe1Var, zdf.c(-2.0f, -2));
        A0(pe1Var, 1);
        W();
        h07 h07Var = this.j0;
        if (h07Var != null) {
            pe1Var.j(1.0f / h07Var.c);
            pe1Var.f(-(h07Var.k + h07Var.d));
        }
        return pe1Var;
    }

    public final pi6 Z(di6 di6Var) {
        int measuredWidth;
        int i;
        this.T1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        dc8 dc8Var = this.v0;
        if (dc8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.v1;
        } else {
            measuredWidth = dc8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cm.M(58.0f);
        pi6 pi6Var = new pi6(getContext(), K0, this.j1, di6Var, f / 360.0f, M);
        if (K0.x == dc8Var.getMeasuredWidth() / 2.0f) {
            pi6Var.setStickyX(2);
        }
        if (K0.y == dc8Var.getMeasuredHeight() / 2.0f) {
            pi6Var.setStickyY(2);
        }
        qyb qybVar = this.e1;
        if (qybVar != null && (i = qybVar.a) != -47814) {
            pi6Var.setColor(i);
        }
        pi6Var.setDelegate(this);
        pi6Var.setMaxWidth(M);
        dc8Var.addView(pi6Var, zdf.c(-2.0f, -2));
        W();
        h07 h07Var = this.j0;
        if (h07Var != null) {
            pi6Var.j(1.0f / h07Var.c);
            pi6Var.f(-(h07Var.k + h07Var.d));
        }
        return pi6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final up6 a0(TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        int measuredWidth;
        int i;
        this.T1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        dc8 dc8Var = this.v0;
        if (dc8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.v1;
        } else {
            measuredWidth = dc8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cm.M(58.0f);
        up6 up6Var = new up6(getContext(), K0, this.j1, messageMedia, mediaArea, f / 240.0f, M);
        if (K0.x == dc8Var.getMeasuredWidth() / 2.0f) {
            up6Var.setStickyX(2);
        }
        if (K0.y == dc8Var.getMeasuredHeight() / 2.0f) {
            up6Var.setStickyY(2);
        }
        qyb qybVar = this.e1;
        if (qybVar != null && (i = qybVar.a) != -47814) {
            up6Var.setColor(i);
        }
        up6Var.setDelegate(this);
        up6Var.setMaxWidth(M);
        dc8Var.addView(up6Var, zdf.c(-2.0f, -2));
        W();
        h07 h07Var = this.j0;
        if (h07Var != null) {
            up6Var.j(1.0f / h07Var.c);
            up6Var.f(-(h07Var.k + h07Var.d));
        }
        return up6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A8));
        hashSet.add(Integer.valueOf(j6c.b5));
        hashSet.add(Integer.valueOf(j6c.d5));
        hashSet.add(Integer.valueOf(j6c.l5));
        hashSet.add(Integer.valueOf(j6c.tf));
        hashSet.add(Integer.valueOf(j6c.wf));
        hashSet.add(Integer.valueOf(j6c.zf));
        hashSet.add(Integer.valueOf(j6c.Df));
        hashSet.add(Integer.valueOf(j6c.yf));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.vi));
        hashSet.add(Integer.valueOf(j6c.oi));
        hashSet.add(Integer.valueOf(j6c.ni));
        hashSet.add(Integer.valueOf(j6c.pi));
        hashSet.add(Integer.valueOf(j6c.qi));
        hashSet.add(Integer.valueOf(j6c.vf));
        hashSet.add(Integer.valueOf(j6c.uf));
        hashSet.add(Integer.valueOf(j6c.U6));
    }

    @Override
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final ep8 b0(String str, boolean z) {
        float f;
        g4b g4bVar;
        this.T1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            pj4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        dc8 dc8Var = this.v0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.v1, dc8Var.getMeasuredWidth()) * 0.5d);
            g4bVar = new g4b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.w1, dc8Var.getMeasuredHeight()) * 0.5d);
            g4bVar = new g4b(f * floor2, floor2);
        }
        g4b g4bVar2 = g4bVar;
        Pair O0 = cm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = g4bVar2.a;
            g4bVar2.a = g4bVar2.b;
            g4bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        ep8 ep8Var = new ep8(context, V, g4bVar2, str, intValue);
        ep8Var.setDelegate(this);
        dc8Var.addView(ep8Var);
        W();
        return ep8Var;
    }

    @Override
    public final void c(int i) {
        ca4 ca4Var = this.n0;
        if (ca4Var instanceof b4c) {
            A0((b4c) ca4Var, i);
            jm8 e = jm8.e(this.j1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final tj9 c0(boolean z) {
        String str;
        g4b g4bVar = new g4b(cm.M(106.0f), cm.M(106.0f));
        PointF V = V();
        dc8 dc8Var = this.v0;
        if (dc8Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < dc8Var.getChildCount(); i++) {
                    View childAt = dc8Var.getChildAt(i);
                    if (cff.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < cm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (dc8Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (dc8Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, dc8Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, dc8Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? ca4Var = new ca4(getContext(), V);
        ca4Var.w0 = new xrb(ca4Var);
        ca4Var.x0 = new xrb(ca4Var);
        ca4Var.y0 = new qj9(ca4Var);
        ca4Var.z0 = new qj9(ca4Var);
        hn hnVar = new hn((View) ca4Var);
        ca4Var.B0 = hnVar;
        hn hnVar2 = new hn((View) ca4Var);
        ca4Var.C0 = hnVar2;
        ca4Var.E0 = 1.0f;
        ca4Var.v0 = g4bVar;
        hnVar2.e(true, 1.0f);
        hnVar.e(true, 1.0f);
        ArrayList arrayList = l47.d0(ztc.w0).h;
        qj9 qj9Var = ca4Var.y0;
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
        vk9 b = vk9.b(str);
        ca4Var.A0 = b;
        qj9Var.e(b);
        ca4Var.k();
        ca4Var.setDelegate(this);
        dc8Var.addView(ca4Var);
        W();
        if (z) {
            u0(ca4Var);
            w0(ca4Var);
        }
        return ca4Var;
    }

    public final d6a d0(String str, boolean z) {
        float f;
        this.T1 = true;
        this.V1 = true;
        h0();
        dc8 dc8Var = this.v0;
        int measuredWidth = dc8Var.getMeasuredWidth();
        dc8Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.v1;
        }
        float floor = (float) Math.floor(0.43f * f);
        g4b g4bVar = new g4b(floor, floor);
        d6a d6aVar = new d6a(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - cm.M(16.0f), (g4bVar.b / 2.0f) + cm.M(72.0f)), g4bVar, str);
        d6aVar.setDelegate(this);
        dc8Var.addView(d6aVar);
        W();
        if (z) {
            u0(d6aVar);
            post(new nb8(this, d6aVar, (byte) 0));
        }
        this.V1 = false;
        return d6aVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.U1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h07 h07Var;
        int i = 0;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (h07Var = this.j0) != null) {
            canvas.save();
            if (!this.r0) {
                i = cm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = h07Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * h07Var.e)) / h07Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * h07Var.f)) / h07Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - cm.M(48.0f))) - scaleY) / 2.0f) + cm.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final ac8 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof TLRPC.TL_documentAttributeSticker); i++) {
        }
        float f2 = 0.75f;
        h07 h07Var = this.j0;
        if (h07Var != null) {
            f = -(h07Var.k + h07Var.d);
            f2 = 0.75f / h07Var.c;
        } else {
            f = 0.0f;
        }
        qa6 qa6Var = new qa6(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? olbVar = new olb(context, qa6Var.a, qa6Var.c, qa6Var.b, new g4b(floor, floor), document, obj);
        boolean G4 = ug7.G4(document);
        ImageReceiver imageReceiver = olbVar.C0;
        if (G4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.l0(12);
        olbVar.setDelegate(this);
        this.v0.addView(olbVar);
        W();
        return olbVar;
    }

    public final b4c f0(boolean z) {
        g4b paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        b4c b4cVar = new b4c(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.e1, this.p0);
        float f = paintingSize.a / 9.0f;
        kb8 kb8Var = new kb8(this, (byte) 0);
        b4cVar.B0 = (int) (0.5f * f);
        b4cVar.C0 = (int) (f * 2.0f);
        b4cVar.D0 = kb8Var;
        float f2 = K0.x;
        dc8 dc8Var = this.v0;
        if (f2 == dc8Var.getMeasuredWidth() / 2.0f) {
            b4cVar.setStickyX(2);
        }
        if (K0.y == dc8Var.getMeasuredHeight() / 2.0f) {
            b4cVar.setStickyY(2);
        }
        b4cVar.setDelegate(this);
        b4cVar.setMaxWidth(this.v1 - cm.M(32.0f));
        int i = this.j1;
        b4cVar.setTypeface(jm8.e(i).j);
        b4cVar.setType(jm8.e(i).h);
        dc8Var.addView(b4cVar, zdf.c(-2.0f, -2));
        W();
        h07 h07Var = this.j0;
        if (h07Var != null) {
            b4cVar.j(1.0f / h07Var.c);
            b4cVar.f(-(h07Var.k + h07Var.d));
        }
        if (z) {
            u0(b4cVar);
            b4cVar.q();
            x0(b4cVar, false);
            b4cVar.getFocusedView().requestFocus();
            cm.H3(b4cVar.getFocusedView());
            this.o0 = true;
            int i2 = jm8.e(i).g;
            pa8 pa8Var = this.P0;
            pa8Var.d(i2, true);
            pa8Var.setOutlineType(jm8.e(i).h);
        }
        return b4cVar;
    }

    public final iid g0(fid fidVar) {
        int measuredWidth;
        int i;
        this.T1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        dc8 dc8Var = this.v0;
        if (dc8Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.v1;
        } else {
            measuredWidth = dc8Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - cm.M(58.0f);
        iid iidVar = new iid(getContext(), K0, this.j1, fidVar, f / 240.0f, M);
        if (K0.x == dc8Var.getMeasuredWidth() / 2.0f) {
            iidVar.setStickyX(2);
        }
        if (K0.y == dc8Var.getMeasuredHeight() / 2.0f) {
            iidVar.setStickyY(2);
        }
        qyb qybVar = this.e1;
        if (qybVar != null && (i = qybVar.a) != -47814) {
            iidVar.setColor(i);
        }
        iidVar.setDelegate(this);
        iidVar.setMaxWidth(M);
        dc8Var.addView(iidVar, zdf.c(-2.0f, -2));
        W();
        h07 h07Var = this.j0;
        if (h07Var != null) {
            iidVar.j(1.0f / h07Var.c);
            iidVar.f(-(h07Var.k + h07Var.d));
        }
        return iidVar;
    }

    public int getAdditionalBottom() {
        return cm.M(24.0f);
    }

    public int getAdditionalTop() {
        return cm.M(48.0f);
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
        h07 h07Var = this.j0;
        if (h07Var != null) {
            return h07Var.d + h07Var.k;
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
        cn[] cnVarArr;
        dc8 dc8Var = this.v0;
        int childCount = dc8Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = dc8Var.getChildAt(i);
            if (childAt instanceof olb) {
                TLRPC.Document sticker = ((olb) childAt).getSticker();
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
            } else if (childAt instanceof b4c) {
                CharSequence text = ((b4c) childAt).getText();
                if ((text instanceof Spanned) && (cnVarArr = (cn[]) ((Spanned) text).getSpans(0, text.length(), cn.class)) != null) {
                    for (cn cnVar : cnVarArr) {
                        if (cnVar != null) {
                            TLRPC.Document document = cnVar.document;
                            if (document == null) {
                                document = rm.e(this.j1, cnVar.getDocumentId());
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

    public nq9 getRenderView() {
        return this.s0;
    }

    public ca4 getSelectedEntity() {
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
        if (this.U1) {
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
            dc8 dc8Var = this.v0;
            if (i < dc8Var.getChildCount()) {
                View childAt = dc8Var.getChildAt(i);
                if (childAt instanceof d6a) {
                    if (this.n0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(i83.h).withEndAction(new nb8(this, (d6a) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(ca4 ca4Var) {
        return x0(ca4Var, true);
    }

    public abstract void i0();

    public final dg7 j0() {
        int i = 0;
        while (true) {
            dc8 dc8Var = this.v0;
            if (i < dc8Var.getChildCount()) {
                View childAt = dc8Var.getChildAt(i);
                if (childAt instanceof dg7) {
                    return (dg7) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.aqb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic8.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, aqb):android.graphics.Bitmap");
    }

    public final boolean l0() {
        if (!this.h0.a() && !this.T1) {
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        if (this.Y1) {
            D0(0);
        }
        if (z) {
            i84 i84Var = this.X1;
            if (i84Var != null && i84Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.X1.getMeasuredHeight());
                ofFloat.addUpdateListener(new cb8(this, (byte) 0));
                this.a2 = true;
                ofFloat.addListener(new wb8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        i84 i84Var;
        if (!this.Y1 && (i84Var = this.X1) != null && i84Var.getVisibility() != 8) {
            this.X1.setVisibility(8);
        }
        int i = this.b2;
        this.b2 = 0;
        if (i != 0) {
            this.s1.a();
        }
    }

    @Override
    public final boolean o() {
        return !(this.n0 instanceof dg7);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        ke1 ke1Var = this.O1;
        if (ke1Var != null) {
            ke1Var.f(null);
            le1 le1Var = ke1Var.c;
            if (le1Var != null) {
                le1Var.e();
                ke1Var.c = null;
            }
            ke1Var.a.o(false);
        }
        this.Q1.o(false);
        hk9 hk9Var = this.D1;
        if (hk9Var != null) {
            cm.E2(hk9Var);
            this.D1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        fe1 fe1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = cm.q.y;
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
        ca4 ca4Var = this.n0;
        if (ca4Var != null) {
            ca4Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        ke1 ke1Var = this.O1;
        if (ke1Var != null && (fe1Var = ke1Var.e) != null) {
            fe1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.b2 - this.q1.getPaddingUnderContainer(), J()), 1073741824));
        FrameLayout frameLayout = this.w0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), cm.M(12.0f), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.k0 = false;
        if (cm.M(20.0f) >= 0 && !this.Y1 && !this.a2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (cm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(jm8 jm8Var, Integer num) {
        jm8Var.h(num.intValue(), true);
        jm8Var.g();
        setNewColor(num.intValue());
        this.a1.setSelectedColorIndex(jm8Var.d());
        this.x1 = null;
    }

    public final void q0(Integer num) {
        setNewColor(num.intValue());
        C0(false);
    }

    public final boolean r0() {
        if (this.G1) {
            if (this.D1.getReactionsWindow() != null && !this.D1.getReactionsWindow().r) {
                this.D1.b();
                return true;
            }
            I0(false);
            return true;
        } else if (this.f1) {
            C0(false);
            return true;
        } else if (this.Y1) {
            m0(true);
            return true;
        } else if (!this.o0) {
            return false;
        } else {
            if (this.q0) {
                this.q0 = false;
                this.s1.b(true);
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
    public final void s(v21 v21Var) {
        boolean z = v21Var instanceof p21;
        lc8 lc8Var = this.H0;
        if (!z && !(v21Var instanceof r21)) {
            lc8Var.b(0.05f, 1.0f);
        } else {
            lc8Var.b(0.4f, 1.75f);
        }
        lc8Var.setDrawCenter(!(v21Var instanceof u21));
        cc8 cc8Var = this.s0;
        if (cc8Var.getCurrentBrush() instanceof u21) {
            this.G0 = true;
        }
        cc8Var.setBrush(v21Var);
        qyb qybVar = this.e1;
        int i = qybVar.a;
        qybVar.a = jm8.e(this.j1).c();
        qybVar.c = this.I0.get();
        y0(qybVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(tn0 tn0Var) {
        this.I1 = tn0Var;
    }

    public void setCoverPreview(boolean z) {
        if (this.U1 != z) {
            this.U1 = z;
            if (z) {
                x0(null, true);
            }
            setCoverPause(z);
        }
    }

    public void setCoverTime(long j) {
        int i = 0;
        while (true) {
            dc8 dc8Var = this.v0;
            if (i < dc8Var.getChildCount()) {
                View childAt = dc8Var.getChildAt(i);
                if (childAt instanceof olb) {
                    ImageReceiver imageReceiver = ((olb) childAt).C0;
                    bi9 x = imageReceiver.x();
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
        if (z != this.C1) {
            this.C1 = z;
            W();
        }
    }

    public void setOnCancelButtonClickedListener(Runnable runnable) {
        this.p1 = runnable;
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.o1 = runnable;
    }

    @Override
    public final void t() {
        if (!this.Z1 && !this.Y1) {
            this.T1 = true;
            f0(true);
            return;
        }
        if (this.Y1) {
            ca4 ca4Var = this.n0;
            if (ca4Var instanceof b4c) {
                this.s1.e = true;
                cm.H3(((b4c) ca4Var).getEditText());
            }
        }
        D0(!this.Y1 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new us6(this, (byte) 13), 350L);
        xb8 xb8Var = new xb8(this, getContext(), this.k1, i);
        this.S1 = xb8Var;
        ptb ptbVar = this.q1;
        Objects.requireNonNull(ptbVar);
        xb8Var.v1 = new k25(ptbVar, (byte) 28);
        boolean[] zArr = {true};
        xb8Var.setOnDismissListener(new z96(this, zArr, i, (byte) 1));
        xb8Var.x1 = new mb8(this);
        xb8Var.E0(new q(this, zArr, xb8Var, (byte) 2));
        xb8Var.show();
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

    public final void u0(ca4 ca4Var) {
        this.h0.b(ca4Var.getUUID(), new jb8(this, ca4Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.i1.setColor(-15132391);
    }

    @Override
    public final int[] v(ca4 ca4Var) {
        int[] iArr = this.W1;
        iArr[0] = (int) ca4Var.getPosition().x;
        iArr[1] = (int) ca4Var.getPosition().y;
        return iArr;
    }

    public final void v0(ca4 ca4Var) {
        ca4 ca4Var2 = this.n0;
        if (ca4Var == ca4Var2 && ca4Var2 != null) {
            ca4Var2.l(ca4Var2.r0, false);
            x0(null, true);
            if (ca4Var instanceof b4c) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(ca4Var);
        W();
        if (ca4Var != null) {
            UUID uuid = ca4Var.getUUID();
            zrc zrcVar = this.h0;
            zrcVar.b.remove(uuid);
            zrcVar.c.remove(uuid);
            cm.f3(new noc(zrcVar, (byte) 2));
        }
        lc8 lc8Var = this.H0;
        br4 br4Var = this.I0;
        lc8Var.setValueOverride(br4Var);
        lc8Var.setShowPreview(true);
        float f = br4Var.get();
        qyb qybVar = this.e1;
        qybVar.c = f;
        y0(qybVar, null, false);
        if (!this.V1 && (ca4Var instanceof d6a)) {
            qtb qtbVar = ((vsb) this).i2;
            gtb gtbVar = qtbVar.b1;
            if (gtbVar != null) {
                gtbVar.s(null, null, true);
            }
            vsb vsbVar = qtbVar.z1;
            if (vsbVar != null) {
                vsbVar.h0();
            }
            htb htbVar = qtbVar.g1;
            if (htbVar != null) {
                htbVar.setHasRoundVideo(false);
            }
            aqb aqbVar = qtbVar.O1;
            if (aqbVar != null) {
                File file = aqbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    aqbVar = qtbVar.O1;
                    aqbVar.o0 = null;
                }
                if (aqbVar.p0 != null) {
                    try {
                        new File(qtbVar.O1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    qtbVar.O1.p0 = null;
                }
            }
        }
    }

    @Override
    public final jm8 w() {
        return jm8.e(this.j1);
    }

    public final void w0(ca4 ca4Var) {
        x0(ca4Var, true);
    }

    public final boolean x0(ca4 ca4Var, boolean z) {
        boolean z2;
        fbc fbcVar;
        fbc fbcVar2;
        hk9 hk9Var;
        int i;
        int i2;
        boolean z3 = ca4Var instanceof b4c;
        int i3 = 0;
        if (z3 && ((i2 = this.D0) != -1 ? i2 != 2 : this.C0 != 2)) {
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.f1) {
                C0(false);
            }
            L0(2);
        }
        boolean z4 = true;
        if (z3 && z) {
            b4c b4cVar = (b4c) ca4Var;
            int gravity = b4cVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            pa8 pa8Var = this.P0;
            pa8Var.setAlignment(i);
            za8 typeface = b4cVar.getTypeface();
            if (typeface != null) {
                pa8Var.setTypeface(typeface.a);
            }
            pa8Var.e(b4cVar.getType(), true);
            this.y0.invalidate();
        }
        ca4 ca4Var2 = this.n0;
        if (ca4Var2 != null) {
            if (ca4Var2 == ca4Var) {
                if (!ca4Var.i0) {
                    if (ca4Var instanceof up6) {
                        up6 up6Var = (up6) ca4Var;
                        up6Var.setType((up6Var.getType() + 1) % up6Var.getTypesCount());
                        return true;
                    } else if (ca4Var instanceof iid) {
                        iid iidVar = (iid) ca4Var;
                        iidVar.setType((iidVar.getType() + 1) % iidVar.getTypesCount());
                        return true;
                    } else if (ca4Var instanceof pi6) {
                        pi6 pi6Var = (pi6) ca4Var;
                        ei6 ei6Var = pi6Var.v0;
                        if (ei6Var.e()) {
                            if (ei6Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            ei6Var.setPreviewType(i3);
                            return true;
                        }
                        pi6Var.setType(pi6Var.getNextType());
                        return true;
                    } else if (!this.o0) {
                        if (ca4Var instanceof b4c) {
                            this.q0 = true;
                            i0();
                            return true;
                        } else if (ca4Var instanceof tj9) {
                            tj9 tj9Var = (tj9) ca4Var;
                            if (this.G1 && this.E1 == ca4Var) {
                                tj9Var.q(true);
                                return true;
                            }
                            tj9 tj9Var2 = this.E1;
                            if (tj9Var2 != null && tj9Var2 != tj9Var && (hk9Var = this.D1) != null) {
                                hk9Var.animate().alpha(0.0f).setListener(new ub8(hk9Var, (byte) 0));
                                this.D1 = null;
                                this.G1 = false;
                                this.F1 = 0.0f;
                            }
                            if (this.D1 == null) {
                                hk9 hk9Var2 = new hk9(2, this.j1, new mw0(new y93(), (byte) 2), getContext(), LaunchActivity.Q());
                                this.D1 = hk9Var2;
                                xn0 xn0Var = new xn0(this.I1, hk9Var2, 0, false);
                                this.D1.setPadding(0, cm.M(22.0f), 0, cm.M(22.0f));
                                this.q1.addView(this.D1, zdf.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(lq2.o(-16777216, 120));
                                this.D1.setDelegate(new vb8(this, xn0Var, paint));
                                this.D1.m(null, null, true);
                            }
                            this.D1.setFragment(LaunchActivity.Q());
                            this.E1 = tj9Var;
                            I0(true);
                            return true;
                        } else {
                            G0(ca4Var2);
                            return true;
                        }
                    } else if (ca4Var2 instanceof b4c) {
                        cm.H3(((b4c) ca4Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            ca4Var2.l(ca4Var2.r0, false);
            ca4 ca4Var3 = this.n0;
            if (ca4Var3 instanceof b4c) {
                ((b4c) ca4Var3).r();
                if (!z3) {
                    this.o0 = false;
                    cm.w1(((b4c) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((ca4Var3 instanceof d6a) && (fbcVar2 = ((vsb) this).i2.d1) != null) {
                fbcVar2.l(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        ca4 ca4Var4 = this.n0;
        this.n0 = ca4Var;
        if ((ca4Var4 instanceof b4c) && TextUtils.isEmpty(((b4c) ca4Var4).getText()) && !(ca4Var4 instanceof pe1)) {
            v0(ca4Var4);
        }
        ca4 ca4Var5 = this.n0;
        if (ca4Var4 != ca4Var5 && (ca4Var5 instanceof d6a) && (fbcVar = ((vsb) this).i2.d1) != null) {
            fbcVar.l(true);
        }
        ca4 ca4Var6 = this.n0;
        br4 br4Var = this.I0;
        qyb qybVar = this.e1;
        lc8 lc8Var = this.H0;
        if (ca4Var6 != null) {
            rb8 rb8Var = this.u0;
            ca4Var6.r0 = rb8Var;
            ca4Var6.l(rb8Var, true);
            ca4 ca4Var7 = this.n0;
            if (ca4Var7 instanceof b4c) {
                b4c b4cVar2 = (b4c) ca4Var7;
                b4cVar2.getSwatch().c = qybVar.c;
                b4cVar2.E0 = false;
                z0(b4cVar2.getSwatch());
                setTextWeightRange(b4cVar2);
                lc8Var.setValueOverride(new da6(b4cVar2, (int) (this.l0.a / 9.0f), (byte) 1));
                lc8Var.setShowPreview(false);
            } else {
                lc8Var.setValueOverride(br4Var);
                lc8Var.setShowPreview(true);
                qybVar.c = br4Var.get();
                y0(qybVar, null, false);
            }
        } else {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && this.D0 != 0) {
                valueAnimator2.cancel();
            }
            if (this.f1) {
                C0(false);
            }
            L0(0);
            lc8Var.setValueOverride(br4Var);
            lc8Var.setShowPreview(true);
            qybVar.c = br4Var.get();
            y0(qybVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(qyb qybVar, Integer num, boolean z) {
        qyb qybVar2 = this.e1;
        if (qybVar2 != qybVar) {
            qybVar2.a = qybVar.a;
            qybVar2.b = qybVar.b;
            qybVar2.c = qybVar.c;
            int i = this.j1;
            jm8.e(i).h(qybVar.a, true);
            jm8.e(i).j(qybVar.c);
        }
        int i2 = qybVar.a;
        cc8 cc8Var = this.s0;
        cc8Var.setColor(i2);
        cc8Var.setBrushSize(qybVar.c);
        int i3 = qybVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new y84(this, num, i3, (byte) 3));
            duration.start();
        } else {
            ec8 ec8Var = this.x0;
            if (ec8Var != null) {
                ec8Var.invalidate();
            }
        }
        ca4 ca4Var = this.n0;
        if (ca4Var instanceof b4c) {
            if (!this.N1) {
                ((b4c) ca4Var).setSwatch(new qyb(qybVar.b, qybVar.c, qybVar.a));
            }
        } else if (z) {
            if (ca4Var instanceof up6) {
                ((up6) ca4Var).setColor(qybVar.a);
                ((up6) this.n0).setType(3);
            } else if (ca4Var instanceof iid) {
                ((iid) ca4Var).setColor(qybVar.a);
                ((iid) this.n0).setType(3);
            } else if (ca4Var instanceof pi6) {
                ((pi6) ca4Var).setColor(qybVar.a);
                ((pi6) this.n0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new kb8(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(qyb qybVar) {
        y0(qybVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
