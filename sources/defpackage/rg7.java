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
public final class rg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public rg7(p95 p95Var, y85 y85Var, xmc xmcVar, long j) {
        this.a = (byte) 10;
        this.b = p95Var;
        this.e = y85Var;
        this.d = xmcVar;
        this.c = j;
    }

    private final void a() {
        lj7 lj7Var = (lj7) this.b;
        TLObject tLObject = (TLObject) this.d;
        i86 i86Var = (i86) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            lj7Var.k4(groupcall.users, false);
            lj7Var.d4(groupcall.chats, false);
            ze2 ze2Var = new ze2();
            ze2Var.v(lj7Var.getAccountInstance(), j, groupcall);
            lj7Var.f1.k(groupcall.call.id, ze2Var);
            lj7Var.g1.k(j, ze2Var);
            lj7Var.getNotificationCenter().k(rv7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (i86Var != null) {
                i86Var.run();
            }
        }
        lj7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        lj7 lj7Var = (lj7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = lj7Var.M0(Long.valueOf(this.c));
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
        lj7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        lj7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        lj7 lj7Var = (lj7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = lj7Var.X;
        to6 to6Var = lj7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) to6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                to6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) lj7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                ab7 ab7Var = (ab7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        ab7 ab7Var2 = (ab7) arrayList2.get(i2);
                        if (ab7Var.f1() == ab7Var2.f1()) {
                            arrayList4.set(i, ab7Var2);
                            if (ab7Var2.k.peer_id.channel_id == 0) {
                                ab7 ab7Var3 = (ab7) sparseArray.get(ab7Var2.f1());
                                sparseArray.remove(ab7Var2.f1());
                                if (ab7Var3 != null) {
                                    sparseArray.put(ab7Var3.f1(), ab7Var3);
                                }
                            }
                            lj7Var.getNotificationCenter().k(rv7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        lj7Var.getNotificationCenter().k(rv7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j;
        boolean z;
        zl7 zl7Var = (zl7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        to6 to6Var = new to6();
        to6 to6Var2 = new to6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                xd9 d = xd9.d(tL_messageReactions.results.get(i).reaction);
                to6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                xd9 d2 = xd9.d(tL_messageReactions2.results.get(i2).reaction);
                to6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = to6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = to6Var.j(i3);
            xd9 xd9Var = (xd9) to6Var.n(i3);
            if (!to6Var2.d(j2)) {
                if (!zl7Var.getMessagesController().H5(j, xd9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < to6Var2.m(); i4++) {
            long j3 = to6Var2.j(i4);
            xd9 xd9Var2 = (xd9) to6Var2.n(i4);
            if (!to6Var.d(j3)) {
                if (!zl7Var.getMessagesController().H5(j, xd9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                zl7Var.getMessagesController().F5(0L);
            }
            zl7Var.getMessagesController().F5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((zl7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((zl7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        zl7 zl7Var = (zl7) this.b;
        zl7Var.getFileLoader().h((ArrayList) this.d);
        zl7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((zl7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        zl7 zl7Var = (zl7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                zl7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    zl7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                zl7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        tu6 tu6Var = (tu6) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        long j = this.c;
        xec xecVar = new xec(photoViewer, str, tu6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            bm.A0(photoViewer.D2, createBitmap, new g28(xecVar, createBitmap, (byte) 24));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            xecVar.a(qga.r(tu6Var.I, j, null, true));
        } else {
            xecVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg7.run():void");
    }

    public rg7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public rg7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public rg7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public rg7(TLObject tLObject, lj7 lj7Var, long j, rz5 rz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = lj7Var;
        this.c = j;
        this.e = rz5Var;
    }
}
