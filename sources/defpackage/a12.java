package defpackage;

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;
public final class a12 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public a12(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        co[] coVarArr;
        co[] coVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((m9d) this.b).a((ls3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                cn.F2((v9d) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 2:
                ((j9d) this.b).setPillAlpha(1.0f);
                cn.F2((FrameLayout) this.c);
                return;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 4:
                l lVar = (l) this.b;
                z12 z12Var = (z12) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                chatActivityEnterView2.a2 = chatActivityEnterView2.l1.getAudioRightMs() - lVar.n1.l1.getAudioLeftMs();
                MediaController x = MediaController.x();
                long audioLeftMs = lVar.n1.l1.getAudioLeftMs();
                long audioRightMs = lVar.n1.l1.getAudioRightMs();
                if (x.z1 != null) {
                    a60 a60Var = x.z1.b;
                    a60Var.getClass();
                    a60.s();
                    if (a60Var.G == 5) {
                        long k = a60Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(a60Var.c, k)) {
                            a60Var.r = max;
                            a60Var.s = max2;
                            yd4 yd4Var = a60Var.A;
                            if (yd4Var != null) {
                                yd4Var.l1(max);
                            }
                            a60Var.f.getClass();
                            a60Var.n();
                            cn.g3(z12Var);
                            return;
                        }
                    }
                }
                k09.r(audioRightMs, k09.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                cn.g3(z12Var);
                return;
            case 5:
                ((y42) this.b).d.removeView((ss5) this.c);
                return;
            case 6:
                e eVar = (e) this.c;
                ((y42) this.b).V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 7:
                y42 y42Var = (y42) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!y42Var.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    y42Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 8:
                y42 y42Var2 = (y42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((n42) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                y42Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                i57 e0 = i57.e0(y42Var2.Q2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
                if (tL_attachMenuBots != null) {
                    e0.getMessagesStorage().a.b(new vk7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
                    return;
                }
                return;
            case 9:
                y42 y42Var3 = (y42) this.b;
                i57.e0(y42Var3.Q2).I0(false, true, null);
                if (y42Var3.K1 == y42Var3.J1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    y42Var3.d1(y42Var3.s1);
                    return;
                }
                return;
            case 10:
                i52 i52Var = (i52) this.b;
                i52Var.V = false;
                i52Var.W = (ArrayList) this.c;
                i52Var.g0();
                return;
            case 11:
                s52 s52Var = (s52) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!s52Var.j0) {
                    if (tL_error != null) {
                        s52Var.d.dismiss();
                        return;
                    } else {
                        cn.h3(s52Var.k0, 60000L);
                        return;
                    }
                }
                return;
            case 12:
                s52 s52Var2 = (s52) this.b;
                u51 Q = new b61(s52Var2.d.b, s52Var2.c).Q(2131623990, 36, cn.W2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 13:
                cn.g3(new a12((k62) this.b, ((j62) this.c).run(), (byte) 14));
                return;
            case 14:
                ((k62) this.b).setStatus((CharSequence) this.c);
                return;
            case 15:
                d72 d72Var = (d72) this.b;
                String str = (String) this.c;
                d72Var.getClass();
                ArrayList arrayList = new ArrayList(d72Var.b0.P.e);
                if (d72Var.b0.P.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) d72Var.b0.P.h);
                }
                Utilities.g.b(new gi(d72Var, str, !d72Var.V.isEmpty(), arrayList, (byte) 8));
                return;
            case 16:
                d72 d72Var2 = (d72) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                e72 e72Var = d72Var2.b0;
                boolean z2 = e72Var.q0;
                s62 s62Var = e72Var.N;
                if (z2) {
                    zn9 adapter = s62Var.getAdapter();
                    d72 d72Var3 = e72Var.S;
                    if (adapter != d72Var3) {
                        s62Var.setAdapter(d72Var3);
                    }
                }
                d72Var2.s = arrayList2;
                d72Var2.f();
                return;
            case 17:
                y42 y42Var4 = ((r72) this.b).d;
                y42Var4.dismiss();
                y42Var4.n1.presentFragment(wx1.oa(((TLRPC.User) this.c).id));
                return;
            case 18:
                yw2.v(null, 2131742645, new b61((r72) this.b, (z6c) this.c), 2131623994, 36);
                return;
            case 19:
                float[] fArr = (float[]) this.c;
                ((f82) this.b).w0(fArr[0], fArr[1]);
                return;
            case 20:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((g92) this.c);
                return;
            case 21:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                g92 g92Var = ((ChatAttachAlertPhotoLayout) this.b).h0;
                if (g92Var != null) {
                    g92Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 22:
                tc2 tc2Var = (tc2) this.b;
                co coVar = (co) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tc2Var.h.getText());
                for (co coVar2 : (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class)) {
                    if (coVar2 == coVar) {
                        int editTextSelectionEnd = tc2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(coVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(coVar2);
                        tc2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        qc2 qc2Var = tc2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        qc2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 23:
                tc2 tc2Var2 = (tc2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (tc2Var2.a0 != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    sl9.f(-tc2Var2.W, tc2Var2.b0, tc2Var2.a0);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = uo6.G(tc2Var2.R, "ReactionMaxCountError", new Object[0]);
                }
                b61.b0(tc2Var2).t(str2, null).j();
                return;
            case 24:
                co coVar3 = (co) this.c;
                tc2 tc2Var3 = ((rc2) this.b).j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tc2Var3.h.getText());
                for (co coVar4 : (co[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), co.class)) {
                    if (coVar4 == coVar3) {
                        int editTextSelectionEnd2 = tc2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(coVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(coVar4);
                        tc2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        qc2 qc2Var2 = tc2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        qc2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 25:
                id2 id2Var = (id2) this.b;
                id2Var.getClass();
                id2Var.presentFragment(mkb.l0((TLRPC.Chat) this.c, true));
                return;
            case 26:
                xd2 xd2Var = (xd2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                xd2Var.g0 = z;
                if (!z && xd2Var.getUserConfig().p() && !xd2Var.h0 && xd2Var.y != null) {
                    xd2Var.h0 = true;
                    xd2Var.p0();
                    xd2Var.getConnectionsManager().sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new jd2(xd2Var, (byte) 1));
                    return;
                }
                return;
            case 27:
                xd2 xd2Var2 = (xd2) this.b;
                String str3 = (String) this.c;
                TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
                tLMethod_channels_checkUsername.username = str3;
                tLMethod_channels_checkUsername.channel = xd2Var2.getMessagesController().j1(xd2Var2.d0);
                xd2Var2.l0 = xd2Var2.getConnectionsManager().sendRequest(tLMethod_channels_checkUsername, new dq0(xd2Var2, str3, tLMethod_channels_checkUsername, (byte) 18), 2);
                return;
            case 28:
                ((ae2) this.b).c.d();
                ((x61) this.c).run();
                return;
            default:
                ((se2) this.b).g0((ef[]) this.c);
                return;
        }
    }
}
