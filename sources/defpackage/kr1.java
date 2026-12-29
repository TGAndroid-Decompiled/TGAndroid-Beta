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
public final class kr1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public kr1(int i, int i2, String str, String str2) {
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
        an5 an5Var;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6 = -1;
        int i7 = 0;
        switch (this.a) {
            case 0:
                ((yv1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                return;
            case 1:
                int i8 = this.b;
                int i9 = this.c;
                dc7 messageObject = ((pm1) this.e).getMessageObject();
                yv1 yv1Var = ((fu1) this.d).a.U;
                int j1 = messageObject.j1();
                if (dc7.E0(messageObject.k) == yv1Var.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yv1Var.Eb(i8, j1, true, i, true, 0, Integer.valueOf(i9), null, null);
                return;
            case 2:
                pd2 pd2Var = (pd2) this.e;
                int i10 = this.b;
                int i11 = this.c;
                yv1 yv1Var2 = ((kv1) this.d).a;
                if (yv1Var2.T1 != null) {
                    pd2Var.getLocationInWindow(new int[2]);
                    yv1Var2.T1.setTranslationY(oq1.h(520.0f, iArr[1] - an5Var.getTop(), i10));
                    yv1Var2.T1.q(0.0f, (-nm.M(16.0f)) + iArr[0] + i11);
                    yv1Var2.T1.y();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                return;
            case 4:
                final ym3 ym3Var = (ym3) this.d;
                g0c g0cVar = (g0c) this.e;
                int i12 = this.b;
                int i13 = this.c;
                zm3 zm3Var = ym3Var.h;
                an3 an3Var = ym3Var.i;
                ArrayList arrayList = an3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(g0cVar);
                    int i14 = g0cVar.pinnedNum;
                    an3Var.b1 = null;
                    zm3Var.a.invalidate();
                    int M0 = zm3Var.c.M0();
                    if (M0 == i12 - 1) {
                        zm3Var.c.m(M0).requestLayout();
                    }
                    if (an3Var.getMessagesController().K2(g0cVar.id, false)) {
                        an3Var.getMessagesController().k2();
                        zm3Var.y.D();
                        zm3Var.b(true);
                        return;
                    }
                    mk7 messagesController = an3Var.getMessagesController();
                    long j = g0cVar.id;
                    if (an3Var.b3 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b = messagesController.b(i2, -1, j);
                    if (b != 2 || i13 != 0) {
                        zm3Var.y.D();
                        zm3Var.b(true);
                    }
                    if (an3Var.b3 == 0) {
                        if (b == 2) {
                            boolean z = apa.m1;
                            if (z) {
                                apa.m1 = !z;
                                SharedPreferences.Editor edit = mk7.g1().edit();
                                edit.putBoolean("archiveHidden", apa.m1);
                                edit.apply();
                            }
                            zm3Var.y.D();
                            if (i13 == 0) {
                                an3Var.c5(true, true);
                                zm3Var.b(true);
                                an3Var.P2();
                            } else {
                                zm3Var.b(true);
                                if (!apa.m1 && zm3Var.c.K0() == 0) {
                                    an3Var.j2 = true;
                                    wm3 wm3Var = zm3Var.a;
                                    if (apa.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    wm3Var.C0(0, -nm.M(f), null);
                                }
                            }
                            i4 = ((e) an3Var).currentAccount;
                            an3Var.W1.add(0, (g0c) an3Var.v3(i4, zm3Var.s, an3Var.b3, false).get(0));
                            zm3Var.b(true);
                            nm.i3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    ym3 ym3Var2 = ym3Var;
                                    switch (b2) {
                                        case 0:
                                            ym3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            ym3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b == 1) {
                            ci9 N = zm3Var.a.N(0);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof yi3) {
                                    yi3 yi3Var = (yi3) view;
                                    if (yi3Var.e2.n == 2) {
                                        yi3Var.f2 = true;
                                        yi3Var.g2 = 0.0f;
                                        yle.s1.P(true, 0.0f);
                                        yle.s1.start();
                                        yi3Var.invalidate();
                                    }
                                }
                            }
                            nm.i3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    ym3 ym3Var2 = ym3Var;
                                    switch (b2) {
                                        case 0:
                                            ym3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            ym3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences g1 = mk7.g1();
                        if (g1.getBoolean("archivehint_l", false) || apa.m1) {
                            i7 = 1;
                        }
                        if (i7 == 0) {
                            g1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView D3 = an3Var.D3();
                        if (D3 != null) {
                            long j2 = g0cVar.id;
                            if (i7 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            D3.l(j2, i3, null, new qm7(ym3Var, g0cVar, i14, (byte) 19));
                        }
                    }
                    if (an3Var.b3 != 0 && an3Var.W1.isEmpty()) {
                        zm3Var.a.setEmptyView(null);
                        zm3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                int i15 = this.b;
                int i16 = this.c;
                fa4 fa4Var = ((z94) this.d).a;
                Surface surface = new Surface((SurfaceTexture) this.e);
                fa4Var.t1(surface);
                fa4Var.U = surface;
                fa4Var.g1(i15, i16);
                return;
            case 6:
                String str = (String) this.e;
                int i17 = this.b;
                int i18 = this.c;
                zt5 zt5Var = (zt5) ((ne) this.d).c;
                if (i17 != 1) {
                    zt5Var.s.b(new et5(zt5Var, str, (byte) 2));
                }
                ex7.f(i18).k(146, str, Integer.valueOf(i17));
                return;
            case 7:
                mk7 mk7Var = (mk7) this.d;
                int i19 = this.b;
                int i20 = this.c;
                mk7Var.n1.clear();
                mk7Var.u1.clear();
                cn7 messagesStorage = mk7Var.getMessagesStorage();
                messagesStorage.K();
                mk7Var.F4(true, messagesStorage.w, ((zkd) this.e).pts, i19, i20);
                mk7Var.S1().p();
                return;
            case 8:
                vj7 vj7Var = (vj7) this.d;
                qjd qjdVar = (qjd) this.e;
                int i21 = this.b;
                int i22 = this.c;
                vj7Var.h.o4(qjdVar.users, false);
                vj7Var.d(i21, i22, qjdVar);
                return;
            case 9:
                vj7 vj7Var2 = (vj7) this.d;
                ifd ifdVar = (ifd) this.e;
                int i23 = this.b;
                int i24 = this.c;
                mk7 mk7Var2 = vj7Var2.h;
                mk7Var2.o4(ifdVar.users, false);
                mk7Var2.h4(ifdVar.chats, false);
                qjd qjdVar2 = new qjd();
                qjdVar2.count = ifdVar.count;
                int i25 = 0;
                while (i7 < ifdVar.messages.size()) {
                    aec aecVar = ifdVar.messages.get(i7).action;
                    if (aecVar != null) {
                        TLRPC.Photo photo = aecVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            qjdVar2.photos.add(photo);
                            i7++;
                        }
                    }
                    i25++;
                    i7++;
                }
                if (i23 == 0 && ifdVar.messages.size() >= ifdVar.count) {
                    qjdVar2.count -= i25;
                }
                vj7Var2.d(i23, i24, qjdVar2);
                return;
            case 10:
                cn7 cn7Var = (cn7) this.d;
                int i26 = this.b;
                int i27 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = cn7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    cn7Var.p(e, true);
                    return;
                }
            case 11:
                ex7 ex7Var = (ex7) this.d;
                int i28 = this.b;
                int i29 = this.c;
                ex7Var.l((Object[]) this.e, i28, false);
                ex7Var.q.remove(i29);
                return;
            case 12:
                String str2 = (String) this.d;
                int i30 = this.b;
                yn9 yn9Var = (yn9) this.e;
                int i31 = this.c;
                ?? tLObject = new TLObject();
                tLObject.slug = str2;
                s8e s8eVar = new s8e();
                s8eVar.stargift.add(tLObject);
                ConnectionsManager.getInstance(i30).sendRequest(s8eVar, new yg7(yn9Var, i31, i30, str2, (byte) 2));
                return;
            default:
                fqe fqeVar = (fqe) this.d;
                int i32 = this.b;
                int i33 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i32 != fqeVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
                fqeVar.k = -1;
                if (bitmap == null) {
                    fqeVar.h.put(i33, true);
                    fqeVar.a.invalidate();
                    return;
                }
                if (fqeVar.g.size() >= fqeVar.i) {
                    SparseArray sparseArray = fqeVar.g;
                    while (i7 < sparseArray.size()) {
                        if (i6 < 0 || Math.abs(sparseArray.keyAt(i7) - i33) > Math.abs(sparseArray.keyAt(i6) - i33)) {
                            i6 = i7;
                        }
                        i7++;
                    }
                    if (i6 >= 0) {
                        sparseArray.removeAt(i6);
                        Bitmap bitmap2 = ((eqe) sparseArray.valueAt(i6)).a;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                    }
                }
                ?? obj = new Object();
                obj.a = bitmap;
                obj.b = SystemClock.uptimeMillis();
                fqeVar.g.put(i33, obj);
                fqeVar.a.invalidate();
                return;
        }
    }

    public kr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public kr1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public kr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
