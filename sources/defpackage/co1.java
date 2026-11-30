package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class co1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public co1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        so4 so4Var = (so4) this.b;
        TLObject tLObject = (TLObject) this.c;
        ngc ngcVar = (ngc) this.e;
        int i = -1;
        so4Var.u2 = -1;
        e eVar = so4Var.r1;
        qg4.w0((TLRPC.TL_error) this.d, eVar, e31.b0(eVar));
        int i2 = 0;
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                ArrayList<TLRPC.Update> arrayList = updates.updates;
                if (arrayList.isEmpty()) {
                    TLRPC.Update update = updates.update;
                    if (update instanceof TL_update.TL_updateDialogFilter) {
                        i = ((TL_update.TL_updateDialogFilter) update).id;
                    }
                } else {
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (arrayList.get(i2) instanceof TL_update.TL_updateDialogFilter) {
                            i = ((TL_update.TL_updateDialogFilter) arrayList.get(i2)).id;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (so4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new j61(so4Var, ngcVar, i, (byte) 2));
                return;
            }
            if (so4Var.V1 != null) {
                eVar.getMessagesController().F(so4Var.T1, true);
            }
            so4Var.v2 = true;
            so4Var.dismiss();
            ngcVar.a(Integer.valueOf(i));
            return;
        }
        so4Var.g2.a(false);
    }

    private final void b() {
        p45 p45Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (!wallettransaction.pending && !wallettransaction.failed && !TextUtils.isEmpty(wallettransaction.id)) {
            return;
        }
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        cVar.r.remove(wallettransaction);
        ngc ngcVar = (ngc) cVar.q.remove(wallettransaction);
        if (ngcVar != null) {
            ngcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (p45Var = cVar.o) != null) {
            p45Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void c() {
        byte[] bArr = (byte[]) this.b;
        c55 c55Var = (c55) this.c;
        String str = (String) this.d;
        s65 s65Var = (s65) this.e;
        if (bArr == null) {
            c55Var.a(str);
        } else {
            s65Var.a(bArr);
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        a75 a75Var = (a75) this.b;
        u45 u45Var = (u45) this.c;
        w65 w65Var = (w65) this.d;
        c55 c55Var = (c55) this.e;
        try {
            jSONObject = WalletEngine2.signData(u45Var, w65Var.a, w65Var.h, w65Var.g, new JSONObject(w65Var.k), a75.n(w65Var.a.manifest.url), a75Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = a75.h("sign data", e);
            jSONObject = null;
        }
        hl.d3(new ib7(a75Var, w65Var, u45Var, c55Var, jSONObject, h, (byte) 15));
    }

    private final void e() {
        ((a75) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (t62) this.e);
    }

    private final void f() {
        byte[] bArr;
        a75 a75Var = (a75) this.b;
        v65 v65Var = (v65) this.c;
        lk3 lk3Var = (lk3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = a75Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        c55 c55Var = new c55(v65Var, lk3Var, (byte) 2);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new a65(a75Var, (Object) c55Var, (TLObject) tonconnectsession, y, bArr2, (Object) v65Var, (byte) 1));
        } else {
            c55Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        boolean z;
        float f;
        float f2;
        char c;
        float f3;
        pta ptaVar;
        pta ptaVar2;
        boolean z2;
        int w0;
        int i;
        int i2;
        int i3;
        ViewGroup viewGroup;
        int i4;
        String[] strArr;
        lg2 lg2Var;
        long B1;
        int i5;
        ArrayList arrayList;
        int i6;
        kg2 kg2Var;
        String lowerCase;
        boolean z3;
        String str;
        String str2;
        String str3;
        String str4;
        char c2;
        CountDownLatch countDownLatch;
        boolean z4;
        int i7;
        boolean z5;
        int i8;
        byte b = this.a;
        boolean z6 = true;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj4;
                uh7 uh7Var = (uh7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i9 = messages_messages.messages.get(0).id;
                    a77 a77Var = (a77) cv1Var.G6[0].get(i9);
                    uh7Var.a.c(new sf7(uh7Var, i9, cv1Var.l6, (byte) 4));
                    if (a77Var != null) {
                        TLRPC.Message message = a77Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    cv1Var.I(i9, 0, 0, 0, false, true);
                    return;
                }
                if (messages_messages != null) {
                    cv1Var.D6 = messages_messages.count;
                } else {
                    cv1Var.D6 = 0;
                }
                uh7Var.a.c(new jg7(uh7Var, cv1Var.c(), cv1Var.l6, cv1Var.D6, (byte) 1));
                int i10 = cv1Var.D6;
                if (i10 == 0) {
                    cv1Var.E6 = true;
                    cv1Var.lc(false);
                    return;
                }
                cv1Var.y1.c(2, i10, true);
                cv1Var.V9();
                return;
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0((p43) imageView.getDrawable(), (byte) 28));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(v43.f);
                ofFloat.start();
                return;
            case 2:
                ((cv1) obj4).x9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final ppa ppaVar = (ppa) obj3;
                int[] iArr = (int[]) obj2;
                tba tbaVar = (tba) obj;
                int i11 = ChatActivityEnterView.X7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), 2131755354);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(ppaVar, rwe.e(40, 40, 3));
                    dialog.setContentView(frameLayout);
                    dialog.getWindow().setLayout(-1, -1);
                    dialog.getWindow().clearFlags(1024);
                    dialog.getWindow().clearFlags(67108864);
                    dialog.getWindow().clearFlags(134217728);
                    dialog.getWindow().addFlags(Integer.MIN_VALUE);
                    dialog.getWindow().addFlags(512);
                    dialog.getWindow().addFlags(131072);
                    dialog.getWindow().getAttributes().windowAnimations = 0;
                    dialog.getWindow().getDecorView().setSystemUiVisibility(1792);
                    dialog.getWindow().setStatusBarColor(0);
                    dialog.getWindow().setNavigationBarColor(0);
                    if (xrb.w0(null, xrb.s8, true) == -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hl.m3(dialog, z);
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (hl.B(xrb.w0(null, xrb.a7, true)) >= 0.721f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        hl.j3(dialog, z2);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    final float f5 = iArr2[1];
                    float M = hl.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + hl.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    ppaVar.setTranslationX(M2);
                    ppaVar.setTranslationY(f6);
                    float f7 = chatActivityEnterView.q0.getLayoutParams().width;
                    if (chatActivityEnterView.T7) {
                        f = chatActivityEnterView.q0.getScaleX();
                    } else {
                        f = 1.0f;
                    }
                    float M3 = (f7 * f) / hl.M(40.0f);
                    ppaVar.setPivotX(0.0f);
                    ppaVar.setPivotY(0.0f);
                    ppaVar.setScaleX(0.75f);
                    ppaVar.setScaleY(0.75f);
                    ppaVar.getViewTreeObserver().addOnDrawListener(new mx1(ppaVar, tbaVar));
                    dialog.show();
                    if (!chatActivityEnterView.T7) {
                        f2 = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    } else {
                        f2 = 1.0f;
                    }
                    chatActivityEnterView.q0.setAlpha(f2);
                    lx1 lx1Var = chatActivityEnterView.r0;
                    boolean z7 = chatActivityEnterView.T7;
                    ct3 ct3Var = pta.q;
                    if (z7) {
                        c = 4;
                        ptaVar = null;
                        f3 = 0.5f;
                    } else {
                        c = 4;
                        pta ptaVar3 = new pta(chatActivityEnterView.q0, ct3Var);
                        f3 = 0.5f;
                        ptaVar3.m = dp1.j(0.5f, 750.0f, f2);
                        ptaVar = ptaVar3;
                    }
                    boolean z8 = chatActivityEnterView.T7;
                    ct3 ct3Var2 = pta.r;
                    if (z8) {
                        ptaVar2 = null;
                    } else {
                        pta ptaVar4 = new pta(chatActivityEnterView.q0, ct3Var2);
                        ptaVar4.m = dp1.j(f3, 750.0f, f2);
                        ptaVar2 = ptaVar4;
                    }
                    pta ptaVar5 = new pta(chatActivityEnterView.q0, pta.v);
                    ptaVar5.m = dp1.j(0.0f, 750.0f, f2);
                    ptaVar5.a(new dt3() {
                        @Override
                        public final void a(pta ptaVar6, boolean z9, float f8, float f9) {
                            byte b2 = r6;
                            float f10 = f5;
                            float f11 = f4;
                            ppa ppaVar2 = ppaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i12 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        ppaVar2.setTranslationX(f11);
                                        ppaVar2.setTranslationY(f10);
                                        vba vbaVar = chatActivityEnterView2.q0;
                                        vbaVar.getClass();
                                        vbaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new nx1(chatActivityEnterView2, dialog2, (byte) 0));
                                        return;
                                    }
                                    return;
                                default:
                                    int i13 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        ppaVar2.setTranslationX(f11);
                                        ppaVar2.setTranslationY(f10);
                                        vba vbaVar2 = chatActivityEnterView2.q0;
                                        vbaVar2.getClass();
                                        vbaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new nx1(chatActivityEnterView2, dialog2, (byte) 1));
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    pta ptaVar6 = new pta(ppaVar, pta.o);
                    ptaVar6.b = xxe.a(M2, f4 - hl.M(6.0f), M2);
                    ptaVar6.c = true;
                    ptaVar6.m = dp1.j(f4, 700.0f, 0.75f);
                    ptaVar6.h = f4 - hl.M(6.0f);
                    pta ptaVar7 = new pta(ppaVar, pta.p);
                    ptaVar7.b = xxe.a(f6, f6, hl.M(6.0f) + f5);
                    ptaVar7.c = true;
                    ptaVar7.m = dp1.j(f5, 700.0f, 0.75f);
                    ptaVar7.g = hl.M(6.0f) + f5;
                    ptaVar7.b(new ox1(f5, ppaVar));
                    ptaVar7.a(new dt3() {
                        @Override
                        public final void a(pta ptaVar62, boolean z9, float f8, float f9) {
                            byte b2 = r6;
                            float f10 = f5;
                            float f11 = f4;
                            ppa ppaVar2 = ppaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i12 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        ppaVar2.setTranslationX(f11);
                                        ppaVar2.setTranslationY(f10);
                                        vba vbaVar = chatActivityEnterView2.q0;
                                        vbaVar.getClass();
                                        vbaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new nx1(chatActivityEnterView2, dialog2, (byte) 0));
                                        return;
                                    }
                                    return;
                                default:
                                    int i13 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        ppaVar2.setTranslationX(f11);
                                        ppaVar2.setTranslationY(f10);
                                        vba vbaVar2 = chatActivityEnterView2.q0;
                                        vbaVar2.getClass();
                                        vbaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new nx1(chatActivityEnterView2, dialog2, (byte) 1));
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    pta ptaVar8 = new pta(ppaVar, ct3Var);
                    ptaVar8.m = dp1.j(M3, 1000.0f, 1.0f);
                    pta ptaVar9 = new pta(ppaVar, ct3Var2);
                    ptaVar9.m = dp1.j(M3, 1000.0f, 1.0f);
                    pta[] ptaVarArr = new pta[7];
                    ptaVarArr[0] = ptaVar;
                    ptaVarArr[1] = ptaVar2;
                    ptaVarArr[2] = ptaVar5;
                    ptaVarArr[3] = ptaVar6;
                    ptaVarArr[c] = ptaVar7;
                    ptaVarArr[5] = ptaVar8;
                    ptaVarArr[6] = ptaVar9;
                    lx1Var.l(ptaVarArr);
                    return;
                }
                return;
            case 4:
                int i12 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj4).F1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                rx4 rx4Var = (rx4) obj3;
                orc orcVar = (orc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.x6 == rx4Var) {
                    chatActivityEnterView2.x6 = null;
                }
                orcVar.setLanguagePillAlpha(1.0f);
                orcVar.setLanguageMenuUp(false);
                hl.C2(frameLayout2);
                return;
            case 6:
                h72 h72Var = (h72) obj4;
                Context context = (Context) obj3;
                trb trbVar = (trb) obj;
                long j = h72Var.W;
                final i01 i01Var = new i01(h72Var, (View) obj2, (byte) 28);
                kc kcVar = new kc((byte) 10);
                int i13 = xrb.j5;
                if (trbVar != null) {
                    w0 = trbVar.f(i13);
                    i = trbVar.f(xrb.h5);
                    trbVar.f(xrb.Aj);
                    trbVar.f(xrb.Ej);
                    trbVar.f(xrb.E8);
                    trbVar.f(xrb.G8);
                    trbVar.f(xrb.i6);
                    i2 = trbVar.f(xrb.Ji);
                    i3 = trbVar.f(xrb.Fi);
                    trbVar.f(xrb.Hi);
                } else {
                    w0 = xrb.w0(null, i13, false);
                    int w02 = xrb.w0(null, xrb.h5, false);
                    xrb.w0(null, xrb.Aj, false);
                    xrb.w0(null, xrb.Ej, false);
                    xrb.w0(null, xrb.E8, false);
                    xrb.w0(null, xrb.G8, false);
                    xrb.w0(null, xrb.i6, false);
                    int w03 = xrb.w0(null, xrb.Ji, false);
                    int w04 = xrb.w0(null, xrb.Fi, false);
                    xrb.w0(null, xrb.Hi, false);
                    i = w02;
                    i2 = w03;
                    i3 = w04;
                }
                Pattern pattern = jj.a;
                if (context != null) {
                    final int g = (int) ef7.s1(wec.t0).l4.P.g(TimeUnit.SECONDS);
                    final pdd pddVar = new pdd(context, trbVar);
                    Object obj5 = pddVar.b;
                    ((nx0) obj5).w0 = false;
                    final kt7 kt7Var = new kt7(context, trbVar);
                    kt7Var.setTextColor(w0);
                    kt7Var.setTextOffset(hl.M(10.0f));
                    kt7Var.setItemCount(5);
                    final ?? kt7Var2 = new kt7(context, trbVar);
                    kt7Var2.setWrapSelectorWheel(true);
                    kt7Var2.setAllItemsCount(24);
                    kt7Var2.setItemCount(5);
                    kt7Var2.setTextColor(w0);
                    kt7Var2.setTextOffset(-hl.M(10.0f));
                    final ?? kt7Var3 = new kt7(context, trbVar);
                    kt7Var3.setWrapSelectorWheel(true);
                    kt7Var3.setAllItemsCount(60);
                    kt7Var3.setItemCount(5);
                    kt7Var3.setTextColor(w0);
                    kt7Var3.setTextOffset(-hl.M(34.0f));
                    ViewGroup frameLayout3 = new FrameLayout(context);
                    ai aiVar = new ai(context, kt7Var, kt7Var2, kt7Var3, (byte) 3);
                    aiVar.setOrientation(1);
                    frameLayout3.addView(aiVar, rwe.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    aiVar.addView(frameLayout4, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(xd6.M0(2131744476, null));
                    textView.setTextColor(w0);
                    ls2.s(textView, 1, 20.0f);
                    frameLayout4.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    aiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    vsb.X(textView2, xrb.q5, trbVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    xb xbVar = new xb(context, (byte) 3);
                    xbVar.setText(xd6.M0(2131744477, null));
                    c3f.b(xbVar, 0.02f, 1.2f);
                    linearLayout.addView(kt7Var, rwe.l(0.5f, 0, 270));
                    kt7Var.setMinValue(0);
                    kt7Var.setMaxValue(365);
                    kt7Var.setWrapSelectorWheel(false);
                    kt7Var.setFormatter(new bg((byte) 1));
                    eg egVar = new eg(g, kt7Var, (li) kt7Var2, (mi) kt7Var3, textView2);
                    kt7Var.setOnValueChangedListener(egVar);
                    kt7Var2.setMinValue(0);
                    kt7Var2.setMaxValue(23);
                    int i14 = i;
                    linearLayout.addView((View) kt7Var2, rwe.l(0.2f, 0, 270));
                    kt7Var2.setFormatter(new bg((byte) 2));
                    kt7Var2.setOnValueChangedListener(egVar);
                    kt7Var3.setMinValue(0);
                    kt7Var3.setMaxValue(59);
                    kt7Var3.setValue(0);
                    kt7Var3.setFormatter(new bg((byte) 3));
                    linearLayout.addView((View) kt7Var3, rwe.l(0.3f, 0, 270));
                    kt7Var3.setOnValueChangedListener(egVar);
                    if (j > 0 && j != 2147483646) {
                        long j2 = 1000 * j;
                        viewGroup = frameLayout3;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            kt7Var3.setValue(calendar.get(12));
                            kt7Var2.setValue(calendar.get(11));
                            kt7Var.setValue(timeInMillis);
                        }
                    } else {
                        viewGroup = frameLayout3;
                    }
                    final boolean[] zArr = {true};
                    jj.g(null, null, 0L, g, 3, kt7Var, kt7Var2, kt7Var3);
                    jj.e(textView2, kt7Var, kt7Var2, kt7Var3);
                    xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(i2);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(hl.o());
                    xbVar.setBackground(prb.e(i3, 24.0f));
                    aiVar.addView(xbVar, rwe.t(-1, 48, 83, 14, 15, 14, 16));
                    xbVar.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            zArr[0] = false;
                            kt7 kt7Var4 = kt7Var;
                            li liVar = kt7Var2;
                            mi miVar = kt7Var3;
                            boolean g2 = jj.g(null, null, 0L, g, 3, kt7Var4, liVar, miVar);
                            jj.e(textView2, kt7Var4, liVar, miVar);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, kt7Var4.getValue());
                            calendar2.set(11, liVar.getValue());
                            calendar2.set(12, miVar.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            i01Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((nx0) pddVar.b).y0.run();
                        }
                    });
                    aiVar.addView(textView2, rwe.t(-1, -2, 83, 14, 0, 14, 16));
                    nx0 nx0Var = (nx0) obj5;
                    nx0Var.O = viewGroup;
                    nx0Var.show();
                    nx0Var.setOnDismissListener(new h5(kcVar, zArr, (byte) 3));
                    nx0Var.t0(i14);
                    nx0Var.K(i14);
                    return;
                }
                return;
            case 7:
                ((c82) obj4).r.b5((mk0) obj3, (TL_iv.PageBlock) obj2);
                ((jw5) obj).v();
                return;
            case 8:
                ((va2) obj4).a0((id[]) obj3, (TLRPC.Chat) obj2, (ze5) obj);
                return;
            case 9:
                zd2 zd2Var = (zd2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                zd2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    zd2Var.e0(twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                lg2 lg2Var2 = (lg2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                le leVar = (le) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    leVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg2Var2.getParentActivity());
                String M0 = xd6.M0(2131689472, "AppName");
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.a0(null, null, 2131754343, jfc.r(user));
                alertDialog$Builder.j(xd6.M0(2131747550, "OK"), new ce1(leVar, (byte) 25));
                alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
                lg2Var2.showDialog(idVar);
                return;
            case 11:
                kg2 kg2Var2 = (kg2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                lg2 lg2Var3 = kg2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    hl.d3(new vc7(kg2Var2, new ArrayList(), new ik6(), new ArrayList(), new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = xd6.D0().S0(lowerCase2, true, false);
                S0 = (lowerCase2.equals(S0) || S0.length() == 0) ? null : null;
                if (S0 != null) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                int i15 = i4 + 1;
                String[] strArr2 = new String[i15];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList4 = new ArrayList();
                String[] strArr3 = strArr2;
                ik6 ik6Var = new ik6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i16 = 0;
                    while (i16 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i16);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            B1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                B1 = a77.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                lg2Var = lg2Var3;
                                kg2Var = kg2Var2;
                                i6 = i16;
                                arrayList = arrayList2;
                                i5 = size;
                                i16 = i6 + 1;
                                strArr3 = strArr;
                                lg2Var3 = lg2Var;
                                kg2Var2 = kg2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            }
                        }
                        if (B1 > 0) {
                            lg2Var = lg2Var3;
                            TLRPC.User X1 = lg2Var.getMessagesController().X1(Long.valueOf(B1));
                            if (X1.id != lg2Var.getUserConfig().e()) {
                                String lowerCase3 = jfc.r(X1).toLowerCase();
                                String p = jfc.p(X1);
                                String str5 = X1.first_name;
                                i6 = i16;
                                str3 = X1.last_name;
                                str = str5;
                                lowerCase = lowerCase3;
                                kg2Var = kg2Var2;
                                str2 = p;
                                z3 = false;
                            }
                            kg2Var = kg2Var2;
                            i6 = i16;
                            arrayList = arrayList2;
                            i5 = size;
                            i16 = i6 + 1;
                            strArr3 = strArr;
                            lg2Var3 = lg2Var;
                            kg2Var2 = kg2Var;
                            arrayList2 = arrayList;
                            size = i5;
                        } else {
                            lg2Var = lg2Var3;
                            TLRPC.Chat M02 = lg2Var.getMessagesController().M0(Long.valueOf(-B1));
                            lowerCase = M02.title.toLowerCase();
                            z3 = false;
                            String K = gd2.K(M02, false);
                            str = M02.title;
                            kg2Var = kg2Var2;
                            str2 = K;
                            i6 = i16;
                            str3 = null;
                        }
                        arrayList = arrayList2;
                        i5 = size;
                        String S02 = xd6.D0().S0(lowerCase, true, z3);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        char c3 = 0;
                        int i17 = 0;
                        while (true) {
                            if (i17 < i15) {
                                char c4 = c3;
                                String str6 = strArr[i17];
                                if (!lowerCase.startsWith(str6) && !jl9.s(" ", str6, lowerCase) && (S02 == null || (!S02.startsWith(str6) && !jl9.s(" ", str6, S02)))) {
                                    if (str2 != null && str2.startsWith(str6)) {
                                        str4 = lowerCase;
                                        c2 = 2;
                                    } else {
                                        str4 = lowerCase;
                                        c2 = c4;
                                    }
                                } else {
                                    str4 = lowerCase;
                                    c2 = 1;
                                }
                                if (c2 != 0) {
                                    if (c2 == 1) {
                                        arrayList5.add(hl.s0(str, str3, str6));
                                    } else {
                                        arrayList5.add(hl.s0(b00.i("@", str2), null, "@" + str6));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i17++;
                                    c3 = c2;
                                    lowerCase = str4;
                                }
                            }
                        }
                        i16 = i6 + 1;
                        strArr3 = strArr;
                        lg2Var3 = lg2Var;
                        kg2Var2 = kg2Var;
                        arrayList2 = arrayList;
                        size = i5;
                    }
                }
                lg2 lg2Var4 = lg2Var3;
                String[] strArr4 = strArr3;
                kg2 kg2Var3 = kg2Var2;
                if (arrayList3 != null) {
                    for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                        TLRPC.User X12 = lg2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i18)).user_id));
                        if (X12.id != lg2Var4.getUserConfig().e()) {
                            String lowerCase4 = jfc.r(X12).toLowerCase();
                            String S03 = xd6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            char c5 = 0;
                            int i19 = 0;
                            while (true) {
                                if (i19 < i15) {
                                    String str7 = strArr4[i19];
                                    if (!lowerCase4.startsWith(str7) && !jl9.s(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !jl9.s(" ", str7, S03)))) {
                                        String p2 = jfc.p(X12);
                                        if (p2 != null && p2.startsWith(str7)) {
                                            c5 = 2;
                                        }
                                    } else {
                                        c5 = 1;
                                    }
                                    if (c5 != 0) {
                                        if (c5 == 1) {
                                            arrayList5.add(hl.s0(X12.first_name, X12.last_name, str7));
                                        } else {
                                            arrayList5.add(hl.s0("@" + jfc.p(X12), null, "@" + str7));
                                        }
                                        arrayList4.add(X12);
                                        ik6Var.k(X12.id, X12);
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                        }
                    }
                }
                hl.d3(new vc7(kg2Var3, arrayList4, ik6Var, arrayList5, arrayList6, (byte) 25));
                return;
            case 12:
                dd3 dd3Var = (dd3) obj4;
                ta0 ta0Var = (ta0) obj3;
                String str8 = ta0Var.a;
                g9c g9cVar = (g9c) obj2;
                r90 r90Var = (r90) obj;
                dd3Var.getClass();
                Logger logger = dd3.f;
                try {
                    b9c a = dd3Var.c.a(str8);
                    if (a == null) {
                        String str9 = "Transport backend '" + str8 + "' is not registered";
                        logger.warning(str9);
                        g9cVar.d(new IllegalArgumentException(str9));
                    } else {
                        dd3Var.e.f(new pu2(dd3Var, ta0Var, ((ud1) a).a(r90Var), (byte) 4));
                        g9cVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    g9cVar.d(e);
                    return;
                }
            case 13:
                fbb fbbVar = (fbb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.g0((float[]) obj4, (cn3) obj3, fbbVar, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    hl.d3(new ie3(zArr2, fbbVar, (byte) 14));
                    return;
                }
            case 14:
                DictationAsr.H((String) obj4, (boolean[]) obj3, (q6c) obj2, (cn3) obj);
                return;
            case 15:
                x14 x14Var = (x14) obj4;
                id[] idVarArr = (id[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                pdd pddVar2 = (pdd) obj;
                try {
                    idVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                idVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    n01.u(((a24) x14Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((nx0) pddVar2.b).y0.run();
                    return;
                }
                return;
            case 16:
                u24 u24Var = (u24) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = u24Var.s;
                v24 v24Var = u24Var.x;
                if (v24Var.N == u24Var.b) {
                    v24Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(u24Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i20 = 0; i20 < size3; i20++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i20);
                            if (u24Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            u24Var.f.put(arrayList7, v24Var.O);
                            if (size2 == 0) {
                                u24Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                kd4 kd4Var = (kd4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                kd4Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                kd4Var.c();
                for (int i21 = 0; i21 < arrayList8.size(); i21++) {
                    try {
                        ((a77) arrayList8.get(i21)).K(false);
                    } finally {
                        try {
                            ed4.g(th, true);
                            return;
                        } finally {
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                return;
            case 18:
                kd4 kd4Var2 = (kd4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                kd4Var2.getClass();
                try {
                    kd4Var2.c();
                    ?? obj6 = new Object();
                    for (int i22 = 0; i22 < arrayList9.size(); i22++) {
                        jd4 e2 = kd4Var2.e(((w51) arrayList9.get(i22)).a, obj6);
                        if (e2 != null) {
                            long j3 = e2.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(e2.a, arrayList10);
                                }
                                w51 w51Var = (w51) arrayList9.get(i22);
                                if (e2.c == 23) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                w51Var.d = z4;
                                arrayList10.add((w51) arrayList9.get(i22));
                            }
                        }
                    }
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            case 19:
                ((zd4) obj4).s((String) obj3, (String) obj2, (l9b) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((gk3) obj4).P4(((Integer) obj3).intValue());
                hl.e3(new vf4((ux1) obj2, (e) obj, (byte) 10), 200L);
                return;
            case 22:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                m01 m01Var = (m01) obj3;
                id idVar2 = (id) obj;
                if (eVar != null && tL_error2 != null) {
                    e31.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof cv1) && tL_error2 == null) {
                    ((cv1) eVar).Cc();
                }
                m01Var.c(false);
                idVar2.dismiss();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((u45) obj3).close();
                c.S("disable backup: fail!");
                wallettransaction.pending = false;
                wallettransaction.failed = true;
                bVar.l();
                bVar.j();
                bVar.h();
                ((c) obj4).d0();
                return;
            case 24:
                b();
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                n75 n75Var = (n75) obj4;
                d51 d51Var = (d51) obj3;
                int[] iArr3 = (int[]) obj2;
                d51 d51Var2 = (d51) obj;
                boolean a2 = n75Var.a();
                if (iArr3[0] == 2) {
                    i7 = 2131742554;
                } else {
                    i7 = 2131742811;
                }
                d51Var.setText(xd6.M0(i7, null));
                if (!a2 && !n75Var.d && ((i8 = iArr3[0]) == 1 || i8 == 2)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                d51Var.setEnabled(z5);
                d51Var2.setEnabled((a2 || n75Var.d) ? false : false);
                return;
        }
    }

    public co1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
