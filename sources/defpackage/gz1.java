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

    public gz1(rl6 rl6Var, TLObject tLObject, TLRPC.TL_error tL_error, pv8 pv8Var, int i, sv8 sv8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = rl6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = pv8Var;
        this.n = i;
        this.s = sv8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        lm0 lm0Var;
        char c;
        boolean z;
        pvc pvcVar;
        String str;
        boolean z2;
        nvc nvcVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        pvc pvcVar2;
        c cVar;
        xz4 xz4Var;
        float f;
        float f2;
        lm0 lm0Var2;
        dm0 dm0Var;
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
                kvc kvcVar = (kvc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                nvc nvcVar2 = (nvc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                gw1 gw1Var = chatActivityEnterView2.E3;
                xz4 xz4Var2 = new xz4(context, lz1Var, chatActivityEnterView2.K4, new hz1(cVar2, frameLayout, (byte) 0));
                xz4Var2.c0 = true;
                xz4Var2.a0 = true;
                xz4Var2.M = ul.M(220.0f);
                xz4Var2.L = 0;
                int i2 = ChatActivityEnterView.W7;
                tb2 F0 = chatActivityEnterView2.F0();
                nm0 nm0Var = chatActivityEnterView2.K1;
                if (nm0Var != null && F0 != null && (lm0Var2 = F0.r) != null && (dm0Var = lm0Var2.w) != null) {
                    lm0Var = nm0Var.c(xz4Var2, dm0Var, false);
                } else {
                    lm0Var = null;
                }
                xz4Var2.S = lm0Var;
                xz4Var2.W = new l11(xz4Var2, kvcVar, (byte) 22);
                xz4Var2.V = new to1(kvcVar, frameLayout, lz1Var, (byte) 11);
                kvcVar.setLanguageMenuUp(true);
                int I0 = chatActivityEnterView2.I0(svb.G6);
                int M = layoutParams.topMargin - ul.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (i4 < arrayList3.size() && arrayList3.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += ul.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = ul.M(8.0f);
                if (gw1Var != null && gw1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    gw1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = ul.M(8.0f) + gw1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - ul.M(8.0f);
                int M4 = (M3 - i5) - ul.M(12.0f);
                if (M < ul.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    xz4Var2.T = i5;
                    xz4Var2.U = M3;
                }
                int min = Math.min(i3, ul.M(286.0f));
                int M5 = ul.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, ul.M(6.0f), 0, ul.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new r8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (i6 < arrayList3.size()) {
                        pvcVar = (pvc) arrayList3.get(i6);
                    } else {
                        pvcVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (pvcVar != null) {
                        str = pvcVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    n63 n63Var = ip3.J0;
                    m7 m7Var = new m7(context2, charSequence, str, I0, z2);
                    int i7 = I0;
                    FrameLayout frameLayout2 = frameLayout;
                    kvc kvcVar2 = kvcVar;
                    m7Var.setBackground(svb.f0(svb.r1(0.08f, i7), 2, -1));
                    if (pvcVar == null) {
                        m7Var.setOnClickListener(new oe(xz4Var2, nvcVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        nvcVar = nvcVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        pvcVar2 = pvcVar;
                        xz4Var = xz4Var2;
                        I0 = i7;
                    } else {
                        I0 = i7;
                        c cVar4 = cVar2;
                        nvcVar = nvcVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        pvcVar2 = pvcVar;
                        cVar = cVar4;
                        xz4Var = xz4Var2;
                        m7Var.setOnClickListener(new xf(cVar4, pvcVar2, I0, xz4Var2, (byte) 3));
                    }
                    if (pvcVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(-1, ul.M(f)));
                    i6++;
                    nvc nvcVar3 = nvcVar;
                    cVar2 = cVar;
                    nvcVar2 = nvcVar3;
                    xz4Var2 = xz4Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    kvcVar = kvcVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                kvc kvcVar3 = kvcVar;
                xz4 xz4Var3 = xz4Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                xz4Var3.a(frameLayout4, Math.round(min2 / ul.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new tt(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.w6 = xz4Var3;
                xz4Var3.R = new jp1(cVar5, xz4Var3, kvcVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(xz4Var3, new FrameLayout.LayoutParams(-1, -1));
                xz4Var3.setFocusableInTouchMode(true);
                xz4Var3.setOnKeyListener(new iz1(xz4Var3, (byte) 0));
                xz4Var3.requestFocus();
                xz4Var3.g();
                return;
            case 1:
                c cVar6 = (c) obj8;
                kvc kvcVar4 = (kvc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                lz1 lz1Var2 = (lz1) obj7;
                RectF rectF = (RectF) obj4;
                nvc nvcVar4 = (nvc) obj;
                cVar6.getClass();
                kvcVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                lz1Var2.setLayoutParams(layoutParams2);
                lz1Var2.post(new gz1(cVar6, lz1Var2, frameLayout5, kvcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, nvcVar4));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                uh5 uh5Var = (uh5) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        qh7.s1(launchActivity.P).d4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity.z0(this.n, uh5Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    uh5Var.run();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                launchActivity.F0(xj.E(launchActivity, fg6.M0(2131751412, null), fg6.M0(2131748639, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                uh5 uh5Var2 = (uh5) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    uh5Var2.run();
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
                if (tLObject2 != null) {
                    qh7.s1(i).k4(authorizationform.users, false);
                    launchActivity2.t0(new r78(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    return;
                }
                return;
            case 4:
                rl6 rl6Var = (rl6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                pv8 pv8Var = (pv8) obj5;
                sv8 sv8Var = (sv8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                im6 im6Var = rl6Var.w;
                g61 g61Var = rl6Var.b;
                if4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    g61Var.i(fg6.a0(null, null, 2131745640, pv8Var.a), false, true);
                    if (i == 7) {
                        H = fg6.M0(2131745644, null);
                    } else {
                        H = fg6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    g61Var.g(H, false);
                    g61Var.setLoading(false);
                    g61Var.setOnClickListener(new bi(rl6Var, sv8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    rl6Var.e = "RESPONSE_FALSE";
                    new h41(im6Var.a0, null).H(2131624012, fg6.a0(null, null, 2131743475, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    rl6Var.e = tL_error.text;
                    new h41(im6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                x4b x4bVar = (x4b) obj8;
                ((boolean[]) obj7)[0] = true;
                x4bVar.Y((k97) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new h3b(x4bVar, (boolean[]) obj3, this.n, (mkc) obj2, (mkc) obj));
                return;
        }
    }

    public gz1(x4b x4bVar, boolean[] zArr, k97 k97Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, mkc mkcVar, mkc mkcVar2) {
        this.a = (byte) 5;
        this.b = x4bVar;
        this.e = zArr;
        this.d = k97Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = mkcVar;
        this.r = mkcVar2;
    }

    public gz1(c cVar, lz1 lz1Var, FrameLayout frameLayout, kvc kvcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, nvc nvcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = lz1Var;
        this.d = frameLayout;
        this.c = kvcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = nvcVar;
    }

    public gz1(c cVar, kvc kvcVar, FrameLayout frameLayout, lz1 lz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, nvc nvcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = kvcVar;
        this.d = frameLayout;
        this.e = lz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = nvcVar;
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
