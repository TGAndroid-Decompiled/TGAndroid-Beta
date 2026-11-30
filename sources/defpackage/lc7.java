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
public final class lc7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public lc7(l55 l55Var, u45 u45Var, ngc ngcVar, long j) {
        this.a = (byte) 10;
        this.b = l55Var;
        this.e = u45Var;
        this.d = ngcVar;
        this.c = j;
    }

    private final void a() {
        ef7 ef7Var = (ef7) this.b;
        TLObject tLObject = (TLObject) this.d;
        y36 y36Var = (y36) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ef7Var.j4(groupcall.users, false);
            ef7Var.c4(groupcall.chats, false);
            ed2 ed2Var = new ed2();
            ed2Var.v(ef7Var.getAccountInstance(), j, groupcall);
            ef7Var.d1.k(groupcall.call.id, ed2Var);
            ef7Var.e1.k(j, ed2Var);
            ef7Var.getNotificationCenter().k(lq7.v2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (y36Var != null) {
                y36Var.run();
            }
        }
        ef7Var.m1.remove(Long.valueOf(j));
    }

    private final void b() {
        ef7 ef7Var = (ef7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = ef7Var.M0(Long.valueOf(this.c));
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
        ef7Var.getMessagesStorage().n1(null, arrayList2, true, true);
        ef7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        ef7 ef7Var = (ef7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = ef7Var.V;
        ik6 ik6Var = ef7Var.H1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) ik6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                ik6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) ef7Var.S.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                a77 a77Var = (a77) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        a77 a77Var2 = (a77) arrayList2.get(i2);
                        if (a77Var.e1() == a77Var2.e1()) {
                            arrayList4.set(i, a77Var2);
                            if (a77Var2.k.peer_id.channel_id == 0) {
                                a77 a77Var3 = (a77) sparseArray.get(a77Var2.e1());
                                sparseArray.remove(a77Var2.e1());
                                if (a77Var3 != null) {
                                    sparseArray.put(a77Var3.e1(), a77Var3);
                                }
                            }
                            ef7Var.getNotificationCenter().k(lq7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ef7Var.getNotificationCenter().k(lq7.m0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((uh7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        uh7 uh7Var = (uh7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        ik6 ik6Var = new ik6();
        ik6 ik6Var2 = new ik6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                k89 d = k89.d(tL_messageReactions.results.get(i).reaction);
                ik6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                k89 d2 = k89.d(tL_messageReactions2.results.get(i2).reaction);
                ik6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = ik6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = ik6Var.j(i3);
            k89 k89Var = (k89) ik6Var.n(i3);
            if (!ik6Var2.d(j2)) {
                if (!uh7Var.getMessagesController().G5(j, k89Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < ik6Var2.m(); i4++) {
            long j3 = ik6Var2.j(i4);
            k89 k89Var2 = (k89) ik6Var2.n(i4);
            if (!ik6Var.d(j3)) {
                if (!uh7Var.getMessagesController().G5(j, k89Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                uh7Var.getMessagesController().E5(0L);
            }
            uh7Var.getMessagesController().E5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((uh7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        uh7 uh7Var = (uh7) this.b;
        uh7Var.getFileLoader().h((ArrayList) this.d);
        uh7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((uh7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        uh7 uh7Var = (uh7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                uh7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    uh7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                uh7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        uq6 uq6Var = (uq6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        p8c p8cVar = new p8c(photoViewer, str, uq6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            hl.A0(photoViewer.D2, createBitmap, new i58(p8cVar, createBitmap, (byte) 10));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            p8cVar.a(kba.r(uq6Var.I, j, null, true));
        } else {
            p8cVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc7.run():void");
    }

    public lc7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public lc7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public lc7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public lc7(TLObject tLObject, ef7 ef7Var, long j, ou5 ou5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ef7Var;
        this.c = j;
        this.e = ou5Var;
    }
}
