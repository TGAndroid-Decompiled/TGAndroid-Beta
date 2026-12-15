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
public final class sg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public sg7(q95 q95Var, z85 z85Var, zmc zmcVar, long j) {
        this.a = (byte) 10;
        this.b = q95Var;
        this.e = z85Var;
        this.d = zmcVar;
        this.c = j;
    }

    private final void a() {
        mj7 mj7Var = (mj7) this.b;
        TLObject tLObject = (TLObject) this.d;
        j86 j86Var = (j86) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            mj7Var.k4(groupcall.users, false);
            mj7Var.d4(groupcall.chats, false);
            ze2 ze2Var = new ze2();
            ze2Var.v(mj7Var.getAccountInstance(), j, groupcall);
            mj7Var.f1.k(groupcall.call.id, ze2Var);
            mj7Var.g1.k(j, ze2Var);
            mj7Var.getNotificationCenter().k(sv7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (j86Var != null) {
                j86Var.run();
            }
        }
        mj7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        mj7 mj7Var = (mj7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = mj7Var.M0(Long.valueOf(this.c));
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
        mj7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        mj7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        mj7 mj7Var = (mj7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = mj7Var.X;
        uo6 uo6Var = mj7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) uo6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                uo6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) mj7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                bb7 bb7Var = (bb7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        bb7 bb7Var2 = (bb7) arrayList2.get(i2);
                        if (bb7Var.f1() == bb7Var2.f1()) {
                            arrayList4.set(i, bb7Var2);
                            if (bb7Var2.k.peer_id.channel_id == 0) {
                                bb7 bb7Var3 = (bb7) sparseArray.get(bb7Var2.f1());
                                sparseArray.remove(bb7Var2.f1());
                                if (bb7Var3 != null) {
                                    sparseArray.put(bb7Var3.f1(), bb7Var3);
                                }
                            }
                            mj7Var.getNotificationCenter().k(sv7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        mj7Var.getNotificationCenter().k(sv7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j;
        boolean z;
        am7 am7Var = (am7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        uo6 uo6Var = new uo6();
        uo6 uo6Var2 = new uo6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                yd9 d = yd9.d(tL_messageReactions.results.get(i).reaction);
                uo6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                yd9 d2 = yd9.d(tL_messageReactions2.results.get(i2).reaction);
                uo6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = uo6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = uo6Var.j(i3);
            yd9 yd9Var = (yd9) uo6Var.n(i3);
            if (!uo6Var2.d(j2)) {
                if (!am7Var.getMessagesController().H5(j, yd9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < uo6Var2.m(); i4++) {
            long j3 = uo6Var2.j(i4);
            yd9 yd9Var2 = (yd9) uo6Var2.n(i4);
            if (!uo6Var.d(j3)) {
                if (!am7Var.getMessagesController().H5(j, yd9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                am7Var.getMessagesController().F5(0L);
            }
            am7Var.getMessagesController().F5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((am7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((am7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        am7 am7Var = (am7) this.b;
        am7Var.getFileLoader().h((ArrayList) this.d);
        am7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((am7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        am7 am7Var = (am7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                am7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    am7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                am7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        uu6 uu6Var = (uu6) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        long j = this.c;
        zec zecVar = new zec(photoViewer, str, uu6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            bm.A0(photoViewer.D2, createBitmap, new h28(zecVar, createBitmap, (byte) 24));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            zecVar.a(rga.r(uu6Var.I, j, null, true));
        } else {
            zecVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg7.run():void");
    }

    public sg7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public sg7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public sg7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public sg7(TLObject tLObject, mj7 mj7Var, long j, sz5 sz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = mj7Var;
        this.c = j;
        this.e = sz5Var;
    }
}
