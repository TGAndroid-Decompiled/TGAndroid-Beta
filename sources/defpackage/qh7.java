package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class qh7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public qh7(fb5 fb5Var, pa5 pa5Var, ubf ubfVar, long j) {
        this.a = (byte) 10;
        this.b = fb5Var;
        this.e = pa5Var;
        this.d = ubfVar;
        this.c = j;
    }

    private final void a() {
        mk7 mk7Var = (mk7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        bxb O0 = mk7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                a4d a4dVar = O0.usernames.get(i);
                if (a4dVar != null && a4dVar.editable) {
                    a4dVar.username = str;
                    break;
                }
            }
        }
        ArrayList<a4d> arrayList = O0.usernames;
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
        mk7Var.getMessagesStorage().s1(null, arrayList2, true, true);
        mk7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void b() {
        mk7 mk7Var = (mk7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = mk7Var.a0;
        sp6 sp6Var = mk7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) sp6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                sp6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) mk7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                dc7 dc7Var = (dc7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        dc7 dc7Var2 = (dc7) arrayList2.get(i2);
                        if (dc7Var.j1() == dc7Var2.j1()) {
                            arrayList4.set(i, dc7Var2);
                            if (dc7Var2.k.peer_id.channel_id == 0) {
                                dc7 dc7Var3 = (dc7) sparseArray.get(dc7Var2.j1());
                                sparseArray.remove(dc7Var2.j1());
                                if (dc7Var3 != null) {
                                    sparseArray.put(dc7Var3.j1(), dc7Var3);
                                }
                            }
                            mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        mk7Var.getNotificationCenter().k(ex7.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        mk7 mk7Var = (mk7) this.b;
        TLObject tLObject = (TLObject) this.d;
        u86 u86Var = (u86) this.e;
        long j = this.c;
        if (tLObject != null) {
            ijd ijdVar = (ijd) tLObject;
            mk7Var.o4(ijdVar.users, false);
            mk7Var.h4(ijdVar.chats, false);
            oe2 oe2Var = new oe2();
            oe2Var.v(mk7Var.getAccountInstance(), j, ijdVar);
            mk7Var.i1.k(ijdVar.call.id, oe2Var);
            mk7Var.j1.k(j, oe2Var);
            mk7Var.getNotificationCenter().k(ex7.x2, Long.valueOf(j), Long.valueOf(ijdVar.call.id), Boolean.FALSE);
            if (u86Var != null) {
                u86Var.run();
            }
        }
        mk7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        boolean z;
        cn7 cn7Var = (cn7) this.b;
        iic iicVar = (iic) this.d;
        iic iicVar2 = (iic) this.e;
        sp6 sp6Var = new sp6();
        sp6 sp6Var2 = new sp6();
        if (iicVar.results != null && iicVar.reactions_as_tags) {
            for (int i = 0; i < iicVar.results.size(); i++) {
                af9 e = af9.e(iicVar.results.get(i).reaction);
                sp6Var.k(e.h, e);
            }
        }
        if (iicVar2 != null && iicVar2.results != null && iicVar2.reactions_as_tags) {
            for (int i2 = 0; i2 < iicVar2.results.size(); i2++) {
                af9 e2 = af9.e(iicVar2.results.get(i2).reaction);
                sp6Var2.k(e2.h, e2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = sp6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = sp6Var.j(i3);
            af9 af9Var = (af9) sp6Var.n(i3);
            if (!sp6Var2.d(j2)) {
                if (!cn7Var.getMessagesController().L5(j, af9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < sp6Var2.m(); i4++) {
            long j3 = sp6Var2.j(i4);
            af9 af9Var2 = (af9) sp6Var2.n(i4);
            if (!sp6Var.d(j3)) {
                if (!cn7Var.getMessagesController().L5(j, af9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                cn7Var.getMessagesController().J5(0L);
            }
            cn7Var.getMessagesController().J5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((cn7) this.b).getMessagesController().J((q0c) this.d, (g8c) this.e, j);
    }

    private final void f() {
        cn7 cn7Var = (cn7) this.b;
        cn7Var.getFileLoader().h((ArrayList) this.d);
        cn7Var.getMessagesController().w3((ArrayList) this.e, this.c);
    }

    private final void g() {
        ((bxb[]) this.d)[0] = ((cn7) this.b).R(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void h() {
        ((k2d[]) this.d)[0] = ((cn7) this.b).k0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh7.i():void");
    }

    private final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh7.j():void");
    }

    private final void k() {
        cn7 cn7Var = (cn7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                cn7Var.X(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    cn7Var.o0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                cn7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        bw6 bw6Var = (bw6) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        long j = this.c;
        k3f k3fVar = new k3f(photoViewer, str, bw6Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            nm.B0(photoViewer.G2, createBitmap, new oc8(k3fVar, createBitmap, (byte) 11));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            k3fVar.a(oha.r(bw6Var.I, j, null, true));
        } else {
            k3fVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh7.run():void");
    }

    public qh7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public qh7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public qh7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public qh7(TLObject tLObject, mk7 mk7Var, long j, hz5 hz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = mk7Var;
        this.c = j;
        this.e = hz5Var;
    }
}
