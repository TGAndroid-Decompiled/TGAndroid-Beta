package defpackage;

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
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
public final class dz1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dz1(Object obj, Object obj2, byte b) {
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
                c cVar = (c) this.b;
                cVar.getClass();
                bm.F2((r1d) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.t1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 1:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 2:
                l lVar = (l) this.b;
                ep1 ep1Var = (ep1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - lVar.W0.i1.getAudioLeftMs();
                MediaController y = MediaController.y();
                long audioLeftMs = lVar.W0.i1.getAudioLeftMs();
                long audioRightMs = lVar.W0.i1.getAudioRightMs();
                if (y.w1 != null) {
                    q40 q40Var = y.w1.b;
                    q40Var.getClass();
                    q40.s();
                    if (q40Var.G == 5) {
                        long k = q40Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(q40Var.c, k)) {
                            q40Var.r = max;
                            q40Var.s = max2;
                            o94 o94Var = q40Var.A;
                            if (o94Var != null) {
                                o94Var.k1(max);
                            }
                            q40Var.f.getClass();
                            q40Var.n();
                            bm.g3(ep1Var);
                            return;
                        }
                    }
                }
                vu8.r(audioRightMs, vu8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                bm.g3(ep1Var);
                return;
            case 3:
                ((u22) this.b).d.removeView((in5) this.c);
                return;
            case 4:
                e eVar = (e) this.c;
                ((u22) this.b).V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 5:
                u22 u22Var = (u22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!u22Var.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    u22Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 6:
                u22 u22Var2 = (u22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((j22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                u22Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                uz6 e0 = uz6.e0(u22Var2.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
                if (tL_attachMenuBots != null) {
                    e0.getMessagesStorage().a.b(new kf7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
                    return;
                }
                return;
            case 7:
                u22 u22Var3 = (u22) this.b;
                uz6.e0(u22Var3.N2).I0(false, true, null);
                if (u22Var3.H1 == u22Var3.G1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    u22Var3.d1(u22Var3.p1);
                    return;
                }
                return;
            case 8:
                e32 e32Var = (e32) this.b;
                e32Var.S = false;
                e32Var.T = (ArrayList) this.c;
                e32Var.g0();
                return;
            case 9:
                p32 p32Var = (p32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!p32Var.g0) {
                    if (tL_error != null) {
                        p32Var.d.dismiss();
                        return;
                    } else {
                        bm.h3(p32Var.h0, 60000L);
                        return;
                    }
                }
                return;
            case 10:
                p32 p32Var2 = (p32) this.b;
                b41 Q = new j41(p32Var2.d.b, p32Var2.c).Q(2131623990, 36, bm.W2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 11:
                bm.g3(new dz1((h42) this.b, ((g42) this.c).run(), (byte) 12));
                return;
            case 12:
                ((h42) this.b).setStatus((CharSequence) this.c);
                return;
            case 13:
                a52 a52Var = (a52) this.b;
                String str = (String) this.c;
                a52Var.getClass();
                ArrayList arrayList = new ArrayList(a52Var.Y.M.e);
                if (a52Var.Y.M.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) a52Var.Y.M.h);
                }
                Utilities.g.b(new fh(a52Var, str, !a52Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 14:
                a52 a52Var2 = (a52) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                b52 b52Var = a52Var2.Y;
                boolean z2 = b52Var.n0;
                p42 p42Var = b52Var.K;
                if (z2) {
                    gi9 adapter = p42Var.getAdapter();
                    a52 a52Var3 = b52Var.P;
                    if (adapter != a52Var3) {
                        p42Var.setAdapter(a52Var3);
                    }
                }
                a52Var2.s = arrayList2;
                a52Var2.f();
                return;
            case 15:
                u22 u22Var4 = ((o52) this.b).d;
                u22Var4.dismiss();
                u22Var4.k1.presentFragment(zv1.fa(((TLRPC.User) this.c).id));
                return;
            case 16:
                xu2.u(null, 2131742673, new j41((o52) this.b, (k0c) this.c), 2131623994, 36);
                return;
            case 17:
                float[] fArr = (float[]) this.c;
                ((c62) this.b).w0(fArr[0], fArr[1]);
                return;
            case 18:
                boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((d72) this.c);
                return;
            case 19:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                d72 d72Var = ((ChatAttachAlertPhotoLayout) this.b).e0;
                if (d72Var != null) {
                    d72Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 20:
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
            case 21:
                qa2 qa2Var2 = (qa2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (qa2Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    yf9.f(-qa2Var2.T, qa2Var2.Y, qa2Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = wi6.G(qa2Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                j41.b0(qa2Var2).t(str2, null).j();
                return;
            case 22:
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
            case 23:
                eb2 eb2Var = (eb2) this.b;
                eb2Var.getClass();
                eb2Var.presentFragment(pdb.e0((TLRPC.Chat) this.c, true));
                return;
            case 24:
                tb2 tb2Var = (tb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                tb2Var.d0 = z;
                if (!z && tb2Var.getUserConfig().p() && !tb2Var.e0 && tb2Var.y != null) {
                    tb2Var.e0 = true;
                    tb2Var.i0();
                    tb2Var.getConnectionsManager().sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new fb2(tb2Var, (byte) 1));
                    return;
                }
                return;
            case 25:
                tb2 tb2Var2 = (tb2) this.b;
                String str3 = (String) this.c;
                TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
                tLMethod_channels_checkUsername.username = str3;
                tLMethod_channels_checkUsername.channel = tb2Var2.getMessagesController().h1(tb2Var2.a0);
                tb2Var2.i0 = tb2Var2.getConnectionsManager().sendRequest(tLMethod_channels_checkUsername, new mo0(tb2Var2, str3, tLMethod_channels_checkUsername, (byte) 18), 2);
                return;
            case 26:
                ((wb2) this.b).c.d();
                ((f51) this.c).run();
                return;
            case 27:
                ((oc2) this.b).Z((de[]) this.c);
                return;
            case 28:
                oc2 oc2Var = (oc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    oc2Var.getMessagesController().f4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList3 = messages_chats.chats;
                    oc2Var.w = arrayList3;
                    Iterator<TLRPC.Chat> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (bf2.c0(next) || bf2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                oc2Var.x = false;
                oc2Var.y = true;
                oc2Var.g0();
                return;
            default:
                ((kc2) this.b).y.d.Q = false;
                ((l36) this.c).run();
                return;
        }
    }
}
