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
public final class eh7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public eh7(ey eyVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = eyVar;
        this.b = i;
        this.d = iArr2;
    }

    @Override
    public final void run() {
        int i;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                nh7 nh7Var = (nh7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (s67.a4(message)) {
                        i2 = 5;
                    } else if (s67.c5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = nh7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + s67.B0(message)).stepThis().dispose();
                        return;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + s67.H1(nh7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + s67.B0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + s67.B0(message)).stepThis().dispose();
                        nh7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + s67.B0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    nh7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                my0[] my0VarArr = (my0[]) this.d;
                String str = ye7.t1(i3).m4.h3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                m11.u(context, str);
                my0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((rb7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.c(new o97(oVar, arrayList, hashMap, (String) this.d, i4, (byte) 4));
                return;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                ye7.t1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                br0.b(i5).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                vu vuVar = (vu) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == vuVar) {
                    oVar2.O0 = null;
                    return;
                }
                return;
            case 6:
                ey eyVar = (ey) this.c;
                eyVar.L = this.b;
                eyVar.K = (int[]) this.d;
                eyVar.N.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i7 = this.b;
                kp7[] kp7VarArr = (kp7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i7).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (kp7VarArr[0] != null) {
                    op7.f(i7).n(kp7VarArr[0], 60);
                    kp7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                r51 r51Var = (r51) this.c;
                r51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                op7.f(r51Var.a).k(126, new Object[0]);
                return;
            case 9:
                int i8 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                aoc.g(LaunchActivity.H1, i8, tL_inputGroupCallSlug, false, null, null);
                ((my0[]) this.d)[0].dismiss();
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
                ((zv1) this.c).A0.y0(0, i9, null);
                if (!hm.E3(pzVar)) {
                    pzVar.clearFocus();
                    pzVar.requestFocus();
                }
                hm.d3(new lp1(pzVar, (byte) 0), 100L);
                return;
            case 13:
                int i10 = this.b;
                s67 messageObject = ((dm1) this.d).getMessageObject();
                zv1 zv1Var = ((du1) this.c).a.R;
                int e1 = messageObject.e1();
                if (s67.B0(messageObject.k) == zv1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zv1Var.J(i10, e1, i, 0, true, true);
                return;
            case 14:
                k32 k32Var = (k32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i11 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    k32Var.y = tL_webViewResultUrl.query_id;
                    k32Var.n.q(i11, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    hm.c3(k32Var.V);
                    return;
                }
                return;
            case 15:
                ytc.L0(this.b, (wqb) this.d, ((i52) this.c).getContext());
                return;
            case 16:
                d82 d82Var = (d82) this.c;
                int i12 = this.b;
                View view = (View) this.d;
                d82Var.W = 0;
                d82Var.V = i12;
                if (view instanceof tnb) {
                    d82Var.T((tnb) view, true);
                    return;
                } else {
                    d82Var.r.g(d82Var.J0);
                    return;
                }
            case 17:
                w92 w92Var = (w92) this.c;
                hn hnVar = (hn) this.d;
                int i13 = this.b;
                Editable text = w92Var.h.getText();
                int spanStart = text.getSpanStart(hnVar);
                int spanEnd = text.getSpanEnd(hnVar);
                int i14 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    w92Var.h.getText().delete(spanStart, spanEnd);
                    t92 t92Var = w92Var.h;
                    t92Var.setSelection(Math.min(i13 - i14, t92Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i15 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                bl3 bl3Var = ((ck3) this.c).k0;
                ArrayList arrayList2 = bl3Var.T1;
                if (arrayList2 != null && i15 >= 0 && i15 < arrayList2.size()) {
                    bl3Var.T1.add(i15, dialog);
                    bl3Var.f0[0].b(true);
                    return;
                }
                return;
            case 19:
                zk3 zk3Var = (zk3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i16 = this.b;
                al3 al3Var = zk3Var.h;
                bl3 bl3Var2 = zk3Var.i;
                bl3Var2.U1 = true;
                bl3Var2.getMessagesController().b(0, i16, dialog2.id);
                bl3Var2.U1 = false;
                ArrayList X0 = bl3Var2.getMessagesController().X0(0);
                int indexOf = X0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList X02 = bl3Var2.getMessagesController().X0(1);
                    if (!X02.isEmpty() || indexOf != 1) {
                        bl3Var2.U4(true, true);
                        al3Var.y.D();
                        al3Var.b(true);
                        bl3Var2.I2();
                    }
                    if (X02.isEmpty()) {
                        X0.remove(0);
                        if (indexOf == 1) {
                            bl3Var2.U4(true, true);
                            al3Var.b(true);
                            bl3Var2.I2();
                            return;
                        }
                        if (!bl3Var2.T1.isEmpty()) {
                            bl3Var2.T1.remove(0);
                        }
                        al3Var.y.D();
                        al3Var.b(true);
                        return;
                    }
                    return;
                }
                al3Var.b(false);
                return;
            case 20:
                a0a a0aVar = (a0a) this.c;
                int i17 = this.b;
                String str2 = (String) this.d;
                int i18 = a0aVar.t0;
                a0aVar.r = null;
                if (i17 == a0aVar.e0) {
                    if (a0aVar.n >= 0) {
                        ConnectionsManager.getInstance(i18).cancelRequest(a0aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    a0aVar.n = ConnectionsManager.getInstance(i18).sendRequest(tL_channels_searchPosts, new ld7(a0aVar, i17, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i19 = this.b;
                int[] iArr2 = (int[]) this.c;
                vo3 vo3Var = (vo3) this.d;
                op7 f = op7.f(i19);
                for (int i20 : iArr2) {
                    f.n(vo3Var, i20);
                }
                return;
            case 22:
                sr3 sr3Var = (sr3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = sr3Var.H;
                TLRPC.Document F0 = ((s67) this.d).F0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document F02 = ((s67) arrayList3.get(i22)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i22);
                        sr3Var.getNotificationCenter().k(308, new Object[0]);
                        if (i21 == 0) {
                            op7.e().k(296, 1, nd6.a0("MessageNotFound", null, 2131748274, new Object[0]));
                            return;
                        } else if (i21 == -1) {
                            LaunchActivity.F(2);
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 23:
                zj6 zj6Var = (zj6) this.d;
                int i23 = this.b;
                e eVar = ((fz3) this.c).U2.m1;
                if (eVar instanceof zv1) {
                    zv1 zv1Var2 = (zv1) eVar;
                    zv1Var2.i6();
                    undoView = zv1Var2.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (zj6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) zj6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(zj6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                q24 q24Var = (q24) this.c;
                ie[] ieVarArr = (ie[]) this.d;
                int i24 = this.b;
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new gu0(q24Var, i24, (byte) 5));
                    ieVarArr[0].show();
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
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new ld7(eVar2, i25, (rfc) this.d, (byte) 7));
                return;
            case 28:
                ((View) this.d).postOnAnimation(new om3((o24) this.c, this.b, (byte) 9));
                return;
            default:
                int i26 = this.b;
                m55 m55Var = ((l55) this.c).c;
                if (m55Var.c((y1d) this.d, i26)) {
                    m55Var.f("invalid streaming JSON");
                    return;
                }
                return;
        }
    }

    public eh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public eh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public eh7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
