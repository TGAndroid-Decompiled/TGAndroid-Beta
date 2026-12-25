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
public final class bn7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public bn7(lf5 lf5Var, ue5 ue5Var, cxc cxcVar, long j) {
        this.a = (byte) 10;
        this.b = lf5Var;
        this.e = ue5Var;
        this.d = cxcVar;
        this.c = j;
    }

    private final void a() {
        cq7 cq7Var = (cq7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat O0 = cq7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                TLRPC.TL_username tL_username = O0.usernames.get(i);
                if (tL_username != null && tL_username.editable) {
                    tL_username.username = str;
                    break;
                }
            }
        }
        ArrayList<TLRPC.TL_username> arrayList = O0.usernames;
        if (arrayList != null && arrayList.size() < 1) {
            O0.username = str;
        } else {
            if (O0.usernames == null) {
                O0.usernames = new ArrayList<>();
            }
            TLRPC.TL_username tL_username2 = new TLRPC.TL_username();
            tL_username2.username = str;
            tL_username2.active = true;
            tL_username2.editable = true;
            O0.usernames.add(0, tL_username2);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(O0);
        cq7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        cq7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void b() {
        cq7 cq7Var = (cq7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = cq7Var.a0;
        jv6 jv6Var = cq7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) jv6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                jv6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) cq7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                qh7 qh7Var = (qh7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        qh7 qh7Var2 = (qh7) arrayList2.get(i2);
                        if (qh7Var.i1() == qh7Var2.i1()) {
                            arrayList4.set(i, qh7Var2);
                            if (qh7Var2.k.peer_id.channel_id == 0) {
                                qh7 qh7Var3 = (qh7) sparseArray.get(qh7Var2.i1());
                                sparseArray.remove(qh7Var2.i1());
                                if (qh7Var3 != null) {
                                    sparseArray.put(qh7Var3.i1(), qh7Var3);
                                }
                            }
                            cq7Var.getNotificationCenter().k(v28.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        cq7Var.getNotificationCenter().k(v28.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        cq7 cq7Var = (cq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ve6 ve6Var = (ve6) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            cq7Var.p4(groupcall.users, false);
            cq7Var.i4(groupcall.chats, false);
            dh2 dh2Var = new dh2();
            dh2Var.v(cq7Var.getAccountInstance(), j, groupcall);
            cq7Var.i1.k(groupcall.call.id, dh2Var);
            cq7Var.j1.k(j, dh2Var);
            cq7Var.getNotificationCenter().k(v28.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (ve6Var != null) {
                ve6Var.run();
            }
        }
        cq7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        boolean z;
        qs7 qs7Var = (qs7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        jv6 jv6Var = new jv6();
        jv6 jv6Var2 = new jv6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                pl9 d = pl9.d(tL_messageReactions.results.get(i).reaction);
                jv6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                pl9 d2 = pl9.d(tL_messageReactions2.results.get(i2).reaction);
                jv6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = jv6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = jv6Var.j(i3);
            pl9 pl9Var = (pl9) jv6Var.n(i3);
            if (!jv6Var2.d(j2)) {
                if (!qs7Var.getMessagesController().M5(j, pl9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < jv6Var2.m(); i4++) {
            long j3 = jv6Var2.j(i4);
            pl9 pl9Var2 = (pl9) jv6Var2.n(i4);
            if (!jv6Var.d(j3)) {
                if (!qs7Var.getMessagesController().M5(j, pl9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                qs7Var.getMessagesController().K5(0L);
            }
            qs7Var.getMessagesController().K5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((qs7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((qs7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        qs7 qs7Var = (qs7) this.b;
        qs7Var.getFileLoader().h((ArrayList) this.d);
        qs7Var.getMessagesController().y3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((qs7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        qs7 qs7Var = (qs7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                qs7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    qs7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                qs7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        l17 l17Var = (l17) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        ooc oocVar = new ooc(photoViewer, str, l17Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            cn.B0(photoViewer.G2, createBitmap, new vk8(oocVar, createBitmap, (byte) 6));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            oocVar.a(epa.r(l17Var.I, j, null, true));
        } else {
            oocVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.run():void");
    }

    public bn7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public bn7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public bn7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public bn7(TLObject tLObject, cq7 cq7Var, long j, h56 h56Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = cq7Var;
        this.c = j;
        this.e = h56Var;
    }
}
