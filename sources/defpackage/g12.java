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
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
public final class g12 implements Runnable {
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

    public g12(nu6 nu6Var, TLObject tLObject, TLRPC.TL_error tL_error, y59 y59Var, int i, b69 b69Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = nu6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = y59Var;
        this.n = i;
        this.s = b69Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tLMethod_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        int[] iArr;
        int[] iArr2;
        io0 io0Var;
        char c;
        boolean z;
        abd abdVar;
        String str;
        boolean z2;
        yad yadVar;
        z65 z65Var;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        abd abdVar2;
        float f;
        float f2;
        io0 io0Var2;
        ao0 ao0Var;
        String H;
        byte b = this.a;
        int i2 = this.n;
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
                vad vadVar = (vad) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                h12 h12Var = (h12) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                vadVar.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h12Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                h12Var.setLayoutParams(layoutParams);
                h12Var.post(new g12(cVar2, h12Var, frameLayout, vadVar, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (yad) obj));
                return;
            case 1:
                c cVar3 = (c) obj8;
                h12 h12Var2 = (h12) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                vad vadVar2 = (vad) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                yad yadVar2 = (yad) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                yx1 yx1Var = chatActivityEnterView2.H3;
                z65 z65Var2 = new z65(context, h12Var2, chatActivityEnterView2.N4, new d12(cVar3, frameLayout2, (byte) 0));
                z65Var2.f0 = true;
                z65Var2.d0 = true;
                z65Var2.P = cn.M(220.0f);
                z65Var2.O = 0;
                float f3 = ChatActivityEnterView.s9;
                ee2 I0 = chatActivityEnterView2.I0();
                ko0 ko0Var = chatActivityEnterView2.N1;
                if (ko0Var != null && I0 != null && (io0Var2 = I0.r) != null && (ao0Var = io0Var2.w) != null) {
                    io0Var = ko0Var.c(z65Var2, ao0Var, false);
                } else {
                    io0Var = null;
                }
                z65Var2.V = io0Var;
                z65Var2.c0 = new g31(z65Var2, vadVar2, (byte) 22);
                z65Var2.b0 = new jr1(vadVar2, frameLayout2, h12Var2, (byte) 8);
                vadVar2.setLanguageMenuUp(true);
                int M0 = chatActivityEnterView2.M0(l8c.A6);
                int M = layoutParams2.topMargin - cn.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 < arrayList2.size() && arrayList2.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += cn.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout2.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = cn.M(8.0f);
                if (yx1Var != null && yx1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    yx1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = cn.M(8.0f) + yx1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - cn.M(8.0f);
                int M4 = (M3 - i5) - cn.M(12.0f);
                if (M < cn.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z65Var2.W = i5;
                    z65Var2.a0 = M3;
                }
                int min = Math.min(i3, cn.M(286.0f));
                int M5 = cn.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, cn.M(6.0f), 0, cn.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new s8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    if (i6 < arrayList2.size()) {
                        abdVar = (abd) arrayList2.get(i6);
                    } else {
                        abdVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    if (abdVar != null) {
                        str = abdVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m93 m93Var = ut3.M0;
                    m7 m7Var = new m7(context2, charSequence, str, M0, z2);
                    int i7 = M0;
                    FrameLayout frameLayout3 = frameLayout2;
                    ArrayList arrayList3 = arrayList;
                    m7Var.setBackground(l8c.d0(l8c.q1(0.08f, i7), 2, -1));
                    if (abdVar == null) {
                        m7Var.setOnClickListener(new wf(z65Var2, yadVar2, i6, (byte) 4));
                        yadVar = yadVar2;
                        z65Var = z65Var2;
                        M0 = i7;
                        cVar = cVar3;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        abdVar2 = abdVar;
                    } else {
                        M0 = i7;
                        yadVar = yadVar2;
                        z65Var = z65Var2;
                        cVar = cVar3;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        abdVar2 = abdVar;
                        m7Var.setOnClickListener(new eh(cVar, abdVar2, M0, z65Var, (byte) 3));
                    }
                    if (abdVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(i, cn.M(f)));
                    i6++;
                    chatActivityEnterView2 = chatActivityEnterView;
                    frameLayout2 = frameLayout3;
                    arrayList = arrayList3;
                    yadVar2 = yadVar;
                    cVar3 = cVar;
                    z65Var2 = z65Var;
                }
                FrameLayout frameLayout4 = frameLayout2;
                z65 z65Var3 = z65Var2;
                c cVar4 = cVar3;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout5 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout5.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                z65Var3.a(frameLayout5, Math.round(min2 / cn.p) + 12, null);
                frameLayout5.setBackground(null);
                if (frameLayout5.getParent() instanceof View) {
                    ((View) frameLayout5.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new cv(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = z65Var3;
                z65Var3.U = new dr1(cVar4, z65Var3, vadVar2, frameLayout4, (byte) 5);
                frameLayout4.addView(z65Var3, new FrameLayout.LayoutParams(-1, -1));
                z65Var3.setFocusableInTouchMode(true);
                z65Var3.setOnKeyListener(new e12(z65Var3, (byte) 0));
                z65Var3.requestFocus();
                z65Var3.g();
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                pc6 pc6Var = (pc6) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.J1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        pq7.v1(launchActivity.S).h4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity.A0(this.n, pc6Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    pc6Var.run();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                launchActivity.G0(el.E(launchActivity, xo6.M0(2131751377, null), xo6.M0(2131748531, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                pc6 pc6Var2 = (pc6) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = (TLMethod_account_getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.J1;
                try {
                    pc6Var2.run();
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
                if (tLObject2 != null) {
                    pq7.v1(i2).o4(authorizationform.users, false);
                    launchActivity2.u0(new wh8(5, tLMethod_account_getAuthorizationForm.bot_id, tLMethod_account_getAuthorizationForm.scope, tLMethod_account_getAuthorizationForm.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    return;
                }
                return;
            case 4:
                nu6 nu6Var = (nu6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                y59 y59Var = (y59) obj5;
                b69 b69Var = (b69) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj;
                ev6 ev6Var = nu6Var.w;
                f81 f81Var = nu6Var.b;
                tk4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    f81Var.i(xo6.a0(null, null, 2131745526, y59Var.a), false, true);
                    if (i2 == 7) {
                        H = xo6.M0(2131745530, null);
                    } else {
                        H = xo6.H(',', "SMSFeePurchaseTextDays", i2);
                    }
                    f81Var.g(H, false);
                    f81Var.setLoading(false);
                    f81Var.setOnClickListener(new ij(nu6Var, b69Var, tL_inputStorePaymentAuthCode, str7, tLMethod_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    nu6Var.e = "RESPONSE_FALSE";
                    new d61(ev6Var.d0, null).H(2131624012, xo6.a0(null, null, 2131743324, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    nu6Var.e = tL_error.text;
                    new d61(ev6Var.d0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                ygb ygbVar = (ygb) obj8;
                ((boolean[]) obj7)[0] = true;
                ygbVar.Y((fi7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new hfb(ygbVar, (boolean[]) obj3, this.n, (kyc) obj2, (kyc) obj));
                return;
        }
    }

    public g12(ygb ygbVar, boolean[] zArr, fi7 fi7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, kyc kycVar, kyc kycVar2) {
        this.a = (byte) 5;
        this.b = ygbVar;
        this.e = zArr;
        this.d = fi7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = kycVar;
        this.r = kycVar2;
    }

    public g12(c cVar, h12 h12Var, FrameLayout frameLayout, vad vadVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, yad yadVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = h12Var;
        this.d = frameLayout;
        this.e = vadVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = yadVar;
    }

    public g12(c cVar, vad vadVar, FrameLayout frameLayout, h12 h12Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, yad yadVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = vadVar;
        this.d = frameLayout;
        this.c = h12Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = yadVar;
    }

    public g12(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
