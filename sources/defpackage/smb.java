package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class smb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public smb(l4c l4cVar, int i, ArrayList arrayList, mv6 mv6Var, mv6 mv6Var2) {
        this.a = (byte) 2;
        this.c = l4cVar;
        this.b = i;
        this.e = arrayList;
        this.d = mv6Var;
        this.f = mv6Var2;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                bnb bnbVar = (bnb) this.c;
                int i3 = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                br8 br8Var = (br8) this.f;
                if (bnbVar.M != null && !bnbVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / bnbVar.M.getWidth(), 1.0f / bnbVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i3);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i4 = (i3 / 90) % 2;
                    Bitmap bitmap = bnbVar.M;
                    if (i4 != 0) {
                        matrix.postScale(bitmap.getHeight(), bnbVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), bnbVar.M.getHeight());
                    }
                    if (list.isEmpty()) {
                        ymb ymbVar = new ymb(bnbVar);
                        ymbVar.h.set(0.0f, 0.0f, bnbVar.M.getWidth(), bnbVar.M.getHeight());
                        ymbVar.i.set(ymbVar.h);
                        matrix.mapRect(ymbVar.i);
                        ymbVar.c = i3;
                        Bitmap e = bnbVar.e(0, 0, bnbVar.M, false);
                        ymbVar.d = e;
                        if (e == null) {
                            tk4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            return;
                        }
                        ymbVar.f = ymbVar.g();
                        bnb.d(ymbVar, bnbVar.a0, bnbVar.b0);
                        bnbVar.S = ymbVar.j;
                        bnbVar.T = ymbVar.k;
                        arrayList.add(ymbVar);
                        cn.g3(new bbb(bnbVar, arrayList, br8Var, ymbVar, (byte) 8));
                        bnbVar.I = ymbVar;
                        bnbVar.H = true;
                        bnbVar.y = false;
                        return;
                    }
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        anb anbVar = (anb) list.get(i5);
                        ymb ymbVar2 = new ymb(bnbVar);
                        ymbVar2.h.set(anbVar.b, anbVar.c, i + anbVar.d, i2 + anbVar.e);
                        ymbVar2.i.set(ymbVar2.h);
                        matrix.mapRect(ymbVar2.i);
                        ymbVar2.c = i3;
                        Bitmap e2 = bnbVar.e(anbVar.b, anbVar.c, anbVar.a, false);
                        ymbVar2.d = e2;
                        if (e2 != null) {
                            ymbVar2.f = ymbVar2.g();
                            bnb.d(ymbVar2, bnbVar.a0, bnbVar.b0);
                            bnbVar.S = ymbVar2.j;
                            bnbVar.T = ymbVar2.k;
                            arrayList.add(ymbVar2);
                        }
                    }
                    bnbVar.I = null;
                    bnbVar.H = true;
                    bnbVar.y = false;
                    cn.g3(new abb(bnbVar, arrayList, (byte) 21));
                    return;
                }
                return;
            case 1:
                ((qrb) this.c).k(this.b, (jrb) this.d, (b73) this.e, ((String[]) this.f)[0]);
                return;
            case 2:
                l4c l4cVar = (l4c) this.c;
                int i6 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                mv6 mv6Var = (mv6) this.d;
                mv6 mv6Var2 = (mv6) this.f;
                ArrayList arrayList3 = l4cVar.o;
                mv6 mv6Var3 = l4cVar.i;
                mv6 mv6Var4 = l4cVar.h;
                ArrayList arrayList4 = l4cVar.g;
                if (i6 == l4cVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    mv6Var4.b();
                    for (int i7 = 0; i7 < mv6Var.m(); i7++) {
                        mv6Var4.k(mv6Var.j(i7), (TLRPC.User) mv6Var.n(i7));
                    }
                    mv6Var3.b();
                    for (int i8 = 0; i8 < mv6Var2.m(); i8++) {
                        mv6Var3.k(mv6Var2.j(i8), (TLRPC.Chat) mv6Var2.n(i8));
                    }
                    l4cVar.e = true;
                    l4cVar.f = false;
                    if (l4cVar.d == 0 && !arrayList4.isEmpty()) {
                        l4cVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        j4c j4cVar = (j4c) arrayList5.get(i9);
                        l4cVar.c(j4cVar.a, j4cVar.b);
                    }
                    return;
                }
                return;
            case 3:
                c05 c05Var = (c05) this.d;
                int i10 = this.b;
                String str = (String) this.e;
                an0 an0Var = (an0) this.f;
                if (((c) this.c).R() && !c05Var.L) {
                    nxc.c(i10, str, c05Var, an0Var);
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

    public smb(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public smb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
