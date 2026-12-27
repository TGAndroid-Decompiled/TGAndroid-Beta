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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.o;
public final class ps7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ps7(bz bzVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = bzVar;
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
                at7 at7Var = (at7) this.c;
                int i3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (vh7.m4(message)) {
                        i3 = 5;
                    } else if (vh7.p5(message)) {
                        i3 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = at7Var.b;
                    if (i3 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + vh7.E0(message)).stepThis().dispose();
                        return;
                    } else if (i3 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + vh7.L1(at7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i3 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + vh7.E0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + vh7.E0(message)).stepThis().dispose();
                        at7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + vh7.E0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    at7Var.p(e, true);
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.c;
                d01[] d01VarArr = (d01[]) this.d;
                String str = kq7.w1(i4).r4.q3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                g31.u(context, str);
                d01VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((dm7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i5 = this.b;
                HashMap hashMap = new HashMap(oVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.y0[0].c.y);
                oVar.a1 = null;
                Utilities.g.b(new tk7(oVar, arrayList, hashMap, (String) this.d, i5, (byte) 4));
                return;
            case 4:
                int i6 = this.b;
                flc flcVar = (flc) this.c;
                kq7.w1(i6).q4(flcVar.users, false);
                vs0.b(i6).c(-((TLRPC.Chat) this.d).id, flcVar.bot_id, flcVar.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i7 = this.b;
                sv svVar = (sv) this.d;
                if (oVar2.M0 == i7 && oVar2.K0 != 0) {
                    ConnectionsManager.getInstance(oVar2.b0).cancelRequest(oVar2.K0, false);
                    oVar2.K0 = 0;
                }
                if (oVar2.R0 == svVar) {
                    oVar2.R0 = null;
                    return;
                }
                return;
            case 6:
                bz bzVar = (bz) this.c;
                bzVar.O = this.b;
                bzVar.N = (int[]) this.d;
                bzVar.Q.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i8 = this.b;
                a38[] a38VarArr = (a38[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (a38VarArr[0] != null) {
                    e38.f(i8).n(a38VarArr[0], 62);
                    a38VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                l71 l71Var = (l71) this.c;
                l71Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                e38.f(l71Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i9 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                lre.g(LaunchActivity.N1, i9, tL_inputGroupCallSlug, false, null, null);
                ((d01[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i10 = this.b;
                e10 e10Var = (e10) this.d;
                ((rx1) this.c).E0.C0(0, i10, null);
                if (!an.J3(e10Var)) {
                    e10Var.clearFocus();
                    e10Var.requestFocus();
                }
                an.i3(new jr1(e10Var, (byte) 0), 100L);
                return;
            case 13:
                int i11 = this.b;
                vh7 messageObject = ((zn1) this.d).getMessageObject();
                rx1 rx1Var = ((tv1) this.c).a.U;
                int i1 = messageObject.i1();
                if (vh7.E0(messageObject.k) == rx1Var.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                rx1Var.l(i11, i1, true, i, true, 0);
                return;
            case 14:
                n52 n52Var = (n52) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    n52Var.Q = tL_webViewResultUrl.query_id;
                    n52Var.M.q(i12, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    an.h3(n52Var.k0);
                    return;
                }
                return;
            case 15:
                pxe.Y0(this.b, (krd) this.d, ((m72) this.c).getContext());
                return;
            case 16:
                oa2 oa2Var = (oa2) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                oa2Var.n0 = 0;
                oa2Var.m0 = i13;
                if (view instanceof hod) {
                    oa2Var.j0((hod) view, true);
                    return;
                } else {
                    oa2Var.N.g(oa2Var.X0);
                    return;
                }
            case 17:
                nc2 nc2Var = (nc2) this.c;
                ao aoVar = (ao) this.d;
                int i14 = this.b;
                Editable text = nc2Var.h.getText();
                int spanStart = text.getSpanStart(aoVar);
                int spanEnd = text.getSpanEnd(aoVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    nc2Var.h.getText().delete(spanStart, spanEnd);
                    kc2 kc2Var = nc2Var.h;
                    kc2Var.setSelection(Math.min(i14 - i15, kc2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                zp3 zp3Var = ((bp3) this.c).n0;
                ArrayList arrayList2 = zp3Var.W1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    zp3Var.W1.add(i16, dialog);
                    zp3Var.i0[0].b(true);
                    return;
                }
                return;
            case 19:
                xp3 xp3Var = (xp3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i17 = this.b;
                yp3 yp3Var = xp3Var.h;
                zp3 zp3Var2 = xp3Var.i;
                zp3Var2.X1 = true;
                zp3Var2.getMessagesController().b(0, i17, dialog2.id);
                zp3Var2.X1 = false;
                ArrayList Y0 = zp3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList Y02 = zp3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        zp3Var2.c5(true, true);
                        yp3Var.y.D();
                        yp3Var.b(true);
                        zp3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            zp3Var2.c5(true, true);
                            yp3Var.b(true);
                            zp3Var2.P2();
                            return;
                        }
                        if (!zp3Var2.W1.isEmpty()) {
                            zp3Var2.W1.remove(0);
                        }
                        yp3Var.y.D();
                        yp3Var.b(true);
                        return;
                    }
                    return;
                }
                yp3Var.b(false);
                return;
            case 20:
                yr3 yr3Var = (yr3) this.c;
                int i18 = this.b;
                String str2 = (String) this.d;
                int i19 = yr3Var.w0;
                yr3Var.r = null;
                if (i18 == yr3Var.h0) {
                    if (yr3Var.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(yr3Var.n, true);
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.flags |= 1;
                    tLMethod.hashtag = str2;
                    tLMethod.limit = 3;
                    tLMethod.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    yr3Var.n = ConnectionsManager.getInstance(i19).sendRequest(tLMethod, new wo7(yr3Var, i18, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i20 = this.b;
                int[] iArr2 = (int[]) this.c;
                bu3 bu3Var = (bu3) this.d;
                e38 f = e38.f(i20);
                int length = iArr2.length;
                while (i2 < length) {
                    f.n(bu3Var, iArr2[i2]);
                    i2++;
                }
                return;
            case 22:
                cx3 cx3Var = (cx3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = cx3Var.K;
                TLRPC.Document I0 = ((vh7) this.d).I0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document I02 = ((vh7) arrayList3.get(i22)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i22);
                        cx3Var.getNotificationCenter().k(314, new Object[0]);
                        if (i21 == 0) {
                            e38.e().k(302, 1, qo6.a0("MessageNotFound", null, 2131748191, new Object[0]));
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
                fv6 fv6Var = (fv6) this.d;
                int i23 = this.b;
                e eVar = ((y44) this.c).T2.l1;
                if (eVar instanceof rx1) {
                    rx1 rx1Var2 = (rx1) eVar;
                    rx1Var2.o6();
                    undoView = rx1Var2.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (fv6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) fv6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(fv6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                g84 g84Var = (g84) this.c;
                df[] dfVarArr = (df[]) this.d;
                int i24 = this.b;
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new xv0(g84Var, i24, (byte) 5));
                    dfVarArr[0].show();
                    return;
                }
                return;
            case 25:
                wg wgVar = (wg) this.c;
                int i25 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((si4) wgVar.c).a(wgVar.b, i25, (ArrayList) wgVar.d);
                if (i25 != -4 && i25 < 0) {
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        Runnable runnable = (Runnable) ni4.g.remove(Long.valueOf(((qi4) obj).c));
                        if (runnable != null) {
                            an.h3(runnable);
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
                ?? tLMethod2 = new TLMethod();
                ?? tLObject2 = new TLObject();
                tLMethod2.chatlist = tLObject2;
                tLObject2.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tLMethod2, new wo7(eVar2, i26, (qhe) this.d, (byte) 7));
                return;
            default:
                ((View) this.d).postOnAnimation(new f53((e84) this.c, this.b, (byte) 10));
                return;
        }
    }

    public ps7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public ps7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ps7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
