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
public final class ir1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public ir1(int i, int i2, String str, String str2) {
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
        ym5 ym5Var;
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
                xa7 messageObject = ((om1) this.e).getMessageObject();
                yv1 yv1Var = ((eu1) this.d).a.U;
                int j1 = messageObject.j1();
                if (xa7.E0(messageObject.k) == yv1Var.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                yv1Var.Eb(i8, j1, true, i, true, 0, Integer.valueOf(i9), null, null);
                return;
            case 2:
                od2 od2Var = (od2) this.e;
                int i10 = this.b;
                int i11 = this.c;
                yv1 yv1Var2 = ((kv1) this.d).a;
                if (yv1Var2.T1 != null) {
                    od2Var.getLocationInWindow(new int[2]);
                    yv1Var2.T1.setTranslationY(mq1.h(520.0f, iArr[1] - ym5Var.getTop(), i10));
                    yv1Var2.T1.q(0.0f, (-nm.M(16.0f)) + iArr[0] + i11);
                    yv1Var2.T1.y();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                return;
            case 4:
                final xm3 xm3Var = (xm3) this.d;
                yxb yxbVar = (yxb) this.e;
                int i12 = this.b;
                int i13 = this.c;
                ym3 ym3Var = xm3Var.h;
                zm3 zm3Var = xm3Var.i;
                ArrayList arrayList = zm3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(yxbVar);
                    int i14 = yxbVar.pinnedNum;
                    zm3Var.b1 = null;
                    ym3Var.a.invalidate();
                    int M0 = ym3Var.c.M0();
                    if (M0 == i12 - 1) {
                        ym3Var.c.m(M0).requestLayout();
                    }
                    if (zm3Var.getMessagesController().K2(yxbVar.id, false)) {
                        zm3Var.getMessagesController().k2();
                        ym3Var.y.D();
                        ym3Var.b(true);
                        return;
                    }
                    gj7 messagesController = zm3Var.getMessagesController();
                    long j = yxbVar.id;
                    if (zm3Var.b3 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b = messagesController.b(i2, -1, j);
                    if (b != 2 || i13 != 0) {
                        ym3Var.y.D();
                        ym3Var.b(true);
                    }
                    if (zm3Var.b3 == 0) {
                        if (b == 2) {
                            boolean z = fna.m1;
                            if (z) {
                                fna.m1 = !z;
                                SharedPreferences.Editor edit = gj7.g1().edit();
                                edit.putBoolean("archiveHidden", fna.m1);
                                edit.apply();
                            }
                            ym3Var.y.D();
                            if (i13 == 0) {
                                zm3Var.c5(true, true);
                                ym3Var.b(true);
                                zm3Var.P2();
                            } else {
                                ym3Var.b(true);
                                if (!fna.m1 && ym3Var.c.K0() == 0) {
                                    zm3Var.j2 = true;
                                    vm3 vm3Var = ym3Var.a;
                                    if (fna.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    vm3Var.C0(0, -nm.M(f), null);
                                }
                            }
                            i4 = ((e) zm3Var).currentAccount;
                            zm3Var.W1.add(0, (yxb) zm3Var.v3(i4, ym3Var.s, zm3Var.b3, false).get(0));
                            ym3Var.b(true);
                            nm.i3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    xm3 xm3Var2 = xm3Var;
                                    switch (b2) {
                                        case 0:
                                            xm3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            xm3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b == 1) {
                            kg9 N = ym3Var.a.N(0);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof xi3) {
                                    xi3 xi3Var = (xi3) view;
                                    if (xi3Var.e2.n == 2) {
                                        xi3Var.f2 = true;
                                        xi3Var.g2 = 0.0f;
                                        aje.s1.P(true, 0.0f);
                                        aje.s1.start();
                                        xi3Var.invalidate();
                                    }
                                }
                            }
                            nm.i3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    xm3 xm3Var2 = xm3Var;
                                    switch (b2) {
                                        case 0:
                                            xm3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            xm3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences g1 = gj7.g1();
                        if (g1.getBoolean("archivehint_l", false) || fna.m1) {
                            i7 = 1;
                        }
                        if (i7 == 0) {
                            g1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView D3 = zm3Var.D3();
                        if (D3 != null) {
                            long j2 = yxbVar.id;
                            if (i7 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            D3.l(j2, i3, null, new ll7(xm3Var, yxbVar, i14, (byte) 19));
                        }
                    }
                    if (zm3Var.b3 != 0 && zm3Var.W1.isEmpty()) {
                        ym3Var.a.setEmptyView(null);
                        ym3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                int i15 = this.b;
                int i16 = this.c;
                ea4 ea4Var = ((y94) this.d).a;
                Surface surface = new Surface((SurfaceTexture) this.e);
                ea4Var.t1(surface);
                ea4Var.U = surface;
                ea4Var.g1(i15, i16);
                return;
            case 6:
                String str = (String) this.e;
                int i17 = this.b;
                int i18 = this.c;
                xt5 xt5Var = (xt5) ((ne) this.d).c;
                if (i17 != 1) {
                    xt5Var.s.b(new ct5(xt5Var, str, (byte) 2));
                }
                yv7.f(i18).k(146, str, Integer.valueOf(i17));
                return;
            case 7:
                gj7 gj7Var = (gj7) this.d;
                int i19 = this.b;
                int i20 = this.c;
                gj7Var.n1.clear();
                gj7Var.u1.clear();
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                messagesStorage.J();
                gj7Var.H4(true, messagesStorage.w, ((fid) this.e).pts, i19, i20);
                gj7Var.S1().p();
                return;
            case 8:
                qi7 qi7Var = (qi7) this.d;
                wgd wgdVar = (wgd) this.e;
                int i21 = this.b;
                int i22 = this.c;
                qi7Var.h.q4(wgdVar.users, false);
                qi7Var.d(i21, i22, wgdVar);
                return;
            case 9:
                qi7 qi7Var2 = (qi7) this.d;
                pcd pcdVar = (pcd) this.e;
                int i23 = this.b;
                int i24 = this.c;
                gj7 gj7Var2 = qi7Var2.h;
                gj7Var2.q4(pcdVar.users, false);
                gj7Var2.j4(pcdVar.chats, false);
                wgd wgdVar2 = new wgd();
                wgdVar2.count = pcdVar.count;
                int i25 = 0;
                while (i7 < pcdVar.messages.size()) {
                    ibc ibcVar = pcdVar.messages.get(i7).action;
                    if (ibcVar != null) {
                        TLRPC.Photo photo = ibcVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            wgdVar2.photos.add(photo);
                            i7++;
                        }
                    }
                    i25++;
                    i7++;
                }
                if (i23 == 0 && pcdVar.messages.size() >= pcdVar.count) {
                    wgdVar2.count -= i25;
                }
                qi7Var2.d(i23, i24, wgdVar2);
                return;
            case 10:
                xl7 xl7Var = (xl7) this.d;
                int i26 = this.b;
                int i27 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = xl7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    xl7Var.p(e, true);
                    return;
                }
            case 11:
                yv7 yv7Var = (yv7) this.d;
                int i28 = this.b;
                int i29 = this.c;
                yv7Var.l((Object[]) this.e, i28, false);
                yv7Var.q.remove(i29);
                return;
            case 12:
                String str2 = (String) this.d;
                int i30 = this.b;
                jl9 jl9Var = (jl9) this.e;
                int i31 = this.c;
                ?? tLObject = new TLObject();
                tLObject.slug = str2;
                v5e v5eVar = new v5e();
                v5eVar.stargift.add(tLObject);
                ConnectionsManager.getInstance(i30).sendRequest(v5eVar, new rf7(jl9Var, i31, i30, str2, (byte) 2));
                return;
            default:
                ene eneVar = (ene) this.d;
                int i32 = this.b;
                int i33 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i32 != eneVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
                eneVar.k = -1;
                if (bitmap == null) {
                    eneVar.h.put(i33, true);
                    eneVar.a.invalidate();
                    return;
                }
                if (eneVar.g.size() >= eneVar.i) {
                    SparseArray sparseArray = eneVar.g;
                    while (i7 < sparseArray.size()) {
                        if (i6 < 0 || Math.abs(sparseArray.keyAt(i7) - i33) > Math.abs(sparseArray.keyAt(i6) - i33)) {
                            i6 = i7;
                        }
                        i7++;
                    }
                    if (i6 >= 0) {
                        sparseArray.removeAt(i6);
                        Bitmap bitmap2 = ((dne) sparseArray.valueAt(i6)).a;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                    }
                }
                ?? obj = new Object();
                obj.a = bitmap;
                obj.b = SystemClock.uptimeMillis();
                eneVar.g.put(i33, obj);
                eneVar.a.invalidate();
                return;
        }
    }

    public ir1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public ir1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public ir1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
