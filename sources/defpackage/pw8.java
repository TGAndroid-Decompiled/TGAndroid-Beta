package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class pw8 extends yv8 {
    public final ArrayList H2;

    public pw8(e eVar, int i, ArrayList arrayList, k0c k0cVar) {
        super(eVar, i, null, null, null, k0cVar);
        ArrayList arrayList2 = new ArrayList();
        this.H2 = arrayList2;
        arrayList2.addAll(arrayList);
        b1();
        this.R0 = false;
        this.t0 = false;
        this.r0 = 0;
        p8 p8Var = new p8(getContext(), this.H0);
        p8Var.setOnClickListener(new aw8(this, (byte) 2));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, n6f.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        bi9 bi9Var = this.j1;
        int i2 = this.s0;
        bi9Var.setPadding(i2, 0, i2, bm.M(64.0f));
        Context context = getContext();
        int i3 = ow8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, n6f.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            ow8 ow8Var = new ow8(context, 47.0f);
            ow8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            ad0 ad0Var = ow8Var.e;
            ad0Var.q(user);
            ow8Var.a.g(user, ad0Var);
            frameLayout2.addView(ow8Var, 0, n6f.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, n6f.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                ow8 ow8Var2 = new ow8(context, 41.5f);
                ad0 ad0Var2 = ow8Var2.e;
                ad0Var2.q(user2);
                ow8Var2.a.g(user2, ad0Var2);
                frameLayout2.addView(ow8Var2, 0, n6f.e(83, 83, 17));
                ow8Var2.setTranslationX(bm.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    nw8 nw8Var = ow8Var2.b;
                    nw8Var.setAlpha(1.0f);
                    nw8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * bm.M(14.5f));
        }
        this.s2 = frameLayout;
        F();
    }

    public static void c1(ArrayList arrayList) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        pw8 pw8Var = new pw8(R, znc.t0, arrayList, R.getResourceProvider());
        pw8Var.A2 = true;
        pw8Var.B2 = true;
        pw8Var.show();
    }

    @Override
    public final void U0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new sj((byte) 11));
            view.setClipToOutline(true);
            r1c.h(p0c.U6, this.H0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -bm.M(6.0f);
        }
    }

    @Override
    public final void V0(d1c d1cVar) {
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
        d1cVar.addView(view, n6f.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void a1(boolean z) {
        String a0;
        this.F2[0].setTextSize(1, 20.0f);
        this.G2.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        this.G2.setLineSpacing(bm.M(2.0f), 1.0f);
        ud6 ud6Var = this.F2[0];
        ArrayList arrayList = this.H2;
        ud6Var.setText(wi6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = bm.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = bm.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = wi6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", wi6.a0("GiftPremiumUsersThree", null, 2131749368, moc.k((TLRPC.User) arrayList.get(0), true), moc.k((TLRPC.User) arrayList.get(1), true), moc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = wi6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749372, wi6.a0("GiftPremiumUsersThree", null, 2131749368, moc.k((TLRPC.User) arrayList.get(0), true), moc.k((TLRPC.User) arrayList.get(1), true), moc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = wi6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749372, wi6.a0("GiftPremiumUsersTwo", null, 2131749367, moc.k((TLRPC.User) arrayList.get(0), true), moc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = wi6.a0(null, null, 2131749372, wi6.a0(null, null, 2131749374, moc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.G2.setText(bm.W2(a0));
        this.G2.append("\n");
        this.G2.append("\n");
        int size2 = arrayList.size();
        ud6 ud6Var2 = this.G2;
        if (size2 == 1) {
            ud6Var2.append(bm.W2(wi6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749387, moc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            ud6Var2.append(bm.W2(wi6.M0(2131749388, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override
    public final void b1() {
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
