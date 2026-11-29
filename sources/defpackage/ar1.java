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
public final class ar1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public ar1(op7 op7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = op7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        ei5 ei5Var;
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
                ((zv1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                s67 messageObject = ((dm1) obj).getMessageObject();
                zv1 zv1Var = ((du1) obj2).a.R;
                int e1 = messageObject.e1();
                if (s67.B0(messageObject.k) == zv1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zv1Var.tb(this.b, e1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                bd2 bd2Var = (bd2) obj;
                zv1 zv1Var2 = ((jv1) obj2).a;
                if (zv1Var2.P1 != null) {
                    bd2Var.getLocationInWindow(new int[2]);
                    zv1Var2.P1.setTranslationY(b10.A(520.0f, iArr[1] - ei5Var.getTop(), i7));
                    zv1Var2.P1.p(0.0f, (-hm.L(16.0f)) + iArr[0] + i8);
                    zv1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final zk3 zk3Var = (zk3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                al3 al3Var = zk3Var.h;
                bl3 bl3Var = zk3Var.i;
                ArrayList arrayList = bl3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    bl3Var.Y0 = null;
                    al3Var.a.invalidate();
                    int M0 = al3Var.c.M0();
                    if (M0 == i7 - 1) {
                        al3Var.c.m(M0).requestLayout();
                    }
                    if (bl3Var.getMessagesController().H2(dialog.id, false)) {
                        bl3Var.getMessagesController().h2();
                        al3Var.y.D();
                        al3Var.b(true);
                        return;
                    }
                    ye7 messagesController = bl3Var.getMessagesController();
                    long j = dialog.id;
                    if (bl3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        al3Var.y.D();
                        al3Var.b(true);
                    }
                    if (bl3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = rha.m1;
                            if (z) {
                                rha.m1 = !z;
                                SharedPreferences.Editor edit = ye7.f1().edit();
                                edit.putBoolean("archiveHidden", rha.m1);
                                edit.apply();
                            }
                            al3Var.y.D();
                            if (i8 == 0) {
                                bl3Var.U4(true, true);
                                al3Var.b(true);
                                bl3Var.I2();
                            } else {
                                al3Var.b(true);
                                if (!rha.m1 && al3Var.c.K0() == 0) {
                                    bl3Var.g2 = true;
                                    xk3 xk3Var = al3Var.a;
                                    if (rha.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    xk3Var.y0(0, -hm.L(f), null);
                                }
                            }
                            i4 = ((e) bl3Var).currentAccount;
                            bl3Var.T1.add(0, (TLRPC.Dialog) bl3Var.o3(i4, al3Var.s, bl3Var.Y2, false).get(0));
                            al3Var.b(true);
                            hm.d3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    zk3 zk3Var2 = zk3Var;
                                    switch (b3) {
                                        case 0:
                                            zk3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            zk3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            xa9 L = al3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof xg3) {
                                    xg3 xg3Var = (xg3) view;
                                    if (xg3Var.b2.n == 2) {
                                        xg3Var.c2 = true;
                                        xg3Var.d2 = 0.0f;
                                        brb.u1.O(true, 0.0f);
                                        brb.u1.start();
                                        xg3Var.invalidate();
                                    }
                                }
                            }
                            hm.d3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    zk3 zk3Var2 = zk3Var;
                                    switch (b3) {
                                        case 0:
                                            zk3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            zk3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences f1 = ye7.f1();
                        if (f1.getBoolean("archivehint_l", false) || rha.m1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            f1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView w3 = bl3Var.w3();
                        if (w3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            w3.l(j2, i3, null, new eh7(zk3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (bl3Var.Y2 != 0 && bl3Var.T1.isEmpty()) {
                        al3Var.a.setEmptyView(null);
                        al3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                v74 v74Var = ((q74) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                v74Var.q1(surface);
                v74Var.U = surface;
                v74Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                dp5 dp5Var = ((mo5) obj2).b;
                if (i7 != 1) {
                    dp5Var.s.c(new go5(dp5Var, str, (byte) 2));
                }
                op7.f(i8).k(144, str, Integer.valueOf(i7));
                return;
            case 7:
                ye7 ye7Var = (ye7) obj2;
                ye7Var.i1.clear();
                ye7Var.p1.clear();
                nh7 messagesStorage = ye7Var.getMessagesStorage();
                messagesStorage.I();
                ye7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ye7Var.P1().p();
                return;
            case 8:
                he7 he7Var = (he7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                he7Var.h.k4(photos_photos.users, false);
                he7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                he7 he7Var2 = (he7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ye7 ye7Var2 = he7Var2.h;
                ye7Var2.k4(messages_messages.users, false);
                ye7Var2.d4(messages_messages.chats, false);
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
                he7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                nh7 nh7Var = (nh7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = nh7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    nh7Var.p(e, true);
                    return;
                }
            default:
                op7 op7Var = (op7) obj2;
                op7Var.l((Object[]) obj, i7, false);
                op7Var.q.remove(i8);
                return;
        }
    }

    public ar1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public ar1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public ar1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
