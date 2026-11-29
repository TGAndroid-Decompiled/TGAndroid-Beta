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
public final class az1 implements Runnable {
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

    public az1(bj6 bj6Var, TLObject tLObject, TLRPC.TL_error tL_error, hr8 hr8Var, int i, kr8 kr8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = bj6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = hr8Var;
        this.n = i;
        this.s = kr8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        jm0 jm0Var;
        char c;
        boolean z;
        tqc tqcVar;
        String str;
        boolean z2;
        rqc rqcVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        tqc tqcVar2;
        c cVar;
        rx4 rx4Var;
        float f;
        float f2;
        jm0 jm0Var2;
        bm0 bm0Var;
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
                ez1 ez1Var = (ez1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                oqc oqcVar = (oqc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                rqc rqcVar2 = (rqc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                zv1 zv1Var = chatActivityEnterView2.E3;
                rx4 rx4Var2 = new rx4(context, ez1Var, chatActivityEnterView2.K4, new bz1(cVar2, frameLayout, (byte) 0));
                rx4Var2.c0 = true;
                rx4Var2.a0 = true;
                rx4Var2.M = hm.L(220.0f);
                rx4Var2.L = 0;
                int i2 = ChatActivityEnterView.f8;
                db2 G0 = chatActivityEnterView2.G0();
                lm0 lm0Var = chatActivityEnterView2.K1;
                if (lm0Var != null && G0 != null && (jm0Var2 = G0.r) != null && (bm0Var = jm0Var2.w) != null) {
                    jm0Var = lm0Var.c(rx4Var2, bm0Var, false);
                } else {
                    jm0Var = null;
                }
                rx4Var2.S = jm0Var;
                rx4Var2.W = new h11(rx4Var2, oqcVar, (byte) 22);
                rx4Var2.V = new oo1(oqcVar, frameLayout, ez1Var, (byte) 11);
                oqcVar.setLanguageMenuUp(true);
                int J0 = chatActivityEnterView2.J0(brb.G6);
                int L = layoutParams.topMargin - hm.L(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (i4 < arrayList3.size() && arrayList3.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += hm.L(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int L2 = hm.L(8.0f);
                if (zv1Var != null && zv1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    zv1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    L2 = hm.L(8.0f) + zv1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = L2;
                int L3 = (iArr4[c] - iArr3[c]) - hm.L(8.0f);
                int L4 = (L3 - i5) - hm.L(12.0f);
                if (L < hm.L(198.0f) && L4 > L) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    rx4Var2.T = i5;
                    rx4Var2.U = L3;
                }
                int min = Math.min(i3, hm.L(286.0f));
                int L5 = hm.L(44.0f) * 3;
                if (z) {
                    L = L4;
                }
                int min2 = Math.min(min, Math.max(L5, L));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, hm.L(6.0f), 0, hm.L(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new p8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (i6 < arrayList3.size()) {
                        tqcVar = (tqc) arrayList3.get(i6);
                    } else {
                        tqcVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (tqcVar != null) {
                        str = tqcVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r53 r53Var = io3.J0;
                    k7 k7Var = new k7(context2, charSequence, str, J0, z2);
                    int i7 = J0;
                    FrameLayout frameLayout2 = frameLayout;
                    oqc oqcVar2 = oqcVar;
                    k7Var.setBackground(brb.f0(brb.p1(0.08f, i7), 2, -1));
                    if (tqcVar == null) {
                        k7Var.setOnClickListener(new af(rx4Var2, rqcVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        rqcVar = rqcVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        tqcVar2 = tqcVar;
                        rx4Var = rx4Var2;
                        J0 = i7;
                    } else {
                        J0 = i7;
                        c cVar4 = cVar2;
                        rqcVar = rqcVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        tqcVar2 = tqcVar;
                        cVar = cVar4;
                        rx4Var = rx4Var2;
                        k7Var.setOnClickListener(new jg(cVar4, tqcVar2, J0, rx4Var2, (byte) 3));
                    }
                    if (tqcVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(k7Var, new LinearLayout.LayoutParams(-1, hm.L(f)));
                    i6++;
                    rqc rqcVar3 = rqcVar;
                    cVar2 = cVar;
                    rqcVar2 = rqcVar3;
                    rx4Var2 = rx4Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    oqcVar = oqcVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                oqc oqcVar3 = oqcVar;
                rx4 rx4Var3 = rx4Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                rx4Var3.a(frameLayout4, Math.round(min2 / hm.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new bu(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.x6 = rx4Var3;
                rx4Var3.R = new bp1(cVar5, rx4Var3, oqcVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(rx4Var3, new FrameLayout.LayoutParams(-1, -1));
                rx4Var3.setFocusableInTouchMode(true);
                rx4Var3.setOnKeyListener(new cz1(rx4Var3, (byte) 0));
                rx4Var3.requestFocus();
                rx4Var3.g();
                return;
            case 1:
                c cVar6 = (c) obj8;
                oqc oqcVar4 = (oqc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                ez1 ez1Var2 = (ez1) obj7;
                RectF rectF = (RectF) obj4;
                rqc rqcVar4 = (rqc) obj;
                cVar6.getClass();
                oqcVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ez1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                ez1Var2.setLayoutParams(layoutParams2);
                ez1Var2.post(new az1(cVar6, ez1Var2, frameLayout5, oqcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, rqcVar4));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                hi5 hi5Var = (hi5) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        ye7.t1(launchActivity.P).d4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity.z0(this.n, hi5Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    hi5Var.run();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                launchActivity.F0(jk.E(launchActivity, nd6.M0(2131751387, null), nd6.M0(2131748617, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                hi5 hi5Var2 = (hi5) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    hi5Var2.run();
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                if (tLObject2 != null) {
                    ye7.t1(i).k4(authorizationform.users, false);
                    launchActivity2.t0(new j38(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    return;
                }
                return;
            case 4:
                bj6 bj6Var = (bj6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                hr8 hr8Var = (hr8) obj5;
                kr8 kr8Var = (kr8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                rj6 rj6Var = bj6Var.w;
                c61 c61Var = bj6Var.b;
                fd4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    c61Var.i(nd6.a0(null, null, 2131745663, hr8Var.a), false, true);
                    if (i == 7) {
                        H = nd6.M0(2131745667, null);
                    } else {
                        H = nd6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    c61Var.g(H, false);
                    c61Var.setLoading(false);
                    c61Var.setOnClickListener(new ni(bj6Var, kr8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    bj6Var.e = "RESPONSE_FALSE";
                    new d41(rj6Var.a0, null).H(2131624012, nd6.a0(null, null, 2131743501, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    bj6Var.e = tL_error.text;
                    new d41(rj6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                e0b e0bVar = (e0b) obj8;
                ((boolean[]) obj7)[0] = true;
                e0bVar.Y((s67) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new nya(e0bVar, (boolean[]) obj3, this.n, (rfc) obj2, (rfc) obj));
                return;
        }
    }

    public az1(e0b e0bVar, boolean[] zArr, s67 s67Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, rfc rfcVar, rfc rfcVar2) {
        this.a = (byte) 5;
        this.b = e0bVar;
        this.e = zArr;
        this.d = s67Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = rfcVar;
        this.r = rfcVar2;
    }

    public az1(c cVar, ez1 ez1Var, FrameLayout frameLayout, oqc oqcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, rqc rqcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = ez1Var;
        this.d = frameLayout;
        this.c = oqcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rqcVar;
    }

    public az1(c cVar, oqc oqcVar, FrameLayout frameLayout, ez1 ez1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, rqc rqcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = oqcVar;
        this.d = frameLayout;
        this.e = ez1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rqcVar;
    }

    public az1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
