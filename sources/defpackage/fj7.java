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
public final class fj7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public fj7(qx qxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = qxVar;
        this.b = i;
        this.d = iArr2;
    }

    @Override
    public final void run() {
        int i;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                pj7 pj7Var = (pj7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (u87.b4(message)) {
                        i2 = 5;
                    } else if (u87.d5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = pj7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + u87.B0(message)).stepThis().dispose();
                        return;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + u87.I1(pj7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + u87.B0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + u87.B0(message)).stepThis().dispose();
                        pj7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + u87.B0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    pj7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                ly0[] ly0VarArr = (ly0[]) this.d;
                String str = ah7.s1(i3).n4.j3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                l11.u(context, str);
                ly0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((dd7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new ob7(oVar, arrayList, hashMap, (String) this.d, i4, (byte) 4));
                return;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                ah7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                zq0.b(i5).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                iu iuVar = (iu) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == iuVar) {
                    oVar2.O0 = null;
                    return;
                }
                return;
            case 6:
                qx qxVar = (qx) this.c;
                qxVar.L = this.b;
                qxVar.K = (int[]) this.d;
                qxVar.N.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i7 = this.b;
                as7[] as7VarArr = (as7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i7).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (as7VarArr[0] != null) {
                    es7.f(i7).n(as7VarArr[0], 60);
                    as7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                q51 q51Var = (q51) this.c;
                q51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                es7.f(q51Var.a).k(126, new Object[0]);
                return;
            case 9:
                int i8 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                brc.g(LaunchActivity.H1, i8, tL_inputGroupCallSlug, false, null, null);
                ((ly0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i9 = this.b;
                pz pzVar = (pz) this.d;
                ((cw1) this.c).A0.A0(0, i9, null);
                if (!pl.G3(pzVar)) {
                    pzVar.clearFocus();
                    pzVar.requestFocus();
                }
                pl.f3(new qp1(pzVar, (byte) 0), 100L);
                return;
            case 13:
                int i10 = this.b;
                u87 messageObject = ((fm1) this.d).getMessageObject();
                cw1 cw1Var = ((gu1) this.c).a.R;
                int f1 = messageObject.f1();
                if (u87.B0(messageObject.k) == cw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                cw1Var.k(i10, f1, true, i, true, 0);
                return;
            case 14:
                s32 s32Var = (s32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i11 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    s32Var.N = tL_webViewResultUrl.query_id;
                    s32Var.J.q(i11, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    pl.e3(s32Var.h0);
                    return;
                }
                return;
            case 15:
                ywc.O0(this.b, (stb) this.d, ((q52) this.c).getContext());
                return;
            case 16:
                p82 p82Var = (p82) this.c;
                int i12 = this.b;
                View view = (View) this.d;
                p82Var.k0 = 0;
                p82Var.j0 = i12;
                if (view instanceof qqb) {
                    p82Var.i0((qqb) view, true);
                    return;
                } else {
                    p82Var.K.g(p82Var.U0);
                    return;
                }
            case 17:
                ia2 ia2Var = (ia2) this.c;
                pm pmVar = (pm) this.d;
                int i13 = this.b;
                Editable text = ia2Var.h.getText();
                int spanStart = text.getSpanStart(pmVar);
                int spanEnd = text.getSpanEnd(pmVar);
                int i14 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ia2Var.h.getText().delete(spanStart, spanEnd);
                    fa2 fa2Var = ia2Var.h;
                    fa2Var.setSelection(Math.min(i13 - i14, fa2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i15 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                sl3 sl3Var = ((uk3) this.c).k0;
                ArrayList arrayList2 = sl3Var.T1;
                if (arrayList2 != null && i15 >= 0 && i15 < arrayList2.size()) {
                    sl3Var.T1.add(i15, dialog);
                    sl3Var.f0[0].b(true);
                    return;
                }
                return;
            case 19:
                ql3 ql3Var = (ql3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i16 = this.b;
                rl3 rl3Var = ql3Var.h;
                sl3 sl3Var2 = ql3Var.i;
                sl3Var2.U1 = true;
                sl3Var2.getMessagesController().b(0, i16, dialog2.id);
                sl3Var2.U1 = false;
                ArrayList W0 = sl3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = sl3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        sl3Var2.U4(true, true);
                        rl3Var.y.D();
                        rl3Var.b(true);
                        sl3Var2.I2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            sl3Var2.U4(true, true);
                            rl3Var.b(true);
                            sl3Var2.I2();
                            return;
                        }
                        if (!sl3Var2.T1.isEmpty()) {
                            sl3Var2.T1.remove(0);
                        }
                        rl3Var.y.D();
                        rl3Var.b(true);
                        return;
                    }
                    return;
                }
                rl3Var.b(false);
                return;
            case 20:
                s2a s2aVar = (s2a) this.c;
                int i17 = this.b;
                String str2 = (String) this.d;
                int i18 = s2aVar.t0;
                s2aVar.r = null;
                if (i17 == s2aVar.e0) {
                    if (s2aVar.n >= 0) {
                        ConnectionsManager.getInstance(i18).cancelRequest(s2aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    s2aVar.n = ConnectionsManager.getInstance(i18).sendRequest(tL_channels_searchPosts, new mf7(s2aVar, i17, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i19 = this.b;
                int[] iArr2 = (int[]) this.c;
                pp3 pp3Var = (pp3) this.d;
                es7 f = es7.f(i19);
                for (int i20 : iArr2) {
                    f.n(pp3Var, i20);
                }
                return;
            case 22:
                ns3 ns3Var = (ns3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = ns3Var.H;
                TLRPC.Document F0 = ((u87) this.d).F0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document F02 = ((u87) arrayList3.get(i22)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i22);
                        ns3Var.getNotificationCenter().k(308, new Object[0]);
                        if (i21 == 0) {
                            es7.e().k(296, 1, qf6.a0("MessageNotFound", null, 2131748295, new Object[0]));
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
                bm6 bm6Var = (bm6) this.d;
                int i23 = this.b;
                e eVar = ((e04) this.c).Q2.i1;
                if (eVar instanceof cw1) {
                    cw1 cw1Var2 = (cw1) eVar;
                    cw1Var2.i6();
                    undoView = cw1Var2.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (bm6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) bm6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(bm6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                p34 p34Var = (p34) this.c;
                qd[] qdVarArr = (qd[]) this.d;
                int i24 = this.b;
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new fu0(p34Var, i24, (byte) 5));
                    qdVarArr[0].show();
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
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new mf7(eVar2, i25, (qic) this.d, (byte) 7));
                return;
            case 28:
                ((View) this.d).postOnAnimation(new fn3((n34) this.c, this.b, (byte) 10));
                return;
            default:
                int i26 = this.b;
                n75 n75Var = ((m75) this.c).c;
                if (n75Var.c((i5d) this.d, i26)) {
                    n75Var.f("invalid streaming JSON");
                    return;
                }
                return;
        }
    }

    public fj7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public fj7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public fj7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
