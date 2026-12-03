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
public final class ae7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public ae7(e75 e75Var, n65 n65Var, qic qicVar, long j) {
        this.a = (byte) 10;
        this.b = e75Var;
        this.e = n65Var;
        this.d = qicVar;
        this.c = j;
    }

    private final void a() {
        ah7 ah7Var = (ah7) this.b;
        TLObject tLObject = (TLObject) this.d;
        r56 r56Var = (r56) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ah7Var.k4(groupcall.users, false);
            ah7Var.d4(groupcall.chats, false);
            me2 me2Var = new me2();
            me2Var.v(ah7Var.getAccountInstance(), j, groupcall);
            ah7Var.f1.k(groupcall.call.id, me2Var);
            ah7Var.g1.k(j, me2Var);
            ah7Var.getNotificationCenter().k(es7.v2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (r56Var != null) {
                r56Var.run();
            }
        }
        ah7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        ah7 ah7Var = (ah7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = ah7Var.M0(Long.valueOf(this.c));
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
        ah7Var.getMessagesStorage().o1(null, arrayList2, true, true);
        ah7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        ah7 ah7Var = (ah7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = ah7Var.X;
        bm6 bm6Var = ah7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) bm6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                bm6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) ah7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                u87 u87Var = (u87) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        u87 u87Var2 = (u87) arrayList2.get(i2);
                        if (u87Var.f1() == u87Var2.f1()) {
                            arrayList4.set(i, u87Var2);
                            if (u87Var2.k.peer_id.channel_id == 0) {
                                u87 u87Var3 = (u87) sparseArray.get(u87Var2.f1());
                                sparseArray.remove(u87Var2.f1());
                                if (u87Var3 != null) {
                                    sparseArray.put(u87Var3.f1(), u87Var3);
                                }
                            }
                            ah7Var.getNotificationCenter().k(es7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ah7Var.getNotificationCenter().k(es7.m0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((pj7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        pj7 pj7Var = (pj7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        bm6 bm6Var = new bm6();
        bm6 bm6Var2 = new bm6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                ga9 d = ga9.d(tL_messageReactions.results.get(i).reaction);
                bm6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                ga9 d2 = ga9.d(tL_messageReactions2.results.get(i2).reaction);
                bm6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = bm6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = bm6Var.j(i3);
            ga9 ga9Var = (ga9) bm6Var.n(i3);
            if (!bm6Var2.d(j2)) {
                if (!pj7Var.getMessagesController().H5(j, ga9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < bm6Var2.m(); i4++) {
            long j3 = bm6Var2.j(i4);
            ga9 ga9Var2 = (ga9) bm6Var2.n(i4);
            if (!bm6Var.d(j3)) {
                if (!pj7Var.getMessagesController().H5(j, ga9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                pj7Var.getMessagesController().F5(0L);
            }
            pj7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((pj7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        pj7 pj7Var = (pj7) this.b;
        pj7Var.getFileLoader().h((ArrayList) this.d);
        pj7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((pj7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        pj7 pj7Var = (pj7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                pj7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    pj7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                pj7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        ms6 ms6Var = (ms6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        qac qacVar = new qac(photoViewer, str, ms6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            pl.A0(photoViewer.D2, createBitmap, new d78(qacVar, createBitmap, (byte) 10));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            qacVar.a(dda.r(ms6Var.I, j, null, true));
        } else {
            qacVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae7.run():void");
    }

    public ae7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public ae7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public ae7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public ae7(TLObject tLObject, ah7 ah7Var, long j, qw5 qw5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ah7Var;
        this.c = j;
        this.e = qw5Var;
    }
}
