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
public abstract class qba extends FrameLayout implements ax7, rle {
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
    public vaa K;
    public final ArrayList K0;
    public boolean K1;
    public oba L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public t9a N1;
    public final HashSet O;
    public final ArrayList O0;
    public a67 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public aba S;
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
    public w9b V1;
    public final ArrayList W;
    public aba W0;
    public final t9a W1;
    public boolean X0;
    public final t9a X1;
    public float Y0;
    public gba Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public cn a1;
    public ValueAnimator a2;
    public int b;
    public raa b0;
    public gaa b1;
    public final cp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final ule d1;
    public Integer d2;
    public int e;
    public final laa e0;
    public float e1;
    public int f;
    public final u91 f0;
    public float f1;
    public final r24[] g0;
    public final e g1;
    public int h;
    public r24 h0;
    public final byte h1;
    public final jaa i0;
    public final paa i1;
    public final iaa j0;
    public int j1;
    public final sn8 k0;
    public boolean k1;
    public final oaa l0;
    public boolean l1;
    public final eaa m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final daa o0;
    public PorterDuffColorFilter o1;
    public final cg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final h82 r0;
    public int r1;
    public int s;
    public final View s0;
    public an s1;
    public final qaa t0;
    public Rect t1;
    public final bba u0;
    public View u1;
    public final faa v0;
    public float v1;
    public int w;
    public final t37 w0;
    public aba w1;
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

    public qba(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ule uleVar, int i2, int i3) {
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
        this.c0 = t9f.w0;
        this.g0 = new r24[2];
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
        this.W1 = new t9a(this, (byte) 3);
        this.X1 = new t9a(this, (byte) 4);
        this.b2 = new cp((int[]) null);
        this.c2 = new Paint();
        this.d1 = uleVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = mk7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == yle.u0(yle.p6, uleVar);
        paint.setColor(yle.u0(yle.c6, uleVar));
        paint2.setColor(so2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(mvh.b(num.intValue(), nm.M(26.0f), nm.M(292.0f)));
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
            ane.x(this, mutate, yle.A8, uleVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, euh.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / nm.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        u91 u91Var = new u91(this, context, uleVar, (byte) 17);
        this.f0 = u91Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        laa laaVar = new laa(this, context, z7, z7, uleVar, num5);
        Integer num6 = num5;
        ule uleVar2 = uleVar;
        this.e0 = laaVar;
        if (!z7) {
            laaVar.setOutlineProvider(new maa(this, num6));
            laaVar.setClipToOutline(true);
            if (z7) {
                laaVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            laaVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        }
        laaVar.addView(u91Var, euh.c(-1.0f, -1));
        addView(laaVar, euh.d(-1, -1.0f, 119, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            h82 h82Var = new h82(context, (byte) 25);
            this.r0 = h82Var;
            Drawable drawable = getResources().getDrawable(2131232757);
            ane.x(this, drawable, yle.A8, uleVar2, PorterDuff.Mode.MULTIPLY);
            h82Var.setBackground(drawable);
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
            addView(h82Var, euh.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            ule uleVar3 = uleVar2;
            int i11 = i6;
            naa naaVar = new naa(this, context, uleVar3, z4, z5, i11, z8 ? new t8a(this, eVar, (byte) 1) : null, i7, i);
            o24 o24Var = naaVar.y;
            if (o24Var != null) {
                o24Var.setOnLongClickListener(new ku(this, (byte) 16));
            }
            naaVar.a0 = false;
            if (i11 == 4) {
                naaVar.setAnimatedEmojiCacheType(13);
            } else {
                naaVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            naaVar.R = num8 == null;
            naaVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(naaVar, euh.c(36.0f, -1));
            }
            this.g0[i10] = naaVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            uleVar2 = uleVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        ule uleVar4 = uleVar2;
        int i12 = i6;
        int i13 = i5;
        r24[] r24VarArr = this.g0;
        this.h0 = r24VarArr[0];
        r24VarArr[1].setVisibility(8);
        jaa jaaVar = new jaa(context, num9, (byte) 1);
        this.i0 = jaaVar;
        ane.h(yle.X6, uleVar4, jaaVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(jaaVar, euh.d(-1, 1.0f / nm.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        nm.Y3(jaaVar, true, f, true, false);
        oaa oaaVar = new oaa(this, context, i12);
        this.l0 = oaaVar;
        ?? re3Var = new re3();
        this.i1 = re3Var;
        re3Var.c = (short) 220;
        re3Var.e = (short) 260;
        re3Var.f = (short) 160;
        re3Var.g = (short) 160;
        re3Var.m = false;
        i63 i63Var = i63.h;
        re3Var.i = i63Var;
        re3Var.C = false;
        oaaVar.setItemAnimator(re3Var);
        float f5 = f;
        oaaVar.setPadding(nm.M(5.0f), nm.M(2.0f), nm.M(5.0f), nm.M(38.0f));
        qaa qaaVar = new qaa(this);
        this.t0 = qaaVar;
        oaaVar.setAdapter(qaaVar);
        faa faaVar = new faa(this, (byte) 1);
        this.v0 = faaVar;
        oaaVar.setLayoutManager(faaVar);
        faaVar.O = new caa(this, (byte) 0);
        sn8 sn8Var = new sn8(context, (byte) 10);
        this.k0 = sn8Var;
        daa daaVar = new daa(this, context);
        this.o0 = daaVar;
        daaVar.addView(oaaVar, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        sn8Var.addView(daaVar, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        eaa eaaVar = new eaa(this, context);
        this.m0 = eaaVar;
        if (eaaVar.getItemAnimator() != null) {
            num2 = num9;
            eaaVar.getItemAnimator().n(180L);
            eaaVar.getItemAnimator().i = i63Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(fj6.M0(2131747748, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(fj6.M0(2131747749, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(fj6.M0(2131747710, null));
        } else if (i12 == i13) {
            textView.setText(fj6.M0(2131747750, null));
        } else {
            textView.setText(fj6.M0(2131747739, null));
        }
        textView.setTextSize(1, 14.0f);
        ane.X(textView, yle.xf, uleVar4);
        cg0 cg0Var = new cg0(context);
        this.p0 = cg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(cg0Var, euh.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, euh.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        sn8Var.addView(frameLayout, euh.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        eaaVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        bba bbaVar = new bba(this);
        this.u0 = bbaVar;
        eaaVar.setAdapter(bbaVar);
        faa faaVar2 = new faa(this, (byte) 0);
        eaaVar.setLayoutManager(faaVar2);
        faaVar2.O = new caa(this, (byte) 1);
        eaaVar.setVisibility(8);
        sn8Var.addView(eaaVar, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(sn8Var, euh.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / nm.p) + 36.0f, 0.0f, 0.0f));
        t37 t37Var = new t37(oaaVar, faaVar);
        this.w0 = t37Var;
        t37Var.i = new yz3(this, (byte) 4);
        t37Var.h = new u9a(this);
        haa haaVar = new haa(this, i12, context, uleVar4, num);
        oaaVar.a1 = haaVar;
        l05 l05Var = (l05) oaaVar.O1.b;
        l05Var.t = true;
        l05Var.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        eaaVar.a1 = haaVar;
        l05 l05Var2 = (l05) eaaVar.O1.b;
        l05Var2.t = true;
        l05Var2.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        u5a u5aVar = new u5a(this, i12, (byte) 1);
        oaaVar.setOnItemClickListener(u5aVar);
        eaaVar.setOnItemClickListener(u5aVar);
        iaa iaaVar = new iaa(this, context, z2);
        this.j0 = iaaVar;
        iaaVar.setTranslationY(-nm.M(52.0f));
        iaaVar.setVisibility(4);
        sn8Var.addView(iaaVar, euh.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        jaa jaaVar2 = new jaa(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(2131231237);
        int i14 = yle.A8;
        wme K = ane.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.k(jaaVar2, drawable2, K.a, -1, 2, K.d, uleVar, mode);
        jaaVar2.setBackground(drawable2);
        jaaVar2.setAlpha(0.0f);
        this.e0.addView(jaaVar2, euh.d(-1, 20.0f, 55, 0.0f, (f5 / nm.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(2131231234);
        ane.x(this, drawable3, i14, uleVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, euh.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, euh.c(-1.0f, -1));
        int i15 = this.c0;
        zz6.e0(i15);
        zz6.e0(i15).E(5);
        if (i12 == i13) {
            mk7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            zz6.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (mk7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                zz6.e0(i15).d1(5, false, false);
                mk7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            zz6.e0(i15).O(2, false);
            zz6.e0(i15).b1();
            zz6.e0(i15).o0(new TLObject(), false);
        } else if (i12 == 0 || i12 == 12) {
            zz6.e0(i15).O(0, true);
            zz6.e0(i15).o0(new TLObject(), false);
        } else if (i12 == 3) {
            zz6.e0(i15).y();
        } else if (i12 == 4) {
            zz6.e0(i15).Z0(false, true, false, 0);
            zz6.e0(i15).E(0);
        }
        this.Z0.k0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            py2 py2Var = zt5.z().p;
            if (((CountDownLatch) py2Var.c) == null) {
                z3 = true;
                py2Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            gp5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, cg0 cg0Var) {
        List list;
        au5 b;
        String str;
        if (cg0Var != null) {
            ArrayList arrayList = new ArrayList(zz6.e0(i).w0[1]);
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
                if ((arrayList.get(i2) instanceof luc) && ((luc) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((luc) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(dc7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(zz6.e0(i).u0(5));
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
                            if (document3 != null && list.contains(dc7.W(document3, null, null))) {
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
                tqb d = bt3.d(document.thumbs, yle.g6, 0.2f, false);
                TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = au5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && dc7.W2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = au5.b(document);
                    str = "36_36";
                }
                cg0Var.setLayerNum(7);
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.k(b, str, au5.c(y, document), "36_36", d, document);
            }
        }
    }

    public static void c(qba qbaVar, cn cnVar) {
        qbaVar.setBigReactionAnimatedEmoji(cnVar);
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
        String c = oz3.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(oz3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            zz6.e0(i);
            zArr[i] = true;
            zz6.e0(i).E(5);
            zz6.e0(i).O(0, true);
            zz6.e0(i).D();
            zz6.e0(i).o0(new TLObject(), false);
            zz6.e0(i).S();
            zz6.e0(i).y();
            mcb.I3.c(i, 1, new pj3(i, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qba.A(boolean, boolean, boolean):void");
    }

    public final void B() {
        iaa iaaVar = this.j0;
        if (iaaVar == null) {
            return;
        }
        if (this.D1) {
            iaaVar.clearAnimation();
            iaaVar.setVisibility(0);
            iaaVar.animate().translationY(0.0f).start();
            return;
        }
        oaa oaaVar = this.l0;
        if (oaaVar.getChildCount() > 0) {
            View childAt = oaaVar.getChildAt(0);
            if (RecyclerView.U(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                iaaVar.setVisibility(0);
                iaaVar.setTranslationY(childAt.getY());
                return;
            }
            iaaVar.setTranslationY(-nm.M(52.0f));
            return;
        }
        iaaVar.setTranslationY(-nm.M(52.0f));
    }

    public final void D(float f) {
        int i;
        int i2 = -1;
        View view = this.q0;
        if (view != null) {
            float interpolation = i63.g.getInterpolation(mvh.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (l()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        h82 h82Var = this.r0;
        if (h82Var != null) {
            float a = mvh.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            h82Var.setAlpha(a);
            h82Var.setScaleX(a);
            if (!l()) {
                i2 = 1;
            }
            h82Var.setScaleY(a * i2);
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = mvh.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = mvh.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = mvh.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = mvh.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        i63 i63Var = i63.h;
        float interpolation2 = i63Var.getInterpolation(a2);
        float interpolation3 = i63Var.getInterpolation(a3);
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
        laa laaVar = this.e0;
        laaVar.setTranslationY(nm.M(-5.0f) * f5);
        if (h82Var != null) {
            h82Var.setTranslationY(nm.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        laaVar.invalidateOutline();
        if (h82Var != null) {
            h82Var.setAlpha(a5);
        }
        jaa jaaVar = this.i0;
        jaaVar.setAlpha(a5);
        jaaVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = jaaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(laaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(laaVar.getHeight(), 2.0d) + Math.pow(laaVar.getWidth() - pivotX, 2.0d)));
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
            oaa oaaVar = this.l0;
            if (i3 < oaaVar.getChildCount()) {
                View childAt2 = oaaVar.getChildAt(i3);
                if (childAt2 instanceof aba) {
                    aba abaVar = (aba) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (l()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = nm.s(a4, (float) Math.sqrt(h50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    abaVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.o0.invalidate();
                oaaVar.invalidate();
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
        int i3 = ex7.z0;
        t9a t9aVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                nm.r(t9aVar);
                nm.h3(t9aVar);
            }
        } else if (i == ex7.C0) {
            nm.r(t9aVar);
            nm.h3(t9aVar);
        } else if (i == ex7.E1) {
            nm.r(t9aVar);
            nm.h3(t9aVar);
        } else if (i == ex7.D0) {
            nm.r(t9aVar);
            nm.h3(t9aVar);
        } else if (i == ex7.r4) {
            ao0 ao0Var = new ao0((byte) 12);
            oaa oaaVar = this.l0;
            nm.e0(oaaVar, ao0Var);
            if (oaaVar != null) {
                oaaVar.invalidate();
            }
        } else if (i == ex7.M3 && ((Long) objArr[0]).longValue() == t9f.h(this.c0).e()) {
            nm.r(t9aVar);
            nm.h3(t9aVar);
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
        aba abaVar = this.w1;
        if (abaVar != null && this.x1 != null && abaVar.H != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.w1.H.setAlpha((int) (this.v1 * 255.0f));
            this.w1.H.setBounds(this.x1);
            this.w1.H.setColorFilter(new PorterDuffColorFilter(so2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            nu8.t(animate, f, 200L);
        }
    }

    public final void g(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qba.g(int, android.view.View):void");
    }

    public w9b getCollectionParticles() {
        w9b w9bVar = this.V1;
        if (w9bVar == null) {
            w9b w9bVar2 = new w9b(1, 8);
            this.V1 = w9bVar2;
            return w9bVar2;
        }
        return w9bVar;
    }

    public long getDialogId() {
        return t9f.h(this.c0).e();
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
            int i2 = mk7.g1().getInt(k, 0);
            if (i2 <= 3) {
                mk7.g1().edit().putInt(k, i2 + 1).apply();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qba.m(android.view.View, nn):void");
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        ex7.f(i).b(this, ex7.C0);
        ex7.f(i).b(this, ex7.z0);
        ex7.f(i).b(this, ex7.E1);
        ex7.f(i).b(this, ex7.D0);
        ex7.e().b(this, ex7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            ex7.f(i).b(this, ex7.M3);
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
        ex7.f(i).n(this, ex7.C0);
        ex7.f(i).n(this, ex7.z0);
        ex7.f(i).n(this, ex7.E1);
        ex7.f(i).n(this, ex7.D0);
        ex7.e().n(this, ex7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            ex7.f(i).n(this, ex7.M3);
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

    public final void q(gba gbaVar) {
        Integer num = this.d2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) h2.get(num);
        }
        this.Y1 = gbaVar;
        boolean z = this.U0;
        oaa oaaVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < oaaVar.getChildCount(); i++) {
                View childAt = oaaVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new s9a(this, (byte) 0));
            this.Z1.addListener(new by8(this, (byte) 20));
            t9a t9aVar = new t9a(this, (byte) 0);
            gp5.f = true;
            gp5.e = true;
            gp5.g = false;
            if (gp5.d) {
                gp5.d = false;
            }
            gp5.c = t9aVar;
            ex7.e().k(ex7.l1, 512);
            this.b2.d();
            this.Z1.setDuration(800L);
            oaaVar.setLayerType(2, null);
            this.j0.setLayerType(2, null);
            this.i0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            h82 h82Var = this.r0;
            if (h82Var != null) {
                h82Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(raa raaVar) {
        this.b0 = raaVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        u91 u91Var = this.f0;
        if (!z) {
            u91Var.setVisibility(8);
        } else {
            u91Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            if (!z) {
                nm.e0(this.l0, new ao0((byte) 26));
                int i = 0;
                while (true) {
                    int childCount = this.h0.b.getChildCount();
                    r24 r24Var = this.h0;
                    if (i < childCount) {
                        View childAt = r24Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        r24Var.b.invalidate();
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
        aba abaVar = this.S;
        if (abaVar != null) {
            abaVar.f.e0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(oba obaVar) {
        this.L = obaVar;
    }

    public void setRecentReactions(List<af9> list) {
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
        oaa oaaVar = this.l0;
        if (oaaVar != null) {
            for (int i = 0; i < oaaVar.getChildCount(); i++) {
                if (oaaVar.getChildAt(i) instanceof aba) {
                    aba abaVar = (aba) oaaVar.getChildAt(i);
                    nn nnVar = abaVar.e;
                    if (nnVar != null) {
                        abaVar.d(hashSet.contains(Long.valueOf(nnVar.getDocumentId())), true);
                    } else {
                        abaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            oaaVar.invalidate();
        }
    }

    public void setSelectedReaction(af9 af9Var) {
        this.N.clear();
        this.N.add(af9Var);
        oaa oaaVar = this.l0;
        if (oaaVar != null) {
            for (int i = 0; i < oaaVar.getChildCount(); i++) {
                if (oaaVar.getChildAt(i) instanceof aba) {
                    aba abaVar = (aba) oaaVar.getChildAt(i);
                    abaVar.d(this.N.contains(abaVar.x), true);
                }
            }
            oaaVar.invalidate();
        }
        eaa eaaVar = this.m0;
        if (eaaVar != null) {
            for (int i2 = 0; i2 < eaaVar.getChildCount(); i2++) {
                if (eaaVar.getChildAt(i2) instanceof aba) {
                    aba abaVar2 = (aba) eaaVar.getChildAt(i2);
                    abaVar2.d(this.N.contains(abaVar2.x), true);
                }
            }
            eaaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(af9.c(str));
        }
        oaa oaaVar = this.l0;
        if (oaaVar != null) {
            for (int i2 = 0; i2 < oaaVar.getChildCount(); i2++) {
                if (oaaVar.getChildAt(i2) instanceof aba) {
                    aba abaVar = (aba) oaaVar.getChildAt(i2);
                    abaVar.d(this.N.contains(abaVar.x), true);
                }
            }
            oaaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        int i3;
        faa faaVar = this.v0;
        View m = faaVar.m(i);
        int K0 = faaVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !apa.c()) {
            if (faaVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            t37 t37Var = this.w0;
            t37Var.b = i3;
            t37Var.d(i, i2, false, false);
            return;
        }
        zz3 zz3Var = new zz3((byte) 4, this.l0.getContext(), this);
        zz3Var.a = i;
        zz3Var.p = i2;
        faaVar.v0(zz3Var);
    }

    public final void u(String str, boolean z, boolean z2) {
        long j;
        t9a t9aVar = this.N1;
        if (t9aVar != null) {
            nm.r(t9aVar);
            this.N1 = null;
        }
        a67 a67Var = this.O1;
        if (a67Var != null) {
            nm.r(a67Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        bba bbaVar = this.u0;
        iaa iaaVar = this.j0;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (iaaVar != null) {
                iaaVar.d(true);
                iaaVar.c(false);
            }
            bbaVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (iaaVar != null) {
                iaaVar.f.b(2);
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
                bbaVar.E(false);
            } else if (!str.equals(this.E1)) {
                t9a t9aVar2 = new t9a(this, (byte) 1);
                this.N1 = t9aVar2;
                nm.i3(t9aVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = nm.H0();
            if (!Arrays.equals(H0, f2)) {
                zz6.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            a67 a67Var2 = new a67(this, str, z, z4, H0, (byte) 4);
            this.O1 = a67Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            nm.i3(a67Var2, j);
            if (iaaVar != null) {
                iaaVar.f.b(2);
                iaaVar.c(z);
            }
        }
        B();
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = yle.u0(yle.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(so2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            cn cnVar = this.a1;
            if (cnVar != null) {
                cnVar.setColorFilter(porterDuffColorFilter);
            }
            oaa oaaVar = this.l0;
            if (oaaVar != null) {
                oaaVar.invalidate();
            }
            eaa eaaVar = this.m0;
            if (eaaVar != null) {
                eaaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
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
        ofFloat.addUpdateListener(new s9a(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(i63.f);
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
        oaa oaaVar = this.l0;
        if (oaaVar != null) {
            for (int i = 0; i < oaaVar.getChildCount(); i++) {
                if (oaaVar.getChildAt(i) instanceof aba) {
                    aba abaVar = (aba) oaaVar.getChildAt(i);
                    nn nnVar = abaVar.e;
                    if (nnVar != null && nnVar.getDocumentId() == l.longValue()) {
                        abaVar.e(z2, z);
                    } else {
                        TLRPC.Document document = abaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            abaVar.e(z2, z);
                        }
                    }
                }
            }
            oaaVar.invalidate();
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
        oaa oaaVar = this.l0;
        oaaVar.setVisibility(0);
        eaa eaaVar = this.m0;
        eaaVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new w9a(this, z, (byte) 0));
        this.J1.addListener(new kaa(this, z, (byte) 0));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(i63.h);
        this.J1.start();
        ViewPropertyAnimator animate = ((View) oaaVar.getParent()).animate();
        if (this.K1 && z2) {
            f = -nm.M(36.0f);
        } else {
            f = 0.0f;
        }
        nu8.u(animate.translationY(f).setUpdateListener(new s9a(this, (byte) 2)), i63.f, 160L);
        if (this.K1 && z2) {
            eaaVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        } else {
            eaaVar.setPadding(nm.M(5.0f), nm.M(54.0f), nm.M(5.0f), nm.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        oaa oaaVar = this.l0;
        if (oaaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < oaaVar.getChildCount(); i2++) {
                if (oaaVar.getChildAt(i2) instanceof aba) {
                    aba abaVar = (aba) oaaVar.getChildAt(i2);
                    nn nnVar = abaVar.e;
                    if (nnVar != null && nnVar.getDocumentId() == l.longValue()) {
                        abaVar.f();
                    } else {
                        TLRPC.Document document = abaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            abaVar.f();
                        }
                    }
                    z = true;
                }
            }
            oaaVar.invalidate();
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
                qaa qaaVar = this.t0;
                if (qaaVar != null) {
                    qaaVar.g(i);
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

    public void setOnRecentClearedListener(pba pbaVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void p(aba abaVar, af9 af9Var) {
    }

    public void setSelectedReactions(HashSet<af9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((af9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((af9) arrayList.get(i)).g));
            }
        }
    }

    public qba(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ule uleVar, int i2) {
        this(eVar, context, z, num, i, z2, uleVar, i2, yle.u0(yle.p6, uleVar));
    }

    public qba(e eVar, Context context, boolean z, Integer num, int i, ule uleVar) {
        this(eVar, context, z, num, i, true, uleVar, 16);
    }
}
