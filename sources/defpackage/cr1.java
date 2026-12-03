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
public final class cr1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public cr1(es7 es7Var, int i, Object[] objArr, int i2) {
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
        gk5 gk5Var;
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
                ((cw1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                u87 messageObject = ((fm1) obj).getMessageObject();
                cw1 cw1Var = ((gu1) obj2).a.R;
                int f1 = messageObject.f1();
                if (u87.B0(messageObject.k) == cw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                cw1Var.tb(this.b, f1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                md2 md2Var = (md2) obj;
                cw1 cw1Var2 = ((mv1) obj2).a;
                if (cw1Var2.P1 != null) {
                    md2Var.getLocationInWindow(new int[2]);
                    cw1Var2.P1.setTranslationY(a10.A(520.0f, iArr[1] - gk5Var.getTop(), i7));
                    cw1Var2.P1.p(0.0f, (-pl.M(16.0f)) + iArr[0] + i8);
                    cw1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final ql3 ql3Var = (ql3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                rl3 rl3Var = ql3Var.h;
                sl3 sl3Var = ql3Var.i;
                ArrayList arrayList = sl3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    sl3Var.Y0 = null;
                    rl3Var.a.invalidate();
                    int M0 = rl3Var.c.M0();
                    if (M0 == i7 - 1) {
                        rl3Var.c.m(M0).requestLayout();
                    }
                    if (sl3Var.getMessagesController().G2(dialog.id, false)) {
                        sl3Var.getMessagesController().g2();
                        rl3Var.y.D();
                        rl3Var.b(true);
                        return;
                    }
                    ah7 messagesController = sl3Var.getMessagesController();
                    long j = dialog.id;
                    if (sl3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        rl3Var.y.D();
                        rl3Var.b(true);
                    }
                    if (sl3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = mka.l1;
                            if (z) {
                                mka.l1 = !z;
                                SharedPreferences.Editor edit = ah7.e1().edit();
                                edit.putBoolean("archiveHidden", mka.l1);
                                edit.apply();
                            }
                            rl3Var.y.D();
                            if (i8 == 0) {
                                sl3Var.U4(true, true);
                                rl3Var.b(true);
                                sl3Var.I2();
                            } else {
                                rl3Var.b(true);
                                if (!mka.l1 && rl3Var.c.K0() == 0) {
                                    sl3Var.g2 = true;
                                    ol3 ol3Var = rl3Var.a;
                                    if (mka.k1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    ol3Var.A0(0, -pl.M(f), null);
                                }
                            }
                            i4 = ((e) sl3Var).currentAccount;
                            sl3Var.T1.add(0, (TLRPC.Dialog) sl3Var.o3(i4, rl3Var.s, sl3Var.Y2, false).get(0));
                            rl3Var.b(true);
                            pl.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b3) {
                                        case 0:
                                            ql3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            ql3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            pd9 L = rl3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof nh3) {
                                    nh3 nh3Var = (nh3) view;
                                    if (nh3Var.b2.n == 2) {
                                        nh3Var.c2 = true;
                                        nh3Var.d2 = 0.0f;
                                        wtb.u1.P(true, 0.0f);
                                        wtb.u1.start();
                                        nh3Var.invalidate();
                                    }
                                }
                            }
                            pl.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b3) {
                                        case 0:
                                            ql3Var2.i.U4(false, true);
                                            return;
                                        default:
                                            ql3Var2.i.U4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e1 = ah7.e1();
                        if (e1.getBoolean("archivehint_l", false) || mka.l1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView w3 = sl3Var.w3();
                        if (w3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            w3.l(j2, i3, null, new fj7(ql3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (sl3Var.Y2 != 0 && sl3Var.T1.isEmpty()) {
                        rl3Var.a.setEmptyView(null);
                        rl3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                u84 u84Var = ((p84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                u84Var.q1(surface);
                u84Var.U = surface;
                u84Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                dr5 dr5Var = ((nq5) obj2).b;
                if (i7 != 1) {
                    dr5Var.s.b(new hq5(dr5Var, str, (byte) 2));
                }
                es7.f(i8).k(144, str, Integer.valueOf(i7));
                return;
            case 7:
                ah7 ah7Var = (ah7) obj2;
                ah7Var.k1.clear();
                ah7Var.r1.clear();
                pj7 messagesStorage = ah7Var.getMessagesStorage();
                messagesStorage.I();
                ah7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ah7Var.O1().p();
                return;
            case 8:
                jg7 jg7Var = (jg7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                jg7Var.h.k4(photos_photos.users, false);
                jg7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                jg7 jg7Var2 = (jg7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ah7 ah7Var2 = jg7Var2.h;
                ah7Var2.k4(messages_messages.users, false);
                ah7Var2.d4(messages_messages.chats, false);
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
                jg7Var2.d(i7, i8, tL_photos_photos);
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

    public cr1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public cr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public cr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
