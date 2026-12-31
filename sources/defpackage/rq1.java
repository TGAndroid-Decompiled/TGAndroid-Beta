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
public final class rq1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public rq1(int i, int i2, String str, String str2) {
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
        wj5 wj5Var;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6 = -1;
        int i7 = 0;
        switch (this.a) {
            case 0:
                ((wu1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                return;
            case 1:
                int i8 = this.b;
                int i9 = this.c;
                z77 messageObject = ((wl1) this.e).getMessageObject();
                wu1 wu1Var = ((ht1) this.d).a.U;
                int j1 = messageObject.j1();
                if (z77.E0(messageObject.k) == wu1Var.i7) {
                    i = 1;
                } else {
                    i = 0;
                }
                wu1Var.Eb(i8, j1, true, i, true, 0, Integer.valueOf(i9), null, null);
                return;
            case 2:
                hc2 hc2Var = (hc2) this.e;
                int i10 = this.b;
                int i11 = this.c;
                wu1 wu1Var2 = ((iu1) this.d).a;
                if (wu1Var2.T1 != null) {
                    hc2Var.getLocationInWindow(new int[2]);
                    wu1Var2.T1.setTranslationY(vp1.h(520.0f, iArr[1] - wj5Var.getTop(), i10));
                    wu1Var2.T1.q(0.0f, (-pm.M(16.0f)) + iArr[0] + i11);
                    wu1Var2.T1.y();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                return;
            case 4:
                final hl3 hl3Var = (hl3) this.d;
                qub qubVar = (qub) this.e;
                int i12 = this.b;
                int i13 = this.c;
                il3 il3Var = hl3Var.h;
                jl3 jl3Var = hl3Var.i;
                ArrayList arrayList = jl3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(qubVar);
                    int i14 = qubVar.pinnedNum;
                    jl3Var.b1 = null;
                    il3Var.a.invalidate();
                    int M0 = il3Var.c.M0();
                    if (M0 == i12 - 1) {
                        il3Var.c.m(M0).requestLayout();
                    }
                    if (jl3Var.getMessagesController().K2(qubVar.id, false)) {
                        jl3Var.getMessagesController().k2();
                        il3Var.y.D();
                        il3Var.b(true);
                        return;
                    }
                    gg7 messagesController = jl3Var.getMessagesController();
                    long j = qubVar.id;
                    if (jl3Var.b3 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b = messagesController.b(i2, -1, j);
                    if (b != 2 || i13 != 0) {
                        il3Var.y.D();
                        il3Var.b(true);
                    }
                    if (jl3Var.b3 == 0) {
                        if (b == 2) {
                            boolean z = oia.m1;
                            if (z) {
                                oia.m1 = !z;
                                SharedPreferences.Editor edit = gg7.g1().edit();
                                edit.putBoolean("archiveHidden", oia.m1);
                                edit.apply();
                            }
                            il3Var.y.D();
                            if (i13 == 0) {
                                jl3Var.c5(true, true);
                                il3Var.b(true);
                                jl3Var.P2();
                            } else {
                                il3Var.b(true);
                                if (!oia.m1 && il3Var.c.K0() == 0) {
                                    jl3Var.j2 = true;
                                    fl3 fl3Var = il3Var.a;
                                    if (oia.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    fl3Var.C0(0, -pm.M(f), null);
                                }
                            }
                            i4 = ((e) jl3Var).currentAccount;
                            jl3Var.W1.add(0, (qub) jl3Var.v3(i4, il3Var.s, jl3Var.b3, false).get(0));
                            il3Var.b(true);
                            pm.i3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    hl3 hl3Var2 = hl3Var;
                                    switch (b2) {
                                        case 0:
                                            hl3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            hl3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b == 1) {
                            rc9 N = il3Var.a.N(0);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof hh3) {
                                    hh3 hh3Var = (hh3) view;
                                    if (hh3Var.e2.n == 2) {
                                        hh3Var.f2 = true;
                                        hh3Var.g2 = 0.0f;
                                        ave.s1.P(true, 0.0f);
                                        ave.s1.start();
                                        hh3Var.invalidate();
                                    }
                                }
                            }
                            pm.i3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b2 = r2;
                                    hl3 hl3Var2 = hl3Var;
                                    switch (b2) {
                                        case 0:
                                            hl3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            hl3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences g1 = gg7.g1();
                        if (g1.getBoolean("archivehint_l", false) || oia.m1) {
                            i7 = 1;
                        }
                        if (i7 == 0) {
                            g1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView D3 = jl3Var.D3();
                        if (D3 != null) {
                            long j2 = qubVar.id;
                            if (i7 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            D3.l(j2, i3, null, new rg7(hl3Var, qubVar, i14, (byte) 19));
                        }
                    }
                    if (jl3Var.b3 != 0 && jl3Var.W1.isEmpty()) {
                        il3Var.a.setEmptyView(null);
                        il3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                int i15 = this.b;
                int i16 = this.c;
                e84 e84Var = ((y74) this.d).a;
                Surface surface = new Surface((SurfaceTexture) this.e);
                e84Var.t1(surface);
                e84Var.U = surface;
                e84Var.g1(i15, i16);
                return;
            case 6:
                String str = (String) this.e;
                int i17 = this.b;
                int i18 = this.c;
                sq5 sq5Var = (sq5) ((pe) this.d).c;
                if (i17 != 1) {
                    sq5Var.s.b(new xp5(sq5Var, str, (byte) 2));
                }
                ws7.f(i18).k(146, str, Integer.valueOf(i17));
                return;
            case 7:
                gg7 gg7Var = (gg7) this.d;
                int i19 = this.b;
                int i20 = this.c;
                gg7Var.n1.clear();
                gg7Var.u1.clear();
                wi7 messagesStorage = gg7Var.getMessagesStorage();
                messagesStorage.K();
                gg7Var.F4(true, messagesStorage.w, ((utd) this.e).pts, i19, i20);
                gg7Var.S1().p();
                return;
            case 8:
                pf7 pf7Var = (pf7) this.d;
                pnd pndVar = (pnd) this.e;
                int i21 = this.b;
                int i22 = this.c;
                gg7 gg7Var2 = pf7Var.h;
                gg7Var2.o4(pndVar.users, false);
                gg7Var2.h4(pndVar.chats, false);
                ksd ksdVar = new ksd();
                ksdVar.count = pndVar.count;
                int i23 = 0;
                while (i7 < pndVar.messages.size()) {
                    gac gacVar = pndVar.messages.get(i7).action;
                    if (gacVar != null) {
                        TLRPC.Photo photo = gacVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            ksdVar.photos.add(photo);
                            i7++;
                        }
                    }
                    i23++;
                    i7++;
                }
                if (i21 == 0 && pndVar.messages.size() >= pndVar.count) {
                    ksdVar.count -= i23;
                }
                pf7Var.d(i21, i22, ksdVar);
                return;
            case 9:
                pf7 pf7Var2 = (pf7) this.d;
                ksd ksdVar2 = (ksd) this.e;
                int i24 = this.b;
                int i25 = this.c;
                pf7Var2.h.o4(ksdVar2.users, false);
                pf7Var2.d(i24, i25, ksdVar2);
                return;
            case 10:
                wi7 wi7Var = (wi7) this.d;
                int i26 = this.b;
                int i27 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = wi7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    wi7Var.p(e, true);
                    return;
                }
            case 11:
                ws7 ws7Var = (ws7) this.d;
                int i28 = this.b;
                int i29 = this.c;
                ws7Var.l((Object[]) this.e, i28, false);
                ws7Var.q.remove(i29);
                return;
            case 12:
                String str2 = (String) this.d;
                int i30 = this.b;
                li9 li9Var = (li9) this.e;
                int i31 = this.c;
                ?? tLObject = new TLObject();
                tLObject.slug = str2;
                the theVar = new the();
                theVar.stargift.add(tLObject);
                ConnectionsManager.getInstance(i30).sendRequest(theVar, new uc7(li9Var, i31, i30, str2, (byte) 2));
                return;
            default:
                bze bzeVar = (bze) this.d;
                int i32 = this.b;
                int i33 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i32 != bzeVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
                bzeVar.k = -1;
                if (bitmap == null) {
                    bzeVar.h.put(i33, true);
                    bzeVar.a.invalidate();
                    return;
                }
                if (bzeVar.g.size() >= bzeVar.i) {
                    SparseArray sparseArray = bzeVar.g;
                    while (i7 < sparseArray.size()) {
                        if (i6 < 0 || Math.abs(sparseArray.keyAt(i7) - i33) > Math.abs(sparseArray.keyAt(i6) - i33)) {
                            i6 = i7;
                        }
                        i7++;
                    }
                    if (i6 >= 0) {
                        sparseArray.removeAt(i6);
                        Bitmap bitmap2 = ((aze) sparseArray.valueAt(i6)).a;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                    }
                }
                ?? obj = new Object();
                obj.a = bitmap;
                obj.b = SystemClock.uptimeMillis();
                bzeVar.g.put(i33, obj);
                bzeVar.a.invalidate();
                return;
        }
    }

    public rq1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public rq1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public rq1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
