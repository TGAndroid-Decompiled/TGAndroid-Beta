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
public final class ll7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ll7(my myVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = myVar;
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
                xl7 xl7Var = (xl7) this.c;
                int i3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (xa7.n4(message)) {
                        i3 = 5;
                    } else if (xa7.q5(message)) {
                        i3 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = xl7Var.b;
                    if (i3 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + xa7.E0(message)).stepThis().dispose();
                        return;
                    } else if (i3 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + xa7.M1(xl7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i3 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + xa7.E0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + xa7.E0(message)).stepThis().dispose();
                        xl7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + xa7.E0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    xl7Var.p(e, true);
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.c;
                dz0[] dz0VarArr = (dz0[]) this.d;
                String str = (String) gj7.w1(i4).r4.p3.g;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                e21.u(context, str);
                dz0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((cf7) this.d).run();
                return;
            case 3:
                l lVar = (l) this.c;
                int i5 = this.b;
                HashMap hashMap = new HashMap(lVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(lVar.y0[0].c.y);
                lVar.a1 = null;
                Utilities.g.b(new qd7(lVar, arrayList, hashMap, (String) this.d, i5, (byte) 4));
                return;
            case 4:
                int i6 = this.b;
                tad tadVar = (tad) this.c;
                gj7.w1(i6).q4(tadVar.users, false);
                xr0.b(i6).c(-((tub) this.d).id, tadVar.bot_id, tadVar.query_id, false);
                return;
            case 5:
                l lVar2 = (l) this.c;
                int i7 = this.b;
                ev evVar = (ev) this.d;
                if (lVar2.M0 == i7 && lVar2.K0 != 0) {
                    ConnectionsManager.getInstance(lVar2.b0).cancelRequest(lVar2.K0, false);
                    lVar2.K0 = 0;
                }
                if (lVar2.R0 == evVar) {
                    lVar2.R0 = null;
                    return;
                }
                return;
            case 6:
                my myVar = (my) this.c;
                myVar.O = this.b;
                myVar.N = (int[]) this.d;
                myVar.Q.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i8 = this.b;
                uv7[] uv7VarArr = (uv7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (uv7VarArr[0] != null) {
                    yv7.f(i8).n(uv7VarArr[0], 62);
                    uv7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                i61 i61Var = (i61) this.c;
                i61Var.b.add(this.b, (wrb) this.d);
                yv7.f(i61Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i9 = this.b;
                ?? tLObject = new TLObject();
                Uri parse = Uri.parse((String) this.c);
                tLObject.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                yhf.g(LaunchActivity.N1, i9, tLObject, false, null, null);
                ((dz0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i10 = this.b;
                p00 p00Var = (p00) this.d;
                ((yv1) this.c).E0.C0(0, i10, null);
                if (!nm.J3(p00Var)) {
                    p00Var.clearFocus();
                    p00Var.requestFocus();
                }
                nm.i3(new yp1(p00Var, (byte) 0), 100L);
                return;
            case 13:
                int i11 = this.b;
                xa7 messageObject = ((om1) this.d).getMessageObject();
                yv1 yv1Var = ((eu1) this.c).a.U;
                int j1 = messageObject.j1();
                if (xa7.E0(messageObject.k) == yv1Var.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yv1Var.l(i11, j1, true, i, true, 0);
                return;
            case 14:
                p32 p32Var = (p32) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject2 instanceof s2d) {
                    s2d s2dVar = (s2d) tLObject2;
                    p32Var.Q = s2dVar.query_id;
                    p32Var.M.q(i12, s2dVar.url, s2dVar.same_origin);
                    nm.h3(p32Var.k0);
                    return;
                }
                return;
            case 15:
                cof.Y0(this.b, (wie) this.d, ((m52) this.c).getContext());
                return;
            case 16:
                o82 o82Var = (o82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                o82Var.n0 = 0;
                o82Var.m0 = i13;
                if (view instanceof tfe) {
                    o82Var.j0((tfe) view, true);
                    return;
                } else {
                    o82Var.N.g(o82Var.X0);
                    return;
                }
            case 17:
                la2 la2Var = (la2) this.c;
                nn nnVar = (nn) this.d;
                int i14 = this.b;
                Editable text = la2Var.h.getText();
                int spanStart = text.getSpanStart(nnVar);
                int spanEnd = text.getSpanEnd(nnVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    la2Var.h.getText().delete(spanStart, spanEnd);
                    ia2 ia2Var = la2Var.h;
                    ia2Var.setSelection(Math.min(i14 - i15, ia2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                yxb yxbVar = (yxb) this.d;
                zm3 zm3Var = (zm3) ((nt1) this.c).o0;
                ArrayList arrayList2 = zm3Var.W1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    zm3Var.W1.add(i16, yxbVar);
                    zm3Var.i0[0].b(true);
                    return;
                }
                return;
            case 19:
                xm3 xm3Var = (xm3) this.c;
                yxb yxbVar2 = (yxb) this.d;
                int i17 = this.b;
                ym3 ym3Var = xm3Var.h;
                zm3 zm3Var2 = xm3Var.i;
                zm3Var2.X1 = true;
                zm3Var2.getMessagesController().b(0, i17, yxbVar2.id);
                zm3Var2.X1 = false;
                ArrayList Y0 = zm3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(yxbVar2);
                if (indexOf >= 0) {
                    ArrayList Y02 = zm3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        zm3Var2.c5(true, true);
                        ym3Var.y.D();
                        ym3Var.b(true);
                        zm3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            zm3Var2.c5(true, true);
                            ym3Var.b(true);
                            zm3Var2.P2();
                            return;
                        }
                        if (!zm3Var2.W1.isEmpty()) {
                            zm3Var2.W1.remove(0);
                        }
                        ym3Var.y.D();
                        ym3Var.b(true);
                        return;
                    }
                    return;
                }
                ym3Var.b(false);
                return;
            case 20:
                i5a i5aVar = (i5a) this.c;
                int i18 = this.b;
                String str2 = (String) this.d;
                int i19 = i5aVar.w0;
                i5aVar.r = null;
                if (i18 == i5aVar.h0) {
                    if (i5aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(i5aVar.n, true);
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.flags |= 1;
                    tLMethod.hashtag = str2;
                    tLMethod.limit = 3;
                    tLMethod.offset_peer = new TLObject();
                    i5aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tLMethod, new uh7(i5aVar, i18, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i20 = this.b;
                int[] iArr2 = (int[]) this.c;
                ar3 ar3Var = (ar3) this.d;
                yv7 f = yv7.f(i20);
                int length = iArr2.length;
                while (i2 < length) {
                    f.n(ar3Var, iArr2[i2]);
                    i2++;
                }
                return;
            case 22:
                au3 au3Var = (au3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = au3Var.K;
                TLRPC.Document I0 = ((xa7) this.d).I0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document I02 = ((xa7) arrayList3.get(i22)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i22);
                        au3Var.getNotificationCenter().k(314, new Object[0]);
                        if (i21 == 0) {
                            yv7.e().k(302, 1, ki6.a0("MessageNotFound", null, 2131748191, new Object[0]));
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
                xo6 xo6Var = (xo6) this.d;
                int i23 = this.b;
                e eVar = ((u14) this.c).T2.l1;
                if (eVar instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar;
                    yv1Var2.o6();
                    undoView = yv1Var2.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (xo6Var.m() == 1) {
                        undoView2.m(((yxb) xo6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(xo6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                r44 r44Var = (r44) this.c;
                ze[] zeVarArr = (ze[]) this.d;
                int i24 = this.b;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new xu0(r44Var, i24, (byte) 5));
                    zeVarArr[0].show();
                    return;
                }
                return;
            case 25:
                tg tgVar = (tg) this.c;
                int i25 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((af4) tgVar.c).a(tgVar.b, i25, (ArrayList) tgVar.d);
                if (i25 != -4 && i25 < 0) {
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        Runnable runnable = (Runnable) ue4.g.remove(Long.valueOf(((xe4) obj).c));
                        if (runnable != null) {
                            nm.h3(runnable);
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
                eVar2.getConnectionsManager().sendRequest(tLMethod2, new uh7(eVar2, i26, (d8f) this.d, (byte) 7));
                return;
            default:
                ((View) this.d).postOnAnimation(new k23((p44) this.c, this.b, (byte) 10));
                return;
        }
    }

    public ll7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public ll7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ll7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
