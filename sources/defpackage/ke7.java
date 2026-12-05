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
public final class ke7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public ke7(m75 m75Var, v65 v65Var, fkc fkcVar, long j) {
        this.a = (byte) 10;
        this.b = m75Var;
        this.e = v65Var;
        this.d = fkcVar;
        this.c = j;
    }

    private final void a() {
        kh7 kh7Var = (kh7) this.b;
        TLObject tLObject = (TLObject) this.d;
        a66 a66Var = (a66) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            kh7Var.k4(groupcall.users, false);
            kh7Var.d4(groupcall.chats, false);
            le2 le2Var = new le2();
            le2Var.v(kh7Var.getAccountInstance(), j, groupcall);
            kh7Var.f1.k(groupcall.call.id, le2Var);
            kh7Var.g1.k(j, le2Var);
            kh7Var.getNotificationCenter().k(rt7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (a66Var != null) {
                a66Var.run();
            }
        }
        kh7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        kh7 kh7Var = (kh7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = kh7Var.M0(Long.valueOf(this.c));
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
        kh7Var.getMessagesStorage().o1(null, arrayList2, true, true);
        kh7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        kh7 kh7Var = (kh7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = kh7Var.X;
        lm6 lm6Var = kh7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) lm6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                lm6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) kh7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                e97 e97Var = (e97) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        e97 e97Var2 = (e97) arrayList2.get(i2);
                        if (e97Var.f1() == e97Var2.f1()) {
                            arrayList4.set(i, e97Var2);
                            if (e97Var2.k.peer_id.channel_id == 0) {
                                e97 e97Var3 = (e97) sparseArray.get(e97Var2.f1());
                                sparseArray.remove(e97Var2.f1());
                                if (e97Var3 != null) {
                                    sparseArray.put(e97Var3.f1(), e97Var3);
                                }
                            }
                            kh7Var.getNotificationCenter().k(rt7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        kh7Var.getNotificationCenter().k(rt7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((ak7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        ak7 ak7Var = (ak7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        lm6 lm6Var = new lm6();
        lm6 lm6Var2 = new lm6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                nb9 d = nb9.d(tL_messageReactions.results.get(i).reaction);
                lm6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                nb9 d2 = nb9.d(tL_messageReactions2.results.get(i2).reaction);
                lm6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = lm6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = lm6Var.j(i3);
            nb9 nb9Var = (nb9) lm6Var.n(i3);
            if (!lm6Var2.d(j2)) {
                if (!ak7Var.getMessagesController().H5(j, nb9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < lm6Var2.m(); i4++) {
            long j3 = lm6Var2.j(i4);
            nb9 nb9Var2 = (nb9) lm6Var2.n(i4);
            if (!lm6Var.d(j3)) {
                if (!ak7Var.getMessagesController().H5(j, nb9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                ak7Var.getMessagesController().F5(0L);
            }
            ak7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((ak7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        ak7 ak7Var = (ak7) this.b;
        ak7Var.getFileLoader().h((ArrayList) this.d);
        ak7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((ak7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        ak7 ak7Var = (ak7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ak7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    ak7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                ak7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        ws6 ws6Var = (ws6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        dcc dccVar = new dcc(photoViewer, str, ws6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            pl.A0(photoViewer.D2, createBitmap, new s38(dccVar, createBitmap, (byte) 20));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            dccVar.a(kea.r(ws6Var.I, j, null, true));
        } else {
            dccVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke7.run():void");
    }

    public ke7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public ke7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public ke7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public ke7(TLObject tLObject, kh7 kh7Var, long j, yw5 yw5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = kh7Var;
        this.c = j;
        this.e = yw5Var;
    }
}
