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
public final class at1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public at1(int i, int i2, String str, String str2) {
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
        ws5 ws5Var;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6 = -1;
        int i7 = 0;
        switch (this.a) {
            case 0:
                ((yx1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                return;
            case 1:
                int i8 = this.b;
                int i9 = this.c;
                fi7 messageObject = ((fo1) this.e).getMessageObject();
                yx1 yx1Var = ((aw1) this.d).a.U;
                int i1 = messageObject.i1();
                if (fi7.E0(messageObject.k) == yx1Var.h7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yx1Var.Ab(i8, i1, true, i, true, 0, Integer.valueOf(i9), null, null);
                return;
            case 2:
                eg2 eg2Var = (eg2) this.e;
                int i10 = this.b;
                int i11 = this.c;
                yx1 yx1Var2 = ((ix1) this.d).a;
                if (yx1Var2.T1 != null) {
                    eg2Var.getLocationInWindow(new int[2]);
                    yx1Var2.T1.setTranslationY(ds1.h(520.0f, iArr[1] - ws5Var.getTop(), i10));
                    yx1Var2.T1.q(0.0f, (-cn.M(16.0f)) + iArr[0] + i11);
                    yx1Var2.T1.y();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(this.b, (String) this.d, (String) this.e, this.c);
                return;
            case 4:
                final eq3 eq3Var = (eq3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i12 = this.b;
                int i13 = this.c;
                fq3 fq3Var = eq3Var.h;
                gq3 gq3Var = eq3Var.i;
                ArrayList arrayList = gq3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i14 = dialog.pinnedNum;
                    gq3Var.b1 = null;
                    fq3Var.a.invalidate();
                    int M0 = fq3Var.c.M0();
                    if (M0 == i12 - 1) {
                        fq3Var.c.m(M0).requestLayout();
                    }
                    if (gq3Var.getMessagesController().J2(dialog.id, false)) {
                        gq3Var.getMessagesController().j2();
                        fq3Var.y.D();
                        fq3Var.b(true);
                        return;
                    }
                    pq7 messagesController = gq3Var.getMessagesController();
                    long j = dialog.id;
                    if (gq3Var.b3 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b = messagesController.b(i2, -1, j);
                    if (b != 2 || i13 != 0) {
                        fq3Var.y.D();
                        fq3Var.b(true);
                    }
                    if (gq3Var.b3 == 0) {
                        if (b == 2) {
                            boolean z = yxa.m1;
                            if (z) {
                                yxa.m1 = !z;
                                SharedPreferences.Editor edit = pq7.f1().edit();
                                edit.putBoolean("archiveHidden", yxa.m1);
                                edit.apply();
                            }
                            fq3Var.y.D();
                            if (i13 == 0) {
                                gq3Var.c5(true, true);
                                fq3Var.b(true);
                                gq3Var.P2();
                            } else {
                                fq3Var.b(true);
                                if (!yxa.m1 && fq3Var.c.K0() == 0) {
                                    gq3Var.j2 = true;
                                    cq3 cq3Var = fq3Var.a;
                                    if (yxa.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    cq3Var.C0(0, -cn.M(f), null);
                                }
                            }
                            i4 = ((e) gq3Var).currentAccount;
                            gq3Var.W1.add(0, (TLRPC.Dialog) gq3Var.v3(i4, fq3Var.s, gq3Var.b3, false).get(0));
                            fq3Var.b(true);
                            cn.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    eq3 eq3Var2 = eq3Var;
                                    switch (b2) {
                                        case 0:
                                            eq3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            eq3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b == 1) {
                            vp9 N = fq3Var.a.N(0);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof cm3) {
                                    cm3 cm3Var = (cm3) view;
                                    if (cm3Var.d2.n == 2) {
                                        cm3Var.e2 = true;
                                        cm3Var.f2 = 0.0f;
                                        l8c.s1.P(true, 0.0f);
                                        l8c.s1.start();
                                        cm3Var.invalidate();
                                    }
                                }
                            }
                            cn.h3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    eq3 eq3Var2 = eq3Var;
                                    switch (b2) {
                                        case 0:
                                            eq3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            eq3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences f1 = pq7.f1();
                        if (f1.getBoolean("archivehint_l", false) || yxa.m1) {
                            i7 = 1;
                        }
                        if (i7 == 0) {
                            f1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView D3 = gq3Var.D3();
                        if (D3 != null) {
                            long j2 = dialog.id;
                            if (i7 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            D3.l(j2, i3, null, new us7(eq3Var, dialog, i14, (byte) 19));
                        }
                    }
                    if (gq3Var.b3 != 0 && gq3Var.W1.isEmpty()) {
                        fq3Var.a.setEmptyView(null);
                        fq3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                int i15 = this.b;
                int i16 = this.c;
                ae4 ae4Var = ((ud4) this.d).a;
                Surface surface = new Surface((SurfaceTexture) this.e);
                ae4Var.t1(surface);
                ae4Var.U = surface;
                ae4Var.g1(i15, i16);
                return;
            case 6:
                String str = (String) this.e;
                int i17 = this.b;
                int i18 = this.c;
                wz5 wz5Var = ((gz5) this.d).b;
                if (i17 != 1) {
                    wz5Var.s.b(new az5(wz5Var, str, (byte) 2));
                }
                j38.f(i18).k(146, str, Integer.valueOf(i17));
                return;
            case 7:
                pq7 pq7Var = (pq7) this.d;
                int i19 = this.b;
                int i20 = this.c;
                pq7Var.n1.clear();
                pq7Var.u1.clear();
                et7 messagesStorage = pq7Var.getMessagesStorage();
                messagesStorage.I();
                pq7Var.F4(true, messagesStorage.w, ((TLRPC.updates_Difference) this.e).pts, i19, i20);
                pq7Var.R1().p();
                return;
            case 8:
                yp7 yp7Var = (yp7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i21 = this.b;
                int i22 = this.c;
                yp7Var.h.o4(photos_photos.users, false);
                yp7Var.d(i21, i22, photos_photos);
                return;
            case 9:
                yp7 yp7Var2 = (yp7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i23 = this.b;
                int i24 = this.c;
                pq7 pq7Var2 = yp7Var2.h;
                pq7Var2.o4(messages_messages.users, false);
                pq7Var2.h4(messages_messages.chats, false);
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
                yp7Var2.d(i23, i24, tL_photos_photos);
                return;
            case 10:
                et7 et7Var = (et7) this.d;
                int i26 = this.b;
                int i27 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = et7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    et7Var.p(e, true);
                    return;
                }
            case 11:
                j38 j38Var = (j38) this.d;
                int i28 = this.b;
                int i29 = this.c;
                j38Var.l((Object[]) this.e, i28, false);
                j38Var.q.remove(i29);
                return;
            case 12:
                String str2 = (String) this.d;
                int i30 = this.b;
                vh9 vh9Var = (vh9) this.e;
                int i31 = this.c;
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = str2;
                TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
                tLMethod_payments_getSavedStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                ConnectionsManager.getInstance(i30).sendRequest(tLMethod_payments_getSavedStarGift, new fn7(vh9Var, i31, i30, str2, (byte) 2));
                return;
            default:
                ycc yccVar = (ycc) this.d;
                int i32 = this.b;
                int i33 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i32 != yccVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
                yccVar.k = -1;
                if (bitmap == null) {
                    yccVar.h.put(i33, true);
                    yccVar.a.invalidate();
                    return;
                }
                if (yccVar.g.size() >= yccVar.i) {
                    SparseArray sparseArray = yccVar.g;
                    while (i7 < sparseArray.size()) {
                        if (i6 < 0 || Math.abs(sparseArray.keyAt(i7) - i33) > Math.abs(sparseArray.keyAt(i6) - i33)) {
                            i6 = i7;
                        }
                        i7++;
                    }
                    if (i6 >= 0) {
                        sparseArray.removeAt(i6);
                        Bitmap bitmap2 = ((xcc) sparseArray.valueAt(i6)).a;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                    }
                }
                ?? obj = new Object();
                obj.a = bitmap;
                obj.b = SystemClock.uptimeMillis();
                yccVar.g.put(i33, obj);
                yccVar.a.invalidate();
                return;
        }
    }

    public at1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public at1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public at1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
