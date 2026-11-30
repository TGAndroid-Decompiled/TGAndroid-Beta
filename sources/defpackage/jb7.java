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
public final class jb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public jb7(h45 h45Var, z35 z35Var, gfc gfcVar, long j) {
        this.a = (byte) 10;
        this.b = h45Var;
        this.e = z35Var;
        this.d = gfcVar;
        this.c = j;
    }

    private final void a() {
        ce7 ce7Var = (ce7) this.b;
        TLObject tLObject = (TLObject) this.d;
        v26 v26Var = (v26) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ce7Var.j4(groupcall.users, false);
            ce7Var.c4(groupcall.chats, false);
            dd2 dd2Var = new dd2();
            dd2Var.v(ce7Var.getAccountInstance(), j, groupcall);
            ce7Var.d1.k(groupcall.call.id, dd2Var);
            ce7Var.e1.k(j, dd2Var);
            ce7Var.getNotificationCenter().k(ep7.w2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (v26Var != null) {
                v26Var.run();
            }
        }
        ce7Var.m1.remove(Long.valueOf(j));
    }

    private final void b() {
        ce7 ce7Var = (ce7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = ce7Var.M0(Long.valueOf(this.c));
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
        ce7Var.getMessagesStorage().n1(null, arrayList2, true, true);
        ce7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void c() {
        ce7 ce7Var = (ce7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = ce7Var.V;
        ej6 ej6Var = ce7Var.H1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) ej6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                ej6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) ce7Var.S.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                y57 y57Var = (y57) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        y57 y57Var2 = (y57) arrayList2.get(i2);
                        if (y57Var.e1() == y57Var2.e1()) {
                            arrayList4.set(i, y57Var2);
                            if (y57Var2.k.peer_id.channel_id == 0) {
                                y57 y57Var3 = (y57) sparseArray.get(y57Var2.e1());
                                sparseArray.remove(y57Var2.e1());
                                if (y57Var3 != null) {
                                    sparseArray.put(y57Var3.e1(), y57Var3);
                                }
                            }
                            ce7Var.getNotificationCenter().k(ep7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ce7Var.getNotificationCenter().k(ep7.m0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j = this.c;
        ((rg7) this.b).getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, j);
    }

    private final void e() {
        long j;
        boolean z;
        rg7 rg7Var = (rg7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        ej6 ej6Var = new ej6();
        ej6 ej6Var2 = new ej6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                e79 d = e79.d(tL_messageReactions.results.get(i).reaction);
                ej6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                e79 d2 = e79.d(tL_messageReactions2.results.get(i2).reaction);
                ej6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = ej6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = ej6Var.j(i3);
            e79 e79Var = (e79) ej6Var.n(i3);
            if (!ej6Var2.d(j2)) {
                if (!rg7Var.getMessagesController().G5(j, e79Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < ej6Var2.m(); i4++) {
            long j3 = ej6Var2.j(i4);
            e79 e79Var2 = (e79) ej6Var2.n(i4);
            if (!ej6Var.d(j3)) {
                if (!rg7Var.getMessagesController().G5(j, e79Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                rg7Var.getMessagesController().E5(0L);
            }
            rg7Var.getMessagesController().E5(j);
        }
    }

    private final void f() {
        ((TLRPC.User[]) this.d)[0] = ((rg7) this.b).i0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void g() {
        rg7 rg7Var = (rg7) this.b;
        rg7Var.getFileLoader().h((ArrayList) this.d);
        rg7Var.getMessagesController().t3((ArrayList) this.e, this.c);
    }

    private final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb7.h():void");
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb7.i():void");
    }

    private final void j() {
        ((TLRPC.Chat[]) this.d)[0] = ((rg7) this.b).P(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void k() {
        rg7 rg7Var = (rg7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                rg7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    rg7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                rg7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        rp6 rp6Var = (rp6) this.e;
        Drawable[] drawableArr = PhotoViewer.d9;
        long j = this.c;
        i7c i7cVar = new i7c(photoViewer, str, rp6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            gl.A0(photoViewer.D2, createBitmap, new b48(i7cVar, createBitmap, (byte) 9));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            i7cVar.a(eaa.r(rp6Var.I, j, null, true));
        } else {
            i7cVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb7.run():void");
    }

    public jb7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public jb7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public jb7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public jb7(TLObject tLObject, ce7 ce7Var, long j, lt5 lt5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ce7Var;
        this.c = j;
        this.e = lt5Var;
    }
}
