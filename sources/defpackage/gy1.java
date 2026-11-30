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
public final class gy1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public gy1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        hm[] hmVarArr;
        hm[] hmVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((qrc) this.b).a((om3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                hl.C2((xrc) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.t1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 2:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 3:
                io1 io1Var = (io1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = ((l) this.b).W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z2 = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z2.I1) {
                    u20 u20Var = z2.G1;
                    if (u20Var != null) {
                        h30 h30Var = u20Var.b;
                        h30Var.getClass();
                        h30.q();
                        if (h30Var.G == 5) {
                            long j = h30Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(h30Var.c, j)) {
                                h30Var.r = max;
                                h30Var.s = max2;
                                d74 d74Var = h30Var.A;
                                if (d74Var != null) {
                                    d74Var.k1(max);
                                }
                                h30Var.f.getClass();
                                h30Var.m();
                                hl.d3(io1Var);
                                return;
                            }
                        }
                    }
                    tn8.q(audioRightMs, tn8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    hl.d3(io1Var);
                    return;
                } else if (z2.k1 == null) {
                    hl.d3(io1Var);
                    return;
                } else {
                    z2.N1.c(new zw4(z2, new dq6(zc4.A(1), System.currentTimeMillis() + "_" + zc4.s(null, z2.g1), (byte) 0), audioLeftMs, audioRightMs, io1Var, (byte) 5));
                    return;
                }
            case 4:
                ((s12) this.b).b.removeView((ni5) this.c);
                return;
            case 5:
                e eVar = (e) this.c;
                ((s12) this.b).a(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!((s12) this.b).J && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    hl.F3(editTextBoldCursor);
                    return;
                }
                return;
            case 7:
                s12 s12Var = (s12) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((l12) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                s12Var.y1(tL_attachMenuBot.bot_id, null, false, true);
                qu6 d0 = qu6.d0(s12Var.G3);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.c(new aa7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    return;
                }
                return;
            case 8:
                s12 s12Var2 = (s12) this.b;
                qu6.d0(s12Var2.G3).H0(false, true, null);
                if (s12Var2.v2 == s12Var2.u2.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    s12Var2.B1(s12Var2.d2);
                    return;
                }
                return;
            case 9:
                c22 c22Var = (c22) this.b;
                c22Var.H = false;
                c22Var.I = (ArrayList) this.c;
                c22Var.S();
                return;
            case 10:
                o22 o22Var = (o22) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!o22Var.U) {
                    if (tL_error != null) {
                        o22Var.b.dismiss();
                        return;
                    } else {
                        hl.e3(o22Var.V, 60000L);
                        return;
                    }
                }
                return;
            case 11:
                o22 o22Var2 = (o22) this.b;
                w21 Q = new e31(o22Var2.b.c, o22Var2.a).Q(2131623990, 36, hl.T2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 12:
                hl.d3(new gy1((f32) this.b, ((e32) this.c).run(), (byte) 13));
                return;
            case 13:
                ((f32) this.b).setStatus((CharSequence) this.c);
                return;
            case 14:
                y32 y32Var = (y32) this.b;
                String str = (String) this.c;
                y32Var.getClass();
                ArrayList arrayList = new ArrayList(y32Var.Y.w.e);
                if (y32Var.Y.w.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) y32Var.Y.w.h);
                }
                Utilities.g.c(new lg(y32Var, str, !y32Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 15:
                y32 y32Var2 = (y32) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                z32 z32Var = y32Var2.Y;
                boolean z3 = z32Var.c0;
                n32 n32Var = z32Var.r;
                if (z3) {
                    xa9 adapter = n32Var.getAdapter();
                    y32 y32Var3 = z32Var.E;
                    if (adapter != y32Var3) {
                        n32Var.setAdapter(y32Var3);
                    }
                }
                y32Var2.s = arrayList2;
                y32Var2.f();
                return;
            case 16:
                s12 s12Var3 = ((m42) this.b).b;
                s12Var3.dismiss();
                s12Var3.Z1.presentFragment(cv1.fa(((TLRPC.User) this.c).id));
                return;
            case 17:
                ls2.u(null, 2131742844, new e31((m42) this.b, (trb) this.c), 2131623994, 36);
                return;
            case 18:
                float[] fArr = (float[]) this.c;
                ((x42) this.b).g0(fArr[0], fArr[1]);
                return;
            case 19:
                k12 k12Var = (k12) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                int currentItemTop = k12Var.getCurrentItemTop();
                int listTopPadding = k12Var.getListTopPadding();
                n52 n52Var = ((ChatAttachAlertPhotoLayout) this.b).F;
                if (currentItemTop > hl.M(8.0f)) {
                    listTopPadding -= currentItemTop;
                }
                n52Var.scrollBy(0, listTopPadding);
                return;
            case 20:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z5 = ChatAttachAlertPhotoLayout.x1;
                x52 x52Var = ((ChatAttachAlertPhotoLayout) this.b).Q;
                if (x52Var != null) {
                    x52Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 21:
                k12 k12Var2 = (k12) this.c;
                int currentItemTop2 = k12Var2.getCurrentItemTop();
                int listTopPadding2 = k12Var2.getListTopPadding();
                fu fuVar = ((j62) this.b).r;
                if (currentItemTop2 > hl.M(7.0f)) {
                    listTopPadding2 -= currentItemTop2;
                }
                fuVar.scrollBy(0, listTopPadding2);
                return;
            case 22:
                a92 a92Var = (a92) this.b;
                hm hmVar = (hm) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a92Var.h.getText());
                for (hm hmVar2 : (hm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hm.class)) {
                    if (hmVar2 == hmVar) {
                        int editTextSelectionEnd = a92Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(hmVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(hmVar2);
                        a92Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        x82 x82Var = a92Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        x82Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 23:
                a92 a92Var2 = (a92) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (a92Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    n89.f(-a92Var2.T, a92Var2.Y, a92Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = xd6.G(a92Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                e31.b0(a92Var2).t(str2, null).j();
                return;
            case 24:
                hm hmVar3 = (hm) this.c;
                a92 a92Var3 = ((y82) this.b).g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(a92Var3.h.getText());
                for (hm hmVar4 : (hm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), hm.class)) {
                    if (hmVar4 == hmVar3) {
                        int editTextSelectionEnd2 = a92Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(hmVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(hmVar4);
                        a92Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        x82 x82Var2 = a92Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        x82Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 25:
                n92 n92Var = (n92) this.b;
                n92Var.getClass();
                n92Var.presentFragment(q5b.d0((TLRPC.Chat) this.c, true));
                return;
            case 26:
                ca2 ca2Var = (ca2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                ca2Var.d0 = z;
                if (!z && ca2Var.getUserConfig().p() && !ca2Var.e0 && ca2Var.y != null) {
                    ca2Var.e0 = true;
                    ca2Var.g0();
                    ca2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new o92(ca2Var, (byte) 1));
                    return;
                }
                return;
            case 27:
                ca2 ca2Var2 = (ca2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = ca2Var2.getMessagesController().h1(ca2Var2.a0);
                ca2Var2.i0 = ca2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new fn0(ca2Var2, str3, tL_channels_checkUsername, (byte) 18), 2);
                return;
            case 28:
                ((ea2) this.b).c.d();
                ((a41) this.c).run();
                return;
            default:
                ((va2) this.b).Y((id[]) this.c);
                return;
        }
    }
}
