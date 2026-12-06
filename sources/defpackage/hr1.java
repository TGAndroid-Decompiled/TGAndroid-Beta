package defpackage;

import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class hr1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public hr1(yt7 yt7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = yt7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        uk5 uk5Var;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        byte b = this.a;
        int i6 = 0;
        int i7 = this.b;
        int i8 = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((gw1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                k97 messageObject = ((km1) obj).getMessageObject();
                gw1 gw1Var = ((ku1) obj2).a.R;
                int f1 = messageObject.f1();
                if (k97.B0(messageObject.k) == gw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                gw1Var.tb(this.b, f1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                qd2 qd2Var = (qd2) obj;
                gw1 gw1Var2 = ((qv1) obj2).a;
                if (gw1Var2.P1 != null) {
                    qd2Var.getLocationInWindow(new int[2]);
                    gw1Var2.P1.setTranslationY(f10.A(520.0f, iArr[1] - uk5Var.getTop(), i7));
                    gw1Var2.P1.p(0.0f, (-ul.M(16.0f)) + iArr[0] + i8);
                    gw1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final vl3 vl3Var = (vl3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                wl3 wl3Var = vl3Var.h;
                xl3 xl3Var = vl3Var.i;
                ArrayList arrayList = xl3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    xl3Var.Y0 = null;
                    wl3Var.a.invalidate();
                    int M0 = wl3Var.c.M0();
                    if (M0 == i7 - 1) {
                        wl3Var.c.m(M0).requestLayout();
                    }
                    if (xl3Var.getMessagesController().G2(dialog.id, false)) {
                        xl3Var.getMessagesController().g2();
                        wl3Var.y.D();
                        wl3Var.b(true);
                        return;
                    }
                    qh7 messagesController = xl3Var.getMessagesController();
                    long j = dialog.id;
                    if (xl3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        wl3Var.y.D();
                        wl3Var.b(true);
                    }
                    if (xl3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = fma.l1;
                            if (z) {
                                fma.l1 = !z;
                                SharedPreferences.Editor edit = qh7.e1().edit();
                                edit.putBoolean("archiveHidden", fma.l1);
                                edit.apply();
                            }
                            wl3Var.y.D();
                            if (i8 == 0) {
                                xl3Var.U4(true, true);
                                wl3Var.b(true);
                                xl3Var.H2();
                            } else {
                                wl3Var.b(true);
                                if (!fma.l1 && wl3Var.c.K0() == 0) {
                                    xl3Var.g2 = true;
                                    tl3 tl3Var = wl3Var.a;
                                    if (fma.k1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    tl3Var.A0(0, -ul.M(f), null);
                                }
                            }
                            i4 = ((e) xl3Var).currentAccount;
                            xl3Var.T1.add(0, (TLRPC.Dialog) xl3Var.n3(i4, wl3Var.s, xl3Var.Y2, false).get(0));
                            wl3Var.b(true);
                            ul.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    vl3 vl3Var2 = vl3Var;
                                    switch (b3) {
                                        case 0:
                                            vl3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            vl3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            ef9 L = wl3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof sh3) {
                                    sh3 sh3Var = (sh3) view;
                                    if (sh3Var.a2.n == 2) {
                                        sh3Var.b2 = true;
                                        sh3Var.c2 = 0.0f;
                                        svb.u1.P(true, 0.0f);
                                        svb.u1.start();
                                        sh3Var.invalidate();
                                    }
                                }
                            }
                            ul.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    vl3 vl3Var2 = vl3Var;
                                    switch (b3) {
                                        case 0:
                                            vl3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            vl3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e1 = qh7.e1();
                        if (e1.getBoolean("archivehint_l", false) || fma.l1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView v3 = xl3Var.v3();
                        if (v3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            v3.l(j2, i3, null, new wj7(vl3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (xl3Var.Y2 != 0 && xl3Var.T1.isEmpty()) {
                        wl3Var.a.setEmptyView(null);
                        wl3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                x84 x84Var = ((s84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                x84Var.q1(surface);
                x84Var.U = surface;
                x84Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                rr5 rr5Var = ((br5) obj2).b;
                if (i7 != 1) {
                    rr5Var.s.b(new vq5(rr5Var, str, (byte) 2));
                }
                yt7.f(i8).k(146, str, Integer.valueOf(i7));
                return;
            case 7:
                qh7 qh7Var = (qh7) obj2;
                qh7Var.k1.clear();
                qh7Var.r1.clear();
                gk7 messagesStorage = qh7Var.getMessagesStorage();
                messagesStorage.I();
                qh7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                qh7Var.O1().p();
                return;
            case 8:
                zg7 zg7Var = (zg7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                zg7Var.h.k4(photos_photos.users, false);
                zg7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                zg7 zg7Var2 = (zg7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                qh7 qh7Var2 = zg7Var2.h;
                qh7Var2.k4(messages_messages.users, false);
                qh7Var2.d4(messages_messages.chats, false);
                TLRPC.TL_photos_photos tL_photos_photos = new TLRPC.TL_photos_photos();
                tL_photos_photos.count = messages_messages.count;
                int i10 = 0;
                while (i6 < messages_messages.messages.size()) {
                    TLRPC.MessageAction messageAction = messages_messages.messages.get(i6).action;
                    if (messageAction != null) {
                        TLRPC.Photo photo = messageAction.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            tL_photos_photos.photos.add(photo);
                            i6++;
                        }
                    }
                    i10++;
                    i6++;
                }
                if (i7 == 0 && messages_messages.messages.size() >= messages_messages.count) {
                    tL_photos_photos.count -= i10;
                }
                zg7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                gk7 gk7Var = (gk7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = gk7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
                    executeFast.bindInteger(1, i7);
                    executeFast.bindInteger(2, i8);
                    if (bArr != null) {
                        i5 = bArr.length;
                    } else {
                        i5 = 1;
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i5);
                    if (bArr != null) {
                        nativeByteBuffer.writeBytes(bArr);
                    }
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e) {
                    gk7Var.p(e, true);
                    return;
                }
            default:
                yt7 yt7Var = (yt7) obj2;
                yt7Var.l((Object[]) obj, i7, false);
                yt7Var.q.remove(i8);
                return;
        }
    }

    public hr1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public hr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public hr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
