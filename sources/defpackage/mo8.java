package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mo8 extends wn8 {
    public final ArrayList L2;

    public mo8(e eVar, int i, ArrayList arrayList, wqb wqbVar) {
        super(eVar, i, null, null, null, wqbVar);
        ArrayList arrayList2 = new ArrayList();
        this.L2 = arrayList2;
        arrayList2.addAll(arrayList);
        g1();
        this.T0 = false;
        this.v0 = false;
        this.t0 = 0;
        n8 n8Var = new n8(getContext(), this.J0);
        n8Var.setOnClickListener(new b97(this, (byte) 29));
        n8Var.setCloseStyle(true);
        this.b.addView(n8Var, dve.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        u99 u99Var = this.n1;
        int i2 = this.u0;
        u99Var.setPadding(i2, 0, i2, hm.L(64.0f));
        Context context = getContext();
        int i3 = lo8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, dve.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            lo8 lo8Var = new lo8(context, 47.0f);
            lo8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            rc0 rc0Var = lo8Var.e;
            rc0Var.q(user);
            lo8Var.a.g(user, rc0Var);
            frameLayout2.addView(lo8Var, 0, dve.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, dve.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                lo8 lo8Var2 = new lo8(context, 41.5f);
                rc0 rc0Var2 = lo8Var2.e;
                rc0Var2.q(user2);
                lo8Var2.a.g(user2, rc0Var2);
                frameLayout2.addView(lo8Var2, 0, dve.e(83, 83, 17));
                lo8Var2.setTranslationX(hm.L(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    ko8 ko8Var = lo8Var2.b;
                    ko8Var.setAlpha(1.0f);
                    ko8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * hm.L(14.5f));
        }
        this.w2 = frameLayout;
        J();
    }

    public static void h1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        mo8 mo8Var = new mo8(Q, aec.t0, arrayList, Q.getResourceProvider());
        mo8Var.E2 = true;
        mo8Var.F2 = true;
        mo8Var.show();
    }

    @Override
    public final void Z0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new yj((byte) 11));
            view.setClipToOutline(true);
            asb.h(brb.a7, this.J0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -hm.L(6.0f);
        }
    }

    @Override
    public final void a1(qrb qrbVar) {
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
        qrbVar.addView(view, dve.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void f1(boolean z) {
        String a0;
        this.J2[0].setTextSize(1, 20.0f);
        this.K2.setPadding(hm.L(30.0f), 0, hm.L(30.0f), 0);
        this.K2.setLineSpacing(hm.L(2.0f), 1.0f);
        n86 n86Var = this.J2[0];
        ArrayList arrayList = this.L2;
        n86Var.setText(nd6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).bottomMargin = hm.L(16.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).topMargin = hm.L(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = nd6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", nd6.a0("GiftPremiumUsersThree", null, 2131749406, nec.k((TLRPC.User) arrayList.get(0), true), nec.k((TLRPC.User) arrayList.get(1), true), nec.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = nd6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749410, nd6.a0("GiftPremiumUsersThree", null, 2131749406, nec.k((TLRPC.User) arrayList.get(0), true), nec.k((TLRPC.User) arrayList.get(1), true), nec.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = nd6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749410, nd6.a0("GiftPremiumUsersTwo", null, 2131749405, nec.k((TLRPC.User) arrayList.get(0), true), nec.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = nd6.a0(null, null, 2131749410, nd6.a0(null, null, 2131749412, nec.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.K2.setText(hm.S2(a0));
        this.K2.append("\n");
        this.K2.append("\n");
        int size2 = arrayList.size();
        n86 n86Var2 = this.K2;
        if (size2 == 1) {
            n86Var2.append(hm.S2(nd6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749425, nec.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            n86Var2.append(hm.S2(nd6.M0(2131749426, "GiftPremiumGiftsSentStatus")));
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
