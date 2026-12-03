package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fr8 extends pq8 {
    public final ArrayList H2;

    public fr8(e eVar, int i, ArrayList arrayList, rtb rtbVar) {
        super(eVar, i, null, null, null, rtbVar);
        ArrayList arrayList2 = new ArrayList();
        this.H2 = arrayList2;
        arrayList2.addAll(arrayList);
        a1();
        this.R0 = false;
        this.t0 = false;
        this.r0 = 0;
        n8 n8Var = new n8(getContext(), this.H0);
        n8Var.setOnClickListener(new nv7(this, (byte) 27));
        n8Var.setCloseStyle(true);
        this.b.addView(n8Var, sye.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        lc9 lc9Var = this.j1;
        int i2 = this.s0;
        lc9Var.setPadding(i2, 0, i2, ol.M(64.0f));
        Context context = getContext();
        int i3 = er8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, sye.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            er8 er8Var = new er8(context, 47.0f);
            er8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            oc0 oc0Var = er8Var.e;
            oc0Var.q(user);
            er8Var.a.g(user, oc0Var);
            frameLayout2.addView(er8Var, 0, sye.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, sye.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                er8 er8Var2 = new er8(context, 41.5f);
                oc0 oc0Var2 = er8Var2.e;
                oc0Var2.q(user2);
                er8Var2.a.g(user2, oc0Var2);
                frameLayout2.addView(er8Var2, 0, sye.e(83, 83, 17));
                er8Var2.setTranslationX(ol.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    dr8 dr8Var = er8Var2.b;
                    dr8Var.setAlpha(1.0f);
                    dr8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * ol.M(14.5f));
        }
        this.s2 = frameLayout;
        F();
    }

    public static void b1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        fr8 fr8Var = new fr8(Q, xgc.t0, arrayList, Q.getResourceProvider());
        fr8Var.A2 = true;
        fr8Var.B2 = true;
        fr8Var.show();
    }

    @Override
    public final void T0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new fj((byte) 11));
            view.setClipToOutline(true);
            uub.h(wtb.a7, this.H0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -ol.M(6.0f);
        }
    }

    @Override
    public final void U0(kub kubVar) {
        int i;
        float f;
        float f2;
        View view = this.s2;
        ArrayList arrayList = this.H2;
        if (arrayList.size() == 1) {
            i = 94;
        } else {
            i = 83;
        }
        int i2 = i;
        if (arrayList.size() == 1) {
            f = 28.0f;
        } else {
            f = 34.0f;
        }
        float f3 = f;
        if (arrayList.size() == 1) {
            f2 = 9.0f;
        } else {
            f2 = 14.0f;
        }
        kubVar.addView(view, sye.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void Z0(boolean z) {
        String a0;
        this.F2[0].setTextSize(1, 20.0f);
        this.G2.setPadding(ol.M(30.0f), 0, ol.M(30.0f), 0);
        this.G2.setLineSpacing(ol.M(2.0f), 1.0f);
        ma6 ma6Var = this.F2[0];
        ArrayList arrayList = this.H2;
        ma6Var.setText(of6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = ol.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = ol.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = of6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", of6.a0("GiftPremiumUsersThree", null, 2131749430, lhc.k((TLRPC.User) arrayList.get(0), true), lhc.k((TLRPC.User) arrayList.get(1), true), lhc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = of6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, of6.a0("GiftPremiumUsersThree", null, 2131749430, lhc.k((TLRPC.User) arrayList.get(0), true), lhc.k((TLRPC.User) arrayList.get(1), true), lhc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = of6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, of6.a0("GiftPremiumUsersTwo", null, 2131749429, lhc.k((TLRPC.User) arrayList.get(0), true), lhc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = of6.a0(null, null, 2131749434, of6.a0(null, null, 2131749436, lhc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.G2.setText(ol.T2(a0));
        this.G2.append("\n");
        this.G2.append("\n");
        int size2 = arrayList.size();
        ma6 ma6Var2 = this.G2;
        if (size2 == 1) {
            ma6Var2.append(ol.T2(of6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749449, lhc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            ma6Var2.append(ol.T2(of6.M0(2131749450, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override
    public final void a1() {
        this.W1 = 1;
        this.X1 = 0;
        this.a2 = 1;
        int size = this.O1.size();
        int i = 1 + size;
        this.b2 = i;
        this.W1 = size + 2;
        this.e2 = i;
    }
}
