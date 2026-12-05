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
public final class fz1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fz1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        pm[] pmVarArr;
        pm[] pmVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((fvc) this.b).a((zn3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                pl.D2((mvc) this.c);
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
                bp1 bp1Var = (bp1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = ((l) this.b).W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z2 = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z2.I1) {
                    s30 s30Var = z2.G1;
                    if (s30Var != null) {
                        f40 f40Var = s30Var.b;
                        f40Var.getClass();
                        f40.q();
                        if (f40Var.G == 5) {
                            long j = f40Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(f40Var.c, j)) {
                                f40Var.r = max;
                                f40Var.s = max2;
                                t84 t84Var = f40Var.A;
                                if (t84Var != null) {
                                    t84Var.k1(max);
                                }
                                f40Var.f.getClass();
                                f40Var.m();
                                pl.e3(bp1Var);
                                return;
                            }
                        }
                    }
                    xq8.q(audioRightMs, xq8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    pl.e3(bp1Var);
                    return;
                } else if (z2.k1 == null) {
                    pl.e3(bp1Var);
                    return;
                } else {
                    z2.N1.b(new zy4(z2, new fs6(ze4.A(1), System.currentTimeMillis() + "_" + ze4.s(null, z2.g1), (byte) 0), audioLeftMs, audioRightMs, bp1Var, (byte) 5));
                    return;
                }
            case 4:
                ((w22) this.b).d.removeView((ok5) this.c);
                return;
            case 5:
                e eVar = (e) this.c;
                ((w22) this.b).W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 6:
                w22 w22Var = (w22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!w22Var.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    w22Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 7:
                w22 w22Var2 = (w22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((l22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                w22Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                sw6 d0 = sw6.d0(w22Var2.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new fc7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    return;
                }
                return;
            case 8:
                w22 w22Var3 = (w22) this.b;
                sw6.d0(w22Var3.N2).H0(false, true, null);
                if (w22Var3.H1 == w22Var3.G1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    w22Var3.d1(w22Var3.p1);
                    return;
                }
                return;
            case 9:
                g32 g32Var = (g32) this.b;
                g32Var.S = false;
                g32Var.T = (ArrayList) this.c;
                g32Var.g0();
                return;
            case 10:
                r32 r32Var = (r32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!r32Var.g0) {
                    if (tL_error != null) {
                        r32Var.d.dismiss();
                        return;
                    } else {
                        pl.f3(r32Var.h0, 60000L);
                        return;
                    }
                }
                return;
            case 11:
                r32 r32Var2 = (r32) this.b;
                u31 Q = new c41(r32Var2.d.b, r32Var2.c).Q(2131623990, 36, pl.U2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 12:
                pl.e3(new fz1((i42) this.b, ((h42) this.c).run(), (byte) 13));
                return;
            case 13:
                ((i42) this.b).setStatus((CharSequence) this.c);
                return;
            case 14:
                b52 b52Var = (b52) this.b;
                String str = (String) this.c;
                b52Var.getClass();
                ArrayList arrayList = new ArrayList(b52Var.Y.M.e);
                if (b52Var.Y.M.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) b52Var.Y.M.h);
                }
                Utilities.g.b(new tg(b52Var, str, !b52Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 15:
                b52 b52Var2 = (b52) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                c52 c52Var = b52Var2.Y;
                boolean z3 = c52Var.n0;
                q42 q42Var = c52Var.K;
                if (z3) {
                    yd9 adapter = q42Var.getAdapter();
                    b52 b52Var3 = c52Var.P;
                    if (adapter != b52Var3) {
                        q42Var.setAdapter(b52Var3);
                    }
                }
                b52Var2.s = arrayList2;
                b52Var2.f();
                return;
            case 16:
                w22 w22Var4 = ((p52) this.b).d;
                w22Var4.dismiss();
                w22Var4.k1.presentFragment(bw1.ga(((TLRPC.User) this.c).id));
                return;
            case 17:
                zt2.u(null, 2131742793, new c41((p52) this.b, (hvb) this.c), 2131623994, 36);
                return;
            case 18:
                float[] fArr = (float[]) this.c;
                ((c62) this.b).v0(fArr[0], fArr[1]);
                return;
            case 19:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((c72) this.c);
                return;
            case 20:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z5 = ChatAttachAlertPhotoLayout.J1;
                c72 c72Var = ((ChatAttachAlertPhotoLayout) this.b).e0;
                if (c72Var != null) {
                    c72Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 21:
                ha2 ha2Var = (ha2) this.b;
                pm pmVar = (pm) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ha2Var.h.getText());
                for (pm pmVar2 : (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class)) {
                    if (pmVar2 == pmVar) {
                        int editTextSelectionEnd = ha2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(pmVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(pmVar2);
                        ha2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        ea2 ea2Var = ha2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        ea2Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 22:
                ha2 ha2Var2 = (ha2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ha2Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    qb9.f(-ha2Var2.T, ha2Var2.Y, ha2Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = ag6.G(ha2Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                c41.b0(ha2Var2).t(str2, null).j();
                return;
            case 23:
                pm pmVar3 = (pm) this.c;
                ha2 ha2Var3 = ((fa2) this.b).g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ha2Var3.h.getText());
                for (pm pmVar4 : (pm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pm.class)) {
                    if (pmVar4 == pmVar3) {
                        int editTextSelectionEnd2 = ha2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(pmVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(pmVar4);
                        ha2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        ea2 ea2Var2 = ha2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        ea2Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 24:
                ua2 ua2Var = (ua2) this.b;
                ua2Var.getClass();
                ua2Var.presentFragment(c9b.e0((TLRPC.Chat) this.c, true));
                return;
            case 25:
                jb2 jb2Var = (jb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                jb2Var.d0 = z;
                if (!z && jb2Var.getUserConfig().p() && !jb2Var.e0 && jb2Var.y != null) {
                    jb2Var.e0 = true;
                    jb2Var.h0();
                    jb2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new va2(jb2Var, (byte) 1));
                    return;
                }
                return;
            case 26:
                jb2 jb2Var2 = (jb2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = jb2Var2.getMessagesController().h1(jb2Var2.a0);
                jb2Var2.i0 = jb2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new do0(jb2Var2, str3, tL_channels_checkUsername, (byte) 18), 2);
                return;
            case 27:
                ((lb2) this.b).c.d();
                ((y41) this.c).run();
                return;
            case 28:
                ((cc2) this.b).Z((qd[]) this.c);
                return;
            default:
                cc2 cc2Var = (cc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    cc2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList3 = messages_chats.chats;
                    cc2Var.w = arrayList3;
                    Iterator<TLRPC.Chat> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (ne2.c0(next) || ne2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                cc2Var.x = false;
                cc2Var.y = true;
                cc2Var.g0();
                return;
        }
    }
}
