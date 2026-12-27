package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class lmb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public lmb(qnd qndVar, int i, ArrayList arrayList, fv6 fv6Var, fv6 fv6Var2) {
        this.a = (byte) 2;
        this.c = qndVar;
        this.b = i;
        this.e = arrayList;
        this.d = fv6Var;
        this.f = fv6Var2;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                umb umbVar = (umb) this.c;
                int i3 = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                wq8 wq8Var = (wq8) this.f;
                if (umbVar.M != null && !umbVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / umbVar.M.getWidth(), 1.0f / umbVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i3);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i4 = (i3 / 90) % 2;
                    Bitmap bitmap = umbVar.M;
                    if (i4 != 0) {
                        matrix.postScale(bitmap.getHeight(), umbVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), umbVar.M.getHeight());
                    }
                    if (list.isEmpty()) {
                        rmb rmbVar = new rmb(umbVar);
                        rmbVar.h.set(0.0f, 0.0f, umbVar.M.getWidth(), umbVar.M.getHeight());
                        rmbVar.i.set(rmbVar.h);
                        matrix.mapRect(rmbVar.i);
                        rmbVar.c = i3;
                        Bitmap e = umbVar.e(0, 0, umbVar.M, false);
                        rmbVar.d = e;
                        if (e == null) {
                            mk4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            return;
                        }
                        rmbVar.f = rmbVar.g();
                        umb.d(rmbVar, umbVar.a0, umbVar.b0);
                        umbVar.S = rmbVar.j;
                        umbVar.T = rmbVar.k;
                        arrayList.add(rmbVar);
                        an.h3(new nbb(umbVar, arrayList, wq8Var, rmbVar, (byte) 7));
                        umbVar.I = rmbVar;
                        umbVar.H = true;
                        umbVar.y = false;
                        return;
                    }
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        tmb tmbVar = (tmb) list.get(i5);
                        rmb rmbVar2 = new rmb(umbVar);
                        rmbVar2.h.set(tmbVar.b, tmbVar.c, i + tmbVar.d, i2 + tmbVar.e);
                        rmbVar2.i.set(rmbVar2.h);
                        matrix.mapRect(rmbVar2.i);
                        rmbVar2.c = i3;
                        Bitmap e2 = umbVar.e(tmbVar.b, tmbVar.c, tmbVar.a, false);
                        rmbVar2.d = e2;
                        if (e2 != null) {
                            rmbVar2.f = rmbVar2.g();
                            umb.d(rmbVar2, umbVar.a0, umbVar.b0);
                            umbVar.S = rmbVar2.j;
                            umbVar.T = rmbVar2.k;
                            arrayList.add(rmbVar2);
                        }
                    }
                    umbVar.I = null;
                    umbVar.H = true;
                    umbVar.y = false;
                    an.h3(new jbb(umbVar, arrayList, (byte) 19));
                    return;
                }
                return;
            case 1:
                ((jrb) this.c).k(this.b, (crb) this.d, (t63) this.e, ((String[]) this.f)[0]);
                return;
            case 2:
                qnd qndVar = (qnd) this.c;
                int i6 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                fv6 fv6Var = (fv6) this.d;
                fv6 fv6Var2 = (fv6) this.f;
                ArrayList arrayList3 = qndVar.o;
                fv6 fv6Var3 = qndVar.i;
                fv6 fv6Var4 = qndVar.h;
                ArrayList arrayList4 = qndVar.g;
                if (i6 == qndVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    fv6Var4.b();
                    for (int i7 = 0; i7 < fv6Var.m(); i7++) {
                        fv6Var4.k(fv6Var.j(i7), (TLRPC.User) fv6Var.n(i7));
                    }
                    fv6Var3.b();
                    for (int i8 = 0; i8 < fv6Var2.m(); i8++) {
                        fv6Var3.k(fv6Var2.j(i8), (TLRPC.Chat) fv6Var2.n(i8));
                    }
                    qndVar.e = true;
                    qndVar.f = false;
                    if (qndVar.d == 0 && !arrayList4.isEmpty()) {
                        qndVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        ond ondVar = (ond) arrayList5.get(i9);
                        qndVar.c(ondVar.a, ondVar.b);
                    }
                    return;
                }
                return;
            case 3:
                wz4 wz4Var = (wz4) this.d;
                int i10 = this.b;
                String str = (String) this.e;
                wm0 wm0Var = (wm0) this.f;
                if (((c) this.c).R() && !wz4Var.L) {
                    tge.c(i10, str, wz4Var, wm0Var);
                    return;
                }
                return;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$36((TLObject) this.d, this.b, (String) this.e, (TLRPC.TL_error) this.f);
                return;
            default:
                int i11 = this.b;
                je0 je0Var = (je0) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                ((int[]) this.c)[0] = i11;
                je0Var.q(user);
                ((vg0) this.f).g(user, je0Var);
                return;
        }
    }

    public lmb(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public lmb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
