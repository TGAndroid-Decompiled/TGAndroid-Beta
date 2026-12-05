package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ps8 extends zr8 {
    public final ArrayList H2;

    public ps8(e eVar, int i, ArrayList arrayList, hvb hvbVar) {
        super(eVar, i, null, null, null, hvbVar);
        ArrayList arrayList2 = new ArrayList();
        this.H2 = arrayList2;
        arrayList2.addAll(arrayList);
        a1();
        this.R0 = false;
        this.t0 = false;
        this.r0 = 0;
        o8 o8Var = new o8(getContext(), this.H0);
        o8Var.setOnClickListener(new is7(this, (byte) 28));
        o8Var.setCloseStyle(true);
        this.b.addView(o8Var, j0f.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        td9 td9Var = this.j1;
        int i2 = this.s0;
        td9Var.setPadding(i2, 0, i2, pl.M(64.0f));
        Context context = getContext();
        int i3 = os8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, j0f.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            os8 os8Var = new os8(context, 47.0f);
            os8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            pc0 pc0Var = os8Var.e;
            pc0Var.q(user);
            os8Var.a.g(user, pc0Var);
            frameLayout2.addView(os8Var, 0, j0f.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, j0f.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                os8 os8Var2 = new os8(context, 41.5f);
                pc0 pc0Var2 = os8Var2.e;
                pc0Var2.q(user2);
                os8Var2.a.g(user2, pc0Var2);
                frameLayout2.addView(os8Var2, 0, j0f.e(83, 83, 17));
                os8Var2.setTranslationX(pl.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    ns8 ns8Var = os8Var2.b;
                    ns8Var.setAlpha(1.0f);
                    ns8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * pl.M(14.5f));
        }
        this.s2 = frameLayout;
        F();
    }

    public static void b1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        ps8 ps8Var = new ps8(Q, nic.t0, arrayList, Q.getResourceProvider());
        ps8Var.A2 = true;
        ps8Var.B2 = true;
        ps8Var.show();
    }

    @Override
    public final void T0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new gj((byte) 11));
            view.setClipToOutline(true);
            jwb.h(lvb.a7, this.H0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -pl.M(6.0f);
        }
    }

    @Override
    public final void U0(zvb zvbVar) {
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
        zvbVar.addView(view, j0f.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void Z0(boolean z) {
        String a0;
        this.F2[0].setTextSize(1, 20.0f);
        this.G2.setPadding(pl.M(30.0f), 0, pl.M(30.0f), 0);
        this.G2.setLineSpacing(pl.M(2.0f), 1.0f);
        ya6 ya6Var = this.F2[0];
        ArrayList arrayList = this.H2;
        ya6Var.setText(ag6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = pl.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = pl.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = ag6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", ag6.a0("GiftPremiumUsersThree", null, 2131749430, bjc.k((TLRPC.User) arrayList.get(0), true), bjc.k((TLRPC.User) arrayList.get(1), true), bjc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = ag6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, ag6.a0("GiftPremiumUsersThree", null, 2131749430, bjc.k((TLRPC.User) arrayList.get(0), true), bjc.k((TLRPC.User) arrayList.get(1), true), bjc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = ag6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, ag6.a0("GiftPremiumUsersTwo", null, 2131749429, bjc.k((TLRPC.User) arrayList.get(0), true), bjc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = ag6.a0(null, null, 2131749434, ag6.a0(null, null, 2131749436, bjc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.G2.setText(pl.U2(a0));
        this.G2.append("\n");
        this.G2.append("\n");
        int size2 = arrayList.size();
        ya6 ya6Var2 = this.G2;
        if (size2 == 1) {
            ya6Var2.append(pl.U2(ag6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749449, bjc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            ya6Var2.append(pl.U2(ag6.M0(2131749450, "GiftPremiumGiftsSentStatus")));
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
