package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class c28 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public c28(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(d4d.h);
            this.b = bitmap;
            arrayList.add(xob.d);
            arrayList.add(xob.e);
            arrayList.add(xob.f);
            arrayList.add(xob.g);
            arrayList.add(xob.h);
            arrayList.add(xob.i);
            return;
        }
        ue6.j("Bitmap is not valid");
        throw null;
    }

    public final d4d a() {
        double d;
        Bitmap createScaledBitmap;
        b28[] b28VarArr;
        ArrayList arrayList;
        d4d d4dVar;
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
            b28VarArr = null;
        } else {
            b28VarArr = (b28[]) arrayList2.toArray(new b28[arrayList2.size()]);
        }
        dn2 dn2Var = new dn2(iArr, b, b28VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.c;
        d4d d4dVar2 = new d4d((ArrayList) dn2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) d4dVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            xob xobVar = (xob) arrayList3.get(i3);
            float[] fArr = xobVar.c;
            float[] fArr2 = xobVar.a;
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
            os osVar = (os) d4dVar2.c;
            ArrayList arrayList4 = (ArrayList) d4dVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            d28 d28Var = null;
            while (i6 < size2) {
                d28 d28Var2 = (d28) arrayList4.get(i6);
                float[] b2 = d28Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = xobVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(d28Var2.d)) {
                        float[] b3 = d28Var2.b();
                        arrayList = arrayList3;
                        d28 d28Var3 = (d28) d4dVar2.e;
                        if (d28Var3 != null) {
                            i = d28Var3.e;
                        } else {
                            i = 1;
                        }
                        d4dVar = d4dVar2;
                        float[] fArr4 = xobVar.c;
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
                            f3 = (d28Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (d28Var == null || f15 > f8) {
                            d28Var = d28Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        d4dVar2 = d4dVar;
                    }
                }
                arrayList = arrayList3;
                d4dVar = d4dVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                d4dVar2 = d4dVar;
            }
            ArrayList arrayList5 = arrayList3;
            d4d d4dVar3 = d4dVar2;
            if (d28Var != null) {
                sparseBooleanArray.append(d28Var.d, true);
            }
            osVar.put(xobVar, d28Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            d4dVar2 = d4dVar3;
        }
        d4d d4dVar4 = d4dVar2;
        sparseBooleanArray.clear();
        return d4dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        vsd vsdVar = (vsd) this.d;
        if (z) {
            vsdVar.F(102, 28, aud.p);
            grd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            vsdVar.F(95, 28, aud.p);
            grd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    public c28(vsd vsdVar, int i, su2 su2Var, Runnable runnable) {
        this.a = i;
        this.b = su2Var;
        this.c = runnable;
        this.d = vsdVar;
    }
}
