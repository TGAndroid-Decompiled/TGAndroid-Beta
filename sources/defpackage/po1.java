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
public final class po1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public po1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        op4 op4Var = (op4) this.b;
        TLObject tLObject = (TLObject) this.c;
        vhc vhcVar = (vhc) this.e;
        int i = -1;
        op4Var.q2 = -1;
        e eVar = op4Var.n1;
        lh4.x0((TLRPC.TL_error) this.d, eVar, p31.b0(eVar));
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
            if (op4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                eVar.getMessagesController().k3(true, new u61(op4Var, vhcVar, i, (byte) 2));
                return;
            }
            if (op4Var.R1 != null) {
                eVar.getMessagesController().F(op4Var.P1, true);
            }
            op4Var.r2 = true;
            op4Var.dismiss();
            vhcVar.a(Integer.valueOf(i));
            return;
        }
        op4Var.c2.a(false);
    }

    private final void b() {
        m55 m55Var;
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
        vhc vhcVar = (vhc) cVar.q.remove(wallettransaction);
        if (vhcVar != null) {
            vhcVar.a(Boolean.FALSE);
        }
        if (nftitem != null && (m55Var = cVar.o) != null) {
            m55Var.h(wallettransaction);
        }
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void c() {
        byte[] bArr = (byte[]) this.b;
        z55 z55Var = (z55) this.c;
        String str = (String) this.d;
        p75 p75Var = (p75) this.e;
        if (bArr == null) {
            z55Var.a(str);
        } else {
            p75Var.a(bArr);
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        x75 x75Var = (x75) this.b;
        r55 r55Var = (r55) this.c;
        t75 t75Var = (t75) this.d;
        z55 z55Var = (z55) this.e;
        try {
            jSONObject = WalletEngine2.signData(r55Var, t75Var.a, t75Var.h, t75Var.g, new JSONObject(t75Var.k), x75.n(t75Var.a.manifest.url), x75Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = x75.h("sign data", e);
            jSONObject = null;
        }
        gl.d3(new jc7(x75Var, t75Var, r55Var, z55Var, jSONObject, h, (byte) 15));
    }

    private final void e() {
        ((x75) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (n72) this.e);
    }

    private final void f() {
        byte[] bArr;
        x75 x75Var = (x75) this.b;
        s75 s75Var = (s75) this.c;
        dl3 dl3Var = (dl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = x75Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        if (E == null) {
            bArr = null;
        } else {
            bArr = (byte[]) E.clone();
        }
        byte[] bArr2 = bArr;
        z55 z55Var = new z55(s75Var, dl3Var, (byte) 2);
        if (y != null && bArr2 != null) {
            cVar.F(true, false, false, new x65(x75Var, (Object) z55Var, (TLObject) tonconnectsession, y, bArr2, (Object) s75Var, (byte) 1));
        } else {
            z55Var.a("Wallet is not ready");
        }
    }

    @Override
    public final void run() {
        boolean z;
        float f;
        float f2;
        float f3;
        uua uuaVar;
        float f4;
        uua uuaVar2;
        boolean z2;
        int w0;
        int w02;
        int i;
        int i2;
        zh zhVar;
        TextView textView;
        int i3;
        String[] strArr;
        dh2 dh2Var;
        eh2 eh2Var;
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
                ov1 ov1Var = (ov1) obj4;
                vi7 vi7Var = (vi7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i8 = messages_messages.messages.get(0).id;
                    z77 z77Var = (z77) ov1Var.G6[0].get(i8);
                    vi7Var.a.c(new sg7(vi7Var, i8, ov1Var.l6, (byte) 4));
                    if (z77Var != null) {
                        TLRPC.Message message = z77Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    ov1Var.K(i8, 0, 0, 0, false, true);
                    return;
                }
                if (messages_messages != null) {
                    ov1Var.D6 = messages_messages.count;
                } else {
                    ov1Var.D6 = 0;
                }
                vi7Var.a.c(new lh7(vi7Var, ov1Var.c(), ov1Var.l6, ov1Var.D6, (byte) 1));
                int i9 = ov1Var.D6;
                if (i9 == 0) {
                    ov1Var.E6 = true;
                    ov1Var.lc(false);
                    return;
                }
                ov1Var.y1.c(2, i9, true);
                ov1Var.W9();
                return;
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0((k53) imageView.getDrawable(), (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(q53.f);
                ofFloat.start();
                return;
            case 2:
                ((ov1) obj4).y9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final wqa wqaVar = (wqa) obj3;
                int[] iArr = (int[]) obj2;
                xca xcaVar = (xca) obj;
                int i10 = ChatActivityEnterView.X7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), 2131755354);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(wqaVar, vxe.e(40, 40, 3));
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
                    if (etb.w0(null, etb.s8, true) == -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gl.m3(dialog, z);
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (gl.B(etb.w0(null, etb.a7, true)) >= 0.721f) {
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
                    wqaVar.setTranslationX(M2);
                    wqaVar.setTranslationY(f7);
                    float f8 = chatActivityEnterView.q0.getLayoutParams().width;
                    if (chatActivityEnterView.T7) {
                        f = chatActivityEnterView.q0.getScaleX();
                    } else {
                        f = 1.0f;
                    }
                    float M3 = (f8 * f) / gl.M(40.0f);
                    wqaVar.setPivotX(0.0f);
                    wqaVar.setPivotY(0.0f);
                    wqaVar.setScaleX(0.75f);
                    wqaVar.setScaleY(0.75f);
                    wqaVar.getViewTreeObserver().addOnDrawListener(new yx1(wqaVar, xcaVar));
                    dialog.show();
                    if (!chatActivityEnterView.T7) {
                        f2 = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    } else {
                        f2 = 1.0f;
                    }
                    chatActivityEnterView.q0.setAlpha(f2);
                    xx1 xx1Var = chatActivityEnterView.r0;
                    boolean z7 = chatActivityEnterView.T7;
                    wt3 wt3Var = uua.q;
                    if (z7) {
                        uuaVar = null;
                        f3 = 0.5f;
                    } else {
                        uua uuaVar3 = new uua(chatActivityEnterView.q0, wt3Var);
                        f3 = 0.5f;
                        uuaVar3.m = pp1.j(0.5f, 750.0f, f2);
                        uuaVar = uuaVar3;
                    }
                    boolean z8 = chatActivityEnterView.T7;
                    wt3 wt3Var2 = uua.r;
                    if (z8) {
                        f4 = f6;
                        uuaVar2 = null;
                    } else {
                        f4 = f6;
                        uua uuaVar4 = new uua(chatActivityEnterView.q0, wt3Var2);
                        uuaVar4.m = pp1.j(f3, 750.0f, f2);
                        uuaVar2 = uuaVar4;
                    }
                    uua uuaVar5 = new uua(chatActivityEnterView.q0, uua.v);
                    uuaVar5.m = pp1.j(0.0f, 750.0f, f2);
                    final float f9 = f4;
                    uuaVar5.a(new xt3() {
                        @Override
                        public final void a(uua uuaVar6, boolean z9, float f10, float f11) {
                            byte b2 = r6;
                            float f12 = f9;
                            float f13 = f5;
                            wqa wqaVar2 = wqaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i11 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        wqaVar2.setTranslationX(f13);
                                        wqaVar2.setTranslationY(f12);
                                        ada adaVar = chatActivityEnterView2.q0;
                                        adaVar.getClass();
                                        adaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new zx1(chatActivityEnterView2, dialog2, (byte) 0));
                                        return;
                                    }
                                    return;
                                default:
                                    int i12 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        wqaVar2.setTranslationX(f13);
                                        wqaVar2.setTranslationY(f12);
                                        ada adaVar2 = chatActivityEnterView2.q0;
                                        adaVar2.getClass();
                                        adaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new zx1(chatActivityEnterView2, dialog2, (byte) 1));
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    uua uuaVar6 = new uua(wqaVar, uua.o);
                    uuaVar6.b = bze.a(M2, f5 - gl.M(6.0f), M2);
                    uuaVar6.c = true;
                    uuaVar6.m = pp1.j(f5, 700.0f, 0.75f);
                    uuaVar6.h = f5 - gl.M(6.0f);
                    uua uuaVar7 = new uua(wqaVar, uua.p);
                    uuaVar7.b = bze.a(f7, f7, gl.M(6.0f) + f9);
                    uuaVar7.c = true;
                    uuaVar7.m = pp1.j(f9, 700.0f, 0.75f);
                    uuaVar7.g = gl.M(6.0f) + f9;
                    uuaVar7.b(new ay1(f9, wqaVar));
                    uuaVar7.a(new xt3() {
                        @Override
                        public final void a(uua uuaVar62, boolean z9, float f10, float f11) {
                            byte b2 = r6;
                            float f12 = f9;
                            float f13 = f5;
                            wqa wqaVar2 = wqaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b2) {
                                case 0:
                                    int i11 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        wqaVar2.setTranslationX(f13);
                                        wqaVar2.setTranslationY(f12);
                                        ada adaVar = chatActivityEnterView2.q0;
                                        adaVar.getClass();
                                        adaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new zx1(chatActivityEnterView2, dialog2, (byte) 0));
                                        return;
                                    }
                                    return;
                                default:
                                    int i12 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        wqaVar2.setTranslationX(f13);
                                        wqaVar2.setTranslationY(f12);
                                        ada adaVar2 = chatActivityEnterView2.q0;
                                        adaVar2.getClass();
                                        adaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new zx1(chatActivityEnterView2, dialog2, (byte) 1));
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    uua uuaVar8 = new uua(wqaVar, wt3Var);
                    uuaVar8.m = pp1.j(M3, 1000.0f, 1.0f);
                    uua uuaVar9 = new uua(wqaVar, wt3Var2);
                    uuaVar9.m = pp1.j(M3, 1000.0f, 1.0f);
                    xx1Var.l(uuaVar, uuaVar2, uuaVar5, uuaVar6, uuaVar7, uuaVar8, uuaVar9);
                    return;
                }
                return;
            case 4:
                int i11 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj4).F1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                ny4 ny4Var = (ny4) obj3;
                tsc tscVar = (tsc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.x6 == ny4Var) {
                    chatActivityEnterView2.x6 = null;
                }
                tscVar.setLanguagePillAlpha(1.0f);
                tscVar.setLanguageMenuUp(false);
                gl.C2(frameLayout2);
                return;
            case 6:
                b82 b82Var = (b82) obj4;
                Context context = (Context) obj3;
                atb atbVar = (atb) obj;
                long j = b82Var.k0;
                final t01 t01Var = new t01(b82Var, (View) obj2, (byte) 28);
                jc jcVar = new jc((byte) 10);
                int i12 = etb.j5;
                if (atbVar != null) {
                    w0 = atbVar.g(i12);
                    w02 = atbVar.g(etb.h5);
                    atbVar.g(etb.Aj);
                    atbVar.g(etb.Ej);
                    atbVar.g(etb.E8);
                    atbVar.g(etb.G8);
                    atbVar.g(etb.i6);
                    i = atbVar.g(etb.Ji);
                    i2 = atbVar.g(etb.Fi);
                    atbVar.g(etb.Hi);
                } else {
                    w0 = etb.w0(null, i12, false);
                    w02 = etb.w0(null, etb.h5, false);
                    etb.w0(null, etb.Aj, false);
                    etb.w0(null, etb.Ej, false);
                    etb.w0(null, etb.E8, false);
                    etb.w0(null, etb.G8, false);
                    etb.w0(null, etb.i6, false);
                    int w03 = etb.w0(null, etb.Ji, false);
                    int w04 = etb.w0(null, etb.Fi, false);
                    etb.w0(null, etb.Hi, false);
                    i = w03;
                    i2 = w04;
                }
                Pattern pattern = ij.a;
                if (context != null) {
                    final int g = (int) fg7.s1(dgc.t0).l4.P.g(TimeUnit.SECONDS);
                    final sed sedVar = new sed(context, atbVar);
                    ((yx0) sedVar.a).u0 = false;
                    final pu7 pu7Var = new pu7(context, atbVar);
                    pu7Var.setTextColor(w0);
                    pu7Var.setTextOffset(gl.M(10.0f));
                    pu7Var.setItemCount(5);
                    final ?? pu7Var2 = new pu7(context, atbVar);
                    pu7Var2.setWrapSelectorWheel(true);
                    pu7Var2.setAllItemsCount(24);
                    pu7Var2.setItemCount(5);
                    pu7Var2.setTextColor(w0);
                    pu7Var2.setTextOffset(-gl.M(10.0f));
                    final ?? pu7Var3 = new pu7(context, atbVar);
                    pu7Var3.setWrapSelectorWheel(true);
                    pu7Var3.setAllItemsCount(60);
                    pu7Var3.setItemCount(5);
                    pu7Var3.setTextColor(w0);
                    pu7Var3.setTextOffset(-gl.M(34.0f));
                    FrameLayout frameLayout3 = new FrameLayout(context);
                    zh zhVar2 = new zh(context, pu7Var, pu7Var2, pu7Var3, (byte) 3);
                    zhVar2.setOrientation(1);
                    frameLayout3.addView(zhVar2, vxe.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    zhVar2.addView(frameLayout4, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(context);
                    textView2.setText(ue6.M0(2131744471, null));
                    textView2.setTextColor(w0);
                    et2.s(textView2, 1, 20.0f);
                    frameLayout4.addView(textView2, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    zhVar2.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 12.0f);
                    cub.X(textView3, etb.q5, atbVar);
                    textView3.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    wb wbVar = new wb(context, (byte) 3);
                    wbVar.setText(ue6.M0(2131744472, null));
                    g4f.b(wbVar, 0.02f, 1.2f);
                    linearLayout.addView(pu7Var, vxe.l(0.5f, 0, 270));
                    pu7Var.setMinValue(0);
                    pu7Var.setMaxValue(365);
                    pu7Var.setWrapSelectorWheel(false);
                    pu7Var.setFormatter(new ag((byte) 1));
                    dg dgVar = new dg(g, pu7Var, (ki) pu7Var2, (li) pu7Var3, textView3);
                    pu7Var.setOnValueChangedListener(dgVar);
                    pu7Var2.setMinValue(0);
                    pu7Var2.setMaxValue(23);
                    int i13 = w02;
                    linearLayout.addView((View) pu7Var2, vxe.l(0.2f, 0, 270));
                    pu7Var2.setFormatter(new ag((byte) 2));
                    pu7Var2.setOnValueChangedListener(dgVar);
                    pu7Var3.setMinValue(0);
                    pu7Var3.setMaxValue(59);
                    pu7Var3.setValue(0);
                    pu7Var3.setFormatter(new ag((byte) 3));
                    linearLayout.addView((View) pu7Var3, vxe.l(0.3f, 0, 270));
                    pu7Var3.setOnValueChangedListener(dgVar);
                    if (j > 0 && j != 2147483646) {
                        long j2 = 1000 * j;
                        zhVar = zhVar2;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        textView = textView3;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            pu7Var3.setValue(calendar.get(12));
                            pu7Var2.setValue(calendar.get(11));
                            pu7Var.setValue(timeInMillis);
                        }
                    } else {
                        zhVar = zhVar2;
                        textView = textView3;
                    }
                    final boolean[] zArr = {true};
                    ij.g(null, null, 0L, g, 3, pu7Var, pu7Var2, pu7Var3);
                    final TextView textView4 = textView;
                    ij.e(textView4, pu7Var, pu7Var2, pu7Var3);
                    wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    wbVar.setGravity(17);
                    wbVar.setTextColor(i);
                    wbVar.setTextSize(1, 14.0f);
                    wbVar.setTypeface(gl.o());
                    wbVar.setBackground(wsb.e(i2, 24.0f));
                    zhVar.addView(wbVar, vxe.t(-1, 48, 83, 14, 15, 14, 16));
                    wbVar.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            zArr[0] = false;
                            pu7 pu7Var4 = pu7Var;
                            ki kiVar = pu7Var2;
                            li liVar = pu7Var3;
                            boolean g2 = ij.g(null, null, 0L, g, 3, pu7Var4, kiVar, liVar);
                            ij.e(textView4, pu7Var4, kiVar, liVar);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, pu7Var4.getValue());
                            calendar2.set(11, kiVar.getValue());
                            calendar2.set(12, liVar.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            t01Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((yx0) sedVar.a).w0.run();
                        }
                    });
                    zhVar.addView(textView4, vxe.t(-1, -2, 83, 14, 0, 14, 16));
                    yx0 yx0Var = (yx0) sedVar.a;
                    yx0Var.N = frameLayout3;
                    yx0Var.show();
                    yx0Var.setOnDismissListener(new h5(jcVar, zArr, (byte) 3));
                    yx0Var.o0(i13);
                    yx0Var.H(i13);
                    return;
                }
                return;
            case 7:
                ((w82) obj4).K.e5((xk0) obj3, (TL_iv.PageBlock) obj2);
                ((hx5) obj).v();
                return;
            case 8:
                ((pb2) obj4).b0((hd[]) obj3, (TLRPC.Chat) obj2, (xf5) obj);
                return;
            case 9:
                te2 te2Var = (te2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                te2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    te2Var.f0(twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                eh2 eh2Var2 = (eh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ke keVar = (ke) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    keVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eh2Var2.getParentActivity());
                String M0 = ue6.M0(2131689472, "AppName");
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.a0(null, null, 2131754343, rgc.r(user));
                alertDialog$Builder.j(ue6.M0(2131747545, "OK"), new fe1(keVar, (byte) 26));
                alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                eh2Var2.showDialog(hdVar);
                return;
            case 11:
                dh2 dh2Var2 = (dh2) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                eh2 eh2Var3 = dh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    gl.d3(new wd7(dh2Var2, new ArrayList(), new fl6(), new ArrayList(), new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = ue6.D0().S0(lowerCase2, true, false);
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
                fl6 fl6Var = new fl6();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i15 = 0;
                    while (i15 < size) {
                        TLObject tLObject3 = (TLObject) arrayList3.get(i15);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            dh2Var = dh2Var2;
                            B1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            dh2Var = dh2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                B1 = z77.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                eh2Var = eh2Var3;
                                arrayList = arrayList3;
                                i4 = size;
                                i5 = i15;
                                i15 = i5 + 1;
                                dh2Var2 = dh2Var;
                                strArr3 = strArr;
                                size = i4;
                                eh2Var3 = eh2Var;
                                arrayList3 = arrayList;
                            }
                        }
                        if (B1 > 0) {
                            TLRPC.User X1 = eh2Var3.getMessagesController().X1(Long.valueOf(B1));
                            arrayList2 = arrayList3;
                            i4 = size;
                            if (X1.id == eh2Var3.getUserConfig().e()) {
                                eh2Var = eh2Var3;
                                arrayList = arrayList2;
                                i5 = i15;
                                i15 = i5 + 1;
                                dh2Var2 = dh2Var;
                                strArr3 = strArr;
                                size = i4;
                                eh2Var3 = eh2Var;
                                arrayList3 = arrayList;
                            } else {
                                lowerCase = rgc.r(X1).toLowerCase();
                                String p = rgc.p(X1);
                                String str4 = X1.first_name;
                                eh2Var = eh2Var3;
                                str2 = X1.last_name;
                                str = str4;
                                K = p;
                                z3 = false;
                            }
                        } else {
                            arrayList2 = arrayList3;
                            i4 = size;
                            TLRPC.Chat M02 = eh2Var3.getMessagesController().M0(Long.valueOf(-B1));
                            lowerCase = M02.title.toLowerCase();
                            z3 = false;
                            K = ae2.K(M02, false);
                            str = M02.title;
                            eh2Var = eh2Var3;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i5 = i15;
                        String S02 = ue6.D0().S0(lowerCase, true, z3);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        char c2 = 0;
                        int i16 = 0;
                        while (true) {
                            if (i16 < i14) {
                                char c3 = c2;
                                String str5 = strArr[i16];
                                if (!lowerCase.startsWith(str5) && !nm9.s(" ", str5, lowerCase) && (S02 == null || (!S02.startsWith(str5) && !nm9.s(" ", str5, S02)))) {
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
                                        arrayList6.add(gl.s0(str, str2, str5));
                                    } else {
                                        arrayList6.add(gl.s0(m00.i("@", K), null, "@" + str5));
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
                        dh2Var2 = dh2Var;
                        strArr3 = strArr;
                        size = i4;
                        eh2Var3 = eh2Var;
                        arrayList3 = arrayList;
                    }
                }
                eh2 eh2Var4 = eh2Var3;
                String[] strArr4 = strArr3;
                dh2 dh2Var3 = dh2Var2;
                if (arrayList4 != null) {
                    for (int i17 = 0; i17 < arrayList4.size(); i17++) {
                        TLRPC.User X12 = eh2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i17)).user_id));
                        if (X12.id != eh2Var4.getUserConfig().e()) {
                            String lowerCase3 = rgc.r(X12).toLowerCase();
                            String S03 = ue6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c4 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 < i14) {
                                    String str6 = strArr4[i18];
                                    if (!lowerCase3.startsWith(str6) && !nm9.s(" ", str6, lowerCase3) && (S03 == null || (!S03.startsWith(str6) && !nm9.s(" ", str6, S03)))) {
                                        String p2 = rgc.p(X12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c4 = 2;
                                        }
                                    } else {
                                        c4 = 1;
                                    }
                                    if (c4 != 0) {
                                        if (c4 == 1) {
                                            arrayList6.add(gl.s0(X12.first_name, X12.last_name, str6));
                                        } else {
                                            arrayList6.add(gl.s0("@" + rgc.p(X12), null, "@" + str6));
                                        }
                                        arrayList5.add(X12);
                                        fl6Var.k(X12.id, X12);
                                    } else {
                                        i18++;
                                    }
                                }
                            }
                        }
                    }
                }
                gl.d3(new wd7(dh2Var3, arrayList5, fl6Var, arrayList6, arrayList7, (byte) 25));
                return;
            case 12:
                xd3 xd3Var = (xd3) obj4;
                db0 db0Var = (db0) obj3;
                String str7 = db0Var.a;
                oac oacVar = (oac) obj2;
                ba0 ba0Var = (ba0) obj;
                xd3Var.getClass();
                Logger logger = xd3.f;
                try {
                    jac a = xd3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        oacVar.d(new IllegalArgumentException(str8));
                    } else {
                        xd3Var.e.f(new iv2(xd3Var, db0Var, ((he1) a).a(ba0Var), (byte) 4));
                        oacVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    oacVar.d(e);
                    return;
                }
            case 13:
                lcb lcbVar = (lcb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.g0((float[]) obj4, (un3) obj3, lcbVar, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    gl.d3(new bi3(zArr2, lcbVar, (byte) 13));
                    return;
                }
            case 14:
                DictationAsr.H((String) obj4, (boolean[]) obj3, (x7c) obj2, (un3) obj);
                return;
            case 15:
                t24 t24Var = (t24) obj4;
                hd[] hdVarArr = (hd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                sed sedVar2 = (sed) obj;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    y01.u(((w24) t24Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((yx0) sedVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                q34 q34Var = (q34) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList8 = q34Var.s;
                r34 r34Var = q34Var.x;
                if (r34Var.N == q34Var.b) {
                    r34Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(q34Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList8.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i19);
                            if (q34Var.w.indexOfKey(document.id) < 0) {
                                arrayList8.add(document);
                            }
                        }
                        if (size2 != arrayList8.size()) {
                            q34Var.f.put(arrayList8, r34Var.O);
                            if (size2 == 0) {
                                q34Var.h.add(arrayList8);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                fe4 fe4Var = (fe4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                fe4Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                fe4Var.c();
                for (int i20 = 0; i20 < arrayList9.size(); i20++) {
                    try {
                        ((z77) arrayList9.get(i20)).K(false);
                    } finally {
                        try {
                            zd4.g(th, true);
                            return;
                        } finally {
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                return;
            case 18:
                fe4 fe4Var2 = (fe4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                fe4Var2.getClass();
                try {
                    fe4Var2.c();
                    ?? obj5 = new Object();
                    for (int i21 = 0; i21 < arrayList10.size(); i21++) {
                        ee4 e2 = fe4Var2.e(((h61) arrayList10.get(i21)).a, obj5);
                        if (e2 != null) {
                            long j3 = e2.a;
                            if (j3 != 0) {
                                ArrayList arrayList11 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    longSparseArray.put(e2.a, arrayList11);
                                }
                                h61 h61Var = (h61) arrayList10.get(i21);
                                if (e2.c == 23) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                h61Var.d = z4;
                                arrayList11.add((h61) arrayList10.get(i21));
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
                ((ue4) obj4).s((String) obj3, (String) obj2, (qab) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((yk3) obj4).Q4(((Integer) obj3).intValue());
                gl.e3(new nh4((gy1) obj2, (e) obj, (byte) 9), 200L);
                return;
            case 22:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                x01 x01Var = (x01) obj3;
                hd hdVar2 = (hd) obj;
                if (eVar != null && tL_error2 != null) {
                    p31.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof ov1) && tL_error2 == null) {
                    ((ov1) eVar).Cc();
                }
                x01Var.c(false);
                hdVar2.dismiss();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((r55) obj3).close();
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
                k85 k85Var = (k85) obj4;
                o51 o51Var = (o51) obj3;
                int[] iArr3 = (int[]) obj2;
                o51 o51Var2 = (o51) obj;
                boolean a2 = k85Var.a();
                if (iArr3[0] == 2) {
                    i6 = 2131742549;
                } else {
                    i6 = 2131742806;
                }
                o51Var.setText(ue6.M0(i6, null));
                if (!a2 && !k85Var.d && ((i7 = iArr3[0]) == 1 || i7 == 2)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                o51Var.setEnabled(z5);
                o51Var2.setEnabled((a2 || k85Var.d) ? false : false);
                return;
        }
    }

    public po1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
