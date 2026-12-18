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
public final class ir7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ir7(dy dyVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = dyVar;
        this.b = i;
        this.d = iArr2;
    }

    @Override
    public final void run() {
        int i;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                sr7 sr7Var = (sr7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (ug7.f4(message)) {
                        i2 = 5;
                    } else if (ug7.i5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = sr7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + ug7.B0(message)).stepThis().dispose();
                        return;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + ug7.I1(sr7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + ug7.B0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + ug7.B0(message)).stepThis().dispose();
                        sr7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + ug7.B0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    sr7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                jz0[] jz0VarArr = (jz0[]) this.d;
                String str = ep7.s1(i3).q4.j3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                l21.u(context, str);
                jz0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((tl7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.y0[0].c.y);
                oVar.a1 = null;
                Utilities.g.b(new tj7(oVar, arrayList, hashMap, (String) this.d, i4, (byte) 4));
                return;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                ep7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                as0.b(i5).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                uu uuVar = (uu) this.d;
                if (oVar2.M0 == i6 && oVar2.K0 != 0) {
                    ConnectionsManager.getInstance(oVar2.b0).cancelRequest(oVar2.K0, false);
                    oVar2.K0 = 0;
                }
                if (oVar2.R0 == uuVar) {
                    oVar2.R0 = null;
                    return;
                }
                return;
            case 6:
                dy dyVar = (dy) this.c;
                dyVar.O = this.b;
                dyVar.N = (int[]) this.d;
                dyVar.Q.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i7 = this.b;
                r18[] r18VarArr = (r18[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i7).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (r18VarArr[0] != null) {
                    v18.f(i7).n(r18VarArr[0], 62);
                    r18VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                r61 r61Var = (r61) this.c;
                r61Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                v18.f(r61Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i8 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                u5d.g(LaunchActivity.L1, i8, tL_inputGroupCallSlug, false, null, null);
                ((jz0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i9 = this.b;
                g00 g00Var = (g00) this.d;
                ((zw1) this.c).D0.C0(0, i9, null);
                if (!cm.H3(g00Var)) {
                    g00Var.clearFocus();
                    g00Var.requestFocus();
                }
                cm.g3(new rq1(g00Var, (byte) 0), 100L);
                return;
            case 13:
                int i10 = this.b;
                ug7 messageObject = ((hn1) this.d).getMessageObject();
                zw1 zw1Var = ((cv1) this.c).a.U;
                int f1 = messageObject.f1();
                if (ug7.B0(messageObject.k) == zw1Var.g7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zw1Var.l(i10, f1, true, i, true, 0);
                return;
            case 14:
                x42 x42Var = (x42) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i11 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    x42Var.Q = tL_webViewResultUrl.query_id;
                    x42Var.M.q(i11, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    cm.f3(x42Var.k0);
                    return;
                }
                return;
            case 15:
                vbd.W0(this.b, (f6c) this.d, ((w62) this.c).getContext());
                return;
            case 16:
                y92 y92Var = (y92) this.c;
                int i12 = this.b;
                View view = (View) this.d;
                y92Var.n0 = 0;
                y92Var.m0 = i12;
                if (view instanceof b3c) {
                    y92Var.i0((b3c) view, true);
                    return;
                } else {
                    y92Var.N.g(y92Var.X0);
                    return;
                }
            case 17:
                ub2 ub2Var = (ub2) this.c;
                cn cnVar = (cn) this.d;
                int i13 = this.b;
                Editable text = ub2Var.h.getText();
                int spanStart = text.getSpanStart(cnVar);
                int spanEnd = text.getSpanEnd(cnVar);
                int i14 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ub2Var.h.getText().delete(spanStart, spanEnd);
                    rb2 rb2Var = ub2Var.h;
                    rb2Var.setSelection(Math.min(i13 - i14, rb2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i15 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                bp3 bp3Var = ((do3) this.c).n0;
                ArrayList arrayList2 = bp3Var.W1;
                if (arrayList2 != null && i15 >= 0 && i15 < arrayList2.size()) {
                    bp3Var.W1.add(i15, dialog);
                    bp3Var.i0[0].b(true);
                    return;
                }
                return;
            case 19:
                zo3 zo3Var = (zo3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i16 = this.b;
                ap3 ap3Var = zo3Var.h;
                bp3 bp3Var2 = zo3Var.i;
                bp3Var2.X1 = true;
                bp3Var2.getMessagesController().b(0, i16, dialog2.id);
                bp3Var2.X1 = false;
                ArrayList W0 = bp3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = bp3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        bp3Var2.c5(true, true);
                        ap3Var.y.D();
                        ap3Var.b(true);
                        bp3Var2.P2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            bp3Var2.c5(true, true);
                            ap3Var.b(true);
                            bp3Var2.P2();
                            return;
                        }
                        if (!bp3Var2.W1.isEmpty()) {
                            bp3Var2.W1.remove(0);
                        }
                        ap3Var.y.D();
                        ap3Var.b(true);
                        return;
                    }
                    return;
                }
                ap3Var.b(false);
                return;
            case 20:
                ar3 ar3Var = (ar3) this.c;
                int i17 = this.b;
                String str2 = (String) this.d;
                int i18 = ar3Var.w0;
                ar3Var.r = null;
                if (i17 == ar3Var.h0) {
                    if (ar3Var.n >= 0) {
                        ConnectionsManager.getInstance(i18).cancelRequest(ar3Var.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    ar3Var.n = ConnectionsManager.getInstance(i18).sendRequest(tL_channels_searchPosts, new qn7(ar3Var, i17, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i19 = this.b;
                int[] iArr2 = (int[]) this.c;
                at3 at3Var = (at3) this.d;
                v18 f = v18.f(i19);
                for (int i20 : iArr2) {
                    f.n(at3Var, i20);
                }
                return;
            case 22:
                bw3 bw3Var = (bw3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = bw3Var.K;
                TLRPC.Document F0 = ((ug7) this.d).F0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document F02 = ((ug7) arrayList3.get(i22)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i22);
                        bw3Var.getNotificationCenter().k(310, new Object[0]);
                        if (i21 == 0) {
                            v18.e().k(298, 1, on6.a0("MessageNotFound", null, 2131748234, new Object[0]));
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
                cu6 cu6Var = (cu6) this.d;
                int i23 = this.b;
                e eVar = ((x34) this.c).T2.l1;
                if (eVar instanceof zw1) {
                    zw1 zw1Var2 = (zw1) eVar;
                    zw1Var2.o6();
                    undoView = zw1Var2.Q3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (cu6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) cu6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(cu6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                f74 f74Var = (f74) this.c;
                ee[] eeVarArr = (ee[]) this.d;
                int i24 = this.b;
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new dv0(f74Var, i24, (byte) 5));
                    eeVarArr[0].show();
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
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new qn7(eVar2, i25, (yvc) this.d, (byte) 7));
                return;
            case 28:
                ((View) this.d).postOnAnimation(new k43((d74) this.c, this.b, (byte) 11));
                return;
            default:
                int i26 = this.b;
                pe5 pe5Var = ((oe5) this.c).c;
                if (pe5Var.c((ekd) this.d, i26)) {
                    pe5Var.f("invalid streaming JSON");
                    return;
                }
                return;
        }
    }

    public ir7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public ir7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ir7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
