package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class rz7 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rz7(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(i1d.h);
            this.b = bitmap;
            arrayList.add(jmb.d);
            arrayList.add(jmb.e);
            arrayList.add(jmb.f);
            arrayList.add(jmb.g);
            arrayList.add(jmb.h);
            arrayList.add(jmb.i);
            return;
        }
        kr5.i("Bitmap is not valid");
        throw null;
    }

    public final i1d a() {
        double d;
        Bitmap createScaledBitmap;
        qz7[] qz7VarArr;
        ArrayList arrayList;
        i1d i1dVar;
        int i;
        float f;
        float f2;
        float f3;
        ArrayList arrayList2 = (ArrayList) this.d;
        Bitmap bitmap = (Bitmap) this.b;
        int height = bitmap.getHeight() * bitmap.getWidth();
        if (height > 12544) {
            d = Math.sqrt(12544.0d / height);
        } else {
            d = -1.0d;
        }
        int i2 = 0;
        if (d <= 0.0d) {
            createScaledBitmap = bitmap;
        } else {
            createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * d), (int) Math.ceil(bitmap.getHeight() * d), false);
        }
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        byte b = this.a;
        if (arrayList2.isEmpty()) {
            qz7VarArr = null;
        } else {
            qz7VarArr = (qz7[]) arrayList2.toArray(new qz7[arrayList2.size()]);
        }
        jm2 jm2Var = new jm2(iArr, b, qz7VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.c;
        i1d i1dVar2 = new i1d((ArrayList) jm2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) i1dVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            jmb jmbVar = (jmb) arrayList3.get(i3);
            float[] fArr = jmbVar.c;
            float[] fArr2 = jmbVar.a;
            int length = fArr.length;
            float f4 = 0.0f;
            float f5 = 0.0f;
            for (int i4 = i2; i4 < length; i4++) {
                float f6 = fArr[i4];
                if (f6 > 0.0f) {
                    f5 += f6;
                }
            }
            if (f5 != 0.0f) {
                int length2 = fArr.length;
                for (int i5 = i2; i5 < length2; i5++) {
                    float f7 = fArr[i5];
                    if (f7 > 0.0f) {
                        fArr[i5] = f7 / f5;
                    }
                }
            }
            ps psVar = (ps) i1dVar2.c;
            ArrayList arrayList4 = (ArrayList) i1dVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            sz7 sz7Var = null;
            while (i6 < size2) {
                sz7 sz7Var2 = (sz7) arrayList4.get(i6);
                float[] b2 = sz7Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = jmbVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(sz7Var2.d)) {
                        float[] b3 = sz7Var2.b();
                        arrayList = arrayList3;
                        sz7 sz7Var3 = (sz7) i1dVar2.e;
                        if (sz7Var3 != null) {
                            i = sz7Var3.e;
                        } else {
                            i = 1;
                        }
                        i1dVar = i1dVar2;
                        float[] fArr4 = jmbVar.c;
                        float f12 = fArr4[i6];
                        if (f12 > f10) {
                            f = (1.0f - Math.abs(b3[1] - fArr2[1])) * f12;
                        } else {
                            f = f10;
                        }
                        float f13 = fArr4[1];
                        if (f13 > f10) {
                            f2 = (1.0f - Math.abs(b3[2] - fArr3[1])) * f13;
                        } else {
                            f2 = f10;
                        }
                        float f14 = fArr4[2];
                        if (f14 > f10) {
                            f3 = (sz7Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (sz7Var == null || f15 > f8) {
                            sz7Var = sz7Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        i1dVar2 = i1dVar;
                    }
                }
                arrayList = arrayList3;
                i1dVar = i1dVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                i1dVar2 = i1dVar;
            }
            ArrayList arrayList5 = arrayList3;
            i1d i1dVar3 = i1dVar2;
            if (sz7Var != null) {
                sparseBooleanArray.append(sz7Var.d, true);
            }
            psVar.put(jmbVar, sz7Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            i1dVar2 = i1dVar3;
        }
        i1d i1dVar4 = i1dVar2;
        sparseBooleanArray.clear();
        return i1dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        zpd zpdVar = (zpd) this.d;
        if (z) {
            zpdVar.E(102, 28, erd.p);
            lod.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            zpdVar.E(95, 28, erd.p);
            lod.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    public rz7(zpd zpdVar, int i, yt2 yt2Var, Runnable runnable) {
        this.a = i;
        this.b = yt2Var;
        this.c = runnable;
        this.d = zpdVar;
    }
}
