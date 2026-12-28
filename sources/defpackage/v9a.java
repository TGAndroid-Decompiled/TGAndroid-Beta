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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public abstract class v9a extends FrameLayout implements uv7, tie {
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
    public a9a K;
    public final ArrayList K0;
    public boolean K1;
    public t9a L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public y7a N1;
    public final HashSet O;
    public final ArrayList O0;
    public r47 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public f9a S;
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
    public d8b V1;
    public final ArrayList W;
    public f9a W0;
    public final y7a W1;
    public boolean X0;
    public final y7a X1;
    public float Y0;
    public l9a Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public cn a1;
    public ValueAnimator a2;
    public int b;
    public w8a b0;
    public l8a b1;
    public final cp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final wie d1;
    public Integer d2;
    public int e;
    public final q8a e0;
    public float e1;
    public int f;
    public final t91 f0;
    public float f1;
    public final q24[] g0;
    public final e g1;
    public int h;
    public q24 h0;
    public final byte h1;
    public final o8a i0;
    public final u8a i1;
    public final n8a j0;
    public int j1;
    public final am8 k0;
    public boolean k1;
    public final t8a l0;
    public boolean l1;
    public final j8a m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final i8a o0;
    public PorterDuffColorFilter o1;
    public final cg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final g82 r0;
    public int r1;
    public int s;
    public final View s0;
    public an s1;
    public final v8a t0;
    public Rect t1;
    public final g9a u0;
    public View u1;
    public final k8a v0;
    public float v1;
    public int w;
    public final m27 w0;
    public f9a w1;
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

    public v9a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wie wieVar, int i2, int i3) {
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
        this.c0 = b6f.w0;
        this.g0 = new q24[2];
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
        this.W1 = new y7a(this, (byte) 3);
        this.X1 = new y7a(this, (byte) 4);
        this.b2 = new cp((int[]) null);
        this.c2 = new Paint();
        this.d1 = wieVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = gj7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == aje.u0(aje.p6, wieVar);
        paint.setColor(aje.u0(aje.c6, wieVar));
        paint2.setColor(ro2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(trh.b(num.intValue(), nm.M(26.0f), nm.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > nm.M(170.0f);
        setFocusableInTouchMode(true);
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            setOnTouchListener(new b7(this, (byte) 14));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(2131232756).mutate();
            cke.x(this, mutate, aje.A8, wieVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, nqh.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / nm.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        t91 t91Var = new t91(this, context, wieVar, (byte) 17);
        this.f0 = t91Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        q8a q8aVar = new q8a(this, context, z7, z7, wieVar, num5);
        Integer num6 = num5;
        wie wieVar2 = wieVar;
        this.e0 = q8aVar;
        if (!z7) {
            q8aVar.setOutlineProvider(new r8a(this, num6));
            q8aVar.setClipToOutline(true);
            if (z7) {
                q8aVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            q8aVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        }
        q8aVar.addView(t91Var, nqh.c(-1.0f, -1));
        addView(q8aVar, nqh.d(-1, -1.0f, 119, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            g82 g82Var = new g82(context, (byte) 25);
            this.r0 = g82Var;
            Drawable drawable = getResources().getDrawable(2131232757);
            cke.x(this, drawable, aje.A8, wieVar2, PorterDuff.Mode.MULTIPLY);
            g82Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / nm.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(g82Var, nqh.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            wie wieVar3 = wieVar2;
            int i11 = i6;
            s8a s8aVar = new s8a(this, context, wieVar3, z4, z5, i11, z8 ? new or9(this, eVar, (byte) 26) : null, i7, i);
            n24 n24Var = s8aVar.y;
            if (n24Var != null) {
                n24Var.setOnLongClickListener(new ku(this, (byte) 16));
            }
            s8aVar.a0 = false;
            if (i11 == 4) {
                s8aVar.setAnimatedEmojiCacheType(13);
            } else {
                s8aVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            s8aVar.R = num8 == null;
            s8aVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(s8aVar, nqh.c(36.0f, -1));
            }
            this.g0[i10] = s8aVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            wieVar2 = wieVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        wie wieVar4 = wieVar2;
        int i12 = i6;
        int i13 = i5;
        q24[] q24VarArr = this.g0;
        this.h0 = q24VarArr[0];
        q24VarArr[1].setVisibility(8);
        o8a o8aVar = new o8a(context, num9, (byte) 1);
        this.i0 = o8aVar;
        cke.h(aje.X6, wieVar4, o8aVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(o8aVar, nqh.d(-1, 1.0f / nm.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        nm.Y3(o8aVar, true, f, true, false);
        t8a t8aVar = new t8a(this, context, i12);
        this.l0 = t8aVar;
        ?? qe3Var = new qe3();
        this.i1 = qe3Var;
        qe3Var.c = (short) 220;
        qe3Var.e = (short) 260;
        qe3Var.f = (short) 160;
        qe3Var.g = (short) 160;
        qe3Var.m = false;
        h63 h63Var = h63.h;
        qe3Var.i = h63Var;
        qe3Var.C = false;
        t8aVar.setItemAnimator(qe3Var);
        float f5 = f;
        t8aVar.setPadding(nm.M(5.0f), nm.M(2.0f), nm.M(5.0f), nm.M(38.0f));
        v8a v8aVar = new v8a(this);
        this.t0 = v8aVar;
        t8aVar.setAdapter(v8aVar);
        k8a k8aVar = new k8a(this, (byte) 1);
        this.v0 = k8aVar;
        t8aVar.setLayoutManager(k8aVar);
        k8aVar.O = new h8a(this, (byte) 0);
        am8 am8Var = new am8(context, (byte) 10);
        this.k0 = am8Var;
        i8a i8aVar = new i8a(this, context);
        this.o0 = i8aVar;
        i8aVar.addView(t8aVar, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        am8Var.addView(i8aVar, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        j8a j8aVar = new j8a(this, context);
        this.m0 = j8aVar;
        if (j8aVar.getItemAnimator() != null) {
            num2 = num9;
            j8aVar.getItemAnimator().n(180L);
            j8aVar.getItemAnimator().i = h63Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(ki6.M0(2131747781, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(ki6.M0(2131747782, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(ki6.M0(2131747743, null));
        } else if (i12 == i13) {
            textView.setText(ki6.M0(2131747783, null));
        } else {
            textView.setText(ki6.M0(2131747772, null));
        }
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.xf, wieVar4);
        cg0 cg0Var = new cg0(context);
        this.p0 = cg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(cg0Var, nqh.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, nqh.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        am8Var.addView(frameLayout, nqh.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        j8aVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        g9a g9aVar = new g9a(this);
        this.u0 = g9aVar;
        j8aVar.setAdapter(g9aVar);
        k8a k8aVar2 = new k8a(this, (byte) 0);
        j8aVar.setLayoutManager(k8aVar2);
        k8aVar2.O = new h8a(this, (byte) 1);
        j8aVar.setVisibility(8);
        am8Var.addView(j8aVar, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(am8Var, nqh.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / nm.p) + 36.0f, 0.0f, 0.0f));
        m27 m27Var = new m27(t8aVar, k8aVar);
        this.w0 = m27Var;
        m27Var.i = new xz3(this, (byte) 4);
        m27Var.h = new z7a(this);
        m8a m8aVar = new m8a(this, i12, context, wieVar4, num);
        t8aVar.a1 = m8aVar;
        k05 k05Var = (k05) t8aVar.O1.b;
        k05Var.t = true;
        k05Var.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        j8aVar.a1 = m8aVar;
        k05 k05Var2 = (k05) j8aVar.O1.b;
        k05Var2.t = true;
        k05Var2.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        z3a z3aVar = new z3a(this, i12, (byte) 1);
        t8aVar.setOnItemClickListener(z3aVar);
        j8aVar.setOnItemClickListener(z3aVar);
        n8a n8aVar = new n8a(this, context, z2);
        this.j0 = n8aVar;
        n8aVar.setTranslationY(-nm.M(52.0f));
        n8aVar.setVisibility(4);
        am8Var.addView(n8aVar, nqh.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        o8a o8aVar2 = new o8a(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(2131231237);
        int i14 = aje.A8;
        yje K = cke.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.k(o8aVar2, drawable2, K.a, -1, 2, K.d, wieVar, mode);
        o8aVar2.setBackground(drawable2);
        o8aVar2.setAlpha(0.0f);
        this.e0.addView(o8aVar2, nqh.d(-1, 20.0f, 55, 0.0f, (f5 / nm.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(2131231234);
        cke.x(this, drawable3, i14, wieVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, nqh.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, nqh.c(-1.0f, -1));
        int i15 = this.c0;
        sy6.e0(i15);
        sy6.e0(i15).E(5);
        if (i12 == i13) {
            gj7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            sy6.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (gj7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                sy6.e0(i15).d1(5, false, false);
                gj7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            sy6.e0(i15).O(2, false);
            sy6.e0(i15).b1();
            sy6.e0(i15).o0(new TLObject(), false);
        } else if (i12 == 0 || i12 == 12) {
            sy6.e0(i15).O(0, true);
            sy6.e0(i15).o0(new TLObject(), false);
        } else if (i12 == 3) {
            sy6.e0(i15).y();
        } else if (i12 == 4) {
            sy6.e0(i15).Z0(false, true, false, 0);
            sy6.e0(i15).E(0);
        }
        this.Z0.k0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            ny2 ny2Var = xt5.z().p;
            if (((CountDownLatch) ny2Var.c) == null) {
                z3 = true;
                ny2Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            ep5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, cg0 cg0Var) {
        List list;
        yt5 b;
        String str;
        if (cg0Var != null) {
            ArrayList arrayList = new ArrayList(sy6.e0(i).w0[1]);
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
                if ((arrayList.get(i2) instanceof trc) && ((trc) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((trc) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(xa7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(sy6.e0(i).u0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            TLRPC.Document document3 = (TLRPC.Document) arrayList4.get(i6);
                            if (document3 != null && list.contains(xa7.W(document3, null, null))) {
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
                lob d = at3.d(document.thumbs, aje.g6, 0.2f, false);
                TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = yt5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && xa7.V2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = yt5.b(document);
                    str = "36_36";
                }
                cg0Var.setLayerNum(7);
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.k(b, str, yt5.c(y, document), "36_36", d, document);
            }
        }
    }

    public static void c(v9a v9aVar, cn cnVar) {
        v9aVar.setBigReactionAnimatedEmoji(cnVar);
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return cn.f();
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
                e = h50.e(a.b, 2131232377);
                this.n1 = e;
            } else {
                e = h50.e(a.b, 2131232148);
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

    public static TLRPC.Document i(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = nz3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(nz3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
                    j = tL_messages_stickerSet.packs.get(i).documents.get(0).longValue();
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
        for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static void r(int i) {
        boolean[] zArr = g2;
        if (!zArr[i]) {
            sy6.e0(i);
            zArr[i] = true;
            sy6.e0(i).E(5);
            sy6.e0(i).O(0, true);
            sy6.e0(i).D();
            sy6.e0(i).o0(new TLObject(), false);
            sy6.e0(i).S();
            sy6.e0(i).y();
            tab.I3.c(i, 1, new oj3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(cn cnVar) {
        cn cnVar2;
        if (this.M && (cnVar2 = this.a1) != cnVar) {
            if (cnVar2 != null) {
                cnVar2.o(this);
            }
            this.a1 = cnVar;
            if (cnVar != null) {
                cnVar.setColorFilter(this.o1);
                this.a1.b(this);
            }
        }
    }

    public final void A(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9a.A(boolean, boolean, boolean):void");
    }

    public final void B() {
        n8a n8aVar = this.j0;
        if (n8aVar == null) {
            return;
        }
        if (this.D1) {
            n8aVar.clearAnimation();
            n8aVar.setVisibility(0);
            n8aVar.animate().translationY(0.0f).start();
            return;
        }
        t8a t8aVar = this.l0;
        if (t8aVar.getChildCount() > 0) {
            View childAt = t8aVar.getChildAt(0);
            if (RecyclerView.U(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                n8aVar.setVisibility(0);
                n8aVar.setTranslationY(childAt.getY());
                return;
            }
            n8aVar.setTranslationY(-nm.M(52.0f));
            return;
        }
        n8aVar.setTranslationY(-nm.M(52.0f));
    }

    public final void D(float f) {
        int i;
        int i2 = -1;
        View view = this.q0;
        if (view != null) {
            float interpolation = h63.g.getInterpolation(trh.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (l()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        g82 g82Var = this.r0;
        if (g82Var != null) {
            float a = trh.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            g82Var.setAlpha(a);
            g82Var.setScaleX(a);
            if (!l()) {
                i2 = 1;
            }
            g82Var.setScaleY(a * i2);
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = trh.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = trh.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = trh.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = trh.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        h63 h63Var = h63.h;
        float interpolation2 = h63Var.getInterpolation(a2);
        float interpolation3 = h63Var.getInterpolation(a3);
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
        q8a q8aVar = this.e0;
        q8aVar.setTranslationY(nm.M(-5.0f) * f5);
        if (g82Var != null) {
            g82Var.setTranslationY(nm.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        q8aVar.invalidateOutline();
        if (g82Var != null) {
            g82Var.setAlpha(a5);
        }
        o8a o8aVar = this.i0;
        o8aVar.setAlpha(a5);
        o8aVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = o8aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(q8aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(q8aVar.getHeight(), 2.0d) + Math.pow(q8aVar.getWidth() - pivotX, 2.0d)));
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
            float s = nm.s(a4, (float) Math.sqrt(h50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            t8a t8aVar = this.l0;
            if (i3 < t8aVar.getChildCount()) {
                View childAt2 = t8aVar.getChildAt(i3);
                if (childAt2 instanceof f9a) {
                    f9a f9aVar = (f9a) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (l()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = nm.s(a4, (float) Math.sqrt(h50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    f9aVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.o0.invalidate();
                t8aVar.invalidate();
                return;
            }
        }
    }

    public boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.T1 - this.S1) * 30);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.z0;
        y7a y7aVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                nm.r(y7aVar);
                nm.h3(y7aVar);
            }
        } else if (i == yv7.C0) {
            nm.r(y7aVar);
            nm.h3(y7aVar);
        } else if (i == yv7.E1) {
            nm.r(y7aVar);
            nm.h3(y7aVar);
        } else if (i == yv7.D0) {
            nm.r(y7aVar);
            nm.h3(y7aVar);
        } else if (i == yv7.r4) {
            ao0 ao0Var = new ao0((byte) 12);
            t8a t8aVar = this.l0;
            nm.e0(t8aVar, ao0Var);
            if (t8aVar != null) {
                t8aVar.invalidate();
            }
        } else if (i == yv7.M3 && ((Long) objArr[0]).longValue() == b6f.h(this.c0).e()) {
            nm.r(y7aVar);
            nm.h3(y7aVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        an anVar = this.s1;
        if (anVar != null && (num = this.c1) != null) {
            Rect bounds = anVar.getBounds();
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
                measuredHeight = nm.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (nm.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            an anVar2 = this.s1;
            Rect rect = this.t1;
            int i2 = rect.left;
            Rect rect2 = this.t1;
            anVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            an anVar3 = this.s1;
            anVar3.w = alpha;
            anVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        f9a f9aVar = this.w1;
        if (f9aVar != null && this.x1 != null && f9aVar.H != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.w1.H.setAlpha((int) (this.v1 * 255.0f));
            this.w1.H.setBounds(this.x1);
            this.w1.H.setColorFilter(new PorterDuffColorFilter(ro2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            vs8.t(animate, f, 200L);
        }
    }

    public final void g(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9a.g(int, android.view.View):void");
    }

    public d8b getCollectionParticles() {
        d8b d8bVar = this.V1;
        if (d8bVar == null) {
            d8b d8bVar2 = new d8b(1, 8);
            this.V1 = d8bVar2;
            return d8bVar2;
        }
        return d8bVar;
    }

    public long getDialogId() {
        return b6f.h(this.c0).e();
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
            String k = h50.k(sb, str, "usehint");
            int i2 = gj7.g1().getInt(k, 0);
            if (i2 <= 3) {
                gj7.g1().edit().putInt(k, i2 + 1).apply();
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

    public final void m(android.view.View r15, defpackage.nn r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9a.m(android.view.View, nn):void");
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        yv7.f(i).b(this, yv7.C0);
        yv7.f(i).b(this, yv7.z0);
        yv7.f(i).b(this, yv7.E1);
        yv7.f(i).b(this, yv7.D0);
        yv7.e().b(this, yv7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            yv7.f(i).b(this, yv7.M3);
        }
        an anVar = this.s1;
        if (anVar != null) {
            anVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        yv7.f(i).n(this, yv7.C0);
        yv7.f(i).n(this, yv7.z0);
        yv7.f(i).n(this, yv7.E1);
        yv7.f(i).n(this, yv7.D0);
        yv7.e().n(this, yv7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            yv7.f(i).n(this, yv7.M3);
        }
        an anVar = this.s1;
        if (anVar != null) {
            anVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / nm.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = nm.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(nm.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(nm.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (nm.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void q(l9a l9aVar) {
        Integer num = this.d2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) h2.get(num);
        }
        this.Y1 = l9aVar;
        boolean z = this.U0;
        t8a t8aVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < t8aVar.getChildCount(); i++) {
                View childAt = t8aVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new x7a(this, (byte) 0));
            this.Z1.addListener(new kw8(this, (byte) 20));
            y7a y7aVar = new y7a(this, (byte) 0);
            ep5.f = true;
            ep5.e = true;
            ep5.g = false;
            if (ep5.d) {
                ep5.d = false;
            }
            ep5.c = y7aVar;
            yv7.e().k(yv7.l1, 512);
            this.b2.d();
            this.Z1.setDuration(800L);
            t8aVar.setLayerType(2, null);
            this.j0.setLayerType(2, null);
            this.i0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            g82 g82Var = this.r0;
            if (g82Var != null) {
                g82Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(w8a w8aVar) {
        this.b0 = w8aVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        t91 t91Var = this.f0;
        if (!z) {
            t91Var.setVisibility(8);
        } else {
            t91Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            if (!z) {
                nm.e0(this.l0, new ao0((byte) 25));
                int i = 0;
                while (true) {
                    int childCount = this.h0.b.getChildCount();
                    q24 q24Var = this.h0;
                    if (i < childCount) {
                        View childAt = q24Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        q24Var.b.invalidate();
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
        f9a f9aVar = this.S;
        if (f9aVar != null) {
            f9aVar.f.e0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(t9a t9aVar) {
        this.L = t9aVar;
    }

    public void setRecentReactions(List<id9> list) {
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
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            for (int i = 0; i < t8aVar.getChildCount(); i++) {
                if (t8aVar.getChildAt(i) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i);
                    nn nnVar = f9aVar.e;
                    if (nnVar != null) {
                        f9aVar.d(hashSet.contains(Long.valueOf(nnVar.getDocumentId())), true);
                    } else {
                        f9aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            t8aVar.invalidate();
        }
    }

    public void setSelectedReaction(id9 id9Var) {
        this.N.clear();
        this.N.add(id9Var);
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            for (int i = 0; i < t8aVar.getChildCount(); i++) {
                if (t8aVar.getChildAt(i) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i);
                    f9aVar.d(this.N.contains(f9aVar.x), true);
                }
            }
            t8aVar.invalidate();
        }
        j8a j8aVar = this.m0;
        if (j8aVar != null) {
            for (int i2 = 0; i2 < j8aVar.getChildCount(); i2++) {
                if (j8aVar.getChildAt(i2) instanceof f9a) {
                    f9a f9aVar2 = (f9a) j8aVar.getChildAt(i2);
                    f9aVar2.d(this.N.contains(f9aVar2.x), true);
                }
            }
            j8aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(id9.c(str));
        }
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            for (int i2 = 0; i2 < t8aVar.getChildCount(); i2++) {
                if (t8aVar.getChildAt(i2) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i2);
                    f9aVar.d(this.N.contains(f9aVar.x), true);
                }
            }
            t8aVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        int i3;
        k8a k8aVar = this.v0;
        View m = k8aVar.m(i);
        int K0 = k8aVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !fna.c()) {
            if (k8aVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            m27 m27Var = this.w0;
            m27Var.b = i3;
            m27Var.d(i, i2, false, false);
            return;
        }
        yz3 yz3Var = new yz3((byte) 4, this.l0.getContext(), this);
        yz3Var.a = i;
        yz3Var.p = i2;
        k8aVar.v0(yz3Var);
    }

    public final void u(String str, boolean z, boolean z2) {
        long j;
        y7a y7aVar = this.N1;
        if (y7aVar != null) {
            nm.r(y7aVar);
            this.N1 = null;
        }
        r47 r47Var = this.O1;
        if (r47Var != null) {
            nm.r(r47Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        g9a g9aVar = this.u0;
        n8a n8aVar = this.j0;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (n8aVar != null) {
                n8aVar.d(true);
                n8aVar.c(false);
            }
            g9aVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (n8aVar != null) {
                n8aVar.f.b(2);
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
                g9aVar.E(false);
            } else if (!str.equals(this.E1)) {
                y7a y7aVar2 = new y7a(this, (byte) 1);
                this.N1 = y7aVar2;
                nm.i3(y7aVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = nm.H0();
            if (!Arrays.equals(H0, f2)) {
                sy6.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            r47 r47Var2 = new r47(this, str, z, z4, H0, (byte) 4);
            this.O1 = r47Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            nm.i3(r47Var2, j);
            if (n8aVar != null) {
                n8aVar.f.b(2);
                n8aVar.c(z);
            }
        }
        B();
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = aje.u0(aje.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(ro2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            cn cnVar = this.a1;
            if (cnVar != null) {
                cnVar.setColorFilter(porterDuffColorFilter);
            }
            t8a t8aVar = this.l0;
            if (t8aVar != null) {
                t8aVar.invalidate();
            }
            j8a j8aVar = this.m0;
            if (j8aVar != null) {
                j8aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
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
        ofFloat.addUpdateListener(new x7a(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(h63.f);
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
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            for (int i = 0; i < t8aVar.getChildCount(); i++) {
                if (t8aVar.getChildAt(i) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i);
                    nn nnVar = f9aVar.e;
                    if (nnVar != null && nnVar.getDocumentId() == l.longValue()) {
                        f9aVar.e(z2, z);
                    } else {
                        TLRPC.Document document = f9aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            f9aVar.e(z2, z);
                        }
                    }
                }
            }
            t8aVar.invalidate();
        }
    }

    public final void x(an anVar, View view) {
        int i;
        Integer num;
        if (anVar != null && (num = anVar.J) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.r1 = i;
        this.s1 = anVar;
        this.u1 = view;
        if (this.M && anVar != null) {
            anVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        float f;
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        t8a t8aVar = this.l0;
        t8aVar.setVisibility(0);
        j8a j8aVar = this.m0;
        j8aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new b8a(this, z, (byte) 0));
        this.J1.addListener(new p8a(this, z, (byte) 0));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(h63.h);
        this.J1.start();
        ViewPropertyAnimator animate = ((View) t8aVar.getParent()).animate();
        if (this.K1 && z2) {
            f = -nm.M(36.0f);
        } else {
            f = 0.0f;
        }
        vs8.u(animate.translationY(f).setUpdateListener(new x7a(this, (byte) 2)), h63.f, 160L);
        if (this.K1 && z2) {
            j8aVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        } else {
            j8aVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        t8a t8aVar = this.l0;
        if (t8aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < t8aVar.getChildCount(); i2++) {
                if (t8aVar.getChildAt(i2) instanceof f9a) {
                    f9a f9aVar = (f9a) t8aVar.getChildAt(i2);
                    nn nnVar = f9aVar.e;
                    if (nnVar != null && nnVar.getDocumentId() == l.longValue()) {
                        f9aVar.f();
                    } else {
                        TLRPC.Document document = f9aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            f9aVar.f();
                        }
                    }
                    z = true;
                }
            }
            t8aVar.invalidate();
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
                v8a v8aVar = this.t0;
                if (v8aVar != null) {
                    v8aVar.g(i);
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

    public void setOnRecentClearedListener(u9a u9aVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void p(f9a f9aVar, id9 id9Var) {
    }

    public void setSelectedReactions(HashSet<id9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((id9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((id9) arrayList.get(i)).g));
            }
        }
    }

    public v9a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wie wieVar, int i2) {
        this(eVar, context, z, num, i, z2, wieVar, i2, aje.u0(aje.p6, wieVar));
    }

    public v9a(e eVar, Context context, boolean z, Integer num, int i, wie wieVar) {
        this(eVar, context, z, num, i, true, wieVar, 16);
    }
}
