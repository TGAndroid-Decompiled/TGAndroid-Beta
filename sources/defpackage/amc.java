package defpackage;

import android.app.Activity;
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
public final class amc extends wz0 implements ov7 {
    public final byte O1;
    public final zo7 P1;
    public final yo7 Q1;
    public final qz8 R1;
    public final xo7 S1;
    public final yi2 T1;
    public final ms0 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public mba f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ej2 k2;
    public final bua l2;
    public int m2;
    public lc5 n2;
    public final HashSet o2;
    public smc p2;

    public amc(Activity activity, int i, r83 r83Var) {
        super(activity, null, true, false, r83Var);
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        this.Y1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        this.a2 = new ArrayList();
        this.b2 = new HashMap();
        this.c2 = new ArrayList();
        this.d2 = new LinkedHashMap();
        this.g2 = bm.M(120.0f);
        this.h2 = new ArrayList();
        this.i2 = false;
        this.l2 = new bua(this, (byte) 11);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = eyb.b5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        mba mbaVar = this.f2;
        if (mbaVar != null) {
            mbaVar.y = true;
        }
        xo7 xo7Var = new xo7(getContext(), r83Var, (byte) 1);
        this.S1 = xo7Var;
        xo7Var.setOnCloseClickListener(new ulc(this, (byte) 10));
        xo7Var.setText(E0());
        xo7Var.setCloseImageVisible(false);
        xo7Var.f.c(false, 0.0f);
        this.k2 = new ej2(this, (byte) 4);
        yo7 yo7Var = new yo7(this, getContext(), r83Var, (byte) 1);
        this.Q1 = yo7Var;
        gzb.h(i2, r83Var, yo7Var);
        yo7Var.setOnSearchTextChange(new vlc(this, (byte) 1));
        hashSet.isEmpty();
        yo7Var.b.s(ii6.M0(2131745476, null), false);
        qz8 qz8Var = new qz8((byte) 16, getContext(), this);
        this.R1 = qz8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(xo7Var, 0, j3f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(yo7Var, j3f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(qz8Var, j3f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), r83Var, (eg9) null);
        this.U1 = ms0Var;
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        gzb.h(i2, r83Var, ms0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = eyb.c6;
        xv9 V = eyb.V(eyb.u0(i6, this.H0), 6, 6);
        czb M = gzb.M(i6);
        linearLayout.setBackground(V);
        gzb.j(linearLayout, V, null, M, r83Var);
        yi2 yi2Var = new yi2(24, r83Var, activity);
        this.T1 = yi2Var;
        yi2Var.b(eyb.xi, eyb.d7, eyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(yi2Var, j3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        gzb.X(textView, eyb.d5, r83Var);
        zu2.p(14.0f, 1, 2131751784, textView, null);
        linearLayout.addView(textView, j3f.t(-2, -2, 16, 9, 0, 0, 0));
        t9f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) {
            public final amc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yi2 yi2Var2;
                byte b = r2;
                amc amcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        amcVar.T1.a(!yi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = amcVar.O1;
                        ArrayList arrayList3 = amcVar.h2;
                        HashSet hashSet2 = amcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : amcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(amcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        smc smcVar = amcVar.p2;
                                        if (smcVar != null) {
                                            yi2 yi2Var3 = amcVar.T1;
                                            smcVar.a(Boolean.valueOf((yi2Var3 == null || !yi2Var3.a.q) ? false : false), hashSet2);
                                            amcVar.p2 = null;
                                        }
                                        amcVar.dismiss();
                                        return;
                                    }
                                    List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (tlc.b(j)) {
                                            o40.w(ii6.a0(null, null, 2131743300, si3.s(j)), new m41(amcVar.c, amcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        q35 q35Var = new q35(amcVar.getContext(), amcVar.a, j, d, new vlc(amcVar, (byte) 0));
                                        q35Var.V0(false);
                                        q35Var.show();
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
        ms0Var.addView(linearLayout, j3f.t(-2, -2, 17, 0, 0, 0, 8));
        zo7 zo7Var = new zo7(this, getContext(), r83Var, (byte) 1);
        this.P1 = zo7Var;
        ms0Var.setAlpha(0.0f);
        ms0Var.setVisibility(8);
        zo7Var.setOnClickListener(new View.OnClickListener(this) {
            public final amc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                yi2 yi2Var2;
                byte b = r2;
                amc amcVar = this.b;
                boolean z = true;
                switch (b) {
                    case 0:
                        amcVar.T1.a(!yi2Var2.a.q, true);
                        return;
                    default:
                        byte b2 = amcVar.O1;
                        ArrayList arrayList3 = amcVar.h2;
                        HashSet hashSet2 = amcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b2 == 0 || b2 == 2 || b2 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : amcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                bm.w1(amcVar.Q1.getEditText());
                                if (b2 != 1) {
                                    if (b2 == 4) {
                                        smc smcVar = amcVar.p2;
                                        if (smcVar != null) {
                                            yi2 yi2Var3 = amcVar.T1;
                                            smcVar.a(Boolean.valueOf((yi2Var3 == null || !yi2Var3.a.q) ? false : false), hashSet2);
                                            amcVar.p2 = null;
                                        }
                                        amcVar.dismiss();
                                        return;
                                    }
                                    List d = xo0.d(xo0.c(arrayList4.size(), arrayList3));
                                    if (arrayList4.size() == 1) {
                                        long j = ((TLRPC.User) arrayList4.get(0)).id;
                                        if (tlc.b(j)) {
                                            o40.w(ii6.a0(null, null, 2131743300, si3.s(j)), new m41(amcVar.c, amcVar.H0), 2131624012, 36);
                                            return;
                                        }
                                        q35 q35Var = new q35(amcVar.getContext(), amcVar.a, j, d, new vlc(amcVar, (byte) 0));
                                        q35Var.V0(false);
                                        q35Var.show();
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
        ms0Var.addView(zo7Var, j3f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(ms0Var, j3f.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, j3f.f(300.0f, -1, 87, i8, 0, i8, bm.M(68.0f)));
        mba mbaVar2 = this.f2;
        eg9 eg9Var = this.j1;
        mbaVar2.n = arrayList;
        mbaVar2.f = eg9Var;
        int i9 = this.s0;
        eg9Var.setPadding(i9, 0, i9, bm.M(60.0f));
        this.j1.k(new o8b(this, (byte) 9));
        this.j1.setOnItemClickListener(new zlc(this, r83Var, i));
        this.j1.setOnItemLongClickListener(new zlc(this));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new ks(this, (byte) 11));
        yo7Var.setText("");
        yo7Var.d.b(false);
        yo7Var.b(false, hashSet, new ulc(this, (byte) 11), null);
        xo7Var.setText(E0());
        sz0 sz0Var = this.k1;
        if (sz0Var != null) {
            sz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(qy6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        mba mbaVar = new mba(this.H0, getContext(), false);
        this.f2 = mbaVar;
        mbaVar.s = true;
        return mbaVar;
    }

    @Override
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 4) {
                        return ii6.M0(2131749338, null);
                    }
                    return ii6.M0(2131742979, null);
                }
            } else {
                return ii6.M0(2131749345, null);
            }
        }
        return ii6.M0(2131749339, null);
    }

    @Override
    public final void F() {
        super.F();
        bm.r(this.l2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, bm.m - bm.M(8.0f)) + bm.M(8.0f);
        xo7 xo7Var = this.S1;
        xo7Var.setTranslationY(max);
        float translationY = xo7Var.getTranslationY() + xo7Var.getMeasuredHeight();
        yo7 yo7Var = this.Q1;
        yo7Var.setTranslationY(translationY);
        float translationY2 = yo7Var.getTranslationY() + yo7Var.getMeasuredHeight();
        qz8 qz8Var = this.R1;
        qz8Var.setTranslationY(translationY2);
        int measuredHeight = yo7Var.getMeasuredHeight() + xo7Var.getMeasuredHeight();
        this.j1.setTranslationY((qz8Var.getMeasuredHeight() + measuredHeight) - bm.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (this.X1.isEmpty() && (b = this.O1) != 1 && b != 2 && b != 4) {
            if (this.i2) {
                this.i2 = false;
                bm.g3(new ulc(this, (byte) 4), 10L);
            }
        } else if (!this.i2) {
            this.i2 = true;
            bm.g3(new ulc(this, (byte) 3), 10L);
        }
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.Q1.setText("");
            bm.r(this.l2);
            a1(true, true);
        }
    }

    public final lba V0(lba lbaVar) {
        TLRPC.User user = lbaVar.c;
        if (this.O1 == 4) {
            if (user == null) {
                return lbaVar;
            }
            final long j = user.id;
            ?? r2 = new View.OnClickListener(this) {
                public final amc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    amc amcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = amcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            smc smcVar = amcVar.p2;
                            if (smcVar != null) {
                                smcVar.a(Boolean.FALSE, hashSet);
                                amcVar.p2 = null;
                            }
                            amcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = amcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            smc smcVar2 = amcVar.p2;
                            if (smcVar2 != null) {
                                smcVar2.a(Boolean.TRUE, hashSet2);
                                amcVar.p2 = null;
                            }
                            amcVar.dismiss();
                            return;
                    }
                }
            };
            ?? r3 = new View.OnClickListener(this) {
                public final amc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r4;
                    long j2 = j;
                    amc amcVar = this.b;
                    switch (b) {
                        case 0:
                            HashSet hashSet = amcVar.X1;
                            hashSet.add(Long.valueOf(j2));
                            smc smcVar = amcVar.p2;
                            if (smcVar != null) {
                                smcVar.a(Boolean.FALSE, hashSet);
                                amcVar.p2 = null;
                            }
                            amcVar.dismiss();
                            return;
                        default:
                            HashSet hashSet2 = amcVar.X1;
                            hashSet2.add(Long.valueOf(j2));
                            smc smcVar2 = amcVar.p2;
                            if (smcVar2 != null) {
                                smcVar2.a(Boolean.TRUE, hashSet2);
                                amcVar.p2 = null;
                            }
                            amcVar.dismiss();
                            return;
                    }
                }
            };
            lbaVar.n = r2;
            lbaVar.o = r3;
            return lbaVar;
        }
        lbaVar.m = new jsb(this, user, (byte) 13);
        return lbaVar;
    }

    @Override
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (mj7.s1(this.a).n4.F3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(by2.r(this.a).f0);
            this.b2.putAll(by2.r(this.a).h0);
            this.c2.addAll(by2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String M0;
        if (this.O1 == 4) {
            M0 = ii6.H(',', "UserSelectorLimit", W0());
        } else {
            M0 = ii6.M0(2131753259, null);
        }
        ayb aybVar = this.H0;
        my0 my0Var = this.c;
        new m41(my0Var, aybVar).Q(2131623982, 36, M0).k(true);
        try {
            my0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        zo7 zo7Var = this.P1;
        boolean z2 = false;
        zo7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ii6.M0(2131752598, null));
        } else if (hashSet.size() == 0) {
            if (ii6.a0) {
                spannableStringBuilder.append((CharSequence) ii6.M0(2131749430, "GiftPremiumChooseRecipientsBtn"));
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
                spannableStringBuilder.append((CharSequence) ii6.M0(2131749430, "GiftPremiumChooseRecipientsBtn"));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ii6.M0(2131749417, "GiftPremiumProceedBtn"));
        }
        zo7Var.c(hashSet.size(), true);
        zo7Var.i(spannableStringBuilder, z, false);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        zo7Var.setEnabled(z2);
    }

    public final void a1(boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.amc.a1(boolean, boolean):void");
    }

    public final void b1(boolean z, boolean z2) {
        int T;
        int T2;
        a1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            eg9 eg9Var = this.j1;
            if (i2 >= eg9Var.getChildCount()) {
                break;
            }
            View childAt = eg9Var.getChildAt(i2);
            if ((childAt instanceof dca) && (T = RecyclerView.T(childAt)) - 1 >= 0) {
                ArrayList arrayList = this.W1;
                if (T2 < arrayList.size()) {
                    if (i == -1) {
                        i = T;
                    }
                    dca dcaVar = (dca) childAt;
                    dcaVar.c(((lba) arrayList.get(T2)).j, z);
                    dcaVar.i(z, 1.0f);
                    i3 = T;
                }
            }
            i2++;
        }
        if (z) {
            this.f2.m(0, i);
            mba mbaVar = this.f2;
            mbaVar.m(i3, mbaVar.b() - i3);
        }
        Z0(z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.V2) {
            dismiss();
        } else if (i == sv7.N) {
            bm.f3(new ulc(this, (byte) 0));
        } else if (i == sv7.U0) {
            bm.f3(new ulc(this, (byte) 7));
        } else if (i == sv7.G0) {
            bm.f3(new ulc(this, (byte) 9));
        }
    }

    @Override
    public final void dismiss() {
        bm.w1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        eg9 eg9Var = this.j1;
        if (eg9Var != null) {
            for (int i = 0; i < eg9Var.getChildCount(); i++) {
                try {
                    eg9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.a).b(this, sv7.V2);
        sv7.f(this.a).b(this, sv7.G0);
        sv7.f(this.a).b(this, sv7.N);
        sv7.f(this.a).b(this, sv7.U0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.a).n(this, sv7.V2);
        sv7.f(this.a).n(this, sv7.G0);
        sv7.f(this.a).n(this, sv7.N);
        sv7.f(this.a).n(this, sv7.U0);
    }
}
