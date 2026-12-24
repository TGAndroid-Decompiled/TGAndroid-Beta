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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class cr1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public cr1(int i, int i2, String str, String str2) {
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
        in5 in5Var;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6 = -1;
        int i7 = 0;
        switch (this.a) {
            case 0:
                ((zv1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                return;
            case 1:
                int i8 = this.b;
                int i9 = this.c;
                fc7 messageObject = ((im1) this.e).getMessageObject();
                zv1 zv1Var = ((du1) this.d).a.R;
                int i1 = messageObject.i1();
                if (fc7.E0(messageObject.k) == zv1Var.e7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zv1Var.sb(i8, i1, true, i, true, 0, Integer.valueOf(i9), null, null);
                return;
            case 2:
                yd2 yd2Var = (yd2) this.e;
                int i10 = this.b;
                int i11 = this.c;
                zv1 zv1Var2 = ((jv1) this.d).a;
                if (zv1Var2.Q1 != null) {
                    yd2Var.getLocationInWindow(new int[2]);
                    zv1Var2.Q1.setTranslationY(xr1.k(520.0f, iArr[1] - in5Var.getTop(), i10));
                    zv1Var2.Q1.p(0.0f, (-bm.M(16.0f)) + iArr[0] + i11);
                    zv1Var2.Q1.x();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(this.b, (String) this.d, (String) this.e, this.c);
                return;
            case 4:
                final mm3 mm3Var = (mm3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i12 = this.b;
                int i13 = this.c;
                nm3 nm3Var = mm3Var.h;
                om3 om3Var = mm3Var.i;
                ArrayList arrayList = om3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i14 = dialog.pinnedNum;
                    om3Var.Y0 = null;
                    nm3Var.a.invalidate();
                    int M0 = nm3Var.c.M0();
                    if (M0 == i12 - 1) {
                        nm3Var.c.m(M0).requestLayout();
                    }
                    if (om3Var.getMessagesController().H2(dialog.id, false)) {
                        om3Var.getMessagesController().i2();
                        nm3Var.y.D();
                        nm3Var.b(true);
                        return;
                    }
                    pk7 messagesController = om3Var.getMessagesController();
                    long j = dialog.id;
                    if (om3Var.Y2 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b = messagesController.b(i2, -1, j);
                    if (b != 2 || i13 != 0) {
                        nm3Var.y.D();
                        nm3Var.b(true);
                    }
                    if (om3Var.Y2 == 0) {
                        if (b == 2) {
                            boolean z = hqa.n1;
                            if (z) {
                                hqa.n1 = !z;
                                SharedPreferences.Editor edit = pk7.e1().edit();
                                edit.putBoolean("archiveHidden", hqa.n1);
                                edit.apply();
                            }
                            nm3Var.y.D();
                            if (i13 == 0) {
                                om3Var.V4(true, true);
                                nm3Var.b(true);
                                om3Var.I2();
                            } else {
                                nm3Var.b(true);
                                if (!hqa.n1 && nm3Var.c.K0() == 0) {
                                    om3Var.g2 = true;
                                    km3 km3Var = nm3Var.a;
                                    if (hqa.m1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    km3Var.C0(0, -bm.M(f), null);
                                }
                            }
                            i4 = ((e) om3Var).currentAccount;
                            om3Var.T1.add(0, (TLRPC.Dialog) om3Var.o3(i4, nm3Var.s, om3Var.Y2, false).get(0));
                            nm3Var.b(true);
                            bm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    mm3 mm3Var2 = mm3Var;
                                    switch (b2) {
                                        case 0:
                                            mm3Var2.i.V4(false, true);
                                            return;
                                        default:
                                            mm3Var2.i.V4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b == 1) {
                            cj9 N = nm3Var.a.N(0);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof ii3) {
                                    ii3 ii3Var = (ii3) view;
                                    if (ii3Var.a2.n == 2) {
                                        ii3Var.b2 = true;
                                        ii3Var.c2 = 0.0f;
                                        p0c.s1.P(true, 0.0f);
                                        p0c.s1.start();
                                        ii3Var.invalidate();
                                    }
                                }
                            }
                            bm.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    mm3 mm3Var2 = mm3Var;
                                    switch (b2) {
                                        case 0:
                                            mm3Var2.i.V4(false, true);
                                            return;
                                        default:
                                            mm3Var2.i.V4(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e1 = pk7.e1();
                        if (e1.getBoolean("archivehint_l", false) || hqa.n1) {
                            i7 = 1;
                        }
                        if (i7 == 0) {
                            e1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView w3 = om3Var.w3();
                        if (w3 != null) {
                            long j2 = dialog.id;
                            if (i7 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            w3.l(j2, i3, null, new um7(mm3Var, dialog, i14, (byte) 19));
                        }
                    }
                    if (om3Var.Y2 != 0 && om3Var.T1.isEmpty()) {
                        nm3Var.a.setEmptyView(null);
                        nm3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                int i15 = this.b;
                int i16 = this.c;
                o94 o94Var = ((j94) this.d).a;
                Surface surface = new Surface((SurfaceTexture) this.e);
                o94Var.q1(surface);
                o94Var.U = surface;
                o94Var.f1(i15, i16);
                return;
            case 6:
                String str = (String) this.e;
                int i17 = this.b;
                int i18 = this.c;
                fu5 fu5Var = ((pt5) this.d).b;
                if (i17 != 1) {
                    fu5Var.s.b(new jt5(fu5Var, str, (byte) 2));
                }
                xw7.f(i18).k(146, str, Integer.valueOf(i17));
                return;
            case 7:
                pk7 pk7Var = (pk7) this.d;
                int i19 = this.b;
                int i20 = this.c;
                pk7Var.k1.clear();
                pk7Var.r1.clear();
                en7 messagesStorage = pk7Var.getMessagesStorage();
                messagesStorage.I();
                pk7Var.D4(true, messagesStorage.w, ((TLRPC.updates_Difference) this.e).pts, i19, i20);
                pk7Var.Q1().p();
                return;
            case 8:
                yj7 yj7Var = (yj7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i21 = this.b;
                int i22 = this.c;
                yj7Var.h.m4(photos_photos.users, false);
                yj7Var.d(i21, i22, photos_photos);
                return;
            case 9:
                yj7 yj7Var2 = (yj7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i23 = this.b;
                int i24 = this.c;
                pk7 pk7Var2 = yj7Var2.h;
                pk7Var2.m4(messages_messages.users, false);
                pk7Var2.f4(messages_messages.chats, false);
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
                yj7Var2.d(i23, i24, tL_photos_photos);
                return;
            case 10:
                en7 en7Var = (en7) this.d;
                int i26 = this.b;
                int i27 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = en7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    en7Var.p(e, true);
                    return;
                }
            case 11:
                xw7 xw7Var = (xw7) this.d;
                int i28 = this.b;
                int i29 = this.c;
                xw7Var.l((Object[]) this.e, i28, false);
                xw7Var.q.remove(i29);
                return;
            case 12:
                String str2 = (String) this.d;
                int i30 = this.b;
                co9 co9Var = (co9) this.e;
                int i31 = this.c;
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = str2;
                TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
                tLMethod_payments_getSavedStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                ConnectionsManager.getInstance(i30).sendRequest(tLMethod_payments_getSavedStarGift, new fh7(co9Var, i31, i30, str2, (byte) 2));
                return;
            default:
                a5c a5cVar = (a5c) this.d;
                int i32 = this.b;
                int i33 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i32 != a5cVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
                a5cVar.k = -1;
                if (bitmap == null) {
                    a5cVar.h.put(i33, true);
                    a5cVar.a.invalidate();
                    return;
                }
                if (a5cVar.g.size() >= a5cVar.i) {
                    SparseArray sparseArray = a5cVar.g;
                    while (i7 < sparseArray.size()) {
                        if (i6 < 0 || Math.abs(sparseArray.keyAt(i7) - i33) > Math.abs(sparseArray.keyAt(i6) - i33)) {
                            i6 = i7;
                        }
                        i7++;
                    }
                    if (i6 >= 0) {
                        sparseArray.removeAt(i6);
                        Bitmap bitmap2 = ((z4c) sparseArray.valueAt(i6)).a;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                    }
                }
                ?? obj = new Object();
                obj.a = bitmap;
                obj.b = SystemClock.uptimeMillis();
                a5cVar.g.put(i33, obj);
                a5cVar.a.invalidate();
                return;
        }
    }

    public cr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public cr1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public cr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
