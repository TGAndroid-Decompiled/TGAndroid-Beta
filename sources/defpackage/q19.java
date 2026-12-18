package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q19 extends z09 {
    public final ArrayList K2;

    public q19(e eVar, int i, ArrayList arrayList, f6c f6cVar) {
        super(eVar, i, null, null, null, f6cVar);
        ArrayList arrayList2 = new ArrayList();
        this.K2 = arrayList2;
        arrayList2.addAll(arrayList);
        a1();
        this.U0 = false;
        this.w0 = false;
        this.u0 = 0;
        p8 p8Var = new p8(getContext(), this.K0);
        p8Var.setOnClickListener(new b19(this, (byte) 2));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, zdf.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        bn9 bn9Var = this.m1;
        int i2 = this.v0;
        bn9Var.setPadding(i2, 0, i2, cm.M(64.0f));
        Context context = getContext();
        int i3 = p19.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, zdf.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            p19 p19Var = new p19(context, 47.0f);
            p19Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            ld0 ld0Var = p19Var.e;
            ld0Var.q(user);
            p19Var.a.g(user, ld0Var);
            frameLayout2.addView(p19Var, 0, zdf.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, zdf.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                p19 p19Var2 = new p19(context, 41.5f);
                ld0 ld0Var2 = p19Var2.e;
                ld0Var2.q(user2);
                p19Var2.a.g(user2, ld0Var2);
                frameLayout2.addView(p19Var2, 0, zdf.e(83, 83, 17));
                p19Var2.setTranslationX(cm.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    o19 o19Var = p19Var2.b;
                    o19Var.setAlpha(1.0f);
                    o19Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * cm.M(14.5f));
        }
        this.v2 = frameLayout;
        D();
    }

    public static void b1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        q19 q19Var = new q19(Q, ztc.w0, arrayList, Q.getResourceProvider());
        q19Var.D2 = true;
        q19Var.E2 = true;
        q19Var.show();
    }

    @Override
    public final void T0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new tj((byte) 9));
            view.setClipToOutline(true);
            m7c.h(j6c.U6, this.K0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -cm.M(6.0f);
        }
    }

    @Override
    public final void U0(y6c y6cVar) {
        int i;
        float f;
        float f2;
        View view = this.v2;
        ArrayList arrayList = this.K2;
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
        y6cVar.addView(view, zdf.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void Z0(boolean z) {
        String a0;
        this.I2[0].setTextSize(1, 20.0f);
        this.J2.setPadding(cm.M(30.0f), 0, cm.M(30.0f), 0);
        this.J2.setLineSpacing(cm.M(2.0f), 1.0f);
        mi6 mi6Var = this.I2[0];
        ArrayList arrayList = this.K2;
        mi6Var.setText(on6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = cm.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = cm.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = on6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", on6.a0("GiftPremiumUsersThree", null, 2131749381, muc.k((TLRPC.User) arrayList.get(0), true), muc.k((TLRPC.User) arrayList.get(1), true), muc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = on6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749385, on6.a0("GiftPremiumUsersThree", null, 2131749381, muc.k((TLRPC.User) arrayList.get(0), true), muc.k((TLRPC.User) arrayList.get(1), true), muc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = on6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749385, on6.a0("GiftPremiumUsersTwo", null, 2131749380, muc.k((TLRPC.User) arrayList.get(0), true), muc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = on6.a0(null, null, 2131749385, on6.a0(null, null, 2131749387, muc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.J2.setText(cm.V2(a0));
        this.J2.append("\n");
        this.J2.append("\n");
        int size2 = arrayList.size();
        mi6 mi6Var2 = this.J2;
        if (size2 == 1) {
            mi6Var2.append(cm.V2(on6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749400, muc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            mi6Var2.append(cm.V2(on6.M0(2131749401, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override
    public final void a1() {
        this.Z1 = 1;
        this.a2 = 0;
        this.d2 = 1;
        int size = this.R1.size();
        int i = 1 + size;
        this.e2 = i;
        this.Z1 = size + 2;
        this.h2 = i;
    }
}
