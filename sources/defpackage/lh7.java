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
public final class lh7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public lh7(dx dxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = dxVar;
        this.b = i;
        this.d = iArr2;
    }

    @Override
    public final void run() {
        int i;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                uh7 uh7Var = (uh7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (a77.a4(message)) {
                        i2 = 5;
                    } else if (a77.c5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = uh7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + a77.B0(message)).stepThis().dispose();
                        return;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + a77.H1(uh7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + a77.B0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + a77.B0(message)).stepThis().dispose();
                        uh7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + a77.B0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    uh7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                nx0[] nx0VarArr = (nx0[]) this.d;
                String str = ef7.s1(i3).l4.i3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                n01.u(context, str);
                nx0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((xb7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.c(new u97(oVar, arrayList, hashMap, (String) this.d, i4, (byte) 4));
                return;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                ef7.s1(i5).j4(tL_chatInviteJoinResultWebView.users, false);
                bq0.b(i5).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                vt vtVar = (vt) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == vtVar) {
                    oVar2.O0 = null;
                    return;
                }
                return;
            case 6:
                dx dxVar = (dx) this.c;
                dxVar.L = this.b;
                dxVar.K = (int[]) this.d;
                dxVar.N.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i7 = this.b;
                hq7[] hq7VarArr = (hq7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i7).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (hq7VarArr[0] != null) {
                    lq7.f(i7).n(hq7VarArr[0], 60);
                    hq7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                s41 s41Var = (s41) this.c;
                s41Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                lq7.f(s41Var.a).k(126, new Object[0]);
                return;
            case 9:
                int i8 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                yoc.g(LaunchActivity.H1, i8, tL_inputGroupCallSlug, false, null, null);
                ((nx0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i9 = this.b;
                py pyVar = (py) this.d;
                ((cv1) this.c).A0.z0(0, i9, null);
                if (!hl.F3(pyVar)) {
                    pyVar.clearFocus();
                    pyVar.requestFocus();
                }
                hl.e3(new no1(pyVar, (byte) 0), 100L);
                return;
            case 13:
                int i10 = this.b;
                a77 messageObject = ((fl1) this.d).getMessageObject();
                cv1 cv1Var = ((gt1) this.c).a.R;
                int e1 = messageObject.e1();
                if (a77.B0(messageObject.k) == cv1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                cv1Var.I(i10, e1, i, 0, true, true);
                return;
            case 14:
                o22 o22Var = (o22) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i11 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    o22Var.y = tL_webViewResultUrl.query_id;
                    o22Var.n.q(i11, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    hl.d3(o22Var.V);
                    return;
                }
                return;
            case 15:
                zuc.N0(this.b, (trb) this.d, ((m42) this.c).getContext());
                return;
            case 16:
                h72 h72Var = (h72) this.c;
                int i12 = this.b;
                View view = (View) this.d;
                h72Var.W = 0;
                h72Var.V = i12;
                if (view instanceof pob) {
                    h72Var.T((pob) view, true);
                    return;
                } else {
                    h72Var.r.g(h72Var.J0);
                    return;
                }
            case 17:
                a92 a92Var = (a92) this.c;
                hm hmVar = (hm) this.d;
                int i13 = this.b;
                Editable text = a92Var.h.getText();
                int spanStart = text.getSpanStart(hmVar);
                int spanEnd = text.getSpanEnd(hmVar);
                int i14 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    a92Var.h.getText().delete(spanStart, spanEnd);
                    x82 x82Var = a92Var.h;
                    x82Var.setSelection(Math.min(i13 - i14, x82Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i15 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                gk3 gk3Var = ((hj3) this.c).k0;
                ArrayList arrayList2 = gk3Var.T1;
                if (arrayList2 != null && i15 >= 0 && i15 < arrayList2.size()) {
                    gk3Var.T1.add(i15, dialog);
                    gk3Var.f0[0].b(true);
                    return;
                }
                return;
            case 19:
                ek3 ek3Var = (ek3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i16 = this.b;
                fk3 fk3Var = ek3Var.h;
                gk3 gk3Var2 = ek3Var.i;
                gk3Var2.U1 = true;
                gk3Var2.getMessagesController().b(0, i16, dialog2.id);
                gk3Var2.U1 = false;
                ArrayList W0 = gk3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = gk3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        gk3Var2.T4(true, true);
                        fk3Var.y.D();
                        fk3Var.b(true);
                        gk3Var2.H2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            gk3Var2.T4(true, true);
                            fk3Var.b(true);
                            gk3Var2.H2();
                            return;
                        }
                        if (!gk3Var2.T1.isEmpty()) {
                            gk3Var2.T1.remove(0);
                        }
                        fk3Var.y.D();
                        fk3Var.b(true);
                        return;
                    }
                    return;
                }
                fk3Var.b(false);
                return;
            case 20:
                z0a z0aVar = (z0a) this.c;
                int i17 = this.b;
                String str2 = (String) this.d;
                int i18 = z0aVar.t0;
                z0aVar.r = null;
                if (i17 == z0aVar.e0) {
                    if (z0aVar.n >= 0) {
                        ConnectionsManager.getInstance(i18).cancelRequest(z0aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    z0aVar.n = ConnectionsManager.getInstance(i18).sendRequest(tL_channels_searchPosts, new rd7(z0aVar, i17, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i19 = this.b;
                int[] iArr2 = (int[]) this.c;
                bo3 bo3Var = (bo3) this.d;
                lq7 f = lq7.f(i19);
                for (int i20 : iArr2) {
                    f.n(bo3Var, i20);
                }
                return;
            case 22:
                yq3 yq3Var = (yq3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = yq3Var.H;
                TLRPC.Document F0 = ((a77) this.d).F0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document F02 = ((a77) arrayList3.get(i22)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i22);
                        yq3Var.getNotificationCenter().k(308, new Object[0]);
                        if (i21 == 0) {
                            lq7.e().k(296, 1, xd6.a0("MessageNotFound", null, 2131748298, new Object[0]));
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
                ik6 ik6Var = (ik6) this.d;
                int i23 = this.b;
                e eVar = ((my3) this.c).U2.m1;
                if (eVar instanceof cv1) {
                    cv1 cv1Var2 = (cv1) eVar;
                    cv1Var2.h6();
                    undoView = cv1Var2.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (ik6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) ik6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(ik6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                x14 x14Var = (x14) this.c;
                id[] idVarArr = (id[]) this.d;
                int i24 = this.b;
                id idVar = idVarArr[0];
                if (idVar != null) {
                    idVar.setOnCancelListener(new gt0(x14Var, i24, (byte) 5));
                    idVarArr[0].show();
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
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new rd7(eVar2, i25, (ngc) this.d, (byte) 7));
                return;
            case 28:
                ((View) this.d).postOnAnimation(new tl3((v14) this.c, this.b, (byte) 9));
                return;
            default:
                int i26 = this.b;
                u55 u55Var = ((t55) this.c).c;
                if (u55Var.c((f3d) this.d, i26)) {
                    u55Var.f("invalid streaming JSON");
                    return;
                }
                return;
        }
    }

    public lh7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public lh7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public lh7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
