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
        um[] umVarArr;
        um[] umVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((mvc) this.b).a((fo3) this.c);
                return;
            case 1:
                c cVar = (c) this.b;
                cVar.getClass();
                ul.D2((tvc) this.c);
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
                hp1 hp1Var = (hp1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = ((l) this.b).W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z2 = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z2.I1) {
                    x30 x30Var = z2.G1;
                    if (x30Var != null) {
                        k40 k40Var = x30Var.b;
                        k40Var.getClass();
                        k40.q();
                        if (k40Var.G == 5) {
                            long j = k40Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(k40Var.c, j)) {
                                k40Var.r = max;
                                k40Var.s = max2;
                                x84 x84Var = k40Var.A;
                                if (x84Var != null) {
                                    x84Var.k1(max);
                                }
                                k40Var.f.getClass();
                                k40Var.m();
                                ul.e3(hp1Var);
                                return;
                            }
                        }
                    }
                    er8.q(audioRightMs, er8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    ul.e3(hp1Var);
                    return;
                } else if (z2.k1 == null) {
                    ul.e3(hp1Var);
                    return;
                } else {
                    z2.N1.b(new fz4(z2, new ls6(df4.A(1), System.currentTimeMillis() + "_" + df4.s(null, z2.g1), (byte) 0), audioLeftMs, audioRightMs, hp1Var, (byte) 5));
                    return;
                }
            case 4:
                ((b32) this.b).d.removeView((uk5) this.c);
                return;
            case 5:
                e eVar = (e) this.c;
                ((b32) this.b).W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 6:
                b32 b32Var = (b32) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!b32Var.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    b32Var.w(editTextBoldCursor);
                    return;
                }
                return;
            case 7:
                b32 b32Var2 = (b32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((q22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                b32Var2.a1(tL_attachMenuBot.bot_id, null, false, true);
                yw6 d0 = yw6.d0(b32Var2.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new nc7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    return;
                }
                return;
            case 8:
                b32 b32Var3 = (b32) this.b;
                yw6.d0(b32Var3.N2).H0(false, true, null);
                if (b32Var3.H1 == b32Var3.G1.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    b32Var3.d1(b32Var3.p1);
                    return;
                }
                return;
            case 9:
                l32 l32Var = (l32) this.b;
                l32Var.S = false;
                l32Var.T = (ArrayList) this.c;
                l32Var.g0();
                return;
            case 10:
                w32 w32Var = (w32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!w32Var.g0) {
                    if (tL_error != null) {
                        w32Var.d.dismiss();
                        return;
                    } else {
                        ul.f3(w32Var.h0, 60000L);
                        return;
                    }
                }
                return;
            case 11:
                w32 w32Var2 = (w32) this.b;
                z31 Q = new h41(w32Var2.d.b, w32Var2.c).Q(2131623990, 36, ul.U2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 12:
                ul.e3(new kz1((n42) this.b, ((m42) this.c).run(), (byte) 13));
                return;
            case 13:
                ((n42) this.b).setStatus((CharSequence) this.c);
                return;
            case 14:
                g52 g52Var = (g52) this.b;
                String str = (String) this.c;
                g52Var.getClass();
                ArrayList arrayList = new ArrayList(g52Var.Y.M.e);
                if (g52Var.Y.M.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) g52Var.Y.M.h);
                }
                Utilities.g.b(new zg(g52Var, str, !g52Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 15:
                g52 g52Var2 = (g52) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                h52 h52Var = g52Var2.Y;
                boolean z3 = h52Var.n0;
                v42 v42Var = h52Var.K;
                if (z3) {
                    ie9 adapter = v42Var.getAdapter();
                    g52 g52Var3 = h52Var.P;
                    if (adapter != g52Var3) {
                        v42Var.setAdapter(g52Var3);
                    }
                }
                g52Var2.s = arrayList2;
                g52Var2.f();
                return;
            case 16:
                b32 b32Var4 = ((u52) this.b).d;
                b32Var4.dismiss();
                b32Var4.k1.presentFragment(gw1.ga(((TLRPC.User) this.c).id));
                return;
            case 17:
                gu2.u(null, 2131742794, new h41((u52) this.b, (nvb) this.c), 2131623994, 36);
                return;
            case 18:
                float[] fArr = (float[]) this.c;
                ((h62) this.b).v0(fArr[0], fArr[1]);
                return;
            case 19:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                ((ChatAttachAlertPhotoLayout) this.b).d.b.removeView((h72) this.c);
                return;
            case 20:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z5 = ChatAttachAlertPhotoLayout.J1;
                h72 h72Var = ((ChatAttachAlertPhotoLayout) this.b).e0;
                if (h72Var != null) {
                    h72Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 21:
                ma2 ma2Var = (ma2) this.b;
                um umVar = (um) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ma2Var.h.getText());
                for (um umVar2 : (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class)) {
                    if (umVar2 == umVar) {
                        int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(umVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(umVar2);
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
            case 22:
                ma2 ma2Var2 = (ma2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ma2Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    zb9.f(-ma2Var2.T, ma2Var2.Y, ma2Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = fg6.G(ma2Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                h41.b0(ma2Var2).t(str2, null).j();
                return;
            case 23:
                um umVar3 = (um) this.c;
                ma2 ma2Var3 = ((ka2) this.b).g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ma2Var3.h.getText());
                for (um umVar4 : (um[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), um.class)) {
                    if (umVar4 == umVar3) {
                        int editTextSelectionEnd2 = ma2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(umVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(umVar4);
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
            case 24:
                za2 za2Var = (za2) this.b;
                za2Var.getClass();
                za2Var.presentFragment(l9b.e0((TLRPC.Chat) this.c, true));
                return;
            case 25:
                ob2 ob2Var = (ob2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                ob2Var.d0 = z;
                if (!z && ob2Var.getUserConfig().p() && !ob2Var.e0 && ob2Var.y != null) {
                    ob2Var.e0 = true;
                    ob2Var.h0();
                    ob2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ab2(ob2Var, (byte) 1));
                    return;
                }
                return;
            case 26:
                ob2 ob2Var2 = (ob2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = ob2Var2.getMessagesController().h1(ob2Var2.a0);
                ob2Var2.i0 = ob2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new io0(ob2Var2, str3, tL_channels_checkUsername, (byte) 18), 2);
                return;
            case 27:
                ((qb2) this.b).c.d();
                ((d51) this.c).run();
                return;
            case 28:
                ((hc2) this.b).Z((wd[]) this.c);
                return;
            default:
                hc2 hc2Var = (hc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    hc2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList3 = messages_chats.chats;
                    hc2Var.w = arrayList3;
                    Iterator<TLRPC.Chat> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (se2.c0(next) || se2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                hc2Var.x = false;
                hc2Var.y = true;
                hc2Var.g0();
                return;
        }
    }
}
