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

    public cq1(lq7 lq7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = lq7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        ni5 ni5Var;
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
                a77 messageObject = ((fl1) obj).getMessageObject();
                cv1 cv1Var = ((gt1) obj2).a.R;
                int e1 = messageObject.e1();
                if (a77.B0(messageObject.k) == cv1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                cv1Var.sb(this.b, e1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                fc2 fc2Var = (fc2) obj;
                cv1 cv1Var2 = ((mu1) obj2).a;
                if (cv1Var2.P1 != null) {
                    fc2Var.getLocationInWindow(new int[2]);
                    cv1Var2.P1.setTranslationY(b00.A(520.0f, iArr[1] - ni5Var.getTop(), i7));
                    cv1Var2.P1.p(0.0f, (-hl.M(16.0f)) + iArr[0] + i8);
                    cv1Var2.P1.w();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final ek3 ek3Var = (ek3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                fk3 fk3Var = ek3Var.h;
                gk3 gk3Var = ek3Var.i;
                ArrayList arrayList = gk3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    gk3Var.Y0 = null;
                    fk3Var.a.invalidate();
                    int M0 = fk3Var.c.M0();
                    if (M0 == i7 - 1) {
                        fk3Var.c.m(M0).requestLayout();
                    }
                    if (gk3Var.getMessagesController().G2(dialog.id, false)) {
                        gk3Var.getMessagesController().g2();
                        fk3Var.y.D();
                        fk3Var.b(true);
                        return;
                    }
                    ef7 messagesController = gk3Var.getMessagesController();
                    long j = dialog.id;
                    if (gk3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        fk3Var.y.D();
                        fk3Var.b(true);
                    }
                    if (gk3Var.Y2 == 0) {
                        if (b2 == 2) {
                            boolean z = qia.m1;
                            if (z) {
                                qia.m1 = !z;
                                SharedPreferences.Editor edit = ef7.e1().edit();
                                edit.putBoolean("archiveHidden", qia.m1);
                                edit.apply();
                            }
                            fk3Var.y.D();
                            if (i8 == 0) {
                                gk3Var.T4(true, true);
                                fk3Var.b(true);
                                gk3Var.H2();
                            } else {
                                fk3Var.b(true);
                                if (!qia.m1 && fk3Var.c.K0() == 0) {
                                    gk3Var.g2 = true;
                                    ck3 ck3Var = fk3Var.a;
                                    if (qia.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    ck3Var.z0(0, -hl.M(f), null);
                                }
                            }
                            i4 = ((e) gk3Var).currentAccount;
                            gk3Var.T1.add(0, (TLRPC.Dialog) gk3Var.n3(i4, fk3Var.s, gk3Var.Y2, false).get(0));
                            fk3Var.b(true);
                            hl.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    ek3 ek3Var2 = ek3Var;
                                    switch (b3) {
                                        case 0:
                                            ek3Var2.i.T4(false, true);
                                            return;
                                        default:
                                            ek3Var2.i.T4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            ub9 L = fk3Var.a.L(0);
                            if (L != null) {
                                View view = L.a;
                                if (view instanceof ag3) {
                                    ag3 ag3Var = (ag3) view;
                                    if (ag3Var.b2.n == 2) {
                                        ag3Var.c2 = true;
                                        ag3Var.d2 = 0.0f;
                                        xrb.u1.O(true, 0.0f);
                                        xrb.u1.start();
                                        ag3Var.invalidate();
                                    }
                                }
                            }
                            hl.e3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    ek3 ek3Var2 = ek3Var;
                                    switch (b3) {
                                        case 0:
                                            ek3Var2.i.T4(false, true);
                                            return;
                                        default:
                                            ek3Var2.i.T4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e12 = ef7.e1();
                        if (e12.getBoolean("archivehint_l", false) || qia.m1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e12.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView v3 = gk3Var.v3();
                        if (v3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            v3.l(j2, i3, null, new lh7(ek3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (gk3Var.Y2 != 0 && gk3Var.T1.isEmpty()) {
                        fk3Var.a.setEmptyView(null);
                        fk3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                d74 d74Var = ((y64) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                d74Var.q1(surface);
                d74Var.U = surface;
                d74Var.f1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                lp5 lp5Var = ((vo5) obj2).b;
                if (i7 != 1) {
                    lp5Var.s.c(new po5(lp5Var, str, (byte) 2));
                }
                lq7.f(i8).k(144, str, Integer.valueOf(i7));
                return;
            case 7:
                ef7 ef7Var = (ef7) obj2;
                ef7Var.i1.clear();
                ef7Var.p1.clear();
                uh7 messagesStorage = ef7Var.getMessagesStorage();
                messagesStorage.I();
                ef7Var.A4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ef7Var.O1().p();
                return;
            case 8:
                ne7 ne7Var = (ne7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                ne7Var.h.j4(photos_photos.users, false);
                ne7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                ne7 ne7Var2 = (ne7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ef7 ef7Var2 = ne7Var2.h;
                ef7Var2.j4(messages_messages.users, false);
                ef7Var2.c4(messages_messages.chats, false);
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
                ne7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                uh7 uh7Var = (uh7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = uh7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    uh7Var.p(e, true);
                    return;
                }
            default:
                lq7 lq7Var = (lq7) obj2;
                lq7Var.l((Object[]) obj, i7, false);
                lq7Var.q.remove(i8);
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
