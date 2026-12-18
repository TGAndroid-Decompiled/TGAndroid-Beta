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
public final class jm7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public jm7(ge5 ge5Var, pd5 pd5Var, yvc yvcVar, long j) {
        this.a = (byte) 10;
        this.b = ge5Var;
        this.e = pd5Var;
        this.d = yvcVar;
        this.c = j;
    }

    private final void a() {
        ep7 ep7Var = (ep7) this.b;
        TLObject tLObject = (TLObject) this.d;
        qd6 qd6Var = (qd6) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ep7Var.k4(groupcall.users, false);
            ep7Var.d4(groupcall.chats, false);
            bg2 bg2Var = new bg2();
            bg2Var.v(ep7Var.getAccountInstance(), j, groupcall);
            ep7Var.i1.k(groupcall.call.id, bg2Var);
            ep7Var.j1.k(j, bg2Var);
            ep7Var.getNotificationCenter().k(v18.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (qd6Var != null) {
                qd6Var.run();
            }
        }
        ep7Var.r1.remove(Long.valueOf(j));
    }

    private final void b() {
        ep7 ep7Var = (ep7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = ep7Var.M0(Long.valueOf(this.c));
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
        ep7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        ep7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        ep7 ep7Var = (ep7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = ep7Var.a0;
        cu6 cu6Var = ep7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) cu6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                cu6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) ep7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                ug7 ug7Var = (ug7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        ug7 ug7Var2 = (ug7) arrayList2.get(i2);
                        if (ug7Var.f1() == ug7Var2.f1()) {
                            arrayList4.set(i, ug7Var2);
                            if (ug7Var2.k.peer_id.channel_id == 0) {
                                ug7 ug7Var3 = (ug7) sparseArray.get(ug7Var2.f1());
                                sparseArray.remove(ug7Var2.f1());
                                if (ug7Var3 != null) {
                                    sparseArray.put(ug7Var3.f1(), ug7Var3);
                                }
                            }
                            ep7Var.getNotificationCenter().k(v18.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ep7Var.getNotificationCenter().k(v18.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j;
        boolean z;
        sr7 sr7Var = (sr7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        cu6 cu6Var = new cu6();
        cu6 cu6Var2 = new cu6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                vk9 d = vk9.d(tL_messageReactions.results.get(i).reaction);
                cu6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                vk9 d2 = vk9.d(tL_messageReactions2.results.get(i2).reaction);
                cu6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = cu6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = cu6Var.j(i3);
            vk9 vk9Var = (vk9) cu6Var.n(i3);
            if (!cu6Var2.d(j2)) {
                if (!sr7Var.getMessagesController().H5(j, vk9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < cu6Var2.m(); i4++) {
            long j3 = cu6Var2.j(i4);
            vk9 vk9Var2 = (vk9) cu6Var2.n(i4);
            if (!cu6Var.d(j3)) {
                if (!sr7Var.getMessagesController().H5(j, vk9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                sr7Var.getMessagesController().F5(0L);
            }
            sr7Var.getMessagesController().F5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((sr7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((sr7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        sr7 sr7Var = (sr7) this.b;
        sr7Var.getFileLoader().h((ArrayList) this.d);
        sr7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((sr7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        sr7 sr7Var = (sr7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                sr7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    sr7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                sr7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        p07 p07Var = (p07) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        rnc rncVar = new rnc(photoViewer, str, p07Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            cm.A0(photoViewer.G2, createBitmap, new ik8(rncVar, createBitmap, (byte) 6));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            rncVar.a(noa.r(p07Var.I, j, null, true));
        } else {
            rncVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm7.run():void");
    }

    public jm7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public jm7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public jm7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public jm7(TLObject tLObject, ep7 ep7Var, long j, t46 t46Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ep7Var;
        this.c = j;
        this.e = t46Var;
    }
}
