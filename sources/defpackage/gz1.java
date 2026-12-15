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

    public gz1(vn6 vn6Var, TLObject tLObject, TLRPC.TL_error tL_error, px8 px8Var, int i, sx8 sx8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = vn6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = px8Var;
        this.n = i;
        this.s = sx8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        rm0 rm0Var;
        char c;
        boolean z;
        dyc dycVar;
        String str;
        boolean z2;
        byc bycVar;
        ArrayList arrayList;
        c cVar;
        ChatActivityEnterView chatActivityEnterView;
        dyc dycVar2;
        p15 p15Var;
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
                yxc yxcVar = (yxc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                byc bycVar2 = (byc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                gw1 gw1Var = chatActivityEnterView2.E3;
                p15 p15Var2 = new p15(context, lz1Var, chatActivityEnterView2.K4, new hz1(cVar2, frameLayout, (byte) 0));
                p15Var2.c0 = true;
                p15Var2.a0 = true;
                p15Var2.M = bm.M(220.0f);
                p15Var2.L = 0;
                int i2 = ChatActivityEnterView.U7;
                ac2 F0 = chatActivityEnterView2.F0();
                tm0 tm0Var = chatActivityEnterView2.K1;
                if (tm0Var != null && F0 != null && (rm0Var2 = F0.r) != null && (jm0Var = rm0Var2.w) != null) {
                    rm0Var = tm0Var.c(p15Var2, jm0Var, false);
                } else {
                    rm0Var = null;
                }
                p15Var2.S = rm0Var;
                p15Var2.W = new q11(p15Var2, yxcVar, (byte) 22);
                p15Var2.V = new ip1(yxcVar, frameLayout, lz1Var, (byte) 8);
                yxcVar.setLanguageMenuUp(true);
                int I0 = chatActivityEnterView2.I0(eyb.A6);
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
                    p15Var2.T = i5;
                    p15Var2.U = M3;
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
                        dycVar = (dyc) arrayList3.get(i6);
                    } else {
                        dycVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (dycVar != null) {
                        str = dycVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    f73 f73Var = zp3.J0;
                    m7 m7Var = new m7(context2, charSequence, str, I0, z2);
                    int i7 = I0;
                    FrameLayout frameLayout2 = frameLayout;
                    yxc yxcVar2 = yxcVar;
                    m7Var.setBackground(eyb.c0(eyb.p1(0.08f, i7), 2, -1));
                    if (dycVar == null) {
                        m7Var.setOnClickListener(new ue(p15Var2, bycVar2, i6, (byte) 4));
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        dycVar2 = dycVar;
                        I0 = i7;
                        cVar = cVar2;
                        bycVar = bycVar2;
                        p15Var = p15Var2;
                    } else {
                        I0 = i7;
                        c cVar3 = cVar2;
                        bycVar = bycVar2;
                        arrayList = arrayList3;
                        cVar = cVar3;
                        chatActivityEnterView = chatActivityEnterView2;
                        dycVar2 = dycVar;
                        p15Var = p15Var2;
                        m7Var.setOnClickListener(new dg(cVar, dycVar2, I0, p15Var2, (byte) 3));
                    }
                    if (dycVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(-1, bm.M(f)));
                    i6++;
                    p15Var2 = p15Var;
                    bycVar2 = bycVar;
                    chatActivityEnterView2 = chatActivityEnterView;
                    yxcVar = yxcVar2;
                    cVar2 = cVar;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                yxc yxcVar3 = yxcVar;
                p15 p15Var3 = p15Var2;
                c cVar4 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                p15Var3.a(frameLayout4, Math.round(min2 / bm.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new au(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.w6 = p15Var3;
                p15Var3.R = new kp1(cVar4, p15Var3, yxcVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(p15Var3, new FrameLayout.LayoutParams(-1, -1));
                p15Var3.setFocusableInTouchMode(true);
                p15Var3.setOnKeyListener(new iz1(p15Var3, (byte) 0));
                p15Var3.requestFocus();
                p15Var3.g();
                return;
            case 1:
                c cVar5 = (c) obj8;
                yxc yxcVar4 = (yxc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                lz1 lz1Var2 = (lz1) obj7;
                RectF rectF = (RectF) obj4;
                byc bycVar3 = (byc) obj;
                cVar5.getClass();
                yxcVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                lz1Var2.setLayoutParams(layoutParams2);
                lz1Var2.post(new gz1(cVar5, lz1Var2, frameLayout5, yxcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, bycVar3));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                a86 a86Var = (a86) obj7;
                TLObject tLObject = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.D1;
                try {
                    a86Var.run();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (tLObject != null) {
                    mj7.s1(i).k4(authorizationform.users, false);
                    launchActivity.t0(new s98(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, str4, authorizationform, (TL_account.Password) tLObject));
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                a86 a86Var2 = (a86) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.D1;
                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        mj7.s1(launchActivity2.P).d4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity2.z0(this.n, a86Var2, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    a86Var2.run();
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                launchActivity2.F0(dk.E(launchActivity2, ii6.M0(2131751413, null), ii6.M0(2131748613, null)));
                return;
            case 4:
                vn6 vn6Var = (vn6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                px8 px8Var = (px8) obj5;
                sx8 sx8Var = (sx8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                lo6 lo6Var = vn6Var.w;
                o61 o61Var = vn6Var.b;
                cg4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    o61Var.i(ii6.a0(null, null, 2131745607, px8Var.a), false, true);
                    if (i == 7) {
                        H = ii6.M0(2131745611, null);
                    } else {
                        H = ii6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    o61Var.g(H, false);
                    o61Var.setLoading(false);
                    o61Var.setOnClickListener(new hi(vn6Var, sx8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 10));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    vn6Var.e = "RESPONSE_FALSE";
                    new m41(lo6Var.a0, null).H(2131624012, ii6.a0(null, null, 2131743436, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    vn6Var.e = tL_error.text;
                    new m41(lo6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                e7b e7bVar = (e7b) obj8;
                ((boolean[]) obj7)[0] = true;
                e7bVar.Y((bb7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new o5b(e7bVar, (boolean[]) obj3, this.n, (zmc) obj2, (zmc) obj));
                return;
        }
    }

    public gz1(e7b e7bVar, boolean[] zArr, bb7 bb7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, zmc zmcVar, zmc zmcVar2) {
        this.a = (byte) 5;
        this.b = e7bVar;
        this.e = zArr;
        this.d = bb7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = zmcVar;
        this.r = zmcVar2;
    }

    public gz1(c cVar, lz1 lz1Var, FrameLayout frameLayout, yxc yxcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, byc bycVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = lz1Var;
        this.d = frameLayout;
        this.c = yxcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = bycVar;
    }

    public gz1(c cVar, yxc yxcVar, FrameLayout frameLayout, lz1 lz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, byc bycVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = yxcVar;
        this.d = frameLayout;
        this.e = lz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = bycVar;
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
