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

    public bz1(ml6 ml6Var, TLObject tLObject, TLRPC.TL_error tL_error, kv8 kv8Var, int i, nv8 nv8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = ml6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = kv8Var;
        this.n = i;
        this.s = nv8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        hm0 hm0Var;
        char c;
        boolean z;
        ivc ivcVar;
        String str;
        boolean z2;
        gvc gvcVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        ivc ivcVar2;
        c cVar;
        rz4 rz4Var;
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
                gz1 gz1Var = (gz1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                dvc dvcVar = (dvc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                gvc gvcVar2 = (gvc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                bw1 bw1Var = chatActivityEnterView2.E3;
                rz4 rz4Var2 = new rz4(context, gz1Var, chatActivityEnterView2.K4, new cz1(cVar2, frameLayout, (byte) 0));
                rz4Var2.c0 = true;
                rz4Var2.a0 = true;
                rz4Var2.M = pl.M(220.0f);
                rz4Var2.L = 0;
                int i2 = ChatActivityEnterView.Y7;
                ob2 F0 = chatActivityEnterView2.F0();
                jm0 jm0Var = chatActivityEnterView2.K1;
                if (jm0Var != null && F0 != null && (hm0Var2 = F0.r) != null && (zl0Var = hm0Var2.w) != null) {
                    hm0Var = jm0Var.c(rz4Var2, zl0Var, false);
                } else {
                    hm0Var = null;
                }
                rz4Var2.S = hm0Var;
                rz4Var2.W = new g11(rz4Var2, dvcVar, (byte) 22);
                rz4Var2.V = new no1(dvcVar, frameLayout, gz1Var, (byte) 11);
                dvcVar.setLanguageMenuUp(true);
                int I0 = chatActivityEnterView2.I0(lvb.G6);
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
                if (bw1Var != null && bw1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    bw1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = pl.M(8.0f) + bw1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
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
                    rz4Var2.T = i5;
                    rz4Var2.U = M3;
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
                scrollView.setOnTouchListener(new q8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (i6 < arrayList3.size()) {
                        ivcVar = (ivc) arrayList3.get(i6);
                    } else {
                        ivcVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    if (ivcVar != null) {
                        str = ivcVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    j63 j63Var = dp3.J0;
                    l7 l7Var = new l7(context2, charSequence, str, I0, z2);
                    int i7 = I0;
                    FrameLayout frameLayout2 = frameLayout;
                    dvc dvcVar2 = dvcVar;
                    l7Var.setBackground(lvb.f0(lvb.p1(0.08f, i7), 2, -1));
                    if (ivcVar == null) {
                        l7Var.setOnClickListener(new ie(rz4Var2, gvcVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        gvcVar = gvcVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        ivcVar2 = ivcVar;
                        rz4Var = rz4Var2;
                        I0 = i7;
                    } else {
                        I0 = i7;
                        c cVar4 = cVar2;
                        gvcVar = gvcVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        ivcVar2 = ivcVar;
                        cVar = cVar4;
                        rz4Var = rz4Var2;
                        l7Var.setOnClickListener(new rf(cVar4, ivcVar2, I0, rz4Var2, (byte) 3));
                    }
                    if (ivcVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(l7Var, new LinearLayout.LayoutParams(-1, pl.M(f)));
                    i6++;
                    gvc gvcVar3 = gvcVar;
                    cVar2 = cVar;
                    gvcVar2 = gvcVar3;
                    rz4Var2 = rz4Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    dvcVar = dvcVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                FrameLayout frameLayout3 = frameLayout;
                dvc dvcVar3 = dvcVar;
                rz4 rz4Var3 = rz4Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                rz4Var3.a(frameLayout4, Math.round(min2 / pl.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new ot(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.y6 = rz4Var3;
                rz4Var3.R = new dp1(cVar5, rz4Var3, dvcVar3, frameLayout3, (byte) 5);
                frameLayout3.addView(rz4Var3, new FrameLayout.LayoutParams(-1, -1));
                rz4Var3.setFocusableInTouchMode(true);
                rz4Var3.setOnKeyListener(new dz1(rz4Var3, (byte) 0));
                rz4Var3.requestFocus();
                rz4Var3.g();
                return;
            case 1:
                c cVar6 = (c) obj8;
                dvc dvcVar4 = (dvc) obj5;
                FrameLayout frameLayout5 = (FrameLayout) obj6;
                gz1 gz1Var2 = (gz1) obj7;
                RectF rectF = (RectF) obj4;
                gvc gvcVar4 = (gvc) obj;
                cVar6.getClass();
                dvcVar4.getLocationInWindow(new int[2]);
                frameLayout5.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                gz1Var2.setLayoutParams(layoutParams2);
                gz1Var2.post(new bz1(cVar6, gz1Var2, frameLayout5, dvcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, gvcVar4));
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                oh5 oh5Var = (oh5) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        kh7.s1(launchActivity.P).d4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity.z0(this.n, oh5Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    oh5Var.run();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                launchActivity.F0(rj.E(launchActivity, ag6.M0(2131751411, null), ag6.M0(2131748638, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                oh5 oh5Var2 = (oh5) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    oh5Var2.run();
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
                if (tLObject2 != null) {
                    kh7.s1(i).k4(authorizationform.users, false);
                    launchActivity2.t0(new k78(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    return;
                }
                return;
            case 4:
                ml6 ml6Var = (ml6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                kv8 kv8Var = (kv8) obj5;
                nv8 nv8Var = (nv8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                dm6 dm6Var = ml6Var.w;
                b61 b61Var = ml6Var.b;
                ef4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    b61Var.i(ag6.a0(null, null, 2131745639, kv8Var.a), false, true);
                    if (i == 7) {
                        H = ag6.M0(2131745643, null);
                    } else {
                        H = ag6.H(',', "SMSFeePurchaseTextDays", i);
                    }
                    b61Var.g(H, false);
                    b61Var.setLoading(false);
                    b61Var.setOnClickListener(new vh(ml6Var, nv8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    ml6Var.e = "RESPONSE_FALSE";
                    new c41(dm6Var.a0, null).H(2131624012, ag6.a0(null, null, 2131743474, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    ml6Var.e = tL_error.text;
                    new c41(dm6Var.a0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                o4b o4bVar = (o4b) obj8;
                ((boolean[]) obj7)[0] = true;
                o4bVar.Y((e97) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new y2b(o4bVar, (boolean[]) obj3, this.n, (fkc) obj2, (fkc) obj));
                return;
        }
    }

    public bz1(o4b o4bVar, boolean[] zArr, e97 e97Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, fkc fkcVar, fkc fkcVar2) {
        this.a = (byte) 5;
        this.b = o4bVar;
        this.e = zArr;
        this.d = e97Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = fkcVar;
        this.r = fkcVar2;
    }

    public bz1(c cVar, gz1 gz1Var, FrameLayout frameLayout, dvc dvcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, gvc gvcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = gz1Var;
        this.d = frameLayout;
        this.c = dvcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = gvcVar;
    }

    public bz1(c cVar, dvc dvcVar, FrameLayout frameLayout, gz1 gz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, gvc gvcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = dvcVar;
        this.d = frameLayout;
        this.e = gz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = gvcVar;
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
