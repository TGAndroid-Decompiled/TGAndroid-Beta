package defpackage;

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;
public final class gz1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public gz1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        an[] anVarArr;
        an[] anVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((uvc) this.b).setPillAlpha(1.0f);
                am.E2((FrameLayout) this.c);
                return;
            case 1:
                ((wvc) this.b).a((ho3) this.c);
                return;
            case 2:
                c cVar = (c) this.b;
                cVar.getClass();
                am.E2((ewc) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.t1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 4:
                jp1 jp1Var = (jp1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = ((l) this.b).W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController y = MediaController.y();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                b40 b40Var = y.w1;
                if (b40Var != null) {
                    p40 p40Var = b40Var.b;
                    p40Var.getClass();
                    p40.s();
                    if (p40Var.G == 5) {
                        long k = p40Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(p40Var.c, k)) {
                            p40Var.r = max;
                            p40Var.s = max2;
                            a94 a94Var = p40Var.A;
                            if (a94Var != null) {
                                a94Var.k1(max);
                            }
                            p40Var.f.getClass();
                            p40Var.n();
                            am.f3(jp1Var);
                            return;
                        }
                    }
                }
                zr8.q(audioRightMs, zr8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                am.f3(jp1Var);
                return;
            case 5:
                ((b32) this.b).d.removeView((xl5) this.c);
                return;
            case 6:
                e eVar = (e) this.c;
                ((b32) this.b).W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 7:
                b32 b32Var = (b32) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!b32Var.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    b32Var.w(editTextBoldCursor);
                    return;
                }
                return;
            case 8:
                b32 b32Var2 = (b32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((q22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                b32Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                rx6 d0 = rx6.d0(b32Var2.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new gd7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    return;
                }
                return;
            case 9:
                b32 b32Var3 = (b32) this.b;
                rx6.d0(b32Var3.N2).H0(false, true, null);
                if (b32Var3.H1 == b32Var3.G1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    b32Var3.d1(b32Var3.p1);
                    return;
                }
                return;
            case 10:
                l32 l32Var = (l32) this.b;
                l32Var.S = false;
                l32Var.T = (ArrayList) this.c;
                l32Var.g0();
                return;
            case 11:
                w32 w32Var = (w32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!w32Var.g0) {
                    if (tL_error != null) {
                        w32Var.d.dismiss();
                        return;
                    } else {
                        am.g3(w32Var.h0, 60000L);
                        return;
                    }
                }
                return;
            case 12:
                w32 w32Var2 = (w32) this.b;
                e41 Q = new m41(w32Var2.d.b, w32Var2.c).Q(2131623990, 36, am.V2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 13:
                am.f3(new gz1((n42) this.b, ((m42) this.c).run(), (byte) 14));
                return;
            case 14:
                ((n42) this.b).setStatus((CharSequence) this.c);
                return;
            case 15:
                g52 g52Var = (g52) this.b;
                String str = (String) this.c;
                g52Var.getClass();
                ArrayList arrayList = new ArrayList(g52Var.Y.M.e);
                if (g52Var.Y.M.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) g52Var.Y.M.h);
                }
                Utilities.g.b(new eh(g52Var, str, !g52Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 16:
                g52 g52Var2 = (g52) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                h52 h52Var = g52Var2.Y;
                boolean z2 = h52Var.n0;
                v42 v42Var = h52Var.K;
                if (z2) {
                    df9 adapter = v42Var.getAdapter();
                    g52 g52Var3 = h52Var.P;
                    if (adapter != g52Var3) {
                        v42Var.setAdapter(g52Var3);
                    }
                }
                g52Var2.s = arrayList2;
                g52Var2.f();
                return;
            case 17:
                b32 b32Var4 = ((u52) this.b).d;
                b32Var4.dismiss();
                b32Var4.k1.presentFragment(hw1.ha(((TLRPC.User) this.c).id));
                return;
            case 18:
                ku2.u(null, 2131742771, new m41((u52) this.b, (ewb) this.c), 2131623994, 36);
                return;
            case 19:
                float[] fArr = (float[]) this.c;
                ((i62) this.b).v0(fArr[0], fArr[1]);
                return;
            case 20:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((i72) this.c);
                return;
            case 21:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                i72 i72Var = ((ChatAttachAlertPhotoLayout) this.b).e0;
                if (i72Var != null) {
                    i72Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 22:
                oa2 oa2Var = (oa2) this.b;
                an anVar = (an) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oa2Var.h.getText());
                for (an anVar2 : (an[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), an.class)) {
                    if (anVar2 == anVar) {
                        int editTextSelectionEnd = oa2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(anVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(anVar2);
                        oa2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        la2 la2Var = oa2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        la2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 23:
                oa2 oa2Var2 = (oa2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (oa2Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    vc9.f(-oa2Var2.T, oa2Var2.Y, oa2Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = jh6.G(oa2Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                m41.b0(oa2Var2).t(str2, null).j();
                return;
            case 24:
                an anVar3 = (an) this.c;
                oa2 oa2Var3 = ((ma2) this.b).g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(oa2Var3.h.getText());
                for (an anVar4 : (an[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), an.class)) {
                    if (anVar4 == anVar3) {
                        int editTextSelectionEnd2 = oa2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(anVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(anVar4);
                        oa2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        la2 la2Var2 = oa2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        la2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 25:
                cb2 cb2Var = (cb2) this.b;
                cb2Var.getClass();
                cb2Var.presentFragment(cab.f0((TLRPC.Chat) this.c, true));
                return;
            case 26:
                rb2 rb2Var = (rb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                rb2Var.d0 = z;
                if (!z && rb2Var.getUserConfig().p() && !rb2Var.e0 && rb2Var.y != null) {
                    rb2Var.e0 = true;
                    rb2Var.i0();
                    rb2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new db2(rb2Var, (byte) 1));
                    return;
                }
                return;
            case 27:
                rb2 rb2Var2 = (rb2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = rb2Var2.getMessagesController().h1(rb2Var2.a0);
                rb2Var2.i0 = rb2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new oo0(rb2Var2, str3, tL_channels_checkUsername, (byte) 18), 2);
                return;
            case 28:
                ((tb2) this.b).c.d();
                ((i51) this.c).run();
                return;
            default:
                ((kc2) this.b).a0((ce[]) this.c);
                return;
        }
    }
}
