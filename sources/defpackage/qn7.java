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
public final class qn7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public qn7(pf5 pf5Var, ye5 ye5Var, kyc kycVar, long j) {
        this.a = (byte) 10;
        this.b = pf5Var;
        this.e = ye5Var;
        this.d = kycVar;
        this.c = j;
    }

    private final void a() {
        pq7 pq7Var = (pq7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat N0 = pq7Var.N0(Long.valueOf(this.c));
        if (N0.usernames != null) {
            for (int i = 0; i < N0.usernames.size(); i++) {
                TLRPC.TL_username tL_username = N0.usernames.get(i);
                if (tL_username != null && tL_username.editable) {
                    tL_username.username = str;
                    break;
                }
            }
        }
        ArrayList<TLRPC.TL_username> arrayList = N0.usernames;
        if (arrayList != null && arrayList.size() < 1) {
            N0.username = str;
        } else {
            if (N0.usernames == null) {
                N0.usernames = new ArrayList<>();
            }
            TLRPC.TL_username tL_username2 = new TLRPC.TL_username();
            tL_username2.username = str;
            tL_username2.active = true;
            tL_username2.editable = true;
            N0.usernames.add(0, tL_username2);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(N0);
        pq7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        pq7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void b() {
        pq7 pq7Var = (pq7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = pq7Var.a0;
        mv6 mv6Var = pq7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) mv6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                mv6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) pq7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                fi7 fi7Var = (fi7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        fi7 fi7Var2 = (fi7) arrayList2.get(i2);
                        if (fi7Var.i1() == fi7Var2.i1()) {
                            arrayList4.set(i, fi7Var2);
                            if (fi7Var2.k.peer_id.channel_id == 0) {
                                fi7 fi7Var3 = (fi7) sparseArray.get(fi7Var2.i1());
                                sparseArray.remove(fi7Var2.i1());
                                if (fi7Var3 != null) {
                                    sparseArray.put(fi7Var3.i1(), fi7Var3);
                                }
                            }
                            pq7Var.getNotificationCenter().k(j38.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        pq7Var.getNotificationCenter().k(j38.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        pq7 pq7Var = (pq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ye6 ye6Var = (ye6) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            pq7Var.o4(groupcall.users, false);
            pq7Var.h4(groupcall.chats, false);
            fh2 fh2Var = new fh2();
            fh2Var.v(pq7Var.getAccountInstance(), j, groupcall);
            pq7Var.i1.k(groupcall.call.id, fh2Var);
            pq7Var.j1.k(j, fh2Var);
            pq7Var.getNotificationCenter().k(j38.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (ye6Var != null) {
                ye6Var.run();
            }
        }
        pq7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        boolean z;
        et7 et7Var = (et7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        mv6 mv6Var = new mv6();
        mv6 mv6Var2 = new mv6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                pm9 d = pm9.d(tL_messageReactions.results.get(i).reaction);
                mv6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                pm9 d2 = pm9.d(tL_messageReactions2.results.get(i2).reaction);
                mv6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = mv6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = mv6Var.j(i3);
            pm9 pm9Var = (pm9) mv6Var.n(i3);
            if (!mv6Var2.d(j2)) {
                if (!et7Var.getMessagesController().L5(j, pm9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < mv6Var2.m(); i4++) {
            long j3 = mv6Var2.j(i4);
            pm9 pm9Var2 = (pm9) mv6Var2.n(i4);
            if (!mv6Var.d(j3)) {
                if (!et7Var.getMessagesController().L5(j, pm9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                et7Var.getMessagesController().J5(0L);
            }
            et7Var.getMessagesController().J5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((et7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((et7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        et7 et7Var = (et7) this.b;
        et7Var.getFileLoader().h((ArrayList) this.d);
        et7Var.getMessagesController().x3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((et7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        et7 et7Var = (et7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                et7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    et7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                et7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        a27 a27Var = (a27) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        xpc xpcVar = new xpc(photoViewer, str, a27Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            cn.B0(photoViewer.G2, createBitmap, new bj8(xpcVar, createBitmap, (byte) 9));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            xpcVar.a(eqa.r(a27Var.I, j, null, true));
        } else {
            xpcVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn7.run():void");
    }

    public qn7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public qn7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public qn7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public qn7(TLObject tLObject, pq7 pq7Var, long j, k56 k56Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = pq7Var;
        this.c = j;
        this.e = k56Var;
    }
}
