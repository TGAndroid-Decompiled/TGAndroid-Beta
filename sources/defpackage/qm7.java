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
public final class qm7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public qm7(my myVar, int i, int[] iArr, int[] iArr2) {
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
                cn7 cn7Var = (cn7) this.c;
                int i3 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (dc7.o4(message)) {
                        i3 = 5;
                    } else if (dc7.r5(message)) {
                        i3 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = cn7Var.b;
                    if (i3 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + dc7.E0(message)).stepThis().dispose();
                        return;
                    } else if (i3 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + dc7.M1(cn7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i3 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + dc7.E0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + dc7.E0(message)).stepThis().dispose();
                        cn7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + dc7.E0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    cn7Var.p(e, true);
                    return;
                }
            case 1:
                int i4 = this.b;
                Context context = (Context) this.c;
                dz0[] dz0VarArr = (dz0[]) this.d;
                String str = (String) mk7.w1(i4).r4.r3.g;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                f21.u(context, str);
                dz0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((jg7) this.d).run();
                return;
            case 3:
                l lVar = (l) this.c;
                int i5 = this.b;
                HashMap hashMap = new HashMap(lVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(lVar.y0[0].c.y);
                lVar.a1 = null;
                Utilities.g.b(new xe7(lVar, arrayList, hashMap, (String) this.d, i5, (byte) 4));
                return;
            case 4:
                int i6 = this.b;
                ndd nddVar = (ndd) this.c;
                mk7.w1(i6).o4(nddVar.users, false);
                xr0.b(i6).c(-((bxb) this.d).id, nddVar.bot_id, nddVar.query_id, false);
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
                ax7[] ax7VarArr = (ax7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i8).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (ax7VarArr[0] != null) {
                    ex7.f(i8).n(ax7VarArr[0], 62);
                    ax7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                j61 j61Var = (j61) this.c;
                j61Var.b.add(this.b, (eub) this.d);
                ex7.f(j61Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i9 = this.b;
                ?? tLObject = new TLObject();
                Uri parse = Uri.parse((String) this.c);
                tLObject.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                ulf.g(LaunchActivity.N1, i9, tLObject, false, null, null);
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
                nm.i3(new aq1(p00Var, (byte) 0), 100L);
                return;
            case 13:
                int i11 = this.b;
                dc7 messageObject = ((pm1) this.d).getMessageObject();
                yv1 yv1Var = ((fu1) this.c).a.U;
                int j1 = messageObject.j1();
                if (dc7.E0(messageObject.k) == yv1Var.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yv1Var.l(i11, j1, true, i, true, 0);
                return;
            case 14:
                q32 q32Var = (q32) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i12 = this.b;
                if (tLObject2 instanceof m5d) {
                    m5d m5dVar = (m5d) tLObject2;
                    q32Var.Q = m5dVar.query_id;
                    q32Var.M.q(i12, m5dVar.url, m5dVar.same_origin);
                    nm.h3(q32Var.k0);
                    return;
                }
                return;
            case 15:
                wrf.Y0(this.b, (ule) this.d, ((n52) this.c).getContext());
                return;
            case 16:
                p82 p82Var = (p82) this.c;
                int i13 = this.b;
                View view = (View) this.d;
                p82Var.n0 = 0;
                p82Var.m0 = i13;
                if (view instanceof pie) {
                    p82Var.j0((pie) view, true);
                    return;
                } else {
                    p82Var.N.g(p82Var.X0);
                    return;
                }
            case 17:
                ma2 ma2Var = (ma2) this.c;
                nn nnVar = (nn) this.d;
                int i14 = this.b;
                Editable text = ma2Var.h.getText();
                int spanStart = text.getSpanStart(nnVar);
                int spanEnd = text.getSpanEnd(nnVar);
                int i15 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ma2Var.h.getText().delete(spanStart, spanEnd);
                    ja2 ja2Var = ma2Var.h;
                    ja2Var.setSelection(Math.min(i14 - i15, ja2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                g0c g0cVar = (g0c) this.d;
                an3 an3Var = (an3) ((pt1) this.c).o0;
                ArrayList arrayList2 = an3Var.W1;
                if (arrayList2 != null && i16 >= 0 && i16 < arrayList2.size()) {
                    an3Var.W1.add(i16, g0cVar);
                    an3Var.i0[0].b(true);
                    return;
                }
                return;
            case 19:
                ym3 ym3Var = (ym3) this.c;
                g0c g0cVar2 = (g0c) this.d;
                int i17 = this.b;
                zm3 zm3Var = ym3Var.h;
                an3 an3Var2 = ym3Var.i;
                an3Var2.X1 = true;
                an3Var2.getMessagesController().b(0, i17, g0cVar2.id);
                an3Var2.X1 = false;
                ArrayList Y0 = an3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(g0cVar2);
                if (indexOf >= 0) {
                    ArrayList Y02 = an3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        an3Var2.c5(true, true);
                        zm3Var.y.D();
                        zm3Var.b(true);
                        an3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            an3Var2.c5(true, true);
                            zm3Var.b(true);
                            an3Var2.P2();
                            return;
                        }
                        if (!an3Var2.W1.isEmpty()) {
                            an3Var2.W1.remove(0);
                        }
                        zm3Var.y.D();
                        zm3Var.b(true);
                        return;
                    }
                    return;
                }
                zm3Var.b(false);
                return;
            case 20:
                e7a e7aVar = (e7a) this.c;
                int i18 = this.b;
                String str2 = (String) this.d;
                int i19 = e7aVar.w0;
                e7aVar.r = null;
                if (i18 == e7aVar.h0) {
                    if (e7aVar.n >= 0) {
                        ConnectionsManager.getInstance(i19).cancelRequest(e7aVar.n, true);
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.flags |= 1;
                    tLMethod.hashtag = str2;
                    tLMethod.limit = 3;
                    tLMethod.offset_peer = new TLObject();
                    e7aVar.n = ConnectionsManager.getInstance(i19).sendRequest(tLMethod, new zi7(e7aVar, i18, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i20 = this.b;
                int[] iArr2 = (int[]) this.c;
                br3 br3Var = (br3) this.d;
                ex7 f = ex7.f(i20);
                int length = iArr2.length;
                while (i2 < length) {
                    f.n(br3Var, iArr2[i2]);
                    i2++;
                }
                return;
            case 22:
                bu3 bu3Var = (bu3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = bu3Var.K;
                TLRPC.Document I0 = ((dc7) this.d).I0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document I02 = ((dc7) arrayList3.get(i22)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i22);
                        bu3Var.getNotificationCenter().k(314, new Object[0]);
                        if (i21 == 0) {
                            ex7.e().k(302, 1, fj6.a0("MessageNotFound", null, 2131748158, new Object[0]));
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
                sp6 sp6Var = (sp6) this.d;
                int i23 = this.b;
                e eVar = ((v14) this.c).T2.l1;
                if (eVar instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar;
                    yv1Var2.o6();
                    undoView = yv1Var2.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (sp6Var.m() == 1) {
                        undoView2.m(((g0c) sp6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(sp6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                s44 s44Var = (s44) this.c;
                ze[] zeVarArr = (ze[]) this.d;
                int i24 = this.b;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new xu0(s44Var, i24, (byte) 5));
                    zeVarArr[0].show();
                    return;
                }
                return;
            case 25:
                tg tgVar = (tg) this.c;
                int i25 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((bf4) tgVar.c).a(tgVar.b, i25, (ArrayList) tgVar.d);
                if (i25 != -4 && i25 < 0) {
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        Runnable runnable = (Runnable) ve4.g.remove(Long.valueOf(((ye4) obj).c));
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
                eVar2.getConnectionsManager().sendRequest(tLMethod2, new zi7(eVar2, i26, (ubf) this.d, (byte) 7));
                return;
            default:
                ((View) this.d).postOnAnimation(new l23((q44) this.c, this.b, (byte) 10));
                return;
        }
    }

    public qm7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public qm7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public qm7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
