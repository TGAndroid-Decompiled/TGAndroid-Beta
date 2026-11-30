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
public final class cq1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public cq1(ep7 ep7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = ep7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        jh5 jh5Var;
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
                ((cv1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                y57 messageObject = ((fl1) obj).getMessageObject();
                cv1 cv1Var = ((gt1) obj2).a.R;
                int e1 = messageObject.e1();
                if (y57.B0(messageObject.k) == cv1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                cv1Var.sb(this.b, e1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                ec2 ec2Var = (ec2) obj;
                cv1 cv1Var2 = ((mu1) obj2).a;
                if (cv1Var2.P1 != null) {
                    ec2Var.getLocationInWindow(new int[2]);
                    cv1Var2.P1.setTranslationY(b00.A(520.0f, iArr[1] - jh5Var.getTop(), i7));
                    cv1Var2.P1.p(0.0f, (-gl.M(16.0f)) + iArr[0] + i8);
                    cv1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final bk3 bk3Var = (bk3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                ck3 ck3Var = bk3Var.h;
                dk3 dk3Var = bk3Var.i;
                ArrayList arrayList = dk3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    dk3Var.Y0 = null;
                    ck3Var.a.invalidate();
                    int M0 = ck3Var.c.M0();
                    if (M0 == i7 - 1) {
                        ck3Var.c.m(M0).requestLayout();
                    }
                    if (dk3Var.getMessagesController().G2(dialog.id, false)) {
                        dk3Var.getMessagesController().g2();
                        ck3Var.y.D();
                        ck3Var.b(true);
                        return;
                    }
                    ce7 messagesController = dk3Var.getMessagesController();
                    long j = dialog.id;
                    if (dk3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        ck3Var.y.D();
                        ck3Var.b(true);
                    }
                    if (dk3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = kha.m1;
                            if (z) {
                                kha.m1 = !z;
                                SharedPreferences.Editor edit = ce7.e1().edit();
                                edit.putBoolean("archiveHidden", kha.m1);
                                edit.apply();
                            }
                            ck3Var.y.D();
                            if (i8 == 0) {
                                dk3Var.T4(true, true);
                                ck3Var.b(true);
                                dk3Var.H2();
                            } else {
                                ck3Var.b(true);
                                if (!kha.m1 && ck3Var.c.K0() == 0) {
                                    dk3Var.g2 = true;
                                    zj3 zj3Var = ck3Var.a;
                                    if (kha.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    zj3Var.z0(0, -gl.M(f), null);
                                }
                            }
                            i4 = ((e) dk3Var).currentAccount;
                            dk3Var.T1.add(0, (TLRPC.Dialog) dk3Var.n3(i4, ck3Var.s, dk3Var.Y2, false).get(0));
                            ck3Var.b(true);
                            gl.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b3) {
                                        case 0:
                                            bk3Var2.i.T4(false, true);
                                            return;
                                        default:
                                            bk3Var2.i.T4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            na9 L = ck3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof xf3) {
                                    xf3 xf3Var = (xf3) view;
                                    if (xf3Var.b2.n == 2) {
                                        xf3Var.c2 = true;
                                        xf3Var.d2 = 0.0f;
                                        pqb.u1.O(true, 0.0f);
                                        pqb.u1.start();
                                        xf3Var.invalidate();
                                    }
                                }
                            }
                            gl.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b3) {
                                        case 0:
                                            bk3Var2.i.T4(false, true);
                                            return;
                                        default:
                                            bk3Var2.i.T4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e12 = ce7.e1();
                        if (e12.getBoolean("archivehint_l", false) || kha.m1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e12.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView v3 = dk3Var.v3();
                        if (v3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            v3.l(j2, i3, null, new ig7(bk3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (dk3Var.Y2 != 0 && dk3Var.T1.isEmpty()) {
                        ck3Var.a.setEmptyView(null);
                        ck3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                b74 b74Var = ((w64) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                b74Var.q1(surface);
                b74Var.U = surface;
                b74Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                ho5 ho5Var = ((rn5) obj2).b;
                if (i7 != 1) {
                    ho5Var.s.c(new ln5(ho5Var, str, (byte) 2));
                }
                ep7.f(i8).k(144, str, Integer.valueOf(i7));
                return;
            case 7:
                ce7 ce7Var = (ce7) obj2;
                ce7Var.i1.clear();
                ce7Var.p1.clear();
                rg7 messagesStorage = ce7Var.getMessagesStorage();
                messagesStorage.I();
                ce7Var.A4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ce7Var.O1().p();
                return;
            case 8:
                ld7 ld7Var = (ld7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                ld7Var.h.j4(photos_photos.users, false);
                ld7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                ld7 ld7Var2 = (ld7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ce7 ce7Var2 = ld7Var2.h;
                ce7Var2.j4(messages_messages.users, false);
                ce7Var2.c4(messages_messages.chats, false);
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
                ld7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                rg7 rg7Var = (rg7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = rg7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    rg7Var.p(e, true);
                    return;
                }
            default:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.l((Object[]) obj, i7, false);
                ep7Var.q.remove(i8);
                return;
        }
    }

    public cq1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public cq1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public cq1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
