package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class q5a extends FrameLayout implements ss7, tue {
    public static String[] f2;
    public final SparseIntArray A0;
    public boolean A1;
    public final SparseIntArray B0;
    public boolean B1;
    public final SparseIntArray C0;
    public boolean C1;
    public final SparseIntArray D0;
    public boolean D1;
    public final ArrayList E0;
    public String E1;
    public final ArrayList F0;
    public ArrayList F1;
    public boolean G0;
    public ArrayList G1;
    public int H;
    public final ArrayList H0;
    public ArrayList H1;
    public int I;
    public final ArrayList I0;
    public ArrayList I1;
    public int J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public u4a K;
    public final ArrayList K0;
    public boolean K1;
    public o5a L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public s3a N1;
    public final HashSet O;
    public final ArrayList O0;
    public d27 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public z4a S;
    public boolean S0;
    public int S1;
    public boolean T;
    public Integer T0;
    public int T1;
    public boolean U;
    public boolean U0;
    public long U1;
    public boolean V;
    public List V0;
    public y2b V1;
    public final ArrayList W;
    public z4a W0;
    public final s3a W1;
    public boolean X0;
    public final s3a X1;
    public float Y0;
    public g5a Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public en a1;
    public ValueAnimator a2;
    public int b;
    public q4a b0;
    public f4a b1;
    public final ep b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final wue d1;
    public Integer d2;
    public int e;
    public final k4a e0;
    public float e1;
    public int f;
    public final i91 f0;
    public float f1;
    public final x04[] g0;
    public final e g1;
    public int h;
    public x04 h0;
    public final byte h1;
    public final i4a i0;
    public final o4a i1;
    public final h4a j0;
    public int j1;
    public final yi8 k0;
    public boolean k1;
    public final n4a l0;
    public boolean l1;
    public final d4a m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final c4a o0;
    public PorterDuffColorFilter o1;
    public final wf0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final b72 r0;
    public int r1;
    public int s;
    public final View s0;
    public cn s1;
    public final p4a t0;
    public Rect t1;
    public final a5a u0;
    public View u1;
    public final e4a v0;
    public float v1;
    public int w;
    public final vz6 w0;
    public z4a w1;
    public int x;
    public final View x0;
    public Rect x1;
    public int y;
    public int y0;
    public final OvershootInterpolator y1;
    public final ArrayList z0;
    public ValueAnimator z1;
    public static final List e2 = Arrays.asList("😖", "😫", "🫠", "😨", "❓");
    public static final boolean[] g2 = new boolean[4];
    public static final HashMap h2 = new HashMap();

    public q5a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wue wueVar, int i2, int i3) {
        super(context);
        int i4;
        int i5;
        float f;
        Integer num2;
        boolean z3;
        Integer num3;
        boolean z4;
        Integer num4;
        boolean z5;
        float f3;
        int i6 = i;
        int i7 = i3;
        this.N = new HashSet();
        this.O = new HashSet();
        Paint paint = new Paint(1);
        this.P = paint;
        Paint paint2 = new Paint(1);
        this.Q = paint2;
        this.W = new ArrayList();
        this.c0 = zhf.w0;
        this.g0 = new x04[2];
        this.z0 = new ArrayList();
        this.A0 = new SparseIntArray();
        this.B0 = new SparseIntArray();
        this.C0 = new SparseIntArray();
        this.D0 = new SparseIntArray();
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.G0 = false;
        this.H0 = new ArrayList();
        this.I0 = new ArrayList();
        this.J0 = new ArrayList();
        this.K0 = new ArrayList();
        this.L0 = new ArrayList();
        this.M0 = new ArrayList();
        this.N0 = new ArrayList();
        this.O0 = new ArrayList();
        this.P0 = new ArrayList();
        this.Q0 = new ArrayList();
        this.R0 = false;
        this.S0 = false;
        this.U0 = true;
        this.Z0 = new ImageReceiver(null);
        this.l1 = true;
        this.q1 = 1.0f;
        this.v1 = 1.0f;
        this.y1 = new OvershootInterpolator(2.0f);
        this.A1 = false;
        this.B1 = false;
        this.C1 = false;
        this.D1 = false;
        this.K1 = false;
        this.L1 = false;
        this.P1 = false;
        this.Q1 = false;
        this.S1 = -1;
        this.T1 = -1;
        this.U1 = -1L;
        this.W1 = new s3a(this, (byte) 3);
        this.X1 = new s3a(this, (byte) 4);
        this.b2 = new ep((int[]) null);
        this.c2 = new Paint();
        this.d1 = wueVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = gg7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == ave.u0(ave.p6, wueVar);
        paint.setColor(ave.u0(ave.c6, wueVar));
        paint2.setColor(en2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(o3i.b(num.intValue(), pm.M(26.0f), pm.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > pm.M(170.0f);
        setFocusableInTouchMode(true);
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            setOnTouchListener(new d7(this, (byte) 14));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(2131232756).mutate();
            bwe.x(this, mutate, ave.A8, wueVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, g2i.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / pm.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        i91 i91Var = new i91(this, context, wueVar, (byte) 17);
        this.f0 = i91Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        k4a k4aVar = new k4a(this, context, z7, z7, wueVar, num5);
        Integer num6 = num5;
        wue wueVar2 = wueVar;
        this.e0 = k4aVar;
        if (!z7) {
            k4aVar.setOutlineProvider(new l4a(this, num6));
            k4aVar.setClipToOutline(true);
            if (z7) {
                k4aVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            k4aVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        }
        k4aVar.addView(i91Var, g2i.c(-1.0f, -1));
        addView(k4aVar, g2i.d(-1, -1.0f, 119, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            b72 b72Var = new b72(context, (byte) 25);
            this.r0 = b72Var;
            Drawable drawable = getResources().getDrawable(2131232757);
            bwe.x(this, drawable, ave.A8, wueVar2, PorterDuff.Mode.MULTIPLY);
            b72Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / pm.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(b72Var, g2i.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
        } else {
            i4 = 3;
            i5 = 14;
        }
        boolean z8 = (eVar == null || i6 == i4 || i6 == 6 || i6 == 5 || i6 == 7 || i6 == 4 || i6 == 9 || i6 == 10 || !z2) ? false : true;
        int i9 = 0;
        while (true) {
            if (i9 >= 2) {
                break;
            }
            Integer num7 = num6;
            if (i6 != 4) {
                num3 = num7;
                z4 = true;
            } else {
                num3 = num7;
                z4 = false;
            }
            if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) {
                num4 = num3;
                z5 = true;
            } else {
                num4 = num3;
                z5 = false;
            }
            Integer num8 = num4;
            int i10 = i9;
            wue wueVar3 = wueVar2;
            int i11 = i6;
            m4a m4aVar = new m4a(this, context, wueVar3, z4, z5, i11, z8 ? new s2a(this, eVar, (byte) 1) : null, i7, i);
            u04 u04Var = m4aVar.y;
            if (u04Var != null) {
                u04Var.setOnLongClickListener(new lu(this, (byte) 16));
            }
            m4aVar.a0 = false;
            if (i11 == 4) {
                m4aVar.setAnimatedEmojiCacheType(13);
            } else {
                m4aVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            m4aVar.R = num8 == null;
            m4aVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(m4aVar, g2i.c(36.0f, -1));
            }
            this.g0[i10] = m4aVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            wueVar2 = wueVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        wue wueVar4 = wueVar2;
        int i12 = i6;
        int i13 = i5;
        x04[] x04VarArr = this.g0;
        this.h0 = x04VarArr[0];
        x04VarArr[1].setVisibility(8);
        i4a i4aVar = new i4a(context, num9, (byte) 1);
        this.i0 = i4aVar;
        bwe.h(ave.X6, wueVar4, i4aVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(i4aVar, g2i.d(-1, 1.0f / pm.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        pm.Y3(i4aVar, true, f, true, false);
        n4a n4aVar = new n4a(this, context, i12);
        this.l0 = n4aVar;
        ?? ad3Var = new ad3();
        this.i1 = ad3Var;
        ad3Var.c = (short) 220;
        ad3Var.e = (short) 260;
        ad3Var.f = (short) 160;
        ad3Var.g = (short) 160;
        ad3Var.m = false;
        t43 t43Var = t43.h;
        ad3Var.i = t43Var;
        ad3Var.C = false;
        n4aVar.setItemAnimator(ad3Var);
        float f5 = f;
        n4aVar.setPadding(pm.M(5.0f), pm.M(2.0f), pm.M(5.0f), pm.M(38.0f));
        p4a p4aVar = new p4a(this);
        this.t0 = p4aVar;
        n4aVar.setAdapter(p4aVar);
        e4a e4aVar = new e4a(this, (byte) 1);
        this.v0 = e4aVar;
        n4aVar.setLayoutManager(e4aVar);
        e4aVar.O = new b4a(this, (byte) 0);
        yi8 yi8Var = new yi8(context, (byte) 10);
        this.k0 = yi8Var;
        c4a c4aVar = new c4a(this, context);
        this.o0 = c4aVar;
        c4aVar.addView(n4aVar, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        yi8Var.addView(c4aVar, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        d4a d4aVar = new d4a(this, context);
        this.m0 = d4aVar;
        if (d4aVar.getItemAnimator() != null) {
            num2 = num9;
            d4aVar.getItemAnimator().n(180L);
            d4aVar.getItemAnimator().i = t43Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(rf6.M0(2131747748, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(rf6.M0(2131747749, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(rf6.M0(2131747710, null));
        } else if (i12 == i13) {
            textView.setText(rf6.M0(2131747750, null));
        } else {
            textView.setText(rf6.M0(2131747739, null));
        }
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.xf, wueVar4);
        wf0 wf0Var = new wf0(context);
        this.p0 = wf0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(wf0Var, g2i.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        yi8Var.addView(frameLayout, g2i.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        d4aVar.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        a5a a5aVar = new a5a(this);
        this.u0 = a5aVar;
        d4aVar.setAdapter(a5aVar);
        e4a e4aVar2 = new e4a(this, (byte) 0);
        d4aVar.setLayoutManager(e4aVar2);
        e4aVar2.O = new b4a(this, (byte) 1);
        d4aVar.setVisibility(8);
        yi8Var.addView(d4aVar, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(yi8Var, g2i.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / pm.p) + 36.0f, 0.0f, 0.0f));
        vz6 vz6Var = new vz6(n4aVar, e4aVar);
        this.w0 = vz6Var;
        vz6Var.i = new hy3(this, (byte) 4);
        vz6Var.h = new t3a(this);
        g4a g4aVar = new g4a(this, i12, context, wueVar4, num);
        n4aVar.a1 = g4aVar;
        vx4 vx4Var = (vx4) n4aVar.O1.a;
        vx4Var.t = true;
        vx4Var.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        d4aVar.a1 = g4aVar;
        vx4 vx4Var2 = (vx4) d4aVar.O1.a;
        vx4Var2.t = true;
        vx4Var2.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        wz9 wz9Var = new wz9(this, i12, (byte) 1);
        n4aVar.setOnItemClickListener(wz9Var);
        d4aVar.setOnItemClickListener(wz9Var);
        h4a h4aVar = new h4a(this, context, z2);
        this.j0 = h4aVar;
        h4aVar.setTranslationY(-pm.M(52.0f));
        h4aVar.setVisibility(4);
        yi8Var.addView(h4aVar, g2i.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        i4a i4aVar2 = new i4a(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(2131231237);
        int i14 = ave.A8;
        xve K = bwe.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.k(i4aVar2, drawable2, K.a, -1, 2, K.d, wueVar, mode);
        i4aVar2.setBackground(drawable2);
        i4aVar2.setAlpha(0.0f);
        this.e0.addView(i4aVar2, g2i.d(-1, 20.0f, 55, 0.0f, (f5 / pm.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(2131231234);
        bwe.x(this, drawable3, i14, wueVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, g2i.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, g2i.c(-1.0f, -1));
        int i15 = this.c0;
        cw6.e0(i15);
        cw6.e0(i15).E(5);
        if (i12 == i13) {
            gg7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            cw6.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (gg7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                cw6.e0(i15).d1(5, false, false);
                gg7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            cw6.e0(i15).O(2, false);
            cw6.e0(i15).b1();
            cw6.e0(i15).o0(new TLObject(), false);
        } else if (i12 == 0 || i12 == 12) {
            cw6.e0(i15).O(0, true);
            cw6.e0(i15).o0(new TLObject(), false);
        } else if (i12 == 3) {
            cw6.e0(i15).y();
        } else if (i12 == 4) {
            cw6.e0(i15).Z0(false, true, false, 0);
            cw6.e0(i15).E(0);
        }
        this.Z0.k0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            ax2 ax2Var = sq5.z().p;
            if (((CountDownLatch) ax2Var.c) == null) {
                z3 = true;
                ax2Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            cm5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, wf0 wf0Var) {
        List list;
        tq5 c;
        String str;
        if (wf0Var != null) {
            ArrayList arrayList = new ArrayList(cw6.e0(i).w0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            TLRPC.Document document = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = e2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof uzc) && ((uzc) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((uzc) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(z77.W(document2, null, null))) {
                            int i4 = round - 1;
                            if (round <= 0) {
                                round = i4;
                                document = document2;
                                break;
                            }
                            round = i4;
                            document = document2;
                        }
                        i3++;
                    }
                }
                if (document != null && round <= 0) {
                    break;
                }
                i2++;
            }
            if (document == null || round > 0) {
                ArrayList arrayList3 = new ArrayList(cw6.e0(i).u0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((dpd) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((dpd) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            TLRPC.Document document3 = (TLRPC.Document) arrayList4.get(i6);
                            if (document3 != null && list.contains(z77.W(document3, null, null))) {
                                int i7 = round - 1;
                                if (round <= 0) {
                                    round = i7;
                                    document = document3;
                                    break;
                                }
                                round = i7;
                                document = document3;
                            }
                            i6++;
                        }
                    }
                    if (document != null && round <= 0) {
                        break;
                    }
                }
            }
            if (document != null) {
                ijb d = lr3.d(document.thumbs, ave.g6, 0.2f, false);
                TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    c = tq5.c(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && z77.W2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    c = tq5.c(document);
                    str = "36_36";
                }
                wf0Var.setLayerNum(7);
                wf0Var.setRoundRadius(pm.M(4.0f));
                wf0Var.k(c, str, tq5.d(y, document), "36_36", d, document);
            }
        }
    }

    public static void c(q5a q5aVar, en enVar) {
        q5aVar.setBigReactionAnimatedEmoji(enVar);
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return en.f();
            }
            if (i2 != 3 && i2 != 4) {
                i = 2;
                if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10 && i2 != 2) {
                    return 3;
                }
            }
        }
        return i;
    }

    public Drawable getPremiumStar() {
        Drawable e;
        if (this.n1 == null) {
            int i = this.d0;
            if (i != 5 && i != 9 && i != 10 && i != 7) {
                e = c50.e(a.b, 2131232377);
                this.n1 = e;
            } else {
                e = c50.e(a.b, 2131232148);
                this.n1 = e;
            }
            e.setColorFilter(this.o1);
        }
        return this.n1;
    }

    public static ArrayList h(ArrayList arrayList, HashSet hashSet) {
        if (hashSet == null) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (document == null || hashSet.contains(Long.valueOf(document.id))) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public static TLRPC.Document i(dpd dpdVar, String str) {
        long j;
        if (dpdVar == null) {
            return null;
        }
        String c = wx3.c(str);
        int i = 0;
        while (true) {
            if (i < dpdVar.packs.size()) {
                if (!dpdVar.packs.get(i).documents.isEmpty() && TextUtils.equals(wx3.c(dpdVar.packs.get(i).emoticon), c)) {
                    j = dpdVar.packs.get(i).documents.get(0).longValue();
                    break;
                }
                i++;
            } else {
                j = 0;
                break;
            }
        }
        if (j == 0) {
            return null;
        }
        for (int i2 = 0; i2 < dpdVar.documents.size(); i2++) {
            TLRPC.Document document = dpdVar.documents.get(i2);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static void r(int i) {
        boolean[] zArr = g2;
        if (!zArr[i]) {
            cw6.e0(i);
            zArr[i] = true;
            cw6.e0(i).E(5);
            cw6.e0(i).O(0, true);
            cw6.e0(i).D();
            cw6.e0(i).o0(new TLObject(), false);
            cw6.e0(i).S();
            cw6.e0(i).y();
            l5b.I3.c(i, 1, new yh3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(en enVar) {
        en enVar2;
        if (this.M && (enVar2 = this.a1) != enVar) {
            if (enVar2 != null) {
                enVar2.o(this);
            }
            this.a1 = enVar;
            if (enVar != null) {
                enVar.setColorFilter(this.o1);
                this.a1.b(this);
            }
        }
    }

    public final void A(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5a.A(boolean, boolean, boolean):void");
    }

    public final void B() {
        h4a h4aVar = this.j0;
        if (h4aVar == null) {
            return;
        }
        if (this.D1) {
            h4aVar.clearAnimation();
            h4aVar.setVisibility(0);
            h4aVar.animate().translationY(0.0f).start();
            return;
        }
        n4a n4aVar = this.l0;
        if (n4aVar.getChildCount() > 0) {
            View childAt = n4aVar.getChildAt(0);
            if (RecyclerView.U(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                h4aVar.setVisibility(0);
                h4aVar.setTranslationY(childAt.getY());
                return;
            }
            h4aVar.setTranslationY(-pm.M(52.0f));
            return;
        }
        h4aVar.setTranslationY(-pm.M(52.0f));
    }

    public final void D(float f) {
        int i;
        int i2 = -1;
        View view = this.q0;
        if (view != null) {
            float interpolation = t43.g.getInterpolation(o3i.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (l()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        b72 b72Var = this.r0;
        if (b72Var != null) {
            float a = o3i.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            b72Var.setAlpha(a);
            b72Var.setScaleX(a);
            if (!l()) {
                i2 = 1;
            }
            b72Var.setScaleY(a * i2);
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = o3i.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = o3i.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = o3i.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = o3i.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        t43 t43Var = t43.h;
        float interpolation2 = t43Var.getInterpolation(a2);
        float interpolation3 = t43Var.getInterpolation(a3);
        this.f0.setAlpha(a5);
        this.j0.setAlpha(a5);
        int i3 = 0;
        for (int i4 = 0; i4 < this.h0.b.getChildCount(); i4++) {
            this.h0.b.getChildAt(i4).setAlpha(a5);
        }
        if (this.s1 != null) {
            invalidate();
        }
        float f5 = 1.0f - a5;
        k4a k4aVar = this.e0;
        k4aVar.setTranslationY(pm.M(-5.0f) * f5);
        if (b72Var != null) {
            b72Var.setTranslationY(pm.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        k4aVar.invalidateOutline();
        if (b72Var != null) {
            b72Var.setAlpha(a5);
        }
        i4a i4aVar = this.i0;
        i4aVar.setAlpha(a5);
        i4aVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = i4aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(k4aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(k4aVar.getHeight(), 2.0d) + Math.pow(k4aVar.getWidth() - pivotX, 2.0d)));
        for (int i5 = 0; i5 < this.h0.b.getChildCount(); i5++) {
            View childAt = this.h0.b.getChildAt(i5);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (l()) {
                height = getMeasuredHeight() - height;
            }
            float s = pm.s(a4, (float) Math.sqrt(c50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            n4a n4aVar = this.l0;
            if (i3 < n4aVar.getChildCount()) {
                View childAt2 = n4aVar.getChildAt(i3);
                if (childAt2 instanceof z4a) {
                    z4a z4aVar = (z4a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (l()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = pm.s(a4, (float) Math.sqrt(c50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    z4aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.o0.invalidate();
                n4aVar.invalidate();
                return;
            }
        }
    }

    public boolean E(nxc nxcVar) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.T1 - this.S1) * 30);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.z0;
        s3a s3aVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                pm.r(s3aVar);
                pm.h3(s3aVar);
            }
        } else if (i == ws7.C0) {
            pm.r(s3aVar);
            pm.h3(s3aVar);
        } else if (i == ws7.E1) {
            pm.r(s3aVar);
            pm.h3(s3aVar);
        } else if (i == ws7.D0) {
            pm.r(s3aVar);
            pm.h3(s3aVar);
        } else if (i == ws7.r4) {
            un0 un0Var = new un0((byte) 12);
            n4a n4aVar = this.l0;
            pm.e0(n4aVar, un0Var);
            if (n4aVar != null) {
                n4aVar.invalidate();
            }
        } else if (i == ws7.M3 && ((Long) objArr[0]).longValue() == zhf.h(this.c0).e()) {
            pm.r(s3aVar);
            pm.h3(s3aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        cn cnVar = this.s1;
        if (cnVar != null && (num = this.c1) != null) {
            Rect bounds = cnVar.getBounds();
            View view = this.u1;
            if (view == null) {
                scaleY = 1.0f;
            } else {
                scaleY = view.getScaleY();
            }
            int alpha = this.s1.getAlpha();
            View view2 = this.u1;
            if (view2 == null) {
                bounds.height();
            } else {
                view2.getHeight();
            }
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.s1.w = (int) (Math.pow(this.e0.getAlpha(), 0.25d) * alpha * this.q1);
            if (this.t1 == null) {
                this.t1 = new Rect();
            }
            if (scaleY > 1.0f && scaleY < 1.5f) {
                i = 2;
            } else {
                i = 0;
            }
            float f = i;
            View view3 = this.u1;
            if (view3 == null) {
                pivotY = 0.0f;
            } else {
                pivotY = view3.getPivotY();
            }
            float intValue = num.intValue() + f;
            float centerY = (scaleY - 1.0f) * (bounds.centerY() - pivotY);
            boolean l = l();
            byte b = this.h1;
            if (!l) {
                measuredHeight = pm.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (pm.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            cn cnVar2 = this.s1;
            Rect rect = this.t1;
            int i2 = rect.left;
            Rect rect2 = this.t1;
            cnVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            cn cnVar3 = this.s1;
            cnVar3.w = alpha;
            cnVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        z4a z4aVar = this.w1;
        if (z4aVar != null && this.x1 != null && z4aVar.H != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.w1.H.setAlpha((int) (this.v1 * 255.0f));
            this.w1.H.setBounds(this.x1);
            this.w1.H.setColorFilter(new PorterDuffColorFilter(en2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
            this.w1.H.draw(canvas);
            canvas.restore();
        }
    }

    public final long e() {
        return Math.max(300L, Math.min(45, this.T1 - this.S1) * 25) + d() + 16;
    }

    public final void f() {
        View view;
        float f;
        if (this.K1) {
            view = this.m0;
        } else {
            view = this.l0;
        }
        boolean canScrollVertically = view.canScrollVertically(1);
        if (canScrollVertically != this.A1) {
            this.A1 = canScrollVertically;
            ViewPropertyAnimator animate = this.s0.animate();
            if (canScrollVertically) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            qp8.t(animate, f, 200L);
        }
    }

    public final void g(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5a.g(int, android.view.View):void");
    }

    public y2b getCollectionParticles() {
        y2b y2bVar = this.V1;
        if (y2bVar == null) {
            y2b y2bVar2 = new y2b(1, 8);
            this.V1 = y2bVar2;
            return y2bVar2;
        }
        return y2bVar;
    }

    public long getDialogId() {
        return zhf.h(this.c0).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
        String str;
        int i = this.d0;
        if (i != 2) {
            StringBuilder sb = new StringBuilder("emoji");
            if (i != 0 && i != 12 && i != 9 && i != 10) {
                str = "reaction";
            } else {
                str = "status";
            }
            String k = c50.k(sb, str, "usehint");
            int i2 = gg7.g1().getInt(k, 0);
            if (i2 <= 3) {
                gg7.g1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean l() {
        int i = this.d0;
        if (i != 5 && i != 10 && i != 12 && i != 15) {
            return false;
        }
        return true;
    }

    public final void m(android.view.View r15, defpackage.pn r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5a.m(android.view.View, pn):void");
    }

    public abstract void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        ws7.f(i).b(this, ws7.C0);
        ws7.f(i).b(this, ws7.z0);
        ws7.f(i).b(this, ws7.E1);
        ws7.f(i).b(this, ws7.D0);
        ws7.e().b(this, ws7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            ws7.f(i).b(this, ws7.M3);
        }
        cn cnVar = this.s1;
        if (cnVar != null) {
            cnVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        ws7.f(i).n(this, ws7.C0);
        ws7.f(i).n(this, ws7.z0);
        ws7.f(i).n(this, ws7.E1);
        ws7.f(i).n(this, ws7.D0);
        ws7.e().n(this, ws7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            ws7.f(i).n(this, ws7.M3);
        }
        cn cnVar = this.s1;
        if (cnVar != null) {
            cnVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / pm.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = pm.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(pm.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(pm.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (pm.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void q(g5a g5aVar) {
        Integer num = this.d2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) h2.get(num);
        }
        this.Y1 = g5aVar;
        boolean z = this.U0;
        n4a n4aVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < n4aVar.getChildCount(); i++) {
                View childAt = n4aVar.getChildAt(i);
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
            }
            return;
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z1 = null;
        }
        ValueAnimator valueAnimator2 = this.a2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.a2 = null;
        }
        int i2 = this.d0;
        if (i2 != 3 && i2 != 4 && i2 != 6) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Z1 = ofFloat;
            ofFloat.addUpdateListener(new r3a(this, (byte) 0));
            this.Z1.addListener(new bt8(this, (byte) 20));
            s3a s3aVar = new s3a(this, (byte) 0);
            cm5.f = true;
            cm5.e = true;
            cm5.g = false;
            if (cm5.d) {
                cm5.d = false;
            }
            cm5.c = s3aVar;
            ws7.e().k(ws7.l1, 512);
            this.b2.d();
            this.Z1.setDuration(800L);
            n4aVar.setLayerType(2, null);
            this.j0.setLayerType(2, null);
            this.i0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            b72 b72Var = this.r0;
            if (b72Var != null) {
                b72Var.setLayerType(2, null);
            }
            View view = this.q0;
            if (view != null) {
                view.setLayerType(2, null);
            }
            this.h0.m(true);
            D(0.0f);
            return;
        }
        f();
        D(1.0f);
    }

    public boolean s() {
        return false;
    }

    public void setAnimationsEnabled(boolean z) {
        this.T = z;
    }

    public void setBackgroundDelegate(q4a q4aVar) {
        this.b0 = q4aVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        i91 i91Var = this.f0;
        if (!z) {
            i91Var.setVisibility(8);
        } else {
            i91Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            if (!z) {
                pm.e0(this.l0, new un0((byte) 26));
                int i = 0;
                while (true) {
                    int childCount = this.h0.b.getChildCount();
                    x04 x04Var = this.h0;
                    if (i < childCount) {
                        View childAt = x04Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        x04Var.b.invalidate();
                        return;
                    }
                }
            }
        }
    }

    public void setExpireDateHint(int i) {
        if (i <= 0) {
            return;
        }
        this.S0 = true;
        this.T0 = Integer.valueOf(i);
        A(true, false, true);
    }

    public void setForUser(boolean z) {
        this.V = z;
        A(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.R = drawable;
        z4a z4aVar = this.S;
        if (z4aVar != null) {
            z4aVar.f.e0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(o5a o5aVar) {
        this.L = o5aVar;
    }

    public void setRecentReactions(List<p99> list) {
        this.V0 = list;
        A(false, true, true);
    }

    public void setSaveState(int i) {
        this.d2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.O;
        hashSet.clear();
        hashSet.add(l);
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            for (int i = 0; i < n4aVar.getChildCount(); i++) {
                if (n4aVar.getChildAt(i) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i);
                    pn pnVar = z4aVar.e;
                    if (pnVar != null) {
                        z4aVar.d(hashSet.contains(Long.valueOf(pnVar.getDocumentId())), true);
                    } else {
                        z4aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            n4aVar.invalidate();
        }
    }

    public void setSelectedReaction(p99 p99Var) {
        this.N.clear();
        this.N.add(p99Var);
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            for (int i = 0; i < n4aVar.getChildCount(); i++) {
                if (n4aVar.getChildAt(i) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i);
                    z4aVar.d(this.N.contains(z4aVar.x), true);
                }
            }
            n4aVar.invalidate();
        }
        d4a d4aVar = this.m0;
        if (d4aVar != null) {
            for (int i2 = 0; i2 < d4aVar.getChildCount(); i2++) {
                if (d4aVar.getChildAt(i2) instanceof z4a) {
                    z4a z4aVar2 = (z4a) d4aVar.getChildAt(i2);
                    z4aVar2.d(this.N.contains(z4aVar2.x), true);
                }
            }
            d4aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(p99.c(str));
        }
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            for (int i2 = 0; i2 < n4aVar.getChildCount(); i2++) {
                if (n4aVar.getChildAt(i2) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i2);
                    z4aVar.d(this.N.contains(z4aVar.x), true);
                }
            }
            n4aVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        int i3;
        e4a e4aVar = this.v0;
        View m = e4aVar.m(i);
        int K0 = e4aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !oia.c()) {
            if (e4aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            vz6 vz6Var = this.w0;
            vz6Var.b = i3;
            vz6Var.d(i, i2, false, false);
            return;
        }
        iy3 iy3Var = new iy3((byte) 4, this.l0.getContext(), this);
        iy3Var.a = i;
        iy3Var.p = i2;
        e4aVar.v0(iy3Var);
    }

    public final void u(String str, boolean z, boolean z2) {
        long j;
        s3a s3aVar = this.N1;
        if (s3aVar != null) {
            pm.r(s3aVar);
            this.N1 = null;
        }
        d27 d27Var = this.O1;
        if (d27Var != null) {
            pm.r(d27Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        a5a a5aVar = this.u0;
        h4a h4aVar = this.j0;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (h4aVar != null) {
                h4aVar.d(true);
                h4aVar.c(false);
            }
            a5aVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (h4aVar != null) {
                h4aVar.f.b(2);
            }
            if (!z3) {
                ArrayList arrayList = this.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = this.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                a5aVar.E(false);
            } else if (!str.equals(this.E1)) {
                s3a s3aVar2 = new s3a(this, (byte) 1);
                this.N1 = s3aVar2;
                pm.i3(s3aVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = pm.H0();
            if (!Arrays.equals(H0, f2)) {
                cw6.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            d27 d27Var2 = new d27(this, str, z, z4, H0, (byte) 4);
            this.O1 = d27Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            pm.i3(d27Var2, j);
            if (h4aVar != null) {
                h4aVar.f.b(2);
                h4aVar.c(z);
            }
        }
        B();
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = ave.u0(ave.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(en2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            en enVar = this.a1;
            if (enVar != null) {
                enVar.setColorFilter(porterDuffColorFilter);
            }
            n4a n4aVar = this.l0;
            if (n4aVar != null) {
                n4aVar.invalidate();
            }
            d4a d4aVar = this.m0;
            if (d4aVar != null) {
                d4aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v(float f) {
        ValueAnimator valueAnimator = this.m1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x0.getAlpha(), f * 0.25f);
        this.m1 = ofFloat;
        ofFloat.addUpdateListener(new r3a(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(t43.f);
        this.m1.start();
    }

    public final void w(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.O;
        if (!hashSet.contains(l)) {
            hashSet.add(l);
            z2 = true;
        } else {
            hashSet.remove(l);
            z2 = false;
        }
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            for (int i = 0; i < n4aVar.getChildCount(); i++) {
                if (n4aVar.getChildAt(i) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i);
                    pn pnVar = z4aVar.e;
                    if (pnVar != null && pnVar.getDocumentId() == l.longValue()) {
                        z4aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = z4aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            z4aVar.e(z2, z);
                        }
                    }
                }
            }
            n4aVar.invalidate();
        }
    }

    public final void x(cn cnVar, View view) {
        int i;
        Integer num;
        if (cnVar != null && (num = cnVar.J) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.r1 = i;
        this.s1 = cnVar;
        this.u1 = view;
        if (this.M && cnVar != null) {
            cnVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        float f;
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        n4a n4aVar = this.l0;
        n4aVar.setVisibility(0);
        d4a d4aVar = this.m0;
        d4aVar.setVisibility(0);
        ValueAnimator valueAnimator = this.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.M1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.M1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.J1 = ofFloat;
        ofFloat.addUpdateListener(new v3a(this, z, (byte) 0));
        this.J1.addListener(new j4a(this, z, (byte) 0));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(t43.h);
        this.J1.start();
        ViewPropertyAnimator animate = ((View) n4aVar.getParent()).animate();
        if (this.K1 && z2) {
            f = -pm.M(36.0f);
        } else {
            f = 0.0f;
        }
        qp8.u(animate.translationY(f).setUpdateListener(new r3a(this, (byte) 2)), t43.f, 160L);
        if (this.K1 && z2) {
            d4aVar.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        } else {
            d4aVar.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < n4aVar.getChildCount(); i2++) {
                if (n4aVar.getChildAt(i2) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i2);
                    pn pnVar = z4aVar.e;
                    if (pnVar != null && pnVar.getDocumentId() == l.longValue()) {
                        z4aVar.f();
                    } else {
                        TLRPC.Document document = z4aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            z4aVar.f();
                        }
                    }
                    z = true;
                }
            }
            n4aVar.invalidate();
            if (!z) {
                while (true) {
                    ArrayList arrayList = this.z0;
                    if (i < arrayList.size()) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (longValue == (l.longValue() * 13) + 62425 || longValue == (l.longValue() * 13) + 3212) {
                            break;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
                p4a p4aVar = this.t0;
                if (p4aVar != null) {
                    p4aVar.g(i);
                }
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(p5a p5aVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void p(z4a z4aVar, p99 p99Var) {
    }

    public void setSelectedReactions(HashSet<p99> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((p99) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((p99) arrayList.get(i)).g));
            }
        }
    }

    public q5a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wue wueVar, int i2) {
        this(eVar, context, z, num, i, z2, wueVar, i2, ave.u0(ave.p6, wueVar));
    }

    public q5a(e eVar, Context context, boolean z, Integer num, int i, wue wueVar) {
        this(eVar, context, z, num, i, true, wueVar, 16);
    }
}
