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
public final class oq1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public oq1(nr7 nr7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = nr7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        lj5 lj5Var;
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
                ((ov1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                a87 messageObject = ((rl1) obj).getMessageObject();
                ov1 ov1Var = ((st1) obj2).a.R;
                int e1 = messageObject.e1();
                if (a87.B0(messageObject.k) == ov1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                ov1Var.sb(this.b, e1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                yc2 yc2Var = (yc2) obj;
                ov1 ov1Var2 = ((yu1) obj2).a;
                if (ov1Var2.P1 != null) {
                    yc2Var.getLocationInWindow(new int[2]);
                    ov1Var2.P1.setTranslationY(m00.A(520.0f, iArr[1] - lj5Var.getTop(), i7));
                    ov1Var2.P1.p(0.0f, (-gl.M(16.0f)) + iArr[0] + i8);
                    ov1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final wk3 wk3Var = (wk3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                xk3 xk3Var = wk3Var.h;
                yk3 yk3Var = wk3Var.i;
                ArrayList arrayList = yk3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    yk3Var.Y0 = null;
                    xk3Var.a.invalidate();
                    int M0 = xk3Var.c.M0();
                    if (M0 == i7 - 1) {
                        xk3Var.c.m(M0).requestLayout();
                    }
                    if (yk3Var.getMessagesController().G2(dialog.id, false)) {
                        yk3Var.getMessagesController().g2();
                        xk3Var.y.D();
                        xk3Var.b(true);
                        return;
                    }
                    fg7 messagesController = yk3Var.getMessagesController();
                    long j = dialog.id;
                    if (yk3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        xk3Var.y.D();
                        xk3Var.b(true);
                    }
                    if (yk3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = vja.m1;
                            if (z) {
                                vja.m1 = !z;
                                SharedPreferences.Editor edit = fg7.e1().edit();
                                edit.putBoolean("archiveHidden", vja.m1);
                                edit.apply();
                            }
                            xk3Var.y.D();
                            if (i8 == 0) {
                                yk3Var.T4(true, true);
                                xk3Var.b(true);
                                yk3Var.H2();
                            } else {
                                xk3Var.b(true);
                                if (!vja.m1 && xk3Var.c.K0() == 0) {
                                    yk3Var.g2 = true;
                                    uk3 uk3Var = xk3Var.a;
                                    if (vja.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    uk3Var.A0(0, -gl.M(f), null);
                                }
                            }
                            i4 = ((e) yk3Var).currentAccount;
                            yk3Var.T1.add(0, (TLRPC.Dialog) yk3Var.n3(i4, xk3Var.s, yk3Var.Y2, false).get(0));
                            xk3Var.b(true);
                            gl.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    wk3 wk3Var2 = wk3Var;
                                    switch (b3) {
                                        case 0:
                                            wk3Var2.i.T4(false, true);
                                            return;
                                        default:
                                            wk3Var2.i.T4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            yc9 L = xk3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof tg3) {
                                    tg3 tg3Var = (tg3) view;
                                    if (tg3Var.b2.n == 2) {
                                        tg3Var.c2 = true;
                                        tg3Var.d2 = 0.0f;
                                        ctb.u1.O(true, 0.0f);
                                        ctb.u1.start();
                                        tg3Var.invalidate();
                                    }
                                }
                            }
                            gl.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    wk3 wk3Var2 = wk3Var;
                                    switch (b3) {
                                        case 0:
                                            wk3Var2.i.T4(false, true);
                                            return;
                                        default:
                                            wk3Var2.i.T4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e12 = fg7.e1();
                        if (e12.getBoolean("archivehint_l", false) || vja.m1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e12.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView v3 = yk3Var.v3();
                        if (v3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            v3.l(j2, i3, null, new mi7(wk3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (yk3Var.Y2 != 0 && yk3Var.T1.isEmpty()) {
                        xk3Var.a.setEmptyView(null);
                        xk3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                z74 z74Var = ((u74) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                z74Var.q1(surface);
                z74Var.U = surface;
                z74Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                iq5 iq5Var = ((sp5) obj2).b;
                if (i7 != 1) {
                    iq5Var.s.c(new mp5(iq5Var, str, (byte) 2));
                }
                nr7.f(i8).k(144, str, Integer.valueOf(i7));
                return;
            case 7:
                fg7 fg7Var = (fg7) obj2;
                fg7Var.i1.clear();
                fg7Var.p1.clear();
                vi7 messagesStorage = fg7Var.getMessagesStorage();
                messagesStorage.I();
                fg7Var.A4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                fg7Var.O1().p();
                return;
            case 8:
                of7 of7Var = (of7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                of7Var.h.j4(photos_photos.users, false);
                of7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                of7 of7Var2 = (of7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                fg7 fg7Var2 = of7Var2.h;
                fg7Var2.j4(messages_messages.users, false);
                fg7Var2.c4(messages_messages.chats, false);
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
                of7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                vi7 vi7Var = (vi7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = vi7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    vi7Var.p(e, true);
                    return;
                }
            default:
                nr7 nr7Var = (nr7) obj2;
                nr7Var.l((Object[]) obj, i7, false);
                nr7Var.q.remove(i8);
                return;
        }
    }

    public oq1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public oq1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public oq1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
