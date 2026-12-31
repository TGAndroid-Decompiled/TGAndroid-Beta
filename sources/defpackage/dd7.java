package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class dd7 implements Runnable {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;

    public dd7(l85 l85Var, v75 v75Var, yjf yjfVar, long j) {
        this.a = (byte) 10;
        this.b = l85Var;
        this.e = v75Var;
        this.d = yjfVar;
        this.c = j;
    }

    private final void a() {
        gg7 gg7Var = (gg7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        iqb O0 = gg7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                sad sadVar = O0.usernames.get(i);
                if (sadVar != null && sadVar.editable) {
                    sadVar.username = str;
                    break;
                }
            }
        }
        ArrayList<sad> arrayList = O0.usernames;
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
        gg7Var.getMessagesStorage().s1(null, arrayList2, true, true);
        gg7Var.getNotificationCenter().k(2, 8192);
        runnable.run();
    }

    private final void b() {
        gg7 gg7Var = (gg7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = gg7Var.a0;
        bm6 bm6Var = gg7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) bm6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                bm6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) gg7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                z77 z77Var = (z77) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        z77 z77Var2 = (z77) arrayList2.get(i2);
                        if (z77Var.j1() == z77Var2.j1()) {
                            arrayList4.set(i, z77Var2);
                            if (z77Var2.k.peer_id.channel_id == 0) {
                                z77 z77Var3 = (z77) sparseArray.get(z77Var2.j1());
                                sparseArray.remove(z77Var2.j1());
                                if (z77Var3 != null) {
                                    sparseArray.put(z77Var3.j1(), z77Var3);
                                }
                            }
                            gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        gg7Var.getNotificationCenter().k(ws7.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        gg7 gg7Var = (gg7) this.b;
        TLObject tLObject = (TLObject) this.d;
        j56 j56Var = (j56) this.e;
        long j = this.c;
        if (tLObject != null) {
            csd csdVar = (csd) tLObject;
            gg7Var.o4(csdVar.users, false);
            gg7Var.h4(csdVar.chats, false);
            ed2 ed2Var = new ed2();
            ed2Var.v(gg7Var.getAccountInstance(), j, csdVar);
            gg7Var.i1.k(csdVar.call.id, ed2Var);
            gg7Var.j1.k(j, ed2Var);
            gg7Var.getNotificationCenter().k(ws7.x2, Long.valueOf(j), Long.valueOf(csdVar.call.id), Boolean.FALSE);
            if (j56Var != null) {
                j56Var.run();
            }
        }
        gg7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        boolean z;
        wi7 wi7Var = (wi7) this.b;
        ygc ygcVar = (ygc) this.d;
        ygc ygcVar2 = (ygc) this.e;
        bm6 bm6Var = new bm6();
        bm6 bm6Var2 = new bm6();
        if (ygcVar.results != null && ygcVar.reactions_as_tags) {
            for (int i = 0; i < ygcVar.results.size(); i++) {
                p99 e = p99.e(ygcVar.results.get(i).reaction);
                bm6Var.k(e.h, e);
            }
        }
        if (ygcVar2 != null && ygcVar2.results != null && ygcVar2.reactions_as_tags) {
            for (int i2 = 0; i2 < ygcVar2.results.size(); i2++) {
                p99 e2 = p99.e(ygcVar2.results.get(i2).reaction);
                bm6Var2.k(e2.h, e2);
            }
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            int m = bm6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = bm6Var.j(i3);
            p99 p99Var = (p99) bm6Var.n(i3);
            if (!bm6Var2.d(j2)) {
                if (!wi7Var.getMessagesController().L5(j, p99Var, false) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            i3++;
        }
        for (int i4 = 0; i4 < bm6Var2.m(); i4++) {
            long j3 = bm6Var2.j(i4);
            p99 p99Var2 = (p99) bm6Var2.n(i4);
            if (!bm6Var.d(j3)) {
                if (!wi7Var.getMessagesController().L5(j, p99Var2, true) && !z2) {
                    z = false;
                } else {
                    z = true;
                }
                z2 = z;
            }
        }
        if (z2) {
            if (j != 0) {
                wi7Var.getMessagesController().J5(0L);
            }
            wi7Var.getMessagesController().J5(j);
        }
    }

    private final void e() {
        long j = this.c;
        ((wi7) this.b).getMessagesController().J((evb) this.d, (h4c) this.e, j);
    }

    private final void f() {
        wi7 wi7Var = (wi7) this.b;
        wi7Var.getFileLoader().h((ArrayList) this.d);
        wi7Var.getMessagesController().w3((ArrayList) this.e, this.c);
    }

    private final void g() {
        ((iqb[]) this.d)[0] = ((wi7) this.b).R(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void h() {
        ((s8d[]) this.d)[0] = ((wi7) this.b).k0(this.c);
        ((CountDownLatch) this.e).countDown();
    }

    private final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd7.i():void");
    }

    private final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd7.j():void");
    }

    private final void k() {
        wi7 wi7Var = (wi7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                wi7Var.X(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    wi7Var.o0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                wi7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    private final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd7.l():void");
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        ds6 ds6Var = (ds6) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        long j = this.c;
        sbf sbfVar = new sbf(photoViewer, str, ds6Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            pm.B0(photoViewer.G2, createBitmap, new y78(sbfVar, createBitmap, (byte) 11));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            sbfVar.a(hba.r(ds6Var.I, j, null, true));
        } else {
            sbfVar.a(bitmap);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd7.run():void");
    }

    public dd7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public dd7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public dd7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public dd7(TLObject tLObject, gg7 gg7Var, long j, vv5 vv5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = gg7Var;
        this.c = j;
        this.e = vv5Var;
    }
}
