package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
public final class gz1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final int n;
    public final Object r;
    public final Object s;

    public gz1(sn6 sn6Var, TLObject tLObject, TLRPC.TL_error tL_error, lx8 lx8Var, int i, ox8 ox8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = sn6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = lx8Var;
        this.n = i;
        this.s = ox8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        rm0 rm0Var;
        char c;
        boolean z;
        txc txcVar;
        String str;
        boolean z2;
        rxc rxcVar;
        ArrayList arrayList;
        c cVar;
        ChatActivityEnterView chatActivityEnterView;
        txc txcVar2;
        m15 m15Var;
        float f;
        float f2;
        rm0 rm0Var2;
        jm0 jm0Var;
        int[] iArr;
        int[] iArr2;
        String H;
        byte b = this.a;
        int i = this.n;
        Object obj = this.r;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.s;
        Object obj5 = this.c;
        Object obj6 = this.d;
        Object obj7 = this.e;
        Object obj8 = this.b;
        switch (b) {
            case 0:
                c cVar2 = (c) obj8;
                lz1 lz1Var = (lz1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                nxc nxcVar = (nxc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                rxc rxcVar2 = (rxc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                gw1 gw1Var = chatActivityEnterView2.E3;
                m15 m15Var2 = new m15(context, lz1Var, chatActivityEnterView2.K4, new hz1(cVar2, frameLayout, (byte) 0));
                m15Var2.c0 = true;
                m15Var2.a0 = true;
                m15Var2.M = bm.M(220.0f);
                m15Var2.L = 0;
                int i2 = ChatActivityEnterView.U7;
                ac2 F0 = chatActivityEnterView2.F0();
                tm0 tm0Var = chatActivityEnterView2.K1;
                if (tm0Var != null && F0 != null && (rm0Var2 = F0.r) != null && (jm0Var = rm0Var2.w) != null) {
                    rm0Var = tm0Var.c(m15Var2, jm0Var, false);
                } else {
                    rm0Var = null;
                }
                m15Var2.S = rm0Var;
                m15Var2.W = new q11(m15Var2, nxcVar, (byte) 22);
                m15Var2.V = new ip1(nxcVar, frameLayout, lz1Var, (byte) 8);
                nxcVar.setLanguageMenuUp(true);
                int I0 = chatActivityEnterView2.I0(vxb.A6);
                int M = layoutParams.topMargin - bm.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (i4 < arrayList3.size() && arrayList3.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += bm.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = bm.M(8.0f);
                if (gw1Var != null && gw1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    gw1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = bm.M(8.0f) + gw1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - bm.M(8.0f);
                int M4 = (M3 - i5) - bm.M(12.0f);
                if (M < bm.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    m15Var2.T = i5;
                    m15Var2.U = M3;
                }
                int min = Math.min(i3, bm.M(286.0f));
                int M5 = bm.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new s8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (i6 < arrayList3.size()) {
                        txcVar = (txc) arrayList3.get(i6);
                    } else {
                        txcVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (txcVar != null) {
                        str = txcVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    f73 f73Var = xp3.J0;
                    m7 m7Var = new m7(context2, charSequence, str, I0, z2);
                    int i7 = I0;
                    FrameLayout frameLayout2 = frameLayout;
                    nxc nxcVar2 = nxcVar;
                    m7Var.setBackground(vxb.c0(vxb.p1(0.08f, i7), 2, -1));
                    if (txcVar == null) {
                        m7Var.setOnClickListener(new ue(m15Var2, rxcVar2, i6, (byte) 4));
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        txcVar2 = txcVar;
                        I0 = i7;
                        cVar = cVar2;
                        rxcVar = rxcVar2;
                        m15Var = m15Var2;
                    } else {
                        I0 = i7;
                        c cVar3 = cVar2;
                        rxcVar = rxcVar2;
                        arrayList = arrayList3;
                        cVar = cVar3;
                        chatActivityEnterView = chatActivityEnterView2;
                        txcVar2 = txcVar;
                        m15Var = m15Var2;
                        m7Var.setOnClickListener(new dg(cVar, txcVar2, I0, m15Var2, (byte) 3));
                    }
                    if (txcVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(-1, bm.M(f)));
                    i6++;
                    m15Var2 = m15Var;
                    rxcVar2 = rxcVar;
                    chatActivityEnterView2 = chatActivityEnterView;
                    nxcVar = nxcVar2;
                    cVar2 = cVar;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                nxc nxcVar3 = nxcVar;
                m15 m15Var3 = m15Var2;
                c cVar4 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                m15Var3.a(frameLayout4, Math.round(min2 / bm.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new au(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.w6 = m15Var3;
                m15Var3.R = new kp1(cVar4, m15Var3, nxcVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(m15Var3, new FrameLayout.LayoutParams(-1, -1));
                m15Var3.setFocusableInTouchMode(true);
                m15Var3.setOnKeyListener(new iz1(m15Var3, (byte) 0));
                m15Var3.requestFocus();
                m15Var3.g();
                return;
            case 1:
                c cVar5 = (c) obj8;
                nxc nxcVar4 = (nxc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                lz1 lz1Var2 = (lz1) obj7;
                RectF rectF = (RectF) obj4;
                rxc rxcVar3 = (rxc) obj;
                cVar5.getClass();
                nxcVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                lz1Var2.setLayoutParams(layoutParams2);
                lz1Var2.post(new gz1(cVar5, lz1Var2, frameLayout5, nxcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, rxcVar3));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                x76 x76Var = (x76) obj7;
                TLObject tLObject = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.D1;
                try {
                    x76Var.run();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (tLObject != null) {
                    ij7.s1(i).k4(authorizationform.users, false);
                    launchActivity.t0(new o98(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, str4, authorizationform, (TL_account.Password) tLObject));
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                x76 x76Var2 = (x76) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.D1;
                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        ij7.s1(launchActivity2.P).d4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity2.z0(this.n, x76Var2, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    x76Var2.run();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                launchActivity2.F0(dk.E(launchActivity2, fi6.M0(2131751413, null), fi6.M0(2131748613, null)));
                return;
            case 4:
                sn6 sn6Var = (sn6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                lx8 lx8Var = (lx8) obj5;
                ox8 ox8Var = (ox8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                io6 io6Var = sn6Var.w;
                o61 o61Var = sn6Var.b;
                zf4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    o61Var.i(fi6.a0(null, null, 2131745607, lx8Var.a), false, true);
                    if (i == 7) {
                        H = fi6.M0(2131745611, null);
                    } else {
                        H = fi6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    o61Var.g(H, false);
                    o61Var.setLoading(false);
                    o61Var.setOnClickListener(new hi(sn6Var, ox8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 10));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    sn6Var.e = "RESPONSE_FALSE";
                    new m41(io6Var.a0, null).H(2131624012, fi6.a0(null, null, 2131743436, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    sn6Var.e = tL_error.text;
                    new m41(io6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                a7b a7bVar = (a7b) obj8;
                ((boolean[]) obj7)[0] = true;
                a7bVar.Y((xa7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new k5b(a7bVar, (boolean[]) obj3, this.n, (qmc) obj2, (qmc) obj));
                return;
        }
    }

    public gz1(a7b a7bVar, boolean[] zArr, xa7 xa7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, qmc qmcVar, qmc qmcVar2) {
        this.a = (byte) 5;
        this.b = a7bVar;
        this.e = zArr;
        this.d = xa7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = qmcVar;
        this.r = qmcVar2;
    }

    public gz1(c cVar, lz1 lz1Var, FrameLayout frameLayout, nxc nxcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, rxc rxcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = lz1Var;
        this.d = frameLayout;
        this.c = nxcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rxcVar;
    }

    public gz1(c cVar, nxc nxcVar, FrameLayout frameLayout, lz1 lz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, rxc rxcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = nxcVar;
        this.d = frameLayout;
        this.e = lz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rxcVar;
    }

    public gz1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.e = obj;
        this.d = obj2;
        this.n = i;
        this.c = obj3;
        this.s = obj4;
        this.f = obj5;
        this.h = obj6;
        this.r = obj7;
    }
}
