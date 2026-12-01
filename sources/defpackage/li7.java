package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.o;
public final class li7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public li7(cx cxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = cxVar;
        this.b = i;
        this.d = iArr2;
    }

    @Override
    public final void run() {
        int i;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                ui7 ui7Var = (ui7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (z77.a4(message)) {
                        i2 = 5;
                    } else if (z77.c5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = ui7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + z77.B0(message)).stepThis().dispose();
                        return;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + z77.H1(ui7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.B0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.B0(message)).stepThis().dispose();
                        ui7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.B0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    ui7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                yx0[] yx0VarArr = (yx0[]) this.d;
                String str = fg7.s1(i3).l4.i3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                y01.u(context, str);
                yx0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((yc7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.c(new va7(oVar, arrayList, hashMap, (String) this.d, i4, (byte) 4));
                return;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                fg7.s1(i5).j4(tL_chatInviteJoinResultWebView.users, false);
                mq0.b(i5).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                ut utVar = (ut) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == utVar) {
                    oVar2.O0 = null;
                    return;
                }
                return;
            case 6:
                cx cxVar = (cx) this.c;
                cxVar.L = this.b;
                cxVar.K = (int[]) this.d;
                cxVar.N.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i7 = this.b;
                gr7[] gr7VarArr = (gr7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i7).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (gr7VarArr[0] != null) {
                    kr7.f(i7).n(gr7VarArr[0], 60);
                    gr7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                d51 d51Var = (d51) this.c;
                d51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                kr7.f(d51Var.a).k(126, new Object[0]);
                return;
            case 9:
                int i8 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                aqc.g(LaunchActivity.H1, i8, tL_inputGroupCallSlug, false, null, null);
                ((yx0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i9 = this.b;
                bz bzVar = (bz) this.d;
                ((ov1) this.c).A0.A0(0, i9, null);
                if (!gl.F3(bzVar)) {
                    bzVar.clearFocus();
                    bzVar.requestFocus();
                }
                gl.e3(new zo1(bzVar, (byte) 0), 100L);
                return;
            case 13:
                int i10 = this.b;
                z77 messageObject = ((rl1) this.d).getMessageObject();
                ov1 ov1Var = ((st1) this.c).a.R;
                int e1 = messageObject.e1();
                if (z77.B0(messageObject.k) == ov1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                ov1Var.J(i10, e1, i, 0, true, true);
                return;
            case 14:
                e32 e32Var = (e32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i11 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    e32Var.N = tL_webViewResultUrl.query_id;
                    e32Var.J.q(i11, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    gl.d3(e32Var.h0);
                    return;
                }
                return;
            case 15:
                zvc.N0(this.b, (vsb) this.d, ((c52) this.c).getContext());
                return;
            case 16:
                b82 b82Var = (b82) this.c;
                int i12 = this.b;
                View view = (View) this.d;
                b82Var.k0 = 0;
                b82Var.j0 = i12;
                if (view instanceof spb) {
                    b82Var.i0((spb) view, true);
                    return;
                } else {
                    b82Var.K.g(b82Var.U0);
                    return;
                }
            case 17:
                u92 u92Var = (u92) this.c;
                gm gmVar = (gm) this.d;
                int i13 = this.b;
                Editable text = u92Var.h.getText();
                int spanStart = text.getSpanStart(gmVar);
                int spanEnd = text.getSpanEnd(gmVar);
                int i14 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    u92Var.h.getText().delete(spanStart, spanEnd);
                    r92 r92Var = u92Var.h;
                    r92Var.setSelection(Math.min(i13 - i14, r92Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i15 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                yk3 yk3Var = ((ak3) this.c).k0;
                ArrayList arrayList2 = yk3Var.T1;
                if (arrayList2 != null && i15 >= 0 && i15 < arrayList2.size()) {
                    yk3Var.T1.add(i15, dialog);
                    yk3Var.f0[0].b(true);
                    return;
                }
                return;
            case 19:
                wk3 wk3Var = (wk3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i16 = this.b;
                xk3 xk3Var = wk3Var.h;
                yk3 yk3Var2 = wk3Var.i;
                yk3Var2.U1 = true;
                yk3Var2.getMessagesController().b(0, i16, dialog2.id);
                yk3Var2.U1 = false;
                ArrayList W0 = yk3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = yk3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        yk3Var2.T4(true, true);
                        xk3Var.y.D();
                        xk3Var.b(true);
                        yk3Var2.H2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            yk3Var2.T4(true, true);
                            xk3Var.b(true);
                            yk3Var2.H2();
                            return;
                        }
                        if (!yk3Var2.T1.isEmpty()) {
                            yk3Var2.T1.remove(0);
                        }
                        xk3Var.y.D();
                        xk3Var.b(true);
                        return;
                    }
                    return;
                }
                xk3Var.b(false);
                return;
            case 20:
                y1a y1aVar = (y1a) this.c;
                int i17 = this.b;
                String str2 = (String) this.d;
                int i18 = y1aVar.t0;
                y1aVar.r = null;
                if (i17 == y1aVar.e0) {
                    if (y1aVar.n >= 0) {
                        ConnectionsManager.getInstance(i18).cancelRequest(y1aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    y1aVar.n = ConnectionsManager.getInstance(i18).sendRequest(tL_channels_searchPosts, new se7(y1aVar, i17, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i19 = this.b;
                int[] iArr2 = (int[]) this.c;
                uo3 uo3Var = (uo3) this.d;
                kr7 f = kr7.f(i19);
                for (int i20 : iArr2) {
                    f.n(uo3Var, i20);
                }
                return;
            case 22:
                sr3 sr3Var = (sr3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = sr3Var.H;
                TLRPC.Document F0 = ((z77) this.d).F0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document F02 = ((z77) arrayList3.get(i22)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i22);
                        sr3Var.getNotificationCenter().k(308, new Object[0]);
                        if (i21 == 0) {
                            kr7.e().k(296, 1, ue6.a0("MessageNotFound", null, 2131748298, new Object[0]));
                            return;
                        } else if (i21 == -1) {
                            LaunchActivity.E(2);
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 23:
                fl6 fl6Var = (fl6) this.d;
                int i23 = this.b;
                e eVar = ((iz3) this.c).Q2.i1;
                if (eVar instanceof ov1) {
                    ov1 ov1Var2 = (ov1) eVar;
                    ov1Var2.h6();
                    undoView = ov1Var2.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (fl6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) fl6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(fl6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                t24 t24Var = (t24) this.c;
                hd[] hdVarArr = (hd[]) this.d;
                int i24 = this.b;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new st0(t24Var, i24, (byte) 5));
                    hdVarArr[0].show();
                    return;
                }
                return;
            case 25:
                FfmpegAudioWaveformLoader.b((FfmpegAudioWaveformLoader) this.c, (String) this.d, this.b);
                return;
            case 26:
                FfmpegAudioWaveformLoader.c((FfmpegAudioWaveformLoader) this.c, (short[]) this.d, this.b);
                return;
            case 27:
                int i25 = this.b;
                e eVar2 = (e) this.c;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i25;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new se7(eVar2, i25, (phc) this.d, (byte) 7));
                return;
            case 28:
                ((View) this.d).postOnAnimation(new lm3((r24) this.c, this.b, (byte) 9));
                return;
            default:
                int i26 = this.b;
                r65 r65Var = ((q65) this.c).c;
                if (r65Var.c((f4d) this.d, i26)) {
                    r65Var.f("invalid streaming JSON");
                    return;
                }
                return;
        }
    }

    public li7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public li7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public li7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
