package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
public final class ey1 implements Runnable {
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

    public ey1(dl6 dl6Var, TLObject tLObject, jxb jxbVar, wt8 wt8Var, int i, zt8 zt8Var, i7c i7cVar, String str, pge pgeVar) {
        this.a = (byte) 4;
        this.b = dl6Var;
        this.e = tLObject;
        this.d = jxbVar;
        this.c = wt8Var;
        this.n = i;
        this.s = zt8Var;
        this.f = i7cVar;
        this.h = str;
        this.r = pgeVar;
    }

    @Override
    public final void run() {
        int[] iArr;
        int[] iArr2;
        cn0 cn0Var;
        char c;
        boolean z;
        rwf rwfVar;
        String str;
        boolean z2;
        owf owfVar;
        d05 d05Var;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        rwf rwfVar2;
        float f;
        float f2;
        cn0 cn0Var2;
        um0 um0Var;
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
                lwf lwfVar = (lwf) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                fy1 fy1Var = (fy1) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                lwfVar.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fy1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + iArr[0]) - iArr2[0]);
                layoutParams.topMargin = Math.round((rectF.top + iArr[1]) - iArr2[1]);
                fy1Var.setLayoutParams(layoutParams);
                fy1Var.post(new ey1(cVar2, fy1Var, frameLayout, lwfVar, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (owf) obj));
                return;
            case 1:
                c cVar3 = (c) obj8;
                fy1 fy1Var2 = (fy1) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                lwf lwfVar2 = (lwf) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                owf owfVar2 = (owf) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                wu1 wu1Var = chatActivityEnterView2.H3;
                d05 d05Var2 = new d05(context, fy1Var2, chatActivityEnterView2.N4, new by1(cVar3, frameLayout2, (byte) 0));
                d05Var2.f0 = true;
                d05Var2.d0 = true;
                d05Var2.i(220);
                d05Var2.O = 0;
                float f3 = ChatActivityEnterView.s9;
                ma2 I0 = chatActivityEnterView2.I0();
                en0 en0Var = chatActivityEnterView2.N1;
                if (en0Var != null && I0 != null && (cn0Var2 = I0.r) != null && (um0Var = cn0Var2.w) != null) {
                    cn0Var = en0Var.c(d05Var2, um0Var, false);
                } else {
                    cn0Var = null;
                }
                d05Var2.V = cn0Var;
                d05Var2.c0 = new o11(d05Var2, lwfVar2, (byte) 22);
                d05Var2.b0 = new qo1(lwfVar2, frameLayout2, fy1Var2, (byte) 9);
                lwfVar2.setLanguageMenuUp(true);
                int M0 = chatActivityEnterView2.M0(ave.A6);
                int M = layoutParams2.topMargin - pm.M(28.0f);
                int i3 = 0;
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 < arrayList2.size() && arrayList2.get(i4) != null) {
                        f2 = 54.0f;
                    } else {
                        f2 = 44.0f;
                    }
                    i3 += pm.M(f2);
                }
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                frameLayout2.getLocationInWindow(iArr3);
                chatActivityEnterView2.getLocationInWindow(iArr4);
                int M2 = pm.M(8.0f);
                if (wu1Var != null && wu1Var.getActionBar() != null) {
                    int[] iArr5 = new int[2];
                    wu1Var.getActionBar().getLocationInWindow(iArr5);
                    c = 1;
                    M2 = pm.M(8.0f) + wu1Var.getActionBar().getHeight() + (iArr5[1] - iArr3[1]);
                } else {
                    c = 1;
                }
                int i5 = M2;
                int M3 = (iArr4[c] - iArr3[c]) - pm.M(8.0f);
                int M4 = (M3 - i5) - pm.M(12.0f);
                if (M < pm.M(198.0f) && M4 > M) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    d05Var2.W = i5;
                    d05Var2.a0 = M3;
                }
                int min = Math.min(i3, pm.M(286.0f));
                int M5 = pm.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new s8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    if (i6 < arrayList2.size()) {
                        rwfVar = (rwf) arrayList2.get(i6);
                    } else {
                        rwfVar = null;
                    }
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    if (rwfVar != null) {
                        str = rwfVar.a;
                    } else {
                        str = null;
                    }
                    if (i6 == i2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    t43 t43Var = xo3.M0;
                    m7 m7Var = new m7(context2, charSequence, str, M0, z2);
                    int i7 = M0;
                    FrameLayout frameLayout3 = frameLayout2;
                    ArrayList arrayList3 = arrayList;
                    m7Var.setBackground(ave.d0(ave.q1(0.08f, i7), 2, -1));
                    if (rwfVar == null) {
                        m7Var.setOnClickListener(new ag(d05Var2, owfVar2, i6, (byte) 4));
                        owfVar = owfVar2;
                        d05Var = d05Var2;
                        M0 = i7;
                        cVar = cVar3;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        rwfVar2 = rwfVar;
                    } else {
                        M0 = i7;
                        owfVar = owfVar2;
                        d05Var = d05Var2;
                        cVar = cVar3;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        rwfVar2 = rwfVar;
                        m7Var.setOnClickListener(new ch(cVar, rwfVar2, M0, d05Var, (byte) 3));
                    }
                    if (rwfVar2 != null) {
                        f = 54.0f;
                    } else {
                        f = 44.0f;
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(i, pm.M(f)));
                    i6++;
                    chatActivityEnterView2 = chatActivityEnterView;
                    frameLayout2 = frameLayout3;
                    arrayList = arrayList3;
                    owfVar2 = owfVar;
                    cVar3 = cVar;
                    d05Var2 = d05Var;
                }
                FrameLayout frameLayout4 = frameLayout2;
                d05 d05Var3 = d05Var2;
                c cVar4 = cVar3;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout5 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout5.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                d05Var3.a(frameLayout5, Math.round(min2 / pm.p) + 12, null);
                frameLayout5.setBackground(null);
                if (frameLayout5.getParent() instanceof View) {
                    ((View) frameLayout5.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new nu(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = d05Var3;
                d05Var3.U = new wo1(cVar4, d05Var3, lwfVar2, frameLayout4, (byte) 5);
                frameLayout4.addView(d05Var3, new FrameLayout.LayoutParams(-1, -1));
                d05Var3.setFocusableInTouchMode(true);
                d05Var3.setOnKeyListener(new cy1(d05Var3, (byte) 0));
                d05Var3.requestFocus();
                d05Var3.g();
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr6 = (int[]) obj6;
                b36 b36Var = (b36) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.I1;
                if (tLObject instanceof wld) {
                    wld wldVar = (wld) tLObject;
                    if (!wldVar.chats.isEmpty()) {
                        gg7.w1(launchActivity.S).h4(wldVar.chats, false);
                        iArr6[0] = launchActivity.A0(this.n, b36Var, num, num2, l, num3, null, wldVar.chats.get(0), null, null, 0, -1);
                        return;
                    }
                }
                try {
                    b36Var.run();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                launchActivity.G0(sk.E(launchActivity, rf6.M0(2131751377, null), rf6.M0(2131748531, null)));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                b36 b36Var2 = (b36) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                tdd tddVar = (tdd) obj5;
                iwd iwdVar = (iwd) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.I1;
                try {
                    b36Var2.run();
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                if (tLObject2 != null) {
                    gg7.w1(i2).o4(tddVar.users, false);
                    launchActivity2.u0(new x68(5, iwdVar.bot_id, iwdVar.scope, iwdVar.public_key, str3, str4, str5, tddVar, (led) tLObject2));
                    return;
                }
                return;
            case 4:
                dl6 dl6Var = (dl6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                jxb jxbVar = (jxb) obj6;
                wt8 wt8Var = (wt8) obj5;
                zt8 zt8Var = (zt8) obj4;
                i7c i7cVar = (i7c) obj3;
                String str7 = (String) obj2;
                pge pgeVar = (pge) obj;
                tl6 tl6Var = dl6Var.w;
                k61 k61Var = dl6Var.b;
                qe4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + jxbVar);
                if (loa.d(flb.boolTrue, tLObject3)) {
                    k61Var.i(rf6.a0(null, null, 2131745496, wt8Var.a), false, true);
                    if (i2 == 7) {
                        H = rf6.M0(2131745500, null);
                    } else {
                        H = rf6.H(',', "SMSFeePurchaseTextDays", i2);
                    }
                    k61Var.g(H, false);
                    k61Var.setLoading(false);
                    k61Var.setOnClickListener(new bj(dl6Var, zt8Var, i7cVar, str7, pgeVar, (byte) 9));
                    return;
                } else if (loa.d(flb.boolFalse, tLObject3)) {
                    dl6Var.e = "RESPONSE_FALSE";
                    new j41(tl6Var.d0, null).H(2131624012, rf6.a0(null, null, 2131743291, "RESPONSE_FALSE"));
                    return;
                } else if (jxbVar != null) {
                    dl6Var.e = jxbVar.text;
                    new j41(tl6Var.d0, null).f0(jxbVar, false);
                    return;
                } else {
                    return;
                }
            default:
                l0b l0bVar = (l0b) obj8;
                ((boolean[]) obj7)[0] = true;
                l0bVar.Y((z77) obj6, (g2c) obj5, (kqd) obj4, new xya(l0bVar, (boolean[]) obj3, this.n, (yjf) obj2, (yjf) obj));
                return;
        }
    }

    public ey1(l0b l0bVar, boolean[] zArr, z77 z77Var, g2c g2cVar, kqd kqdVar, boolean[] zArr2, int i, yjf yjfVar, yjf yjfVar2) {
        this.a = (byte) 5;
        this.b = l0bVar;
        this.e = zArr;
        this.d = z77Var;
        this.c = g2cVar;
        this.s = kqdVar;
        this.f = zArr2;
        this.n = i;
        this.h = yjfVar;
        this.r = yjfVar2;
    }

    public ey1(c cVar, fy1 fy1Var, FrameLayout frameLayout, lwf lwfVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, owf owfVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = fy1Var;
        this.d = frameLayout;
        this.e = lwfVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = owfVar;
    }

    public ey1(c cVar, lwf lwfVar, FrameLayout frameLayout, fy1 fy1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, owf owfVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = lwfVar;
        this.d = frameLayout;
        this.c = fy1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = owfVar;
    }

    public ey1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
