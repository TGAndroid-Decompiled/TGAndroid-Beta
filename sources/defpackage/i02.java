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
public final class i02 implements Runnable {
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

    public i02(dt6 dt6Var, TLObject tLObject, TLRPC.TL_error tL_error, j49 j49Var, int i, n49 n49Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = dt6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = j49Var;
        this.n = i;
        this.s = n49Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override
    public final void run() {
        int[] iArr;
        int[] iArr2;
        hn0 hn0Var;
        char c;
        boolean z;
        o8d o8dVar;
        String str;
        boolean z2;
        m8d m8dVar;
        s55 s55Var;
        j8d j8dVar;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        o8d o8dVar2;
        float f;
        float f2;
        hn0 hn0Var2;
        zm0 zm0Var;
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
                j8d j8dVar2 = (j8d) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                j02 j02Var = (j02) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                j8dVar2.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j02Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                j02Var.setLayoutParams(layoutParams);
                j02Var.post(new i02(cVar2, j02Var, frameLayout, j8dVar2, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (m8d) obj));
                return;
            case 1:
                c cVar3 = (c) obj8;
                j02 j02Var2 = (j02) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                j8d j8dVar3 = (j8d) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                m8d m8dVar2 = (m8d) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                zw1 zw1Var = chatActivityEnterView2.H3;
                s55 s55Var2 = new s55(context, j02Var2, chatActivityEnterView2.N4, new f02(cVar3, frameLayout2, (byte) 0));
                s55Var2.f0 = true;
                s55Var2.d0 = true;
                s55Var2.P = cm.M(220.0f);
                s55Var2.O = 0;
                float f3 = ChatActivityEnterView.j9;
                dd2 H0 = chatActivityEnterView2.H0();
                jn0 jn0Var = chatActivityEnterView2.N1;
                if (jn0Var != null && H0 != null && (hn0Var2 = H0.r) != null && (zm0Var = hn0Var2.w) != null) {
                    hn0Var = jn0Var.c(s55Var2, zm0Var, false);
                } else {
                    hn0Var = null;
                }
                s55Var2.V = hn0Var;
                s55Var2.c0 = new g21(s55Var2, j8dVar3, (byte) 22);
                s55Var2.b0 = new hq1(j8dVar3, frameLayout2, j02Var2, (byte) 8);
                j8dVar3.setLanguageMenuUp(true);
                int L0 = chatActivityEnterView2.L0(j6c.A6);
                int M = layoutParams2.topMargin - cm.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 < arrayList2.size() && arrayList2.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += cm.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout2.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = cm.M(8.0f);
                if (zw1Var != null && zw1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    zw1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = cm.M(8.0f) + zw1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - cm.M(8.0f);
                int M4 = (M3 - i5) - cm.M(12.0f);
                if (M < cm.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    s55Var2.W = i5;
                    s55Var2.a0 = M3;
                }
                int min = Math.min(i3, cm.M(286.0f));
                int M5 = cm.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, cm.M(6.0f), 0, cm.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new s8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    if (i6 < arrayList2.size()) {
                        o8dVar = (o8d) arrayList2.get(i6);
                    } else {
                        o8dVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    if (o8dVar != null) {
                        str = o8dVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i83 i83Var = ns3.M0;
                    m7 m7Var = new m7(context2, charSequence, str, L0, z2);
                    int i7 = L0;
                    FrameLayout frameLayout3 = frameLayout2;
                    c cVar4 = cVar3;
                    m7Var.setBackground(j6c.c0(j6c.p1(0.08f, i7), 2, -1));
                    if (o8dVar == null) {
                        m7Var.setOnClickListener(new ve(s55Var2, m8dVar2, i6, (byte) 4));
                        m8dVar = m8dVar2;
                        s55Var = s55Var2;
                        L0 = i7;
                        j8dVar = j8dVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        o8dVar2 = o8dVar;
                    } else {
                        m8dVar = m8dVar2;
                        L0 = i7;
                        s55Var = s55Var2;
                        j8dVar = j8dVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        o8dVar2 = o8dVar;
                        m7Var.setOnClickListener(new eg(cVar, o8dVar2, L0, s55Var, (byte) 3));
                    }
                    if (o8dVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(i, cm.M(f)));
                    i6++;
                    m8dVar2 = m8dVar;
                    cVar3 = cVar;
                    s55Var2 = s55Var;
                    frameLayout2 = frameLayout3;
                    chatActivityEnterView2 = chatActivityEnterView;
                    j8dVar3 = j8dVar;
                }
                FrameLayout frameLayout4 = frameLayout2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                j8d j8dVar4 = j8dVar3;
                s55 s55Var3 = s55Var2;
                c cVar5 = cVar3;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout5 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout5.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                s55Var3.a(frameLayout5, Math.round(min2 / cm.p) + 12, null);
                frameLayout5.setBackground(null);
                if (frameLayout5.getParent() instanceof View) {
                    ((View) frameLayout5.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new cu(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = s55Var3;
                s55Var3.U = new eq1(cVar5, s55Var3, j8dVar4, frameLayout4, (byte) 5);
                frameLayout4.addView(s55Var3, new FrameLayout.LayoutParams(-1, -1));
                s55Var3.setFocusableInTouchMode(true);
                s55Var3.setOnKeyListener(new g02(s55Var3, (byte) 0));
                s55Var3.requestFocus();
                s55Var3.g();
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                xb6 xb6Var = (xb6) obj7;
                TLObject tLObject = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (tLObject != null) {
                    ep7.s1(i2).k4(authorizationform.users, false);
                    launchActivity.t0(new lg8(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, str4, authorizationform, (TL_account.Password) tLObject));
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                xb6 xb6Var2 = (xb6) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.G1;
                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        ep7.s1(launchActivity2.S).d4(tL_messages_chats.chats, false);
                        iArr6[0] = launchActivity2.z0(this.n, xb6Var2, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    xb6Var2.run();
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                launchActivity2.F0(ek.E(launchActivity2, on6.M0(2131751413, null), on6.M0(2131748577, null)));
                return;
            case 4:
                dt6 dt6Var = (dt6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                j49 j49Var = (j49) obj5;
                n49 n49Var = (n49) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                ut6 ut6Var = dt6Var.w;
                f71 f71Var = dt6Var.b;
                pj4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (tLObject3 instanceof TLRPC.TL_boolTrue) {
                    f71Var.i(on6.a0(null, null, 2131745571, j49Var.a), false, true);
                    if (i2 == 7) {
                        H = on6.M0(2131745575, null);
                    } else {
                        H = on6.H(',', "SMSFeePurchaseTextDays", i2);
                    }
                    f71Var.g(H, false);
                    f71Var.setLoading(false);
                    f71Var.setOnClickListener(new ii(dt6Var, n49Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    dt6Var.e = "RESPONSE_FALSE";
                    new d51(ut6Var.d0, null).H(2131624012, on6.a0(null, null, 2131743400, "RESPONSE_FALSE"));
                    return;
                } else if (tL_error != null) {
                    dt6Var.e = tL_error.text;
                    new d51(ut6Var.d0, null).g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            default:
                afb afbVar = (afb) obj8;
                ((boolean[]) obj7)[0] = true;
                afbVar.Y((ug7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new kdb(afbVar, (boolean[]) obj3, this.n, (yvc) obj2, (yvc) obj));
                return;
        }
    }

    public i02(afb afbVar, boolean[] zArr, ug7 ug7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, yvc yvcVar, yvc yvcVar2) {
        this.a = (byte) 5;
        this.b = afbVar;
        this.e = zArr;
        this.d = ug7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = yvcVar;
        this.r = yvcVar2;
    }

    public i02(c cVar, j02 j02Var, FrameLayout frameLayout, j8d j8dVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, m8d m8dVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = j02Var;
        this.d = frameLayout;
        this.e = j8dVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = m8dVar;
    }

    public i02(c cVar, j8d j8dVar, FrameLayout frameLayout, j02 j02Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, m8d m8dVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = j8dVar;
        this.d = frameLayout;
        this.c = j02Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = m8dVar;
    }

    public i02(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
