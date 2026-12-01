package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qq8 extends aq8 {
    public final ArrayList H2;

    public qq8(e eVar, int i, ArrayList arrayList, ysb ysbVar) {
        super(eVar, i, null, null, null, ysbVar);
        ArrayList arrayList2 = new ArrayList();
        this.H2 = arrayList2;
        arrayList2.addAll(arrayList);
        a1();
        this.R0 = false;
        this.t0 = false;
        this.r0 = 0;
        n8 n8Var = new n8(getContext(), this.H0);
        n8Var.setOnClickListener(new xu7(this, (byte) 27));
        n8Var.setCloseStyle(true);
        this.b.addView(n8Var, uxe.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        tb9 tb9Var = this.j1;
        int i2 = this.s0;
        tb9Var.setPadding(i2, 0, i2, gl.M(64.0f));
        Context context = getContext();
        int i3 = pq8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, uxe.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            pq8 pq8Var = new pq8(context, 47.0f);
            pq8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            bc0 bc0Var = pq8Var.e;
            bc0Var.q(user);
            pq8Var.a.g(user, bc0Var);
            frameLayout2.addView(pq8Var, 0, uxe.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, uxe.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                pq8 pq8Var2 = new pq8(context, 41.5f);
                bc0 bc0Var2 = pq8Var2.e;
                bc0Var2.q(user2);
                pq8Var2.a.g(user2, bc0Var2);
                frameLayout2.addView(pq8Var2, 0, uxe.e(83, 83, 17));
                pq8Var2.setTranslationX(gl.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    oq8 oq8Var = pq8Var2.b;
                    oq8Var.setAlpha(1.0f);
                    oq8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * gl.M(14.5f));
        }
        this.s2 = frameLayout;
        G();
    }

    public static void b1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        qq8 qq8Var = new qq8(Q, bgc.t0, arrayList, Q.getResourceProvider());
        qq8Var.A2 = true;
        qq8Var.B2 = true;
        qq8Var.show();
    }

    @Override
    public final void T0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new xi((byte) 11));
            view.setClipToOutline(true);
            aub.h(ctb.a7, this.H0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -gl.M(6.0f);
        }
    }

    @Override
    public final void U0(qtb qtbVar) {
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
        qtbVar.addView(view, uxe.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void Z0(boolean z) {
        String a0;
        this.F2[0].setTextSize(1, 20.0f);
        this.G2.setPadding(gl.M(30.0f), 0, gl.M(30.0f), 0);
        this.G2.setLineSpacing(gl.M(2.0f), 1.0f);
        t96 t96Var = this.F2[0];
        ArrayList arrayList = this.H2;
        t96Var.setText(ve6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = gl.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = gl.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = ve6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", ve6.a0("GiftPremiumUsersThree", null, 2131749430, ogc.k((TLRPC.User) arrayList.get(0), true), ogc.k((TLRPC.User) arrayList.get(1), true), ogc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = ve6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, ve6.a0("GiftPremiumUsersThree", null, 2131749430, ogc.k((TLRPC.User) arrayList.get(0), true), ogc.k((TLRPC.User) arrayList.get(1), true), ogc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = ve6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749434, ve6.a0("GiftPremiumUsersTwo", null, 2131749429, ogc.k((TLRPC.User) arrayList.get(0), true), ogc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = ve6.a0(null, null, 2131749434, ve6.a0(null, null, 2131749436, ogc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.G2.setText(gl.T2(a0));
        this.G2.append("\n");
        this.G2.append("\n");
        int size2 = arrayList.size();
        t96 t96Var2 = this.G2;
        if (size2 == 1) {
            t96Var2.append(gl.T2(ve6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749449, ogc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            t96Var2.append(gl.T2(ve6.M0(2131749450, "GiftPremiumGiftsSentStatus")));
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
