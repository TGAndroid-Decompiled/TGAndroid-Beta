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
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.tlgen.TLMethod_chatlists_getLeaveChatlistSuggestions;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.o;
public final class us7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public us7(dz dzVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = dzVar;
        this.b = i;
        this.d = iArr2;
    }

    @Override
    public final void run() {
        int i;
        UndoView undoView = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                et7 et7Var = (et7) this.c;
                int i3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (fi7.m4(message)) {
                        i3 = 5;
                    } else if (fi7.p5(message)) {
                        i3 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = et7Var.b;
                    if (i3 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + fi7.E0(message)).stepThis().dispose();
                        return;
                    } else if (i3 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + fi7.L1(et7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i3 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + fi7.E0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + fi7.E0(message)).stepThis().dispose();
                        et7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + fi7.E0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    et7Var.p(e, true);
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.c;
                i01[] i01VarArr = (i01[]) this.d;
                String str = pq7.v1(i4).r4.o3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                m31.u(context, str);
                i01VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((om7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i5 = this.b;
                HashMap hashMap = new HashMap(oVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.y0[0].c.y);
                oVar.a1 = null;
                Utilities.g.b(new fl7(oVar, arrayList, hashMap, (String) this.d, i5, (byte) 4));
                return;
            case 4:
                int i6 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                pq7.v1(i6).o4(tL_chatInviteJoinResultWebView.users, false);
                at0.b(i6).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i7 = this.b;
                uv uvVar = (uv) this.d;
                if (oVar2.M0 == i7 && oVar2.K0 != 0) {
                    ConnectionsManager.getInstance(oVar2.b0).cancelRequest(oVar2.K0, false);
                    oVar2.K0 = 0;
                }
                if (oVar2.R0 == uvVar) {
                    oVar2.R0 = null;
                    return;
                }
                return;
            case 6:
                dz dzVar = (dz) this.c;
                dzVar.O = this.b;
                dzVar.N = (int[]) this.d;
                dzVar.Q.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i8 = this.b;
                f38[] f38VarArr = (f38[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (f38VarArr[0] != null) {
                    j38.f(i8).n(f38VarArr[0], 62);
                    f38VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                r71 r71Var = (r71) this.c;
                r71Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                j38.f(r71Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i9 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                d8d.g(LaunchActivity.O1, i9, tL_inputGroupCallSlug, false, null, null);
                ((i01[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i10 = this.b;
                g10 g10Var = (g10) this.d;
                ((yx1) this.c).E0.C0(0, i10, null);
                if (!cn.I3(g10Var)) {
                    g10Var.clearFocus();
                    g10Var.requestFocus();
                }
                cn.h3(new pr1(g10Var, (byte) 0), 100L);
                return;
            case 13:
                int i11 = this.b;
                fi7 messageObject = ((fo1) this.d).getMessageObject();
                yx1 yx1Var = ((aw1) this.c).a.U;
                int i1 = messageObject.i1();
                if (fi7.E0(messageObject.k) == yx1Var.h7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yx1Var.l(i11, i1, true, i, true, 0);
                return;
            case 14:
                u52 u52Var = (u52) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    u52Var.Q = tL_webViewResultUrl.query_id;
                    u52Var.M.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    cn.g3(u52Var.k0);
                    return;
                }
                return;
            case 15:
                ied.W0(this.b, (h8c) this.d, ((t72) this.c).getContext());
                return;
            case 16:
                va2 va2Var = (va2) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                va2Var.n0 = 0;
                va2Var.m0 = i13;
                if (view instanceof c5c) {
                    va2Var.i0((c5c) view, true);
                    return;
                } else {
                    va2Var.N.g(va2Var.X0);
                    return;
                }
            case 17:
                vc2 vc2Var = (vc2) this.c;
                co coVar = (co) this.d;
                int i14 = this.b;
                Editable text = vc2Var.h.getText();
                int spanStart = text.getSpanStart(coVar);
                int spanEnd = text.getSpanEnd(coVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    vc2Var.h.getText().delete(spanStart, spanEnd);
                    sc2 sc2Var = vc2Var.h;
                    sc2Var.setSelection(Math.min(i14 - i15, sc2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                gq3 gq3Var = ((ip3) this.c).n0;
                ArrayList arrayList2 = gq3Var.W1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    gq3Var.W1.add(i16, dialog);
                    gq3Var.i0[0].b(true);
                    return;
                }
                return;
            case 19:
                eq3 eq3Var = (eq3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                fq3 fq3Var = eq3Var.h;
                gq3 gq3Var2 = eq3Var.i;
                gq3Var2.X1 = true;
                gq3Var2.getMessagesController().b(0, i17, dialog2.id);
                gq3Var2.X1 = false;
                ArrayList X0 = gq3Var2.getMessagesController().X0(0);
                int indexOf = X0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList X02 = gq3Var2.getMessagesController().X0(1);
                    if (!X02.isEmpty() || indexOf != 1) {
                        gq3Var2.c5(true, true);
                        fq3Var.y.D();
                        fq3Var.b(true);
                        gq3Var2.P2();
                    }
                    if (X02.isEmpty()) {
                        X0.remove(0);
                        if (indexOf == 1) {
                            gq3Var2.c5(true, true);
                            fq3Var.b(true);
                            gq3Var2.P2();
                            return;
                        }
                        if (!gq3Var2.W1.isEmpty()) {
                            gq3Var2.W1.remove(0);
                        }
                        fq3Var.y.D();
                        fq3Var.b(true);
                        return;
                    }
                    return;
                }
                fq3Var.b(false);
                return;
            case 20:
                lfa lfaVar = (lfa) this.c;
                int i18 = this.b;
                String str2 = (String) this.d;
                int i19 = lfaVar.w0;
                lfaVar.r = null;
                if (i18 == lfaVar.h0) {
                    if (lfaVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(lfaVar.n, true);
                    }
                    TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
                    tLMethod_channels_searchPosts.flags |= 1;
                    tLMethod_channels_searchPosts.hashtag = str2;
                    tLMethod_channels_searchPosts.limit = 3;
                    tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    lfaVar.n = ConnectionsManager.getInstance(i19).sendRequest(tLMethod_channels_searchPosts, new ap7(lfaVar, i18, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i20 = this.b;
                int[] iArr2 = (int[]) this.c;
                hu3 hu3Var = (hu3) this.d;
                j38 f = j38.f(i20);
                int length = iArr2.length;
                while (i2 < length) {
                    f.n(hu3Var, iArr2[i2]);
                    i2++;
                }
                return;
            case 22:
                ix3 ix3Var = (ix3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = ix3Var.K;
                TLRPC.Document I0 = ((fi7) this.d).I0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document I02 = ((fi7) arrayList3.get(i22)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i22);
                        ix3Var.getNotificationCenter().k(314, new Object[0]);
                        if (i21 == 0) {
                            j38.e().k(302, 1, xo6.a0("MessageNotFound", null, 2131748188, new Object[0]));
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
                mv6 mv6Var = (mv6) this.d;
                int i23 = this.b;
                e eVar = ((e54) this.c).T2.l1;
                if (eVar instanceof yx1) {
                    yx1 yx1Var2 = (yx1) eVar;
                    yx1Var2.o6();
                    undoView = yx1Var2.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (mv6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) mv6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(mv6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                m84 m84Var = (m84) this.c;
                ef[] efVarArr = (ef[]) this.d;
                int i24 = this.b;
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.setOnCancelListener(new cw0(m84Var, i24, (byte) 5));
                    efVarArr[0].show();
                    return;
                }
                return;
            case 25:
                xg xgVar = (xg) this.c;
                int i25 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((zi4) xgVar.c).a(xgVar.b, i25, (ArrayList) xgVar.d);
                if (i25 != -4 && i25 < 0) {
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        Runnable runnable = (Runnable) ui4.g.remove(Long.valueOf(((xi4) obj).c));
                        if (runnable != null) {
                            cn.g3(runnable);
                        }
                    }
                    return;
                }
                return;
            case 26:
                FfmpegAudioWaveformLoader.b((FfmpegAudioWaveformLoader) this.c, (String) this.d, this.b);
                return;
            case 27:
                FfmpegAudioWaveformLoader.c((FfmpegAudioWaveformLoader) this.c, (short[]) this.d, this.b);
                return;
            case 28:
                int i26 = this.b;
                e eVar2 = (e) this.c;
                TLMethod_chatlists_getLeaveChatlistSuggestions tLMethod_chatlists_getLeaveChatlistSuggestions = new TLMethod_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tLMethod_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tLMethod_chatlists_getLeaveChatlistSuggestions, new ap7(eVar2, i26, (kyc) this.d, (byte) 7));
                return;
            default:
                ((View) this.d).postOnAnimation(new n53((k84) this.c, this.b, (byte) 10));
                return;
        }
    }

    public us7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public us7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public us7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
