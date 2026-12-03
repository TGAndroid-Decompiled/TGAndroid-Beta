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
public final class bz1 implements Runnable {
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

    public bz1(zk6 zk6Var, TLObject tLObject, TLRPC.TL_error tL_error, bu8 bu8Var, int i, fu8 fu8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = zk6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = bu8Var;
        this.n = i;
        this.s = fu8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        gm0 gm0Var;
        char c;
        boolean z;
        stc stcVar;
        String str;
        boolean z2;
        qtc qtcVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        stc stcVar2;
        c cVar;
        hz4 hz4Var;
        float f;
        float f2;
        gm0 gm0Var2;
        yl0 yl0Var;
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
                gz1 gz1Var = (gz1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                ntc ntcVar = (ntc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                qtc qtcVar2 = (qtc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                bw1 bw1Var = chatActivityEnterView2.E3;
                hz4 hz4Var2 = new hz4(context, gz1Var, chatActivityEnterView2.K4, new cz1(cVar2, frameLayout, (byte) 0));
                hz4Var2.c0 = true;
                hz4Var2.a0 = true;
                hz4Var2.M = ol.M(220.0f);
                hz4Var2.L = 0;
                int i2 = ChatActivityEnterView.Y7;
                ob2 G0 = chatActivityEnterView2.G0();
                im0 im0Var = chatActivityEnterView2.K1;
                if (im0Var != null && G0 != null && (gm0Var2 = G0.r) != null && (yl0Var = gm0Var2.w) != null) {
                    gm0Var = im0Var.c(hz4Var2, yl0Var, false);
                } else {
                    gm0Var = null;
                }
                hz4Var2.S = gm0Var;
                hz4Var2.W = new f11(hz4Var2, ntcVar, (byte) 22);
                hz4Var2.V = new po1(ntcVar, frameLayout, gz1Var, (byte) 11);
                ntcVar.setLanguageMenuUp(true);
                int J0 = chatActivityEnterView2.J0(wtb.G6);
                int M = layoutParams.topMargin - ol.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (i4 < arrayList3.size() && arrayList3.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += ol.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = ol.M(8.0f);
                if (bw1Var != null && bw1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    bw1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = ol.M(8.0f) + bw1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - ol.M(8.0f);
                int M4 = (M3 - i5) - ol.M(12.0f);
                if (M < ol.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    hz4Var2.T = i5;
                    hz4Var2.U = M3;
                }
                int min = Math.min(i3, ol.M(286.0f));
                int M5 = ol.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new p8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (i6 < arrayList3.size()) {
                        stcVar = (stc) arrayList3.get(i6);
                    } else {
                        stcVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (stcVar != null) {
                        str = stcVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j63 j63Var = cp3.J0;
                    k7 k7Var = new k7(context2, charSequence, str, J0, z2);
                    int i7 = J0;
                    FrameLayout frameLayout2 = frameLayout;
                    ntc ntcVar2 = ntcVar;
                    k7Var.setBackground(wtb.f0(wtb.p1(0.08f, i7), 2, -1));
                    if (stcVar == null) {
                        k7Var.setOnClickListener(new he(hz4Var2, qtcVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        qtcVar = qtcVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        stcVar2 = stcVar;
                        hz4Var = hz4Var2;
                        J0 = i7;
                    } else {
                        J0 = i7;
                        c cVar4 = cVar2;
                        qtcVar = qtcVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        stcVar2 = stcVar;
                        cVar = cVar4;
                        hz4Var = hz4Var2;
                        k7Var.setOnClickListener(new qf(cVar4, stcVar2, J0, hz4Var2, (byte) 3));
                    }
                    if (stcVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(k7Var, new LinearLayout.LayoutParams(-1, ol.M(f)));
                    i6++;
                    qtc qtcVar3 = qtcVar;
                    cVar2 = cVar;
                    qtcVar2 = qtcVar3;
                    hz4Var2 = hz4Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    ntcVar = ntcVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                ntc ntcVar3 = ntcVar;
                hz4 hz4Var3 = hz4Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                hz4Var3.a(frameLayout4, Math.round(min2 / ol.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new nt(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.y6 = hz4Var3;
                hz4Var3.R = new cp1(cVar5, hz4Var3, ntcVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(hz4Var3, new FrameLayout.LayoutParams(-1, -1));
                hz4Var3.setFocusableInTouchMode(true);
                hz4Var3.setOnKeyListener(new dz1(hz4Var3, (byte) 0));
                hz4Var3.requestFocus();
                hz4Var3.g();
                return;
            case 1:
                c cVar6 = (c) obj8;
                ntc ntcVar4 = (ntc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                gz1 gz1Var2 = (gz1) obj7;
                RectF rectF = (RectF) obj4;
                qtc qtcVar4 = (qtc) obj;
                cVar6.getClass();
                ntcVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                gz1Var2.setLayoutParams(layoutParams2);
                gz1Var2.post(new bz1(cVar6, gz1Var2, frameLayout5, ntcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, qtcVar4));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                nk5 nk5Var = (nk5) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        yg7.s1(launchActivity.P).b4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity.z0(this.n, nk5Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    nk5Var.run();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                launchActivity.F0(qj.E(launchActivity, of6.M0(2131751411, null), of6.M0(2131748638, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                nk5 nk5Var2 = (nk5) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    nk5Var2.run();
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                if (tLObject2 != null) {
                    yg7.s1(i).i4(authorizationform.users, false);
                    launchActivity2.t0(new a68(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    return;
                }
                return;
            case 4:
                zk6 zk6Var = (zk6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                bu8 bu8Var = (bu8) obj5;
                fu8 fu8Var = (fu8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                rl6 rl6Var = zk6Var.w;
                a61 a61Var = zk6Var.b;
                ue4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    a61Var.i(of6.a0(null, null, 2131745682, bu8Var.a), false, true);
                    if (i == 7) {
                        H = of6.M0(2131745686, null);
                    } else {
                        H = of6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    a61Var.g(H, false);
                    a61Var.setLoading(false);
                    a61Var.setOnClickListener(new uh(zk6Var, fu8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    zk6Var.e = "RESPONSE_FALSE";
                    new b41(rl6Var.a0, null).H(2131624012, of6.a0(null, null, 2131743519, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    zk6Var.e = tL_error.text;
                    new b41(rl6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                b3b b3bVar = (b3b) obj8;
                ((boolean[]) obj7)[0] = true;
                b3bVar.Y((s87) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new k1b(b3bVar, (boolean[]) obj3, this.n, (pic) obj2, (pic) obj));
                return;
        }
    }

    public bz1(b3b b3bVar, boolean[] zArr, s87 s87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, pic picVar, pic picVar2) {
        this.a = (byte) 5;
        this.b = b3bVar;
        this.e = zArr;
        this.d = s87Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = picVar;
        this.r = picVar2;
    }

    public bz1(c cVar, gz1 gz1Var, FrameLayout frameLayout, ntc ntcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, qtc qtcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = gz1Var;
        this.d = frameLayout;
        this.c = ntcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = qtcVar;
    }

    public bz1(c cVar, ntc ntcVar, FrameLayout frameLayout, gz1 gz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, qtc qtcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = ntcVar;
        this.d = frameLayout;
        this.e = gz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = qtcVar;
    }

    public bz1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
