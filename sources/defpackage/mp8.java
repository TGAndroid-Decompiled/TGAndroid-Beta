package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mp8 extends wo8 {
    public final ArrayList L2;

    public mp8(e eVar, int i, ArrayList arrayList, trb trbVar) {
        super(eVar, i, null, null, null, trbVar);
        ArrayList arrayList2 = new ArrayList();
        this.L2 = arrayList2;
        arrayList2.addAll(arrayList);
        g1();
        this.T0 = false;
        this.v0 = false;
        this.t0 = 0;
        n8 n8Var = new n8(getContext(), this.J0);
        n8Var.setOnClickListener(new tt7(this, (byte) 27));
        n8Var.setCloseStyle(true);
        this.b.addView(n8Var, rwe.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        ra9 ra9Var = this.n1;
        int i2 = this.u0;
        ra9Var.setPadding(i2, 0, i2, hl.M(64.0f));
        Context context = getContext();
        int i3 = lp8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, rwe.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            lp8 lp8Var = new lp8(context, 47.0f);
            lp8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            rb0 rb0Var = lp8Var.e;
            rb0Var.q(user);
            lp8Var.a.g(user, rb0Var);
            frameLayout2.addView(lp8Var, 0, rwe.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, rwe.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                lp8 lp8Var2 = new lp8(context, 41.5f);
                rb0 rb0Var2 = lp8Var2.e;
                rb0Var2.q(user2);
                lp8Var2.a.g(user2, rb0Var2);
                frameLayout2.addView(lp8Var2, 0, rwe.e(83, 83, 17));
                lp8Var2.setTranslationX(hl.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    kp8 kp8Var = lp8Var2.b;
                    kp8Var.setAlpha(1.0f);
                    kp8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * hl.M(14.5f));
        }
        this.w2 = frameLayout;
        J();
    }

    public static void h1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        mp8 mp8Var = new mp8(Q, wec.t0, arrayList, Q.getResourceProvider());
        mp8Var.E2 = true;
        mp8Var.F2 = true;
        mp8Var.show();
    }

    @Override
    public final void Z0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new yi((byte) 11));
            view.setClipToOutline(true);
            vsb.h(xrb.a7, this.J0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -hl.M(6.0f);
        }
    }

    @Override
    public final void a1(lsb lsbVar) {
        int i;
        float f;
        float f2;
        View view = this.w2;
        ArrayList arrayList = this.L2;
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
        lsbVar.addView(view, rwe.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void f1(boolean z) {
        String a0;
        this.J2[0].setTextSize(1, 20.0f);
        this.K2.setPadding(hl.M(30.0f), 0, hl.M(30.0f), 0);
        this.K2.setLineSpacing(hl.M(2.0f), 1.0f);
        v86 v86Var = this.J2[0];
        ArrayList arrayList = this.L2;
        v86Var.setText(xd6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).bottomMargin = hl.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).topMargin = hl.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = xd6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", xd6.a0("GiftPremiumUsersThree", null, 2131749430, jfc.k((TLRPC.User) arrayList.get(0), true), jfc.k((TLRPC.User) arrayList.get(1), true), jfc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = xd6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, xd6.a0("GiftPremiumUsersThree", null, 2131749430, jfc.k((TLRPC.User) arrayList.get(0), true), jfc.k((TLRPC.User) arrayList.get(1), true), jfc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = xd6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, xd6.a0("GiftPremiumUsersTwo", null, 2131749429, jfc.k((TLRPC.User) arrayList.get(0), true), jfc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = xd6.a0(null, null, 2131749434, xd6.a0(null, null, 2131749436, jfc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.K2.setText(hl.T2(a0));
        this.K2.append("\n");
        this.K2.append("\n");
        int size2 = arrayList.size();
        v86 v86Var2 = this.K2;
        if (size2 == 1) {
            v86Var2.append(hl.T2(xd6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749449, jfc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            v86Var2.append(hl.T2(xd6.M0(2131749450, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override
    public final void g1() {
        this.a2 = 1;
        this.b2 = 0;
        this.e2 = 1;
        int size = this.S1.size();
        int i = 1 + size;
        this.f2 = i;
        this.a2 = size + 2;
        this.i2 = i;
    }
}
