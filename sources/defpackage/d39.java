package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d39 extends n29 {
    public final ArrayList K2;

    public d39(e eVar, int i, ArrayList arrayList, h8c h8cVar) {
        super(eVar, i, null, null, null, h8cVar);
        ArrayList arrayList2 = new ArrayList();
        this.K2 = arrayList2;
        arrayList2.addAll(arrayList);
        b1();
        this.U0 = false;
        this.w0 = false;
        this.u0 = 0;
        p8 p8Var = new p8(getContext(), this.K0);
        p8Var.setOnClickListener(new h29(this, (byte) 3));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, mgf.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        uo9 uo9Var = this.m1;
        int i2 = this.v0;
        uo9Var.setPadding(i2, 0, i2, cn.M(64.0f));
        Context context = getContext();
        int i3 = c39.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, mgf.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            c39 c39Var = new c39(context, 47.0f);
            c39Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            le0 le0Var = c39Var.e;
            le0Var.q(user);
            c39Var.a.g(user, le0Var);
            frameLayout2.addView(c39Var, 0, mgf.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, mgf.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                c39 c39Var2 = new c39(context, 41.5f);
                le0 le0Var2 = c39Var2.e;
                le0Var2.q(user2);
                c39Var2.a.g(user2, le0Var2);
                frameLayout2.addView(c39Var2, 0, mgf.e(83, 83, 17));
                c39Var2.setTranslationX(cn.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    b39 b39Var = c39Var2.b;
                    b39Var.setAlpha(1.0f);
                    b39Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * cn.M(14.5f));
        }
        this.v2 = frameLayout;
        E();
    }

    public static void c1(ArrayList arrayList) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        d39 d39Var = new d39(R, hwc.w0, arrayList, R.getResourceProvider());
        d39Var.D2 = true;
        d39Var.E2 = true;
        d39Var.show();
    }

    @Override
    public final void U0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new tk((byte) 9));
            view.setClipToOutline(true);
            n9c.h(l8c.U6, this.K0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -cn.M(6.0f);
        }
    }

    @Override
    public final void V0(z8c z8cVar) {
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
        z8cVar.addView(view, mgf.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void a1(boolean z) {
        String a0;
        this.I2[0].setTextSize(1, 20.0f);
        this.J2.setPadding(cn.M(30.0f), 0, cn.M(30.0f), 0);
        this.J2.setLineSpacing(cn.M(2.0f), 1.0f);
        vj6 vj6Var = this.I2[0];
        ArrayList arrayList = this.K2;
        vj6Var.setText(xo6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = cn.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = cn.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = xo6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", xo6.a0("GiftPremiumUsersThree", null, 2131749335, uwc.k((TLRPC.User) arrayList.get(0), true), uwc.k((TLRPC.User) arrayList.get(1), true), uwc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = xo6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749339, xo6.a0("GiftPremiumUsersThree", null, 2131749335, uwc.k((TLRPC.User) arrayList.get(0), true), uwc.k((TLRPC.User) arrayList.get(1), true), uwc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = xo6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749339, xo6.a0("GiftPremiumUsersTwo", null, 2131749334, uwc.k((TLRPC.User) arrayList.get(0), true), uwc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = xo6.a0(null, null, 2131749339, xo6.a0(null, null, 2131749341, uwc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.J2.setText(cn.W2(a0));
        this.J2.append("\n");
        this.J2.append("\n");
        int size2 = arrayList.size();
        vj6 vj6Var2 = this.J2;
        if (size2 == 1) {
            vj6Var2.append(cn.W2(xo6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749354, uwc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            vj6Var2.append(cn.W2(xo6.M0(2131749355, "GiftPremiumGiftsSentStatus")));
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
