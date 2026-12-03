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
public final class cz1 implements Runnable {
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

    public cz1(bl6 bl6Var, TLObject tLObject, TLRPC.TL_error tL_error, cu8 cu8Var, int i, gu8 gu8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = bl6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = cu8Var;
        this.n = i;
        this.s = gu8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        hm0 hm0Var;
        char c;
        boolean z;
        ttc ttcVar;
        String str;
        boolean z2;
        rtc rtcVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        ttc ttcVar2;
        c cVar;
        jz4 jz4Var;
        float f;
        float f2;
        hm0 hm0Var2;
        zl0 zl0Var;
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
                hz1 hz1Var = (hz1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                otc otcVar = (otc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                rtc rtcVar2 = (rtc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                cw1 cw1Var = chatActivityEnterView2.E3;
                jz4 jz4Var2 = new jz4(context, hz1Var, chatActivityEnterView2.K4, new dz1(cVar2, frameLayout, (byte) 0));
                jz4Var2.c0 = true;
                jz4Var2.a0 = true;
                jz4Var2.M = pl.M(220.0f);
                jz4Var2.L = 0;
                int i2 = ChatActivityEnterView.Y7;
                pb2 F0 = chatActivityEnterView2.F0();
                jm0 jm0Var = chatActivityEnterView2.K1;
                if (jm0Var != null && F0 != null && (hm0Var2 = F0.r) != null && (zl0Var = hm0Var2.w) != null) {
                    hm0Var = jm0Var.c(jz4Var2, zl0Var, false);
                } else {
                    hm0Var = null;
                }
                jz4Var2.S = hm0Var;
                jz4Var2.W = new g11(jz4Var2, otcVar, (byte) 22);
                jz4Var2.V = new ko1(otcVar, frameLayout, hz1Var, (byte) 11);
                otcVar.setLanguageMenuUp(true);
                int I0 = chatActivityEnterView2.I0(wtb.G6);
                int M = layoutParams.topMargin - pl.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (i4 < arrayList3.size() && arrayList3.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += pl.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = pl.M(8.0f);
                if (cw1Var != null && cw1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    cw1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = pl.M(8.0f) + cw1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - pl.M(8.0f);
                int M4 = (M3 - i5) - pl.M(12.0f);
                if (M < pl.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jz4Var2.T = i5;
                    jz4Var2.U = M3;
                }
                int min = Math.min(i3, pl.M(286.0f));
                int M5 = pl.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new p8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (i6 < arrayList3.size()) {
                        ttcVar = (ttc) arrayList3.get(i6);
                    } else {
                        ttcVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (ttcVar != null) {
                        str = ttcVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k63 k63Var = dp3.J0;
                    k7 k7Var = new k7(context2, charSequence, str, I0, z2);
                    int i7 = I0;
                    FrameLayout frameLayout2 = frameLayout;
                    otc otcVar2 = otcVar;
                    k7Var.setBackground(wtb.f0(wtb.p1(0.08f, i7), 2, -1));
                    if (ttcVar == null) {
                        k7Var.setOnClickListener(new ie(jz4Var2, rtcVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        rtcVar = rtcVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        ttcVar2 = ttcVar;
                        jz4Var = jz4Var2;
                        I0 = i7;
                    } else {
                        I0 = i7;
                        c cVar4 = cVar2;
                        rtcVar = rtcVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        ttcVar2 = ttcVar;
                        cVar = cVar4;
                        jz4Var = jz4Var2;
                        k7Var.setOnClickListener(new rf(cVar4, ttcVar2, I0, jz4Var2, (byte) 3));
                    }
                    if (ttcVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(k7Var, new LinearLayout.LayoutParams(-1, pl.M(f)));
                    i6++;
                    rtc rtcVar3 = rtcVar;
                    cVar2 = cVar;
                    rtcVar2 = rtcVar3;
                    jz4Var2 = jz4Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    otcVar = otcVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                otc otcVar3 = otcVar;
                jz4 jz4Var3 = jz4Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                jz4Var3.a(frameLayout4, Math.round(min2 / pl.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new ot(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.y6 = jz4Var3;
                jz4Var3.R = new ep1(cVar5, jz4Var3, otcVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(jz4Var3, new FrameLayout.LayoutParams(-1, -1));
                jz4Var3.setFocusableInTouchMode(true);
                jz4Var3.setOnKeyListener(new ez1(jz4Var3, (byte) 0));
                jz4Var3.requestFocus();
                jz4Var3.g();
                return;
            case 1:
                c cVar6 = (c) obj8;
                otc otcVar4 = (otc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                hz1 hz1Var2 = (hz1) obj7;
                RectF rectF = (RectF) obj4;
                rtc rtcVar4 = (rtc) obj;
                cVar6.getClass();
                otcVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) hz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                hz1Var2.setLayoutParams(layoutParams2);
                hz1Var2.post(new cz1(cVar6, hz1Var2, frameLayout5, otcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, rtcVar4));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                pk5 pk5Var = (pk5) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        ah7.s1(launchActivity.P).d4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity.z0(this.n, pk5Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    pk5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                launchActivity.F0(rj.E(launchActivity, qf6.M0(2131751411, null), qf6.M0(2131748638, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                pk5 pk5Var2 = (pk5) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    pk5Var2.run();
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                if (tLObject2 != null) {
                    ah7.s1(i).k4(authorizationform.users, false);
                    launchActivity2.t0(new b68(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    return;
                }
                return;
            case 4:
                bl6 bl6Var = (bl6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                cu8 cu8Var = (cu8) obj5;
                gu8 gu8Var = (gu8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                tl6 tl6Var = bl6Var.w;
                b61 b61Var = bl6Var.b;
                ve4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    b61Var.i(qf6.a0(null, null, 2131745680, cu8Var.a), false, true);
                    if (i == 7) {
                        H = qf6.M0(2131745684, null);
                    } else {
                        H = qf6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    b61Var.g(H, false);
                    b61Var.setLoading(false);
                    b61Var.setOnClickListener(new vh(bl6Var, gu8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    bl6Var.e = "RESPONSE_FALSE";
                    new c41(tl6Var.a0, null).H(2131624012, qf6.a0(null, null, 2131743517, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    bl6Var.e = tL_error.text;
                    new c41(tl6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                c3b c3bVar = (c3b) obj8;
                ((boolean[]) obj7)[0] = true;
                c3bVar.Y((u87) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new l1b(c3bVar, (boolean[]) obj3, this.n, (qic) obj2, (qic) obj));
                return;
        }
    }

    public cz1(c3b c3bVar, boolean[] zArr, u87 u87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, qic qicVar, qic qicVar2) {
        this.a = (byte) 5;
        this.b = c3bVar;
        this.e = zArr;
        this.d = u87Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = qicVar;
        this.r = qicVar2;
    }

    public cz1(c cVar, hz1 hz1Var, FrameLayout frameLayout, otc otcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, rtc rtcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = hz1Var;
        this.d = frameLayout;
        this.c = otcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rtcVar;
    }

    public cz1(c cVar, otc otcVar, FrameLayout frameLayout, hz1 hz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, rtc rtcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = otcVar;
        this.d = frameLayout;
        this.e = hz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rtcVar;
    }

    public cz1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
