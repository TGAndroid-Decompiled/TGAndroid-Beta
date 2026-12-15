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
public final class pl7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public pl7(ay ayVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = ayVar;
        this.b = i;
        this.d = iArr2;
    }

    @Override
    public final void run() {
        int i;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                zl7 zl7Var = (zl7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (ab7.c4(message)) {
                        i2 = 5;
                    } else if (ab7.f5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = zl7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + ab7.B0(message)).stepThis().dispose();
                        return;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + ab7.I1(zl7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + ab7.B0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + ab7.B0(message)).stepThis().dispose();
                        zl7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + ab7.B0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    zl7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                vy0[] vy0VarArr = (vy0[]) this.d;
                String str = lj7.s1(i3).n4.i3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                v11.u(context, str);
                vy0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((bg7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new ae7(oVar, arrayList, hashMap, (String) this.d, i4, (byte) 4));
                return;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                lj7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(i5).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                su suVar = (su) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == suVar) {
                    oVar2.O0 = null;
                    return;
                }
                return;
            case 6:
                ay ayVar = (ay) this.c;
                ayVar.L = this.b;
                ayVar.K = (int[]) this.d;
                ayVar.N.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i7 = this.b;
                nv7[] nv7VarArr = (nv7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i7).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (nv7VarArr[0] != null) {
                    rv7.f(i7).n(nv7VarArr[0], 62);
                    nv7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                a61 a61Var = (a61) this.c;
                a61Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                rv7.f(a61Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i8 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                hvc.g(LaunchActivity.I1, i8, tL_inputGroupCallSlug, false, null, null);
                ((vy0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i9 = this.b;
                a00 a00Var = (a00) this.d;
                ((gw1) this.c).A0.B0(0, i9, null);
                if (!bm.H3(a00Var)) {
                    a00Var.clearFocus();
                    a00Var.requestFocus();
                }
                bm.g3(new vp1(a00Var, (byte) 0), 100L);
                return;
            case 13:
                int i10 = this.b;
                ab7 messageObject = ((lm1) this.d).getMessageObject();
                gw1 gw1Var = ((ku1) this.c).a.R;
                int f1 = messageObject.f1();
                if (ab7.B0(messageObject.k) == gw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                gw1Var.k(i10, f1, true, i, true, 0);
                return;
            case 14:
                w32 w32Var = (w32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i11 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    w32Var.N = tL_webViewResultUrl.query_id;
                    w32Var.J.q(i11, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    bm.f3(w32Var.h0);
                    return;
                }
                return;
            case 15:
                i1d.P0(this.b, (yxb) this.d, ((u52) this.c).getContext());
                return;
            case 16:
                v82 v82Var = (v82) this.c;
                int i12 = this.b;
                View view = (View) this.d;
                v82Var.k0 = 0;
                v82Var.j0 = i12;
                if (view instanceof wub) {
                    v82Var.j0((wub) view, true);
                    return;
                } else {
                    v82Var.K.g(v82Var.U0);
                    return;
                }
            case 17:
                ra2 ra2Var = (ra2) this.c;
                bn bnVar = (bn) this.d;
                int i13 = this.b;
                Editable text = ra2Var.h.getText();
                int spanStart = text.getSpanStart(bnVar);
                int spanEnd = text.getSpanEnd(bnVar);
                int i14 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ra2Var.h.getText().delete(spanStart, spanEnd);
                    oa2 oa2Var = ra2Var.h;
                    oa2Var.setSelection(Math.min(i13 - i14, oa2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i15 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                om3 om3Var = ((ql3) this.c).k0;
                ArrayList arrayList2 = om3Var.T1;
                if (arrayList2 != null && i15 >= 0 && i15 < arrayList2.size()) {
                    om3Var.T1.add(i15, dialog);
                    om3Var.f0[0].b(true);
                    return;
                }
                return;
            case 19:
                mm3 mm3Var = (mm3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i16 = this.b;
                nm3 nm3Var = mm3Var.h;
                om3 om3Var2 = mm3Var.i;
                om3Var2.U1 = true;
                om3Var2.getMessagesController().b(0, i16, dialog2.id);
                om3Var2.U1 = false;
                ArrayList W0 = om3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = om3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        om3Var2.V4(true, true);
                        nm3Var.y.D();
                        nm3Var.b(true);
                        om3Var2.I2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            om3Var2.V4(true, true);
                            nm3Var.b(true);
                            om3Var2.I2();
                            return;
                        }
                        if (!om3Var2.T1.isEmpty()) {
                            om3Var2.T1.remove(0);
                        }
                        nm3Var.y.D();
                        nm3Var.b(true);
                        return;
                    }
                    return;
                }
                nm3Var.b(false);
                return;
            case 20:
                c6a c6aVar = (c6a) this.c;
                int i17 = this.b;
                String str2 = (String) this.d;
                int i18 = c6aVar.t0;
                c6aVar.r = null;
                if (i17 == c6aVar.e0) {
                    if (c6aVar.n >= 0) {
                        ConnectionsManager.getInstance(i18).cancelRequest(c6aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    c6aVar.n = ConnectionsManager.getInstance(i18).sendRequest(tL_channels_searchPosts, new wh7(c6aVar, i17, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i19 = this.b;
                int[] iArr2 = (int[]) this.c;
                lq3 lq3Var = (lq3) this.d;
                rv7 f = rv7.f(i19);
                for (int i20 : iArr2) {
                    f.n(lq3Var, i20);
                }
                return;
            case 22:
                kt3 kt3Var = (kt3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = kt3Var.H;
                TLRPC.Document F0 = ((ab7) this.d).F0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document F02 = ((ab7) arrayList3.get(i22)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i22);
                        kt3Var.getNotificationCenter().k(310, new Object[0]);
                        if (i21 == 0) {
                            rv7.e().k(298, 1, hi6.a0("MessageNotFound", null, 2131748270, new Object[0]));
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
                to6 to6Var = (to6) this.d;
                int i23 = this.b;
                e eVar = ((a14) this.c).Q2.i1;
                if (eVar instanceof gw1) {
                    gw1 gw1Var2 = (gw1) eVar;
                    gw1Var2.h6();
                    undoView = gw1Var2.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (to6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) to6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(to6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                l44 l44Var = (l44) this.c;
                de[] deVarArr = (de[]) this.d;
                int i24 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new pu0(l44Var, i24, (byte) 5));
                    deVarArr[0].show();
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
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new wh7(eVar2, i25, (xmc) this.d, (byte) 7));
                return;
            case 28:
                ((View) this.d).postOnAnimation(new f33((j44) this.c, this.b, (byte) 11));
                return;
            default:
                int i26 = this.b;
                y95 y95Var = ((x95) this.c).c;
                if (y95Var.c((t9d) this.d, i26)) {
                    y95Var.f("invalid streaming JSON");
                    return;
                }
                return;
        }
    }

    public pl7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public pl7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public pl7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
