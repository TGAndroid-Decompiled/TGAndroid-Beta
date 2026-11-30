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
        no4 no4Var = (no4) this.b;
        TLObject tLObject = (TLObject) this.c;
        gfc gfcVar = (gfc) this.e;
        int i = -1;
        no4Var.u2 = -1;
        e eVar = no4Var.r1;
        kg4.w0((TLRPC.TL_error) this.d, eVar, e31.b0(eVar));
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
            if (no4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new j61(no4Var, gfcVar, i, (byte) 2));
                return;
            }
            if (no4Var.V1 != null) {
                eVar.getMessagesController().F(no4Var.T1, true);
            }
            no4Var.v2 = true;
            no4Var.dismiss();
            gfcVar.a(Integer.valueOf(i));
            return;
        }
        no4Var.g2.a(false);
    }

    private final void b() {
        u35 u35Var;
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
        gfc gfcVar = (gfc) cVar.q.remove(wallettransaction);
        if (gfcVar != null) {
            gfcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (u35Var = cVar.o) != null) {
            u35Var.h(wallettransaction);
        }
        bVar.k();
        bVar.i();
        bVar.g();
        cVar.a0();
    }

    private final void c() {
        byte[] bArr = (byte[]) this.b;
        s45 s45Var = (s45) this.c;
        String str = (String) this.d;
        p55 p55Var = (p55) this.e;
        if (bArr == null) {
            s45Var.a(str);
        } else {
            p55Var.a(bArr);
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        x55 x55Var = (x55) this.b;
        z35 z35Var = (z35) this.c;
        t55 t55Var = (t55) this.d;
        s45 s45Var = (s45) this.e;
        try {
            jSONObject = WalletEngine2.signData(z35Var, t55Var.a, t55Var.h, t55Var.g, new JSONObject(t55Var.k), x55.n(t55Var.a.manifest.url), x55Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = x55.h("sign data", e);
            jSONObject = null;
        }
        gl.d3(new ga7(x55Var, t55Var, z35Var, s45Var, jSONObject, h, (byte) 13));
    }

    private final void e() {
        ((x55) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (s62) this.e);
    }

    private final void f() {
        byte[] bArr;
        x55 x55Var = (x55) this.b;
        s55 s55Var = (s55) this.c;
        ik3 ik3Var = (ik3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = x55Var.b;
        String x = cVar.x();
        byte[] D = cVar.D();
        if (D == null) {
            bArr = null;
        } else {
            bArr = (byte[]) D.clone();
        }
        byte[] bArr2 = bArr;
        s45 s45Var = new s45(s55Var, ik3Var, (byte) 1);
        if (x != null && bArr2 != null) {
            cVar.E(true, false, false, new x45(x55Var, (Object) s45Var, (TLObject) tonconnectsession, x, bArr2, (Object) s55Var, (byte) 1));
        } else {
            s45Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        hsa hsaVar;
        float f4;
        hsa hsaVar2;
        boolean z2;
        int w0;
        int i;
        int i2;
        int i3;
        ViewGroup viewGroup;
        zh zhVar;
        wb wbVar;
        int i4;
        String[] strArr;
        kg2 kg2Var;
        long B1;
        int i5;
        ArrayList arrayList;
        int i6;
        jg2 jg2Var;
        String lowerCase;
        boolean z3;
        String str;
        String str2;
        String str3;
        String str4;
        char c;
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
                rg7 rg7Var = (rg7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i9 = messages_messages.messages.get(0).id;
                    y57 y57Var = (y57) cv1Var.G6[0].get(i9);
                    rg7Var.a.c(new qe7(rg7Var, i9, cv1Var.l6, (byte) 4));
                    if (y57Var != null) {
                        TLRPC.Message message = y57Var.k;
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
                rg7Var.a.c(new if7(rg7Var, cv1Var.c(), cv1Var.l6, cv1Var.D6, (byte) 1));
                int i10 = cv1Var.D6;
                if (i10 == 0) {
                    cv1Var.E6 = true;
                    cv1Var.lc(false);
                    return;
                }
                cv1Var.y1.c(2, i10, true);
                cv1Var.W9();
                return;
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0((n43) imageView.getDrawable(), (byte) 28));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(t43.f);
                ofFloat.start();
                return;
            case 2:
                ((cv1) obj4).y9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final ioa ioaVar = (ioa) obj3;
                int[] iArr = (int[]) obj2;
                naa naaVar = (naa) obj;
                int i11 = ChatActivityEnterView.X7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), 2131755354);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(ioaVar, que.e(40, 40, 3));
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
                    if (pqb.w0(null, pqb.s8, true) == -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gl.m3(dialog, z);
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (gl.B(pqb.w0(null, pqb.a7, true)) >= 0.721f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        gl.j3(dialog, z2);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f5 = iArr2[0];
                    float f6 = iArr2[1];
                    float M = gl.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + gl.M(4.0f) + 0.0f;
                    float f7 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    ioaVar.setTranslationX(M2);
                    ioaVar.setTranslationY(f7);
                    float f8 = chatActivityEnterView.q0.getLayoutParams().width;
                    if (chatActivityEnterView.T7) {
                        f = chatActivityEnterView.q0.getScaleX();
                    } else {
                        f = 1.0f;
                    }
                    float M3 = (f8 * f) / gl.M(40.0f);
                    ioaVar.setPivotX(0.0f);
                    ioaVar.setPivotY(0.0f);
                    ioaVar.setScaleX(0.75f);
                    ioaVar.setScaleY(0.75f);
                    ioaVar.getViewTreeObserver().addOnDrawListener(new mx1(ioaVar, naaVar));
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
                    ys3 ys3Var = hsa.q;
                    if (z7) {
                        hsaVar = null;
                        f3 = 0.5f;
                    } else {
                        hsa hsaVar3 = new hsa(chatActivityEnterView.q0, ys3Var);
                        f3 = 0.5f;
                        hsaVar3.m = dp1.j(0.5f, 750.0f, f2);
                        hsaVar = hsaVar3;
                    }
                    boolean z8 = chatActivityEnterView.T7;
                    ys3 ys3Var2 = hsa.r;
                    if (z8) {
                        f4 = f6;
                        hsaVar2 = null;
                    } else {
                        f4 = f6;
                        hsa hsaVar4 = new hsa(chatActivityEnterView.q0, ys3Var2);
                        hsaVar4.m = dp1.j(f3, 750.0f, f2);
                        hsaVar2 = hsaVar4;
                    }
                    hsa hsaVar5 = new hsa(chatActivityEnterView.q0, hsa.v);
                    hsaVar5.m = dp1.j(0.0f, 750.0f, f2);
                    final float f9 = f4;
                    hsaVar5.a(new zs3() {
                        @Override
                        public final void a(hsa hsaVar6, boolean z9, float f10, float f11) {
                            byte b2 = r6;
                            float f12 = f9;
                            float f13 = f5;
                            ioa ioaVar2 = ioaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i12 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        ioaVar2.setTranslationX(f13);
                                        ioaVar2.setTranslationY(f12);
                                        paa paaVar = chatActivityEnterView2.q0;
                                        paaVar.getClass();
                                        paaVar.a(false, false, 0.0f);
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
                                        ioaVar2.setTranslationX(f13);
                                        ioaVar2.setTranslationY(f12);
                                        paa paaVar2 = chatActivityEnterView2.q0;
                                        paaVar2.getClass();
                                        paaVar2.a(false, false, 0.0f);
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
                    hsa hsaVar6 = new hsa(ioaVar, hsa.o);
                    hsaVar6.b = bwe.a(M2, f5 - gl.M(6.0f), M2);
                    hsaVar6.c = true;
                    hsaVar6.m = dp1.j(f5, 700.0f, 0.75f);
                    hsaVar6.h = f5 - gl.M(6.0f);
                    hsa hsaVar7 = new hsa(ioaVar, hsa.p);
                    hsaVar7.b = bwe.a(f7, f7, gl.M(6.0f) + f9);
                    hsaVar7.c = true;
                    hsaVar7.m = dp1.j(f9, 700.0f, 0.75f);
                    hsaVar7.g = gl.M(6.0f) + f9;
                    hsaVar7.b(new ox1(f9, ioaVar));
                    hsaVar7.a(new zs3() {
                        @Override
                        public final void a(hsa hsaVar62, boolean z9, float f10, float f11) {
                            byte b2 = r6;
                            float f12 = f9;
                            float f13 = f5;
                            ioa ioaVar2 = ioaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i12 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        ioaVar2.setTranslationX(f13);
                                        ioaVar2.setTranslationY(f12);
                                        paa paaVar = chatActivityEnterView2.q0;
                                        paaVar.getClass();
                                        paaVar.a(false, false, 0.0f);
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
                                        ioaVar2.setTranslationX(f13);
                                        ioaVar2.setTranslationY(f12);
                                        paa paaVar2 = chatActivityEnterView2.q0;
                                        paaVar2.getClass();
                                        paaVar2.a(false, false, 0.0f);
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
                    hsa hsaVar8 = new hsa(ioaVar, ys3Var);
                    hsaVar8.m = dp1.j(M3, 1000.0f, 1.0f);
                    hsa hsaVar9 = new hsa(ioaVar, ys3Var2);
                    hsaVar9.m = dp1.j(M3, 1000.0f, 1.0f);
                    lx1Var.l(hsaVar, hsaVar2, hsaVar5, hsaVar6, hsaVar7, hsaVar8, hsaVar9);
                    return;
                }
                return;
            case 4:
                int i12 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj4).F1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                ww4 ww4Var = (ww4) obj3;
                eqc eqcVar = (eqc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.x6 == ww4Var) {
                    chatActivityEnterView2.x6 = null;
                }
                eqcVar.setLanguagePillAlpha(1.0f);
                eqcVar.setLanguageMenuUp(false);
                gl.C2(frameLayout2);
                return;
            case 6:
                g72 g72Var = (g72) obj4;
                Context context = (Context) obj3;
                kqb kqbVar = (kqb) obj;
                long j = g72Var.W;
                final i01 i01Var = new i01(g72Var, (View) obj2, (byte) 28);
                jc jcVar = new jc((byte) 10);
                int i13 = pqb.j5;
                if (kqbVar != null) {
                    w0 = kqbVar.f(i13);
                    i = kqbVar.f(pqb.h5);
                    kqbVar.f(pqb.Aj);
                    kqbVar.f(pqb.Ej);
                    kqbVar.f(pqb.E8);
                    kqbVar.f(pqb.G8);
                    kqbVar.f(pqb.i6);
                    i2 = kqbVar.f(pqb.Ji);
                    i3 = kqbVar.f(pqb.Fi);
                    kqbVar.f(pqb.Hi);
                } else {
                    w0 = pqb.w0(null, i13, false);
                    int w02 = pqb.w0(null, pqb.h5, false);
                    pqb.w0(null, pqb.Aj, false);
                    pqb.w0(null, pqb.Ej, false);
                    pqb.w0(null, pqb.E8, false);
                    pqb.w0(null, pqb.G8, false);
                    pqb.w0(null, pqb.i6, false);
                    int w03 = pqb.w0(null, pqb.Ji, false);
                    int w04 = pqb.w0(null, pqb.Fi, false);
                    pqb.w0(null, pqb.Hi, false);
                    i = w02;
                    i2 = w03;
                    i3 = w04;
                }
                Pattern pattern = ij.a;
                if (context != null) {
                    final int g = (int) ce7.s1(pdc.t0).l4.P.g(TimeUnit.SECONDS);
                    final wbd wbdVar = new wbd(context, kqbVar);
                    ((nx0) wbdVar.b).w0 = false;
                    final cs7 cs7Var = new cs7(context, kqbVar);
                    cs7Var.setTextColor(w0);
                    cs7Var.setTextOffset(gl.M(10.0f));
                    cs7Var.setItemCount(5);
                    final ?? cs7Var2 = new cs7(context, kqbVar);
                    cs7Var2.setWrapSelectorWheel(true);
                    cs7Var2.setAllItemsCount(24);
                    cs7Var2.setItemCount(5);
                    cs7Var2.setTextColor(w0);
                    cs7Var2.setTextOffset(-gl.M(10.0f));
                    final ?? cs7Var3 = new cs7(context, kqbVar);
                    cs7Var3.setWrapSelectorWheel(true);
                    cs7Var3.setAllItemsCount(60);
                    cs7Var3.setItemCount(5);
                    cs7Var3.setTextColor(w0);
                    cs7Var3.setTextOffset(-gl.M(34.0f));
                    ViewGroup frameLayout3 = new FrameLayout(context);
                    zh zhVar2 = new zh(context, cs7Var, cs7Var2, cs7Var3, (byte) 3);
                    zhVar2.setOrientation(1);
                    frameLayout3.addView(zhVar2, que.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    zhVar2.addView(frameLayout4, que.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(sc6.M0(2131744476, null));
                    textView.setTextColor(w0);
                    ks2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    zhVar2.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    nrb.X(textView2, pqb.q5, kqbVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    wb wbVar2 = new wb(context, (byte) 3);
                    wbVar2.setText(sc6.M0(2131744477, null));
                    g1f.b(wbVar2, 0.02f, 1.2f);
                    linearLayout.addView(cs7Var, que.l(0.5f, 0, 270));
                    cs7Var.setMinValue(0);
                    cs7Var.setMaxValue(365);
                    cs7Var.setWrapSelectorWheel(false);
                    cs7Var.setFormatter(new ag((byte) 1));
                    dg dgVar = new dg(g, cs7Var, (ki) cs7Var2, (li) cs7Var3, textView2);
                    cs7Var.setOnValueChangedListener(dgVar);
                    cs7Var2.setMinValue(0);
                    cs7Var2.setMaxValue(23);
                    int i14 = i;
                    linearLayout.addView((View) cs7Var2, que.l(0.2f, 0, 270));
                    cs7Var2.setFormatter(new ag((byte) 2));
                    cs7Var2.setOnValueChangedListener(dgVar);
                    cs7Var3.setMinValue(0);
                    cs7Var3.setMaxValue(59);
                    cs7Var3.setValue(0);
                    cs7Var3.setFormatter(new ag((byte) 3));
                    linearLayout.addView((View) cs7Var3, que.l(0.3f, 0, 270));
                    cs7Var3.setOnValueChangedListener(dgVar);
                    if (j > 0 && j != 2147483646) {
                        viewGroup = frameLayout3;
                        long j2 = j * 1000;
                        zhVar = zhVar2;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        wbVar = wbVar2;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            cs7Var3.setValue(calendar.get(12));
                            cs7Var2.setValue(calendar.get(11));
                            cs7Var.setValue(timeInMillis);
                        }
                    } else {
                        viewGroup = frameLayout3;
                        zhVar = zhVar2;
                        wbVar = wbVar2;
                    }
                    final boolean[] zArr = {true};
                    ij.g(null, null, 0L, g, 3, cs7Var, cs7Var2, cs7Var3);
                    ij.e(textView2, cs7Var, cs7Var2, cs7Var3);
                    wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    wbVar.setGravity(17);
                    wbVar.setTextColor(i2);
                    wbVar.setTextSize(1, 14.0f);
                    wbVar.setTypeface(gl.o());
                    wbVar.setBackground(gqb.e(i3, 24.0f));
                    zhVar.addView(wbVar, que.t(-1, 48, 83, 14, 15, 14, 16));
                    wbVar.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            zArr[0] = false;
                            cs7 cs7Var4 = cs7Var;
                            ki kiVar = cs7Var2;
                            li liVar = cs7Var3;
                            boolean g2 = ij.g(null, null, 0L, g, 3, cs7Var4, kiVar, liVar);
                            ij.e(textView2, cs7Var4, kiVar, liVar);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, cs7Var4.getValue());
                            calendar2.set(11, kiVar.getValue());
                            calendar2.set(12, liVar.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            i01Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((nx0) wbdVar.b).y0.run();
                        }
                    });
                    zhVar.addView(textView2, que.t(-1, -2, 83, 14, 0, 14, 16));
                    nx0 nx0Var = (nx0) wbdVar.b;
                    nx0Var.O = viewGroup;
                    nx0Var.show();
                    nx0Var.setOnDismissListener(new h5(jcVar, zArr, (byte) 3));
                    nx0Var.s0(i14);
                    nx0Var.K(i14);
                    return;
                }
                return;
            case 7:
                ((b82) obj4).r.b5((mk0) obj3, (TL_iv.PageBlock) obj2);
                ((gv5) obj).v();
                return;
            case 8:
                ((ua2) obj4).Z((hd[]) obj3, (TLRPC.Chat) obj2, (vd5) obj);
                return;
            case 9:
                yd2 yd2Var = (yd2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                yd2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.d0(password);
                    yd2Var.d0(twoStepVerificationActivity.c0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                kg2 kg2Var2 = (kg2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ke keVar = (ke) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    keVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg2Var2.getParentActivity());
                String M0 = sc6.M0(2131689472, "AppName");
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.a0(null, null, 2131754343, cec.r(user));
                alertDialog$Builder.j(sc6.M0(2131747550, "OK"), new td1(keVar, (byte) 26));
                alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
                kg2Var2.showDialog(hdVar);
                return;
            case 11:
                jg2 jg2Var2 = (jg2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                kg2 kg2Var3 = jg2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    gl.d3(new tb7(jg2Var2, new ArrayList(), new ej6(), new ArrayList(), new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = sc6.D0().S0(lowerCase2, true, false);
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
                ej6 ej6Var = new ej6();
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
                                B1 = y57.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                kg2Var = kg2Var3;
                                jg2Var = jg2Var2;
                                i6 = i16;
                                arrayList = arrayList2;
                                i5 = size;
                                i16 = i6 + 1;
                                strArr3 = strArr;
                                kg2Var3 = kg2Var;
                                jg2Var2 = jg2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            }
                        }
                        if (B1 > 0) {
                            kg2Var = kg2Var3;
                            TLRPC.User X1 = kg2Var.getMessagesController().X1(Long.valueOf(B1));
                            if (X1.id != kg2Var.getUserConfig().e()) {
                                String lowerCase3 = cec.r(X1).toLowerCase();
                                String p = cec.p(X1);
                                String str5 = X1.first_name;
                                i6 = i16;
                                str3 = X1.last_name;
                                str = str5;
                                lowerCase = lowerCase3;
                                jg2Var = jg2Var2;
                                str2 = p;
                                z3 = false;
                            }
                            jg2Var = jg2Var2;
                            i6 = i16;
                            arrayList = arrayList2;
                            i5 = size;
                            i16 = i6 + 1;
                            strArr3 = strArr;
                            kg2Var3 = kg2Var;
                            jg2Var2 = jg2Var;
                            arrayList2 = arrayList;
                            size = i5;
                        } else {
                            kg2Var = kg2Var3;
                            TLRPC.Chat M02 = kg2Var.getMessagesController().M0(Long.valueOf(-B1));
                            lowerCase = M02.title.toLowerCase();
                            z3 = false;
                            String K = fd2.K(M02, false);
                            str = M02.title;
                            jg2Var = jg2Var2;
                            str2 = K;
                            i6 = i16;
                            str3 = null;
                        }
                        arrayList = arrayList2;
                        i5 = size;
                        String S02 = sc6.D0().S0(lowerCase, true, z3);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        char c2 = 0;
                        int i17 = 0;
                        while (true) {
                            if (i17 < i15) {
                                char c3 = c2;
                                String str6 = strArr[i17];
                                if (!lowerCase.startsWith(str6) && !ck9.t(" ", str6, lowerCase) && (S02 == null || (!S02.startsWith(str6) && !ck9.t(" ", str6, S02)))) {
                                    if (str2 != null && str2.startsWith(str6)) {
                                        str4 = lowerCase;
                                        c = 2;
                                    } else {
                                        str4 = lowerCase;
                                        c = c3;
                                    }
                                } else {
                                    str4 = lowerCase;
                                    c = 1;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList5.add(gl.s0(str, str3, str6));
                                    } else {
                                        arrayList5.add(gl.s0(b00.i("@", str2), null, "@" + str6));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i17++;
                                    c2 = c;
                                    lowerCase = str4;
                                }
                            }
                        }
                        i16 = i6 + 1;
                        strArr3 = strArr;
                        kg2Var3 = kg2Var;
                        jg2Var2 = jg2Var;
                        arrayList2 = arrayList;
                        size = i5;
                    }
                }
                kg2 kg2Var4 = kg2Var3;
                String[] strArr4 = strArr3;
                jg2 jg2Var3 = jg2Var2;
                if (arrayList3 != null) {
                    for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                        TLRPC.User X12 = kg2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i18)).user_id));
                        if (X12.id != kg2Var4.getUserConfig().e()) {
                            String lowerCase4 = cec.r(X12).toLowerCase();
                            String S03 = sc6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            char c4 = 0;
                            int i19 = 0;
                            while (true) {
                                if (i19 < i15) {
                                    String str7 = strArr4[i19];
                                    if (!lowerCase4.startsWith(str7) && !ck9.t(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !ck9.t(" ", str7, S03)))) {
                                        String p2 = cec.p(X12);
                                        if (p2 != null && p2.startsWith(str7)) {
                                            c4 = 2;
                                        }
                                    } else {
                                        c4 = 1;
                                    }
                                    if (c4 != 0) {
                                        if (c4 == 1) {
                                            arrayList5.add(gl.s0(X12.first_name, X12.last_name, str7));
                                        } else {
                                            arrayList5.add(gl.s0("@" + cec.p(X12), null, "@" + str7));
                                        }
                                        arrayList4.add(X12);
                                        ej6Var.k(X12.id, X12);
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                        }
                    }
                }
                gl.d3(new tb7(jg2Var3, arrayList4, ej6Var, arrayList5, arrayList6, (byte) 25));
                return;
            case 12:
                ad3 ad3Var = (ad3) obj4;
                ta0 ta0Var = (ta0) obj3;
                String str8 = ta0Var.a;
                z7c z7cVar = (z7c) obj2;
                r90 r90Var = (r90) obj;
                ad3Var.getClass();
                Logger logger = ad3.f;
                try {
                    u7c a = ad3Var.c.a(str8);
                    if (a == null) {
                        String str9 = "Transport backend '" + str8 + "' is not registered";
                        logger.warning(str9);
                        z7cVar.e(new IllegalArgumentException(str9));
                    } else {
                        ad3Var.e.f(new ou2(ad3Var, ta0Var, ((vd1) a).a(r90Var), (byte) 4));
                        z7cVar.e(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    z7cVar.e(e);
                    return;
                }
            case 13:
                y9b y9bVar = (y9b) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.f0((float[]) obj4, (zm3) obj3, y9bVar, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    gl.d3(new fe3(zArr2, y9bVar, (byte) 15));
                    return;
                }
            case 14:
                DictationAsr.H((String) obj4, (boolean[]) obj3, (j5c) obj2, (zm3) obj);
                return;
            case 15:
                u14 u14Var = (u14) obj4;
                hd[] hdVarArr = (hd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                wbd wbdVar2 = (wbd) obj;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    n01.u(((x14) u14Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((nx0) wbdVar2.b).y0.run();
                    return;
                }
                return;
            case 16:
                r24 r24Var = (r24) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = r24Var.s;
                s24 s24Var = r24Var.x;
                if (s24Var.N == r24Var.b) {
                    s24Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(r24Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i20 = 0; i20 < size3; i20++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i20);
                            if (r24Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            r24Var.f.put(arrayList7, s24Var.O);
                            if (size2 == 0) {
                                r24Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                ed4 ed4Var = (ed4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                ed4Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                ed4Var.c();
                for (int i21 = 0; i21 < arrayList8.size(); i21++) {
                    try {
                        ((y57) arrayList8.get(i21)).K(false);
                    } finally {
                        try {
                            yc4.g(th, true);
                            return;
                        } finally {
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                return;
            case 18:
                ed4 ed4Var2 = (ed4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                ed4Var2.getClass();
                try {
                    ed4Var2.c();
                    ?? obj5 = new Object();
                    for (int i22 = 0; i22 < arrayList9.size(); i22++) {
                        dd4 e2 = ed4Var2.e(((w51) arrayList9.get(i22)).a, obj5);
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
                ((td4) obj4).s((String) obj3, (String) obj2, (e8b) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((dk3) obj4).P4(((Integer) obj3).intValue());
                gl.e3(new pf4((ux1) obj2, (e) obj, (byte) 10), 200L);
                return;
            case 22:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                m01 m01Var = (m01) obj3;
                hd hdVar2 = (hd) obj;
                if (eVar != null && tL_error2 != null) {
                    e31.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof cv1) && tL_error2 == null) {
                    ((cv1) eVar).Cc();
                }
                m01Var.c(false);
                hdVar2.dismiss();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((z35) obj3).close();
                c.P("disable backup: fail!");
                wallettransaction.pending = false;
                wallettransaction.failed = true;
                bVar.k();
                bVar.i();
                bVar.g();
                ((c) obj4).a0();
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
                k65 k65Var = (k65) obj4;
                d51 d51Var = (d51) obj3;
                int[] iArr3 = (int[]) obj2;
                d51 d51Var2 = (d51) obj;
                boolean a2 = k65Var.a();
                if (iArr3[0] == 2) {
                    i7 = 2131742613;
                } else {
                    i7 = 2131742811;
                }
                d51Var.setText(sc6.M0(i7, null));
                if (!a2 && !k65Var.d && ((i8 = iArr3[0]) == 1 || i8 == 2)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                d51Var.setEnabled(z5);
                d51Var2.setEnabled((a2 || k65Var.d) ? false : false);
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
