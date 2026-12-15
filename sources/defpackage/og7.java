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
public final class og7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public og7(n95 n95Var, w85 w85Var, qmc qmcVar, long j) {
        this.a = (byte) 10;
        this.b = n95Var;
        this.e = w85Var;
        this.d = qmcVar;
        this.c = j;
    }

    private final void a() {
        ij7 ij7Var = (ij7) this.b;
        TLObject tLObject = (TLObject) this.d;
        g86 g86Var = (g86) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ij7Var.k4(groupcall.users, false);
            ij7Var.d4(groupcall.chats, false);
            ze2 ze2Var = new ze2();
            ze2Var.v(ij7Var.getAccountInstance(), j, groupcall);
            ij7Var.f1.k(groupcall.call.id, ze2Var);
            ij7Var.g1.k(j, ze2Var);
            ij7Var.getNotificationCenter().k(ov7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (g86Var != null) {
                g86Var.run();
            }
        }
        ij7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        ij7 ij7Var = (ij7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = ij7Var.M0(Long.valueOf(this.c));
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
        ij7Var.getMessagesStorage().p1(null, arrayList2, true, true);
        ij7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        ij7 ij7Var = (ij7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = ij7Var.X;
        ro6 ro6Var = ij7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) ro6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                ro6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) ij7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                xa7 xa7Var = (xa7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        xa7 xa7Var2 = (xa7) arrayList2.get(i2);
                        if (xa7Var.f1() == xa7Var2.f1()) {
                            arrayList4.set(i, xa7Var2);
                            if (xa7Var2.k.peer_id.channel_id == 0) {
                                xa7 xa7Var3 = (xa7) sparseArray.get(xa7Var2.f1());
                                sparseArray.remove(xa7Var2.f1());
                                if (xa7Var3 != null) {
                                    sparseArray.put(xa7Var3.f1(), xa7Var3);
                                }
                            }
                            ij7Var.getNotificationCenter().k(ov7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ij7Var.getNotificationCenter().k(ov7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((wl7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        wl7 wl7Var = (wl7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        ro6 ro6Var = new ro6();
        ro6 ro6Var2 = new ro6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                ud9 d = ud9.d(tL_messageReactions.results.get(i).reaction);
                ro6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                ud9 d2 = ud9.d(tL_messageReactions2.results.get(i2).reaction);
                ro6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = ro6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = ro6Var.j(i3);
            ud9 ud9Var = (ud9) ro6Var.n(i3);
            if (!ro6Var2.d(j2)) {
                if (!wl7Var.getMessagesController().H5(j, ud9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < ro6Var2.m(); i4++) {
            long j3 = ro6Var2.j(i4);
            ud9 ud9Var2 = (ud9) ro6Var2.n(i4);
            if (!ro6Var.d(j3)) {
                if (!wl7Var.getMessagesController().H5(j, ud9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                wl7Var.getMessagesController().F5(0L);
            }
            wl7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((wl7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        wl7 wl7Var = (wl7) this.b;
        wl7Var.getFileLoader().h((ArrayList) this.d);
        wl7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((wl7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        wl7 wl7Var = (wl7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                wl7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    wl7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                wl7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        qu6 qu6Var = (qu6) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        long j = this.c;
        qec qecVar = new qec(photoViewer, str, qu6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            bm.A0(photoViewer.D2, createBitmap, new p48(qecVar, createBitmap, (byte) 23));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            qecVar.a(nga.r(qu6Var.I, j, null, true));
        } else {
            qecVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.og7.run():void");
    }

    public og7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public og7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public og7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public og7(TLObject tLObject, ij7 ij7Var, long j, pz5 pz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ij7Var;
        this.c = j;
        this.e = pz5Var;
    }
}
