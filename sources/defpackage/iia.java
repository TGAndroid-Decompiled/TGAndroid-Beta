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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public abstract class iia extends FrameLayout implements r18, c6c {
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
    public mha K;
    public final ArrayList K0;
    public boolean K1;
    public gia L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public lga N1;
    public final HashSet O;
    public final ArrayList O0;
    public ka7 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public rha S;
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
    public qhb V1;
    public final ArrayList W;
    public rha W0;
    public final lga W1;
    public boolean X0;
    public final lga X1;
    public float Y0;
    public yha Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public rm a1;
    public ValueAnimator a2;
    public int b;
    public iha b0;
    public xga b1;
    public final ro b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final f6c d1;
    public Integer d2;
    public int e;
    public final cha e0;
    public float e1;
    public int f;
    public final ea1 f0;
    public float f1;
    public final t44[] g0;
    public final e g1;
    public int h;
    public t44 h0;
    public final byte h1;
    public final aha i0;
    public final gha i1;
    public final zga j0;
    public int j1;
    public final d79 k0;
    public boolean k1;
    public final fha l0;
    public boolean l1;
    public final vga m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final gfa o0;
    public PorterDuffColorFilter o1;
    public final xf0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final q92 r0;
    public int r1;
    public int s;
    public final View s0;
    public pm s1;
    public final hha t0;
    public Rect t1;
    public final sha u0;
    public View u1;
    public final wga v0;
    public float v1;
    public int w;
    public final f87 w0;
    public rha w1;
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

    public iia(e eVar, Context context, boolean z, Integer num, int i, boolean z2, f6c f6cVar, int i2, int i3) {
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
        this.c0 = ztc.w0;
        this.g0 = new t44[2];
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
        this.W1 = new lga(this, (byte) 3);
        this.X1 = new lga(this, (byte) 4);
        this.b2 = new ro((int[]) null);
        this.c2 = new Paint();
        this.d1 = f6cVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences e1 = ep7.e1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = e1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == j6c.u0(j6c.p6, f6cVar);
        paint.setColor(j6c.u0(j6c.c6, f6cVar));
        paint2.setColor(lq2.o(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(dff.b(num.intValue(), cm.M(26.0f), cm.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > cm.M(170.0f);
        setFocusableInTouchMode(true);
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
            setOnTouchListener(new c7(this, (byte) 14));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(2131232755).mutate();
            m7c.x(this, mutate, j6c.A8, f6cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, zdf.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / cm.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        ea1 ea1Var = new ea1(this, context, f6cVar, (byte) 16);
        this.f0 = ea1Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        cha chaVar = new cha(this, context, z7, z7, f6cVar, num5);
        Integer num6 = num5;
        f6c f6cVar2 = f6cVar;
        this.e0 = chaVar;
        if (!z7) {
            chaVar.setOutlineProvider(new dha(this, num6));
            chaVar.setClipToOutline(true);
            if (z7) {
                chaVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            chaVar.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        }
        chaVar.addView(ea1Var, zdf.c(-1.0f, -1));
        addView(chaVar, zdf.d(-1, -1.0f, 119, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            q92 q92Var = new q92(context, (byte) 24);
            this.r0 = q92Var;
            Drawable drawable = getResources().getDrawable(2131232756);
            m7c.x(this, drawable, j6c.A8, f6cVar2, PorterDuff.Mode.MULTIPLY);
            q92Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / cm.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(q92Var, zdf.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            f6c f6cVar3 = f6cVar2;
            int i11 = i6;
            eha ehaVar = new eha(this, context, f6cVar3, z4, z5, i11, z8 ? new ay9(this, eVar, (byte) 27) : null, i7, i);
            q44 q44Var = ehaVar.y;
            if (q44Var != null) {
                q44Var.setOnLongClickListener(new au(this, (byte) 16));
            }
            ehaVar.a0 = false;
            if (i11 == 4) {
                ehaVar.setAnimatedEmojiCacheType(13);
            } else {
                ehaVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            ehaVar.R = num8 == null;
            ehaVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(ehaVar, zdf.c(36.0f, -1));
            }
            this.g0[i10] = ehaVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            f6cVar2 = f6cVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        f6c f6cVar4 = f6cVar2;
        int i12 = i6;
        int i13 = i5;
        t44[] t44VarArr = this.g0;
        this.h0 = t44VarArr[0];
        t44VarArr[1].setVisibility(8);
        aha ahaVar = new aha(context, num9, (byte) 1);
        this.i0 = ahaVar;
        m7c.h(j6c.X6, f6cVar4, ahaVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(ahaVar, zdf.d(-1, 1.0f / cm.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        cm.W3(ahaVar, true, f, true, false);
        fha fhaVar = new fha(this, context, i12);
        this.l0 = fhaVar;
        ?? pg3Var = new pg3();
        this.i1 = pg3Var;
        pg3Var.c = (short) 220;
        pg3Var.e = (short) 260;
        pg3Var.f = (short) 160;
        pg3Var.g = (short) 160;
        pg3Var.m = false;
        i83 i83Var = i83.h;
        pg3Var.i = i83Var;
        pg3Var.C = false;
        fhaVar.setItemAnimator(pg3Var);
        float f5 = f;
        fhaVar.setPadding(cm.M(5.0f), cm.M(2.0f), cm.M(5.0f), cm.M(38.0f));
        hha hhaVar = new hha(this);
        this.t0 = hhaVar;
        fhaVar.setAdapter(hhaVar);
        wga wgaVar = new wga(this, (byte) 1);
        this.v0 = wgaVar;
        fhaVar.setLayoutManager(wgaVar);
        wgaVar.O = new uga(this, (byte) 0);
        d79 d79Var = new d79(context, (byte) 5);
        this.k0 = d79Var;
        gfa gfaVar = new gfa(this, context);
        this.o0 = gfaVar;
        gfaVar.addView(fhaVar, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        d79Var.addView(gfaVar, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        vga vgaVar = new vga(this, context);
        this.m0 = vgaVar;
        if (vgaVar.getItemAnimator() != null) {
            num2 = num9;
            vgaVar.getItemAnimator().n(180L);
            vgaVar.getItemAnimator().i = i83Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(on6.M0(2131747822, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(on6.M0(2131747823, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(on6.M0(2131747784, null));
        } else if (i12 == i13) {
            textView.setText(on6.M0(2131747824, null));
        } else {
            textView.setText(on6.M0(2131747813, null));
        }
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, j6c.xf, f6cVar4);
        xf0 xf0Var = new xf0(context);
        this.p0 = xf0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(xf0Var, zdf.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        d79Var.addView(frameLayout, zdf.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        vgaVar.setPadding(cm.M(5.0f), cm.M(54.0f), cm.M(5.0f), cm.M(38.0f));
        sha shaVar = new sha(this);
        this.u0 = shaVar;
        vgaVar.setAdapter(shaVar);
        wga wgaVar2 = new wga(this, (byte) 0);
        vgaVar.setLayoutManager(wgaVar2);
        wgaVar2.O = new uga(this, (byte) 1);
        vgaVar.setVisibility(8);
        d79Var.addView(vgaVar, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(d79Var, zdf.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / cm.p) + 36.0f, 0.0f, 0.0f));
        f87 f87Var = new f87(fhaVar, wgaVar);
        this.w0 = f87Var;
        f87Var.i = new w14(this, (byte) 3);
        f87Var.h = new mga(this);
        yga ygaVar = new yga(this, i12, context, f6cVar4, num);
        fhaVar.a1 = ygaVar;
        m35 m35Var = (m35) fhaVar.O1.a;
        m35Var.t = true;
        m35Var.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        vgaVar.a1 = ygaVar;
        m35 m35Var2 = (m35) vgaVar.O1.a;
        m35Var2.t = true;
        m35Var2.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        lca lcaVar = new lca(this, i12, (byte) 1);
        fhaVar.setOnItemClickListener(lcaVar);
        vgaVar.setOnItemClickListener(lcaVar);
        zga zgaVar = new zga(this, context, z2);
        this.j0 = zgaVar;
        zgaVar.setTranslationY(-cm.M(52.0f));
        zgaVar.setVisibility(4);
        d79Var.addView(zgaVar, zdf.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        aha ahaVar2 = new aha(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(2131231236);
        int i14 = j6c.A8;
        i7c K = m7c.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.k(ahaVar2, drawable2, K.a, -1, 2, K.d, f6cVar, mode);
        ahaVar2.setBackground(drawable2);
        ahaVar2.setAlpha(0.0f);
        this.e0.addView(ahaVar2, zdf.d(-1, 20.0f, 55, 0.0f, (f5 / cm.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(2131231233);
        m7c.x(this, drawable3, i14, f6cVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, zdf.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, zdf.c(-1.0f, -1));
        int i15 = this.c0;
        l47.d0(i15);
        l47.d0(i15).D(5);
        if (i12 == i13) {
            ep7.s1(this.c0).E0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            l47.d0(i15).C();
        } else if (i12 == 9 || i12 == 10) {
            if (ep7.s1(i15).d4.getBoolean("resetemojipacks", true)) {
                l47.d0(i15).c1(5, false, false);
                ep7.s1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            l47.d0(i15).N(2, false);
            l47.d0(i15).a1();
            l47.d0(i15).n0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
        } else if (i12 == 0 || i12 == 12) {
            l47.d0(i15).N(0, true);
            l47.d0(i15).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        } else if (i12 == 3) {
            l47.d0(i15).x();
        } else if (i12 == 4) {
            l47.d0(i15).Y0(false, true, false, 0);
            l47.d0(i15).D(0);
        }
        this.Z0.l0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            o03 o03Var = py5.z().p;
            if (((CountDownLatch) o03Var.c) == null) {
                z3 = true;
                o03Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            vt5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, xf0 xf0Var) {
        List list;
        qy5 b;
        String str;
        if (xf0Var != null) {
            ArrayList arrayList = new ArrayList(l47.d0(i).w0[1]);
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
                if ((arrayList.get(i2) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(ug7.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(l47.d0(i).t0(5));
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
                            if (document3 != null && list.contains(ug7.V(document3, null, null))) {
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
                oyb d = av3.d(document.thumbs, j6c.g6, 0.2f, false);
                TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = qy5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && ug7.P2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = qy5.b(document);
                    str = "36_36";
                }
                xf0Var.setLayerNum(7);
                xf0Var.setRoundRadius(cm.M(4.0f));
                xf0Var.k(b, str, qy5.c(x, document), "36_36", d, document);
            }
        }
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return rm.f();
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
                e = y40.e(a.b, 2131232376);
                this.n1 = e;
            } else {
                e = y40.e(a.b, 2131232147);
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
        String c = m14.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(m14.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            l47.d0(i);
            zArr[i] = true;
            l47.d0(i).D(5);
            l47.d0(i).N(0, true);
            l47.d0(i).C();
            l47.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            l47.d0(i).R();
            l47.d0(i).x();
            lkb.J3.c(i, 1, new pl3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(rm rmVar) {
        rm rmVar2;
        if (this.M && (rmVar2 = this.a1) != rmVar) {
            if (rmVar2 != null) {
                rmVar2.o(this);
            }
            this.a1 = rmVar;
            if (rmVar != null) {
                rmVar.setColorFilter(this.o1);
                this.a1.b(this);
            }
        }
    }

    public final void A(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iia.A(boolean, boolean, boolean):void");
    }

    public final void B() {
        zga zgaVar = this.j0;
        if (zgaVar == null) {
            return;
        }
        if (this.D1) {
            zgaVar.clearAnimation();
            zgaVar.setVisibility(0);
            zgaVar.animate().translationY(0.0f).start();
            return;
        }
        fha fhaVar = this.l0;
        if (fhaVar.getChildCount() > 0) {
            View childAt = fhaVar.getChildAt(0);
            if (RecyclerView.U(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                zgaVar.setVisibility(0);
                zgaVar.setTranslationY(childAt.getY());
                return;
            }
            zgaVar.setTranslationY(-cm.M(52.0f));
            return;
        }
        zgaVar.setTranslationY(-cm.M(52.0f));
    }

    public final void D(float f) {
        int i;
        int i2 = -1;
        View view = this.q0;
        if (view != null) {
            float interpolation = i83.g.getInterpolation(dff.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (l()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        q92 q92Var = this.r0;
        if (q92Var != null) {
            float a = dff.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            q92Var.setAlpha(a);
            q92Var.setScaleX(a);
            if (!l()) {
                i2 = 1;
            }
            q92Var.setScaleY(a * i2);
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = dff.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = dff.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = dff.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = dff.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        i83 i83Var = i83.h;
        float interpolation2 = i83Var.getInterpolation(a2);
        float interpolation3 = i83Var.getInterpolation(a3);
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
        cha chaVar = this.e0;
        chaVar.setTranslationY(cm.M(-5.0f) * f5);
        if (q92Var != null) {
            q92Var.setTranslationY(cm.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        chaVar.invalidateOutline();
        if (q92Var != null) {
            q92Var.setAlpha(a5);
        }
        aha ahaVar = this.i0;
        ahaVar.setAlpha(a5);
        ahaVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = ahaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(chaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(chaVar.getHeight(), 2.0d) + Math.pow(chaVar.getWidth() - pivotX, 2.0d)));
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
            float s = cm.s(a4, (float) Math.sqrt(y40.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            fha fhaVar = this.l0;
            if (i3 < fhaVar.getChildCount()) {
                View childAt2 = fhaVar.getChildAt(i3);
                if (childAt2 instanceof rha) {
                    rha rhaVar = (rha) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (l()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = cm.s(a4, (float) Math.sqrt(y40.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    rhaVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.o0.invalidate();
                fhaVar.invalidate();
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
        int i3 = v18.z0;
        lga lgaVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                cm.r(lgaVar);
                cm.f3(lgaVar);
            }
        } else if (i == v18.C0) {
            cm.r(lgaVar);
            cm.f3(lgaVar);
        } else if (i == v18.E1) {
            cm.r(lgaVar);
            cm.f3(lgaVar);
        } else if (i == v18.D0) {
            cm.r(lgaVar);
            cm.f3(lgaVar);
        } else if (i == v18.n4) {
            ao0 ao0Var = new ao0((byte) 12);
            fha fhaVar = this.l0;
            cm.e0(fhaVar, ao0Var);
            if (fhaVar != null) {
                fhaVar.invalidate();
            }
        } else if (i == v18.J3 && ((Long) objArr[0]).longValue() == ztc.h(this.c0).e()) {
            cm.r(lgaVar);
            cm.f3(lgaVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        pm pmVar = this.s1;
        if (pmVar != null && (num = this.c1) != null) {
            Rect bounds = pmVar.getBounds();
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
                measuredHeight = cm.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (cm.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            pm pmVar2 = this.s1;
            Rect rect = this.t1;
            int i2 = rect.left;
            Rect rect2 = this.t1;
            pmVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            pm pmVar3 = this.s1;
            pmVar3.w = alpha;
            pmVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        rha rhaVar = this.w1;
        if (rhaVar != null && this.x1 != null && rhaVar.H != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.w1.H.setAlpha((int) (this.v1 * 255.0f));
            this.w1.H.setBounds(this.x1);
            this.w1.H.setColorFilter(new PorterDuffColorFilter(lq2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            wz8.t(animate, f, 200L);
        }
    }

    public final void g(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iia.g(int, android.view.View):void");
    }

    public qhb getCollectionParticles() {
        qhb qhbVar = this.V1;
        if (qhbVar == null) {
            qhb qhbVar2 = new qhb(1, 8);
            this.V1 = qhbVar2;
            return qhbVar2;
        }
        return qhbVar;
    }

    public long getDialogId() {
        return ztc.h(this.c0).e();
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
            String k = y40.k(sb, str, "usehint");
            int i2 = ep7.e1().getInt(k, 0);
            if (i2 <= 3) {
                ep7.e1().edit().putInt(k, i2 + 1).apply();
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

    public final void m(android.view.View r14, defpackage.cn r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iia.m(android.view.View, cn):void");
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        v18.f(i).b(this, v18.C0);
        v18.f(i).b(this, v18.z0);
        v18.f(i).b(this, v18.E1);
        v18.f(i).b(this, v18.D0);
        v18.e().b(this, v18.n4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            v18.f(i).b(this, v18.J3);
        }
        pm pmVar = this.s1;
        if (pmVar != null) {
            pmVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        v18.f(i).n(this, v18.C0);
        v18.f(i).n(this, v18.z0);
        v18.f(i).n(this, v18.E1);
        v18.f(i).n(this, v18.D0);
        v18.e().n(this, v18.n4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            v18.f(i).n(this, v18.J3);
        }
        pm pmVar = this.s1;
        if (pmVar != null) {
            pmVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / cm.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = cm.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(cm.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(cm.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (cm.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void q(yha yhaVar) {
        Integer num = this.d2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) h2.get(num);
        }
        this.Y1 = yhaVar;
        boolean z = this.U0;
        fha fhaVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < fhaVar.getChildCount(); i++) {
                View childAt = fhaVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new kga(this, (byte) 0));
            this.Z1.addListener(new t79(this, (byte) 16));
            lga lgaVar = new lga(this, (byte) 0);
            vt5.f = true;
            vt5.e = true;
            vt5.g = false;
            if (vt5.d) {
                vt5.d = false;
            }
            vt5.c = lgaVar;
            v18.e().k(v18.l1, 512);
            this.b2.d();
            this.Z1.setDuration(800L);
            fhaVar.setLayerType(2, null);
            this.j0.setLayerType(2, null);
            this.i0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            q92 q92Var = this.r0;
            if (q92Var != null) {
                q92Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(iha ihaVar) {
        this.b0 = ihaVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        ea1 ea1Var = this.f0;
        if (!z) {
            ea1Var.setVisibility(8);
        } else {
            ea1Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            if (!z) {
                cm.e0(this.l0, new ao0((byte) 25));
                int i = 0;
                while (true) {
                    int childCount = this.h0.b.getChildCount();
                    t44 t44Var = this.h0;
                    if (i < childCount) {
                        View childAt = t44Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        t44Var.b.invalidate();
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
        rha rhaVar = this.S;
        if (rhaVar != null) {
            rhaVar.f.f0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(gia giaVar) {
        this.L = giaVar;
    }

    public void setRecentReactions(List<vk9> list) {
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
        fha fhaVar = this.l0;
        if (fhaVar != null) {
            for (int i = 0; i < fhaVar.getChildCount(); i++) {
                if (fhaVar.getChildAt(i) instanceof rha) {
                    rha rhaVar = (rha) fhaVar.getChildAt(i);
                    cn cnVar = rhaVar.e;
                    if (cnVar != null) {
                        rhaVar.d(hashSet.contains(Long.valueOf(cnVar.getDocumentId())), true);
                    } else {
                        rhaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            fhaVar.invalidate();
        }
    }

    public void setSelectedReaction(vk9 vk9Var) {
        this.N.clear();
        this.N.add(vk9Var);
        fha fhaVar = this.l0;
        if (fhaVar != null) {
            for (int i = 0; i < fhaVar.getChildCount(); i++) {
                if (fhaVar.getChildAt(i) instanceof rha) {
                    rha rhaVar = (rha) fhaVar.getChildAt(i);
                    rhaVar.d(this.N.contains(rhaVar.x), true);
                }
            }
            fhaVar.invalidate();
        }
        vga vgaVar = this.m0;
        if (vgaVar != null) {
            for (int i2 = 0; i2 < vgaVar.getChildCount(); i2++) {
                if (vgaVar.getChildAt(i2) instanceof rha) {
                    rha rhaVar2 = (rha) vgaVar.getChildAt(i2);
                    rhaVar2.d(this.N.contains(rhaVar2.x), true);
                }
            }
            vgaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(vk9.b(str));
        }
        fha fhaVar = this.l0;
        if (fhaVar != null) {
            for (int i2 = 0; i2 < fhaVar.getChildCount(); i2++) {
                if (fhaVar.getChildAt(i2) instanceof rha) {
                    rha rhaVar = (rha) fhaVar.getChildAt(i2);
                    rhaVar.d(this.N.contains(rhaVar.x), true);
                }
            }
            fhaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        int i3;
        wga wgaVar = this.v0;
        View m = wgaVar.m(i);
        int K0 = wgaVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !hwa.c()) {
            if (wgaVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            f87 f87Var = this.w0;
            f87Var.b = i3;
            f87Var.d(i, i2, false, false);
            return;
        }
        x14 x14Var = new x14((byte) 4, this.l0.getContext(), this);
        x14Var.a = i;
        x14Var.p = i2;
        wgaVar.v0(x14Var);
    }

    public final void u(String str, boolean z, boolean z2) {
        long j;
        lga lgaVar = this.N1;
        if (lgaVar != null) {
            cm.r(lgaVar);
            this.N1 = null;
        }
        ka7 ka7Var = this.O1;
        if (ka7Var != null) {
            cm.r(ka7Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        sha shaVar = this.u0;
        zga zgaVar = this.j0;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (zgaVar != null) {
                zgaVar.d(true);
                zgaVar.c(false);
            }
            shaVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (zgaVar != null) {
                zgaVar.f.b(2);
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
                shaVar.E(false);
            } else if (!str.equals(this.E1)) {
                lga lgaVar2 = new lga(this, (byte) 1);
                this.N1 = lgaVar2;
                cm.g3(lgaVar2, 120L);
            }
            this.E1 = str;
            String[] G0 = cm.G0();
            if (!Arrays.equals(G0, f2)) {
                l47.d0(this.c0).O(G0, false);
            }
            f2 = G0;
            ka7 ka7Var2 = new ka7(this, str, z, z4, G0, (byte) 4);
            this.O1 = ka7Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            cm.g3(ka7Var2, j);
            if (zgaVar != null) {
                zgaVar.f.b(2);
                zgaVar.c(z);
            }
        }
        B();
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = j6c.u0(j6c.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(lq2.o(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            rm rmVar = this.a1;
            if (rmVar != null) {
                rmVar.setColorFilter(porterDuffColorFilter);
            }
            fha fhaVar = this.l0;
            if (fhaVar != null) {
                fhaVar.invalidate();
            }
            vga vgaVar = this.m0;
            if (vgaVar != null) {
                vgaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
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
        ofFloat.addUpdateListener(new kga(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(i83.f);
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
        fha fhaVar = this.l0;
        if (fhaVar != null) {
            for (int i = 0; i < fhaVar.getChildCount(); i++) {
                if (fhaVar.getChildAt(i) instanceof rha) {
                    rha rhaVar = (rha) fhaVar.getChildAt(i);
                    cn cnVar = rhaVar.e;
                    if (cnVar != null && cnVar.getDocumentId() == l.longValue()) {
                        rhaVar.e(z2, z);
                    } else {
                        TLRPC.Document document = rhaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            rhaVar.e(z2, z);
                        }
                    }
                }
            }
            fhaVar.invalidate();
        }
    }

    public final void x(pm pmVar, View view) {
        int i;
        Integer num;
        if (pmVar != null && (num = pmVar.J) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.r1 = i;
        this.s1 = pmVar;
        this.u1 = view;
        if (this.M && pmVar != null) {
            pmVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        float f;
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        fha fhaVar = this.l0;
        fhaVar.setVisibility(0);
        vga vgaVar = this.m0;
        vgaVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new oga(this, z, (byte) 0));
        this.J1.addListener(new bha(this, z, (byte) 0));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(i83.h);
        this.J1.start();
        ViewPropertyAnimator animate = ((View) fhaVar.getParent()).animate();
        if (this.K1 && z2) {
            f = -cm.M(36.0f);
        } else {
            f = 0.0f;
        }
        wz8.u(animate.translationY(f).setUpdateListener(new kga(this, (byte) 2)), i83.f, 160L);
        if (this.K1 && z2) {
            vgaVar.setPadding(cm.M(5.0f), cm.M(54.0f), cm.M(5.0f), cm.M(38.0f));
        } else {
            vgaVar.setPadding(cm.M(5.0f), cm.M(54.0f), cm.M(5.0f), cm.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        fha fhaVar = this.l0;
        if (fhaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < fhaVar.getChildCount(); i2++) {
                if (fhaVar.getChildAt(i2) instanceof rha) {
                    rha rhaVar = (rha) fhaVar.getChildAt(i2);
                    cn cnVar = rhaVar.e;
                    if (cnVar != null && cnVar.getDocumentId() == l.longValue()) {
                        rhaVar.f();
                    } else {
                        TLRPC.Document document = rhaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            rhaVar.f();
                        }
                    }
                    z = true;
                }
            }
            fhaVar.invalidate();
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
                hha hhaVar = this.t0;
                if (hhaVar != null) {
                    hhaVar.g(i);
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

    public void setOnRecentClearedListener(hia hiaVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void p(rha rhaVar, vk9 vk9Var) {
    }

    public void setSelectedReactions(HashSet<vk9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((vk9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((vk9) arrayList.get(i)).g));
            }
        }
    }

    public iia(e eVar, Context context, boolean z, Integer num, int i, boolean z2, f6c f6cVar, int i2) {
        this(eVar, context, z, num, i, z2, f6cVar, i2, j6c.u0(j6c.p6, f6cVar));
    }

    public iia(e eVar, Context context, boolean z, Integer num, int i, f6c f6cVar) {
        this(eVar, context, z, num, i, true, f6cVar, 16);
    }
}
