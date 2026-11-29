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
public final class gc7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public gc7(d55 d55Var, v45 v45Var, rfc rfcVar, long j) {
        this.a = (byte) 10;
        this.b = d55Var;
        this.e = v45Var;
        this.d = rfcVar;
        this.c = j;
    }

    private final void a() {
        ye7 ye7Var = (ye7) this.b;
        TLObject tLObject = (TLObject) this.d;
        q36 q36Var = (q36) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ye7Var.k4(groupcall.users, false);
            ye7Var.d4(groupcall.chats, false);
            be2 be2Var = new be2();
            be2Var.v(ye7Var.getAccountInstance(), j, groupcall);
            ye7Var.d1.k(groupcall.call.id, be2Var);
            ye7Var.e1.k(j, be2Var);
            ye7Var.getNotificationCenter().k(op7.v2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (q36Var != null) {
                q36Var.run();
            }
        }
        ye7Var.m1.remove(Long.valueOf(j));
    }

    private final void b() {
        ye7 ye7Var = (ye7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat N0 = ye7Var.N0(Long.valueOf(this.c));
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
        ye7Var.getMessagesStorage().n1(null, arrayList2, true, true);
        ye7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        ye7 ye7Var = (ye7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = ye7Var.V;
        zj6 zj6Var = ye7Var.H1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) zj6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                zj6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) ye7Var.S.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                s67 s67Var = (s67) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        s67 s67Var2 = (s67) arrayList2.get(i2);
                        if (s67Var.e1() == s67Var2.e1()) {
                            arrayList4.set(i, s67Var2);
                            if (s67Var2.k.peer_id.channel_id == 0) {
                                s67 s67Var3 = (s67) sparseArray.get(s67Var2.e1());
                                sparseArray.remove(s67Var2.e1());
                                if (s67Var3 != null) {
                                    sparseArray.put(s67Var3.e1(), s67Var3);
                                }
                            }
                            ye7Var.getNotificationCenter().k(op7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ye7Var.getNotificationCenter().k(op7.m0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((nh7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        nh7 nh7Var = (nh7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        zj6 zj6Var = new zj6();
        zj6 zj6Var2 = new zj6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                l79 d = l79.d(tL_messageReactions.results.get(i).reaction);
                zj6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                l79 d2 = l79.d(tL_messageReactions2.results.get(i2).reaction);
                zj6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = zj6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = zj6Var.j(i3);
            l79 l79Var = (l79) zj6Var.n(i3);
            if (!zj6Var2.d(j2)) {
                if (!nh7Var.getMessagesController().H5(j, l79Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < zj6Var2.m(); i4++) {
            long j3 = zj6Var2.j(i4);
            l79 l79Var2 = (l79) zj6Var2.n(i4);
            if (!zj6Var.d(j3)) {
                if (!nh7Var.getMessagesController().H5(j, l79Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                nh7Var.getMessagesController().F5(0L);
            }
            nh7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((nh7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        nh7 nh7Var = (nh7) this.b;
        nh7Var.getFileLoader().g((ArrayList) this.d);
        nh7Var.getMessagesController().u3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((nh7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        nh7 nh7Var = (nh7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                nh7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    nh7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                nh7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        lq6 lq6Var = (lq6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        s7c s7cVar = new s7c(photoViewer, str, lq6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            hm.z0(photoViewer.D2, createBitmap, new h78(s7cVar, createBitmap, (byte) 6));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            s7cVar.a(jaa.r(lq6Var.I, j, null, true));
        } else {
            s7cVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc7.run():void");
    }

    public gc7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public gc7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public gc7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public gc7(TLObject tLObject, ye7 ye7Var, long j, gu5 gu5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ye7Var;
        this.c = j;
        this.e = gu5Var;
    }
}
