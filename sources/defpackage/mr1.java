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
public final class mr1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public mr1(dv7 dv7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = dv7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        yl5 yl5Var;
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
                ((kw1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                pa7 messageObject = ((pm1) obj).getMessageObject();
                kw1 kw1Var = ((ou1) obj2).a.R;
                int f1 = messageObject.f1();
                if (pa7.B0(messageObject.k) == kw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                kw1Var.tb(this.b, f1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                vd2 vd2Var = (vd2) obj;
                kw1 kw1Var2 = ((uv1) obj2).a;
                if (kw1Var2.P1 != null) {
                    vd2Var.getLocationInWindow(new int[2]);
                    kw1Var2.P1.setTranslationY(k10.A(520.0f, iArr[1] - yl5Var.getTop(), i7));
                    kw1Var2.P1.p(0.0f, (-bm.M(16.0f)) + iArr[0] + i8);
                    kw1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final zl3 zl3Var = (zl3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                am3 am3Var = zl3Var.h;
                bm3 bm3Var = zl3Var.i;
                ArrayList arrayList = bm3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    bm3Var.Y0 = null;
                    am3Var.a.invalidate();
                    int M0 = am3Var.c.M0();
                    if (M0 == i7 - 1) {
                        am3Var.c.m(M0).requestLayout();
                    }
                    if (bm3Var.getMessagesController().G2(dialog.id, false)) {
                        bm3Var.getMessagesController().g2();
                        am3Var.y.D();
                        am3Var.b(true);
                        return;
                    }
                    xi7 messagesController = bm3Var.getMessagesController();
                    long j = dialog.id;
                    if (bm3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        am3Var.y.D();
                        am3Var.b(true);
                    }
                    if (bm3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = bna.l1;
                            if (z) {
                                bna.l1 = !z;
                                SharedPreferences.Editor edit = xi7.e1().edit();
                                edit.putBoolean("archiveHidden", bna.l1);
                                edit.apply();
                            }
                            am3Var.y.D();
                            if (i8 == 0) {
                                bm3Var.U4(true, true);
                                am3Var.b(true);
                                bm3Var.H2();
                            } else {
                                am3Var.b(true);
                                if (!bna.l1 && am3Var.c.K0() == 0) {
                                    bm3Var.g2 = true;
                                    xl3 xl3Var = am3Var.a;
                                    if (bna.k1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    xl3Var.A0(0, -bm.M(f), null);
                                }
                            }
                            i4 = ((e) bm3Var).currentAccount;
                            bm3Var.T1.add(0, (TLRPC.Dialog) bm3Var.n3(i4, am3Var.s, bm3Var.Y2, false).get(0));
                            am3Var.b(true);
                            bm.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    zl3 zl3Var2 = zl3Var;
                                    switch (b3) {
                                        case 0:
                                            zl3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            zl3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            ig9 L = am3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof yh3) {
                                    yh3 yh3Var = (yh3) view;
                                    if (yh3Var.a2.n == 2) {
                                        yh3Var.b2 = true;
                                        yh3Var.c2 = 0.0f;
                                        nwb.u1.P(true, 0.0f);
                                        nwb.u1.start();
                                        yh3Var.invalidate();
                                    }
                                }
                            }
                            bm.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    zl3 zl3Var2 = zl3Var;
                                    switch (b3) {
                                        case 0:
                                            zl3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            zl3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e1 = xi7.e1();
                        if (e1.getBoolean("archivehint_l", false) || bna.l1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView v3 = bm3Var.v3();
                        if (v3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            v3.l(j2, i3, null, new cl7(zl3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (bm3Var.Y2 != 0 && bm3Var.T1.isEmpty()) {
                        am3Var.a.setEmptyView(null);
                        am3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                b94 b94Var = ((w84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                b94Var.q1(surface);
                b94Var.U = surface;
                b94Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                vs5 vs5Var = ((fs5) obj2).b;
                if (i7 != 1) {
                    vs5Var.s.b(new zr5(vs5Var, str, (byte) 2));
                }
                dv7.f(i8).k(146, str, Integer.valueOf(i7));
                return;
            case 7:
                xi7 xi7Var = (xi7) obj2;
                xi7Var.k1.clear();
                xi7Var.r1.clear();
                ml7 messagesStorage = xi7Var.getMessagesStorage();
                messagesStorage.I();
                xi7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                xi7Var.O1().p();
                return;
            case 8:
                gi7 gi7Var = (gi7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                gi7Var.h.k4(photos_photos.users, false);
                gi7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                gi7 gi7Var2 = (gi7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                xi7 xi7Var2 = gi7Var2.h;
                xi7Var2.k4(messages_messages.users, false);
                xi7Var2.d4(messages_messages.chats, false);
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
                gi7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                ml7 ml7Var = (ml7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = ml7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    ml7Var.p(e, true);
                    return;
                }
            default:
                dv7 dv7Var = (dv7) obj2;
                dv7Var.l((Object[]) obj, i7, false);
                dv7Var.q.remove(i8);
                return;
        }
    }

    public mr1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public mr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public mr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
