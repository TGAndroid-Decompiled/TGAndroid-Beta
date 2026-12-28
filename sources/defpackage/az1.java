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
public final class az1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public az1(Object obj, Object obj2, byte b) {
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
                ((pkf) this.b).a((gp3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                nm.F2((zkf) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 2:
                ((nkf) this.b).setPillAlpha(1.0f);
                nm.F2((FrameLayout) this.c);
                return;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 4:
                l lVar = (l) this.b;
                zz1 zz1Var = (zz1) this.c;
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
                            ea4 ea4Var = j50Var.A;
                            if (ea4Var != null) {
                                ea4Var.l1(max);
                            }
                            j50Var.f.getClass();
                            j50Var.n();
                            nm.h3(zz1Var);
                            return;
                        }
                    }
                }
                vs8.r(audioRightMs, vs8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                nm.h3(zz1Var);
                return;
            case 5:
                ((v22) this.b).d.removeView((ym5) this.c);
                return;
            case 6:
                e eVar = (e) this.c;
                ((v22) this.b).V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 7:
                v22 v22Var = (v22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!v22Var.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    v22Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 8:
                v22 v22Var2 = (v22) this.b;
                ppb ppbVar = ((k22) this.c).c;
                ppbVar.side_menu_disclaimer_needed = false;
                ppbVar.inactive = false;
                v22Var2.a1(ppbVar.bot_id, null, false, true);
                sy6 e0 = sy6.e0(v22Var2.Q2);
                wpb wpbVar = e0.b;
                if (wpbVar != null) {
                    e0.getMessagesStorage().a.b(new xd7(e0, wpbVar, e0.a, e0.e, (byte) 8));
                    return;
                }
                return;
            case 9:
                v22 v22Var3 = (v22) this.b;
                sy6.e0(v22Var3.Q2).I0(false, true, null);
                if (v22Var3.K1 == v22Var3.J1.get(((ppb) this.c).bot_id)) {
                    v22Var3.d1(v22Var3.s1);
                    return;
                }
                return;
            case 10:
                f32 f32Var = (f32) this.b;
                f32Var.V = false;
                f32Var.W = (ArrayList) this.c;
                f32Var.h0();
                return;
            case 11:
                p32 p32Var = (p32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!p32Var.j0) {
                    if (tL_error != null) {
                        p32Var.d.dismiss();
                        return;
                    } else {
                        nm.i3(p32Var.k0, 60000L);
                        return;
                    }
                }
                return;
            case 12:
                p32 p32Var2 = (p32) this.b;
                n41 Q = new u41(p32Var2.d.b, p32Var2.c).Q(2131623990, 36, nm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 13:
                nm.h3(new az1((h42) this.b, ((g42) this.c).run(), (byte) 14));
                return;
            case 14:
                ((h42) this.b).setStatus((CharSequence) this.c);
                return;
            case 15:
                a52 a52Var = (a52) this.b;
                String str = (String) this.c;
                a52Var.getClass();
                ArrayList arrayList = new ArrayList(a52Var.b0.P.e);
                if (a52Var.b0.P.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) a52Var.b0.P.h);
                }
                Utilities.g.b(new di(a52Var, str, !a52Var.V.isEmpty(), arrayList, (byte) 8));
                return;
            case 16:
                a52 a52Var2 = (a52) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                b52 b52Var = a52Var2.b0;
                boolean z2 = b52Var.q0;
                p42 p42Var = b52Var.N;
                if (z2) {
                    of9 adapter = p42Var.getAdapter();
                    a52 a52Var3 = b52Var.S;
                    if (adapter != a52Var3) {
                        p42Var.setAdapter(a52Var3);
                    }
                }
                a52Var2.s = arrayList2;
                a52Var2.f();
                return;
            case 17:
                du2.v(null, 2131742645, new u41((m52) this.b, (wie) this.c), 2131623994, 36);
                return;
            case 18:
                v22 v22Var4 = ((m52) this.b).d;
                v22Var4.dismiss();
                v22Var4.n1.presentFragment(yv1.ra(((qzc) this.c).id));
                return;
            case 19:
                float[] fArr = (float[]) this.c;
                ((a62) this.b).w0(fArr[0], fArr[1]);
                return;
            case 20:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((b72) this.c);
                return;
            case 21:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                b72 b72Var = ((ChatAttachAlertPhotoLayout) this.b).h0;
                if (b72Var != null) {
                    b72Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 22:
                la2 la2Var = (la2) this.b;
                nn nnVar = (nn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(la2Var.h.getText());
                for (nn nnVar2 : (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class)) {
                    if (nnVar2 == nnVar) {
                        int editTextSelectionEnd = la2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(nnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(nnVar2);
                        la2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        ia2 ia2Var = la2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        ia2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 23:
                la2 la2Var2 = (la2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (la2Var2.a0 != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    ld9.f(-la2Var2.W, la2Var2.b0, la2Var2.a0);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = ki6.G(la2Var2.R, "ReactionMaxCountError", new Object[0]);
                }
                u41.b0(la2Var2).t(str2, null).j();
                return;
            case 24:
                nn nnVar3 = (nn) this.c;
                la2 la2Var3 = ((ja2) this.b).j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(la2Var3.h.getText());
                for (nn nnVar4 : (nn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), nn.class)) {
                    if (nnVar4 == nnVar3) {
                        int editTextSelectionEnd2 = la2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(nnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(nnVar4);
                        la2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        ia2 ia2Var2 = la2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        ia2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 25:
                ab2 ab2Var = (ab2) this.b;
                ab2Var.getClass();
                ab2Var.presentFragment(z9b.m0((tub) this.c, true));
                return;
            case 26:
                nb2 nb2Var = (nb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                nb2Var.g0 = z;
                if (!z && nb2Var.getUserConfig().p() && !nb2Var.h0 && nb2Var.y != null) {
                    nb2Var.h0 = true;
                    nb2Var.q0();
                    nb2Var.getConnectionsManager().sendRequest(new TLMethod<>(), new bb2(nb2Var, (byte) 1));
                    return;
                }
                return;
            case 27:
                nb2 nb2Var2 = (nb2) this.b;
                String str3 = (String) this.c;
                ?? tLMethod = new TLMethod();
                tLMethod.username = str3;
                tLMethod.channel = nb2Var2.getMessagesController().j1(nb2Var2.d0);
                nb2Var2.l0 = nb2Var2.getConnectionsManager().sendRequest(tLMethod, new dp0(nb2Var2, str3, (Object) tLMethod, (byte) 18), 2);
                return;
            case 28:
                ((qb2) this.b).c.d();
                ((q51) this.c).run();
                return;
            default:
                ((dc2) this.b).h0((ze[]) this.c);
                return;
        }
    }
}
