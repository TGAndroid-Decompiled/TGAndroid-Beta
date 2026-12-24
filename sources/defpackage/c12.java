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
public final class c12 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public c12(Object obj, Object obj2, byte b) {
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
                ((xad) this.b).a((ns3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                cn.F2((fbd) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 2:
                ((vad) this.b).setPillAlpha(1.0f);
                cn.F2((FrameLayout) this.c);
                return;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 4:
                l lVar = (l) this.b;
                b22 b22Var = (b22) this.c;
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
                            ae4 ae4Var = a60Var.A;
                            if (ae4Var != null) {
                                ae4Var.l1(max);
                            }
                            a60Var.f.getClass();
                            a60Var.n();
                            cn.g3(b22Var);
                            return;
                        }
                    }
                }
                j19.r(audioRightMs, j19.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                cn.g3(b22Var);
                return;
            case 5:
                ((a52) this.b).d.removeView((ws5) this.c);
                return;
            case 6:
                e eVar = (e) this.c;
                ((a52) this.b).V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 7:
                a52 a52Var = (a52) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!a52Var.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    a52Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 8:
                a52 a52Var2 = (a52) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((p42) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                a52Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                x57 e0 = x57.e0(a52Var2.Q2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
                if (tL_attachMenuBots != null) {
                    e0.getMessagesStorage().a.b(new ll7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
                    return;
                }
                return;
            case 9:
                a52 a52Var3 = (a52) this.b;
                x57.e0(a52Var3.Q2).I0(false, true, null);
                if (a52Var3.K1 == a52Var3.J1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    a52Var3.d1(a52Var3.s1);
                    return;
                }
                return;
            case 10:
                k52 k52Var = (k52) this.b;
                k52Var.V = false;
                k52Var.W = (ArrayList) this.c;
                k52Var.g0();
                return;
            case 11:
                u52 u52Var = (u52) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!u52Var.j0) {
                    if (tL_error != null) {
                        u52Var.d.dismiss();
                        return;
                    } else {
                        cn.h3(u52Var.k0, 60000L);
                        return;
                    }
                }
                return;
            case 12:
                u52 u52Var2 = (u52) this.b;
                w51 Q = new d61(u52Var2.d.b, u52Var2.c).Q(2131623990, 36, cn.W2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 13:
                cn.g3(new c12((m62) this.b, ((l62) this.c).run(), (byte) 14));
                return;
            case 14:
                ((m62) this.b).setStatus((CharSequence) this.c);
                return;
            case 15:
                f72 f72Var = (f72) this.b;
                String str = (String) this.c;
                f72Var.getClass();
                ArrayList arrayList = new ArrayList(f72Var.b0.P.e);
                if (f72Var.b0.P.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) f72Var.b0.P.h);
                }
                Utilities.g.b(new gi(f72Var, str, !f72Var.V.isEmpty(), arrayList, (byte) 8));
                return;
            case 16:
                f72 f72Var2 = (f72) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                g72 g72Var = f72Var2.b0;
                boolean z2 = g72Var.q0;
                u62 u62Var = g72Var.N;
                if (z2) {
                    zo9 adapter = u62Var.getAdapter();
                    f72 f72Var3 = g72Var.S;
                    if (adapter != f72Var3) {
                        u62Var.setAdapter(f72Var3);
                    }
                }
                f72Var2.s = arrayList2;
                f72Var2.f();
                return;
            case 17:
                a52 a52Var4 = ((t72) this.b).d;
                a52Var4.dismiss();
                a52Var4.n1.presentFragment(yx1.na(((TLRPC.User) this.c).id));
                return;
            case 18:
                ax2.v(null, 2131742642, new d61((t72) this.b, (h8c) this.c), 2131623994, 36);
                return;
            case 19:
                float[] fArr = (float[]) this.c;
                ((h82) this.b).w0(fArr[0], fArr[1]);
                return;
            case 20:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((i92) this.c);
                return;
            case 21:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                i92 i92Var = ((ChatAttachAlertPhotoLayout) this.b).h0;
                if (i92Var != null) {
                    i92Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 22:
                vc2 vc2Var = (vc2) this.b;
                co coVar = (co) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vc2Var.h.getText());
                for (co coVar2 : (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class)) {
                    if (coVar2 == coVar) {
                        int editTextSelectionEnd = vc2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(coVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(coVar2);
                        vc2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        sc2 sc2Var = vc2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        sc2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 23:
                vc2 vc2Var2 = (vc2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (vc2Var2.a0 != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    sm9.f(-vc2Var2.W, vc2Var2.b0, vc2Var2.a0);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = xo6.G(vc2Var2.R, "ReactionMaxCountError", new Object[0]);
                }
                d61.b0(vc2Var2).t(str2, null).j();
                return;
            case 24:
                co coVar3 = (co) this.c;
                vc2 vc2Var3 = ((tc2) this.b).j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(vc2Var3.h.getText());
                for (co coVar4 : (co[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), co.class)) {
                    if (coVar4 == coVar3) {
                        int editTextSelectionEnd2 = vc2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(coVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(coVar4);
                        vc2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        sc2 sc2Var2 = vc2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        sc2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 25:
                jd2 jd2Var = (jd2) this.b;
                jd2Var.getClass();
                jd2Var.presentFragment(llb.l0((TLRPC.Chat) this.c, true));
                return;
            case 26:
                yd2 yd2Var = (yd2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                yd2Var.g0 = z;
                if (!z && yd2Var.getUserConfig().p() && !yd2Var.h0 && yd2Var.y != null) {
                    yd2Var.h0 = true;
                    yd2Var.p0();
                    yd2Var.getConnectionsManager().sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new kd2(yd2Var, (byte) 1));
                    return;
                }
                return;
            case 27:
                yd2 yd2Var2 = (yd2) this.b;
                String str3 = (String) this.c;
                TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
                tLMethod_channels_checkUsername.username = str3;
                tLMethod_channels_checkUsername.channel = yd2Var2.getMessagesController().i1(yd2Var2.d0);
                yd2Var2.l0 = yd2Var2.getConnectionsManager().sendRequest(tLMethod_channels_checkUsername, new eq0(yd2Var2, str3, tLMethod_channels_checkUsername, (byte) 18), 2);
                return;
            case 28:
                ((be2) this.b).c.d();
                ((z61) this.c).run();
                return;
            default:
                ((te2) this.b).g0((ef[]) this.c);
                return;
        }
    }
}
