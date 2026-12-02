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
        iq4 iq4Var = (iq4) this.b;
        TLObject tLObject = (TLObject) this.c;
        qic qicVar = (qic) this.e;
        int i = -1;
        iq4Var.q2 = -1;
        e eVar = iq4Var.n1;
        hi4.x0((TLRPC.TL_error) this.d, eVar, b41.b0(eVar));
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
            if (iq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().j3(true, new g71(iq4Var, qicVar, i, (byte) 2));
                return;
            }
            if (iq4Var.R1 != null) {
                eVar.getMessagesController().F(iq4Var.P1, true);
            }
            iq4Var.r2 = true;
            iq4Var.dismiss();
            qicVar.a(Integer.valueOf(i));
            return;
        }
        iq4Var.c2.a(false);
    }

    private final void b() {
        h65 h65Var;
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
        qic qicVar = (qic) cVar.q.remove(wallettransaction);
        if (qicVar != null) {
            qicVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (h65Var = cVar.o) != null) {
            h65Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void c() {
        byte[] bArr = (byte[]) this.b;
        u65 u65Var = (u65) this.c;
        String str = (String) this.d;
        k85 k85Var = (k85) this.e;
        if (bArr == null) {
            u65Var.a(str);
        } else {
            k85Var.a(bArr);
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        s85 s85Var = (s85) this.b;
        m65 m65Var = (m65) this.c;
        o85 o85Var = (o85) this.d;
        u65 u65Var = (u65) this.e;
        try {
            jSONObject = WalletEngine2.signData(m65Var, o85Var.a, o85Var.h, o85Var.g, new JSONObject(o85Var.k), s85.n(o85Var.a.manifest.url), s85Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = s85.h("sign data", e);
            jSONObject = null;
        }
        ol.d3(new cd7(s85Var, o85Var, m65Var, u65Var, jSONObject, h, (byte) 15));
    }

    private final void e() {
        ((s85) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (a82) this.e);
    }

    private final void f() {
        byte[] bArr;
        s85 s85Var = (s85) this.b;
        n85 n85Var = (n85) this.c;
        wl3 wl3Var = (wl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = s85Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        u65 u65Var = new u65(n85Var, wl3Var, (byte) 2);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new s75(s85Var, (Object) u65Var, (TLObject) tonconnectsession, y, bArr2, (Object) n85Var, (byte) 1));
        } else {
            u65Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        nva nvaVar;
        float f4;
        nva nvaVar2;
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
                pj7 pj7Var = (pj7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i8 = messages_messages.messages.get(0).id;
                    t87 t87Var = (t87) bw1Var.G6[0].get(i8);
                    pj7Var.a.c(new mh7(pj7Var, i8, bw1Var.l6, (byte) 4));
                    if (t87Var != null) {
                        TLRPC.Message message = t87Var.k;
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
                pj7Var.a.c(new fi7(pj7Var, bw1Var.c(), bw1Var.l6, bw1Var.D6, (byte) 1));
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
                final mra mraVar = (mra) obj3;
                int[] iArr = (int[]) obj2;
                mda mdaVar = (mda) obj;
                int i10 = ChatActivityEnterView.Y7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), 2131755354);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(mraVar, tye.e(40, 40, 3));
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
                    if (xtb.w0(null, xtb.s8, true) == -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ol.m3(dialog, z);
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (ol.B(xtb.w0(null, xtb.a7, true)) >= 0.721f) {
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
                    mraVar.setTranslationX(M2);
                    mraVar.setTranslationY(f7);
                    float f8 = chatActivityEnterView.q0.getLayoutParams().width;
                    if (chatActivityEnterView.U7) {
                        f = chatActivityEnterView.q0.getScaleX();
                    } else {
                        f = 1.0f;
                    }
                    float M3 = (f8 * f) / ol.M(40.0f);
                    mraVar.setPivotX(0.0f);
                    mraVar.setPivotY(0.0f);
                    mraVar.setScaleX(0.75f);
                    mraVar.setScaleY(0.75f);
                    mraVar.getViewTreeObserver().addOnDrawListener(new ly1(mraVar, mdaVar));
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
                    qu3 qu3Var = nva.q;
                    if (z7) {
                        nvaVar = null;
                        f3 = 0.5f;
                    } else {
                        nva nvaVar3 = new nva(chatActivityEnterView.q0, qu3Var);
                        f3 = 0.5f;
                        nvaVar3.m = cq1.j(0.5f, 750.0f, f2);
                        nvaVar = nvaVar3;
                    }
                    boolean z8 = chatActivityEnterView.U7;
                    qu3 qu3Var2 = nva.r;
                    if (z8) {
                        f4 = f6;
                        nvaVar2 = null;
                    } else {
                        f4 = f6;
                        nva nvaVar4 = new nva(chatActivityEnterView.q0, qu3Var2);
                        nvaVar4.m = cq1.j(f3, 750.0f, f2);
                        nvaVar2 = nvaVar4;
                    }
                    nva nvaVar5 = new nva(chatActivityEnterView.q0, nva.v);
                    nvaVar5.m = cq1.j(0.0f, 750.0f, f2);
                    final float f9 = f4;
                    nvaVar5.a(new ru3() {
                        @Override
                        public final void a(nva nvaVar6, boolean z9, float f10, float f11) {
                            byte b2 = r6;
                            float f12 = f9;
                            float f13 = f5;
                            mra mraVar2 = mraVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i11 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        mraVar2.setTranslationX(f13);
                                        mraVar2.setTranslationY(f12);
                                        pda pdaVar = chatActivityEnterView2.q0;
                                        pdaVar.getClass();
                                        pdaVar.a(false, false, 0.0f);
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
                                        mraVar2.setTranslationX(f13);
                                        mraVar2.setTranslationY(f12);
                                        pda pdaVar2 = chatActivityEnterView2.q0;
                                        pdaVar2.getClass();
                                        pdaVar2.a(false, false, 0.0f);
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
                    nva nvaVar6 = new nva(mraVar, nva.o);
                    nvaVar6.b = zze.a(M2, f5 - ol.M(6.0f), M2);
                    nvaVar6.c = true;
                    nvaVar6.m = cq1.j(f5, 700.0f, 0.75f);
                    nvaVar6.h = f5 - ol.M(6.0f);
                    nva nvaVar7 = new nva(mraVar, nva.p);
                    nvaVar7.b = zze.a(f7, f7, ol.M(6.0f) + f9);
                    nvaVar7.c = true;
                    nvaVar7.m = cq1.j(f9, 700.0f, 0.75f);
                    nvaVar7.g = ol.M(6.0f) + f9;
                    nvaVar7.b(new ny1(f9, mraVar));
                    nvaVar7.a(new ru3() {
                        @Override
                        public final void a(nva nvaVar62, boolean z9, float f10, float f11) {
                            byte b2 = r6;
                            float f12 = f9;
                            float f13 = f5;
                            mra mraVar2 = mraVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i11 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        mraVar2.setTranslationX(f13);
                                        mraVar2.setTranslationY(f12);
                                        pda pdaVar = chatActivityEnterView2.q0;
                                        pdaVar.getClass();
                                        pdaVar.a(false, false, 0.0f);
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
                                        mraVar2.setTranslationX(f13);
                                        mraVar2.setTranslationY(f12);
                                        pda pdaVar2 = chatActivityEnterView2.q0;
                                        pdaVar2.getClass();
                                        pdaVar2.a(false, false, 0.0f);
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
                    nva nvaVar8 = new nva(mraVar, qu3Var);
                    nvaVar8.m = cq1.j(M3, 1000.0f, 1.0f);
                    nva nvaVar9 = new nva(mraVar, qu3Var2);
                    nvaVar9.m = cq1.j(M3, 1000.0f, 1.0f);
                    ky1Var.l(nvaVar, nvaVar2, nvaVar5, nvaVar6, nvaVar7, nvaVar8, nvaVar9);
                    return;
                }
                return;
            case 4:
                int i11 = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj4).F1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                iz4 iz4Var = (iz4) obj3;
                otc otcVar = (otc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.y6 == iz4Var) {
                    chatActivityEnterView2.y6 = null;
                }
                otcVar.setLanguagePillAlpha(1.0f);
                otcVar.setLanguageMenuUp(false);
                ol.C2(frameLayout2);
                return;
            case 6:
                o82 o82Var = (o82) obj4;
                Context context = (Context) obj3;
                stb stbVar = (stb) obj;
                long j = o82Var.k0;
                final f11 f11Var = new f11(o82Var, (View) obj2, (byte) 28);
                rc rcVar = new rc((byte) 10);
                int i12 = xtb.j5;
                if (stbVar != null) {
                    w0 = stbVar.g(i12);
                    w02 = stbVar.g(xtb.h5);
                    stbVar.g(xtb.Aj);
                    stbVar.g(xtb.Ej);
                    stbVar.g(xtb.E8);
                    stbVar.g(xtb.G8);
                    stbVar.g(xtb.i6);
                    i = stbVar.g(xtb.Ji);
                    i2 = stbVar.g(xtb.Fi);
                    stbVar.g(xtb.Hi);
                } else {
                    w0 = xtb.w0(null, i12, false);
                    w02 = xtb.w0(null, xtb.h5, false);
                    xtb.w0(null, xtb.Aj, false);
                    xtb.w0(null, xtb.Ej, false);
                    xtb.w0(null, xtb.E8, false);
                    xtb.w0(null, xtb.G8, false);
                    xtb.w0(null, xtb.i6, false);
                    int w03 = xtb.w0(null, xtb.Ji, false);
                    int w04 = xtb.w0(null, xtb.Fi, false);
                    xtb.w0(null, xtb.Hi, false);
                    i = w03;
                    i2 = w04;
                }
                Pattern pattern = qj.a;
                if (context != null) {
                    final int g = (int) zg7.s1(ygc.t0).l4.P.g(TimeUnit.SECONDS);
                    final sfd sfdVar = new sfd(context, stbVar);
                    ((ky0) sfdVar.a).u0 = false;
                    final fv7 fv7Var = new fv7(context, stbVar);
                    fv7Var.setTextColor(w0);
                    fv7Var.setTextOffset(ol.M(10.0f));
                    fv7Var.setItemCount(5);
                    final ?? fv7Var2 = new fv7(context, stbVar);
                    fv7Var2.setWrapSelectorWheel(true);
                    fv7Var2.setAllItemsCount(24);
                    fv7Var2.setItemCount(5);
                    fv7Var2.setTextColor(w0);
                    fv7Var2.setTextOffset(-ol.M(10.0f));
                    final ?? fv7Var3 = new fv7(context, stbVar);
                    fv7Var3.setWrapSelectorWheel(true);
                    fv7Var3.setAllItemsCount(60);
                    fv7Var3.setItemCount(5);
                    fv7Var3.setTextColor(w0);
                    fv7Var3.setTextOffset(-ol.M(34.0f));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    hi hiVar2 = new hi(context, fv7Var, fv7Var2, fv7Var3, (byte) 3);
                    hiVar2.setOrientation(1);
                    frameLayout3.addView(hiVar2, tye.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    hiVar2.addView(frameLayout4, tye.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(context);
                    textView2.setText(pf6.M0(2131744470, null));
                    textView2.setTextColor(w0);
                    wt2.t(textView2, 1, 20.0f);
                    frameLayout4.addView(textView2, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    hiVar2.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 12.0f);
                    vub.X(textView3, xtb.q5, stbVar);
                    textView3.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    xb xbVar = new xb(context, (byte) 3);
                    xbVar.setText(pf6.M0(2131744471, null));
                    e5f.b(xbVar, 0.02f, 1.2f);
                    linearLayout.addView(fv7Var, tye.l(0.5f, 0, 270));
                    fv7Var.setMinValue(0);
                    fv7Var.setMaxValue(365);
                    fv7Var.setWrapSelectorWheel(false);
                    fv7Var.setFormatter(new ig((byte) 1));
                    lg lgVar = new lg(g, fv7Var, (si) fv7Var2, (ti) fv7Var3, textView3);
                    fv7Var.setOnValueChangedListener(lgVar);
                    fv7Var2.setMinValue(0);
                    fv7Var2.setMaxValue(23);
                    int i13 = w02;
                    linearLayout.addView((View) fv7Var2, tye.l(0.2f, 0, 270));
                    fv7Var2.setFormatter(new ig((byte) 2));
                    fv7Var2.setOnValueChangedListener(lgVar);
                    fv7Var3.setMinValue(0);
                    fv7Var3.setMaxValue(59);
                    fv7Var3.setValue(0);
                    fv7Var3.setFormatter(new ig((byte) 3));
                    linearLayout.addView((View) fv7Var3, tye.l(0.3f, 0, 270));
                    fv7Var3.setOnValueChangedListener(lgVar);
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
                            fv7Var3.setValue(calendar.get(12));
                            fv7Var2.setValue(calendar.get(11));
                            fv7Var.setValue(timeInMillis);
                        }
                    } else {
                        hiVar = hiVar2;
                        textView = textView3;
                    }
                    final boolean[] zArr = {true};
                    qj.g(null, null, 0L, g, 3, fv7Var, fv7Var2, fv7Var3);
                    final TextView textView4 = textView;
                    qj.e(textView4, fv7Var, fv7Var2, fv7Var3);
                    xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(i);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(ol.o());
                    xbVar.setBackground(otb.e(i2, 24.0f));
                    hiVar.addView(xbVar, tye.t(-1, 48, 83, 14, 15, 14, 16));
                    xbVar.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            zArr[0] = false;
                            fv7 fv7Var4 = fv7Var;
                            si siVar = fv7Var2;
                            ti tiVar = fv7Var3;
                            boolean g2 = qj.g(null, null, 0L, g, 3, fv7Var4, siVar, tiVar);
                            qj.e(textView4, fv7Var4, siVar, tiVar);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, fv7Var4.getValue());
                            calendar2.set(11, siVar.getValue());
                            calendar2.set(12, tiVar.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            f11Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((ky0) sfdVar.a).w0.run();
                        }
                    });
                    hiVar.addView(textView4, tye.t(-1, -2, 83, 14, 0, 14, 16));
                    ky0 ky0Var = (ky0) sfdVar.a;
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
                ((cy5) obj).v();
                return;
            case 8:
                ((cc2) obj4).b0((pd[]) obj3, (TLRPC.Chat) obj2, (sg5) obj);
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
                String M0 = pf6.M0(2131689472, "AppName");
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.a0(null, null, 2131754343, mhc.r(user));
                alertDialog$Builder.j(pf6.M0(2131747545, "OK"), new re1(seVar, (byte) 26));
                alertDialog$Builder.g(pf6.M0(2131752562, "Cancel"), null);
                rh2Var2.showDialog(pdVar);
                return;
            case 11:
                qh2 qh2Var2 = (qh2) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                rh2 rh2Var3 = qh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    ol.d3(new pe7(qh2Var2, new ArrayList(), new am6(), new ArrayList(), new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = pf6.D0().S0(lowerCase2, true, false);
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
                am6 am6Var = new am6();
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
                                B1 = t87.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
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
                                lowerCase = mhc.r(X1).toLowerCase();
                                String p = mhc.p(X1);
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
                        String S02 = pf6.D0().S0(lowerCase, true, z3);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        char c2 = 0;
                        int i16 = 0;
                        while (true) {
                            if (i16 < i14) {
                                char c3 = c2;
                                String str5 = strArr[i16];
                                if (!lowerCase.startsWith(str5) && !dn9.t(" ", str5, lowerCase) && (S02 == null || (!S02.startsWith(str5) && !dn9.t(" ", str5, S02)))) {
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
                            String lowerCase3 = mhc.r(X12).toLowerCase();
                            String S03 = pf6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c4 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 < i14) {
                                    String str6 = strArr4[i18];
                                    if (!lowerCase3.startsWith(str6) && !dn9.t(" ", str6, lowerCase3) && (S03 == null || (!S03.startsWith(str6) && !dn9.t(" ", str6, S03)))) {
                                        String p2 = mhc.p(X12);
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
                                            arrayList6.add(ol.s0("@" + mhc.p(X12), null, "@" + str6));
                                        }
                                        arrayList5.add(X12);
                                        am6Var.k(X12.id, X12);
                                    } else {
                                        i18++;
                                    }
                                }
                            }
                        }
                    }
                }
                ol.d3(new pe7(qh2Var3, arrayList5, am6Var, arrayList6, arrayList7, (byte) 25));
                return;
            case 12:
                qe3 qe3Var = (qe3) obj4;
                qb0 qb0Var = (qb0) obj3;
                String str7 = qb0Var.a;
                hbc hbcVar = (hbc) obj2;
                oa0 oa0Var = (oa0) obj;
                qe3Var.getClass();
                Logger logger = qe3.f;
                try {
                    cbc a = qe3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        hbcVar.d(new IllegalArgumentException(str8));
                    } else {
                        qe3Var.e.f(new bw2(qe3Var, qb0Var, ((te1) a).a(oa0Var), (byte) 4));
                        hbcVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    hbcVar.d(e);
                    return;
                }
            case 13:
                edb edbVar = (edb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.m0((float[]) obj4, (no3) obj3, edbVar, zArr2);
                    return;
                } catch (Throwable th) {
                    ve4.e("Dictation: tinyasr: transcription failed", th);
                    ol.d3(new ui3(zArr2, edbVar, (byte) 13));
                    return;
                }
            case 14:
                DictationAsr.K((String) obj4, (boolean[]) obj3, (q8c) obj2, (no3) obj);
                return;
            case 15:
                o34 o34Var = (o34) obj4;
                pd[] pdVarArr = (pd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                sfd sfdVar2 = (sfd) obj;
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                pdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    k11.u(((r34) o34Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((ky0) sfdVar2.a).w0.run();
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
                bf4 bf4Var = (bf4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                bf4Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                bf4Var.c();
                for (int i20 = 0; i20 < arrayList9.size(); i20++) {
                    try {
                        ((t87) arrayList9.get(i20)).K(false);
                    } finally {
                        try {
                            ve4.g(th, true);
                            return;
                        } finally {
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                return;
            case 18:
                bf4 bf4Var2 = (bf4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                bf4Var2.getClass();
                try {
                    bf4Var2.c();
                    ?? obj5 = new Object();
                    for (int i21 = 0; i21 < arrayList10.size(); i21++) {
                        af4 e2 = bf4Var2.e(((t61) arrayList10.get(i21)).a, obj5);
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
                ((qf4) obj4).s((String) obj3, (String) obj2, (jbb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((rl3) obj4).Q4(((Integer) obj3).intValue());
                ol.e3(new ji4((ty1) obj2, (e) obj, (byte) 9), 200L);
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
                ((m65) obj3).close();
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
                f95 f95Var = (f95) obj4;
                a61 a61Var = (a61) obj3;
                int[] iArr3 = (int[]) obj2;
                a61 a61Var2 = (a61) obj;
                boolean a2 = f95Var.a();
                if (iArr3[0] == 2) {
                    i6 = 2131742548;
                } else {
                    i6 = 2131742805;
                }
                a61Var.setText(pf6.M0(i6, null));
                if (!a2 && !f95Var.d && ((i7 = iArr3[0]) == 1 || i7 == 2)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                a61Var.setEnabled(z5);
                a61Var2.setEnabled((a2 || f95Var.d) ? false : false);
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
