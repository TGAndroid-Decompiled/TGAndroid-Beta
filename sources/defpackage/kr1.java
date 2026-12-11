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
public final class kr1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public kr1(ru7 ru7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = ru7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        xl5 xl5Var;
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
                ((hw1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                ca7 messageObject = ((mm1) obj).getMessageObject();
                hw1 hw1Var = ((lu1) obj2).a.R;
                int f1 = messageObject.f1();
                if (ca7.B0(messageObject.k) == hw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                hw1Var.ub(this.b, f1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                td2 td2Var = (td2) obj;
                hw1 hw1Var2 = ((rv1) obj2).a;
                if (hw1Var2.P1 != null) {
                    td2Var.getLocationInWindow(new int[2]);
                    hw1Var2.P1.setTranslationY(j10.A(520.0f, iArr[1] - xl5Var.getTop(), i7));
                    hw1Var2.P1.p(0.0f, (-am.M(16.0f)) + iArr[0] + i8);
                    hw1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final yl3 yl3Var = (yl3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                zl3 zl3Var = yl3Var.h;
                am3 am3Var = yl3Var.i;
                ArrayList arrayList = am3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    am3Var.Y0 = null;
                    zl3Var.a.invalidate();
                    int M0 = zl3Var.c.M0();
                    if (M0 == i7 - 1) {
                        zl3Var.c.m(M0).requestLayout();
                    }
                    if (am3Var.getMessagesController().G2(dialog.id, false)) {
                        am3Var.getMessagesController().g2();
                        zl3Var.y.D();
                        zl3Var.b(true);
                        return;
                    }
                    li7 messagesController = am3Var.getMessagesController();
                    long j = dialog.id;
                    if (am3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        zl3Var.y.D();
                        zl3Var.b(true);
                    }
                    if (am3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = uma.l1;
                            if (z) {
                                uma.l1 = !z;
                                SharedPreferences.Editor edit = li7.e1().edit();
                                edit.putBoolean("archiveHidden", uma.l1);
                                edit.apply();
                            }
                            zl3Var.y.D();
                            if (i8 == 0) {
                                am3Var.V4(true, true);
                                zl3Var.b(true);
                                am3Var.I2();
                            } else {
                                zl3Var.b(true);
                                if (!uma.l1 && zl3Var.c.K0() == 0) {
                                    am3Var.g2 = true;
                                    wl3 wl3Var = zl3Var.a;
                                    if (uma.k1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    wl3Var.A0(0, -am.M(f), null);
                                }
                            }
                            i4 = ((e) am3Var).currentAccount;
                            am3Var.T1.add(0, (TLRPC.Dialog) am3Var.o3(i4, zl3Var.s, am3Var.Y2, false).get(0));
                            zl3Var.b(true);
                            am.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    yl3 yl3Var2 = yl3Var;
                                    switch (b3) {
                                        case 0:
                                            yl3Var2.i.V4(false, true);
                                            return;
                                        default:
                                            yl3Var2.i.V4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            zf9 L = zl3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof xh3) {
                                    xh3 xh3Var = (xh3) view;
                                    if (xh3Var.a2.n == 2) {
                                        xh3Var.b2 = true;
                                        xh3Var.c2 = 0.0f;
                                        jwb.u1.P(true, 0.0f);
                                        jwb.u1.start();
                                        xh3Var.invalidate();
                                    }
                                }
                            }
                            am.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    yl3 yl3Var2 = yl3Var;
                                    switch (b3) {
                                        case 0:
                                            yl3Var2.i.V4(false, true);
                                            return;
                                        default:
                                            yl3Var2.i.V4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e1 = li7.e1();
                        if (e1.getBoolean("archivehint_l", false) || uma.l1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView w3 = am3Var.w3();
                        if (w3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            w3.l(j2, i3, null, new pk7(yl3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (am3Var.Y2 != 0 && am3Var.T1.isEmpty()) {
                        zl3Var.a.setEmptyView(null);
                        zl3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                a94 a94Var = ((v84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                a94Var.q1(surface);
                a94Var.U = surface;
                a94Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                us5 us5Var = ((es5) obj2).b;
                if (i7 != 1) {
                    us5Var.s.b(new yr5(us5Var, str, (byte) 2));
                }
                ru7.f(i8).k(146, str, Integer.valueOf(i7));
                return;
            case 7:
                li7 li7Var = (li7) obj2;
                li7Var.k1.clear();
                li7Var.r1.clear();
                zk7 messagesStorage = li7Var.getMessagesStorage();
                messagesStorage.I();
                li7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                li7Var.O1().p();
                return;
            case 8:
                th7 th7Var = (th7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                th7Var.h.k4(photos_photos.users, false);
                th7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                th7 th7Var2 = (th7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                li7 li7Var2 = th7Var2.h;
                li7Var2.k4(messages_messages.users, false);
                li7Var2.d4(messages_messages.chats, false);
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
                th7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                zk7 zk7Var = (zk7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = zk7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    zk7Var.p(e, true);
                    return;
                }
            default:
                ru7 ru7Var = (ru7) obj2;
                ru7Var.l((Object[]) obj, i7, false);
                ru7Var.q.remove(i8);
                return;
        }
    }

    public kr1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public kr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public kr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
