package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mu8 extends xt8 {
    public final ArrayList K2;

    public mu8(e eVar, int i, ArrayList arrayList, wie wieVar) {
        super(eVar, i, null, null, null, wieVar);
        ArrayList arrayList2 = new ArrayList();
        this.K2 = arrayList2;
        arrayList2.addAll(arrayList);
        b1();
        this.U0 = false;
        this.w0 = false;
        this.u0 = 0;
        n8 n8Var = new n8(getContext(), this.K0);
        n8Var.setOnClickListener(new fr8(this, (byte) 4));
        n8Var.setCloseStyle(true);
        this.b.addView(n8Var, nqh.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        kf9 kf9Var = this.m1;
        int i2 = this.v0;
        kf9Var.setPadding(i2, 0, i2, nm.M(64.0f));
        Context context = getContext();
        int i3 = b54.h;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, nqh.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            b54 b54Var = new b54(context, 47.0f);
            b54Var.b = false;
            qzc qzcVar = (qzc) arrayList2.get(0);
            sd0 sd0Var = (sd0) b54Var.f;
            sd0Var.p(qzcVar);
            ((cg0) b54Var.c).g(qzcVar, sd0Var);
            frameLayout2.addView(b54Var, 0, nqh.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, nqh.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                qzc qzcVar2 = (qzc) arrayList2.get(i5);
                b54 b54Var2 = new b54(context, 41.5f);
                lu8 lu8Var = (lu8) b54Var2.d;
                sd0 sd0Var2 = (sd0) b54Var2.f;
                sd0Var2.p(qzcVar2);
                ((cg0) b54Var2.c).g(qzcVar2, sd0Var2);
                frameLayout2.addView(b54Var2, 0, nqh.e(83, 83, 17));
                b54Var2.setTranslationX(nm.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    lu8Var.setAlpha(1.0f);
                    lu8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * nm.M(14.5f));
        }
        this.v2 = frameLayout;
        D();
    }

    public static void c1(ArrayList arrayList) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        mu8 mu8Var = new mu8(R, b6f.w0, arrayList, R.getResourceProvider());
        mu8Var.D2 = true;
        mu8Var.E2 = true;
        mu8Var.show();
    }

    @Override
    public final void U0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new hk((byte) 10));
            view.setClipToOutline(true);
            cke.h(aje.U6, this.K0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -nm.M(6.0f);
        }
    }

    @Override
    public final void V0(oje ojeVar) {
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
        ojeVar.addView(view, nqh.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void a1(boolean z) {
        String a0;
        this.I2[0].setTextSize(1, 20.0f);
        this.J2.setPadding(nm.M(30.0f), 0, nm.M(30.0f), 0);
        this.J2.setLineSpacing(nm.M(2.0f), 1.0f);
        kd6 kd6Var = this.I2[0];
        ArrayList arrayList = this.K2;
        kd6Var.setText(ki6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = nm.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = nm.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = ki6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", ki6.a0("GiftPremiumUsersThree", null, 2131749338, n6f.k((qzc) arrayList.get(0), true), n6f.k((qzc) arrayList.get(1), true), n6f.k((qzc) arrayList.get(2), true)));
                } else {
                    a0 = ki6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, ki6.a0("GiftPremiumUsersThree", null, 2131749338, n6f.k((qzc) arrayList.get(0), true), n6f.k((qzc) arrayList.get(1), true), n6f.k((qzc) arrayList.get(2), true)));
                }
            } else {
                a0 = ki6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, ki6.a0("GiftPremiumUsersTwo", null, 2131749337, n6f.k((qzc) arrayList.get(0), true), n6f.k((qzc) arrayList.get(1), true)));
            }
        } else {
            a0 = ki6.a0(null, null, 2131749342, ki6.a0(null, null, 2131749344, n6f.k((qzc) arrayList.get(0), true)));
        }
        this.J2.setText(nm.X2(a0));
        this.J2.append("\n");
        this.J2.append("\n");
        int size2 = arrayList.size();
        kd6 kd6Var2 = this.J2;
        if (size2 == 1) {
            kd6Var2.append(nm.X2(ki6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749357, n6f.k((qzc) arrayList.get(0), true))));
        } else {
            kd6Var2.append(nm.X2(ki6.M0(2131749358, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override
    public final void b1() {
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
