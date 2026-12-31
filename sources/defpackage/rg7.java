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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.l;
public final class rg7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public rg7(iy iyVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = iyVar;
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
                wi7 wi7Var = (wi7) this.c;
                int i3 = this.b;
                fac facVar = (fac) this.d;
                try {
                    long j = facVar.id;
                    if (z77.o4(facVar)) {
                        i3 = 5;
                    } else if (z77.r5(facVar)) {
                        i3 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = wi7Var.b;
                    if (i3 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + z77.E0(facVar)).stepThis().dispose();
                        return;
                    } else if (i3 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + z77.M1(wi7Var.currentAccount, facVar)).stepThis().dispose();
                        return;
                    } else if (i3 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.E0(facVar)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.E0(facVar)).stepThis().dispose();
                        wi7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.E0(facVar)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    wi7Var.p(e, true);
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.c;
                sy0[] sy0VarArr = (sy0[]) this.d;
                String str = (String) gg7.w1(i4).r4.r3.g;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                j4h.u(context, str);
                sy0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((ic7) this.d).run();
                return;
            case 3:
                l lVar = (l) this.c;
                int i5 = this.b;
                HashMap hashMap = new HashMap(lVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(lVar.y0[0].c.y);
                lVar.a1 = null;
                Utilities.g.b(new ua7(lVar, arrayList, hashMap, (String) this.d, i5, (byte) 4));
                return;
            case 4:
                int i6 = this.b;
                uld uldVar = (uld) this.c;
                gg7.w1(i6).o4(uldVar.users, false);
                pr0.b(i6).c(-((iqb) this.d).id, uldVar.bot_id, uldVar.query_id, false);
                return;
            case 5:
                l lVar2 = (l) this.c;
                int i7 = this.b;
                fv fvVar = (fv) this.d;
                if (lVar2.M0 == i7 && lVar2.K0 != 0) {
                    ConnectionsManager.getInstance(lVar2.b0).cancelRequest(lVar2.K0, false);
                    lVar2.K0 = 0;
                }
                if (lVar2.R0 == fvVar) {
                    lVar2.R0 = null;
                    return;
                }
                return;
            case 6:
                iy iyVar = (iy) this.c;
                iyVar.O = this.b;
                iyVar.N = (int[]) this.d;
                iyVar.Q.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i8 = this.b;
                ss7[] ss7VarArr = (ss7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (ss7VarArr[0] != null) {
                    ws7.f(i8).n(ss7VarArr[0], 62);
                    ss7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                x51 x51Var = (x51) this.c;
                x51Var.b.add(this.b, (lnb) this.d);
                ws7.f(x51Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i9 = this.b;
                ?? tLObject = new TLObject();
                Uri parse = Uri.parse((String) this.c);
                tLObject.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                pei.g(LaunchActivity.N1, i9, tLObject, false, null, null);
                ((sy0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i10 = this.b;
                l00 l00Var = (l00) this.d;
                ((wu1) this.c).E0.C0(0, i10, null);
                if (!pm.J3(l00Var)) {
                    l00Var.clearFocus();
                    l00Var.requestFocus();
                }
                pm.i3(new hp1(l00Var, (byte) 0), 100L);
                return;
            case 13:
                int i11 = this.b;
                z77 messageObject = ((wl1) this.d).getMessageObject();
                wu1 wu1Var = ((ht1) this.c).a.U;
                int j1 = messageObject.j1();
                if (z77.E0(messageObject.k) == wu1Var.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                wu1Var.k(i11, j1, true, i, true, 0);
                return;
            case 14:
                m22 m22Var = (m22) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject2 instanceof odd) {
                    odd oddVar = (odd) tLObject2;
                    m22Var.Q = oddVar.query_id;
                    m22Var.M.q(i12, oddVar.url, oddVar.same_origin);
                    pm.h3(m22Var.k0);
                    return;
                }
                return;
            case 15:
                wzf.Y0(this.b, (wue) this.d, ((j42) this.c).getContext());
                return;
            case 16:
                i72 i72Var = (i72) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                i72Var.n0 = 0;
                i72Var.m0 = i13;
                if (view instanceof rre) {
                    i72Var.i0((rre) view, true);
                    return;
                } else {
                    i72Var.N.g(i72Var.X0);
                    return;
                }
            case 17:
                f92 f92Var = (f92) this.c;
                pn pnVar = (pn) this.d;
                int i14 = this.b;
                Editable text = f92Var.h.getText();
                int spanStart = text.getSpanStart(pnVar);
                int spanEnd = text.getSpanEnd(pnVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    f92Var.h.getText().delete(spanStart, spanEnd);
                    c92 c92Var = f92Var.h;
                    c92Var.setSelection(Math.min(i14 - i15, c92Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                qub qubVar = (qub) this.d;
                jl3 jl3Var = (jl3) ((rs1) this.c).o0;
                ArrayList arrayList2 = jl3Var.W1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    jl3Var.W1.add(i16, qubVar);
                    jl3Var.i0[0].b(true);
                    return;
                }
                return;
            case 19:
                hl3 hl3Var = (hl3) this.c;
                qub qubVar2 = (qub) this.d;
                int i17 = this.b;
                il3 il3Var = hl3Var.h;
                jl3 jl3Var2 = hl3Var.i;
                jl3Var2.X1 = true;
                jl3Var2.getMessagesController().b(0, i17, qubVar2.id);
                jl3Var2.X1 = false;
                ArrayList Y0 = jl3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(qubVar2);
                if (indexOf >= 0) {
                    ArrayList Y02 = jl3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        jl3Var2.c5(true, true);
                        il3Var.y.D();
                        il3Var.b(true);
                        jl3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            jl3Var2.c5(true, true);
                            il3Var.b(true);
                            jl3Var2.P2();
                            return;
                        }
                        if (!jl3Var2.W1.isEmpty()) {
                            jl3Var2.W1.remove(0);
                        }
                        il3Var.y.D();
                        il3Var.b(true);
                        return;
                    }
                    return;
                }
                il3Var.b(false);
                return;
            case 20:
                in3 in3Var = (in3) this.c;
                int i18 = this.b;
                String str2 = (String) this.d;
                int i19 = in3Var.w0;
                in3Var.r = null;
                if (i18 == in3Var.h0) {
                    if (in3Var.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(in3Var.n, true);
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.flags |= 1;
                    tLMethod.hashtag = str2;
                    tLMethod.limit = 3;
                    tLMethod.offset_peer = new TLObject();
                    in3Var.n = ConnectionsManager.getInstance(i19).sendRequest(tLMethod, new ue7(in3Var, i18, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i20 = this.b;
                int[] iArr2 = (int[]) this.c;
                lp3 lp3Var = (lp3) this.d;
                ws7 f = ws7.f(i20);
                int length = iArr2.length;
                while (i2 < length) {
                    f.n(lp3Var, iArr2[i2]);
                    i2++;
                }
                return;
            case 22:
                ls3 ls3Var = (ls3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = ls3Var.K;
                TLRPC.Document I0 = ((z77) this.d).I0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document I02 = ((z77) arrayList3.get(i22)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i22);
                        ls3Var.getNotificationCenter().k(314, new Object[0]);
                        if (i21 == 0) {
                            ws7.e().k(302, 1, rf6.a0("MessageNotFound", null, 2131748158, new Object[0]));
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
                e eVar = ((l04) ((v) this.c).U2).l1;
                if (eVar instanceof wu1) {
                    wu1 wu1Var2 = (wu1) eVar;
                    wu1Var2.o6();
                    undoView = wu1Var2.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (bm6Var.m() == 1) {
                        undoView2.m(((qub) bm6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(bm6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                uw1 uw1Var = (uw1) this.c;
                bf[] bfVarArr = (bf[]) this.d;
                int i24 = this.b;
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new mu0(uw1Var, i24, (byte) 5));
                    bfVarArr[0].show();
                    return;
                }
                return;
            case 25:
                ug ugVar = (ug) this.c;
                int i25 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((yc4) ugVar.c).a(ugVar.b, i25, (ArrayList) ugVar.d);
                if (i25 != -4 && i25 < 0) {
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        Runnable runnable = (Runnable) sc4.g.remove(Long.valueOf(((vc4) obj).c));
                        if (runnable != null) {
                            pm.h3(runnable);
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
                ?? tLObject3 = new TLObject();
                tLMethod2.chatlist = tLObject3;
                tLObject3.filter_id = i26;
                eVar2.getConnectionsManager().sendRequest(tLMethod2, new ue7(eVar2, i26, (yjf) this.d, (byte) 7));
                return;
            default:
                ((View) this.d).postOnAnimation(new w03((v24) this.c, this.b, (byte) 10));
                return;
        }
    }

    public rg7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public rg7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public rg7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
