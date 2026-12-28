package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class dbb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public dbb(dfe dfeVar, int i, ArrayList arrayList, xo6 xo6Var, xo6 xo6Var2) {
        this.a = (byte) 2;
        this.c = dfeVar;
        this.b = i;
        this.e = arrayList;
        this.d = xo6Var;
        this.f = xo6Var2;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                mbb mbbVar = (mbb) this.c;
                int i3 = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                ni8 ni8Var = (ni8) this.f;
                if (mbbVar.M != null && !mbbVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / mbbVar.M.getWidth(), 1.0f / mbbVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i3);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i4 = (i3 / 90) % 2;
                    Bitmap bitmap = mbbVar.M;
                    if (i4 != 0) {
                        matrix.postScale(bitmap.getHeight(), mbbVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), mbbVar.M.getHeight());
                    }
                    if (list.isEmpty()) {
                        jbb jbbVar = new jbb(mbbVar);
                        jbbVar.h.set(0.0f, 0.0f, mbbVar.M.getWidth(), mbbVar.M.getHeight());
                        jbbVar.i.set(jbbVar.h);
                        matrix.mapRect(jbbVar.i);
                        jbbVar.c = i3;
                        Bitmap e = mbbVar.e(0, 0, mbbVar.M, false);
                        jbbVar.d = e;
                        if (e == null) {
                            tg4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            return;
                        }
                        jbbVar.f = jbbVar.g();
                        mbb.d(jbbVar, mbbVar.a0, mbbVar.b0);
                        mbbVar.S = jbbVar.j;
                        mbbVar.T = jbbVar.k;
                        arrayList.add(jbbVar);
                        nm.h3(new k0b(mbbVar, arrayList, ni8Var, jbbVar, (byte) 7));
                        mbbVar.I = jbbVar;
                        mbbVar.H = true;
                        mbbVar.y = false;
                        return;
                    }
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        lbb lbbVar = (lbb) list.get(i5);
                        jbb jbbVar2 = new jbb(mbbVar);
                        jbbVar2.h.set(lbbVar.b, lbbVar.c, i + lbbVar.d, i2 + lbbVar.e);
                        jbbVar2.i.set(jbbVar2.h);
                        matrix.mapRect(jbbVar2.i);
                        jbbVar2.c = i3;
                        Bitmap e2 = mbbVar.e(lbbVar.b, lbbVar.c, lbbVar.a, false);
                        jbbVar2.d = e2;
                        if (e2 != null) {
                            jbbVar2.f = jbbVar2.g();
                            mbb.d(jbbVar2, mbbVar.a0, mbbVar.b0);
                            mbbVar.S = jbbVar2.j;
                            mbbVar.T = jbbVar2.k;
                            arrayList.add(jbbVar2);
                        }
                    }
                    mbbVar.I = null;
                    mbbVar.H = true;
                    mbbVar.y = false;
                    nm.h3(new r0b(mbbVar, arrayList, (byte) 16));
                    return;
                }
                return;
            case 1:
                ((zfb) this.c).k(this.b, (sfb) this.d, (bl2) this.e, ((String[]) this.f)[0]);
                return;
            case 2:
                dfe dfeVar = (dfe) this.c;
                int i6 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                xo6 xo6Var = (xo6) this.d;
                xo6 xo6Var2 = (xo6) this.f;
                ArrayList arrayList3 = dfeVar.o;
                xo6 xo6Var3 = dfeVar.i;
                xo6 xo6Var4 = dfeVar.h;
                ArrayList arrayList4 = dfeVar.g;
                if (i6 == dfeVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    xo6Var4.b();
                    for (int i7 = 0; i7 < xo6Var.m(); i7++) {
                        xo6Var4.k(xo6Var.j(i7), (qzc) xo6Var.n(i7));
                    }
                    xo6Var3.b();
                    for (int i8 = 0; i8 < xo6Var2.m(); i8++) {
                        xo6Var3.k(xo6Var2.j(i8), (tub) xo6Var2.n(i8));
                    }
                    dfeVar.e = true;
                    dfeVar.f = false;
                    if (dfeVar.d == 0 && !arrayList4.isEmpty()) {
                        dfeVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        cfe cfeVar = (cfe) arrayList5.get(i9);
                        dfeVar.c(cfeVar.a, cfeVar.b);
                    }
                    return;
                }
                return;
            case 3:
                wv4 wv4Var = (wv4) this.d;
                int i10 = this.b;
                String str = (String) this.e;
                am0 am0Var = (am0) this.f;
                if (((c) this.c).R() && !wv4Var.L) {
                    f7f.c(i10, str, wv4Var, am0Var);
                    return;
                }
                return;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$36((TLObject) this.d, this.b, (String) this.e, (TLRPC.TL_error) this.f);
                return;
            default:
                int i11 = this.b;
                sd0 sd0Var = (sd0) this.d;
                qzc qzcVar = (qzc) this.e;
                ((int[]) this.c)[0] = i11;
                sd0Var.p(qzcVar);
                ((cg0) this.f).g(qzcVar, sd0Var);
                return;
        }
    }

    public dbb(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public dbb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
