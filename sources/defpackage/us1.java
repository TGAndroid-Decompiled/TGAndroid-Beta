package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class us1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public us1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        ns5 ns5Var;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6 = -1;
        int i7 = 0;
        switch (this.a) {
            case 0:
                ((rx1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                return;
            case 1:
                int i8 = this.b;
                int i9 = this.c;
                vh7 messageObject = ((zn1) this.e).getMessageObject();
                rx1 rx1Var = ((tv1) this.d).a.U;
                int i1 = messageObject.i1();
                if (vh7.E0(messageObject.k) == rx1Var.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                rx1Var.Eb(i8, i1, true, i, true, 0, Integer.valueOf(i9), null, null);
                return;
            case 2:
                wf2 wf2Var = (wf2) this.e;
                int i10 = this.b;
                int i11 = this.c;
                rx1 rx1Var2 = ((bx1) this.d).a;
                if (rx1Var2.T1 != null) {
                    wf2Var.getLocationInWindow(new int[2]);
                    rx1Var2.T1.setTranslationY(xr1.h(520.0f, iArr[1] - ns5Var.getTop(), i10));
                    rx1Var2.T1.q(0.0f, (-an.M(16.0f)) + iArr[0] + i11);
                    rx1Var2.T1.y();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                return;
            case 4:
                final xp3 xp3Var = (xp3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i12 = this.b;
                int i13 = this.c;
                yp3 yp3Var = xp3Var.h;
                zp3 zp3Var = xp3Var.i;
                ArrayList arrayList = zp3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i14 = dialog.pinnedNum;
                    zp3Var.b1 = null;
                    yp3Var.a.invalidate();
                    int M0 = yp3Var.c.M0();
                    if (M0 == i12 - 1) {
                        yp3Var.c.m(M0).requestLayout();
                    }
                    if (zp3Var.getMessagesController().K2(dialog.id, false)) {
                        zp3Var.getMessagesController().k2();
                        yp3Var.y.D();
                        yp3Var.b(true);
                        return;
                    }
                    kq7 messagesController = zp3Var.getMessagesController();
                    long j = dialog.id;
                    if (zp3Var.b3 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b = messagesController.b(i2, -1, j);
                    if (b != 2 || i13 != 0) {
                        yp3Var.y.D();
                        yp3Var.b(true);
                    }
                    if (zp3Var.b3 == 0) {
                        if (b == 2) {
                            boolean z = pxa.m1;
                            if (z) {
                                pxa.m1 = !z;
                                SharedPreferences.Editor edit = kq7.g1().edit();
                                edit.putBoolean("archiveHidden", pxa.m1);
                                edit.apply();
                            }
                            yp3Var.y.D();
                            if (i13 == 0) {
                                zp3Var.c5(true, true);
                                yp3Var.b(true);
                                zp3Var.P2();
                            } else {
                                yp3Var.b(true);
                                if (!pxa.m1 && yp3Var.c.K0() == 0) {
                                    zp3Var.j2 = true;
                                    vp3 vp3Var = yp3Var.a;
                                    if (pxa.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    vp3Var.C0(0, -an.M(f), null);
                                }
                            }
                            i4 = ((e) zp3Var).currentAccount;
                            zp3Var.W1.add(0, (TLRPC.Dialog) zp3Var.v3(i4, yp3Var.s, zp3Var.b3, false).get(0));
                            yp3Var.b(true);
                            an.i3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    xp3 xp3Var2 = xp3Var;
                                    switch (b2) {
                                        case 0:
                                            xp3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            xp3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b == 1) {
                            pp9 N = yp3Var.a.N(0);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof vl3) {
                                    vl3 vl3Var = (vl3) view;
                                    if (vl3Var.e2.n == 2) {
                                        vl3Var.f2 = true;
                                        vl3Var.g2 = 0.0f;
                                        ord.s1.P(true, 0.0f);
                                        ord.s1.start();
                                        vl3Var.invalidate();
                                    }
                                }
                            }
                            an.i3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    xp3 xp3Var2 = xp3Var;
                                    switch (b2) {
                                        case 0:
                                            xp3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            xp3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences g1 = kq7.g1();
                        if (g1.getBoolean("archivehint_l", false) || pxa.m1) {
                            i7 = 1;
                        }
                        if (i7 == 0) {
                            g1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView D3 = zp3Var.D3();
                        if (D3 != null) {
                            long j2 = dialog.id;
                            if (i7 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            D3.l(j2, i3, null, new ps7(xp3Var, dialog, i14, (byte) 19));
                        }
                    }
                    if (zp3Var.b3 != 0 && zp3Var.W1.isEmpty()) {
                        yp3Var.a.setEmptyView(null);
                        yp3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                int i15 = this.b;
                int i16 = this.c;
                td4 td4Var = ((nd4) this.d).a;
                Surface surface = new Surface((SurfaceTexture) this.e);
                td4Var.t1(surface);
                td4Var.U = surface;
                td4Var.g1(i15, i16);
                return;
            case 6:
                String str = (String) this.e;
                int i17 = this.b;
                int i18 = this.c;
                nz5 nz5Var = ((xy5) this.d).b;
                if (i17 != 1) {
                    nz5Var.s.b(new ry5(nz5Var, str, (byte) 2));
                }
                e38.f(i18).k(146, str, Integer.valueOf(i17));
                return;
            case 7:
                kq7 kq7Var = (kq7) this.d;
                int i19 = this.b;
                int i20 = this.c;
                kq7Var.n1.clear();
                kq7Var.u1.clear();
                at7 messagesStorage = kq7Var.getMessagesStorage();
                messagesStorage.J();
                kq7Var.H4(true, messagesStorage.w, ((eqc) this.e).pts, i19, i20);
                kq7Var.S1().p();
                return;
            case 8:
                tp7 tp7Var = (tp7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i21 = this.b;
                int i22 = this.c;
                tp7Var.h.q4(photos_photos.users, false);
                tp7Var.d(i21, i22, photos_photos);
                return;
            case 9:
                tp7 tp7Var2 = (tp7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i23 = this.b;
                int i24 = this.c;
                kq7 kq7Var2 = tp7Var2.h;
                kq7Var2.q4(messages_messages.users, false);
                kq7Var2.j4(messages_messages.chats, false);
                TLRPC.TL_photos_photos tL_photos_photos = new TLRPC.TL_photos_photos();
                tL_photos_photos.count = messages_messages.count;
                int i25 = 0;
                while (i7 < messages_messages.messages.size()) {
                    TLRPC.MessageAction messageAction = messages_messages.messages.get(i7).action;
                    if (messageAction != null) {
                        TLRPC.Photo photo = messageAction.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            tL_photos_photos.photos.add(photo);
                            i7++;
                        }
                    }
                    i25++;
                    i7++;
                }
                if (i23 == 0 && messages_messages.messages.size() >= messages_messages.count) {
                    tL_photos_photos.count -= i25;
                }
                tp7Var2.d(i23, i24, tL_photos_photos);
                return;
            case 10:
                at7 at7Var = (at7) this.d;
                int i26 = this.b;
                int i27 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = at7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
                    executeFast.bindInteger(1, i26);
                    executeFast.bindInteger(2, i27);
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
                    at7Var.p(e, true);
                    return;
                }
            case 11:
                e38 e38Var = (e38) this.d;
                int i28 = this.b;
                int i29 = this.c;
                e38Var.l((Object[]) this.e, i28, false);
                e38Var.q.remove(i29);
                return;
            case 12:
                String str2 = (String) this.d;
                int i30 = this.b;
                pu9 pu9Var = (pu9) this.e;
                int i31 = this.c;
                ?? tLObject = new TLObject();
                tLObject.slug = str2;
                xdd xddVar = new xdd();
                xddVar.stargift.add(tLObject);
                ConnectionsManager.getInstance(i30).sendRequest(xddVar, new wm7(pu9Var, i31, i30, str2, (byte) 2));
                return;
            default:
                cwd cwdVar = (cwd) this.d;
                int i32 = this.b;
                int i33 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i32 != cwdVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
                cwdVar.k = -1;
                if (bitmap == null) {
                    cwdVar.h.put(i33, true);
                    cwdVar.a.invalidate();
                    return;
                }
                if (cwdVar.g.size() >= cwdVar.i) {
                    SparseArray sparseArray = cwdVar.g;
                    while (i7 < sparseArray.size()) {
                        if (i6 < 0 || Math.abs(sparseArray.keyAt(i7) - i33) > Math.abs(sparseArray.keyAt(i6) - i33)) {
                            i6 = i7;
                        }
                        i7++;
                    }
                    if (i6 >= 0) {
                        sparseArray.removeAt(i6);
                        Bitmap bitmap2 = ((bwd) sparseArray.valueAt(i6)).a;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                    }
                }
                ?? obj = new Object();
                obj.a = bitmap;
                obj.b = SystemClock.uptimeMillis();
                cwdVar.g.put(i33, obj);
                cwdVar.a.invalidate();
                return;
        }
    }

    public us1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public us1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public us1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
