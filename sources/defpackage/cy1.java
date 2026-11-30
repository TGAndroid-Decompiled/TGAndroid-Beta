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
public final class cy1 implements Runnable {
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

    public cy1(jj6 jj6Var, TLObject tLObject, TLRPC.TL_error tL_error, is8 is8Var, int i, ls8 ls8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = jj6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = is8Var;
        this.n = i;
        this.s = ls8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        jl0 jl0Var;
        char c;
        boolean z;
        trc trcVar;
        String str;
        boolean z2;
        rrc rrcVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        trc trcVar2;
        c cVar;
        rx4 rx4Var;
        float f;
        float f2;
        jl0 jl0Var2;
        bl0 bl0Var;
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
                hy1 hy1Var = (hy1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                orc orcVar = (orc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                rrc rrcVar2 = (rrc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                cv1 cv1Var = chatActivityEnterView2.E3;
                rx4 rx4Var2 = new rx4(context, hy1Var, chatActivityEnterView2.K4, new dy1(cVar2, frameLayout, (byte) 0));
                rx4Var2.c0 = true;
                rx4Var2.a0 = true;
                rx4Var2.M = hl.M(220.0f);
                rx4Var2.L = 0;
                int i2 = ChatActivityEnterView.X7;
                ha2 G0 = chatActivityEnterView2.G0();
                ll0 ll0Var = chatActivityEnterView2.K1;
                if (ll0Var != null && G0 != null && (jl0Var2 = G0.r) != null && (bl0Var = jl0Var2.w) != null) {
                    jl0Var = ll0Var.c(rx4Var2, bl0Var, false);
                } else {
                    jl0Var = null;
                }
                rx4Var2.S = jl0Var;
                rx4Var2.W = new i01(rx4Var2, orcVar, (byte) 22);
                rx4Var2.V = new qn1(orcVar, frameLayout, hy1Var, (byte) 11);
                orcVar.setLanguageMenuUp(true);
                int J0 = chatActivityEnterView2.J0(xrb.G6);
                int M = layoutParams.topMargin - hl.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (i4 < arrayList3.size() && arrayList3.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += hl.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = hl.M(8.0f);
                if (cv1Var != null && cv1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    cv1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = hl.M(8.0f) + cv1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - hl.M(8.0f);
                int M4 = (M3 - i5) - hl.M(12.0f);
                if (M < hl.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    rx4Var2.T = i5;
                    rx4Var2.U = M3;
                }
                int min = Math.min(i3, hl.M(286.0f));
                int M5 = hl.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, hl.M(6.0f), 0, hl.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new p8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (i6 < arrayList3.size()) {
                        trcVar = (trc) arrayList3.get(i6);
                    } else {
                        trcVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (trcVar != null) {
                        str = trcVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v43 v43Var = on3.J0;
                    k7 k7Var = new k7(context2, charSequence, str, J0, z2);
                    int i7 = J0;
                    FrameLayout frameLayout2 = frameLayout;
                    orc orcVar2 = orcVar;
                    k7Var.setBackground(xrb.f0(xrb.p1(0.08f, i7), 2, -1));
                    if (trcVar == null) {
                        k7Var.setOnClickListener(new ae(rx4Var2, rrcVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        rrcVar = rrcVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        trcVar2 = trcVar;
                        rx4Var = rx4Var2;
                        J0 = i7;
                    } else {
                        J0 = i7;
                        c cVar4 = cVar2;
                        rrcVar = rrcVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        trcVar2 = trcVar;
                        cVar = cVar4;
                        rx4Var = rx4Var2;
                        k7Var.setOnClickListener(new jf(cVar4, trcVar2, J0, rx4Var2, (byte) 3));
                    }
                    if (trcVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(k7Var, new LinearLayout.LayoutParams(-1, hl.M(f)));
                    i6++;
                    rrc rrcVar3 = rrcVar;
                    cVar2 = cVar;
                    rrcVar2 = rrcVar3;
                    rx4Var2 = rx4Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    orcVar = orcVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                orc orcVar3 = orcVar;
                rx4 rx4Var3 = rx4Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                rx4Var3.a(frameLayout4, Math.round(min2 / hl.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new at(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.x6 = rx4Var3;
                rx4Var3.R = new co1(cVar5, rx4Var3, orcVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(rx4Var3, new FrameLayout.LayoutParams(-1, -1));
                rx4Var3.setFocusableInTouchMode(true);
                rx4Var3.setOnKeyListener(new ey1(rx4Var3, (byte) 0));
                rx4Var3.requestFocus();
                rx4Var3.g();
                return;
            case 1:
                c cVar6 = (c) obj8;
                orc orcVar4 = (orc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                hy1 hy1Var2 = (hy1) obj7;
                RectF rectF = (RectF) obj4;
                rrc rrcVar4 = (rrc) obj;
                cVar6.getClass();
                orcVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) hy1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                hy1Var2.setLayoutParams(layoutParams2);
                hy1Var2.post(new cy1(cVar6, hy1Var2, frameLayout5, orcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, rrcVar4));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                qi5 qi5Var = (qi5) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        ef7.s1(launchActivity.P).c4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity.z0(this.n, qi5Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    qi5Var.run();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                launchActivity.F0(jj.E(launchActivity, xd6.M0(2131751411, null), xd6.M0(2131748641, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                qi5 qi5Var2 = (qi5) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    qi5Var2.run();
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                if (tLObject2 != null) {
                    ef7.s1(i).j4(authorizationform.users, false);
                    launchActivity2.t0(new g48(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    return;
                }
                return;
            case 4:
                jj6 jj6Var = (jj6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                is8 is8Var = (is8) obj5;
                ls8 ls8Var = (ls8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                ak6 ak6Var = jj6Var.w;
                d51 d51Var = jj6Var.b;
                ed4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    d51Var.i(xd6.a0(null, null, 2131745687, is8Var.a), false, true);
                    if (i == 7) {
                        H = xd6.M0(2131745691, null);
                    } else {
                        H = xd6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    d51Var.g(H, false);
                    d51Var.setLoading(false);
                    d51Var.setOnClickListener(new nh(jj6Var, ls8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    jj6Var.e = "RESPONSE_FALSE";
                    new e31(ak6Var.a0, null).H(2131624012, xd6.a0(null, null, 2131743525, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    jj6Var.e = tL_error.text;
                    new e31(ak6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                e1b e1bVar = (e1b) obj8;
                ((boolean[]) obj7)[0] = true;
                e1bVar.Y((a77) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new nza(e1bVar, (boolean[]) obj3, this.n, (ngc) obj2, (ngc) obj));
                return;
        }
    }

    public cy1(e1b e1bVar, boolean[] zArr, a77 a77Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, ngc ngcVar, ngc ngcVar2) {
        this.a = (byte) 5;
        this.b = e1bVar;
        this.e = zArr;
        this.d = a77Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = ngcVar;
        this.r = ngcVar2;
    }

    public cy1(c cVar, hy1 hy1Var, FrameLayout frameLayout, orc orcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, rrc rrcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = hy1Var;
        this.d = frameLayout;
        this.c = orcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rrcVar;
    }

    public cy1(c cVar, orc orcVar, FrameLayout frameLayout, hy1 hy1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, rrc rrcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = orcVar;
        this.d = frameLayout;
        this.e = hy1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rrcVar;
    }

    public cy1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
