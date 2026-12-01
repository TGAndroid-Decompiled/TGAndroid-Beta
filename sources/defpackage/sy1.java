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
public final class sy1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sy1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        gm[] gmVarArr;
        gm[] gmVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((tsc) this.b).a((hn3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                gl.C2((atc) this.c);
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
                no1 no1Var = (no1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = ((l) this.b).W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z2 = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z2.I1) {
                    e30 e30Var = z2.G1;
                    if (e30Var != null) {
                        r30 r30Var = e30Var.b;
                        r30Var.getClass();
                        r30.q();
                        if (r30Var.G == 5) {
                            long j = r30Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(r30Var.c, j)) {
                                r30Var.r = max;
                                r30Var.s = max2;
                                z74 z74Var = r30Var.A;
                                if (z74Var != null) {
                                    z74Var.k1(max);
                                }
                                r30Var.f.getClass();
                                r30Var.m();
                                gl.d3(no1Var);
                                return;
                            }
                        }
                    }
                    yo8.q(audioRightMs, yo8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    gl.d3(no1Var);
                    return;
                } else if (z2.k1 == null) {
                    gl.d3(no1Var);
                    return;
                } else {
                    z2.N1.c(new wx4(z2, new br6(vd4.A(1), System.currentTimeMillis() + "_" + vd4.s(null, z2.g1), (byte) 0), audioLeftMs, audioRightMs, no1Var, (byte) 5));
                    return;
                }
            case 4:
                ((j22) this.b).d.removeView((lj5) this.c);
                return;
            case 5:
                e eVar = (e) this.c;
                ((j22) this.b).W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 6:
                j22 j22Var = (j22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!j22Var.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    j22Var.w(editTextBoldCursor);
                    return;
                }
                return;
            case 7:
                j22 j22Var2 = (j22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((y12) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                j22Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                ov6 d0 = ov6.d0(j22Var2.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.c(new bb7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    return;
                }
                return;
            case 8:
                j22 j22Var3 = (j22) this.b;
                ov6.d0(j22Var3.N2).H0(false, true, null);
                if (j22Var3.H1 == j22Var3.G1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    j22Var3.d1(j22Var3.p1);
                    return;
                }
                return;
            case 9:
                t22 t22Var = (t22) this.b;
                t22Var.S = false;
                t22Var.T = (ArrayList) this.c;
                t22Var.g0();
                return;
            case 10:
                e32 e32Var = (e32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!e32Var.g0) {
                    if (tL_error != null) {
                        e32Var.d.dismiss();
                        return;
                    } else {
                        gl.e3(e32Var.h0, 60000L);
                        return;
                    }
                }
                return;
            case 11:
                e32 e32Var2 = (e32) this.b;
                h31 Q = new p31(e32Var2.d.b, e32Var2.c).Q(2131623990, 36, gl.T2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 12:
                gl.d3(new sy1((v32) this.b, ((u32) this.c).run(), (byte) 13));
                return;
            case 13:
                ((v32) this.b).setStatus((CharSequence) this.c);
                return;
            case 14:
                o42 o42Var = (o42) this.b;
                String str = (String) this.c;
                o42Var.getClass();
                ArrayList arrayList = new ArrayList(o42Var.Y.M.e);
                if (o42Var.Y.M.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) o42Var.Y.M.h);
                }
                Utilities.g.c(new kg(o42Var, str, !o42Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 15:
                o42 o42Var2 = (o42) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                p42 p42Var = o42Var2.Y;
                boolean z3 = p42Var.n0;
                d42 d42Var = p42Var.K;
                if (z3) {
                    bc9 adapter = d42Var.getAdapter();
                    o42 o42Var3 = p42Var.P;
                    if (adapter != o42Var3) {
                        d42Var.setAdapter(o42Var3);
                    }
                }
                o42Var2.s = arrayList2;
                o42Var2.f();
                return;
            case 16:
                j22 j22Var4 = ((c52) this.b).d;
                j22Var4.dismiss();
                j22Var4.k1.presentFragment(ov1.fa(((TLRPC.User) this.c).id));
                return;
            case 17:
                et2.u(null, 2131742844, new p31((c52) this.b, (ysb) this.c), 2131623994, 36);
                return;
            case 18:
                float[] fArr = (float[]) this.c;
                ((p52) this.b).v0(fArr[0], fArr[1]);
                return;
            case 19:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((p62) this.c);
                return;
            case 20:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z5 = ChatAttachAlertPhotoLayout.J1;
                p62 p62Var = ((ChatAttachAlertPhotoLayout) this.b).e0;
                if (p62Var != null) {
                    p62Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 21:
                u92 u92Var = (u92) this.b;
                gm gmVar = (gm) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u92Var.h.getText());
                for (gm gmVar2 : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                    if (gmVar2 == gmVar) {
                        int editTextSelectionEnd = u92Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(gmVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(gmVar2);
                        u92Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        r92 r92Var = u92Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        r92Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 22:
                u92 u92Var2 = (u92) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (u92Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    p99.f(-u92Var2.T, u92Var2.Y, u92Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = ve6.G(u92Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                p31.b0(u92Var2).t(str2, null).j();
                return;
            case 23:
                gm gmVar3 = (gm) this.c;
                u92 u92Var3 = ((s92) this.b).g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(u92Var3.h.getText());
                for (gm gmVar4 : (gm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), gm.class)) {
                    if (gmVar4 == gmVar3) {
                        int editTextSelectionEnd2 = u92Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(gmVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(gmVar4);
                        u92Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        r92 r92Var2 = u92Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        r92Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 24:
                ha2 ha2Var = (ha2) this.b;
                ha2Var.getClass();
                ha2Var.presentFragment(v6b.d0((TLRPC.Chat) this.c, true));
                return;
            case 25:
                wa2 wa2Var = (wa2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                wa2Var.d0 = z;
                if (!z && wa2Var.getUserConfig().p() && !wa2Var.e0 && wa2Var.y != null) {
                    wa2Var.e0 = true;
                    wa2Var.g0();
                    wa2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ia2(wa2Var, (byte) 1));
                    return;
                }
                return;
            case 26:
                wa2 wa2Var2 = (wa2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = wa2Var2.getMessagesController().h1(wa2Var2.a0);
                wa2Var2.i0 = wa2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new qn0(wa2Var2, str3, tL_channels_checkUsername, (byte) 18), 2);
                return;
            case 27:
                ((ya2) this.b).c.d();
                ((l41) this.c).run();
                return;
            case 28:
                ((pb2) this.b).Y((hd[]) this.c);
                return;
            default:
                pb2 pb2Var = (pb2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    pb2Var.getMessagesController().c4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList3 = messages_chats.chats;
                    pb2Var.w = arrayList3;
                    Iterator<TLRPC.Chat> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (ae2.c0(next) || ae2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                pb2Var.x = false;
                pb2Var.y = true;
                pb2Var.f0();
                return;
        }
    }
}
