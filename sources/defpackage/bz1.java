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
public final class bz1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public bz1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        nn[] nnVarArr;
        nn[] nnVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((kof) this.b).a((hp3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                nm.F2((tof) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 2:
                ((iof) this.b).setPillAlpha(1.0f);
                nm.F2((FrameLayout) this.c);
                return;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 4:
                l lVar = (l) this.b;
                a02 a02Var = (a02) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                chatActivityEnterView2.a2 = chatActivityEnterView2.l1.getAudioRightMs() - lVar.n1.l1.getAudioLeftMs();
                MediaController x = MediaController.x();
                long audioLeftMs = lVar.n1.l1.getAudioLeftMs();
                long audioRightMs = lVar.n1.l1.getAudioRightMs();
                if (x.z1 != null) {
                    j50 j50Var = x.z1.b;
                    j50Var.getClass();
                    j50.s();
                    if (j50Var.G == 5) {
                        long k = j50Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(j50Var.c, k)) {
                            j50Var.r = max;
                            j50Var.s = max2;
                            fa4 fa4Var = j50Var.A;
                            if (fa4Var != null) {
                                fa4Var.l1(max);
                            }
                            j50Var.f.getClass();
                            j50Var.n();
                            nm.h3(a02Var);
                            return;
                        }
                    }
                }
                nu8.r(audioRightMs, nu8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                nm.h3(a02Var);
                return;
            case 5:
                ((w22) this.b).d.removeView((an5) this.c);
                return;
            case 6:
                e eVar = (e) this.c;
                ((w22) this.b).W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 7:
                w22 w22Var = (w22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!w22Var.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    w22Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 8:
                w22 w22Var2 = (w22) this.b;
                wrb wrbVar = ((l22) this.c).c;
                wrbVar.side_menu_disclaimer_needed = false;
                wrbVar.inactive = false;
                w22Var2.a1(wrbVar.bot_id, null, false, true);
                zz6 e0 = zz6.e0(w22Var2.Q2);
                esb esbVar = e0.b;
                if (esbVar != null) {
                    e0.getMessagesStorage().a.b(new ef7(e0, esbVar, e0.a, e0.e, (byte) 8));
                    return;
                }
                return;
            case 9:
                w22 w22Var3 = (w22) this.b;
                zz6.e0(w22Var3.Q2).I0(false, true, null);
                if (w22Var3.K1 == w22Var3.J1.get(((wrb) this.c).bot_id)) {
                    w22Var3.d1(w22Var3.s1);
                    return;
                }
                return;
            case 10:
                g32 g32Var = (g32) this.b;
                g32Var.V = false;
                g32Var.W = (ArrayList) this.c;
                g32Var.h0();
                return;
            case 11:
                q32 q32Var = (q32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!q32Var.j0) {
                    if (tL_error != null) {
                        q32Var.d.dismiss();
                        return;
                    } else {
                        nm.i3(q32Var.k0, 60000L);
                        return;
                    }
                }
                return;
            case 12:
                q32 q32Var2 = (q32) this.b;
                o41 Q = new v41(q32Var2.d.b, q32Var2.c).Q(2131623990, 36, nm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 13:
                nm.h3(new bz1((i42) this.b, ((h42) this.c).run(), (byte) 14));
                return;
            case 14:
                ((i42) this.b).setStatus((CharSequence) this.c);
                return;
            case 15:
                b52 b52Var = (b52) this.b;
                String str = (String) this.c;
                b52Var.getClass();
                ArrayList arrayList = new ArrayList(b52Var.b0.P.e);
                if (b52Var.b0.P.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) b52Var.b0.P.h);
                }
                Utilities.g.b(new di(b52Var, str, !b52Var.V.isEmpty(), arrayList, (byte) 8));
                return;
            case 16:
                b52 b52Var2 = (b52) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                c52 c52Var = b52Var2.b0;
                boolean z2 = c52Var.q0;
                q42 q42Var = c52Var.N;
                if (z2) {
                    gh9 adapter = q42Var.getAdapter();
                    b52 b52Var3 = c52Var.S;
                    if (adapter != b52Var3) {
                        q42Var.setAdapter(b52Var3);
                    }
                }
                b52Var2.s = arrayList2;
                b52Var2.f();
                return;
            case 17:
                eu2.v(null, 2131742610, new v41((n52) this.b, (ule) this.c), 2131623994, 36);
                return;
            case 18:
                w22 w22Var4 = ((n52) this.b).d;
                w22Var4.dismiss();
                w22Var4.n1.presentFragment(yv1.ra(((k2d) this.c).id));
                return;
            case 19:
                float[] fArr = (float[]) this.c;
                ((b62) this.b).w0(fArr[0], fArr[1]);
                return;
            case 20:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((c72) this.c);
                return;
            case 21:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                c72 c72Var = ((ChatAttachAlertPhotoLayout) this.b).h0;
                if (c72Var != null) {
                    c72Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 22:
                ma2 ma2Var = (ma2) this.b;
                nn nnVar = (nn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ma2Var.h.getText());
                for (nn nnVar2 : (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class)) {
                    if (nnVar2 == nnVar) {
                        int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(nnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(nnVar2);
                        ma2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        ja2 ja2Var = ma2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        ja2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 23:
                ma2 ma2Var2 = (ma2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ma2Var2.a0 != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    df9.f(-ma2Var2.W, ma2Var2.b0, ma2Var2.a0);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = fj6.G(ma2Var2.R, "ReactionMaxCountError", new Object[0]);
                }
                v41.b0(ma2Var2).t(str2, null).j();
                return;
            case 24:
                nn nnVar3 = (nn) this.c;
                ma2 ma2Var3 = ((ka2) this.b).j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ma2Var3.h.getText());
                for (nn nnVar4 : (nn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), nn.class)) {
                    if (nnVar4 == nnVar3) {
                        int editTextSelectionEnd2 = ma2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(nnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(nnVar4);
                        ma2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        ja2 ja2Var2 = ma2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        ja2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 25:
                bb2 bb2Var = (bb2) this.b;
                bb2Var.getClass();
                bb2Var.presentFragment(sbb.m0((bxb) this.c, true));
                return;
            case 26:
                ob2 ob2Var = (ob2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                ob2Var.g0 = z;
                if (!z && ob2Var.getUserConfig().p() && !ob2Var.h0 && ob2Var.y != null) {
                    ob2Var.h0 = true;
                    ob2Var.q0();
                    ob2Var.getConnectionsManager().sendRequest(new TLMethod<>(), new cb2(ob2Var, (byte) 1));
                    return;
                }
                return;
            case 27:
                ob2 ob2Var2 = (ob2) this.b;
                String str3 = (String) this.c;
                ?? tLMethod = new TLMethod();
                tLMethod.username = str3;
                tLMethod.channel = ob2Var2.getMessagesController().j1(ob2Var2.d0);
                ob2Var2.l0 = ob2Var2.getConnectionsManager().sendRequest(tLMethod, new dp0(ob2Var2, str3, (Object) tLMethod, (byte) 18), 2);
                return;
            case 28:
                ((rb2) this.b).c.d();
                ((r51) this.c).run();
                return;
            default:
                ((ec2) this.b).h0((ze[]) this.c);
                return;
        }
    }
}
