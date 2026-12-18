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
public final class cs1 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public cs1(v18 v18Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = v18Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        int[] iArr;
        pr5 pr5Var;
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
                ((zw1) obj2).didReceivedNotification(i7, i8, (Object[]) obj);
                return;
            case 1:
                ug7 messageObject = ((hn1) obj).getMessageObject();
                zw1 zw1Var = ((cv1) obj2).a.U;
                int f1 = messageObject.f1();
                if (ug7.B0(messageObject.k) == zw1Var.g7) {
                    i = 1;
                } else {
                    i = 0;
                }
                zw1Var.xb(this.b, f1, true, i, true, 0, Integer.valueOf(i8), null, null);
                return;
            case 2:
                bf2 bf2Var = (bf2) obj;
                zw1 zw1Var2 = ((jw1) obj2).a;
                if (zw1Var2.S1 != null) {
                    bf2Var.getLocationInWindow(new int[2]);
                    zw1Var2.S1.setTranslationY(fr1.h(520.0f, iArr[1] - pr5Var.getTop(), i7));
                    zw1Var2.S1.q(0.0f, (-cm.M(16.0f)) + iArr[0] + i8);
                    zw1Var2.S1.x();
                    return;
                }
                return;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i7, (String) obj2, (String) obj, i8);
                return;
            case 4:
                final zo3 zo3Var = (zo3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                ap3 ap3Var = zo3Var.h;
                bp3 bp3Var = zo3Var.i;
                ArrayList arrayList = bp3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    bp3Var.b1 = null;
                    ap3Var.a.invalidate();
                    int M0 = ap3Var.c.M0();
                    if (M0 == i7 - 1) {
                        ap3Var.c.m(M0).requestLayout();
                    }
                    if (bp3Var.getMessagesController().G2(dialog.id, false)) {
                        bp3Var.getMessagesController().g2();
                        ap3Var.y.D();
                        ap3Var.b(true);
                        return;
                    }
                    ep7 messagesController = bp3Var.getMessagesController();
                    long j = dialog.id;
                    if (bp3Var.b3 == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int b2 = messagesController.b(i2, -1, j);
                    if (b2 != 2 || i8 != 0) {
                        ap3Var.y.D();
                        ap3Var.b(true);
                    }
                    if (bp3Var.b3 == 0) {
                        if (b2 == 2) {
                            boolean z = hwa.m1;
                            if (z) {
                                hwa.m1 = !z;
                                SharedPreferences.Editor edit = ep7.e1().edit();
                                edit.putBoolean("archiveHidden", hwa.m1);
                                edit.apply();
                            }
                            ap3Var.y.D();
                            if (i8 == 0) {
                                bp3Var.c5(true, true);
                                ap3Var.b(true);
                                bp3Var.P2();
                            } else {
                                ap3Var.b(true);
                                if (!hwa.m1 && ap3Var.c.K0() == 0) {
                                    bp3Var.j2 = true;
                                    xo3 xo3Var = ap3Var.a;
                                    if (hwa.l1) {
                                        f = 76.0f;
                                    } else {
                                        f = 70.0f;
                                    }
                                    xo3Var.C0(0, -cm.M(f), null);
                                }
                            }
                            i4 = ((e) bp3Var).currentAccount;
                            bp3Var.W1.add(0, (TLRPC.Dialog) bp3Var.v3(i4, ap3Var.s, bp3Var.b3, false).get(0));
                            ap3Var.b(true);
                            cm.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    zo3 zo3Var2 = zo3Var;
                                    switch (b3) {
                                        case 0:
                                            zo3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            zo3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        } else if (b2 == 1) {
                            co9 N = ap3Var.a.N(0);
                            if (N != null) {
                                View view = N.a;
                                if (view instanceof yk3) {
                                    yk3 yk3Var = (yk3) view;
                                    if (yk3Var.d2.n == 2) {
                                        yk3Var.e2 = true;
                                        yk3Var.f2 = 0.0f;
                                        j6c.s1.P(true, 0.0f);
                                        j6c.s1.start();
                                        yk3Var.invalidate();
                                    }
                                }
                            }
                            cm.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r2;
                                    zo3 zo3Var2 = zo3Var;
                                    switch (b3) {
                                        case 0:
                                            zo3Var2.i.c5(false, true);
                                            return;
                                        default:
                                            zo3Var2.i.c5(false, true);
                                            return;
                                    }
                                }
                            }, 300L);
                        }
                        SharedPreferences e1 = ep7.e1();
                        if (e1.getBoolean("archivehint_l", false) || hwa.m1) {
                            i6 = 1;
                        }
                        if (i6 == 0) {
                            e1.edit().putBoolean("archivehint_l", true).commit();
                        }
                        UndoView D3 = bp3Var.D3();
                        if (D3 != null) {
                            long j2 = dialog.id;
                            if (i6 != 0) {
                                i3 = 2;
                            } else {
                                i3 = 3;
                            }
                            D3.l(j2, i3, null, new ir7(zo3Var, dialog, i9, (byte) 19));
                        }
                    }
                    if (bp3Var.b3 != 0 && bp3Var.W1.isEmpty()) {
                        ap3Var.a.setEmptyView(null);
                        ap3Var.x.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                vc4 vc4Var = ((pc4) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                vc4Var.t1(surface);
                vc4Var.U = surface;
                vc4Var.g1(i7, i8);
                return;
            case 6:
                String str = (String) obj;
                py5 py5Var = ((zx5) obj2).b;
                if (i7 != 1) {
                    py5Var.s.b(new tx5(py5Var, str, (byte) 2));
                }
                v18.f(i8).k(146, str, Integer.valueOf(i7));
                return;
            case 7:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.n1.clear();
                ep7Var.u1.clear();
                sr7 messagesStorage = ep7Var.getMessagesStorage();
                messagesStorage.I();
                ep7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ep7Var.O1().p();
                return;
            case 8:
                no7 no7Var = (no7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                no7Var.h.k4(photos_photos.users, false);
                no7Var.d(i7, i8, photos_photos);
                return;
            case 9:
                no7 no7Var2 = (no7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ep7 ep7Var2 = no7Var2.h;
                ep7Var2.k4(messages_messages.users, false);
                ep7Var2.d4(messages_messages.chats, false);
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
                no7Var2.d(i7, i8, tL_photos_photos);
                return;
            case 10:
                sr7 sr7Var = (sr7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = sr7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    sr7Var.p(e, true);
                    return;
                }
            default:
                v18 v18Var = (v18) obj2;
                v18Var.l((Object[]) obj, i7, false);
                v18Var.q.remove(i8);
                return;
        }
    }

    public cs1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public cs1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public cs1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
