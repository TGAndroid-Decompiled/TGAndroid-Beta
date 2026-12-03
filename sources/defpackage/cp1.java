package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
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
public final class cp1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        hq4 hq4Var = (hq4) this.b;
        TLObject tLObject = (TLObject) this.c;
        pic picVar = (pic) this.e;
        int i = -1;
        hq4Var.q2 = -1;
        e eVar = hq4Var.n1;
        gi4.x0((TLRPC.TL_error) this.d, eVar, b41.b0(eVar));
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
            if (hq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().j3(true, new g71(hq4Var, picVar, i, (byte) 2));
                return;
            }
            if (hq4Var.R1 != null) {
                eVar.getMessagesController().F(hq4Var.P1, true);
            }
            hq4Var.r2 = true;
            hq4Var.dismiss();
            picVar.a(Integer.valueOf(i));
            return;
        }
        hq4Var.c2.a(false);
    }

    private final void b() {
        g65 g65Var;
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
        pic picVar = (pic) cVar.q.remove(wallettransaction);
        if (picVar != null) {
            picVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (g65Var = cVar.o) != null) {
            g65Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void c() {
        byte[] bArr = (byte[]) this.b;
        t65 t65Var = (t65) this.c;
        String str = (String) this.d;
        j85 j85Var = (j85) this.e;
        if (bArr == null) {
            t65Var.a(str);
        } else {
            j85Var.a(bArr);
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        r85 r85Var = (r85) this.b;
        l65 l65Var = (l65) this.c;
        n85 n85Var = (n85) this.d;
        t65 t65Var = (t65) this.e;
        try {
            jSONObject = WalletEngine2.signData(l65Var, n85Var.a, n85Var.h, n85Var.g, new JSONObject(n85Var.k), r85.n(n85Var.a.manifest.url), r85Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = r85.h("sign data", e);
            jSONObject = null;
        }
        ol.d3(new bd7(r85Var, n85Var, l65Var, t65Var, jSONObject, h, (byte) 15));
    }

    private final void e() {
        ((r85) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (a82) this.e);
    }

    private final void f() {
        byte[] bArr;
        r85 r85Var = (r85) this.b;
        m85 m85Var = (m85) this.c;
        wl3 wl3Var = (wl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = r85Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        t65 t65Var = new t65(m85Var, wl3Var, (byte) 2);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new r75(r85Var, (Object) t65Var, (TLObject) tonconnectsession, y, bArr2, (Object) m85Var, (byte) 1));
        } else {
            t65Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        mva mvaVar;
        float f4;
        mva mvaVar2;
        boolean z2;
        int w0;
        int w02;
        int i;
        int i2;
        hi hiVar;
        TextView textView;
        int i3;
        String[] strArr;
        qh2 qh2Var;
        rh2 rh2Var;
        ArrayList arrayList;
        int i4;
        long B1;
        int i5;
        ArrayList arrayList2;
        String lowerCase;
        boolean z3;
        String K;
        String str;
        String str2;
        String str3;
        char c;
        CountDownLatch countDownLatch;
        boolean z4;
        int i6;
        boolean z5;
        int i7;
        byte b = this.a;
        boolean z6 = true;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj4;
                oj7 oj7Var = (oj7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i8 = messages_messages.messages.get(0).id;
                    s87 s87Var = (s87) bw1Var.G6[0].get(i8);
                    oj7Var.a.c(new lh7(oj7Var, i8, bw1Var.l6, (byte) 4));
                    if (s87Var != null) {
                        TLRPC.Message message = s87Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    bw1Var.k(i8, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    bw1Var.D6 = messages_messages.count;
                } else {
                    bw1Var.D6 = 0;
                }
                oj7Var.a.c(new ei7(oj7Var, bw1Var.c(), bw1Var.l6, bw1Var.D6, (byte) 1));
                int i9 = bw1Var.D6;
                if (i9 == 0) {
                    bw1Var.E6 = true;
                    bw1Var.mc(false);
                    return;
                }
                bw1Var.y1.c(2, i9, true);
                bw1Var.W9();
                return;
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0((d63) imageView.getDrawable(), (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(j63.f);
                ofFloat.start();
                return;
            case 2:
                ((bw1) obj4).y9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final lra lraVar = (lra) obj3;
                int[] iArr = (int[]) obj2;
                lda ldaVar = (lda) obj;
                int i10 = ChatActivityEnterView.Y7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), 2131755354);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(lraVar, sye.e(40, 40, 3));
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
                    if (wtb.w0(null, wtb.s8, true) == -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ol.m3(dialog, z);
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (ol.B(wtb.w0(null, wtb.a7, true)) >= 0.721f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ol.j3(dialog, z2);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f5 = iArr2[0];
                    float f6 = iArr2[1];
                    float M = ol.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + ol.M(4.0f) + 0.0f;
                    float f7 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    lraVar.setTranslationX(M2);
                    lraVar.setTranslationY(f7);
                    float f8 = chatActivityEnterView.q0.getLayoutParams().width;
                    if (chatActivityEnterView.U7) {
                        f = chatActivityEnterView.q0.getScaleX();
                    } else {
                        f = 1.0f;
                    }
                    float M3 = (f8 * f) / ol.M(40.0f);
                    lraVar.setPivotX(0.0f);
                    lraVar.setPivotY(0.0f);
                    lraVar.setScaleX(0.75f);
                    lraVar.setScaleY(0.75f);
                    lraVar.getViewTreeObserver().addOnDrawListener(new ly1(lraVar, ldaVar));
                    dialog.show();
                    if (!chatActivityEnterView.U7) {
                        f2 = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    } else {
                        f2 = 1.0f;
                    }
                    chatActivityEnterView.q0.setAlpha(f2);
                    ky1 ky1Var = chatActivityEnterView.r0;
                    boolean z7 = chatActivityEnterView.U7;
                    qu3 qu3Var = mva.q;
                    if (z7) {
                        mvaVar = null;
                        f3 = 0.5f;
                    } else {
                        mva mvaVar3 = new mva(chatActivityEnterView.q0, qu3Var);
                        f3 = 0.5f;
                        mvaVar3.m = cq1.j(0.5f, 750.0f, f2);
                        mvaVar = mvaVar3;
                    }
                    boolean z8 = chatActivityEnterView.U7;
                    qu3 qu3Var2 = mva.r;
                    if (z8) {
                        f4 = f6;
                        mvaVar2 = null;
                    } else {
                        f4 = f6;
                        mva mvaVar4 = new mva(chatActivityEnterView.q0, qu3Var2);
                        mvaVar4.m = cq1.j(f3, 750.0f, f2);
                        mvaVar2 = mvaVar4;
                    }
                    mva mvaVar5 = new mva(chatActivityEnterView.q0, mva.v);
                    mvaVar5.m = cq1.j(0.0f, 750.0f, f2);
                    final float f9 = f4;
                    mvaVar5.a(new ru3() {
                        @Override
                        public final void a(mva mvaVar6, boolean z9, float f10, float f11) {
                            byte b2 = r6;
                            float f12 = f9;
                            float f13 = f5;
                            lra lraVar2 = lraVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i11 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        lraVar2.setTranslationX(f13);
                                        lraVar2.setTranslationY(f12);
                                        oda odaVar = chatActivityEnterView2.q0;
                                        odaVar.getClass();
                                        odaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 0));
                                        return;
                                    }
                                    return;
                                default:
                                    int i12 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        lraVar2.setTranslationX(f13);
                                        lraVar2.setTranslationY(f12);
                                        oda odaVar2 = chatActivityEnterView2.q0;
                                        odaVar2.getClass();
                                        odaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 1));
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    mva mvaVar6 = new mva(lraVar, mva.o);
                    mvaVar6.b = yze.a(M2, f5 - ol.M(6.0f), M2);
                    mvaVar6.c = true;
                    mvaVar6.m = cq1.j(f5, 700.0f, 0.75f);
                    mvaVar6.h = f5 - ol.M(6.0f);
                    mva mvaVar7 = new mva(lraVar, mva.p);
                    mvaVar7.b = yze.a(f7, f7, ol.M(6.0f) + f9);
                    mvaVar7.c = true;
                    mvaVar7.m = cq1.j(f9, 700.0f, 0.75f);
                    mvaVar7.g = ol.M(6.0f) + f9;
                    mvaVar7.b(new ny1(f9, lraVar));
                    mvaVar7.a(new ru3() {
                        @Override
                        public final void a(mva mvaVar62, boolean z9, float f10, float f11) {
                            byte b2 = r6;
                            float f12 = f9;
                            float f13 = f5;
                            lra lraVar2 = lraVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i11 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        lraVar2.setTranslationX(f13);
                                        lraVar2.setTranslationY(f12);
                                        oda odaVar = chatActivityEnterView2.q0;
                                        odaVar.getClass();
                                        odaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 0));
                                        return;
                                    }
                                    return;
                                default:
                                    int i12 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        lraVar2.setTranslationX(f13);
                                        lraVar2.setTranslationY(f12);
                                        oda odaVar2 = chatActivityEnterView2.q0;
                                        odaVar2.getClass();
                                        odaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 1));
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    mva mvaVar8 = new mva(lraVar, qu3Var);
                    mvaVar8.m = cq1.j(M3, 1000.0f, 1.0f);
                    mva mvaVar9 = new mva(lraVar, qu3Var2);
                    mvaVar9.m = cq1.j(M3, 1000.0f, 1.0f);
                    ky1Var.l(mvaVar, mvaVar2, mvaVar5, mvaVar6, mvaVar7, mvaVar8, mvaVar9);
                    return;
                }
                return;
            case 4:
                int i11 = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj4).F1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                hz4 hz4Var = (hz4) obj3;
                ntc ntcVar = (ntc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.y6 == hz4Var) {
                    chatActivityEnterView2.y6 = null;
                }
                ntcVar.setLanguagePillAlpha(1.0f);
                ntcVar.setLanguageMenuUp(false);
                ol.C2(frameLayout2);
                return;
            case 6:
                o82 o82Var = (o82) obj4;
                Context context = (Context) obj3;
                rtb rtbVar = (rtb) obj;
                long j = o82Var.k0;
                final f11 f11Var = new f11(o82Var, (View) obj2, (byte) 28);
                rc rcVar = new rc((byte) 10);
                int i12 = wtb.j5;
                if (rtbVar != null) {
                    w0 = rtbVar.g(i12);
                    w02 = rtbVar.g(wtb.h5);
                    rtbVar.g(wtb.Aj);
                    rtbVar.g(wtb.Ej);
                    rtbVar.g(wtb.E8);
                    rtbVar.g(wtb.G8);
                    rtbVar.g(wtb.i6);
                    i = rtbVar.g(wtb.Ji);
                    i2 = rtbVar.g(wtb.Fi);
                    rtbVar.g(wtb.Hi);
                } else {
                    w0 = wtb.w0(null, i12, false);
                    w02 = wtb.w0(null, wtb.h5, false);
                    wtb.w0(null, wtb.Aj, false);
                    wtb.w0(null, wtb.Ej, false);
                    wtb.w0(null, wtb.E8, false);
                    wtb.w0(null, wtb.G8, false);
                    wtb.w0(null, wtb.i6, false);
                    int w03 = wtb.w0(null, wtb.Ji, false);
                    int w04 = wtb.w0(null, wtb.Fi, false);
                    wtb.w0(null, wtb.Hi, false);
                    i = w03;
                    i2 = w04;
                }
                Pattern pattern = qj.a;
                if (context != null) {
                    final int g = (int) yg7.s1(xgc.t0).l4.Q.g(TimeUnit.SECONDS);
                    final rfd rfdVar = new rfd(context, rtbVar);
                    ((ky0) rfdVar.a).u0 = false;
                    final ev7 ev7Var = new ev7(context, rtbVar);
                    ev7Var.setTextColor(w0);
                    ev7Var.setTextOffset(ol.M(10.0f));
                    ev7Var.setItemCount(5);
                    final ?? ev7Var2 = new ev7(context, rtbVar);
                    ev7Var2.setWrapSelectorWheel(true);
                    ev7Var2.setAllItemsCount(24);
                    ev7Var2.setItemCount(5);
                    ev7Var2.setTextColor(w0);
                    ev7Var2.setTextOffset(-ol.M(10.0f));
                    final ?? ev7Var3 = new ev7(context, rtbVar);
                    ev7Var3.setWrapSelectorWheel(true);
                    ev7Var3.setAllItemsCount(60);
                    ev7Var3.setItemCount(5);
                    ev7Var3.setTextColor(w0);
                    ev7Var3.setTextOffset(-ol.M(34.0f));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    hi hiVar2 = new hi(context, ev7Var, ev7Var2, ev7Var3, (byte) 3);
                    hiVar2.setOrientation(1);
                    frameLayout3.addView(hiVar2, sye.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    hiVar2.addView(frameLayout4, sye.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(context);
                    textView2.setText(of6.M0(2131744470, null));
                    textView2.setTextColor(w0);
                    wt2.t(textView2, 1, 20.0f);
                    frameLayout4.addView(textView2, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    hiVar2.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 12.0f);
                    uub.X(textView3, wtb.q5, rtbVar);
                    textView3.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    xb xbVar = new xb(context, (byte) 3);
                    xbVar.setText(of6.M0(2131744471, null));
                    d5f.b(xbVar, 0.02f, 1.2f);
                    linearLayout.addView(ev7Var, sye.l(0.5f, 0, 270));
                    ev7Var.setMinValue(0);
                    ev7Var.setMaxValue(365);
                    ev7Var.setWrapSelectorWheel(false);
                    ev7Var.setFormatter(new ig((byte) 1));
                    lg lgVar = new lg(g, ev7Var, (si) ev7Var2, (ti) ev7Var3, textView3);
                    ev7Var.setOnValueChangedListener(lgVar);
                    ev7Var2.setMinValue(0);
                    ev7Var2.setMaxValue(23);
                    int i13 = w02;
                    linearLayout.addView((View) ev7Var2, sye.l(0.2f, 0, 270));
                    ev7Var2.setFormatter(new ig((byte) 2));
                    ev7Var2.setOnValueChangedListener(lgVar);
                    ev7Var3.setMinValue(0);
                    ev7Var3.setMaxValue(59);
                    ev7Var3.setValue(0);
                    ev7Var3.setFormatter(new ig((byte) 3));
                    linearLayout.addView((View) ev7Var3, sye.l(0.3f, 0, 270));
                    ev7Var3.setOnValueChangedListener(lgVar);
                    if (j > 0 && j != 2147483646) {
                        long j2 = 1000 * j;
                        hiVar = hiVar2;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        textView = textView3;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            ev7Var3.setValue(calendar.get(12));
                            ev7Var2.setValue(calendar.get(11));
                            ev7Var.setValue(timeInMillis);
                        }
                    } else {
                        hiVar = hiVar2;
                        textView = textView3;
                    }
                    final boolean[] zArr = {true};
                    qj.g(null, null, 0L, g, 3, ev7Var, ev7Var2, ev7Var3);
                    final TextView textView4 = textView;
                    qj.e(textView4, ev7Var, ev7Var2, ev7Var3);
                    xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(i);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(ol.o());
                    xbVar.setBackground(ntb.e(i2, 24.0f));
                    hiVar.addView(xbVar, sye.t(-1, 48, 83, 14, 15, 14, 16));
                    xbVar.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            zArr[0] = false;
                            ev7 ev7Var4 = ev7Var;
                            si siVar = ev7Var2;
                            ti tiVar = ev7Var3;
                            boolean g2 = qj.g(null, null, 0L, g, 3, ev7Var4, siVar, tiVar);
                            qj.e(textView4, ev7Var4, siVar, tiVar);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, ev7Var4.getValue());
                            calendar2.set(11, siVar.getValue());
                            calendar2.set(12, tiVar.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            f11Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((ky0) rfdVar.a).w0.run();
                        }
                    });
                    hiVar.addView(textView4, sye.t(-1, -2, 83, 14, 0, 14, 16));
                    ky0 ky0Var = (ky0) rfdVar.a;
                    ky0Var.N = frameLayout3;
                    ky0Var.show();
                    ky0Var.setOnDismissListener(new h5(rcVar, zArr, (byte) 3));
                    ky0Var.o0(i13);
                    ky0Var.H(i13);
                    return;
                }
                return;
            case 7:
                ((j92) obj4).K.f5((jl0) obj3, (TL_iv.PageBlock) obj2);
                ((by5) obj).v();
                return;
            case 8:
                ((cc2) obj4).b0((pd[]) obj3, (TLRPC.Chat) obj2, (rg5) obj);
                return;
            case 9:
                gf2 gf2Var = (gf2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                gf2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    gf2Var.f0(twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                rh2 rh2Var2 = (rh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                se seVar = (se) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    seVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh2Var2.getParentActivity());
                String M0 = of6.M0(2131689472, "AppName");
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.a0(null, null, 2131754343, lhc.r(user));
                alertDialog$Builder.j(of6.M0(2131747545, "OK"), new re1(seVar, (byte) 26));
                alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
                rh2Var2.showDialog(pdVar);
                return;
            case 11:
                qh2 qh2Var2 = (qh2) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                rh2 rh2Var3 = qh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    ol.d3(new oe7(qh2Var2, new ArrayList(), new zl6(), new ArrayList(), new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = of6.D0().S0(lowerCase2, true, false);
                S0 = (lowerCase2.equals(S0) || S0.length() == 0) ? null : null;
                if (S0 != null) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                int i14 = i3 + 1;
                String[] strArr2 = new String[i14];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList5 = new ArrayList();
                String[] strArr3 = strArr2;
                zl6 zl6Var = new zl6();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size) {
                        TLObject tLObject3 = (TLObject) arrayList3.get(i15);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            qh2Var = qh2Var2;
                            B1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            qh2Var = qh2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                B1 = s87.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                rh2Var = rh2Var3;
                                arrayList = arrayList3;
                                i4 = size;
                                i5 = i15;
                                i15 = i5 + 1;
                                qh2Var2 = qh2Var;
                                strArr3 = strArr;
                                size = i4;
                                rh2Var3 = rh2Var;
                                arrayList3 = arrayList;
                            }
                        }
                        if (B1 > 0) {
                            TLRPC.User X1 = rh2Var3.getMessagesController().X1(Long.valueOf(B1));
                            arrayList2 = arrayList3;
                            i4 = size;
                            if (X1.id == rh2Var3.getUserConfig().e()) {
                                rh2Var = rh2Var3;
                                arrayList = arrayList2;
                                i5 = i15;
                                i15 = i5 + 1;
                                qh2Var2 = qh2Var;
                                strArr3 = strArr;
                                size = i4;
                                rh2Var3 = rh2Var;
                                arrayList3 = arrayList;
                            } else {
                                lowerCase = lhc.r(X1).toLowerCase();
                                String p = lhc.p(X1);
                                String str4 = X1.first_name;
                                rh2Var = rh2Var3;
                                str2 = X1.last_name;
                                str = str4;
                                K = p;
                                z3 = false;
                            }
                        } else {
                            arrayList2 = arrayList3;
                            i4 = size;
                            TLRPC.Chat M02 = rh2Var3.getMessagesController().M0(Long.valueOf(-B1));
                            lowerCase = M02.title.toLowerCase();
                            z3 = false;
                            K = ne2.K(M02, false);
                            str = M02.title;
                            rh2Var = rh2Var3;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i5 = i15;
                        String S02 = of6.D0().S0(lowerCase, true, z3);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        char c2 = 0;
                        int i16 = 0;
                        while (true) {
                            if (i16 < i14) {
                                char c3 = c2;
                                String str5 = strArr[i16];
                                if (!lowerCase.startsWith(str5) && !cn9.t(" ", str5, lowerCase) && (S02 == null || (!S02.startsWith(str5) && !cn9.t(" ", str5, S02)))) {
                                    if (K != null && K.startsWith(str5)) {
                                        str3 = lowerCase;
                                        c = 2;
                                    } else {
                                        str3 = lowerCase;
                                        c = c3;
                                    }
                                } else {
                                    str3 = lowerCase;
                                    c = 1;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList6.add(ol.s0(str, str2, str5));
                                    } else {
                                        arrayList6.add(ol.s0(z00.i("@", K), null, "@" + str5));
                                    }
                                    arrayList7.add(tLObject3);
                                } else {
                                    i16++;
                                    c2 = c;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i15 = i5 + 1;
                        qh2Var2 = qh2Var;
                        strArr3 = strArr;
                        size = i4;
                        rh2Var3 = rh2Var;
                        arrayList3 = arrayList;
                    }
                }
                rh2 rh2Var4 = rh2Var3;
                String[] strArr4 = strArr3;
                qh2 qh2Var3 = qh2Var2;
                if (arrayList4 != null) {
                    for (int i17 = 0; i17 < arrayList4.size(); i17++) {
                        TLRPC.User X12 = rh2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i17)).user_id));
                        if (X12.id != rh2Var4.getUserConfig().e()) {
                            String lowerCase3 = lhc.r(X12).toLowerCase();
                            String S03 = of6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c4 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 < i14) {
                                    String str6 = strArr4[i18];
                                    if (!lowerCase3.startsWith(str6) && !cn9.t(" ", str6, lowerCase3) && (S03 == null || (!S03.startsWith(str6) && !cn9.t(" ", str6, S03)))) {
                                        String p2 = lhc.p(X12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c4 = 2;
                                        }
                                    } else {
                                        c4 = 1;
                                    }
                                    if (c4 != 0) {
                                        if (c4 == 1) {
                                            arrayList6.add(ol.s0(X12.first_name, X12.last_name, str6));
                                        } else {
                                            arrayList6.add(ol.s0("@" + lhc.p(X12), null, "@" + str6));
                                        }
                                        arrayList5.add(X12);
                                        zl6Var.k(X12.id, X12);
                                    } else {
                                        i18++;
                                    }
                                }
                            }
                        }
                    }
                }
                ol.d3(new oe7(qh2Var3, arrayList5, zl6Var, arrayList6, arrayList7, (byte) 25));
                return;
            case 12:
                qe3 qe3Var = (qe3) obj4;
                qb0 qb0Var = (qb0) obj3;
                String str7 = qb0Var.a;
                gbc gbcVar = (gbc) obj2;
                oa0 oa0Var = (oa0) obj;
                qe3Var.getClass();
                Logger logger = qe3.f;
                try {
                    bbc a = qe3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        gbcVar.d(new IllegalArgumentException(str8));
                    } else {
                        qe3Var.e.f(new bw2(qe3Var, qb0Var, ((te1) a).a(oa0Var), (byte) 4));
                        gbcVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    gbcVar.d(e);
                    return;
                }
            case 13:
                ddb ddbVar = (ddb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.m0((float[]) obj4, (no3) obj3, ddbVar, zArr2);
                    return;
                } catch (Throwable th) {
                    ue4.e("Dictation: tinyasr: transcription failed", th);
                    ol.d3(new ui3(zArr2, ddbVar, (byte) 13));
                    return;
                }
            case 14:
                DictationAsr.K((String) obj4, (boolean[]) obj3, (p8c) obj2, (no3) obj);
                return;
            case 15:
                o34 o34Var = (o34) obj4;
                pd[] pdVarArr = (pd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                rfd rfdVar2 = (rfd) obj;
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                pdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    k11.u(((r34) o34Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((ky0) rfdVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                l44 l44Var = (l44) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList8 = l44Var.s;
                m44 m44Var = l44Var.x;
                if (m44Var.N == l44Var.b) {
                    m44Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(l44Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList8.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i19);
                            if (l44Var.w.indexOfKey(document.id) < 0) {
                                arrayList8.add(document);
                            }
                        }
                        if (size2 != arrayList8.size()) {
                            l44Var.f.put(arrayList8, m44Var.O);
                            if (size2 == 0) {
                                l44Var.h.add(arrayList8);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                af4 af4Var = (af4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                af4Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                af4Var.c();
                for (int i20 = 0; i20 < arrayList9.size(); i20++) {
                    try {
                        ((s87) arrayList9.get(i20)).K(false);
                    } finally {
                        try {
                            ue4.g(th, true);
                            return;
                        } finally {
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                return;
            case 18:
                af4 af4Var2 = (af4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                af4Var2.getClass();
                try {
                    af4Var2.c();
                    ?? obj5 = new Object();
                    for (int i21 = 0; i21 < arrayList10.size(); i21++) {
                        ze4 e2 = af4Var2.e(((t61) arrayList10.get(i21)).a, obj5);
                        if (e2 != null) {
                            long j3 = e2.a;
                            if (j3 != 0) {
                                ArrayList arrayList11 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    longSparseArray.put(e2.a, arrayList11);
                                }
                                t61 t61Var = (t61) arrayList10.get(i21);
                                if (e2.c == 23) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                t61Var.d = z4;
                                arrayList11.add((t61) arrayList10.get(i21));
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
                ((pf4) obj4).s((String) obj3, (String) obj2, (ibb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((rl3) obj4).Q4(((Integer) obj3).intValue());
                ol.e3(new ii4((ty1) obj2, (e) obj, (byte) 9), 200L);
                return;
            case 22:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                j11 j11Var = (j11) obj3;
                pd pdVar2 = (pd) obj;
                if (eVar != null && tL_error2 != null) {
                    b41.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof bw1) && tL_error2 == null) {
                    ((bw1) eVar).Dc();
                }
                j11Var.c(false);
                pdVar2.dismiss();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((l65) obj3).close();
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
                e95 e95Var = (e95) obj4;
                a61 a61Var = (a61) obj3;
                int[] iArr3 = (int[]) obj2;
                a61 a61Var2 = (a61) obj;
                boolean a2 = e95Var.a();
                if (iArr3[0] == 2) {
                    i6 = 2131742548;
                } else {
                    i6 = 2131742805;
                }
                a61Var.setText(of6.M0(i6, null));
                if (!a2 && !e95Var.d && ((i7 = iArr3[0]) == 1 || i7 == 2)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                a61Var.setEnabled(z5);
                a61Var2.setEnabled((a2 || e95Var.d) ? false : false);
                return;
        }
    }

    public cp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
