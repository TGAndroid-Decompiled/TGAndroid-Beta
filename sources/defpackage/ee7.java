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
public final class ee7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public ee7(c75 c75Var, l65 l65Var, pic picVar, long j) {
        this.a = (byte) 10;
        this.b = c75Var;
        this.e = l65Var;
        this.d = picVar;
        this.c = j;
    }

    private final void a() {
        yg7 yg7Var = (yg7) this.b;
        TLObject tLObject = (TLObject) this.d;
        p56 p56Var = (p56) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            yg7Var.i4(groupcall.users, false);
            yg7Var.b4(groupcall.chats, false);
            le2 le2Var = new le2();
            le2Var.v(yg7Var.getAccountInstance(), j, groupcall);
            yg7Var.d1.k(groupcall.call.id, le2Var);
            yg7Var.e1.k(j, le2Var);
            yg7Var.getNotificationCenter().k(ds7.v2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (p56Var != null) {
                p56Var.run();
            }
        }
        yg7Var.m1.remove(Long.valueOf(j));
    }

    private final void b() {
        yg7 yg7Var = (yg7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = yg7Var.M0(Long.valueOf(this.c));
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
        yg7Var.getMessagesStorage().n1(null, arrayList2, true, true);
        yg7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        yg7 yg7Var = (yg7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = yg7Var.V;
        zl6 zl6Var = yg7Var.H1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) zl6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                zl6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) yg7Var.S.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                s87 s87Var = (s87) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        s87 s87Var2 = (s87) arrayList2.get(i2);
                        if (s87Var.e1() == s87Var2.e1()) {
                            arrayList4.set(i, s87Var2);
                            if (s87Var2.k.peer_id.channel_id == 0) {
                                s87 s87Var3 = (s87) sparseArray.get(s87Var2.e1());
                                sparseArray.remove(s87Var2.e1());
                                if (s87Var3 != null) {
                                    sparseArray.put(s87Var3.e1(), s87Var3);
                                }
                            }
                            yg7Var.getNotificationCenter().k(ds7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        yg7Var.getNotificationCenter().k(ds7.m0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((oj7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        oj7 oj7Var = (oj7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        zl6 zl6Var = new zl6();
        zl6 zl6Var2 = new zl6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                ea9 d = ea9.d(tL_messageReactions.results.get(i).reaction);
                zl6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                ea9 d2 = ea9.d(tL_messageReactions2.results.get(i2).reaction);
                zl6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = zl6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = zl6Var.j(i3);
            ea9 ea9Var = (ea9) zl6Var.n(i3);
            if (!zl6Var2.d(j2)) {
                if (!oj7Var.getMessagesController().F5(j, ea9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < zl6Var2.m(); i4++) {
            long j3 = zl6Var2.j(i4);
            ea9 ea9Var2 = (ea9) zl6Var2.n(i4);
            if (!zl6Var.d(j3)) {
                if (!oj7Var.getMessagesController().F5(j, ea9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                oj7Var.getMessagesController().D5(0L);
            }
            oj7Var.getMessagesController().D5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((oj7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        oj7 oj7Var = (oj7) this.b;
        oj7Var.getFileLoader().h((ArrayList) this.d);
        oj7Var.getMessagesController().s3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((oj7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        oj7 oj7Var = (oj7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                oj7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    oj7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                oj7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        ks6 ks6Var = (ks6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        pac pacVar = new pac(photoViewer, str, ks6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            ol.A0(photoViewer.D2, createBitmap, new c78(pacVar, createBitmap, (byte) 10));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            pacVar.a(cda.r(ks6Var.I, j, null, true));
        } else {
            pacVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee7.run():void");
    }

    public ee7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public ee7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public ee7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public ee7(TLObject tLObject, yg7 yg7Var, long j, ow5 ow5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = yg7Var;
        this.c = j;
        this.e = ow5Var;
    }
}
