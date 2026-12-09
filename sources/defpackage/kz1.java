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
public final class kz1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kz1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        bn[] bnVarArr;
        bn[] bnVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((dwc) this.b).setPillAlpha(1.0f);
                bm.E2((FrameLayout) this.c);
                return;
            case 1:
                ((fwc) this.b).a((io3) this.c);
                return;
            case 2:
                c cVar = (c) this.b;
                cVar.getClass();
                bm.E2((nwc) this.c);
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
                wj1 wj1Var = (wj1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = ((l) this.b).W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z2 = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z2.I1) {
                    c40 c40Var = z2.G1;
                    if (c40Var != null) {
                        p40 p40Var = c40Var.b;
                        p40Var.getClass();
                        p40.q();
                        if (p40Var.G == 5) {
                            long j = p40Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(p40Var.c, j)) {
                                p40Var.r = max;
                                p40Var.s = max2;
                                b94 b94Var = p40Var.A;
                                if (b94Var != null) {
                                    b94Var.k1(max);
                                }
                                p40Var.f.getClass();
                                p40Var.m();
                                bm.f3(wj1Var);
                                return;
                            }
                        }
                    }
                    js8.q(audioRightMs, js8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    bm.f3(wj1Var);
                    return;
                } else if (z2.k1 == null) {
                    bm.f3(wj1Var);
                    return;
                } else {
                    z2.N1.b(new jz4(z2, new qt6(hf4.A(1), System.currentTimeMillis() + "_" + hf4.s(null, z2.g1), (byte) 0), audioLeftMs, audioRightMs, wj1Var, (byte) 5));
                    return;
                }
            case 5:
                ((f32) this.b).d.removeView((yl5) this.c);
                return;
            case 6:
                e eVar = (e) this.c;
                ((f32) this.b).W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 7:
                f32 f32Var = (f32) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!f32Var.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    f32Var.w(editTextBoldCursor);
                    return;
                }
                return;
            case 8:
                f32 f32Var2 = (f32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((u22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                f32Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                dy6 d0 = dy6.d0(f32Var2.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new sd7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    return;
                }
                return;
            case 9:
                f32 f32Var3 = (f32) this.b;
                dy6.d0(f32Var3.N2).H0(false, true, null);
                if (f32Var3.H1 == f32Var3.G1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    f32Var3.d1(f32Var3.p1);
                    return;
                }
                return;
            case 10:
                p32 p32Var = (p32) this.b;
                p32Var.S = false;
                p32Var.T = (ArrayList) this.c;
                p32Var.g0();
                return;
            case 11:
                a42 a42Var = (a42) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!a42Var.g0) {
                    if (tL_error != null) {
                        a42Var.d.dismiss();
                        return;
                    } else {
                        bm.g3(a42Var.h0, 60000L);
                        return;
                    }
                }
                return;
            case 12:
                a42 a42Var2 = (a42) this.b;
                e41 Q = new m41(a42Var2.d.b, a42Var2.c).Q(2131623990, 36, bm.V2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 13:
                bm.f3(new kz1((r42) this.b, ((q42) this.c).run(), (byte) 14));
                return;
            case 14:
                ((r42) this.b).setStatus((CharSequence) this.c);
                return;
            case 15:
                k52 k52Var = (k52) this.b;
                String str = (String) this.c;
                k52Var.getClass();
                ArrayList arrayList = new ArrayList(k52Var.Y.M.e);
                if (k52Var.Y.M.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) k52Var.Y.M.h);
                }
                Utilities.g.b(new fh(k52Var, str, !k52Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 16:
                k52 k52Var2 = (k52) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                l52 l52Var = k52Var2.Y;
                boolean z3 = l52Var.n0;
                z42 z42Var = l52Var.K;
                if (z3) {
                    mf9 adapter = z42Var.getAdapter();
                    k52 k52Var3 = l52Var.P;
                    if (adapter != k52Var3) {
                        z42Var.setAdapter(k52Var3);
                    }
                }
                k52Var2.s = arrayList2;
                k52Var2.f();
                return;
            case 17:
                f32 f32Var4 = ((y52) this.b).d;
                f32Var4.dismiss();
                f32Var4.k1.presentFragment(kw1.ga(((TLRPC.User) this.c).id));
                return;
            case 18:
                lu2.u(null, 2131742785, new m41((y52) this.b, (iwb) this.c), 2131623994, 36);
                return;
            case 19:
                float[] fArr = (float[]) this.c;
                ((l62) this.b).v0(fArr[0], fArr[1]);
                return;
            case 20:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((l72) this.c);
                return;
            case 21:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z5 = ChatAttachAlertPhotoLayout.J1;
                l72 l72Var = ((ChatAttachAlertPhotoLayout) this.b).e0;
                if (l72Var != null) {
                    l72Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 22:
                qa2 qa2Var = (qa2) this.b;
                bn bnVar = (bn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qa2Var.h.getText());
                for (bn bnVar2 : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    if (bnVar2 == bnVar) {
                        int editTextSelectionEnd = qa2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(bnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                        qa2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        na2 na2Var = qa2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        na2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 23:
                qa2 qa2Var2 = (qa2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (qa2Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    ed9.f(-qa2Var2.T, qa2Var2.Y, qa2Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = kh6.G(qa2Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                m41.b0(qa2Var2).t(str2, null).j();
                return;
            case 24:
                bn bnVar3 = (bn) this.c;
                qa2 qa2Var3 = ((oa2) this.b).g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qa2Var3.h.getText());
                for (bn bnVar4 : (bn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), bn.class)) {
                    if (bnVar4 == bnVar3) {
                        int editTextSelectionEnd2 = qa2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(bnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(bnVar4);
                        qa2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        na2 na2Var2 = qa2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        na2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 25:
                eb2 eb2Var = (eb2) this.b;
                eb2Var.getClass();
                eb2Var.presentFragment(hab.e0((TLRPC.Chat) this.c, true));
                return;
            case 26:
                tb2 tb2Var = (tb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                tb2Var.d0 = z;
                if (!z && tb2Var.getUserConfig().p() && !tb2Var.e0 && tb2Var.y != null) {
                    tb2Var.e0 = true;
                    tb2Var.h0();
                    tb2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new fb2(tb2Var, (byte) 1));
                    return;
                }
                return;
            case 27:
                tb2 tb2Var2 = (tb2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = tb2Var2.getMessagesController().h1(tb2Var2.a0);
                tb2Var2.i0 = tb2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new no0(tb2Var2, str3, tL_channels_checkUsername, (byte) 18), 2);
                return;
            case 28:
                ((vb2) this.b).c.d();
                ((i51) this.c).run();
                return;
            default:
                ((mc2) this.b).Z((de[]) this.c);
                return;
        }
    }
}
