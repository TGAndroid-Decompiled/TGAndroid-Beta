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
public final class sn7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public sn7(hf5 hf5Var, re5 re5Var, qhe qheVar, long j) {
        this.a = (byte) 10;
        this.b = hf5Var;
        this.e = re5Var;
        this.d = qheVar;
        this.c = j;
    }

    private final void a() {
        kq7 kq7Var = (kq7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                cgc cgcVar = O0.usernames.get(i);
                if (cgcVar != null && cgcVar.editable) {
                    cgcVar.username = str;
                    break;
                }
            }
        }
        ArrayList<cgc> arrayList = O0.usernames;
        if (arrayList != null && arrayList.size() < 1) {
            O0.username = str;
        } else {
            if (O0.usernames == null) {
                O0.usernames = new ArrayList<>();
            }
            ?? tLObject = new TLObject();
            tLObject.username = str;
            tLObject.active = true;
            tLObject.editable = true;
            O0.usernames.add(0, tLObject);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(O0);
        kq7Var.getMessagesStorage().r1(null, arrayList2, true, true);
        kq7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void b() {
        kq7 kq7Var = (kq7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = kq7Var.a0;
        fv6 fv6Var = kq7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) fv6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                fv6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) kq7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                vh7 vh7Var = (vh7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        vh7 vh7Var2 = (vh7) arrayList2.get(i2);
                        if (vh7Var.i1() == vh7Var2.i1()) {
                            arrayList4.set(i, vh7Var2);
                            if (vh7Var2.k.peer_id.channel_id == 0) {
                                vh7 vh7Var3 = (vh7) sparseArray.get(vh7Var2.i1());
                                sparseArray.remove(vh7Var2.i1());
                                if (vh7Var3 != null) {
                                    sparseArray.put(vh7Var3.i1(), vh7Var3);
                                }
                            }
                            kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        kq7Var.getNotificationCenter().k(e38.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        kq7 kq7Var = (kq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        qe6 qe6Var = (qe6) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            kq7Var.q4(groupcall.users, false);
            kq7Var.j4(groupcall.chats, false);
            wg2 wg2Var = new wg2();
            wg2Var.v(kq7Var.getAccountInstance(), j, groupcall);
            kq7Var.i1.k(groupcall.call.id, wg2Var);
            kq7Var.j1.k(j, wg2Var);
            kq7Var.getNotificationCenter().k(e38.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (qe6Var != null) {
                qe6Var.run();
            }
        }
        kq7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        boolean z;
        at7 at7Var = (at7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        fv6 fv6Var = new fv6();
        fv6 fv6Var2 = new fv6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                jm9 d = jm9.d(tL_messageReactions.results.get(i).reaction);
                fv6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                jm9 d2 = jm9.d(tL_messageReactions2.results.get(i2).reaction);
                fv6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = fv6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = fv6Var.j(i3);
            jm9 jm9Var = (jm9) fv6Var.n(i3);
            if (!fv6Var2.d(j2)) {
                if (!at7Var.getMessagesController().N5(j, jm9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < fv6Var2.m(); i4++) {
            long j3 = fv6Var2.j(i4);
            jm9 jm9Var2 = (jm9) fv6Var2.n(i4);
            if (!fv6Var.d(j3)) {
                if (!at7Var.getMessagesController().N5(j, jm9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                at7Var.getMessagesController().L5(0L);
            }
            at7Var.getMessagesController().L5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((at7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((at7) this.b).j0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        at7 at7Var = (at7) this.b;
        at7Var.getFileLoader().h((ArrayList) this.d);
        at7Var.getMessagesController().y3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((at7) this.b).Q(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        at7 at7Var = (at7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                at7Var.W(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    at7Var.n0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                at7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        t17 t17Var = (t17) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        b9e b9eVar = new b9e(photoViewer, str, t17Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            an.B0(photoViewer.G2, createBitmap, new wi8(b9eVar, createBitmap, (byte) 9));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            b9eVar.a(wpa.r(t17Var.I, j, null, true));
        } else {
            b9eVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn7.run():void");
    }

    public sn7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public sn7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public sn7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public sn7(TLObject tLObject, kq7 kq7Var, long j, c56 c56Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = kq7Var;
        this.c = j;
        this.e = c56Var;
    }
}
