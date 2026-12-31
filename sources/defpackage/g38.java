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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
public abstract class g38 extends dqa implements r18, n54, n18, bqa, keb {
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
    public c99 F1;
    public boolean G0;
    public o89 G1;
    public final j38 H0;
    public float H1;
    public final fx6 I0;
    public boolean I1;
    public final int J0;
    public boolean J1;
    public BigInteger K0;
    public nn0 K1;
    public TextView L0;
    public final k20 L1;
    public TextView M0;
    public final deb M1;
    public TextView N0;
    public boolean N1;
    public final s18 O0;
    public ObjectAnimator O1;
    public final p18 P0;
    public boolean P1;
    public final a28 Q0;
    public final hd1 Q1;
    public final ImageView R0;
    public final bbb R1;
    public final LinearLayout S0;
    public final lh3 S1;
    public final TextView T0;
    public final float[] T1;
    public final TextView U0;
    public w28 U1;
    public final TextView V0;
    public boolean V1;
    public final TextView W0;
    public boolean W1;
    public final Paint X0;
    public boolean X1;
    public final Paint Y0;
    public final int[] Y1;
    public float Z0;
    public w34 Z1;
    public boolean a1;
    public boolean a2;
    public ata b1;
    public boolean b2;
    public final r28 c1;
    public boolean c2;
    public final Paint d1;
    public int d2;
    public final g18 e0;
    public final Paint e1;
    public boolean e2;
    public final k18 f0;
    public final Paint f1;
    public int f2;
    public final Bitmap g0;
    public final kjb g1;
    public int g2;
    public final zff h0;
    public boolean h1;
    public int h2;
    public final uq3 i0;
    public ata i1;
    public boolean i2;
    public final wr6 j0;
    public float j1;
    public boolean k0;
    public final Paint k1;
    public xpa l0;
    public final int l1;
    public boolean m0;
    public final do5 m1;
    public p54 n0;
    public o8 n1;
    public boolean o0;
    public f38 o1;
    public int p0;
    public Rect p1;
    public boolean q0;
    public Runnable q1;
    public final boolean r0;
    public Runnable r1;
    public final b38 s0;
    public final meb s1;
    public final wb t0;
    public AnimatorSet t1;
    public final q28 u0;
    public final s28 u1;
    public final c38 v0;
    public bbb v1;
    public final q28 w0;
    public ArrayList w1;
    public final p28 x0;
    public int x1;
    public final q28 y0;
    public int y1;
    public final FrameLayout z0;
    public cn2 z1;

    public g38(Context context, boolean z, File file, boolean z2, boolean z3, meb mebVar, Activity activity, final int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, bbb bbbVar, int i3, int i4, wr6 wr6Var, nn0 nn0Var, j63 j63Var, k20 k20Var, deb debVar) {
        super(context, activity);
        q38 q38Var;
        nn0 nn0Var2;
        this.C0 = 0;
        this.D0 = -1;
        final sdb sdbVar = (sdb) this;
        fx6 fx6Var = new fx6(sdbVar, (byte) 6);
        this.I0 = fx6Var;
        Paint paint = new Paint(1);
        this.X0 = paint;
        Paint paint2 = new Paint(1);
        this.Y0 = paint2;
        this.d1 = new Paint(1);
        this.e1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f1 = paint3;
        kjb kjbVar = new kjb(1.0f, 0.016773745f, -1);
        this.g1 = kjbVar;
        this.k1 = new Paint(1);
        lh3 lh3Var = new lh3(sdbVar, (byte) 28);
        this.S1 = lh3Var;
        this.T1 = new float[2];
        this.W1 = false;
        this.Y1 = new int[2];
        new js6(sdbVar, (byte) 8);
        setDelegate(this);
        this.K1 = nn0Var;
        this.L1 = k20Var;
        this.A1 = z;
        this.B1 = file;
        this.C1 = z2;
        this.D1 = z3;
        this.s1 = mebVar;
        this.x1 = i3;
        this.y1 = i4;
        this.M1 = debVar;
        this.l1 = i;
        if (z2 && !z3 && bbbVar != null && bbbVar.L != null && !bbbVar.v()) {
            this.R1 = bbbVar;
            File file2 = bbbVar.L;
            hd1 hd1Var = (file2 != null && file2.exists() && DictationAsr.U(i)) ? new hd1(file2, lh3Var) : null;
            this.Q1 = hd1Var;
            if (hd1Var != null) {
                hd1Var.d = new f28(sdbVar, (byte) 0);
            }
        }
        do5 do5Var = new do5(j63Var);
        this.m1 = do5Var;
        this.j0 = wr6Var;
        this.r0 = context instanceof BubbleActivity;
        jc8 e = jc8.e(i);
        e.i(0, true);
        kjbVar.a = e.c();
        kjbVar.c = e.i;
        uq3 uq3Var = new uq3("Paint", true);
        this.i0 = uq3Var;
        this.g0 = bitmap;
        this.J0 = i2;
        zff zffVar = new zff();
        this.h0 = zffVar;
        zffVar.a = new kv7(sdbVar, (byte) 5);
        View view = new View(context);
        this.B0 = view;
        view.setVisibility(8);
        view.setBackgroundColor(1291845632);
        view.setAlpha(0.0f);
        q38 q38Var2 = new q38(getPaintingSize(), null, i2, nn0Var);
        if (bbbVar == null || !bbbVar.u) {
            q38Var = q38Var2;
            nn0Var2 = nn0Var;
        } else {
            q38Var = q38Var2;
            nn0Var2 = null;
        }
        b38 b38Var = new b38(sdbVar, context, q38Var, bitmap, bitmap2, nn0Var2);
        this.s0 = b38Var;
        b38Var.setDelegate(new ej4(sdbVar, (byte) 21));
        b38Var.setUndoStore(zffVar);
        b38Var.setQueue(uq3Var);
        b38Var.setVisibility(4);
        wb wbVar = new wb((byte) 26, context, sdbVar);
        this.t0 = wbVar;
        wbVar.setVisibility(4);
        c38 c38Var = new c38(sdbVar, context, new bn3(sdbVar, (byte) 28));
        this.v0 = c38Var;
        this.v1 = bbbVar;
        this.w1 = arrayList;
        if (this.x1 > 0 && this.y1 > 0) {
            B0();
        }
        c38Var.setVisibility(4);
        this.u0 = new q28(sdbVar, context, (byte) 1);
        q28 q28Var = new q28(sdbVar, context, (byte) 2);
        this.w0 = q28Var;
        q28Var.setPadding(pm.M(4.0f), pm.M(12.0f), pm.M(4.0f), pm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        q28Var.setBackground(new GradientDrawable(orientation, new int[]{1073741824, 0}));
        addView(q28Var, g2i.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.R0 = imageView;
        imageView.setImageResource(2131232562);
        imageView.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
        imageView.setBackground(ave.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sdb sdbVar2 = sdbVar;
                switch (b) {
                    case 0:
                        if (sdbVar2.h1) {
                            sdbVar2.C0(false);
                            return;
                        } else if (sdbVar2.a2) {
                            sdbVar2.m0(true);
                            return;
                        } else if (sdbVar2.o0) {
                            sdbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = sdbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b38 b38Var2 = sdbVar2.s0;
                        if (b38Var2 != null && (b38Var2.getCurrentBrush() instanceof b21)) {
                            b38Var2.b();
                            sdbVar2.O0.setSelectedIndex(1);
                            sdbVar2.s((c21) c21.a.get(0));
                            return;
                        }
                        sdbVar2.h0.c();
                        return;
                    case 2:
                        b38 b38Var3 = sdbVar2.s0;
                        zff zffVar2 = sdbVar2.h0;
                        if (zffVar2.a()) {
                            if (b38Var3 != null && (b38Var3.getCurrentBrush() instanceof b21)) {
                                b38Var3.b();
                                sdbVar2.O0.setSelectedIndex(1);
                                sdbVar2.s((c21) c21.a.get(0));
                            }
                            if (b38Var3 != null) {
                                b38Var3.a();
                            }
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            sdbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        p54 p54Var = sdbVar2.n0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (sdbVar2.a2) {
                            sdbVar2.m0(false);
                        }
                        sdbVar2.v0(sdbVar2.n0);
                        sdbVar2.x0(null, true);
                        return;
                    default:
                        sdbVar2.x0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        q28Var.addView(imageView, g2i.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S0 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(ave.d0(822083583, 7, -1));
        linearLayout.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        TextView textView = new TextView(context);
        this.T0 = textView;
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131746799, null));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131232563);
        linearLayout.addView(imageView2, g2i.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, g2i.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new u20((byte) 13));
        q28Var.addView(linearLayout, g2i.e(-2, 32, 49));
        TextView textView2 = new TextView(context);
        this.U0 = textView2;
        textView2.setBackground(ave.d0(822083583, 7, -1));
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView2.setText(rf6.M0(2131746811, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sdb sdbVar2 = sdbVar;
                switch (b) {
                    case 0:
                        if (sdbVar2.h1) {
                            sdbVar2.C0(false);
                            return;
                        } else if (sdbVar2.a2) {
                            sdbVar2.m0(true);
                            return;
                        } else if (sdbVar2.o0) {
                            sdbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = sdbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b38 b38Var2 = sdbVar2.s0;
                        if (b38Var2 != null && (b38Var2.getCurrentBrush() instanceof b21)) {
                            b38Var2.b();
                            sdbVar2.O0.setSelectedIndex(1);
                            sdbVar2.s((c21) c21.a.get(0));
                            return;
                        }
                        sdbVar2.h0.c();
                        return;
                    case 2:
                        b38 b38Var3 = sdbVar2.s0;
                        zff zffVar2 = sdbVar2.h0;
                        if (zffVar2.a()) {
                            if (b38Var3 != null && (b38Var3.getCurrentBrush() instanceof b21)) {
                                b38Var3.b();
                                sdbVar2.O0.setSelectedIndex(1);
                                sdbVar2.s((c21) c21.a.get(0));
                            }
                            if (b38Var3 != null) {
                                b38Var3.a();
                            }
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            sdbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        p54 p54Var = sdbVar2.n0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (sdbVar2.a2) {
                            sdbVar2.m0(false);
                        }
                        sdbVar2.v0(sdbVar2.n0);
                        sdbVar2.x0(null, true);
                        return;
                    default:
                        sdbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        q28Var.addView(textView2, g2i.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setBackground(ave.d0(822083583, 7, -1));
        textView3.setText(rf6.M0(2131752024, null));
        textView3.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView3.setGravity(16);
        textView3.setTextColor(-1);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 16.0f);
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sdb sdbVar2 = sdbVar;
                switch (b) {
                    case 0:
                        if (sdbVar2.h1) {
                            sdbVar2.C0(false);
                            return;
                        } else if (sdbVar2.a2) {
                            sdbVar2.m0(true);
                            return;
                        } else if (sdbVar2.o0) {
                            sdbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = sdbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b38 b38Var2 = sdbVar2.s0;
                        if (b38Var2 != null && (b38Var2.getCurrentBrush() instanceof b21)) {
                            b38Var2.b();
                            sdbVar2.O0.setSelectedIndex(1);
                            sdbVar2.s((c21) c21.a.get(0));
                            return;
                        }
                        sdbVar2.h0.c();
                        return;
                    case 2:
                        b38 b38Var3 = sdbVar2.s0;
                        zff zffVar2 = sdbVar2.h0;
                        if (zffVar2.a()) {
                            if (b38Var3 != null && (b38Var3.getCurrentBrush() instanceof b21)) {
                                b38Var3.b();
                                sdbVar2.O0.setSelectedIndex(1);
                                sdbVar2.s((c21) c21.a.get(0));
                            }
                            if (b38Var3 != null) {
                                b38Var3.a();
                            }
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            sdbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        p54 p54Var = sdbVar2.n0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (sdbVar2.a2) {
                            sdbVar2.m0(false);
                        }
                        sdbVar2.v0(sdbVar2.n0);
                        sdbVar2.x0(null, true);
                        return;
                    default:
                        sdbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView3.setAlpha(0.0f);
        textView3.setVisibility(8);
        q28Var.addView(textView3, g2i.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setBackground(ave.d0(822083583, 7, -1));
        textView4.setText(rf6.M0(2131751277, null));
        textView4.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        textView4.setGravity(16);
        textView4.setTextColor(-1);
        textView4.setTypeface(pm.o());
        textView4.setTextSize(1, 16.0f);
        textView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sdb sdbVar2 = sdbVar;
                switch (b) {
                    case 0:
                        if (sdbVar2.h1) {
                            sdbVar2.C0(false);
                            return;
                        } else if (sdbVar2.a2) {
                            sdbVar2.m0(true);
                            return;
                        } else if (sdbVar2.o0) {
                            sdbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = sdbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b38 b38Var2 = sdbVar2.s0;
                        if (b38Var2 != null && (b38Var2.getCurrentBrush() instanceof b21)) {
                            b38Var2.b();
                            sdbVar2.O0.setSelectedIndex(1);
                            sdbVar2.s((c21) c21.a.get(0));
                            return;
                        }
                        sdbVar2.h0.c();
                        return;
                    case 2:
                        b38 b38Var3 = sdbVar2.s0;
                        zff zffVar2 = sdbVar2.h0;
                        if (zffVar2.a()) {
                            if (b38Var3 != null && (b38Var3.getCurrentBrush() instanceof b21)) {
                                b38Var3.b();
                                sdbVar2.O0.setSelectedIndex(1);
                                sdbVar2.s((c21) c21.a.get(0));
                            }
                            if (b38Var3 != null) {
                                b38Var3.a();
                            }
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            sdbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        p54 p54Var = sdbVar2.n0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (sdbVar2.a2) {
                            sdbVar2.m0(false);
                        }
                        sdbVar2.v0(sdbVar2.n0);
                        sdbVar2.x0(null, true);
                        return;
                    default:
                        sdbVar2.x0(null, true);
                        return;
                }
            }
        });
        textView4.setAlpha(0.0f);
        textView4.setVisibility(8);
        q28Var.addView(textView4, g2i.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        p28 p28Var = new p28(sdbVar, context, e);
        this.x0 = p28Var;
        p28Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), 0);
        p28Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(p28Var, g2i.e(-1, 104, 80));
        s18 s18Var = new s18(context, (bbbVar == null || bbbVar.v() || bbbVar.u || nn0Var == null) ? false : true);
        this.O0 = s18Var;
        s18Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        s18Var.setDelegate(this);
        s18Var.setSelectedIndex(1);
        p28Var.addView(s18Var, g2i.c(48.0f, -1));
        p18 p18Var = new p18(context);
        this.P0 = p18Var;
        p18Var.setPadding(pm.M(16.0f), 0, pm.M(8.0f), 0);
        p18Var.setVisibility(8);
        p18Var.setDelegate(this);
        post(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                sdb sdbVar2 = sdbVar;
                switch (b) {
                    case 0:
                        kjb kjbVar2 = sdbVar2.g1;
                        sdbVar2.z0(kjbVar2);
                        jc8.e(i5).j(kjbVar2.c);
                        return;
                    default:
                        sdbVar2.P0.setTypeface(jc8.e(i5).j);
                        return;
                }
            }
        });
        p18Var.setAlignment(jc8.e(i).g);
        p28Var.addView(p18Var, g2i.c(48.0f, -1));
        q28 q28Var2 = new q28(sdbVar, context);
        this.y0 = q28Var2;
        addView(q28Var2, g2i.c(-1.0f, -1));
        a28 a28Var = new a28(context);
        this.Q0 = a28Var;
        a28Var.setVisibility(8);
        a28Var.setOnItemClickListener(new si4(sdbVar, (byte) 17));
        p18Var.setTypefaceListView(a28Var);
        q28Var2.addView(a28Var, g2i.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(352321535);
        paint2.setColor(ave.u0(ave.A8, do5Var));
        r28 r28Var = new r28(sdbVar, context);
        this.c1 = r28Var;
        r28Var.setVisibility(8);
        r28Var.setColorPalette(jc8.e(i));
        r28Var.setColorListener(new lx(sdbVar, (byte) 11));
        p28Var.addView(r28Var, g2i.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        g18 g18Var = new g18(context);
        this.e0 = g18Var;
        g18Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        g18Var.setBackground(ave.d0(1090519039, 1, -1));
        p28Var.addView(g18Var, g2i.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        g18Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sdb sdbVar2 = sdbVar;
                switch (b) {
                    case 0:
                        if (sdbVar2.h1) {
                            sdbVar2.C0(false);
                            return;
                        } else if (sdbVar2.a2) {
                            sdbVar2.m0(true);
                            return;
                        } else if (sdbVar2.o0) {
                            sdbVar2.x0(null, true);
                            return;
                        } else {
                            Runnable runnable = sdbVar2.r1;
                            if (runnable != null) {
                                runnable.run();
                                return;
                            }
                            return;
                        }
                    case 1:
                        b38 b38Var2 = sdbVar2.s0;
                        if (b38Var2 != null && (b38Var2.getCurrentBrush() instanceof b21)) {
                            b38Var2.b();
                            sdbVar2.O0.setSelectedIndex(1);
                            sdbVar2.s((c21) c21.a.get(0));
                            return;
                        }
                        sdbVar2.h0.c();
                        return;
                    case 2:
                        b38 b38Var3 = sdbVar2.s0;
                        zff zffVar2 = sdbVar2.h0;
                        if (zffVar2.a()) {
                            if (b38Var3 != null && (b38Var3.getCurrentBrush() instanceof b21)) {
                                b38Var3.b();
                                sdbVar2.O0.setSelectedIndex(1);
                                sdbVar2.s((c21) c21.a.get(0));
                            }
                            if (b38Var3 != null) {
                                b38Var3.a();
                            }
                            zffVar2.c.clear();
                            zffVar2.b.clear();
                            pm.h3(new u8f(zffVar2, (byte) 11));
                            sdbVar2.v0.removeAllViews();
                            return;
                        }
                        return;
                    case 3:
                        p54 p54Var = sdbVar2.n0;
                        if (p54Var instanceof rse) {
                            pm.x1(((rse) p54Var).getFocusedView());
                        }
                        if (sdbVar2.a2) {
                            sdbVar2.m0(false);
                        }
                        sdbVar2.v0(sdbVar2.n0);
                        sdbVar2.x0(null, true);
                        return;
                    default:
                        sdbVar2.x0(null, true);
                        return;
                }
            }
        });
        k18 k18Var = new k18(context);
        this.f0 = k18Var;
        k18Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        k18Var.setBackground(ave.d0(1090519039, 1, -1));
        k18Var.setOnClickListener(new v05(sdbVar, context, e, (byte) 12));
        p28Var.addView(k18Var, g2i.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        j38 j38Var = new j38(context);
        this.H0 = j38Var;
        j38Var.setColorSwatch(kjbVar);
        j38Var.setRenderView(b38Var);
        j38Var.setValueOverride(fx6Var);
        kjbVar.c = fx6Var.get();
        j38Var.setOnUpdate(new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                int i5 = i;
                sdb sdbVar2 = sdbVar;
                switch (b) {
                    case 0:
                        kjb kjbVar2 = sdbVar2.g1;
                        sdbVar2.z0(kjbVar2);
                        jc8.e(i5).j(kjbVar2.c);
                        return;
                    default:
                        sdbVar2.P0.setTypeface(jc8.e(i5).j);
                        return;
                }
            }
        });
        addView(j38Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.z0 = frameLayout;
        addView(frameLayout, g2i.c(-1.0f, -1));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pm.M(2.0f));
        y0(kjbVar, null, false);
        s((c21) c21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = pm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), pm.M(100.0f), (int) (point.y * 0.65d))));
        }
        this.u1 = new s28(sdbVar, mebVar, new i75(sdbVar, mebVar, (byte) 19));
        fz3.B1 = 1;
    }

    public static void A0(rse rseVar, int i) {
        int i2;
        rseVar.setAlign(i);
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
        rseVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = rf6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        rseVar.getEditText().setTextAlignment(i3);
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

    private xpa getPaintingSize() {
        xpa xpaVar = this.l0;
        if (xpaVar != null) {
            return xpaVar;
        }
        xpa xpaVar2 = new xpa(1080.0f, 1920.0f);
        this.l0 = xpaVar2;
        return xpaVar2;
    }

    public static boolean o0(TLRPC.Document document) {
        if (document != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                jvb jvbVar = document.attributes.get(i);
                if ((jvbVar instanceof pvb) || (jvbVar instanceof lvb) || (jvbVar instanceof qvb)) {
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
            c38 c38Var = this.v0;
            if (i < c38Var.getChildCount()) {
                View childAt = c38Var.getChildAt(i);
                if (childAt instanceof p6b) {
                    ImageReceiver imageReceiver = ((p6b) childAt).C0;
                    a79 x = imageReceiver.x();
                    tn l = imageReceiver.l();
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
        kjb kjbVar = this.g1;
        int i2 = kjbVar.a;
        kjbVar.a = i;
        y0(kjbVar, null, true);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new ro(this, i2, i, (byte) 3));
        duration.start();
    }

    private void setTextType(int i) {
        this.p0 = i;
        p54 p54Var = this.n0;
        if (p54Var instanceof rse) {
            ((rse) p54Var).setType(i);
        }
        jc8 e = jc8.e(this.l1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.P0.e(i, true);
    }

    public void setTextWeightRange(p54 p54Var) {
        boolean z = p54Var instanceof md1;
        j38 j38Var = this.H0;
        if (z) {
            j38Var.b(0.3f, 1.1f);
        } else {
            j38Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.A0 = h7Var;
        h7Var.setClipToPadding(false);
        this.A0.setOrientation(0);
        this.x0.addView(this.A0, g2i.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L0 = textView;
        textView.setText(rf6.M0(2131746809, null).toUpperCase());
        TextView textView2 = this.L0;
        int i = ave.c6;
        do5 do5Var = this.m1;
        bwe.R(textView2, ave.d0(ave.u0(i, do5Var), 7, -1), null, bwe.M(i), do5Var);
        this.L0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.L0.setTextColor(-1);
        this.L0.setTextSize(1, 14.0f);
        this.L0.setGravity(1);
        this.L0.setTypeface(pm.o());
        this.L0.setSingleLine();
        this.L0.setOnClickListener(new View.OnClickListener(this) {
            public final g38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g38 g38Var = this.b;
                switch (b) {
                    case 0:
                        g38Var.t0();
                        return;
                    case 1:
                        g38Var.L0(2);
                        if (!(g38Var.n0 instanceof rse)) {
                            g38Var.V1 = true;
                            g38Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (g38Var.o0) {
                            g38Var.x0(null, true);
                            return;
                        } else {
                            g38Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.L0, g2i.p(0, -2, 1.0f, 16));
        TextView textView3 = new TextView(context);
        this.M0 = textView3;
        textView3.setText(rf6.M0(2131746808, null).toUpperCase());
        bwe.R(this.M0, ave.d0(ave.u0(i, do5Var), 7, -1), null, bwe.M(i), do5Var);
        this.M0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.M0.setOnClickListener(new View.OnClickListener(this) {
            public final g38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g38 g38Var = this.b;
                switch (b) {
                    case 0:
                        g38Var.t0();
                        return;
                    case 1:
                        g38Var.L0(2);
                        if (!(g38Var.n0 instanceof rse)) {
                            g38Var.V1 = true;
                            g38Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (g38Var.o0) {
                            g38Var.x0(null, true);
                            return;
                        } else {
                            g38Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.M0.setTextColor(-1);
        this.M0.setTextSize(1, 14.0f);
        this.M0.setGravity(1);
        this.M0.setTypeface(pm.o());
        this.M0.setAlpha(0.6f);
        this.M0.setSingleLine();
        this.A0.addView(this.M0, g2i.p(0, -2, 1.0f, 16));
        TextView textView4 = new TextView(context);
        this.N0 = textView4;
        textView4.setText(rf6.M0(2131746807, null).toUpperCase());
        bwe.R(this.N0, ave.d0(ave.u0(i, do5Var), 7, -1), null, bwe.M(i), do5Var);
        this.N0.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        this.N0.setTextColor(-1);
        this.N0.setTextSize(1, 14.0f);
        this.N0.setGravity(1);
        this.N0.setTypeface(pm.o());
        this.N0.setAlpha(0.6f);
        this.N0.setSingleLine();
        this.N0.setOnClickListener(new View.OnClickListener(this) {
            public final g38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g38 g38Var = this.b;
                switch (b) {
                    case 0:
                        g38Var.t0();
                        return;
                    case 1:
                        g38Var.L0(2);
                        if (!(g38Var.n0 instanceof rse)) {
                            g38Var.V1 = true;
                            g38Var.f0(true);
                            return;
                        }
                        return;
                    default:
                        if (g38Var.o0) {
                            g38Var.x0(null, true);
                            return;
                        } else {
                            g38Var.L0(0);
                            return;
                        }
                }
            }
        });
        this.A0.addView(this.N0, g2i.p(0, -2, 1.0f, 16));
    }

    @Override
    public final void A(p54 p54Var) {
        I0(false);
        G0(p54Var);
    }

    public final void B0() {
        int i;
        zlf zlfVar;
        float f;
        p54 p54Var;
        p54 p54Var2;
        tx3[] tx3VarArr;
        p54 p54Var3;
        ArrayList arrayList = this.w1;
        if (arrayList != null) {
            bbb bbbVar = this.v1;
            this.v1 = null;
            this.w1 = null;
            int size = arrayList.size();
            boolean z = false;
            md1 md1Var = null;
            int i2 = 0;
            while (true) {
                ?? r15 = this.v0;
                if (i2 < size) {
                    zlf zlfVar2 = (zlf) arrayList.get(i2);
                    byte b = zlfVar2.a;
                    if (b == 11) {
                        if (md1Var != null) {
                            md1Var.u(zlfVar2.V, zlfVar2.W, zlfVar2.j, zlfVar2.X);
                            i = i2;
                            i2 = i + 1;
                            z = false;
                        } else {
                            md1 Y = Y();
                            Y.setType(zlfVar2.b);
                            Y.setTypeface(zlfVar2.n);
                            Y.setBaseFontSize(zlfVar2.m);
                            A0(Y, zlfVar2.p);
                            kjb swatch = Y.getSwatch();
                            swatch.a = zlfVar2.l;
                            Y.setSwatch(swatch);
                            Y.u(zlfVar2.V, zlfVar2.W, zlfVar2.j, zlfVar2.X);
                            f = 1.0f;
                            i = i2;
                            md1Var = Y;
                            p54Var3 = Y;
                            zlfVar = zlfVar2;
                            p54Var = p54Var3;
                        }
                    } else if (b == 0) {
                        z28 e0 = e0(zlfVar2.C, zlfVar2.B);
                        if ((zlfVar2.b & 2) != 0) {
                            e0.r(z);
                        }
                        ViewGroup.LayoutParams layoutParams = e0.getLayoutParams();
                        layoutParams.width = zlfVar2.q;
                        layoutParams.height = zlfVar2.r;
                        f = 1.0f;
                        i = i2;
                        p54Var3 = e0;
                        zlfVar = zlfVar2;
                        p54Var = p54Var3;
                    } else {
                        if (b == 1) {
                            rse f0 = f0(z);
                            f0.setType(zlfVar2.b);
                            f0.setTypeface(zlfVar2.n);
                            f0.setBaseFontSize(zlfVar2.m);
                            SpannableString spannableString = new SpannableString(zlfVar2.j);
                            ArrayList arrayList2 = zlfVar2.k;
                            int size2 = arrayList2.size();
                            ArrayList arrayList3 = arrayList2;
                            for (int i3 = z; i3 < size2; i3++) {
                                ylf ylfVar = (ylf) arrayList3.get(i3);
                                ArrayList arrayList4 = arrayList3;
                                pn pnVar = new pn(ylfVar.document_id, 1.0f, f0.getFontMetricsInt());
                                int i4 = ylfVar.offset;
                                spannableString.setSpan(pnVar, i4, ylfVar.length + i4, 33);
                                i2 = i2;
                                arrayList3 = arrayList4;
                            }
                            i = i2;
                            CharSequence m = wx3.m(spannableString, f0.getFontMetricsInt(), false, null, 0);
                            if ((m instanceof Spanned) && (tx3VarArr = (tx3[]) ((Spanned) m).getSpans(0, m.length(), tx3.class)) != null) {
                                for (tx3 tx3Var : tx3VarArr) {
                                    tx3Var.b = 0.85f;
                                }
                            }
                            f0.setText(m);
                            A0(f0, zlfVar2.p);
                            kjb swatch2 = f0.getSwatch();
                            swatch2.a = zlfVar2.l;
                            f0.setSwatch(swatch2);
                            p54Var2 = f0;
                        } else {
                            i = i2;
                            if (b == 2) {
                                bf8 b0 = b0(zlfVar2.j, false);
                                b0.M0 = zlfVar2.u;
                                b0.G0 = false;
                                if ((zlfVar2.b & 2) != 0) {
                                    b0.r(false);
                                }
                                if ((zlfVar2.b & 16) != 0) {
                                    b0.t(false);
                                }
                                ViewGroup.LayoutParams layoutParams2 = b0.getLayoutParams();
                                layoutParams2.width = zlfVar2.q;
                                layoutParams2.height = zlfVar2.r;
                                p54Var2 = b0;
                            } else if (b == 6) {
                                ArrayList arrayList5 = bbbVar.v;
                                boolean z2 = bbbVar.K;
                                this.V1 = true;
                                f = 1.0f;
                                zlfVar = zlfVar2;
                                p54 y28Var = new y28(this, getContext(), V(), arrayList5, this.K1, z2, this.L1);
                                y28Var.setDelegate(this);
                                r15.addView(y28Var);
                                W();
                                if (zlfVar.q > 0 && zlfVar.r > 0) {
                                    ViewGroup.LayoutParams layoutParams3 = y28Var.getLayoutParams();
                                    layoutParams3.width = zlfVar.q;
                                    layoutParams3.height = zlfVar.r;
                                }
                                p54Var = y28Var;
                            } else {
                                zlfVar = zlfVar2;
                                f = 1.0f;
                                if (b == 3) {
                                    th6 a0 = a0(zlfVar.O, zlfVar.N);
                                    int i5 = zlfVar.l;
                                    if (i5 != 0) {
                                        a0.setColor(i5);
                                    }
                                    a0.setType(zlfVar.b);
                                    p54Var = a0;
                                } else {
                                    if (b == 8) {
                                        a6g a6gVar = zlfVar.P;
                                        if (a6gVar != null) {
                                            c6g g0 = g0(a6gVar);
                                            int i6 = zlfVar.l;
                                            if (i6 != 0) {
                                                g0.setColor(i6);
                                            }
                                            g0.setType(zlfVar.b);
                                            p54Var = g0;
                                        }
                                    } else if (b == 7) {
                                        da6 Z = Z(zlfVar.a0);
                                        s96 s96Var = Z.v0;
                                        int i7 = zlfVar.l;
                                        if (i7 != 0) {
                                            Z.setColor(i7);
                                        }
                                        boolean e = s96Var.e();
                                        int i8 = s96Var.h;
                                        int i9 = s96Var.f;
                                        if (e) {
                                            s96Var.setPreviewType(zlfVar.b);
                                        }
                                        byte b2 = zlfVar.b;
                                        if (b2 == -1) {
                                            Z.setType(3);
                                            s96Var.d();
                                            zlfVar.q = ((int) Math.ceil(s96Var.e0)) + i9 + i9;
                                            zlfVar.r = ((int) Math.ceil(s96Var.f0)) + i8 + i8;
                                            PointF position = Z.getPosition();
                                            position.y = (this.y1 * 0.3f) + position.y;
                                            Z.setPosition(position);
                                        } else {
                                            Z.setType(b2);
                                            p54Var = Z;
                                        }
                                    } else if (b == 4) {
                                        o89 c0 = c0(false);
                                        c0.s(p99.e(zlfVar.N.reaction), false);
                                        if (zlfVar.N.flipped) {
                                            c0.r(false);
                                        }
                                        p54Var = c0;
                                        if (zlfVar.N.dark) {
                                            c0.q(false);
                                            p54Var = c0;
                                        }
                                    } else if (b == 5 && bbbVar.o0 != null) {
                                        wt9 d0 = d0(bbbVar.p0, false);
                                        neb nebVar = ((sdb) this).k2;
                                        deb debVar = nebVar.b1;
                                        if (debVar != null) {
                                            debVar.x = d0;
                                            bof bofVar = debVar.y;
                                            if (bofVar != null) {
                                                bofVar.z0(d0.z0);
                                            }
                                        }
                                        eeb eebVar = nebVar.g1;
                                        if (eebVar != null) {
                                            eebVar.setHasRoundVideo(true);
                                        }
                                        p54Var = d0;
                                        if ((zlfVar.b & 2) != 0) {
                                            boolean z3 = !d0.w0;
                                            d0.w0 = z3;
                                            d0.x0.g(z3, true);
                                            d0.invalidate();
                                            p54Var = d0;
                                        }
                                    }
                                    i2 = i + 1;
                                    z = false;
                                }
                            }
                        }
                        zlfVar = zlfVar2;
                        f = 1.0f;
                        p54Var = p54Var2;
                    }
                    p54Var.setX((zlfVar.c * this.x1) - (((f - zlfVar.v) * zlfVar.q) / 2.0f));
                    p54Var.setY((zlfVar.d * this.y1) - (((f - zlfVar.v) * zlfVar.r) / 2.0f));
                    p54Var.setPosition(new PointF((zlfVar.q / 2.0f) + p54Var.getX(), (zlfVar.r / 2.0f) + p54Var.getY()));
                    p54Var.setScale(zlfVar.v);
                    p54Var.setRotation((float) (((-zlfVar.e) / 3.141592653589793d) * 180.0d));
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
            ata ataVar = this.i1;
            if (ataVar != null) {
                ataVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            ata ataVar2 = new ata(new dn4(f));
            this.i1 = ataVar2;
            bta btaVar = new bta();
            if (!z) {
                f2 = 0.0f;
            }
            btaVar.i = f2;
            btaVar.b(1250.0f);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            if (!this.u1.c() && this.d2 <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.x0.getTranslationY();
            final float alpha = this.f0.getAlpha();
            final ViewGroup barView = getBarView();
            this.i1.b(new qu3() {
                @Override
                public final void a(ata ataVar3, float f3, float f4) {
                    float f5;
                    int i;
                    g38 g38Var = g38.this;
                    p28 p28Var = g38Var.x0;
                    float f6 = f3 / 1000.0f;
                    g38Var.j1 = f6;
                    float f7 = 1.0f;
                    float f8 = ((1.0f - f6) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f8);
                    viewGroup.setScaleY(f8);
                    viewGroup.setTranslationY((Math.min(g38Var.j1, 0.25f) * pm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(g38Var.j1, 0.25f) / 0.25f));
                    r28 r28Var = g38Var.c1;
                    float f9 = g38Var.j1;
                    boolean z3 = z;
                    r28Var.K1(z3, f9);
                    k18 k18Var = g38Var.f0;
                    k18Var.setProgress(g38Var.j1);
                    g18 g18Var = g38Var.e0;
                    g18Var.setProgress(g38Var.j1);
                    g38Var.A0.setTranslationY(pm.M(32.0f) * g38Var.j1);
                    AnimatorSet animatorSet = g38Var.t1;
                    boolean[] zArr2 = zArr;
                    if (animatorSet != null && animatorSet.isRunning()) {
                        zArr2[0] = false;
                    }
                    if (zArr2[0]) {
                        float f10 = g38Var.j1;
                        if (z3) {
                            f5 = 1.0f;
                        } else {
                            f10 = 1.0f - f10;
                            f5 = 0.0f;
                        }
                        float f11 = alpha;
                        k18Var.setAlpha(pm.V1(f11, f5, f10));
                        if (!z3) {
                            f7 = 0.0f;
                        }
                        g18Var.setAlpha(pm.V1(f11, f7, f10));
                        float M = pm.M(39.0f) * f10;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        p28Var.setTranslationY(translationY - (M * i));
                    }
                    p28Var.invalidate();
                    if (viewGroup == g38Var.P0) {
                        g38Var.y0.invalidate();
                    }
                }
            });
            this.i1.a(new e28(this, z, (byte) 0));
            this.i1.h();
            if (z) {
                r28 r28Var = this.c1;
                r28Var.setVisibility(0);
                r28Var.setSelectedColorIndex(jc8.e(this.l1).d());
            }
        }
    }

    @Override
    public final void D() {
        J0(true);
    }

    public final void D0(int i) {
        boolean z;
        p18 p18Var = this.P0;
        s28 s28Var = this.u1;
        if (i == 1) {
            w34 w34Var = this.Z1;
            if (w34Var != null && w34Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            w34 w34Var2 = this.Z1;
            meb mebVar = this.s1;
            if (w34Var2 != null && w34Var2.g1 != zhf.w0) {
                mebVar.removeView(w34Var2);
                w34Var2 = null;
                this.Z1 = null;
            }
            if (w34Var2 == null) {
                w34 w34Var3 = new w34(null, true, false, false, getContext(), false, null, null, true, this.m1, false, false);
                this.Z1 = w34Var3;
                w34Var3.z2 = false;
                w34Var3.Y0 = true;
                w34Var3.setVisibility(8);
                if (pm.S1()) {
                    this.Z1.setForseMultiwindowLayout(true);
                }
                this.Z1.setDelegate(new a38(this));
                mebVar.addView(this.Z1);
            }
            this.Z1.setVisibility(0);
            this.a2 = true;
            w34 w34Var4 = this.Z1;
            if (this.f2 <= 0) {
                if (pm.S1()) {
                    this.f2 = pm.M(150.0f);
                } else {
                    this.f2 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
                }
            }
            int i2 = this.g2;
            if (i2 <= 0) {
                if (pm.S1()) {
                    i2 = pm.M(150.0f);
                    this.g2 = i2;
                } else {
                    i2 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                    this.g2 = i2;
                }
            }
            Point point = pm.q;
            if (point.x <= point.y) {
                i2 = this.f2;
            }
            int paddingUnderContainer = mebVar.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w34Var4.getLayoutParams();
            layoutParams.height = paddingUnderContainer;
            w34Var4.setLayoutParams(layoutParams);
            if (!pm.E && !pm.S1()) {
                p54 p54Var = this.n0;
                if (p54Var instanceof rse) {
                    pm.x1(((rse) p54Var).getEditText());
                }
            }
            this.d2 = paddingUnderContainer;
            s28Var.a();
            requestLayout();
            jz1 emojiButton = p18Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(hz1.d, true);
            }
            if (!z) {
                if (this.b2) {
                    this.e2 = true;
                } else {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d2, 0.0f);
                    ofFloat.addUpdateListener(new b28(this, (byte) 1));
                    ofFloat.addListener(new v28(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                }
            }
        } else {
            jz1 emojiButton2 = p18Var.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(hz1.e, true);
            }
            w34 w34Var5 = this.Z1;
            if (w34Var5 != null) {
                this.a2 = false;
                if (pm.D || pm.E) {
                    w34Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.d2 = 0;
                s28Var.a();
            }
            requestLayout();
        }
        M0();
    }

    public final void E0(da6 da6Var) {
        qbb qbbVar = new qbb(getContext(), this.m1, this.M1, new i75(this, da6Var, (byte) 21));
        if (da6Var != null) {
            r96 r96Var = da6Var.z0;
            qbbVar.W1 = true;
            zv3 zv3Var = qbbVar.T1;
            zv3 zv3Var2 = qbbVar.S1;
            if (r96Var != null) {
                qbbVar.a2 = r96Var.d;
                qbbVar.b2 = false;
                zv3Var2.setText(r96Var.c);
                zv3Var.setText(r96Var.b);
                qbbVar.g2 = !TextUtils.isEmpty(r96Var.b);
                qbbVar.h2 = r96Var.f;
                qbbVar.i2 = r96Var.e;
            } else {
                zv3Var2.setText("");
                zv3Var.setText("");
                qbbVar.h2 = true;
                qbbVar.i2 = false;
            }
            String M0 = rf6.M0(2131744055, null);
            k61 k61Var = qbbVar.V1;
            k61Var.i(M0, false, true);
            v84 v84Var = qbbVar.R1;
            if (v84Var != null) {
                v84Var.O(false);
            }
            k61Var.setEnabled(qbbVar.W0(zv3Var2.getText().toString()));
            qbbVar.W1 = false;
        }
        qbbVar.setOnDismissListener(new o28(this, (byte) 1));
        qbbVar.show();
        s0(true);
    }

    public final void F0(th6 th6Var, rjf rjfVar) {
        mfc mfcVar;
        lyb lybVar;
        s12 s12Var = new s12(getContext(), new x28(this, rjfVar), false, true, false, this.m1);
        s12Var.g3 = new fk7((byte) 24);
        p02 p02Var = s12Var.E2;
        if (th6Var != null && (mfcVar = th6Var.z0) != null && (lybVar = mfcVar.geo) != null) {
            s12Var.C4 = new double[]{lybVar.lat, lybVar._long};
            s12Var.S0 = true;
            p02Var.setVisibility(8);
        } else if (this.A1) {
            s12Var.A4 = this.C1;
            s12Var.B4 = this.B1;
            s12Var.S0 = true;
            p02Var.setVisibility(8);
        } else {
            s12Var.S0 = true;
            p02Var.setVisibility(8);
        }
        s12Var.setOnDismissListener(new o28(this, (byte) 0));
        s12Var.u0();
        s12Var.show();
    }

    public final void G0(p54 p54Var) {
        if (p54Var instanceof l77) {
            o8 o8Var = this.n1;
            if (o8Var != null && o8Var.isShowing()) {
                this.n1.d(true);
                return;
            }
            return;
        }
        int[] iArr = this.Y1;
        p54Var.getLocationInWindow(iArr);
        float scaleX = p54Var.getScaleX() * p54Var.getWidth();
        c38 c38Var = this.v0;
        float scaleX2 = c38Var.getScaleX() * scaleX;
        float scaleY = p54Var.getScaleY();
        float scaleY2 = c38Var.getScaleY() * scaleY * p54Var.getHeight();
        int i = (int) ((scaleX2 / 2.0f) + iArr[0]);
        iArr[0] = i;
        int i2 = (int) ((scaleY2 / 2.0f) + iArr[1]);
        iArr[1] = i2;
        H0(new i28(this, p54Var, (byte) 1), this, 51, i, i2 - pm.M(32.0f), true);
    }

    public final void H0(Runnable runnable, g38 g38Var, int i, int i2, int i3, boolean z) {
        o8 o8Var = this.n1;
        if (o8Var != null && o8Var.isShowing()) {
            this.n1.d(true);
            return;
        }
        if (this.o1 == null) {
            this.p1 = new Rect();
            f38 f38Var = new f38(this, getContext());
            this.o1 = f38Var;
            f38Var.setAnimationEnabled(true);
            this.o1.setOnTouchListener(new d7(this, (byte) 11));
            this.o1.setDispatchKeyEventListener(new k28(this));
            this.o1.setShownFromBottom(true);
        }
        f38 f38Var2 = this.o1;
        f38Var2.d0 = z;
        f38Var2.d();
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
            this.n1.setOnDismissListener(new a7(this, (byte) 6));
        }
        this.o1.measure(View.MeasureSpec.makeMeasureSpec(pm.M(10000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(10000.0f), Integer.MIN_VALUE));
        this.n1.setFocusable(true);
        int measuredWidth = i2 - (this.o1.getMeasuredWidth() / 2);
        int measuredHeight = i3 - this.o1.getMeasuredHeight();
        this.n1.showAtLocation(g38Var, i, measuredWidth, measuredHeight);
        o8.i(this.o1);
        Drawable mutate = getContext().getResources().getDrawable(2131232597).mutate();
        f38 f38Var3 = this.o1;
        if (z) {
            f38Var3.setBackgroundDrawable(new qn0(new rn0(this.K1, f38Var3, 5, false), measuredWidth, measuredHeight, mutate, pm.O(8.3f)));
            return;
        }
        f38Var3.setBackgroundDrawable(mutate);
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
                    ofFloat.addUpdateListener(new b28(this, (byte) 2));
                    ofFloat.addListener(new ij4(this, z, (byte) 16));
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(t43.g);
                    ofFloat.start();
                    return;
                }
                this.G1 = null;
                if (this.F1.getReactionsWindow() != null) {
                    this.F1.getReactionsWindow().e();
                }
                this.F1.animate().alpha(0.0f).setDuration(150L).setListener(new v28(this, (byte) 0)).start();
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
            ata ataVar = this.b1;
            if (ataVar != null) {
                ataVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            ata ataVar2 = new ata(new dn4(f));
            this.b1 = ataVar2;
            bta btaVar = new bta();
            if (!z) {
                f2 = 0.0f;
            }
            btaVar.i = f2;
            btaVar.b(1250.0f);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            if (z) {
                a28 a28Var = this.Q0;
                a28Var.setAlpha(0.0f);
                a28Var.setVisibility(0);
            }
            this.b1.b(new e30(this, (byte) 8));
            this.b1.a(new e28(this, z, (byte) 1));
            this.b1.h();
        }
    }

    public final PointF K0(p54 p54Var) {
        float f;
        float f2;
        float f3 = 200.0f;
        wr6 wr6Var = this.j0;
        if (wr6Var != null) {
            f3 = 200.0f / wr6Var.c;
        }
        float f4 = 0.2f;
        if (p54Var != null) {
            PointF position = p54Var.getPosition();
            float min = Math.min(p54Var.getHeight(), p54Var.getWidth()) * 0.2f;
            return new PointF(position.x + min, position.y + min);
        }
        float f5 = 100.0f;
        if (wr6Var != null) {
            f5 = 100.0f / wr6Var.c;
        }
        PointF V = V();
        int i = 0;
        while (i < 10) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                c38 c38Var = this.v0;
                if (i2 >= c38Var.getChildCount()) {
                    break;
                }
                View childAt = c38Var.getChildAt(i2);
                if ((childAt instanceof p54) && !(childAt instanceof l77)) {
                    PointF position2 = ((p54) childAt).getPosition();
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
            jc8 e = jc8.e(i3);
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
            int c = jc8.e(i3).c();
            kjb kjbVar = this.g1;
            kjbVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.P1 = z2;
            y0(kjbVar, null, false);
            this.P1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.F0 = duration;
            duration.setInterpolator(t43.f);
            this.F0.addUpdateListener(new vl(this, viewGroup, viewGroup2, (byte) 3));
            this.F0.addListener(new vq1(this, viewGroup, viewGroup2, i, (byte) 4));
            this.F0.start();
        }
    }

    public final void M0() {
        boolean z;
        s28 s28Var = this.u1;
        p18 p18Var = this.P0;
        if (p18Var != null) {
            if (s28Var.c()) {
                p18Var.a(2131231522);
            } else if (this.a2) {
                p18Var.a(2131231514);
            } else {
                p18Var.a(2131232057);
            }
        }
        if (!s28Var.c() && !this.a2) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        pm.T3(1.0f, this.U0, z2, false);
        pm.T3(1.0f, this.R0, z2, false);
        pm.T3(1.0f, this.W0, z, false);
        pm.T3(1.0f, this.V0, z, false);
    }

    public final void N0() {
        float f;
        p54 p54Var;
        ObjectAnimator objectAnimator = this.O1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = (View) this.s0.getParent();
        if (view == null) {
            return;
        }
        s28 s28Var = this.u1;
        if (((s28Var.c() && !s28Var.d) || this.d2 > 0) && (p54Var = this.n0) != null) {
            f = view.getScaleY() * (-(p54Var.getPosition().y - (view.getMeasuredHeight() * 0.3f)));
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, f);
        this.O1 = ofFloat;
        ofFloat.setDuration(350L);
        this.O1.setInterpolator(t43.h);
        this.O1.start();
    }

    public final void O0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g38.O0():void");
    }

    @Override
    public final void P(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > pm.M(50.0f) && this.b2 && !pm.E && !pm.S1()) {
            if (z) {
                this.g2 = i;
                gg7.f1().edit().putInt("kbd_height_land3", this.g2).commit();
            } else {
                this.f2 = i;
                gg7.f1().edit().putInt("kbd_height", this.f2).commit();
            }
        }
        boolean z4 = this.a2;
        s28 s28Var = this.u1;
        if (z4) {
            if (z) {
                i2 = this.g2;
            } else {
                i2 = this.f2;
            }
            int paddingUnderContainer = this.s1.getPaddingUnderContainer() + i2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = pm.q.x;
            if (i3 != i4 || layoutParams.height != paddingUnderContainer) {
                layoutParams.width = i4;
                layoutParams.height = paddingUnderContainer;
                this.Z1.setLayoutParams(layoutParams);
                this.d2 = layoutParams.height;
                s28Var.a();
                requestLayout();
            }
        }
        if (this.h2 == i && this.i2 == z) {
            return;
        }
        this.h2 = i;
        this.i2 = z;
        boolean z5 = this.b2;
        p54 p54Var = this.n0;
        if (p54Var instanceof rse) {
            if (((rse) p54Var).getEditText().isFocused() && s28Var.c()) {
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
            s28Var.a();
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
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new dr7(this, view, (byte) 18)).start();
    }

    public final PointF V() {
        c38 c38Var = this.v0;
        int measuredWidth = c38Var.getMeasuredWidth();
        int measuredHeight = c38Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        if (measuredHeight <= 0) {
            measuredHeight = this.y1;
        }
        return new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
    }

    public final void W() {
        pn[] pnVarArr;
        boolean z = this.C1;
        c38 c38Var = this.v0;
        boolean z2 = true;
        if (!z && !this.E1) {
            int i = 0;
            loop0: while (true) {
                if (i < c38Var.getChildCount()) {
                    View childAt = c38Var.getChildAt(i);
                    boolean z3 = childAt instanceof rse;
                    int i2 = this.l1;
                    if (z3) {
                        CharSequence text = ((rse) childAt).getText();
                        if (text instanceof Spanned) {
                            for (pn pnVar : (pn[]) ((Spanned) text).getSpans(0, text.length(), pn.class)) {
                                TLRPC.Document document = pnVar.document;
                                if (document == null) {
                                    document = en.e(i2, pnVar.getDocumentId());
                                }
                                if (document != null) {
                                    en.g(i2).e(document);
                                }
                                le4.I(i2);
                                if (bbb.u(document, le4.M(document, null, true, true).getAbsolutePath())) {
                                    break loop0;
                                }
                            }
                            continue;
                        } else {
                            continue;
                        }
                        i++;
                    } else if (childAt instanceof p6b) {
                        TLRPC.Document sticker = ((p6b) childAt).getSticker();
                        le4.I(i2);
                        if (bbb.u(sticker, le4.M(sticker, null, true, true).getAbsolutePath())) {
                            break;
                        }
                        i++;
                    } else if (childAt instanceof wt9) {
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
        for (int i3 = 0; i3 < c38Var.getChildCount(); i3++) {
            View childAt2 = c38Var.getChildAt(i3);
            if (childAt2 instanceof p54) {
                ((p54) childAt2).setIsVideo(z2);
            }
        }
    }

    public final TextView X(int i, String str) {
        TextView textView = new TextView(getContext());
        bwe.X(textView, ave.y8, this.m1);
        textView.setGravity(16);
        textView.setLines(1);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pm.o());
        textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        textView.setTextSize(1, 14.0f);
        textView.setTag(Integer.valueOf(i));
        textView.setText(str);
        return textView;
    }

    public final md1 Y() {
        xpa paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        md1 md1Var = new md1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new kjb(1.0f, this.g1.c, -1));
        float f = paintingSize.a / 9.0f;
        j28 j28Var = new j28(this, (byte) 2);
        md1Var.B0 = (int) (0.5f * f);
        md1Var.C0 = (int) (f * 2.0f);
        md1Var.D0 = j28Var;
        md1Var.E0 = true;
        md1Var.setStickyX(2);
        md1Var.setDelegate(this);
        md1Var.setMaxWidth(this.x1 - pm.M(32.0f));
        md1Var.setTypeface(jc8.e(this.l1).j);
        md1Var.setType(3);
        hd1 hd1Var = this.Q1;
        if (hd1Var != null) {
            hd1Var.b(md1Var);
        } else {
            final lh3 lh3Var = this.S1;
            Objects.requireNonNull(lh3Var);
            md1Var.setPositionProvider(new kv7(lh3Var, (byte) 6));
            md1Var.setOnEditing(new yjf() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            lh3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            lh3Var.s0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            md1Var.setOnSeek(new yjf() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            lh3Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            lh3Var.s0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.v0.addView(md1Var, g2i.c(-2.0f, -2));
        A0(md1Var, 1);
        W();
        wr6 wr6Var = this.j0;
        if (wr6Var != null) {
            md1Var.j(1.0f / wr6Var.c);
            md1Var.f(-(wr6Var.k + wr6Var.d));
        }
        return md1Var;
    }

    public final da6 Z(r96 r96Var) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        c38 c38Var = this.v0;
        if (c38Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = c38Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pm.M(58.0f);
        da6 da6Var = new da6(getContext(), K0, this.l1, r96Var, f / 360.0f, M);
        if (K0.x == c38Var.getMeasuredWidth() / 2.0f) {
            da6Var.setStickyX(2);
        }
        if (K0.y == c38Var.getMeasuredHeight() / 2.0f) {
            da6Var.setStickyY(2);
        }
        kjb kjbVar = this.g1;
        if (kjbVar != null && (i = kjbVar.a) != -47814) {
            da6Var.setColor(i);
        }
        da6Var.setDelegate(this);
        da6Var.setMaxWidth(M);
        c38Var.addView(da6Var, g2i.c(-2.0f, -2));
        W();
        wr6 wr6Var = this.j0;
        if (wr6Var != null) {
            da6Var.j(1.0f / wr6Var.c);
            da6Var.f(-(wr6Var.k + wr6Var.d));
        }
        return da6Var;
    }

    @Override
    public final void a() {
        C0(true);
    }

    public final th6 a0(mfc mfcVar, r9c r9cVar) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        c38 c38Var = this.v0;
        if (c38Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = c38Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pm.M(58.0f);
        th6 th6Var = new th6(getContext(), K0, this.l1, mfcVar, r9cVar, f / 240.0f, M);
        if (K0.x == c38Var.getMeasuredWidth() / 2.0f) {
            th6Var.setStickyX(2);
        }
        if (K0.y == c38Var.getMeasuredHeight() / 2.0f) {
            th6Var.setStickyY(2);
        }
        kjb kjbVar = this.g1;
        if (kjbVar != null && (i = kjbVar.a) != -47814) {
            th6Var.setColor(i);
        }
        th6Var.setDelegate(this);
        th6Var.setMaxWidth(M);
        c38Var.addView(th6Var, g2i.c(-2.0f, -2));
        W();
        wr6 wr6Var = this.j0;
        if (wr6Var != null) {
            th6Var.j(1.0f / wr6Var.c);
            th6Var.f(-(wr6Var.k + wr6Var.d));
        }
        return th6Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A8));
        hashSet.add(Integer.valueOf(ave.b5));
        hashSet.add(Integer.valueOf(ave.d5));
        hashSet.add(Integer.valueOf(ave.l5));
        hashSet.add(Integer.valueOf(ave.tf));
        hashSet.add(Integer.valueOf(ave.wf));
        hashSet.add(Integer.valueOf(ave.zf));
        hashSet.add(Integer.valueOf(ave.Df));
        hashSet.add(Integer.valueOf(ave.yf));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.vi));
        hashSet.add(Integer.valueOf(ave.oi));
        hashSet.add(Integer.valueOf(ave.ni));
        hashSet.add(Integer.valueOf(ave.pi));
        hashSet.add(Integer.valueOf(ave.qi));
        hashSet.add(Integer.valueOf(ave.vf));
        hashSet.add(Integer.valueOf(ave.uf));
        hashSet.add(Integer.valueOf(ave.U6));
    }

    @Override
    public final void b() {
        setTextType((this.p0 + 1) % 4);
    }

    public final bf8 b0(String str, boolean z) {
        float f;
        xpa xpaVar;
        this.V1 = true;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            qe4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        c38 c38Var = this.v0;
        if (i > 0) {
            float floor = (float) Math.floor(Math.max(this.x1, c38Var.getMeasuredWidth()) * 0.5d);
            xpaVar = new xpa(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(Math.max(this.y1, c38Var.getMeasuredHeight()) * 0.5d);
            xpaVar = new xpa(f * floor2, floor2);
        }
        xpa xpaVar2 = xpaVar;
        Pair P0 = pm.P0(str);
        if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
            float f2 = xpaVar2.a;
            xpaVar2.a = xpaVar2.b;
            xpaVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) P0.first).intValue();
        ((Integer) P0.second).getClass();
        bf8 bf8Var = new bf8(context, V, xpaVar2, str, intValue);
        bf8Var.setDelegate(this);
        c38Var.addView(bf8Var);
        W();
        return bf8Var;
    }

    @Override
    public final void c(int i) {
        p54 p54Var = this.n0;
        if (p54Var instanceof rse) {
            A0((rse) p54Var, i);
            jc8 e = jc8.e(this.l1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final o89 c0(boolean z) {
        String str;
        xpa xpaVar = new xpa(pm.M(106.0f), pm.M(106.0f));
        PointF V = V();
        c38 c38Var = this.v0;
        if (c38Var.getMeasuredHeight() > 0) {
            loop0: while (true) {
                for (int i = 0; i < c38Var.getChildCount(); i++) {
                    View childAt = c38Var.getChildAt(i);
                    if (n3i.a(V.x, V.y, (childAt.getMeasuredWidth() / 2.0f) + childAt.getX(), (childAt.getMeasuredHeight() / 2.0f) + childAt.getY()) < pm.M(6.0f)) {
                        break;
                    }
                }
                V.x = (c38Var.getMeasuredWidth() * 0.05f) + V.x;
                V.y = (c38Var.getMeasuredHeight() * 0.05f) + V.y;
                V.x = Utilities.i(V.x, c38Var.getMeasuredWidth(), 0.0f);
                V.y = Utilities.i(V.y, c38Var.getMeasuredHeight(), 0.0f);
            }
        }
        ?? p54Var = new p54(getContext(), V);
        p54Var.w0 = new vcb(p54Var);
        p54Var.x0 = new vcb(p54Var);
        p54Var.y0 = new l89(p54Var);
        p54Var.z0 = new l89(p54Var);
        un unVar = new un((View) p54Var);
        p54Var.B0 = unVar;
        un unVar2 = new un((View) p54Var);
        p54Var.C0 = unVar2;
        p54Var.E0 = 1.0f;
        p54Var.v0 = xpaVar;
        unVar2.f(true, 1.0f);
        unVar.f(true, 1.0f);
        ArrayList arrayList = cw6.e0(zhf.w0).h;
        l89 l89Var = p54Var.y0;
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (((blb) arrayList.get(i2)).title.equals("Red Heart")) {
                    str = ((blb) arrayList.get(i2)).reaction;
                    break;
                }
                i2++;
            } else {
                str = ((blb) arrayList.get(0)).reaction;
                break;
            }
        }
        p99 c = p99.c(str);
        p54Var.A0 = c;
        l89Var.e(c);
        p54Var.k();
        p54Var.setDelegate(this);
        c38Var.addView(p54Var);
        W();
        if (z) {
            u0(p54Var);
            w0(p54Var);
        }
        return p54Var;
    }

    public final wt9 d0(String str, boolean z) {
        float f;
        this.V1 = true;
        this.X1 = true;
        h0();
        c38 c38Var = this.v0;
        int measuredWidth = c38Var.getMeasuredWidth();
        c38Var.getMeasuredHeight();
        if (measuredWidth <= 0) {
            measuredWidth = this.x1;
        }
        float floor = (float) Math.floor(0.43f * f);
        xpa xpaVar = new xpa(floor, floor);
        wt9 wt9Var = new wt9(getContext(), new PointF((measuredWidth - (floor / 2.0f)) - pm.M(16.0f), (xpaVar.b / 2.0f) + pm.M(72.0f)), xpaVar, str);
        wt9Var.setDelegate(this);
        c38Var.addView(wt9Var);
        W();
        if (z) {
            u0(wt9Var);
            post(new l28(this, wt9Var, (byte) 0));
        }
        this.X1 = false;
        return wt9Var;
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
        wr6 wr6Var;
        int i = 0;
        if ((view == this.s0 || view == this.t0 || view == this.v0 || view == this.u0) && (wr6Var = this.j0) != null) {
            canvas.save();
            if (!this.r0) {
                i = pm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = wr6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * wr6Var.e)) / wr6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * wr6Var.f)) / wr6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + 0.0f;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - pm.M(48.0f))) - scaleY) / 2.0f) + pm.M(8.0f) + i + 0.0f;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final z28 e0(Object obj, TLRPC.Document document) {
        float f;
        for (int i = 0; i < document.attributes.size() && !(document.attributes.get(i) instanceof pvb); i++) {
        }
        float f2 = 0.75f;
        wr6 wr6Var = this.j0;
        if (wr6Var != null) {
            f = -(wr6Var.k + wr6Var.d);
            f2 = 0.75f / wr6Var.c;
        } else {
            f = 0.0f;
        }
        i26 i26Var = new i26(V(), f2, f);
        Context context = getContext();
        float floor = (float) Math.floor(getPaintingSize().a * 0.5d);
        ?? p6bVar = new p6b(context, i26Var.a, i26Var.c, i26Var.b, new xpa(floor, floor), document, obj);
        boolean P4 = z77.P4(document);
        ImageReceiver imageReceiver = p6bVar.C0;
        if (P4) {
            imageReceiver.r1 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        }
        imageReceiver.k0(12);
        p6bVar.setDelegate(this);
        this.v0.addView(p6bVar);
        W();
        return p6bVar;
    }

    public final rse f0(boolean z) {
        xpa paintingSize = getPaintingSize();
        PointF K0 = K0(null);
        rse rseVar = new rse(getContext(), K0, (int) (paintingSize.a / 9.0f), "", this.g1, this.p0);
        float f = paintingSize.a / 9.0f;
        j28 j28Var = new j28(this, (byte) 0);
        rseVar.B0 = (int) (0.5f * f);
        rseVar.C0 = (int) (f * 2.0f);
        rseVar.D0 = j28Var;
        float f2 = K0.x;
        c38 c38Var = this.v0;
        if (f2 == c38Var.getMeasuredWidth() / 2.0f) {
            rseVar.setStickyX(2);
        }
        if (K0.y == c38Var.getMeasuredHeight() / 2.0f) {
            rseVar.setStickyY(2);
        }
        rseVar.setDelegate(this);
        rseVar.setMaxWidth(this.x1 - pm.M(32.0f));
        int i = this.l1;
        rseVar.setTypeface(jc8.e(i).j);
        rseVar.setType(jc8.e(i).h);
        c38Var.addView(rseVar, g2i.c(-2.0f, -2));
        W();
        wr6 wr6Var = this.j0;
        if (wr6Var != null) {
            rseVar.j(1.0f / wr6Var.c);
            rseVar.f(-(wr6Var.k + wr6Var.d));
        }
        if (z) {
            u0(rseVar);
            rseVar.q();
            x0(rseVar, false);
            rseVar.getFocusedView().requestFocus();
            pm.J3(rseVar.getFocusedView());
            this.o0 = true;
            int i2 = jc8.e(i).g;
            p18 p18Var = this.P0;
            p18Var.d(i2, true);
            p18Var.setOutlineType(jc8.e(i).h);
        }
        return rseVar;
    }

    public final c6g g0(a6g a6gVar) {
        int measuredWidth;
        int i;
        this.V1 = true;
        getPaintingSize();
        PointF K0 = K0(null);
        c38 c38Var = this.v0;
        if (c38Var.getMeasuredWidth() <= 0) {
            measuredWidth = this.x1;
        } else {
            measuredWidth = c38Var.getMeasuredWidth();
        }
        float f = measuredWidth;
        int M = ((int) f) - pm.M(58.0f);
        c6g c6gVar = new c6g(getContext(), K0, this.l1, a6gVar, f / 240.0f, M);
        if (K0.x == c38Var.getMeasuredWidth() / 2.0f) {
            c6gVar.setStickyX(2);
        }
        if (K0.y == c38Var.getMeasuredHeight() / 2.0f) {
            c6gVar.setStickyY(2);
        }
        kjb kjbVar = this.g1;
        if (kjbVar != null && (i = kjbVar.a) != -47814) {
            c6gVar.setColor(i);
        }
        c6gVar.setDelegate(this);
        c6gVar.setMaxWidth(M);
        c38Var.addView(c6gVar, g2i.c(-2.0f, -2));
        W();
        wr6 wr6Var = this.j0;
        if (wr6Var != null) {
            c6gVar.j(1.0f / wr6Var.c);
            c6gVar.f(-(wr6Var.k + wr6Var.d));
        }
        return c6gVar;
    }

    public int getAdditionalBottom() {
        return pm.M(24.0f);
    }

    public int getAdditionalTop() {
        return pm.M(48.0f);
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
        wr6 wr6Var = this.j0;
        if (wr6Var != null) {
            return wr6Var.d + wr6Var.k;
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

    public List<c1c> getMasks() {
        pn[] pnVarArr;
        c38 c38Var = this.v0;
        int childCount = c38Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = c38Var.getChildAt(i);
            if (childAt instanceof p6b) {
                TLRPC.Document sticker = ((p6b) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                d1c d1cVar = new d1c((byte) 0);
                d1cVar.id = sticker.id;
                d1cVar.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                d1cVar.file_reference = bArr;
                if (bArr == null) {
                    d1cVar.file_reference = new byte[0];
                }
                arrayList.add(d1cVar);
            } else if (childAt instanceof rse) {
                CharSequence text = ((rse) childAt).getText();
                if ((text instanceof Spanned) && (pnVarArr = (pn[]) ((Spanned) text).getSpans(0, text.length(), pn.class)) != null) {
                    for (pn pnVar : pnVarArr) {
                        if (pnVar != null) {
                            TLRPC.Document document = pnVar.document;
                            if (document == null) {
                                document = en.e(this.l1, pnVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                d1c d1cVar2 = new d1c((byte) 0);
                                d1cVar2.id = document.id;
                                d1cVar2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                d1cVar2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    d1cVar2.file_reference = new byte[0];
                                }
                                arrayList.add(d1cVar2);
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

    public cf9 getRenderView() {
        return this.s0;
    }

    public p54 getSelectedEntity() {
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
            c38 c38Var = this.v0;
            if (i < c38Var.getChildCount()) {
                View childAt = c38Var.getChildAt(i);
                if (childAt instanceof wt9) {
                    if (this.n0 == childAt) {
                        x0(null, true);
                    }
                    childAt.animate().scaleX(0.0f).scaleY(0.0f).setDuration(280L).setInterpolator(t43.h).withEndAction(new l28(this, (wt9) childAt, (byte) 1)).start();
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean i(p54 p54Var) {
        return x0(p54Var, true);
    }

    public abstract void i0();

    public final l77 j0() {
        int i = 0;
        while (true) {
            c38 c38Var = this.v0;
            if (i < c38Var.getChildCount()) {
                View childAt = c38Var.getChildAt(i);
                if (childAt instanceof l77) {
                    return (l77) childAt;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final android.graphics.Bitmap k0(java.util.ArrayList r38, boolean r39, boolean r40, boolean r41, boolean r42, defpackage.bbb r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g38.k0(java.util.ArrayList, boolean, boolean, boolean, boolean, bbb):android.graphics.Bitmap");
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
            w34 w34Var = this.Z1;
            if (w34Var != null && w34Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Z1.getMeasuredHeight());
                ofFloat.addUpdateListener(new b28(this, (byte) 0));
                this.c2 = true;
                ofFloat.addListener(new v28(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            n0();
        }
    }

    public final void n0() {
        w34 w34Var;
        if (!this.a2 && (w34Var = this.Z1) != null && w34Var.getVisibility() != 8) {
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
        return !(this.n0 instanceof l77);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        hd1 hd1Var = this.Q1;
        if (hd1Var != null) {
            hd1Var.f(null);
            id1 id1Var = hd1Var.c;
            if (id1Var != null) {
                id1Var.b();
                hd1Var.c = null;
            }
            hd1Var.a.o(false);
        }
        this.S1.o(false);
        c99 c99Var = this.F1;
        if (c99Var != null) {
            pm.F2(c99Var);
            this.F1 = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cd1 cd1Var;
        this.k0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = pm.q.y;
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
        p54 p54Var = this.n0;
        if (p54Var != null) {
            p54Var.m();
        }
        measureChild(this.x0, i, i2);
        measureChild(this.H0, i, i2);
        measureChild(this.z0, i, i2);
        hd1 hd1Var = this.Q1;
        if (hd1Var != null && (cd1Var = hd1Var.e) != null) {
            cd1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.y0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(this.d2 - this.s1.getPaddingUnderContainer(), J()), 1073741824));
        q28 q28Var = this.w0;
        q28Var.setPadding(q28Var.getPaddingLeft(), pm.M(12.0f), q28Var.getPaddingRight(), q28Var.getPaddingBottom());
        measureChild(q28Var, i, i2);
        this.k0 = false;
        if (pm.M(20.0f) >= 0 && !this.a2 && !this.c2) {
            this.k0 = true;
            n0();
            this.k0 = false;
        }
        if (pm.M(20.0f) >= 0) {
            return;
        }
        n0();
    }

    @Override
    public final boolean p() {
        return !this.o0;
    }

    public final void p0(jc8 jc8Var, Integer num) {
        jc8Var.h(num.intValue(), true);
        jc8Var.g();
        setNewColor(num.intValue());
        this.c1.setSelectedColorIndex(jc8Var.d());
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
    public final void s(c21 c21Var) {
        boolean z = c21Var instanceof w11;
        j38 j38Var = this.H0;
        if (!z && !(c21Var instanceof y11)) {
            j38Var.b(0.05f, 1.0f);
        } else {
            j38Var.b(0.4f, 1.75f);
        }
        j38Var.setDrawCenter(!(c21Var instanceof b21));
        b38 b38Var = this.s0;
        if (b38Var.getCurrentBrush() instanceof b21) {
            this.G0 = true;
        }
        b38Var.setBrush(c21Var);
        kjb kjbVar = this.g1;
        int i = kjbVar.a;
        kjbVar.a = jc8.e(this.l1).c();
        kjbVar.c = this.I0.get();
        y0(kjbVar, Integer.valueOf(i), false);
        this.t0.invalidate();
    }

    public abstract void s0(boolean z);

    public void setBlurManager(nn0 nn0Var) {
        this.K1 = nn0Var;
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
            c38 c38Var = this.v0;
            if (i < c38Var.getChildCount()) {
                View childAt = c38Var.getChildAt(i);
                if (childAt instanceof p6b) {
                    ImageReceiver imageReceiver = ((p6b) childAt).C0;
                    a79 x = imageReceiver.x();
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
            p54 p54Var = this.n0;
            if (p54Var instanceof rse) {
                this.u1.e = true;
                pm.J3(((rse) p54Var).getEditText());
            }
        }
        D0(!this.a2 ? 1 : 0);
    }

    public final void t0() {
        int i = this.C0;
        L0(1);
        postDelayed(new uj6(this, (byte) 15), 350L);
        w28 w28Var = new w28(this, getContext(), this.m1, i);
        this.U1 = w28Var;
        meb mebVar = this.s1;
        Objects.requireNonNull(mebVar);
        w28Var.v1 = new tw4(mebVar, (byte) 28);
        boolean[] zArr = {true};
        w28Var.setOnDismissListener(new s16(this, zArr, i, (byte) 1));
        w28Var.x1 = new k28(this);
        w28Var.E0(new q(this, zArr, w28Var, (byte) 2));
        w28Var.show();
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

    public final void u0(p54 p54Var) {
        this.h0.b(p54Var.getUUID(), new i28(this, p54Var, (byte) 0));
    }

    @Override
    public final void updateColors() {
        this.k1.setColor(-15132391);
    }

    @Override
    public final int[] v(p54 p54Var) {
        int[] iArr = this.Y1;
        iArr[0] = (int) p54Var.getPosition().x;
        iArr[1] = (int) p54Var.getPosition().y;
        return iArr;
    }

    public final void v0(p54 p54Var) {
        p54 p54Var2 = this.n0;
        if (p54Var == p54Var2 && p54Var2 != null) {
            p54Var2.l(p54Var2.r0, false);
            x0(null, true);
            if (p54Var instanceof rse) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && this.D0 != 0) {
                    valueAnimator.cancel();
                }
                L0(0);
            }
        }
        this.v0.removeView(p54Var);
        W();
        if (p54Var != null) {
            UUID uuid = p54Var.getUUID();
            zff zffVar = this.h0;
            zffVar.b.remove(uuid);
            zffVar.c.remove(uuid);
            pm.h3(new u8f(zffVar, (byte) 11));
        }
        j38 j38Var = this.H0;
        fx6 fx6Var = this.I0;
        j38Var.setValueOverride(fx6Var);
        j38Var.setShowPreview(true);
        float f = fx6Var.get();
        kjb kjbVar = this.g1;
        kjbVar.c = f;
        y0(kjbVar, null, false);
        if (!this.X1 && (p54Var instanceof wt9)) {
            neb nebVar = ((sdb) this).k2;
            deb debVar = nebVar.b1;
            if (debVar != null) {
                debVar.s(null, null, true);
            }
            sdb sdbVar = nebVar.z1;
            if (sdbVar != null) {
                sdbVar.h0();
            }
            eeb eebVar = nebVar.g1;
            if (eebVar != null) {
                eebVar.setHasRoundVideo(false);
            }
            bbb bbbVar = nebVar.O1;
            if (bbbVar != null) {
                File file = bbbVar.o0;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                    bbbVar = nebVar.O1;
                    bbbVar.o0 = null;
                }
                if (bbbVar.p0 != null) {
                    try {
                        new File(nebVar.O1.p0).delete();
                    } catch (Exception unused2) {
                    }
                    nebVar.O1.p0 = null;
                }
            }
        }
    }

    @Override
    public final jc8 w() {
        return jc8.e(this.l1);
    }

    public final void w0(p54 p54Var) {
        x0(p54Var, true);
    }

    public final boolean x0(p54 p54Var, boolean z) {
        boolean z2;
        oze ozeVar;
        oze ozeVar2;
        c99 c99Var;
        int i;
        int i2;
        boolean z3 = p54Var instanceof rse;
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
            rse rseVar = (rse) p54Var;
            int gravity = rseVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            p18 p18Var = this.P0;
            p18Var.setAlignment(i);
            y18 typeface = rseVar.getTypeface();
            if (typeface != null) {
                p18Var.setTypeface(typeface.a);
            }
            p18Var.e(rseVar.getType(), true);
            this.y0.invalidate();
        }
        p54 p54Var2 = this.n0;
        if (p54Var2 != null) {
            if (p54Var2 == p54Var) {
                if (!p54Var.i0) {
                    if (p54Var instanceof th6) {
                        th6 th6Var = (th6) p54Var;
                        th6Var.setType((th6Var.getType() + 1) % th6Var.getTypesCount());
                        return true;
                    } else if (p54Var instanceof c6g) {
                        c6g c6gVar = (c6g) p54Var;
                        c6gVar.setType((c6gVar.getType() + 1) % c6gVar.getTypesCount());
                        return true;
                    } else if (p54Var instanceof da6) {
                        da6 da6Var = (da6) p54Var;
                        s96 s96Var = da6Var.v0;
                        if (s96Var.e()) {
                            if (s96Var.getPreviewType() == 0) {
                                i3 = 1;
                            }
                            s96Var.setPreviewType(i3);
                            return true;
                        }
                        da6Var.setType(da6Var.getNextType());
                        return true;
                    } else if (!this.o0) {
                        if (p54Var instanceof rse) {
                            this.q0 = true;
                            i0();
                            return true;
                        } else if (p54Var instanceof o89) {
                            o89 o89Var = (o89) p54Var;
                            if (this.I1 && this.G1 == p54Var) {
                                o89Var.q(true);
                                return true;
                            }
                            o89 o89Var2 = this.G1;
                            if (o89Var2 != null && o89Var2 != o89Var && (c99Var = this.F1) != null) {
                                c99Var.animate().alpha(0.0f).setListener(new t28(c99Var, (byte) 0));
                                this.F1 = null;
                                this.I1 = false;
                                this.H1 = 0.0f;
                            }
                            if (this.F1 == null) {
                                c99 c99Var2 = new c99(2, this.l1, new vv0(new j63(), (byte) 2), getContext(), LaunchActivity.R());
                                this.F1 = c99Var2;
                                rn0 rn0Var = new rn0(this.K1, c99Var2, 0, false);
                                this.F1.setPadding(0, pm.M(22.0f), 0, pm.M(22.0f));
                                this.s1.addView(this.F1, g2i.d(-2, 96.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                                Paint paint = new Paint(1);
                                paint.setColor(en2.p(-16777216, 120));
                                this.F1.setDelegate(new u28(this, rn0Var, paint));
                                this.F1.m(null, null, true);
                            }
                            this.F1.setFragment(LaunchActivity.R());
                            this.G1 = o89Var;
                            I0(true);
                            return true;
                        } else {
                            G0(p54Var2);
                            return true;
                        }
                    } else if (p54Var2 instanceof rse) {
                        pm.J3(((rse) p54Var2).getFocusedView());
                        m0(false);
                    }
                }
                return true;
            }
            p54Var2.l(p54Var2.r0, false);
            p54 p54Var3 = this.n0;
            if (p54Var3 instanceof rse) {
                ((rse) p54Var3).r();
                if (!z3) {
                    this.o0 = false;
                    pm.x1(((rse) this.n0).getFocusedView());
                    m0(false);
                }
            } else if ((p54Var3 instanceof wt9) && (ozeVar2 = ((sdb) this).k2.d1) != null) {
                ozeVar2.r(false);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        p54 p54Var4 = this.n0;
        this.n0 = p54Var;
        if ((p54Var4 instanceof rse) && TextUtils.isEmpty(((rse) p54Var4).getText()) && !(p54Var4 instanceof md1)) {
            v0(p54Var4);
        }
        p54 p54Var5 = this.n0;
        if (p54Var4 != p54Var5 && (p54Var5 instanceof wt9) && (ozeVar = ((sdb) this).k2.d1) != null) {
            ozeVar.r(true);
        }
        p54 p54Var6 = this.n0;
        fx6 fx6Var = this.I0;
        kjb kjbVar = this.g1;
        j38 j38Var = this.H0;
        if (p54Var6 != null) {
            q28 q28Var = this.u0;
            p54Var6.r0 = q28Var;
            p54Var6.l(q28Var, true);
            p54 p54Var7 = this.n0;
            if (p54Var7 instanceof rse) {
                rse rseVar2 = (rse) p54Var7;
                rseVar2.getSwatch().c = kjbVar.c;
                rseVar2.E0 = false;
                z0(rseVar2.getSwatch());
                setTextWeightRange(rseVar2);
                j38Var.setValueOverride(new x16(rseVar2, (int) (this.l0.a / 9.0f), (byte) 1));
                j38Var.setShowPreview(false);
            } else {
                j38Var.setValueOverride(fx6Var);
                j38Var.setShowPreview(true);
                kjbVar.c = fx6Var.get();
                y0(kjbVar, null, false);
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
            j38Var.setValueOverride(fx6Var);
            j38Var.setShowPreview(true);
            kjbVar.c = fx6Var.get();
            y0(kjbVar, null, false);
            z4 = z2;
        }
        O0();
        return z4;
    }

    public final void y0(kjb kjbVar, Integer num, boolean z) {
        kjb kjbVar2 = this.g1;
        if (kjbVar2 != kjbVar) {
            kjbVar2.a = kjbVar.a;
            kjbVar2.b = kjbVar.b;
            kjbVar2.c = kjbVar.c;
            int i = this.l1;
            jc8.e(i).h(kjbVar.a, true);
            jc8.e(i).j(kjbVar.c);
        }
        int i2 = kjbVar.a;
        b38 b38Var = this.s0;
        b38Var.setColor(i2);
        b38Var.setBrushSize(kjbVar.c);
        int i3 = kjbVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new m44(this, num, i3, (byte) 3));
            duration.start();
        } else {
            p28 p28Var = this.x0;
            if (p28Var != null) {
                p28Var.invalidate();
            }
        }
        p54 p54Var = this.n0;
        if (p54Var instanceof rse) {
            if (!this.P1) {
                ((rse) p54Var).setSwatch(new kjb(kjbVar.b, kjbVar.c, kjbVar.a));
            }
        } else if (z) {
            if (p54Var instanceof th6) {
                ((th6) p54Var).setColor(kjbVar.a);
                ((th6) this.n0).setType(3);
            } else if (p54Var instanceof c6g) {
                ((c6g) p54Var).setColor(kjbVar.a);
                ((c6g) this.n0).setType(3);
            } else if (p54Var instanceof da6) {
                ((da6) p54Var).setColor(kjbVar.a);
                ((da6) this.n0).setType(0);
            }
        }
    }

    @Override
    public final void z() {
        H0(new j28(this, (byte) 4), this, 53, 0, getHeight(), false);
    }

    public final void z0(kjb kjbVar) {
        y0(kjbVar, null, false);
    }

    public View getView() {
        return this;
    }

    public void setOffsetTranslationX(float f) {
    }
}
