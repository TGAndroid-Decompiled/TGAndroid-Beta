package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class kg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public kg7(db5 db5Var, oa5 oa5Var, d8f d8fVar, long j) {
        this.a = (byte) 10;
        this.b = db5Var;
        this.e = oa5Var;
        this.d = d8fVar;
        this.c = j;
    }

    private final void a() {
        gj7 gj7Var = (gj7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        tub O0 = gj7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                g1d g1dVar = O0.usernames.get(i);
                if (g1dVar != null && g1dVar.editable) {
                    g1dVar.username = str;
                    break;
                }
            }
        }
        ArrayList<g1d> arrayList = O0.usernames;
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
        gj7Var.getMessagesStorage().r1(null, arrayList2, true, true);
        gj7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void b() {
        gj7 gj7Var = (gj7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = gj7Var.a0;
        xo6 xo6Var = gj7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) xo6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                xo6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) gj7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                xa7 xa7Var = (xa7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        xa7 xa7Var2 = (xa7) arrayList2.get(i2);
                        if (xa7Var.j1() == xa7Var2.j1()) {
                            arrayList4.set(i, xa7Var2);
                            if (xa7Var2.k.peer_id.channel_id == 0) {
                                xa7 xa7Var3 = (xa7) sparseArray.get(xa7Var2.j1());
                                sparseArray.remove(xa7Var2.j1());
                                if (xa7Var3 != null) {
                                    sparseArray.put(xa7Var3.j1(), xa7Var3);
                                }
                            }
                            gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        gj7Var.getNotificationCenter().k(yv7.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        gj7 gj7Var = (gj7) this.b;
        TLObject tLObject = (TLObject) this.d;
        r86 r86Var = (r86) this.e;
        long j = this.c;
        if (tLObject != null) {
            ogd ogdVar = (ogd) tLObject;
            gj7Var.q4(ogdVar.users, false);
            gj7Var.j4(ogdVar.chats, false);
            ne2 ne2Var = new ne2();
            ne2Var.v(gj7Var.getAccountInstance(), j, ogdVar);
            gj7Var.i1.k(ogdVar.call.id, ne2Var);
            gj7Var.j1.k(j, ne2Var);
            gj7Var.getNotificationCenter().k(yv7.x2, Long.valueOf(j), Long.valueOf(ogdVar.call.id), Boolean.FALSE);
            if (r86Var != null) {
                r86Var.run();
            }
        }
        gj7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        boolean z;
        xl7 xl7Var = (xl7) this.b;
        qfc qfcVar = (qfc) this.d;
        qfc qfcVar2 = (qfc) this.e;
        xo6 xo6Var = new xo6();
        xo6 xo6Var2 = new xo6();
        if (qfcVar.results != null && qfcVar.reactions_as_tags) {
            for (int i = 0; i < qfcVar.results.size(); i++) {
                id9 e = id9.e(qfcVar.results.get(i).reaction);
                xo6Var.k(e.h, e);
            }
        }
        if (qfcVar2 != null && qfcVar2.results != null && qfcVar2.reactions_as_tags) {
            for (int i2 = 0; i2 < qfcVar2.results.size(); i2++) {
                id9 e2 = id9.e(qfcVar2.results.get(i2).reaction);
                xo6Var2.k(e2.h, e2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = xo6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = xo6Var.j(i3);
            id9 id9Var = (id9) xo6Var.n(i3);
            if (!xo6Var2.d(j2)) {
                if (!xl7Var.getMessagesController().N5(j, id9Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < xo6Var2.m(); i4++) {
            long j3 = xo6Var2.j(i4);
            id9 id9Var2 = (id9) xo6Var2.n(i4);
            if (!xo6Var.d(j3)) {
                if (!xl7Var.getMessagesController().N5(j, id9Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                xl7Var.getMessagesController().L5(0L);
            }
            xl7Var.getMessagesController().L5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((xl7) this.b).getMessagesController().J((iyb) this.d, (p5c) this.e, j);
    }

    private final void f() {
        xl7 xl7Var = (xl7) this.b;
        xl7Var.getFileLoader().h((ArrayList) this.d);
        xl7Var.getMessagesController().y3((ArrayList) this.e, this.c);
    }

    private final void g() {
        ((tub[]) this.d)[0] = ((xl7) this.b).Q(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void h() {
        ((qzc[]) this.d)[0] = ((xl7) this.b).j0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg7.i():void");
    }

    private final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg7.j():void");
    }

    private final void k() {
        xl7 xl7Var = (xl7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                xl7Var.W(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    xl7Var.n0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                xl7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        uu6 uu6Var = (uu6) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        yze yzeVar = new yze(photoViewer, str, uu6Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            nm.B0(photoViewer.G2, createBitmap, new nd8(yzeVar, createBitmap, (byte) 6));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            yzeVar.a(vfa.r(uu6Var.I, j, null, true));
        } else {
            yzeVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg7.run():void");
    }

    public kg7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public kg7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public kg7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public kg7(TLObject tLObject, gj7 gj7Var, long j, oz5 oz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = gj7Var;
        this.c = j;
        this.e = oz5Var;
    }
}
