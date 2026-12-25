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
public final class e12 implements Runnable {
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

    public e12(ku6 ku6Var, TLObject tLObject, TLRPC.TL_error tL_error, z49 z49Var, int i, c59 c59Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = ku6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = z49Var;
        this.n = i;
        this.s = c59Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tLMethod_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        int[] iArr;
        int[] iArr2;
        ho0 ho0Var;
        char c;
        boolean z;
        q9d q9dVar;
        String str;
        boolean z2;
        n9d n9dVar;
        w65 w65Var;
        j9d j9dVar;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        q9d q9dVar2;
        float f;
        float f2;
        ho0 ho0Var2;
        zn0 zn0Var;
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
                j9d j9dVar2 = (j9d) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                f12 f12Var = (f12) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                j9dVar2.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f12Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                f12Var.setLayoutParams(layoutParams);
                f12Var.post(new e12(cVar2, f12Var, frameLayout, j9dVar2, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (n9d) obj));
                return;
            case 1:
                c cVar3 = (c) obj8;
                f12 f12Var2 = (f12) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                j9d j9dVar3 = (j9d) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                n9d n9dVar2 = (n9d) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                wx1 wx1Var = chatActivityEnterView2.H3;
                w65 w65Var2 = new w65(context, f12Var2, chatActivityEnterView2.N4, new b12(cVar3, frameLayout2, (byte) 0));
                w65Var2.f0 = true;
                w65Var2.d0 = true;
                w65Var2.P = cn.M(220.0f);
                w65Var2.O = 0;
                float f3 = ChatActivityEnterView.s9;
                de2 I0 = chatActivityEnterView2.I0();
                jo0 jo0Var = chatActivityEnterView2.N1;
                if (jo0Var != null && I0 != null && (ho0Var2 = I0.r) != null && (zn0Var = ho0Var2.w) != null) {
                    ho0Var = jo0Var.c(w65Var2, zn0Var, false);
                } else {
                    ho0Var = null;
                }
                w65Var2.V = ho0Var;
                w65Var2.c0 = new e31(w65Var2, j9dVar3, (byte) 22);
                w65Var2.b0 = new hr1(j9dVar3, frameLayout2, f12Var2, (byte) 8);
                j9dVar3.setLanguageMenuUp(true);
                int M0 = chatActivityEnterView2.M0(d7c.A6);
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
                if (wx1Var != null && wx1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    wx1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = cn.M(8.0f) + wx1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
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
                    w65Var2.W = i5;
                    w65Var2.a0 = M3;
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
                        q9dVar = (q9d) arrayList2.get(i6);
                    } else {
                        q9dVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    if (q9dVar != null) {
                        str = q9dVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k93 k93Var = st3.M0;
                    m7 m7Var = new m7(context2, charSequence, str, M0, z2);
                    int i7 = M0;
                    FrameLayout frameLayout3 = frameLayout2;
                    c cVar4 = cVar3;
                    m7Var.setBackground(d7c.d0(d7c.q1(0.08f, i7), 2, -1));
                    if (q9dVar == null) {
                        m7Var.setOnClickListener(new wf(w65Var2, n9dVar2, i6, (byte) 4));
                        n9dVar = n9dVar2;
                        w65Var = w65Var2;
                        M0 = i7;
                        j9dVar = j9dVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        q9dVar2 = q9dVar;
                    } else {
                        n9dVar = n9dVar2;
                        M0 = i7;
                        w65Var = w65Var2;
                        j9dVar = j9dVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        q9dVar2 = q9dVar;
                        m7Var.setOnClickListener(new eh(cVar, q9dVar2, M0, w65Var, (byte) 3));
                    }
                    if (q9dVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(i, cn.M(f)));
                    i6++;
                    n9dVar2 = n9dVar;
                    cVar3 = cVar;
                    w65Var2 = w65Var;
                    frameLayout2 = frameLayout3;
                    chatActivityEnterView2 = chatActivityEnterView;
                    j9dVar3 = j9dVar;
                }
                FrameLayout frameLayout4 = frameLayout2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                j9d j9dVar4 = j9dVar3;
                w65 w65Var3 = w65Var2;
                c cVar5 = cVar3;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout5 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout5.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                w65Var3.a(frameLayout5, Math.round(min2 / cn.p) + 12, null);
                frameLayout5.setBackground(null);
                if (frameLayout5.getParent() instanceof View) {
                    ((View) frameLayout5.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new cv(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = w65Var3;
                w65Var3.U = new br1(cVar5, w65Var3, j9dVar4, frameLayout4, (byte) 5);
                frameLayout4.addView(w65Var3, new FrameLayout.LayoutParams(-1, -1));
                w65Var3.setFocusableInTouchMode(true);
                w65Var3.setOnKeyListener(new c12(w65Var3, (byte) 0));
                w65Var3.requestFocus();
                w65Var3.g();
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                mc6 mc6Var = (mc6) obj7;
                TLObject tLObject = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = (TLMethod_account_getAuthorizationForm) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                if (tLObject != null) {
                    cq7.w1(i2).p4(authorizationform.users, false);
                    launchActivity.u0(new wg8(5, tLMethod_account_getAuthorizationForm.bot_id, tLMethod_account_getAuthorizationForm.scope, tLMethod_account_getAuthorizationForm.public_key, str2, str3, str4, authorizationform, (TL_account.Password) tLObject));
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                mc6 mc6Var2 = (mc6) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.I1;
                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        cq7.w1(launchActivity2.S).i4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity2.A0(this.n, mc6Var2, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    mc6Var2.run();
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
                launchActivity2.G0(el.E(launchActivity2, uo6.M0(2131751377, null), uo6.M0(2131748534, null)));
                return;
            case 4:
                ku6 ku6Var = (ku6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                z49 z49Var = (z49) obj5;
                c59 c59Var = (c59) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj;
                bv6 bv6Var = ku6Var.w;
                d81 d81Var = ku6Var.b;
                rk4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    d81Var.i(uo6.a0(null, null, 2131745529, z49Var.a), false, true);
                    if (i2 == 7) {
                        H = uo6.M0(2131745533, null);
                    } else {
                        H = uo6.H(',', "SMSFeePurchaseTextDays", i2);
                    }
                    d81Var.g(H, false);
                    d81Var.setLoading(false);
                    d81Var.setOnClickListener(new ij(ku6Var, c59Var, tL_inputStorePaymentAuthCode, str7, tLMethod_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    ku6Var.e = "RESPONSE_FALSE";
                    new b61(bv6Var.d0, null).H(2131624012, uo6.a0(null, null, 2131743327, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    ku6Var.e = tL_error.text;
                    new b61(bv6Var.d0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                zfb zfbVar = (zfb) obj8;
                ((boolean[]) obj7)[0] = true;
                zfbVar.Y((qh7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new ieb(zfbVar, (boolean[]) obj3, this.n, (cxc) obj2, (cxc) obj));
                return;
        }
    }

    public e12(zfb zfbVar, boolean[] zArr, qh7 qh7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, cxc cxcVar, cxc cxcVar2) {
        this.a = (byte) 5;
        this.b = zfbVar;
        this.e = zArr;
        this.d = qh7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = cxcVar;
        this.r = cxcVar2;
    }

    public e12(c cVar, f12 f12Var, FrameLayout frameLayout, j9d j9dVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, n9d n9dVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = f12Var;
        this.d = frameLayout;
        this.e = j9dVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = n9dVar;
    }

    public e12(c cVar, j9d j9dVar, FrameLayout frameLayout, f12 f12Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, n9d n9dVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = j9dVar;
        this.d = frameLayout;
        this.c = f12Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = n9dVar;
    }

    public e12(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
