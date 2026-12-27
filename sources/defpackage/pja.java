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
public abstract class pja extends FrameLayout implements a38, hrd {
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
    public uia K;
    public final ArrayList K0;
    public boolean K1;
    public nja L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public tha N1;
    public final HashSet O;
    public final ArrayList O0;
    public ob7 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public zia S;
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
    public hjb V1;
    public final ArrayList W;
    public zia W0;
    public final tha W1;
    public boolean X0;
    public final tha X1;
    public float Y0;
    public fja Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public pn a1;
    public ValueAnimator a2;
    public int b;
    public qia b0;
    public fia b1;
    public final pp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final krd d1;
    public Integer d2;
    public int e;
    public final kia e0;
    public float e1;
    public int f;
    public final ya1 f0;
    public float f1;
    public final u54[] g0;
    public final e g1;
    public int h;
    public u54 h0;
    public final byte h1;
    public final iia i0;
    public final oia i1;
    public final hia j0;
    public int j1;
    public final k79 k0;
    public boolean k1;
    public final nia l0;
    public boolean l1;
    public final dia m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final pga o0;
    public PorterDuffColorFilter o1;
    public final vg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final ga2 r0;
    public int r1;
    public int s;
    public final View s0;
    public nn s1;
    public final pia t0;
    public Rect t1;
    public final aja u0;
    public View u1;
    public final eia v0;
    public float v1;
    public int w;
    public final j97 w0;
    public zia w1;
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

    public pja(e eVar, Context context, boolean z, Integer num, int i, boolean z2, krd krdVar, int i2, int i3) {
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
        this.c0 = mfe.w0;
        this.g0 = new u54[2];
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
        this.W1 = new tha(this, (byte) 3);
        this.X1 = new tha(this, (byte) 4);
        this.b2 = new pp((int[]) null);
        this.c2 = new Paint();
        this.d1 = krdVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = kq7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == ord.u0(ord.p6, krdVar);
        paint.setColor(ord.u0(ord.c6, krdVar));
        paint2.setColor(gr2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(x0h.b(num.intValue(), an.M(26.0f), an.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > an.M(170.0f);
        setFocusableInTouchMode(true);
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            setOnTouchListener(new c7(this, (byte) 14));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(2131232756).mutate();
            qsd.x(this, mutate, ord.A8, krdVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, tzg.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / an.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        ya1 ya1Var = new ya1(this, context, krdVar, (byte) 16);
        this.f0 = ya1Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        kia kiaVar = new kia(this, context, z7, z7, krdVar, num5);
        Integer num6 = num5;
        krd krdVar2 = krdVar;
        this.e0 = kiaVar;
        if (!z7) {
            kiaVar.setOutlineProvider(new lia(this, num6));
            kiaVar.setClipToOutline(true);
            if (z7) {
                kiaVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            kiaVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        }
        kiaVar.addView(ya1Var, tzg.c(-1.0f, -1));
        addView(kiaVar, tzg.d(-1, -1.0f, 119, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            ga2 ga2Var = new ga2(context, (byte) 24);
            this.r0 = ga2Var;
            Drawable drawable = getResources().getDrawable(2131232757);
            qsd.x(this, drawable, ord.A8, krdVar2, PorterDuff.Mode.MULTIPLY);
            ga2Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / an.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(ga2Var, tzg.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            krd krdVar3 = krdVar2;
            int i11 = i6;
            mia miaVar = new mia(this, context, krdVar3, z4, z5, i11, z8 ? new wy9(this, eVar, (byte) 29) : null, i7, i);
            r54 r54Var = miaVar.y;
            if (r54Var != null) {
                r54Var.setOnLongClickListener(new yu(this, (byte) 16));
            }
            miaVar.a0 = false;
            if (i11 == 4) {
                miaVar.setAnimatedEmojiCacheType(13);
            } else {
                miaVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            miaVar.R = num8 == null;
            miaVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(miaVar, tzg.c(36.0f, -1));
            }
            this.g0[i10] = miaVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            krdVar2 = krdVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        krd krdVar4 = krdVar2;
        int i12 = i6;
        int i13 = i5;
        u54[] u54VarArr = this.g0;
        this.h0 = u54VarArr[0];
        u54VarArr[1].setVisibility(8);
        iia iiaVar = new iia(context, num9, (byte) 1);
        this.i0 = iiaVar;
        qsd.h(ord.X6, krdVar4, iiaVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(iiaVar, tzg.d(-1, 1.0f / an.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        an.Y3(iiaVar, true, f, true, false);
        nia niaVar = new nia(this, context, i12);
        this.l0 = niaVar;
        ?? lh3Var = new lh3();
        this.i1 = lh3Var;
        lh3Var.c = (short) 220;
        lh3Var.e = (short) 260;
        lh3Var.f = (short) 160;
        lh3Var.g = (short) 160;
        lh3Var.m = false;
        d93 d93Var = d93.h;
        lh3Var.i = d93Var;
        lh3Var.C = false;
        niaVar.setItemAnimator(lh3Var);
        float f5 = f;
        niaVar.setPadding(an.M(5.0f), an.M(2.0f), an.M(5.0f), an.M(38.0f));
        pia piaVar = new pia(this);
        this.t0 = piaVar;
        niaVar.setAdapter(piaVar);
        eia eiaVar = new eia(this, (byte) 1);
        this.v0 = eiaVar;
        niaVar.setLayoutManager(eiaVar);
        eiaVar.O = new cia(this, (byte) 0);
        k79 k79Var = new k79(context, (byte) 6);
        this.k0 = k79Var;
        pga pgaVar = new pga(this, context);
        this.o0 = pgaVar;
        pgaVar.addView(niaVar, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        k79Var.addView(pgaVar, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        dia diaVar = new dia(this, context);
        this.m0 = diaVar;
        if (diaVar.getItemAnimator() != null) {
            num2 = num9;
            diaVar.getItemAnimator().n(180L);
            diaVar.getItemAnimator().i = d93Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(qo6.M0(2131747781, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(qo6.M0(2131747782, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(qo6.M0(2131747743, null));
        } else if (i12 == i13) {
            textView.setText(qo6.M0(2131747783, null));
        } else {
            textView.setText(qo6.M0(2131747772, null));
        }
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.xf, krdVar4);
        vg0 vg0Var = new vg0(context);
        this.p0 = vg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(vg0Var, tzg.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        k79Var.addView(frameLayout, tzg.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        diaVar.setPadding(an.M(5.0f), an.M(54.0f), an.M(5.0f), an.M(38.0f));
        aja ajaVar = new aja(this);
        this.u0 = ajaVar;
        diaVar.setAdapter(ajaVar);
        eia eiaVar2 = new eia(this, (byte) 0);
        diaVar.setLayoutManager(eiaVar2);
        eiaVar2.O = new cia(this, (byte) 1);
        diaVar.setVisibility(8);
        k79Var.addView(diaVar, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(k79Var, tzg.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / an.p) + 36.0f, 0.0f, 0.0f));
        j97 j97Var = new j97(niaVar, eiaVar);
        this.w0 = j97Var;
        j97Var.i = new z24(this, (byte) 3);
        j97Var.h = new uha(this);
        gia giaVar = new gia(this, i12, context, krdVar4, num);
        niaVar.a1 = giaVar;
        l45 l45Var = (l45) niaVar.O1.b;
        l45Var.t = true;
        l45Var.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        diaVar.a1 = giaVar;
        l45 l45Var2 = (l45) diaVar.O1.b;
        l45Var2.t = true;
        l45Var2.u = ViewConfiguration.getLongPressTimeout() * 0.25f;
        sda sdaVar = new sda(this, i12, (byte) 1);
        niaVar.setOnItemClickListener(sdaVar);
        diaVar.setOnItemClickListener(sdaVar);
        hia hiaVar = new hia(this, context, z2);
        this.j0 = hiaVar;
        hiaVar.setTranslationY(-an.M(52.0f));
        hiaVar.setVisibility(4);
        k79Var.addView(hiaVar, tzg.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        iia iiaVar2 = new iia(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(2131231237);
        int i14 = ord.A8;
        msd K = qsd.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.k(iiaVar2, drawable2, K.a, -1, 2, K.d, krdVar, mode);
        iiaVar2.setBackground(drawable2);
        iiaVar2.setAlpha(0.0f);
        this.e0.addView(iiaVar2, tzg.d(-1, 20.0f, 55, 0.0f, (f5 / an.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(2131231234);
        qsd.x(this, drawable3, i14, krdVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, tzg.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, tzg.c(-1.0f, -1));
        int i15 = this.c0;
        q57.e0(i15);
        q57.e0(i15).E(5);
        if (i12 == i13) {
            kq7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            q57.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (kq7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                q57.e0(i15).d1(5, false, false);
                kq7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            q57.e0(i15).O(2, false);
            q57.e0(i15).b1();
            q57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
        } else if (i12 == 0 || i12 == 12) {
            q57.e0(i15).O(0, true);
            q57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        } else if (i12 == 3) {
            q57.e0(i15).y();
        } else if (i12 == 4) {
            q57.e0(i15).Z0(false, true, false, 0);
            q57.e0(i15).E(0);
        }
        this.Z0.l0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            i13 i13Var = nz5.z().p;
            if (((CountDownLatch) i13Var.c) == null) {
                z3 = true;
                i13Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            tu5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, vg0 vg0Var) {
        List list;
        oz5 b;
        String str;
        if (vg0Var != null) {
            ArrayList arrayList = new ArrayList(q57.e0(i).w0[1]);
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
                        if (document2 != null && list.contains(vh7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(q57.e0(i).u0(5));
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
                            if (document3 != null && list.contains(vh7.W(document3, null, null))) {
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
                j0c d = bw3.d(document.thumbs, ord.g6, 0.2f, false);
                TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = oz5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && vh7.U2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = oz5.b(document);
                    str = "36_36";
                }
                vg0Var.setLayerNum(7);
                vg0Var.setRoundRadius(an.M(4.0f));
                vg0Var.k(b, str, oz5.c(y, document), "36_36", d, document);
            }
        }
    }

    public static void c(pja pjaVar, pn pnVar) {
        pjaVar.setBigReactionAnimatedEmoji(pnVar);
    }

    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return pn.f();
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
                e = w50.e(a.b, 2131232377);
                this.n1 = e;
            } else {
                e = w50.e(a.b, 2131232148);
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
        String c = p24.c(str);
        int i = 0;
        while (true) {
            if (i < tL_messages_stickerSet.packs.size()) {
                if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(p24.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
            q57.e0(i);
            zArr[i] = true;
            q57.e0(i).E(5);
            q57.e0(i).O(0, true);
            q57.e0(i).D();
            q57.e0(i).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
            q57.e0(i).S();
            q57.e0(i).y();
            bmb.I3.c(i, 1, new mm3(i, (byte) 1));
        }
    }

    public void setBigReactionAnimatedEmoji(pn pnVar) {
        pn pnVar2;
        if (this.M && (pnVar2 = this.a1) != pnVar) {
            if (pnVar2 != null) {
                pnVar2.o(this);
            }
            this.a1 = pnVar;
            if (pnVar != null) {
                pnVar.setColorFilter(this.o1);
                this.a1.b(this);
            }
        }
    }

    public final void A(boolean r47, boolean r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pja.A(boolean, boolean, boolean):void");
    }

    public final void B() {
        hia hiaVar = this.j0;
        if (hiaVar == null) {
            return;
        }
        if (this.D1) {
            hiaVar.clearAnimation();
            hiaVar.setVisibility(0);
            hiaVar.animate().translationY(0.0f).start();
            return;
        }
        nia niaVar = this.l0;
        if (niaVar.getChildCount() > 0) {
            View childAt = niaVar.getChildAt(0);
            if (RecyclerView.U(childAt) == this.a && "searchbox".equals(childAt.getTag())) {
                hiaVar.setVisibility(0);
                hiaVar.setTranslationY(childAt.getY());
                return;
            }
            hiaVar.setTranslationY(-an.M(52.0f));
            return;
        }
        hiaVar.setTranslationY(-an.M(52.0f));
    }

    public final void D(float f) {
        int i;
        int i2 = -1;
        View view = this.q0;
        if (view != null) {
            float interpolation = d93.g.getInterpolation(x0h.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            if (l()) {
                i = -1;
            } else {
                i = 1;
            }
            view.setScaleY(interpolation * i);
        }
        ga2 ga2Var = this.r0;
        if (ga2Var != null) {
            float a = x0h.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            ga2Var.setAlpha(a);
            ga2Var.setScaleX(a);
            if (!l()) {
                i2 = 1;
            }
            ga2Var.setScaleY(a * i2);
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = x0h.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = x0h.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = x0h.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = x0h.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        d93 d93Var = d93.h;
        float interpolation2 = d93Var.getInterpolation(a2);
        float interpolation3 = d93Var.getInterpolation(a3);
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
        kia kiaVar = this.e0;
        kiaVar.setTranslationY(an.M(-5.0f) * f5);
        if (ga2Var != null) {
            ga2Var.setTranslationY(an.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        kiaVar.invalidateOutline();
        if (ga2Var != null) {
            ga2Var.setAlpha(a5);
        }
        iia iiaVar = this.i0;
        iiaVar.setAlpha(a5);
        iiaVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = iiaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(kiaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(kiaVar.getHeight(), 2.0d) + Math.pow(kiaVar.getWidth() - pivotX, 2.0d)));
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
            float s = an.s(a4, (float) Math.sqrt(w50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            nia niaVar = this.l0;
            if (i3 < niaVar.getChildCount()) {
                View childAt2 = niaVar.getChildAt(i3);
                if (childAt2 instanceof zia) {
                    zia ziaVar = (zia) childAt2;
                    float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                    float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                    if (l()) {
                        height2 = getMeasuredHeight() - height2;
                    }
                    float s2 = an.s(a4, (float) Math.sqrt(w50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                    if (Float.isNaN(s2)) {
                        s2 = 0.0f;
                    }
                    ziaVar.setAnimatedScale(s2);
                }
                i3++;
            } else {
                this.o0.invalidate();
                niaVar.invalidate();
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
        int i3 = e38.z0;
        tha thaVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                an.r(thaVar);
                an.h3(thaVar);
            }
        } else if (i == e38.C0) {
            an.r(thaVar);
            an.h3(thaVar);
        } else if (i == e38.E1) {
            an.r(thaVar);
            an.h3(thaVar);
        } else if (i == e38.D0) {
            an.r(thaVar);
            an.h3(thaVar);
        } else if (i == e38.r4) {
            wo0 wo0Var = new wo0((byte) 12);
            nia niaVar = this.l0;
            an.e0(niaVar, wo0Var);
            if (niaVar != null) {
                niaVar.invalidate();
            }
        } else if (i == e38.M3 && ((Long) objArr[0]).longValue() == mfe.h(this.c0).e()) {
            an.r(thaVar);
            an.h3(thaVar);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        float scaleY;
        int i;
        float pivotY;
        float measuredHeight;
        nn nnVar = this.s1;
        if (nnVar != null && (num = this.c1) != null) {
            Rect bounds = nnVar.getBounds();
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
                measuredHeight = an.M(b);
            } else {
                measuredHeight = getMeasuredHeight() - (an.M(b) / 2.0f);
            }
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + measuredHeight;
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            nn nnVar2 = this.s1;
            Rect rect = this.t1;
            int i2 = rect.left;
            Rect rect2 = this.t1;
            nnVar2.setBounds(i2, rect.top, (int) ((rect.width() / scaleY) + i2), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            nn nnVar3 = this.s1;
            nnVar3.w = alpha;
            nnVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        zia ziaVar = this.w1;
        if (ziaVar != null && this.x1 != null && ziaVar.H != null) {
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.w1.H.setAlpha((int) (this.v1 * 255.0f));
            this.w1.H.setBounds(this.x1);
            this.w1.H.setColorFilter(new PorterDuffColorFilter(gr2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            g19.t(animate, f, 200L);
        }
    }

    public final void g(int r9, android.view.View r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pja.g(int, android.view.View):void");
    }

    public hjb getCollectionParticles() {
        hjb hjbVar = this.V1;
        if (hjbVar == null) {
            hjb hjbVar2 = new hjb(1, 8);
            this.V1 = hjbVar2;
            return hjbVar2;
        }
        return hjbVar;
    }

    public long getDialogId() {
        return mfe.h(this.c0).e();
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
            String k = w50.k(sb, str, "usehint");
            int i2 = kq7.g1().getInt(k, 0);
            if (i2 <= 3) {
                kq7.g1().edit().putInt(k, i2 + 1).apply();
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

    public final void m(android.view.View r14, defpackage.ao r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pja.m(android.view.View, ao):void");
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        e38.f(i).b(this, e38.C0);
        e38.f(i).b(this, e38.z0);
        e38.f(i).b(this, e38.E1);
        e38.f(i).b(this, e38.D0);
        e38.e().b(this, e38.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            e38.f(i).b(this, e38.M3);
        }
        nn nnVar = this.s1;
        if (nnVar != null) {
            nnVar.n = this;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        e38.f(i).n(this, e38.C0);
        e38.f(i).n(this, e38.z0);
        e38.f(i).n(this, e38.E1);
        e38.f(i).n(this, e38.D0);
        e38.e().n(this, e38.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            e38.f(i).n(this, e38.M3);
        }
        nn nnVar = this.s1;
        if (nnVar != null) {
            nnVar.n = null;
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / an.M(42.0f)) * 5);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            Point point = an.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(an.M(324.0f), point.x * 0.95f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.min(an.M(330.0f), point.y * 0.75f), Integer.MIN_VALUE));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (an.q.y * 0.35f), Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void q(fja fjaVar) {
        Integer num = this.d2;
        if (num != null) {
            Parcelable parcelable = (Parcelable) h2.get(num);
        }
        this.Y1 = fjaVar;
        boolean z = this.U0;
        nia niaVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < niaVar.getChildCount(); i++) {
                View childAt = niaVar.getChildAt(i);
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
            ofFloat.addUpdateListener(new sha(this, (byte) 0));
            this.Z1.addListener(new e59(this, (byte) 19));
            tha thaVar = new tha(this, (byte) 0);
            tu5.f = true;
            tu5.e = true;
            tu5.g = false;
            if (tu5.d) {
                tu5.d = false;
            }
            tu5.c = thaVar;
            e38.e().k(e38.l1, 512);
            this.b2.d();
            this.Z1.setDuration(800L);
            niaVar.setLayerType(2, null);
            this.j0.setLayerType(2, null);
            this.i0.setLayerType(2, null);
            this.f0.setLayerType(2, null);
            ga2 ga2Var = this.r0;
            if (ga2Var != null) {
                ga2Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(qia qiaVar) {
        this.b0 = qiaVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        ya1 ya1Var = this.f0;
        if (!z) {
            ya1Var.setVisibility(8);
        } else {
            ya1Var.setVisibility(0);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            if (!z) {
                an.e0(this.l0, new wo0((byte) 25));
                int i = 0;
                while (true) {
                    int childCount = this.h0.b.getChildCount();
                    u54 u54Var = this.h0;
                    if (i < childCount) {
                        View childAt = u54Var.b.getChildAt(i);
                        childAt.setScaleX(1.0f);
                        childAt.setScaleY(1.0f);
                        i++;
                    } else {
                        u54Var.b.invalidate();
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
        zia ziaVar = this.S;
        if (ziaVar != null) {
            ziaVar.f.f0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(nja njaVar) {
        this.L = njaVar;
    }

    public void setRecentReactions(List<jm9> list) {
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
        nia niaVar = this.l0;
        if (niaVar != null) {
            for (int i = 0; i < niaVar.getChildCount(); i++) {
                if (niaVar.getChildAt(i) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i);
                    ao aoVar = ziaVar.e;
                    if (aoVar != null) {
                        ziaVar.d(hashSet.contains(Long.valueOf(aoVar.getDocumentId())), true);
                    } else {
                        ziaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            niaVar.invalidate();
        }
    }

    public void setSelectedReaction(jm9 jm9Var) {
        this.N.clear();
        this.N.add(jm9Var);
        nia niaVar = this.l0;
        if (niaVar != null) {
            for (int i = 0; i < niaVar.getChildCount(); i++) {
                if (niaVar.getChildAt(i) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i);
                    ziaVar.d(this.N.contains(ziaVar.x), true);
                }
            }
            niaVar.invalidate();
        }
        dia diaVar = this.m0;
        if (diaVar != null) {
            for (int i2 = 0; i2 < diaVar.getChildCount(); i2++) {
                if (diaVar.getChildAt(i2) instanceof zia) {
                    zia ziaVar2 = (zia) diaVar.getChildAt(i2);
                    ziaVar2.d(this.N.contains(ziaVar2.x), true);
                }
            }
            diaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(jm9.b(str));
        }
        nia niaVar = this.l0;
        if (niaVar != null) {
            for (int i2 = 0; i2 < niaVar.getChildCount(); i2++) {
                if (niaVar.getChildAt(i2) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i2);
                    ziaVar.d(this.N.contains(ziaVar.x), true);
                }
            }
            niaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        int i3;
        eia eiaVar = this.v0;
        View m = eiaVar.m(i);
        int K0 = eiaVar.K0();
        if ((m == null && Math.abs(i - K0) > 72.0f) || !pxa.c()) {
            if (eiaVar.K0() < i) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            j97 j97Var = this.w0;
            j97Var.b = i3;
            j97Var.d(i, i2, false, false);
            return;
        }
        a34 a34Var = new a34((byte) 4, this.l0.getContext(), this);
        a34Var.a = i;
        a34Var.p = i2;
        eiaVar.v0(a34Var);
    }

    public final void u(String str, boolean z, boolean z2) {
        long j;
        tha thaVar = this.N1;
        if (thaVar != null) {
            an.r(thaVar);
            this.N1 = null;
        }
        ob7 ob7Var = this.O1;
        if (ob7Var != null) {
            an.r(ob7Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        aja ajaVar = this.u0;
        hia hiaVar = this.j0;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (hiaVar != null) {
                hiaVar.d(true);
                hiaVar.c(false);
            }
            ajaVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (hiaVar != null) {
                hiaVar.f.b(2);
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
                ajaVar.E(false);
            } else if (!str.equals(this.E1)) {
                tha thaVar2 = new tha(this, (byte) 1);
                this.N1 = thaVar2;
                an.i3(thaVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = an.H0();
            if (!Arrays.equals(H0, f2)) {
                q57.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            ob7 ob7Var2 = new ob7(this, str, z, z4, H0, (byte) 4);
            this.O1 = ob7Var2;
            if (z2) {
                j = 425;
            } else {
                j = 0;
            }
            an.i3(ob7Var2, j);
            if (hiaVar != null) {
                hiaVar.f.b(2);
                hiaVar.c(z);
            }
        }
        B();
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = ord.u0(ord.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(gr2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            pn pnVar = this.a1;
            if (pnVar != null) {
                pnVar.setColorFilter(porterDuffColorFilter);
            }
            nia niaVar = this.l0;
            if (niaVar != null) {
                niaVar.invalidate();
            }
            dia diaVar = this.m0;
            if (diaVar != null) {
                diaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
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
        ofFloat.addUpdateListener(new sha(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(d93.f);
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
        nia niaVar = this.l0;
        if (niaVar != null) {
            for (int i = 0; i < niaVar.getChildCount(); i++) {
                if (niaVar.getChildAt(i) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i);
                    ao aoVar = ziaVar.e;
                    if (aoVar != null && aoVar.getDocumentId() == l.longValue()) {
                        ziaVar.e(z2, z);
                    } else {
                        TLRPC.Document document = ziaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            ziaVar.e(z2, z);
                        }
                    }
                }
            }
            niaVar.invalidate();
        }
    }

    public final void x(nn nnVar, View view) {
        int i;
        Integer num;
        if (nnVar != null && (num = nnVar.J) != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        this.r1 = i;
        this.s1 = nnVar;
        this.u1 = view;
        if (this.M && nnVar != null) {
            nnVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        float f;
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        nia niaVar = this.l0;
        niaVar.setVisibility(0);
        dia diaVar = this.m0;
        diaVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new wha(this, z, (byte) 0));
        this.J1.addListener(new jia(this, z, (byte) 0));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(d93.h);
        this.J1.start();
        ViewPropertyAnimator animate = ((View) niaVar.getParent()).animate();
        if (this.K1 && z2) {
            f = -an.M(36.0f);
        } else {
            f = 0.0f;
        }
        g19.u(animate.translationY(f).setUpdateListener(new sha(this, (byte) 2)), d93.f, 160L);
        if (this.K1 && z2) {
            diaVar.setPadding(an.M(5.0f), an.M(54.0f), an.M(5.0f), an.M(38.0f));
        } else {
            diaVar.setPadding(an.M(5.0f), an.M(54.0f), an.M(5.0f), an.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        nia niaVar = this.l0;
        if (niaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < niaVar.getChildCount(); i2++) {
                if (niaVar.getChildAt(i2) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i2);
                    ao aoVar = ziaVar.e;
                    if (aoVar != null && aoVar.getDocumentId() == l.longValue()) {
                        ziaVar.f();
                    } else {
                        TLRPC.Document document = ziaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            ziaVar.f();
                        }
                    }
                    z = true;
                }
            }
            niaVar.invalidate();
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
                pia piaVar = this.t0;
                if (piaVar != null) {
                    piaVar.g(i);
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

    public void setOnRecentClearedListener(oja ojaVar) {
    }

    @Override
    public void setPressed(boolean z) {
    }

    public void p(zia ziaVar, jm9 jm9Var) {
    }

    public void setSelectedReactions(HashSet<jm9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((jm9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((jm9) arrayList.get(i)).g));
            }
        }
    }

    public pja(e eVar, Context context, boolean z, Integer num, int i, boolean z2, krd krdVar, int i2) {
        this(eVar, context, z, num, i, z2, krdVar, i2, ord.u0(ord.p6, krdVar));
    }

    public pja(e eVar, Context context, boolean z, Integer num, int i, krd krdVar) {
        this(eVar, context, z, num, i, true, krdVar, 16);
    }
}
