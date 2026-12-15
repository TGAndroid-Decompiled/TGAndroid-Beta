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
                c cVar = (c) this.b;
                cVar.getClass();
                bm.E2((iyc) this.c);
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
                hp1 hp1Var = (hp1) this.c;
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
                            r94 r94Var = q40Var.A;
                            if (r94Var != null) {
                                r94Var.k1(max);
                            }
                            q40Var.f.getClass();
                            q40Var.n();
                            bm.f3(hp1Var);
                            return;
                        }
                    }
                }
                dt8.r(audioRightMs, dt8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                bm.f3(hp1Var);
                return;
            case 3:
                ((b32) this.b).d.removeView((vm5) this.c);
                return;
            case 4:
                e eVar = (e) this.c;
                ((b32) this.b).W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 5:
                b32 b32Var = (b32) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!b32Var.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    b32Var.w(editTextBoldCursor);
                    return;
                }
                return;
            case 6:
                b32 b32Var2 = (b32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((q22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                b32Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                qy6 d0 = qy6.d0(b32Var2.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new he7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    return;
                }
                return;
            case 7:
                b32 b32Var3 = (b32) this.b;
                qy6.d0(b32Var3.N2).H0(false, true, null);
                if (b32Var3.H1 == b32Var3.G1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    b32Var3.d1(b32Var3.p1);
                    return;
                }
                return;
            case 8:
                l32 l32Var = (l32) this.b;
                l32Var.S = false;
                l32Var.T = (ArrayList) this.c;
                l32Var.h0();
                return;
            case 9:
                w32 w32Var = (w32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!w32Var.g0) {
                    if (tL_error != null) {
                        w32Var.d.dismiss();
                        return;
                    } else {
                        bm.g3(w32Var.h0, 60000L);
                        return;
                    }
                }
                return;
            case 10:
                w32 w32Var2 = (w32) this.b;
                e41 Q = new m41(w32Var2.d.b, w32Var2.c).Q(2131623990, 36, bm.V2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 11:
                bm.f3(new kz1((n42) this.b, ((m42) this.c).run(), (byte) 12));
                return;
            case 12:
                ((n42) this.b).setStatus((CharSequence) this.c);
                return;
            case 13:
                g52 g52Var = (g52) this.b;
                String str = (String) this.c;
                g52Var.getClass();
                ArrayList arrayList = new ArrayList(g52Var.Y.M.e);
                if (g52Var.Y.M.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) g52Var.Y.M.h);
                }
                Utilities.g.b(new fh(g52Var, str, !g52Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 14:
                g52 g52Var2 = (g52) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                h52 h52Var = g52Var2.Y;
                boolean z2 = h52Var.n0;
                v42 v42Var = h52Var.K;
                if (z2) {
                    jg9 adapter = v42Var.getAdapter();
                    g52 g52Var3 = h52Var.P;
                    if (adapter != g52Var3) {
                        v42Var.setAdapter(g52Var3);
                    }
                }
                g52Var2.s = arrayList2;
                g52Var2.f();
                return;
            case 15:
                b32 b32Var4 = ((u52) this.b).d;
                b32Var4.dismiss();
                b32Var4.k1.presentFragment(gw1.da(((TLRPC.User) this.c).id));
                return;
            case 16:
                zu2.u(null, 2131742754, new m41((u52) this.b, (ayb) this.c), 2131623994, 36);
                return;
            case 17:
                float[] fArr = (float[]) this.c;
                ((i62) this.b).w0(fArr[0], fArr[1]);
                return;
            case 18:
                boolean z3 = ChatAttachAlertPhotoLayout.W1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((i72) this.c);
                return;
            case 19:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.W1;
                i72 i72Var = ((ChatAttachAlertPhotoLayout) this.b).e0;
                if (i72Var != null) {
                    i72Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 20:
                ra2 ra2Var = (ra2) this.b;
                bn bnVar = (bn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ra2Var.h.getText());
                for (bn bnVar2 : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    if (bnVar2 == bnVar) {
                        int editTextSelectionEnd = ra2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(bnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                        ra2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        oa2 oa2Var = ra2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        oa2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 21:
                ra2 ra2Var2 = (ra2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ra2Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    be9.f(-ra2Var2.T, ra2Var2.Y, ra2Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = ii6.G(ra2Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                m41.b0(ra2Var2).t(str2, null).j();
                return;
            case 22:
                bn bnVar3 = (bn) this.c;
                ra2 ra2Var3 = ((pa2) this.b).g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ra2Var3.h.getText());
                for (bn bnVar4 : (bn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), bn.class)) {
                    if (bnVar4 == bnVar3) {
                        int editTextSelectionEnd2 = ra2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(bnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(bnVar4);
                        ra2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        oa2 oa2Var2 = ra2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        oa2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 23:
                fb2 fb2Var = (fb2) this.b;
                fb2Var.getClass();
                fb2Var.presentFragment(tbb.f0((TLRPC.Chat) this.c, true));
                return;
            case 24:
                ub2 ub2Var = (ub2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                ub2Var.d0 = z;
                if (!z && ub2Var.getUserConfig().p() && !ub2Var.e0 && ub2Var.y != null) {
                    ub2Var.e0 = true;
                    ub2Var.i0();
                    ub2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new gb2(ub2Var, (byte) 1));
                    return;
                }
                return;
            case 25:
                ub2 ub2Var2 = (ub2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = ub2Var2.getMessagesController().h1(ub2Var2.a0);
                ub2Var2.i0 = ub2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new oo0(ub2Var2, str3, tL_channels_checkUsername, (byte) 18), 2);
                return;
            case 26:
                ((xb2) this.b).c.d();
                ((i51) this.c).run();
                return;
            case 27:
                ((pc2) this.b).a0((de[]) this.c);
                return;
            case 28:
                pc2 pc2Var = (pc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    pc2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList3 = messages_chats.chats;
                    pc2Var.w = arrayList3;
                    Iterator<TLRPC.Chat> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (bf2.c0(next) || bf2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                pc2Var.x = false;
                pc2Var.y = true;
                pc2Var.h0();
                return;
            default:
                ((lc2) this.b).y.d.Q = false;
                ((y26) this.c).run();
                return;
        }
    }
}
