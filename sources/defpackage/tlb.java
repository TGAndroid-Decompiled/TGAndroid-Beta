package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class tlb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tlb(f3c f3cVar, int i, ArrayList arrayList, jv6 jv6Var, jv6 jv6Var2) {
        this.a = (byte) 2;
        this.c = f3cVar;
        this.b = i;
        this.e = arrayList;
        this.d = jv6Var;
        this.f = jv6Var2;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                cmb cmbVar = (cmb) this.c;
                int i3 = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                bq8 bq8Var = (bq8) this.f;
                if (cmbVar.M != null && !cmbVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / cmbVar.M.getWidth(), 1.0f / cmbVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i3);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i4 = (i3 / 90) % 2;
                    Bitmap bitmap = cmbVar.M;
                    if (i4 != 0) {
                        matrix.postScale(bitmap.getHeight(), cmbVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), cmbVar.M.getHeight());
                    }
                    if (list.isEmpty()) {
                        zlb zlbVar = new zlb(cmbVar);
                        zlbVar.h.set(0.0f, 0.0f, cmbVar.M.getWidth(), cmbVar.M.getHeight());
                        zlbVar.i.set(zlbVar.h);
                        matrix.mapRect(zlbVar.i);
                        zlbVar.c = i3;
                        Bitmap e = cmbVar.e(0, 0, cmbVar.M, false);
                        zlbVar.d = e;
                        if (e == null) {
                            rk4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            return;
                        }
                        zlbVar.f = zlbVar.g();
                        cmb.d(zlbVar, cmbVar.a0, cmbVar.b0);
                        cmbVar.S = zlbVar.j;
                        cmbVar.T = zlbVar.k;
                        arrayList.add(zlbVar);
                        cn.g3(new bab(cmbVar, arrayList, bq8Var, zlbVar, (byte) 8));
                        cmbVar.I = zlbVar;
                        cmbVar.H = true;
                        cmbVar.y = false;
                        return;
                    }
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        bmb bmbVar = (bmb) list.get(i5);
                        zlb zlbVar2 = new zlb(cmbVar);
                        zlbVar2.h.set(bmbVar.b, bmbVar.c, i + bmbVar.d, i2 + bmbVar.e);
                        zlbVar2.i.set(zlbVar2.h);
                        matrix.mapRect(zlbVar2.i);
                        zlbVar2.c = i3;
                        Bitmap e2 = cmbVar.e(bmbVar.b, bmbVar.c, bmbVar.a, false);
                        zlbVar2.d = e2;
                        if (e2 != null) {
                            zlbVar2.f = zlbVar2.g();
                            cmb.d(zlbVar2, cmbVar.a0, cmbVar.b0);
                            cmbVar.S = zlbVar2.j;
                            cmbVar.T = zlbVar2.k;
                            arrayList.add(zlbVar2);
                        }
                    }
                    cmbVar.I = null;
                    cmbVar.H = true;
                    cmbVar.y = false;
                    cn.g3(new xab(cmbVar, arrayList, (byte) 17));
                    return;
                }
                return;
            case 1:
                ((rqb) this.c).k(this.b, (kqb) this.d, (z63) this.e, ((String[]) this.f)[0]);
                return;
            case 2:
                f3c f3cVar = (f3c) this.c;
                int i6 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                jv6 jv6Var = (jv6) this.d;
                jv6 jv6Var2 = (jv6) this.f;
                ArrayList arrayList3 = f3cVar.o;
                jv6 jv6Var3 = f3cVar.i;
                jv6 jv6Var4 = f3cVar.h;
                ArrayList arrayList4 = f3cVar.g;
                if (i6 == f3cVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    jv6Var4.b();
                    for (int i7 = 0; i7 < jv6Var.m(); i7++) {
                        jv6Var4.k(jv6Var.j(i7), (TLRPC.User) jv6Var.n(i7));
                    }
                    jv6Var3.b();
                    for (int i8 = 0; i8 < jv6Var2.m(); i8++) {
                        jv6Var3.k(jv6Var2.j(i8), (TLRPC.Chat) jv6Var2.n(i8));
                    }
                    f3cVar.e = true;
                    f3cVar.f = false;
                    if (f3cVar.d == 0 && !arrayList4.isEmpty()) {
                        f3cVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        d3c d3cVar = (d3c) arrayList5.get(i9);
                        f3cVar.c(d3cVar.a, d3cVar.b);
                    }
                    return;
                }
                return;
            case 3:
                a05 a05Var = (a05) this.d;
                int i10 = this.b;
                String str = (String) this.e;
                zm0 zm0Var = (zm0) this.f;
                if (((c) this.c).R() && !a05Var.L) {
                    fwc.c(i10, str, a05Var, zm0Var);
                    return;
                }
                return;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$36((TLObject) this.d, this.b, (String) this.e, (TLRPC.TL_error) this.f);
                return;
            default:
                int i11 = this.b;
                le0 le0Var = (le0) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                ((int[]) this.c)[0] = i11;
                le0Var.q(user);
                ((yg0) this.f).g(user, le0Var);
                return;
        }
    }

    public tlb(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public tlb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
