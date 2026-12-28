package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class u6f extends d01 implements uv7 {
    public final byte R1;
    public final ap7 S1;
    public final zo7 T1;
    public final cu8 U1;
    public final yo7 V1;
    public final ji2 W1;
    public final ys0 X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashSet a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final HashMap e2;
    public final ArrayList f2;
    public final LinkedHashMap g2;
    public String h2;
    public oaa i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public oi2 n2;
    public final uaa o2;
    public int p2;
    public ae5 q2;
    public final HashSet r2;
    public w7f s2;

    public u6f(Activity activity, int i, w73 w73Var) {
        super((Context) activity, (e) null, true, false, (wie) w73Var);
        this.Y1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.Z1 = arrayList;
        HashSet hashSet = new HashSet();
        this.a2 = hashSet;
        this.b2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        this.d2 = new ArrayList();
        this.e2 = new HashMap();
        this.f2 = new ArrayList();
        this.g2 = new LinkedHashMap();
        this.j2 = nm.M(120.0f);
        this.k2 = new ArrayList();
        this.l2 = false;
        this.o2 = new uaa(this, (byte) 16);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = aje.b5;
        F(i2);
        this.r = false;
        this.R1 = (byte) 4;
        oaa oaaVar = this.i2;
        if (oaaVar != null) {
            oaaVar.y = true;
        }
        yo7 yo7Var = new yo7(getContext(), w73Var, (byte) 1);
        this.V1 = yo7Var;
        yo7Var.setOnCloseClickListener(new o6f(this, (byte) 10));
        yo7Var.setText(F0());
        yo7Var.setCloseImageVisible(false);
        yo7Var.f.c(false, 0.0f);
        this.n2 = new oi2(this, (byte) 4);
        zo7 zo7Var = new zo7(this, getContext(), w73Var, (byte) 1);
        this.T1 = zo7Var;
        cke.h(i2, w73Var, zo7Var);
        zo7Var.setOnSearchTextChange(new p6f(this, (byte) 1));
        hashSet.isEmpty();
        zo7Var.b.s(ki6.M0(2131745398, null), false);
        cu8 cu8Var = new cu8((byte) 17, getContext(), this);
        this.U1 = cu8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(yo7Var, 0, nqh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(zo7Var, nqh.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(cu8Var, nqh.f(1.0f, -1, 55, i5, 0, i5, 0));
        ys0 ys0Var = new ys0(getContext(), w73Var, (kf9) null);
        this.X1 = ys0Var;
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        cke.h(i2, w73Var, ys0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = aje.c6;
        wu9 W = aje.W(aje.u0(i6, this.K0), 6, 6);
        yje M = cke.M(i6);
        linearLayout.setBackground(W);
        cke.j(linearLayout, W, null, M, w73Var);
        ji2 ji2Var = new ji2(24, w73Var, activity);
        this.W1 = ji2Var;
        ji2Var.b(aje.xi, aje.d7, aje.e7);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(false, false);
        ji2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ji2Var, nqh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        cke.X(textView, aje.d5, w73Var);
        du2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        cxh.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final u6f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ji2 ji2Var2;
                byte b = r2;
                u6f u6fVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        u6fVar.W1.a(!ji2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = u6fVar.R1;
                        ArrayList arrayList3 = u6fVar.k2;
                        HashSet hashSet2 = u6fVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (qzc qzcVar : u6fVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(qzcVar.id))) {
                                        arrayList4.add(qzcVar);
                                    }
                                }
                                nm.x1(u6fVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        w7f w7fVar = u6fVar.s2;
                                        if (w7fVar != null) {
                                            ji2 ji2Var3 = u6fVar.W1;
                                            w7fVar.a(Boolean.valueOf((ji2Var3 == null || !ji2Var3.a.q) ? false : false), hashSet2);
                                            u6fVar.s2 = null;
                                        }
                                        u6fVar.dismiss();
                                        return;
                                    }
                                    List d = mp0.d(mp0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((qzc) arrayList4.get(0)).id;
                                        if (n6f.b(j)) {
                                            h50.w(ki6.a0(null, null, 2131743191, fj3.s(j)), new u41(u6fVar.c, u6fVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        w45 w45Var = new w45(u6fVar.getContext(), u6fVar.a, j, d, new p6f(u6fVar, (byte) 0));
                                        w45Var.W0(false);
                                        w45Var.show();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ys0Var.addView(linearLayout, nqh.t(-2, -2, 17, 0, 0, 0, 8));
        ap7 ap7Var = new ap7(this, getContext(), w73Var, (byte) 1);
        this.S1 = ap7Var;
        ys0Var.setAlpha(0.0f);
        ys0Var.setVisibility(8);
        ap7Var.setOnClickListener(new View.OnClickListener(this) {
            public final u6f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ji2 ji2Var2;
                byte b = r2;
                u6f u6fVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        u6fVar.W1.a(!ji2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = u6fVar.R1;
                        ArrayList arrayList3 = u6fVar.k2;
                        HashSet hashSet2 = u6fVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (qzc qzcVar : u6fVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(qzcVar.id))) {
                                        arrayList4.add(qzcVar);
                                    }
                                }
                                nm.x1(u6fVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        w7f w7fVar = u6fVar.s2;
                                        if (w7fVar != null) {
                                            ji2 ji2Var3 = u6fVar.W1;
                                            w7fVar.a(Boolean.valueOf((ji2Var3 == null || !ji2Var3.a.q) ? false : false), hashSet2);
                                            u6fVar.s2 = null;
                                        }
                                        u6fVar.dismiss();
                                        return;
                                    }
                                    List d = mp0.d(mp0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((qzc) arrayList4.get(0)).id;
                                        if (n6f.b(j)) {
                                            h50.w(ki6.a0(null, null, 2131743191, fj3.s(j)), new u41(u6fVar.c, u6fVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        w45 w45Var = new w45(u6fVar.getContext(), u6fVar.a, j, d, new p6f(u6fVar, (byte) 0));
                                        w45Var.W0(false);
                                        w45Var.show();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ys0Var.addView(ap7Var, nqh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(ys0Var, nqh.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, nqh.f(300.0f, -1, 87, i8, 0, i8, nm.M(68.0f)));
        oaa oaaVar2 = this.i2;
        kf9 kf9Var = this.m1;
        oaaVar2.n = arrayList;
        oaaVar2.f = kf9Var;
        int i9 = this.v0;
        kf9Var.setPadding(i9, 0, i9, nm.M(60.0f));
        this.m1.l(new hsa(this, (byte) 17));
        this.m1.setOnItemClickListener(new t6f(this, w73Var, i));
        this.m1.setOnItemLongClickListener(new t6f(this));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.m1.setItemAnimator(qe3Var);
        this.m1.i(new ws(this, (byte) 14));
        zo7Var.setText("");
        zo7Var.d.b(false);
        zo7Var.b(false, hashSet, new o6f(this, (byte) 11), null);
        yo7Var.setText(F0());
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(sy6.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override
    public final void C() {
        super.C();
        nm.r(this.o2);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        oaa oaaVar = new oaa(this.K0, getContext(), false);
        this.i2 = oaaVar;
        oaaVar.s = true;
        return oaaVar;
    }

    @Override
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return ki6.M0(2131749271, null);
                    }
                    return ki6.M0(2131742870, null);
                }
            } else {
                return ki6.M0(2131749278, null);
            }
        }
        return ki6.M0(2131749272, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, nm.m - nm.M(8.0f)) + nm.M(8.0f);
        yo7 yo7Var = this.V1;
        yo7Var.setTranslationY(max);
        float translationY = yo7Var.getTranslationY() + yo7Var.getMeasuredHeight();
        zo7 zo7Var = this.T1;
        zo7Var.setTranslationY(translationY);
        float translationY2 = zo7Var.getTranslationY() + zo7Var.getMeasuredHeight();
        cu8 cu8Var = this.U1;
        cu8Var.setTranslationY(translationY2);
        int measuredHeight = zo7Var.getMeasuredHeight() + yo7Var.getMeasuredHeight();
        this.m1.setTranslationY((cu8Var.getMeasuredHeight() + measuredHeight) - nm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (this.a2.isEmpty() && (b = this.R1) != 1 && b != 2 && b != 4) {
            if (this.l2) {
                this.l2 = false;
                nm.i3(new o6f(this, (byte) 4), 10L);
            }
        } else if (!this.l2) {
            this.l2 = true;
            nm.i3(new o6f(this, (byte) 3), 10L);
        }
    }

    public final void V0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.T1.setText("");
            nm.r(this.o2);
            b1(true, true);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    public final naa W0(naa naaVar) {
        qzc qzcVar = naaVar.c;
        if (this.R1 == 4) {
            if (qzcVar == null) {
                return naaVar;
            }
            final long j = qzcVar.id;
            ?? r2 = new View.OnClickListener(this) {
                public final u6f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    u6f u6fVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = u6fVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            w7f w7fVar = u6fVar.s2;
                            if (w7fVar != null) {
                                w7fVar.a(Boolean.FALSE, hashSet);
                                u6fVar.s2 = null;
                            }
                            u6fVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = u6fVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            w7f w7fVar2 = u6fVar.s2;
                            if (w7fVar2 != null) {
                                w7fVar2.a(Boolean.TRUE, hashSet2);
                                u6fVar.s2 = null;
                            }
                            u6fVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final u6f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    u6f u6fVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = u6fVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            w7f w7fVar = u6fVar.s2;
                            if (w7fVar != null) {
                                w7fVar.a(Boolean.FALSE, hashSet);
                                u6fVar.s2 = null;
                            }
                            u6fVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = u6fVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            w7f w7fVar2 = u6fVar.s2;
                            if (w7fVar2 != null) {
                                w7fVar2.a(Boolean.TRUE, hashSet2);
                                u6fVar.s2 = null;
                            }
                            u6fVar.dismiss();
                            return;
                    }
                }
            };
            naaVar.n = r2;
            naaVar.o = r3;
            return naaVar;
        }
        naaVar.m = new lde(this, qzcVar, (byte) 13);
        return naaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (gj7.w1(this.a).r4.M3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(hx2.r(this.a).i0);
            this.e2.putAll(hx2.r(this.a).k0);
            this.f2.addAll(hx2.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String M0;
        if (this.R1 == 4) {
            M0 = ki6.H(',', "UserSelectorLimit", X0());
        } else {
            M0 = ki6.M0(2131753227, null);
        }
        wie wieVar = this.K0;
        uy0 uy0Var = this.c;
        new u41(uy0Var, wieVar).Q(2131623982, 36, M0).k(true);
        try {
            uy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        ap7 ap7Var = this.S1;
        boolean z2 = false;
        ap7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131752566, null));
        } else if (hashSet.size() == 0) {
            if (ki6.a0) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ki6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749350, "GiftPremiumProceedBtn"));
        }
        ap7Var.c(hashSet.size(), true);
        ap7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        ap7Var.setEnabled(z2);
    }

    public final void b1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6f.b1(boolean, boolean):void");
    }

    public final void c1(boolean z, boolean z2) {
        int U;
        int U2;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i2 >= kf9Var.getChildCount()) {
                break;
            }
            View childAt = kf9Var.getChildAt(i2);
            if ((childAt instanceof hba) && (U = RecyclerView.U(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.Z1;
                if (U2 < arrayList.size()) {
                    if (i == -1) {
                        i = U;
                    }
                    hba hbaVar = (hba) childAt;
                    hbaVar.c(((naa) arrayList.get(U2)).j, z);
                    hbaVar.i(z, 1.0f);
                    i3 = U;
                }
            }
            i2++;
        }
        if (z) {
            this.i2.m(0, i);
            oaa oaaVar = this.i2;
            oaaVar.m(i3, oaaVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V2) {
            dismiss();
        } else if (i == yv7.N) {
            nm.h3(new o6f(this, (byte) 0));
        } else if (i == yv7.U0) {
            nm.h3(new o6f(this, (byte) 7));
        } else if (i == yv7.G0) {
            nm.h3(new o6f(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        nm.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        kf9 kf9Var = this.m1;
        if (kf9Var != null) {
            for (int i = 0; i < kf9Var.getChildCount(); i++) {
                try {
                    kf9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.V2);
        yv7.f(this.a).b(this, yv7.G0);
        yv7.f(this.a).b(this, yv7.N);
        yv7.f(this.a).b(this, yv7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.a).n(this, yv7.V2);
        yv7.f(this.a).n(this, yv7.G0);
        yv7.f(this.a).n(this, yv7.N);
        yv7.f(this.a).n(this, yv7.U0);
    }
}
