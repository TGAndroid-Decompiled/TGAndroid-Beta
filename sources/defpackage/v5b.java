package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.c;
public final class v5b implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public v5b(bre breVar, int i, ArrayList arrayList, bm6 bm6Var, bm6 bm6Var2) {
        this.a = (byte) 2;
        this.c = breVar;
        this.b = i;
        this.e = arrayList;
        this.d = bm6Var;
        this.f = bm6Var2;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                e6b e6bVar = (e6b) this.c;
                int i3 = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                kf8 kf8Var = (kf8) this.f;
                if (e6bVar.M != null && !e6bVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / e6bVar.M.getWidth(), 1.0f / e6bVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i3);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i4 = (i3 / 90) % 2;
                    Bitmap bitmap = e6bVar.M;
                    if (i4 != 0) {
                        matrix.postScale(bitmap.getHeight(), e6bVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), e6bVar.M.getHeight());
                    }
                    if (list.isEmpty()) {
                        b6b b6bVar = new b6b(e6bVar);
                        b6bVar.h.set(0.0f, 0.0f, e6bVar.M.getWidth(), e6bVar.M.getHeight());
                        b6bVar.i.set(b6bVar.h);
                        matrix.mapRect(b6bVar.i);
                        b6bVar.c = i3;
                        Bitmap e = e6bVar.e(0, 0, e6bVar.M, false);
                        b6bVar.d = e;
                        if (e == null) {
                            qe4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            return;
                        }
                        b6bVar.f = b6bVar.g();
                        e6b.d(b6bVar, e6bVar.a0, e6bVar.b0);
                        e6bVar.S = b6bVar.j;
                        e6bVar.T = b6bVar.k;
                        arrayList.add(b6bVar);
                        pm.h3(new cva(e6bVar, arrayList, kf8Var, b6bVar, (byte) 8));
                        e6bVar.I = b6bVar;
                        e6bVar.H = true;
                        e6bVar.y = false;
                        return;
                    }
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        d6b d6bVar = (d6b) list.get(i5);
                        b6b b6bVar2 = new b6b(e6bVar);
                        b6bVar2.h.set(d6bVar.b, d6bVar.c, i + d6bVar.d, i2 + d6bVar.e);
                        b6bVar2.i.set(b6bVar2.h);
                        matrix.mapRect(b6bVar2.i);
                        b6bVar2.c = i3;
                        Bitmap e2 = e6bVar.e(d6bVar.b, d6bVar.c, d6bVar.a, false);
                        b6bVar2.d = e2;
                        if (e2 != null) {
                            b6bVar2.f = b6bVar2.g();
                            e6b.d(b6bVar2, e6bVar.a0, e6bVar.b0);
                            e6bVar.S = b6bVar2.j;
                            e6bVar.T = b6bVar2.k;
                            arrayList.add(b6bVar2);
                        }
                    }
                    e6bVar.I = null;
                    e6bVar.H = true;
                    e6bVar.y = false;
                    pm.h3(new jua(e6bVar, arrayList, (byte) 21));
                    return;
                }
                return;
            case 1:
                ((qab) this.c).m(this.b, (iab) this.d, (oh2) this.e, ((String[]) this.f)[0]);
                return;
            case 2:
                bre breVar = (bre) this.c;
                int i6 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                bm6 bm6Var = (bm6) this.d;
                bm6 bm6Var2 = (bm6) this.f;
                ArrayList arrayList3 = breVar.o;
                bm6 bm6Var3 = breVar.i;
                bm6 bm6Var4 = breVar.h;
                ArrayList arrayList4 = breVar.g;
                if (i6 == breVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    bm6Var4.b();
                    for (int i7 = 0; i7 < bm6Var.m(); i7++) {
                        bm6Var4.k(bm6Var.j(i7), (s8d) bm6Var.n(i7));
                    }
                    bm6Var3.b();
                    for (int i8 = 0; i8 < bm6Var2.m(); i8++) {
                        bm6Var3.k(bm6Var2.j(i8), (iqb) bm6Var2.n(i8));
                    }
                    breVar.e = true;
                    breVar.f = false;
                    if (breVar.d == 0 && !arrayList4.isEmpty()) {
                        breVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        are areVar = (are) arrayList5.get(i9);
                        breVar.c(areVar.a, areVar.b);
                    }
                    return;
                }
                return;
            case 3:
                jt4 jt4Var = (jt4) this.d;
                int i10 = this.b;
                String str = (String) this.e;
                ul0 ul0Var = (ul0) this.f;
                if (((c) this.c).R() && !jt4Var.L) {
                    bjf.c(i10, str, jt4Var, ul0Var);
                    return;
                }
                return;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$36((TLObject) this.d, this.b, (String) this.e, (jxb) this.f);
                return;
            default:
                int i11 = this.b;
                nd0 nd0Var = (nd0) this.d;
                s8d s8dVar = (s8d) this.e;
                ((int[]) this.c)[0] = i11;
                nd0Var.p(s8dVar);
                ((wf0) this.f).g(s8dVar, nd0Var);
                return;
        }
    }

    public v5b(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public v5b(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
