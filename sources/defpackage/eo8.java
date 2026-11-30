package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class eo8 extends on8 {
    public final ArrayList L2;

    public eo8(e eVar, int i, ArrayList arrayList, kqb kqbVar) {
        super(eVar, i, null, null, null, kqbVar);
        ArrayList arrayList2 = new ArrayList();
        this.L2 = arrayList2;
        arrayList2.addAll(arrayList);
        g1();
        this.T0 = false;
        this.v0 = false;
        this.t0 = 0;
        n8 n8Var = new n8(getContext(), this.J0);
        n8Var.setOnClickListener(new ls7(this, (byte) 27));
        n8Var.setCloseStyle(true);
        this.b.addView(n8Var, que.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        l99 l99Var = this.n1;
        int i2 = this.u0;
        l99Var.setPadding(i2, 0, i2, gl.M(64.0f));
        Context context = getContext();
        int i3 = do8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, que.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            do8 do8Var = new do8(context, 47.0f);
            do8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            rb0 rb0Var = do8Var.e;
            rb0Var.q(user);
            do8Var.a.g(user, rb0Var);
            frameLayout2.addView(do8Var, 0, que.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, que.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                do8 do8Var2 = new do8(context, 41.5f);
                rb0 rb0Var2 = do8Var2.e;
                rb0Var2.q(user2);
                do8Var2.a.g(user2, rb0Var2);
                frameLayout2.addView(do8Var2, 0, que.e(83, 83, 17));
                do8Var2.setTranslationX(gl.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    co8 co8Var = do8Var2.b;
                    co8Var.setAlpha(1.0f);
                    co8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * gl.M(14.5f));
        }
        this.w2 = frameLayout;
        J();
    }

    public static void h1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        eo8 eo8Var = new eo8(Q, pdc.t0, arrayList, Q.getResourceProvider());
        eo8Var.E2 = true;
        eo8Var.F2 = true;
        eo8Var.show();
    }

    @Override
    public final void Z0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new xi((byte) 11));
            view.setClipToOutline(true);
            nrb.h(pqb.a7, this.J0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -gl.M(6.0f);
        }
    }

    @Override
    public final void a1(drb drbVar) {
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
        drbVar.addView(view, que.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void f1(boolean z) {
        String a0;
        this.J2[0].setTextSize(1, 20.0f);
        this.K2.setPadding(gl.M(30.0f), 0, gl.M(30.0f), 0);
        this.K2.setLineSpacing(gl.M(2.0f), 1.0f);
        s76 s76Var = this.J2[0];
        ArrayList arrayList = this.L2;
        s76Var.setText(sc6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).bottomMargin = gl.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.K2.getLayoutParams()).topMargin = gl.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = sc6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", sc6.a0("GiftPremiumUsersThree", null, 2131749430, cec.k((TLRPC.User) arrayList.get(0), true), cec.k((TLRPC.User) arrayList.get(1), true), cec.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = sc6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, sc6.a0("GiftPremiumUsersThree", null, 2131749430, cec.k((TLRPC.User) arrayList.get(0), true), cec.k((TLRPC.User) arrayList.get(1), true), cec.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = sc6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, sc6.a0("GiftPremiumUsersTwo", null, 2131749429, cec.k((TLRPC.User) arrayList.get(0), true), cec.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = sc6.a0(null, null, 2131749434, sc6.a0(null, null, 2131749436, cec.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.K2.setText(gl.T2(a0));
        this.K2.append("\n");
        this.K2.append("\n");
        int size2 = arrayList.size();
        s76 s76Var2 = this.K2;
        if (size2 == 1) {
            s76Var2.append(gl.T2(sc6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749449, cec.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            s76Var2.append(gl.T2(sc6.M0(2131749450, "GiftPremiumGiftsSentStatus")));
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
