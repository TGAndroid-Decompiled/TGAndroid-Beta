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
public final class md7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public md7(i65 i65Var, r55 r55Var, vhc vhcVar, long j) {
        this.a = (byte) 10;
        this.b = i65Var;
        this.e = r55Var;
        this.d = vhcVar;
        this.c = j;
    }

    private final void a() {
        fg7 fg7Var = (fg7) this.b;
        TLObject tLObject = (TLObject) this.d;
        v46 v46Var = (v46) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            fg7Var.j4(groupcall.users, false);
            fg7Var.c4(groupcall.chats, false);
            yd2 yd2Var = new yd2();
            yd2Var.v(fg7Var.getAccountInstance(), j, groupcall);
            fg7Var.d1.k(groupcall.call.id, yd2Var);
            fg7Var.e1.k(j, yd2Var);
            fg7Var.getNotificationCenter().k(or7.v2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (v46Var != null) {
                v46Var.run();
            }
        }
        fg7Var.m1.remove(Long.valueOf(j));
    }

    private final void b() {
        fg7 fg7Var = (fg7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(this.c));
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
        fg7Var.getMessagesStorage().n1(null, arrayList2, true, true);
        fg7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        fg7 fg7Var = (fg7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = fg7Var.V;
        fl6 fl6Var = fg7Var.H1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) fl6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                fl6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) fg7Var.S.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                z77 z77Var = (z77) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        z77 z77Var2 = (z77) arrayList2.get(i2);
                        if (z77Var.e1() == z77Var2.e1()) {
                            arrayList4.set(i, z77Var2);
                            if (z77Var2.k.peer_id.channel_id == 0) {
                                z77 z77Var3 = (z77) sparseArray.get(z77Var2.e1());
                                sparseArray.remove(z77Var2.e1());
                                if (z77Var3 != null) {
                                    sparseArray.put(z77Var3.e1(), z77Var3);
                                }
                            }
                            fg7Var.getNotificationCenter().k(or7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        fg7Var.getNotificationCenter().k(or7.m0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((vi7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        vi7 vi7Var = (vi7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        fl6 fl6Var = new fl6();
        fl6 fl6Var2 = new fl6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                o99 d = o99.d(tL_messageReactions.results.get(i).reaction);
                fl6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                o99 d2 = o99.d(tL_messageReactions2.results.get(i2).reaction);
                fl6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = fl6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = fl6Var.j(i3);
            o99 o99Var = (o99) fl6Var.n(i3);
            if (!fl6Var2.d(j2)) {
                if (!vi7Var.getMessagesController().G5(j, o99Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < fl6Var2.m(); i4++) {
            long j3 = fl6Var2.j(i4);
            o99 o99Var2 = (o99) fl6Var2.n(i4);
            if (!fl6Var.d(j3)) {
                if (!vi7Var.getMessagesController().G5(j, o99Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                vi7Var.getMessagesController().E5(0L);
            }
            vi7Var.getMessagesController().E5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((vi7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        vi7 vi7Var = (vi7) this.b;
        vi7Var.getFileLoader().h((ArrayList) this.d);
        vi7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((vi7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        vi7 vi7Var = (vi7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                vi7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    vi7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                vi7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        rr6 rr6Var = (rr6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        x9c x9cVar = new x9c(photoViewer, str, rr6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            gl.A0(photoViewer.D2, createBitmap, new n68(x9cVar, createBitmap, (byte) 10));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            x9cVar.a(oca.r(rr6Var.I, j, null, true));
        } else {
            x9cVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md7.run():void");
    }

    public md7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public md7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public md7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public md7(TLObject tLObject, fg7 fg7Var, long j, uv5 uv5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = fg7Var;
        this.c = j;
        this.e = uv5Var;
    }
}
