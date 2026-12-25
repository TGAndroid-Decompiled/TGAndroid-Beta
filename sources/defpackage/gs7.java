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
public final class gs7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public gs7(dz dzVar, int i, int[] iArr, int[] iArr2) {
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
                qs7 qs7Var = (qs7) this.c;
                int i3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (qh7.m4(message)) {
                        i3 = 5;
                    } else if (qh7.p5(message)) {
                        i3 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = qs7Var.b;
                    if (i3 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + qh7.E0(message)).stepThis().dispose();
                        return;
                    } else if (i3 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + qh7.L1(qs7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i3 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + qh7.E0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + qh7.E0(message)).stepThis().dispose();
                        qs7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + qh7.E0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    qs7Var.p(e, true);
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.c;
                h01[] h01VarArr = (h01[]) this.d;
                String str = cq7.w1(i4).r4.o3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                k31.u(context, str);
                h01VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((xl7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i5 = this.b;
                HashMap hashMap = new HashMap(oVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.y0[0].c.y);
                oVar.a1 = null;
                Utilities.g.b(new pk7(oVar, arrayList, hashMap, (String) this.d, i5, (byte) 4));
                return;
            case 4:
                int i6 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                cq7.w1(i6).p4(tL_chatInviteJoinResultWebView.users, false);
                zs0.b(i6).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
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
                r28[] r28VarArr = (r28[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (r28VarArr[0] != null) {
                    v28.f(i8).n(r28VarArr[0], 62);
                    r28VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                p71 p71Var = (p71) this.c;
                p71Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                v28.f(p71Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i9 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                t6d.g(LaunchActivity.N1, i9, tL_inputGroupCallSlug, false, null, null);
                ((h01[]) this.d)[0].dismiss();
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
                ((wx1) this.c).E0.C0(0, i10, null);
                if (!cn.I3(g10Var)) {
                    g10Var.clearFocus();
                    g10Var.requestFocus();
                }
                cn.h3(new nr1(g10Var, (byte) 0), 100L);
                return;
            case 13:
                int i11 = this.b;
                qh7 messageObject = ((do1) this.d).getMessageObject();
                wx1 wx1Var = ((yv1) this.c).a.U;
                int i1 = messageObject.i1();
                if (qh7.E0(messageObject.k) == wx1Var.h7) {
                    i = 1;
                } else {
                    i = 0;
                }
                wx1Var.l(i11, i1, true, i, true, 0);
                return;
            case 14:
                s52 s52Var = (s52) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    s52Var.Q = tL_webViewResultUrl.query_id;
                    s52Var.M.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    cn.g3(s52Var.k0);
                    return;
                }
                return;
            case 15:
                ycd.Y0(this.b, (z6c) this.d, ((r72) this.c).getContext());
                return;
            case 16:
                ta2 ta2Var = (ta2) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                ta2Var.n0 = 0;
                ta2Var.m0 = i13;
                if (view instanceof w3c) {
                    ta2Var.i0((w3c) view, true);
                    return;
                } else {
                    ta2Var.N.g(ta2Var.X0);
                    return;
                }
            case 17:
                tc2 tc2Var = (tc2) this.c;
                co coVar = (co) this.d;
                int i14 = this.b;
                Editable text = tc2Var.h.getText();
                int spanStart = text.getSpanStart(coVar);
                int spanEnd = text.getSpanEnd(coVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    tc2Var.h.getText().delete(spanStart, spanEnd);
                    qc2 qc2Var = tc2Var.h;
                    qc2Var.setSelection(Math.min(i14 - i15, qc2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                eq3 eq3Var = ((gp3) this.c).n0;
                ArrayList arrayList2 = eq3Var.W1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    eq3Var.W1.add(i16, dialog);
                    eq3Var.i0[0].b(true);
                    return;
                }
                return;
            case 19:
                cq3 cq3Var = (cq3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                dq3 dq3Var = cq3Var.h;
                eq3 eq3Var2 = cq3Var.i;
                eq3Var2.X1 = true;
                eq3Var2.getMessagesController().b(0, i17, dialog2.id);
                eq3Var2.X1 = false;
                ArrayList Y0 = eq3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList Y02 = eq3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        eq3Var2.c5(true, true);
                        dq3Var.y.D();
                        dq3Var.b(true);
                        eq3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            eq3Var2.c5(true, true);
                            dq3Var.b(true);
                            eq3Var2.P2();
                            return;
                        }
                        if (!eq3Var2.W1.isEmpty()) {
                            eq3Var2.W1.remove(0);
                        }
                        dq3Var.y.D();
                        dq3Var.b(true);
                        return;
                    }
                    return;
                }
                dq3Var.b(false);
                return;
            case 20:
                lea leaVar = (lea) this.c;
                int i18 = this.b;
                String str2 = (String) this.d;
                int i19 = leaVar.w0;
                leaVar.r = null;
                if (i18 == leaVar.h0) {
                    if (leaVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(leaVar.n, true);
                    }
                    TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
                    tLMethod_channels_searchPosts.flags |= 1;
                    tLMethod_channels_searchPosts.hashtag = str2;
                    tLMethod_channels_searchPosts.limit = 3;
                    tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    leaVar.n = ConnectionsManager.getInstance(i19).sendRequest(tLMethod_channels_searchPosts, new no7(leaVar, i18, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i20 = this.b;
                int[] iArr2 = (int[]) this.c;
                fu3 fu3Var = (fu3) this.d;
                v28 f = v28.f(i20);
                int length = iArr2.length;
                while (i2 < length) {
                    f.n(fu3Var, iArr2[i2]);
                    i2++;
                }
                return;
            case 22:
                gx3 gx3Var = (gx3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = gx3Var.K;
                TLRPC.Document I0 = ((qh7) this.d).I0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document I02 = ((qh7) arrayList3.get(i22)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i22);
                        gx3Var.getNotificationCenter().k(314, new Object[0]);
                        if (i21 == 0) {
                            v28.e().k(302, 1, uo6.a0("MessageNotFound", null, 2131748191, new Object[0]));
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
                jv6 jv6Var = (jv6) this.d;
                int i23 = this.b;
                e eVar = ((c54) this.c).T2.l1;
                if (eVar instanceof wx1) {
                    wx1 wx1Var2 = (wx1) eVar;
                    wx1Var2.o6();
                    undoView = wx1Var2.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (jv6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(jv6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                k84 k84Var = (k84) this.c;
                ef[] efVarArr = (ef[]) this.d;
                int i24 = this.b;
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.setOnCancelListener(new bw0(k84Var, i24, (byte) 5));
                    efVarArr[0].show();
                    return;
                }
                return;
            case 25:
                xg xgVar = (xg) this.c;
                int i25 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((xi4) xgVar.c).a(xgVar.b, i25, (ArrayList) xgVar.d);
                if (i25 != -4 && i25 < 0) {
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        Runnable runnable = (Runnable) si4.g.remove(Long.valueOf(((vi4) obj).c));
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
                eVar2.getConnectionsManager().sendRequest(tLMethod_chatlists_getLeaveChatlistSuggestions, new no7(eVar2, i26, (cxc) this.d, (byte) 7));
                return;
            default:
                ((View) this.d).postOnAnimation(new l53((i84) this.c, this.b, (byte) 10));
                return;
        }
    }

    public gs7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public gs7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public gs7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
