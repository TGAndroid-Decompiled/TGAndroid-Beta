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
public final class oy1 implements Runnable {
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

    public oy1(fk6 fk6Var, TLObject tLObject, TLRPC.TL_error tL_error, it8 it8Var, int i, lt8 lt8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = fk6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = it8Var;
        this.n = i;
        this.s = lt8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        ul0 ul0Var;
        char c;
        boolean z;
        tsc tscVar;
        String str;
        boolean z2;
        rsc rscVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        tsc tscVar2;
        c cVar;
        ny4 ny4Var;
        float f;
        float f2;
        ul0 ul0Var2;
        ml0 ml0Var;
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
                ty1 ty1Var = (ty1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                osc oscVar = (osc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                rsc rscVar2 = (rsc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                ov1 ov1Var = chatActivityEnterView2.E3;
                ny4 ny4Var2 = new ny4(context, ty1Var, chatActivityEnterView2.K4, new py1(cVar2, frameLayout, (byte) 0));
                ny4Var2.c0 = true;
                ny4Var2.a0 = true;
                ny4Var2.M = gl.M(220.0f);
                ny4Var2.L = 0;
                int i2 = ChatActivityEnterView.X7;
                bb2 G0 = chatActivityEnterView2.G0();
                wl0 wl0Var = chatActivityEnterView2.K1;
                if (wl0Var != null && G0 != null && (ul0Var2 = G0.r) != null && (ml0Var = ul0Var2.w) != null) {
                    ul0Var = wl0Var.c(ny4Var2, ml0Var, false);
                } else {
                    ul0Var = null;
                }
                ny4Var2.S = ul0Var;
                ny4Var2.W = new t01(ny4Var2, oscVar, (byte) 22);
                ny4Var2.V = new co1(oscVar, frameLayout, ty1Var, (byte) 11);
                oscVar.setLanguageMenuUp(true);
                int J0 = chatActivityEnterView2.J0(zsb.G6);
                int M = layoutParams.topMargin - gl.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (i4 < arrayList3.size() && arrayList3.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += gl.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = gl.M(8.0f);
                if (ov1Var != null && ov1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    ov1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = gl.M(8.0f) + ov1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - gl.M(8.0f);
                int M4 = (M3 - i5) - gl.M(12.0f);
                if (M < gl.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ny4Var2.T = i5;
                    ny4Var2.U = M3;
                }
                int min = Math.min(i3, gl.M(286.0f));
                int M5 = gl.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new p8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (i6 < arrayList3.size()) {
                        tscVar = (tsc) arrayList3.get(i6);
                    } else {
                        tscVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (tscVar != null) {
                        str = tscVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    q53 q53Var = ho3.J0;
                    k7 k7Var = new k7(context2, charSequence, str, J0, z2);
                    int i7 = J0;
                    FrameLayout frameLayout2 = frameLayout;
                    osc oscVar2 = oscVar;
                    k7Var.setBackground(zsb.f0(zsb.p1(0.08f, i7), 2, -1));
                    if (tscVar == null) {
                        k7Var.setOnClickListener(new zd(ny4Var2, rscVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        rscVar = rscVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        tscVar2 = tscVar;
                        ny4Var = ny4Var2;
                        J0 = i7;
                    } else {
                        J0 = i7;
                        c cVar4 = cVar2;
                        rscVar = rscVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        tscVar2 = tscVar;
                        cVar = cVar4;
                        ny4Var = ny4Var2;
                        k7Var.setOnClickListener(new hf(cVar4, tscVar2, J0, ny4Var2, (byte) 3));
                    }
                    if (tscVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(k7Var, new LinearLayout.LayoutParams(-1, gl.M(f)));
                    i6++;
                    rsc rscVar3 = rscVar;
                    cVar2 = cVar;
                    rscVar2 = rscVar3;
                    ny4Var2 = ny4Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    oscVar = oscVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                osc oscVar3 = oscVar;
                ny4 ny4Var3 = ny4Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                ny4Var3.a(frameLayout4, Math.round(min2 / gl.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new zs(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.x6 = ny4Var3;
                ny4Var3.R = new po1(cVar5, ny4Var3, oscVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(ny4Var3, new FrameLayout.LayoutParams(-1, -1));
                ny4Var3.setFocusableInTouchMode(true);
                ny4Var3.setOnKeyListener(new qy1(ny4Var3, (byte) 0));
                ny4Var3.requestFocus();
                ny4Var3.g();
                return;
            case 1:
                c cVar6 = (c) obj8;
                osc oscVar4 = (osc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                ty1 ty1Var2 = (ty1) obj7;
                RectF rectF = (RectF) obj4;
                rsc rscVar4 = (rsc) obj;
                cVar6.getClass();
                oscVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ty1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                ty1Var2.setLayoutParams(layoutParams2);
                ty1Var2.post(new oy1(cVar6, ty1Var2, frameLayout5, oscVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, rscVar4));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                tj5 tj5Var = (tj5) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        fg7.s1(launchActivity.P).c4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity.z0(this.n, tj5Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    tj5Var.run();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                launchActivity.F0(ij.E(launchActivity, ue6.M0(2131751411, null), ue6.M0(2131748641, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                tj5 tj5Var2 = (tj5) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    tj5Var2.run();
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                if (tLObject2 != null) {
                    fg7.s1(i).j4(authorizationform.users, false);
                    launchActivity2.t0(new h58(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    return;
                }
                return;
            case 4:
                fk6 fk6Var = (fk6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                it8 it8Var = (it8) obj5;
                lt8 lt8Var = (lt8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                xk6 xk6Var = fk6Var.w;
                o51 o51Var = fk6Var.b;
                zd4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    o51Var.i(ue6.a0(null, null, 2131745687, it8Var.a), false, true);
                    if (i == 7) {
                        H = ue6.M0(2131745691, null);
                    } else {
                        H = ue6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    o51Var.g(H, false);
                    o51Var.setLoading(false);
                    o51Var.setOnClickListener(new mh(fk6Var, lt8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    fk6Var.e = "RESPONSE_FALSE";
                    new p31(xk6Var.a0, null).H(2131624012, ue6.a0(null, null, 2131743525, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    fk6Var.e = tL_error.text;
                    new p31(xk6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                f2b f2bVar = (f2b) obj8;
                ((boolean[]) obj7)[0] = true;
                f2bVar.Y((z77) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new o0b(f2bVar, (boolean[]) obj3, this.n, (phc) obj2, (phc) obj));
                return;
        }
    }

    public oy1(f2b f2bVar, boolean[] zArr, z77 z77Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, phc phcVar, phc phcVar2) {
        this.a = (byte) 5;
        this.b = f2bVar;
        this.e = zArr;
        this.d = z77Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = phcVar;
        this.r = phcVar2;
    }

    public oy1(c cVar, ty1 ty1Var, FrameLayout frameLayout, osc oscVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, rsc rscVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = ty1Var;
        this.d = frameLayout;
        this.c = oscVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rscVar;
    }

    public oy1(c cVar, osc oscVar, FrameLayout frameLayout, ty1 ty1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, rsc rscVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = oscVar;
        this.d = frameLayout;
        this.e = ty1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rscVar;
    }

    public oy1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
