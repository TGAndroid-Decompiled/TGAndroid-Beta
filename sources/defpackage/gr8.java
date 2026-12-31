package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gr8 extends sq8 {
    public final ArrayList K2;

    public gr8(e eVar, int i, ArrayList arrayList, wue wueVar) {
        super(eVar, i, null, null, null, wueVar);
        ArrayList arrayList2 = new ArrayList();
        this.K2 = arrayList2;
        arrayList2.addAll(arrayList);
        b1();
        this.U0 = false;
        this.w0 = false;
        this.u0 = 0;
        p8 p8Var = new p8(getContext(), this.K0);
        p8Var.setOnClickListener(new bo8(this, (byte) 4));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, g2i.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        rb9 rb9Var = this.m1;
        int i2 = this.v0;
        rb9Var.setPadding(i2, 0, i2, pm.M(64.0f));
        Context context = getContext();
        int i3 = g34.h;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, g2i.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            g34 g34Var = new g34(context, 47.0f);
            g34Var.b = false;
            s8d s8dVar = (s8d) arrayList2.get(0);
            nd0 nd0Var = (nd0) g34Var.f;
            nd0Var.p(s8dVar);
            ((wf0) g34Var.c).g(s8dVar, nd0Var);
            frameLayout2.addView(g34Var, 0, g2i.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, g2i.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                s8d s8dVar2 = (s8d) arrayList2.get(i5);
                g34 g34Var2 = new g34(context, 41.5f);
                fr8 fr8Var = (fr8) g34Var2.d;
                nd0 nd0Var2 = (nd0) g34Var2.f;
                nd0Var2.p(s8dVar2);
                ((wf0) g34Var2.c).g(s8dVar2, nd0Var2);
                frameLayout2.addView(g34Var2, 0, g2i.e(83, 83, 17));
                g34Var2.setTranslationX(pm.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    fr8Var.setAlpha(1.0f);
                    fr8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * pm.M(14.5f));
        }
        this.v2 = frameLayout;
        D();
    }

    public static void c1(ArrayList arrayList) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        gr8 gr8Var = new gr8(R, zhf.w0, arrayList, R.getResourceProvider());
        gr8Var.D2 = true;
        gr8Var.E2 = true;
        gr8Var.show();
    }

    @Override
    public final void U0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new jk((byte) 10));
            view.setClipToOutline(true);
            bwe.h(ave.U6, this.K0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -pm.M(6.0f);
        }
    }

    @Override
    public final void V0(nve nveVar) {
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
        nveVar.addView(view, g2i.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void a1(boolean z) {
        String a0;
        this.I2[0].setTextSize(1, 20.0f);
        this.J2.setPadding(pm.M(30.0f), 0, pm.M(30.0f), 0);
        this.J2.setLineSpacing(pm.M(2.0f), 1.0f);
        aa6 aa6Var = this.I2[0];
        ArrayList arrayList = this.K2;
        aa6Var.setText(rf6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = pm.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = pm.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = rf6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", rf6.a0("GiftPremiumUsersThree", null, 2131749338, iif.k((s8d) arrayList.get(0), true), iif.k((s8d) arrayList.get(1), true), iif.k((s8d) arrayList.get(2), true)));
                } else {
                    a0 = rf6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, rf6.a0("GiftPremiumUsersThree", null, 2131749338, iif.k((s8d) arrayList.get(0), true), iif.k((s8d) arrayList.get(1), true), iif.k((s8d) arrayList.get(2), true)));
                }
            } else {
                a0 = rf6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, rf6.a0("GiftPremiumUsersTwo", null, 2131749337, iif.k((s8d) arrayList.get(0), true), iif.k((s8d) arrayList.get(1), true)));
            }
        } else {
            a0 = rf6.a0(null, null, 2131749342, rf6.a0(null, null, 2131749344, iif.k((s8d) arrayList.get(0), true)));
        }
        this.J2.setText(pm.X2(a0));
        this.J2.append("\n");
        this.J2.append("\n");
        int size2 = arrayList.size();
        aa6 aa6Var2 = this.J2;
        if (size2 == 1) {
            aa6Var2.append(pm.X2(rf6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749357, iif.k((s8d) arrayList.get(0), true))));
        } else {
            aa6Var2.append(pm.X2(rf6.M0(2131749358, "GiftPremiumGiftsSentStatus")));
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
