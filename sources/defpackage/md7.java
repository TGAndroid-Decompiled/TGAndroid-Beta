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

    public md7(j65 j65Var, s55 s55Var, shc shcVar, long j) {
        this.a = (byte) 10;
        this.b = j65Var;
        this.e = s55Var;
        this.d = shcVar;
        this.c = j;
    }

    private final void a() {
        fg7 fg7Var = (fg7) this.b;
        TLObject tLObject = (TLObject) this.d;
        w46 w46Var = (w46) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            fg7Var.j4(groupcall.users, false);
            fg7Var.c4(groupcall.chats, false);
            yd2 yd2Var = new yd2();
            yd2Var.v(fg7Var.getAccountInstance(), j, groupcall);
            fg7Var.d1.k(groupcall.call.id, yd2Var);
            fg7Var.e1.k(j, yd2Var);
            fg7Var.getNotificationCenter().k(nr7.v2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (w46Var != null) {
                w46Var.run();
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
        gl6 gl6Var = fg7Var.H1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) gl6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                gl6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) fg7Var.S.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                a87 a87Var = (a87) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        a87 a87Var2 = (a87) arrayList2.get(i2);
                        if (a87Var.e1() == a87Var2.e1()) {
                            arrayList4.set(i, a87Var2);
                            if (a87Var2.k.peer_id.channel_id == 0) {
                                a87 a87Var3 = (a87) sparseArray.get(a87Var2.e1());
                                sparseArray.remove(a87Var2.e1());
                                if (a87Var3 != null) {
                                    sparseArray.put(a87Var3.e1(), a87Var3);
                                }
                            }
                            fg7Var.getNotificationCenter().k(nr7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        fg7Var.getNotificationCenter().k(nr7.m0, Long.valueOf(j), arrayList2);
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
        gl6 gl6Var = new gl6();
        gl6 gl6Var2 = new gl6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                m99 d = m99.d(tL_messageReactions.results.get(i).reaction);
                gl6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                m99 d2 = m99.d(tL_messageReactions2.results.get(i2).reaction);
                gl6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = gl6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = gl6Var.j(i3);
            m99 m99Var = (m99) gl6Var.n(i3);
            if (!gl6Var2.d(j2)) {
                if (!vi7Var.getMessagesController().G5(j, m99Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < gl6Var2.m(); i4++) {
            long j3 = gl6Var2.j(i4);
            m99 m99Var2 = (m99) gl6Var2.n(i4);
            if (!gl6Var.d(j3)) {
                if (!vi7Var.getMessagesController().G5(j, m99Var2, true) && !z2) {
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
        sr6 sr6Var = (sr6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        u9c u9cVar = new u9c(photoViewer, str, sr6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            gl.A0(photoViewer.D2, createBitmap, new l68(u9cVar, createBitmap, (byte) 9));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            u9cVar.a(nca.r(sr6Var.I, j, null, true));
        } else {
            u9cVar.a(bitmap);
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

    public md7(TLObject tLObject, fg7 fg7Var, long j, vv5 vv5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = fg7Var;
        this.c = j;
        this.e = vv5Var;
    }
}
