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
public final class um7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public um7(ay ayVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = ayVar;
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
                en7 en7Var = (en7) this.c;
                int i3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (fc7.k4(message)) {
                        i3 = 5;
                    } else if (fc7.n5(message)) {
                        i3 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = en7Var.b;
                    if (i3 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + fc7.E0(message)).stepThis().dispose();
                        return;
                    } else if (i3 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + fc7.L1(en7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i3 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + fc7.E0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + fc7.E0(message)).stepThis().dispose();
                        en7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + fc7.E0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    en7Var.p(e, true);
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.c;
                ry0[] ry0VarArr = (ry0[]) this.d;
                String str = pk7.u1(i4).n4.o3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                s11.u(context, str);
                ry0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((og7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i5 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new ef7(oVar, arrayList, hashMap, (String) this.d, i5, (byte) 4));
                return;
            case 4:
                int i6 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                pk7.u1(i6).m4(tL_chatInviteJoinResultWebView.users, false);
                ir0.b(i6).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i7 = this.b;
                su suVar = (su) this.d;
                if (oVar2.J0 == i7 && oVar2.H0 != 0) {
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
                int i8 = this.b;
                tw7[] tw7VarArr = (tw7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (tw7VarArr[0] != null) {
                    xw7.f(i8).n(tw7VarArr[0], 62);
                    tw7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                x51 x51Var = (x51) this.c;
                x51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                xw7.f(x51Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i9 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                syc.g(LaunchActivity.L1, i9, tL_inputGroupCallSlug, false, null, null);
                ((ry0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i10 = this.b;
                b00 b00Var = (b00) this.d;
                ((zv1) this.c).B0.C0(0, i10, null);
                if (!bm.I3(b00Var)) {
                    b00Var.clearFocus();
                    b00Var.requestFocus();
                }
                bm.h3(new rp1(b00Var, (byte) 0), 100L);
                return;
            case 13:
                int i11 = this.b;
                fc7 messageObject = ((im1) this.d).getMessageObject();
                zv1 zv1Var = ((du1) this.c).a.R;
                int i1 = messageObject.i1();
                if (fc7.E0(messageObject.k) == zv1Var.e7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zv1Var.k(i11, i1, true, i, true, 0);
                return;
            case 14:
                p32 p32Var = (p32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    p32Var.N = tL_webViewResultUrl.query_id;
                    p32Var.J.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    bm.g3(p32Var.h0);
                    return;
                }
                return;
            case 15:
                s4d.P0(this.b, (k0c) this.d, ((o52) this.c).getContext());
                return;
            case 16:
                q82 q82Var = (q82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                q82Var.k0 = 0;
                q82Var.j0 = i13;
                if (view instanceof gxb) {
                    q82Var.i0((gxb) view, true);
                    return;
                } else {
                    q82Var.K.g(q82Var.U0);
                    return;
                }
            case 17:
                qa2 qa2Var = (qa2) this.c;
                bn bnVar = (bn) this.d;
                int i14 = this.b;
                Editable text = qa2Var.h.getText();
                int spanStart = text.getSpanStart(bnVar);
                int spanEnd = text.getSpanEnd(bnVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    qa2Var.h.getText().delete(spanStart, spanEnd);
                    na2 na2Var = qa2Var.h;
                    na2Var.setSelection(Math.min(i14 - i15, na2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                om3 om3Var = ((pl3) this.c).k0;
                ArrayList arrayList2 = om3Var.T1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    om3Var.T1.add(i16, dialog);
                    om3Var.f0[0].b(true);
                    return;
                }
                return;
            case 19:
                mm3 mm3Var = (mm3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                nm3 nm3Var = mm3Var.h;
                om3 om3Var2 = mm3Var.i;
                om3Var2.U1 = true;
                om3Var2.getMessagesController().b(0, i17, dialog2.id);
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
                mo3 mo3Var = (mo3) this.c;
                int i18 = this.b;
                String str2 = (String) this.d;
                int i19 = mo3Var.t0;
                mo3Var.r = null;
                if (i18 == mo3Var.e0) {
                    if (mo3Var.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(mo3Var.n, true);
                    }
                    TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
                    tLMethod_channels_searchPosts.flags |= 1;
                    tLMethod_channels_searchPosts.hashtag = str2;
                    tLMethod_channels_searchPosts.limit = 3;
                    tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    mo3Var.n = ConnectionsManager.getInstance(i19).sendRequest(tLMethod_channels_searchPosts, new aj7(mo3Var, i18, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i20 = this.b;
                int[] iArr2 = (int[]) this.c;
                pq3 pq3Var = (pq3) this.d;
                xw7 f = xw7.f(i20);
                int length = iArr2.length;
                while (i2 < length) {
                    f.n(pq3Var, iArr2[i2]);
                    i2++;
                }
                return;
            case 22:
                ot3 ot3Var = (ot3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = ot3Var.H;
                TLRPC.Document I0 = ((fc7) this.d).I0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document I02 = ((fc7) arrayList3.get(i22)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i22);
                        ot3Var.getNotificationCenter().k(313, new Object[0]);
                        if (i21 == 0) {
                            xw7.e().k(301, 1, wi6.a0("MessageNotFound", null, 2131748221, new Object[0]));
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
                kp6 kp6Var = (kp6) this.d;
                int i23 = this.b;
                e eVar = ((b14) this.c).Q2.i1;
                if (eVar instanceof zv1) {
                    zv1 zv1Var2 = (zv1) eVar;
                    zv1Var2.h6();
                    undoView = zv1Var2.O3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (kp6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) kp6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(kp6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                k44 k44Var = (k44) this.c;
                de[] deVarArr = (de[]) this.d;
                int i24 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new lu0(k44Var, i24, (byte) 5));
                    deVarArr[0].show();
                    return;
                }
                return;
            case 25:
                wf wfVar = (wf) this.c;
                int i25 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((ge4) wfVar.c).a(wfVar.b, i25, (ArrayList) wfVar.d);
                if (i25 != -4 && i25 < 0) {
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        Runnable runnable = (Runnable) be4.g.remove(Long.valueOf(((ee4) obj).c));
                        if (runnable != null) {
                            bm.g3(runnable);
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
                eVar2.getConnectionsManager().sendRequest(tLMethod_chatlists_getLeaveChatlistSuggestions, new aj7(eVar2, i26, (cqc) this.d, (byte) 7));
                return;
            default:
                ((View) this.d).postOnAnimation(new d33((i44) this.c, this.b, (byte) 10));
                return;
        }
    }

    public um7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public um7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public um7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
