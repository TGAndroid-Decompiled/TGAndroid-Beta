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
public final class br1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public br1(es7 es7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = es7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        fk5 fk5Var;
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
                ((bw1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                t87 messageObject = ((em1) obj).getMessageObject();
                bw1 bw1Var = ((fu1) obj2).a.R;
                int e1 = messageObject.e1();
                if (t87.B0(messageObject.k) == bw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                bw1Var.tb(this.b, e1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                ld2 ld2Var = (ld2) obj;
                bw1 bw1Var2 = ((lv1) obj2).a;
                if (bw1Var2.P1 != null) {
                    ld2Var.getLocationInWindow(new int[2]);
                    bw1Var2.P1.setTranslationY(z00.A(520.0f, iArr[1] - fk5Var.getTop(), i7));
                    bw1Var2.P1.p(0.0f, (-ol.M(16.0f)) + iArr[0] + i8);
                    bw1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final pl3 pl3Var = (pl3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                ql3 ql3Var = pl3Var.h;
                rl3 rl3Var = pl3Var.i;
                ArrayList arrayList = rl3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    rl3Var.Y0 = null;
                    ql3Var.a.invalidate();
                    int M0 = ql3Var.c.M0();
                    if (M0 == i7 - 1) {
                        ql3Var.c.m(M0).requestLayout();
                    }
                    if (rl3Var.getMessagesController().F2(dialog.id, false)) {
                        rl3Var.getMessagesController().g2();
                        ql3Var.y.D();
                        ql3Var.b(true);
                        return;
                    }
                    zg7 messagesController = rl3Var.getMessagesController();
                    long j = dialog.id;
                    if (rl3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        ql3Var.y.D();
                        ql3Var.b(true);
                    }
                    if (rl3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = mka.l1;
                            if (z) {
                                mka.l1 = !z;
                                SharedPreferences.Editor edit = zg7.e1().edit();
                                edit.putBoolean("archiveHidden", mka.l1);
                                edit.apply();
                            }
                            ql3Var.y.D();
                            if (i8 == 0) {
                                rl3Var.U4(true, true);
                                ql3Var.b(true);
                                rl3Var.I2();
                            } else {
                                ql3Var.b(true);
                                if (!mka.l1 && ql3Var.c.K0() == 0) {
                                    rl3Var.g2 = true;
                                    nl3 nl3Var = ql3Var.a;
                                    if (mka.k1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    nl3Var.A0(0, -ol.M(f), null);
                                }
                            }
                            i4 = ((e) rl3Var).currentAccount;
                            rl3Var.T1.add(0, (TLRPC.Dialog) rl3Var.o3(i4, ql3Var.s, rl3Var.Y2, false).get(0));
                            ql3Var.b(true);
                            ol.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    pl3 pl3Var2 = pl3Var;
                                    switch (b3) {
                                        case 0:
                                            pl3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            pl3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            pd9 L = ql3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof mh3) {
                                    mh3 mh3Var = (mh3) view;
                                    if (mh3Var.b2.n == 2) {
                                        mh3Var.c2 = true;
                                        mh3Var.d2 = 0.0f;
                                        xtb.u1.O(true, 0.0f);
                                        xtb.u1.start();
                                        mh3Var.invalidate();
                                    }
                                }
                            }
                            ol.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    pl3 pl3Var2 = pl3Var;
                                    switch (b3) {
                                        case 0:
                                            pl3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            pl3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e12 = zg7.e1();
                        if (e12.getBoolean("archivehint_l", false) || mka.l1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e12.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView w3 = rl3Var.w3();
                        if (w3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            w3.l(j2, i3, null, new fj7(pl3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (rl3Var.Y2 != 0 && rl3Var.T1.isEmpty()) {
                        ql3Var.a.setEmptyView(null);
                        ql3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                t84 t84Var = ((o84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                t84Var.q1(surface);
                t84Var.U = surface;
                t84Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                cr5 cr5Var = ((mq5) obj2).b;
                if (i7 != 1) {
                    cr5Var.s.c(new gq5(cr5Var, str, (byte) 2));
                }
                es7.f(i8).k(144, str, Integer.valueOf(i7));
                return;
            case 7:
                zg7 zg7Var = (zg7) obj2;
                zg7Var.i1.clear();
                zg7Var.p1.clear();
                pj7 messagesStorage = zg7Var.getMessagesStorage();
                messagesStorage.I();
                zg7Var.z4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                zg7Var.O1().p();
                return;
            case 8:
                ig7 ig7Var = (ig7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                ig7Var.h.i4(photos_photos.users, false);
                ig7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                ig7 ig7Var2 = (ig7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                zg7 zg7Var2 = ig7Var2.h;
                zg7Var2.i4(messages_messages.users, false);
                zg7Var2.b4(messages_messages.chats, false);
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
                ig7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                pj7 pj7Var = (pj7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = pj7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    pj7Var.p(e, true);
                    return;
                }
            default:
                es7 es7Var = (es7) obj2;
                es7Var.l((Object[]) obj, i7, false);
                es7Var.q.remove(i8);
                return;
        }
    }

    public br1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public br1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public br1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
