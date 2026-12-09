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
public final class eg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public eg7(x85 x85Var, h85 h85Var, glc glcVar, long j) {
        this.a = (byte) 10;
        this.b = x85Var;
        this.e = h85Var;
        this.d = glcVar;
        this.c = j;
    }

    private final void a() {
        xi7 xi7Var = (xi7) this.b;
        TLObject tLObject = (TLObject) this.d;
        n76 n76Var = (n76) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            xi7Var.k4(groupcall.users, false);
            xi7Var.d4(groupcall.chats, false);
            ue2 ue2Var = new ue2();
            ue2Var.v(xi7Var.getAccountInstance(), j, groupcall);
            xi7Var.f1.k(groupcall.call.id, ue2Var);
            xi7Var.g1.k(j, ue2Var);
            xi7Var.getNotificationCenter().k(dv7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (n76Var != null) {
                n76Var.run();
            }
        }
        xi7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        xi7 xi7Var = (xi7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = xi7Var.M0(Long.valueOf(this.c));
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
        xi7Var.getMessagesStorage().o1(null, arrayList2, true, true);
        xi7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        xi7 xi7Var = (xi7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = xi7Var.X;
        wn6 wn6Var = xi7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) wn6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                wn6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) xi7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                pa7 pa7Var = (pa7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        pa7 pa7Var2 = (pa7) arrayList2.get(i2);
                        if (pa7Var.f1() == pa7Var2.f1()) {
                            arrayList4.set(i, pa7Var2);
                            if (pa7Var2.k.peer_id.channel_id == 0) {
                                pa7 pa7Var3 = (pa7) sparseArray.get(pa7Var2.f1());
                                sparseArray.remove(pa7Var2.f1());
                                if (pa7Var3 != null) {
                                    sparseArray.put(pa7Var3.f1(), pa7Var3);
                                }
                            }
                            xi7Var.getNotificationCenter().k(dv7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        xi7Var.getNotificationCenter().k(dv7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((ml7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        ml7 ml7Var = (ml7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        wn6 wn6Var = new wn6();
        wn6 wn6Var2 = new wn6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                bd9 d = bd9.d(tL_messageReactions.results.get(i).reaction);
                wn6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                bd9 d2 = bd9.d(tL_messageReactions2.results.get(i2).reaction);
                wn6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = wn6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = wn6Var.j(i3);
            bd9 bd9Var = (bd9) wn6Var.n(i3);
            if (!wn6Var2.d(j2)) {
                if (!ml7Var.getMessagesController().H5(j, bd9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < wn6Var2.m(); i4++) {
            long j3 = wn6Var2.j(i4);
            bd9 bd9Var2 = (bd9) wn6Var2.n(i4);
            if (!wn6Var.d(j3)) {
                if (!ml7Var.getMessagesController().H5(j, bd9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                ml7Var.getMessagesController().F5(0L);
            }
            ml7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((ml7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        ml7 ml7Var = (ml7) this.b;
        ml7Var.getFileLoader().h((ArrayList) this.d);
        ml7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((ml7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        ml7 ml7Var = (ml7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ml7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    ml7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                ml7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        hu6 hu6Var = (hu6) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        long j = this.c;
        ddc ddcVar = new ddc(photoViewer, str, hu6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            bm.A0(photoViewer.D2, createBitmap, new y38(ddcVar, createBitmap, (byte) 23));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            ddcVar.a(qfa.r(hu6Var.I, j, null, true));
        } else {
            ddcVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg7.run():void");
    }

    public eg7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public eg7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public eg7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public eg7(TLObject tLObject, xi7 xi7Var, long j, ry5 ry5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = xi7Var;
        this.c = j;
        this.e = ry5Var;
    }
}
