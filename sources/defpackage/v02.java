package defpackage;

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;
public final class v02 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public v02(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ao[] aoVarArr;
        ao[] aoVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((due) this.b).a((hs3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                an.F2((mue) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 2:
                ((bue) this.b).setPillAlpha(1.0f);
                an.F2((FrameLayout) this.c);
                return;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 4:
                l lVar = (l) this.b;
                u12 u12Var = (u12) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                chatActivityEnterView2.a2 = chatActivityEnterView2.l1.getAudioRightMs() - lVar.n1.l1.getAudioLeftMs();
                MediaController x = MediaController.x();
                long audioLeftMs = lVar.n1.l1.getAudioLeftMs();
                long audioRightMs = lVar.n1.l1.getAudioRightMs();
                if (x.z1 != null) {
                    y50 y50Var = x.z1.b;
                    y50Var.getClass();
                    y50.s();
                    if (y50Var.G == 5) {
                        long k = y50Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(y50Var.c, k)) {
                            y50Var.r = max;
                            y50Var.s = max2;
                            td4 td4Var = y50Var.A;
                            if (td4Var != null) {
                                td4Var.l1(max);
                            }
                            y50Var.f.getClass();
                            y50Var.n();
                            an.h3(u12Var);
                            return;
                        }
                    }
                }
                g19.r(audioRightMs, g19.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                an.h3(u12Var);
                return;
            case 5:
                ((t42) this.b).d.removeView((ns5) this.c);
                return;
            case 6:
                e eVar = (e) this.c;
                ((t42) this.b).V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 7:
                t42 t42Var = (t42) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!t42Var.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    t42Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 8:
                t42 t42Var2 = (t42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((i42) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                t42Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                q57 e0 = q57.e0(t42Var2.Q2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
                if (tL_attachMenuBots != null) {
                    e0.getMessagesStorage().a.b(new zk7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
                    return;
                }
                return;
            case 9:
                t42 t42Var3 = (t42) this.b;
                q57.e0(t42Var3.Q2).I0(false, true, null);
                if (t42Var3.K1 == t42Var3.J1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    t42Var3.d1(t42Var3.s1);
                    return;
                }
                return;
            case 10:
                d52 d52Var = (d52) this.b;
                d52Var.V = false;
                d52Var.W = (ArrayList) this.c;
                d52Var.h0();
                return;
            case 11:
                n52 n52Var = (n52) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!n52Var.j0) {
                    if (tL_error != null) {
                        n52Var.d.dismiss();
                        return;
                    } else {
                        an.i3(n52Var.k0, 60000L);
                        return;
                    }
                }
                return;
            case 12:
                n52 n52Var2 = (n52) this.b;
                q51 Q = new x51(n52Var2.d.b, n52Var2.c).Q(2131623990, 36, an.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 13:
                an.h3(new v02((f62) this.b, ((e62) this.c).run(), (byte) 14));
                return;
            case 14:
                ((f62) this.b).setStatus((CharSequence) this.c);
                return;
            case 15:
                y62 y62Var = (y62) this.b;
                String str = (String) this.c;
                y62Var.getClass();
                ArrayList arrayList = new ArrayList(y62Var.b0.P.e);
                if (y62Var.b0.P.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) y62Var.b0.P.h);
                }
                Utilities.g.b(new fi(y62Var, str, !y62Var.V.isEmpty(), arrayList, (byte) 8));
                return;
            case 16:
                y62 y62Var2 = (y62) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                z62 z62Var = y62Var2.b0;
                boolean z2 = z62Var.q0;
                n62 n62Var = z62Var.N;
                if (z2) {
                    to9 adapter = n62Var.getAdapter();
                    y62 y62Var3 = z62Var.S;
                    if (adapter != y62Var3) {
                        n62Var.setAdapter(y62Var3);
                    }
                }
                y62Var2.s = arrayList2;
                y62Var2.f();
                return;
            case 17:
                t42 t42Var4 = ((m72) this.b).d;
                t42Var4.dismiss();
                t42Var4.n1.presentFragment(rx1.ra(((TLRPC.User) this.c).id));
                return;
            case 18:
                sw2.v(null, 2131742645, new x51((m72) this.b, (krd) this.c), 2131623994, 36);
                return;
            case 19:
                float[] fArr = (float[]) this.c;
                ((a82) this.b).w0(fArr[0], fArr[1]);
                return;
            case 20:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((b92) this.c);
                return;
            case 21:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                b92 b92Var = ((ChatAttachAlertPhotoLayout) this.b).h0;
                if (b92Var != null) {
                    b92Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 22:
                nc2 nc2Var = (nc2) this.b;
                ao aoVar = (ao) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nc2Var.h.getText());
                for (ao aoVar2 : (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class)) {
                    if (aoVar2 == aoVar) {
                        int editTextSelectionEnd = nc2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(aoVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(aoVar2);
                        nc2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        kc2 kc2Var = nc2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        kc2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 23:
                nc2 nc2Var2 = (nc2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (nc2Var2.a0 != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    mm9.f(-nc2Var2.W, nc2Var2.b0, nc2Var2.a0);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = qo6.G(nc2Var2.R, "ReactionMaxCountError", new Object[0]);
                }
                x51.b0(nc2Var2).t(str2, null).j();
                return;
            case 24:
                ao aoVar3 = (ao) this.c;
                nc2 nc2Var3 = ((lc2) this.b).j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nc2Var3.h.getText());
                for (ao aoVar4 : (ao[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ao.class)) {
                    if (aoVar4 == aoVar3) {
                        int editTextSelectionEnd2 = nc2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(aoVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(aoVar4);
                        nc2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        kc2 kc2Var2 = nc2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        kc2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 25:
                cd2 cd2Var = (cd2) this.b;
                cd2Var.getClass();
                cd2Var.presentFragment(elb.m0((TLRPC.Chat) this.c, true));
                return;
            case 26:
                qd2 qd2Var = (qd2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                qd2Var.g0 = z;
                if (!z && qd2Var.getUserConfig().p() && !qd2Var.h0 && qd2Var.y != null) {
                    qd2Var.h0 = true;
                    qd2Var.q0();
                    qd2Var.getConnectionsManager().sendRequest(new TLMethod<>(), new dd2(qd2Var, (byte) 1));
                    return;
                }
                return;
            case 27:
                qd2 qd2Var2 = (qd2) this.b;
                String str3 = (String) this.c;
                ?? tLMethod = new TLMethod();
                tLMethod.username = str3;
                tLMethod.channel = qd2Var2.getMessagesController().j1(qd2Var2.d0);
                qd2Var2.l0 = qd2Var2.getConnectionsManager().sendRequest(tLMethod, new aq0(qd2Var2, str3, (Object) tLMethod, (byte) 18), 2);
                return;
            case 28:
                ((td2) this.b).c.d();
                ((t61) this.c).run();
                return;
            default:
                ((le2) this.b).h0((df[]) this.c);
                return;
        }
    }
}
