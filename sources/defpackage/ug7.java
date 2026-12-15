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
public final class ug7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public ug7(s95 s95Var, b95 b95Var, cnc cncVar, long j) {
        this.a = (byte) 10;
        this.b = s95Var;
        this.e = b95Var;
        this.d = cncVar;
        this.c = j;
    }

    private final void a() {
        oj7 oj7Var = (oj7) this.b;
        TLObject tLObject = (TLObject) this.d;
        l86 l86Var = (l86) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            oj7Var.k4(groupcall.users, false);
            oj7Var.d4(groupcall.chats, false);
            ze2 ze2Var = new ze2();
            ze2Var.v(oj7Var.getAccountInstance(), j, groupcall);
            oj7Var.f1.k(groupcall.call.id, ze2Var);
            oj7Var.g1.k(j, ze2Var);
            oj7Var.getNotificationCenter().k(uv7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (l86Var != null) {
                l86Var.run();
            }
        }
        oj7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        oj7 oj7Var = (oj7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = oj7Var.M0(Long.valueOf(this.c));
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
        oj7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        oj7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        oj7 oj7Var = (oj7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = oj7Var.X;
        wo6 wo6Var = oj7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) wo6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                wo6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) oj7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                db7 db7Var = (db7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        db7 db7Var2 = (db7) arrayList2.get(i2);
                        if (db7Var.f1() == db7Var2.f1()) {
                            arrayList4.set(i, db7Var2);
                            if (db7Var2.k.peer_id.channel_id == 0) {
                                db7 db7Var3 = (db7) sparseArray.get(db7Var2.f1());
                                sparseArray.remove(db7Var2.f1());
                                if (db7Var3 != null) {
                                    sparseArray.put(db7Var3.f1(), db7Var3);
                                }
                            }
                            oj7Var.getNotificationCenter().k(uv7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        oj7Var.getNotificationCenter().k(uv7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j;
        boolean z;
        cm7 cm7Var = (cm7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        wo6 wo6Var = new wo6();
        wo6 wo6Var2 = new wo6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                ae9 d = ae9.d(tL_messageReactions.results.get(i).reaction);
                wo6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                ae9 d2 = ae9.d(tL_messageReactions2.results.get(i2).reaction);
                wo6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = wo6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = wo6Var.j(i3);
            ae9 ae9Var = (ae9) wo6Var.n(i3);
            if (!wo6Var2.d(j2)) {
                if (!cm7Var.getMessagesController().H5(j, ae9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < wo6Var2.m(); i4++) {
            long j3 = wo6Var2.j(i4);
            ae9 ae9Var2 = (ae9) wo6Var2.n(i4);
            if (!wo6Var.d(j3)) {
                if (!cm7Var.getMessagesController().H5(j, ae9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                cm7Var.getMessagesController().F5(0L);
            }
            cm7Var.getMessagesController().F5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((cm7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((cm7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        cm7 cm7Var = (cm7) this.b;
        cm7Var.getFileLoader().h((ArrayList) this.d);
        cm7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((cm7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        cm7 cm7Var = (cm7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                cm7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    cm7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                cm7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        wu6 wu6Var = (wu6) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        long j = this.c;
        bfc bfcVar = new bfc(photoViewer, str, wu6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            bm.A0(photoViewer.D2, createBitmap, new k28(bfcVar, createBitmap, (byte) 24));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            bfcVar.a(tga.r(wu6Var.I, j, null, true));
        } else {
            bfcVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug7.run():void");
    }

    public ug7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public ug7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public ug7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public ug7(TLObject tLObject, oj7 oj7Var, long j, uz5 uz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = oj7Var;
        this.c = j;
        this.e = uz5Var;
    }
}
