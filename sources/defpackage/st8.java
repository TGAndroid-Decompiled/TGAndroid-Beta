package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class st8 extends bt8 {
    public final ArrayList H2;

    public st8(e eVar, int i, ArrayList arrayList, ewb ewbVar) {
        super(eVar, i, null, null, null, ewbVar);
        ArrayList arrayList2 = new ArrayList();
        this.H2 = arrayList2;
        arrayList2.addAll(arrayList);
        a1();
        this.R0 = false;
        this.t0 = false;
        this.r0 = 0;
        p8 p8Var = new p8(getContext(), this.H0);
        p8Var.setOnClickListener(new mt8(this, (byte) 1));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, b1f.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        ye9 ye9Var = this.j1;
        int i2 = this.s0;
        ye9Var.setPadding(i2, 0, i2, am.M(64.0f));
        Context context = getContext();
        int i3 = rt8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, b1f.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            rt8 rt8Var = new rt8(context, 47.0f);
            rt8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            zc0 zc0Var = rt8Var.e;
            zc0Var.q(user);
            rt8Var.a.g(user, zc0Var);
            frameLayout2.addView(rt8Var, 0, b1f.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, b1f.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                rt8 rt8Var2 = new rt8(context, 41.5f);
                zc0 zc0Var2 = rt8Var2.e;
                zc0Var2.q(user2);
                rt8Var2.a.g(user2, zc0Var2);
                frameLayout2.addView(rt8Var2, 0, b1f.e(83, 83, 17));
                rt8Var2.setTranslationX(am.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    qt8 qt8Var = rt8Var2.b;
                    qt8Var.setAlpha(1.0f);
                    qt8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * am.M(14.5f));
        }
        this.s2 = frameLayout;
        F();
    }

    public static void b1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        st8 st8Var = new st8(Q, djc.t0, arrayList, Q.getResourceProvider());
        st8Var.A2 = true;
        st8Var.B2 = true;
        st8Var.show();
    }

    @Override
    public final void T0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new rj((byte) 11));
            view.setClipToOutline(true);
            hxb.h(jwb.a7, this.H0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -am.M(6.0f);
        }
    }

    @Override
    public final void U0(xwb xwbVar) {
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
        xwbVar.addView(view, b1f.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void Z0(boolean z) {
        String a0;
        this.F2[0].setTextSize(1, 20.0f);
        this.G2.setPadding(am.M(30.0f), 0, am.M(30.0f), 0);
        this.G2.setLineSpacing(am.M(2.0f), 1.0f);
        hc6 hc6Var = this.F2[0];
        ArrayList arrayList = this.H2;
        hc6Var.setText(jh6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = am.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = am.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = jh6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", jh6.a0("GiftPremiumUsersThree", null, 2131749414, rjc.k((TLRPC.User) arrayList.get(0), true), rjc.k((TLRPC.User) arrayList.get(1), true), rjc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = jh6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749418, jh6.a0("GiftPremiumUsersThree", null, 2131749414, rjc.k((TLRPC.User) arrayList.get(0), true), rjc.k((TLRPC.User) arrayList.get(1), true), rjc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = jh6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749418, jh6.a0("GiftPremiumUsersTwo", null, 2131749413, rjc.k((TLRPC.User) arrayList.get(0), true), rjc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = jh6.a0(null, null, 2131749418, jh6.a0(null, null, 2131749420, rjc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.G2.setText(am.V2(a0));
        this.G2.append("\n");
        this.G2.append("\n");
        int size2 = arrayList.size();
        hc6 hc6Var2 = this.G2;
        if (size2 == 1) {
            hc6Var2.append(am.V2(jh6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749433, rjc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            hc6Var2.append(am.V2(jh6.M0(2131749434, "GiftPremiumGiftsSentStatus")));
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
