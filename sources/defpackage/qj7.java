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
public final class qj7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public qj7(qx qxVar, int i, int[] iArr, int[] iArr2) {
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
                ak7 ak7Var = (ak7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (e97.b4(message)) {
                        i2 = 5;
                    } else if (e97.d5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = ak7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + e97.B0(message)).stepThis().dispose();
                        return;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + e97.I1(ak7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + e97.B0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + e97.B0(message)).stepThis().dispose();
                        ak7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + e97.B0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    ak7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                ly0[] ly0VarArr = (ly0[]) this.d;
                String str = kh7.s1(i3).n4.k3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                l11.u(context, str);
                ly0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((ed7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new zb7(oVar, arrayList, hashMap, (String) this.d, i4, (byte) 4));
                return;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                kh7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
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
                nt7[] nt7VarArr = (nt7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i7).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (nt7VarArr[0] != null) {
                    rt7.f(i7).n(nt7VarArr[0], 62);
                    nt7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                q51 q51Var = (q51) this.c;
                q51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                rt7.f(q51Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i8 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                psc.g(LaunchActivity.H1, i8, tL_inputGroupCallSlug, false, null, null);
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
                ((bw1) this.c).A0.A0(0, i9, null);
                if (!pl.G3(pzVar)) {
                    pzVar.clearFocus();
                    pzVar.requestFocus();
                }
                pl.f3(new op1(pzVar, (byte) 0), 100L);
                return;
            case 13:
                int i10 = this.b;
                e97 messageObject = ((em1) this.d).getMessageObject();
                bw1 bw1Var = ((fu1) this.c).a.R;
                int f1 = messageObject.f1();
                if (e97.B0(messageObject.k) == bw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                bw1Var.k(i10, f1, true, i, true, 0);
                return;
            case 14:
                r32 r32Var = (r32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i11 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    r32Var.N = tL_webViewResultUrl.query_id;
                    r32Var.J.q(i11, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    pl.e3(r32Var.h0);
                    return;
                }
                return;
            case 15:
                pyc.O0(this.b, (hvb) this.d, ((p52) this.c).getContext());
                return;
            case 16:
                o82 o82Var = (o82) this.c;
                int i12 = this.b;
                View view = (View) this.d;
                o82Var.k0 = 0;
                o82Var.j0 = i12;
                if (view instanceof dsb) {
                    o82Var.i0((dsb) view, true);
                    return;
                } else {
                    o82Var.K.g(o82Var.U0);
                    return;
                }
            case 17:
                ha2 ha2Var = (ha2) this.c;
                pm pmVar = (pm) this.d;
                int i13 = this.b;
                Editable text = ha2Var.h.getText();
                int spanStart = text.getSpanStart(pmVar);
                int spanEnd = text.getSpanEnd(pmVar);
                int i14 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ha2Var.h.getText().delete(spanStart, spanEnd);
                    ea2 ea2Var = ha2Var.h;
                    ea2Var.setSelection(Math.min(i13 - i14, ea2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i15 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                rl3 rl3Var = ((tk3) this.c).k0;
                ArrayList arrayList2 = rl3Var.T1;
                if (arrayList2 != null && i15 >= 0 && i15 < arrayList2.size()) {
                    rl3Var.T1.add(i15, dialog);
                    rl3Var.f0[0].b(true);
                    return;
                }
                return;
            case 19:
                pl3 pl3Var = (pl3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i16 = this.b;
                ql3 ql3Var = pl3Var.h;
                rl3 rl3Var2 = pl3Var.i;
                rl3Var2.U1 = true;
                rl3Var2.getMessagesController().b(0, i16, dialog2.id);
                rl3Var2.U1 = false;
                ArrayList W0 = rl3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = rl3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        rl3Var2.U4(true, true);
                        ql3Var.y.D();
                        ql3Var.b(true);
                        rl3Var2.I2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            rl3Var2.U4(true, true);
                            ql3Var.b(true);
                            rl3Var2.I2();
                            return;
                        }
                        if (!rl3Var2.T1.isEmpty()) {
                            rl3Var2.T1.remove(0);
                        }
                        ql3Var.y.D();
                        ql3Var.b(true);
                        return;
                    }
                    return;
                }
                ql3Var.b(false);
                return;
            case 20:
                z3a z3aVar = (z3a) this.c;
                int i17 = this.b;
                String str2 = (String) this.d;
                int i18 = z3aVar.t0;
                z3aVar.r = null;
                if (i17 == z3aVar.e0) {
                    if (z3aVar.n >= 0) {
                        ConnectionsManager.getInstance(i18).cancelRequest(z3aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    z3aVar.n = ConnectionsManager.getInstance(i18).sendRequest(tL_channels_searchPosts, new vf7(z3aVar, i17, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i19 = this.b;
                int[] iArr2 = (int[]) this.c;
                pp3 pp3Var = (pp3) this.d;
                rt7 f = rt7.f(i19);
                for (int i20 : iArr2) {
                    f.n(pp3Var, i20);
                }
                return;
            case 22:
                os3 os3Var = (os3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = os3Var.H;
                TLRPC.Document F0 = ((e97) this.d).F0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document F02 = ((e97) arrayList3.get(i22)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i22);
                        os3Var.getNotificationCenter().k(310, new Object[0]);
                        if (i21 == 0) {
                            rt7.e().k(298, 1, ag6.a0("MessageNotFound", null, 2131748295, new Object[0]));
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
                lm6 lm6Var = (lm6) this.d;
                int i23 = this.b;
                e eVar = ((e04) this.c).Q2.i1;
                if (eVar instanceof bw1) {
                    bw1 bw1Var2 = (bw1) eVar;
                    bw1Var2.i6();
                    undoView = bw1Var2.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (lm6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) lm6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(lm6Var.m()), null, null);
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
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new vf7(eVar2, i25, (fkc) this.d, (byte) 7));
                return;
            case 28:
                ((View) this.d).postOnAnimation(new en3((n34) this.c, this.b, (byte) 10));
                return;
            default:
                int i26 = this.b;
                v75 v75Var = ((u75) this.c).c;
                if (v75Var.c((x6d) this.d, i26)) {
                    v75Var.f("invalid streaming JSON");
                    return;
                }
                return;
        }
    }

    public qj7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public qj7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public qj7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
