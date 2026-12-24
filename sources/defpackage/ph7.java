package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.PhotoViewer;
public final class ph7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public ph7(y95 y95Var, j95 j95Var, cqc cqcVar, long j) {
        this.a = (byte) 10;
        this.b = y95Var;
        this.e = j95Var;
        this.d = cqcVar;
        this.c = j;
    }

    private final void a() {
        pk7 pk7Var = (pk7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = pk7Var.M0(Long.valueOf(this.c));
        if (M0.usernames != null) {
            for (int i = 0; i < M0.usernames.size(); i++) {
                TLRPC.TL_username tL_username = M0.usernames.get(i);
                if (tL_username != null && tL_username.editable) {
                    tL_username.username = str;
                    break;
                }
            }
        }
        ArrayList<TLRPC.TL_username> arrayList = M0.usernames;
        if (arrayList != null && arrayList.size() < 1) {
            M0.username = str;
        } else {
            if (M0.usernames == null) {
                M0.usernames = new ArrayList<>();
            }
            TLRPC.TL_username tL_username2 = new TLRPC.TL_username();
            tL_username2.username = str;
            tL_username2.active = true;
            tL_username2.editable = true;
            M0.usernames.add(0, tL_username2);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(M0);
        pk7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        pk7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void b() {
        pk7 pk7Var = (pk7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = pk7Var.X;
        kp6 kp6Var = pk7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) kp6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                kp6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) pk7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                fc7 fc7Var = (fc7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        fc7 fc7Var2 = (fc7) arrayList2.get(i2);
                        if (fc7Var.i1() == fc7Var2.i1()) {
                            arrayList4.set(i, fc7Var2);
                            if (fc7Var2.k.peer_id.channel_id == 0) {
                                fc7 fc7Var3 = (fc7) sparseArray.get(fc7Var2.i1());
                                sparseArray.remove(fc7Var2.i1());
                                if (fc7Var3 != null) {
                                    sparseArray.put(fc7Var3.i1(), fc7Var3);
                                }
                            }
                            pk7Var.getNotificationCenter().k(xw7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        pk7Var.getNotificationCenter().k(xw7.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        pk7 pk7Var = (pk7) this.b;
        TLObject tLObject = (TLObject) this.d;
        y86 y86Var = (y86) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            pk7Var.m4(groupcall.users, false);
            pk7Var.f4(groupcall.chats, false);
            ze2 ze2Var = new ze2();
            ze2Var.v(pk7Var.getAccountInstance(), j, groupcall);
            pk7Var.f1.k(groupcall.call.id, ze2Var);
            pk7Var.g1.k(j, ze2Var);
            pk7Var.getNotificationCenter().k(xw7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (y86Var != null) {
                y86Var.run();
            }
        }
        pk7Var.o1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        boolean z;
        en7 en7Var = (en7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        kp6 kp6Var = new kp6();
        kp6 kp6Var2 = new kp6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                vf9 d = vf9.d(tL_messageReactions.results.get(i).reaction);
                kp6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                vf9 d2 = vf9.d(tL_messageReactions2.results.get(i2).reaction);
                kp6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = kp6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = kp6Var.j(i3);
            vf9 vf9Var = (vf9) kp6Var.n(i3);
            if (!kp6Var2.d(j2)) {
                if (!en7Var.getMessagesController().J5(j, vf9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < kp6Var2.m(); i4++) {
            long j3 = kp6Var2.j(i4);
            vf9 vf9Var2 = (vf9) kp6Var2.n(i4);
            if (!kp6Var.d(j3)) {
                if (!en7Var.getMessagesController().J5(j, vf9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                en7Var.getMessagesController().H5(0L);
            }
            en7Var.getMessagesController().H5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((en7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((en7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        en7 en7Var = (en7) this.b;
        en7Var.getFileLoader().h((ArrayList) this.d);
        en7Var.getMessagesController().v3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((en7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        en7 en7Var = (en7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                en7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    en7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                en7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        xv6 xv6Var = (xv6) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        long j = this.c;
        qhc qhcVar = new qhc(photoViewer, str, xv6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            bm.B0(photoViewer.D2, createBitmap, new b08(qhcVar, createBitmap, (byte) 29));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            qhcVar.a(pia.r(xv6Var.I, j, null, true));
        } else {
            qhcVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph7.run():void");
    }

    public ph7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public ph7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public ph7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public ph7(TLObject tLObject, pk7 pk7Var, long j, sz5 sz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = pk7Var;
        this.c = j;
        this.e = sz5Var;
    }
}
