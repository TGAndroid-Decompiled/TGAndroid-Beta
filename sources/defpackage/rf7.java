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
public final class rf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public rf7(w85 w85Var, g85 g85Var, xkc xkcVar, long j) {
        this.a = (byte) 10;
        this.b = w85Var;
        this.e = g85Var;
        this.d = xkcVar;
        this.c = j;
    }

    private final void a() {
        li7 li7Var = (li7) this.b;
        TLObject tLObject = (TLObject) this.d;
        j76 j76Var = (j76) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            li7Var.k4(groupcall.users, false);
            li7Var.d4(groupcall.chats, false);
            te2 te2Var = new te2();
            te2Var.v(li7Var.getAccountInstance(), j, groupcall);
            li7Var.f1.k(groupcall.call.id, te2Var);
            li7Var.g1.k(j, te2Var);
            li7Var.getNotificationCenter().k(ru7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (j76Var != null) {
                j76Var.run();
            }
        }
        li7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        li7 li7Var = (li7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = li7Var.M0(Long.valueOf(this.c));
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
        li7Var.getMessagesStorage().o1(null, arrayList2, true, true);
        li7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        li7 li7Var = (li7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = li7Var.X;
        vn6 vn6Var = li7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) vn6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                vn6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) li7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                ca7 ca7Var = (ca7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        ca7 ca7Var2 = (ca7) arrayList2.get(i2);
                        if (ca7Var.f1() == ca7Var2.f1()) {
                            arrayList4.set(i, ca7Var2);
                            if (ca7Var2.k.peer_id.channel_id == 0) {
                                ca7 ca7Var3 = (ca7) sparseArray.get(ca7Var2.f1());
                                sparseArray.remove(ca7Var2.f1());
                                if (ca7Var3 != null) {
                                    sparseArray.put(ca7Var3.f1(), ca7Var3);
                                }
                            }
                            li7Var.getNotificationCenter().k(ru7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        li7Var.getNotificationCenter().k(ru7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((zk7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        zk7 zk7Var = (zk7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        vn6 vn6Var = new vn6();
        vn6 vn6Var2 = new vn6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                sc9 d = sc9.d(tL_messageReactions.results.get(i).reaction);
                vn6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                sc9 d2 = sc9.d(tL_messageReactions2.results.get(i2).reaction);
                vn6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = vn6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = vn6Var.j(i3);
            sc9 sc9Var = (sc9) vn6Var.n(i3);
            if (!vn6Var2.d(j2)) {
                if (!zk7Var.getMessagesController().H5(j, sc9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < vn6Var2.m(); i4++) {
            long j3 = vn6Var2.j(i4);
            sc9 sc9Var2 = (sc9) vn6Var2.n(i4);
            if (!vn6Var.d(j3)) {
                if (!zk7Var.getMessagesController().H5(j, sc9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                zk7Var.getMessagesController().F5(0L);
            }
            zk7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((zk7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        zk7 zk7Var = (zk7) this.b;
        zk7Var.getFileLoader().h((ArrayList) this.d);
        zk7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((zk7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        zk7 zk7Var = (zk7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                zk7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    zk7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                zk7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        vt6 vt6Var = (vt6) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        long j = this.c;
        xcc xccVar = new xcc(photoViewer, str, vt6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            am.A0(photoViewer.D2, createBitmap, new m38(xccVar, createBitmap, (byte) 23));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            xccVar.a(ifa.r(vt6Var.I, j, null, true));
        } else {
            xccVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf7.run():void");
    }

    public rf7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public rf7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public rf7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public rf7(TLObject tLObject, li7 li7Var, long j, ty5 ty5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = li7Var;
        this.c = j;
        this.e = ty5Var;
    }
}
