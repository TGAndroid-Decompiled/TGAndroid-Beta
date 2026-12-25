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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class svc extends j11 implements r28 {
    public final byte R1;
    public final uv7 S1;
    public final tv7 T1;
    public final a79 U1;
    public final sv7 V1;
    public final dl2 W1;
    public final zt0 X1;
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
    public yja i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public il2 n2;
    public final l2b o2;
    public int p2;
    public ji5 q2;
    public final HashSet r2;
    public vwc s2;

    public svc(Activity activity, int i, za3 za3Var) {
        super((Context) activity, (e) null, true, false, (z6c) za3Var);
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
        this.j2 = cn.M(120.0f);
        this.k2 = new ArrayList();
        this.l2 = false;
        this.o2 = new l2b(this, (byte) 12);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = d7c.b5;
        H(i2);
        this.r = false;
        this.R1 = (byte) 4;
        yja yjaVar = this.i2;
        if (yjaVar != null) {
            yjaVar.y = true;
        }
        sv7 sv7Var = new sv7(getContext(), za3Var, (byte) 1);
        this.V1 = sv7Var;
        sv7Var.setOnCloseClickListener(new mvc(this, (byte) 10));
        sv7Var.setText(F0());
        sv7Var.setCloseImageVisible(false);
        sv7Var.f.c(false, 0.0f);
        this.n2 = new il2(this, (byte) 4);
        tv7 tv7Var = new tv7(this, getContext(), za3Var, (byte) 1);
        this.T1 = tv7Var;
        f8c.h(i2, za3Var, tv7Var);
        tv7Var.setOnSearchTextChange(new nvc(this, (byte) 1));
        hashSet.isEmpty();
        tv7Var.b.s(uo6.M0(2131745398, null), false);
        a79 a79Var = new a79((byte) 16, getContext(), this);
        this.U1 = a79Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(sv7Var, 0, eff.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(tv7Var, eff.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(a79Var, eff.f(1.0f, -1, 55, i5, 0, i5, 0));
        zt0 zt0Var = new zt0(getContext(), za3Var, (un9) null);
        this.X1 = zt0Var;
        zt0Var.setClickable(true);
        zt0Var.setOrientation(1);
        zt0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        f8c.h(i2, za3Var, zt0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = d7c.c6;
        k3a W = d7c.W(d7c.u0(i6, this.K0), 6, 6);
        b8c M = f8c.M(i6);
        linearLayout.setBackground(W);
        f8c.j(linearLayout, W, null, M, za3Var);
        dl2 dl2Var = new dl2(24, za3Var, activity);
        this.W1 = dl2Var;
        dl2Var.b(d7c.xi, d7c.d7, d7c.e7);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(false, false);
        dl2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(dl2Var, eff.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        f8c.X(textView, d7c.d5, za3Var);
        yw2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, eff.t(-2, -2, 16, 9, 0, 0, 0));
        slf.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final svc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                dl2 dl2Var2;
                byte b = r2;
                svc svcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        svcVar.W1.a(!dl2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = svcVar.R1;
                        ArrayList arrayList3 = svcVar.k2;
                        HashSet hashSet2 = svcVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : svcVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cn.x1(svcVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        vwc vwcVar = svcVar.s2;
                                        if (vwcVar != null) {
                                            dl2 dl2Var3 = svcVar.W1;
                                            vwcVar.a(Boolean.valueOf((dl2Var3 == null || !dl2Var3.a.q) ? false : false), hashSet2);
                                            svcVar.s2 = null;
                                        }
                                        svcVar.dismiss();
                                        return;
                                    }
                                    List d = mq0.d(mq0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (lvc.b(j)) {
                                            y50.w(uo6.a0(null, null, 2131743191, im3.s(j)), new b61(svcVar.c, svcVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        b95 b95Var = new b95(svcVar.getContext(), svcVar.a, j, d, new nvc(svcVar, (byte) 0));
                                        b95Var.W0(false);
                                        b95Var.show();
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
        zt0Var.addView(linearLayout, eff.t(-2, -2, 17, 0, 0, 0, 8));
        uv7 uv7Var = new uv7(this, getContext(), za3Var, (byte) 1);
        this.S1 = uv7Var;
        zt0Var.setAlpha(0.0f);
        zt0Var.setVisibility(8);
        uv7Var.setOnClickListener(new View.OnClickListener(this) {
            public final svc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                dl2 dl2Var2;
                byte b = r2;
                svc svcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        svcVar.W1.a(!dl2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = svcVar.R1;
                        ArrayList arrayList3 = svcVar.k2;
                        HashSet hashSet2 = svcVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : svcVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                cn.x1(svcVar.T1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        vwc vwcVar = svcVar.s2;
                                        if (vwcVar != null) {
                                            dl2 dl2Var3 = svcVar.W1;
                                            vwcVar.a(Boolean.valueOf((dl2Var3 == null || !dl2Var3.a.q) ? false : false), hashSet2);
                                            svcVar.s2 = null;
                                        }
                                        svcVar.dismiss();
                                        return;
                                    }
                                    List d = mq0.d(mq0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (lvc.b(j)) {
                                            y50.w(uo6.a0(null, null, 2131743191, im3.s(j)), new b61(svcVar.c, svcVar.K0), 2131624012, 36);
                                            return;
                                        }
                                        b95 b95Var = new b95(svcVar.getContext(), svcVar.a, j, d, new nvc(svcVar, (byte) 0));
                                        b95Var.W0(false);
                                        b95Var.show();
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
        zt0Var.addView(uv7Var, eff.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(zt0Var, eff.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, eff.f(300.0f, -1, 87, i8, 0, i8, cn.M(68.0f)));
        yja yjaVar2 = this.i2;
        un9 un9Var = this.m1;
        yjaVar2.n = arrayList;
        yjaVar2.f = un9Var;
        int i9 = this.v0;
        un9Var.setPadding(i9, 0, i9, cn.M(60.0f));
        this.m1.l(new wbb(this, (byte) 11));
        this.m1.setOnItemClickListener(new rvc(this, za3Var, i));
        this.m1.setOnItemLongClickListener(new rvc(this));
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.m1.setItemAnimator(rh3Var);
        this.m1.i(new mt(this, (byte) 12));
        tv7Var.setText("");
        tv7Var.d.b(false);
        tv7Var.b(false, hashSet, new mvc(this, (byte) 11), null);
        sv7Var.setText(F0());
        f11 f11Var = this.n1;
        if (f11Var != null) {
            f11Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(i57.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        yja yjaVar = new yja(this.K0, getContext(), false);
        this.i2 = yjaVar;
        yjaVar.s = true;
        return yjaVar;
    }

    @Override
    public final void D() {
        super.D();
        cn.r(this.o2);
    }

    @Override
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return uo6.M0(2131749271, null);
                    }
                    return uo6.M0(2131742870, null);
                }
            } else {
                return uo6.M0(2131749278, null);
            }
        }
        return uo6.M0(2131749272, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, cn.m - cn.M(8.0f)) + cn.M(8.0f);
        sv7 sv7Var = this.V1;
        sv7Var.setTranslationY(max);
        float translationY = sv7Var.getTranslationY() + sv7Var.getMeasuredHeight();
        tv7 tv7Var = this.T1;
        tv7Var.setTranslationY(translationY);
        float translationY2 = tv7Var.getTranslationY() + tv7Var.getMeasuredHeight();
        a79 a79Var = this.U1;
        a79Var.setTranslationY(translationY2);
        int measuredHeight = tv7Var.getMeasuredHeight() + sv7Var.getMeasuredHeight();
        this.m1.setTranslationY((a79Var.getMeasuredHeight() + measuredHeight) - cn.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (this.a2.isEmpty() && (b = this.R1) != 1 && b != 2 && b != 4) {
            if (this.l2) {
                this.l2 = false;
                cn.h3(new mvc(this, (byte) 4), 10L);
            }
        } else if (!this.l2) {
            this.l2 = true;
            cn.h3(new mvc(this, (byte) 3), 10L);
        }
    }

    public final void V0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.T1.setText("");
            cn.r(this.o2);
            b1(true, true);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    public final xja W0(xja xjaVar) {
        TLRPC.User user = xjaVar.c;
        if (this.R1 == 4) {
            if (user == null) {
                return xjaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final svc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    svc svcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = svcVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            vwc vwcVar = svcVar.s2;
                            if (vwcVar != null) {
                                vwcVar.a(Boolean.FALSE, hashSet);
                                svcVar.s2 = null;
                            }
                            svcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = svcVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            vwc vwcVar2 = svcVar.s2;
                            if (vwcVar2 != null) {
                                vwcVar2.a(Boolean.TRUE, hashSet2);
                                svcVar.s2 = null;
                            }
                            svcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final svc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    svc svcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = svcVar.a2;
                            hashSet.add(Long.valueOf(j2));
                            vwc vwcVar = svcVar.s2;
                            if (vwcVar != null) {
                                vwcVar.a(Boolean.FALSE, hashSet);
                                svcVar.s2 = null;
                            }
                            svcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = svcVar.a2;
                            hashSet2.add(Long.valueOf(j2));
                            vwc vwcVar2 = svcVar.s2;
                            if (vwcVar2 != null) {
                                vwcVar2.a(Boolean.TRUE, hashSet2);
                                svcVar.s2 = null;
                            }
                            svcVar.dismiss();
                            return;
                    }
                }
            };
            xjaVar.n = r2;
            xjaVar.o = r3;
            return xjaVar;
        }
        xjaVar.m = new i1c(this, user, (byte) 13);
        return xjaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (cq7.w1(this.a).r4.L3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(h03.r(this.a).i0);
            this.e2.putAll(h03.r(this.a).k0);
            this.f2.addAll(h03.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String M0;
        if (this.R1 == 4) {
            M0 = uo6.H(',', "UserSelectorLimit", X0());
        } else {
            M0 = uo6.M0(2131753227, null);
        }
        z6c z6cVar = this.K0;
        yz0 yz0Var = this.c;
        new b61(yz0Var, z6cVar).Q(2131623982, 36, M0).k(true);
        try {
            yz0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        uv7 uv7Var = this.S1;
        boolean z2 = false;
        uv7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) uo6.M0(2131752566, null));
        } else if (hashSet.size() == 0) {
            if (uo6.a0) {
                spannableStringBuilder.append((CharSequence) uo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) uo6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749350, "GiftPremiumProceedBtn"));
        }
        uv7Var.c(hashSet.size(), true);
        uv7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        uv7Var.setEnabled(z2);
    }

    public final void b1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svc.b1(boolean, boolean):void");
    }

    public final void c1(boolean z, boolean z2) {
        int U;
        int U2;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            un9 un9Var = this.m1;
            if (i2 >= un9Var.getChildCount()) {
                break;
            }
            View childAt = un9Var.getChildAt(i2);
            if ((childAt instanceof qka) && (U = RecyclerView.U(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.Z1;
                if (U2 < arrayList.size()) {
                    if (i == -1) {
                        i = U;
                    }
                    qka qkaVar = (qka) childAt;
                    qkaVar.c(((xja) arrayList.get(U2)).j, z);
                    qkaVar.i(z, 1.0f);
                    i3 = U;
                }
            }
            i2++;
        }
        if (z) {
            this.i2.m(0, i);
            yja yjaVar = this.i2;
            yjaVar.m(i3, yjaVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V2) {
            dismiss();
        } else if (i == v28.N) {
            cn.g3(new mvc(this, (byte) 0));
        } else if (i == v28.U0) {
            cn.g3(new mvc(this, (byte) 7));
        } else if (i == v28.G0) {
            cn.g3(new mvc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        cn.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        un9 un9Var = this.m1;
        if (un9Var != null) {
            for (int i = 0; i < un9Var.getChildCount(); i++) {
                try {
                    un9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).b(this, v28.V2);
        v28.f(this.a).b(this, v28.G0);
        v28.f(this.a).b(this, v28.N);
        v28.f(this.a).b(this, v28.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.a).n(this, v28.V2);
        v28.f(this.a).n(this, v28.G0);
        v28.f(this.a).n(this, v28.N);
        v28.f(this.a).n(this, v28.U0);
    }
}
