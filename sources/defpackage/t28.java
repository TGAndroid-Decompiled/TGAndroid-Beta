package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class t28 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public t28(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(d5d.h);
            this.b = bitmap;
            arrayList.add(rpb.d);
            arrayList.add(rpb.e);
            arrayList.add(rpb.f);
            arrayList.add(rpb.g);
            arrayList.add(rpb.h);
            arrayList.add(rpb.i);
            return;
        }
        pf6.i("Bitmap is not valid");
        throw null;
    }

    public final d5d a() {
        double d;
        Bitmap createScaledBitmap;
        s28[] s28VarArr;
        ArrayList arrayList;
        d5d d5dVar;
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
            s28VarArr = null;
        } else {
            s28VarArr = (s28[]) arrayList2.toArray(new s28[arrayList2.size()]);
        }
        sn2 sn2Var = new sn2(iArr, b, s28VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.c;
        d5d d5dVar2 = new d5d((ArrayList) sn2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) d5dVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            rpb rpbVar = (rpb) arrayList3.get(i3);
            float[] fArr = rpbVar.c;
            float[] fArr2 = rpbVar.a;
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
            ct ctVar = (ct) d5dVar2.c;
            ArrayList arrayList4 = (ArrayList) d5dVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            u28 u28Var = null;
            while (i6 < size2) {
                u28 u28Var2 = (u28) arrayList4.get(i6);
                float[] b2 = u28Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = rpbVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(u28Var2.d)) {
                        float[] b3 = u28Var2.b();
                        arrayList = arrayList3;
                        u28 u28Var3 = (u28) d5dVar2.e;
                        if (u28Var3 != null) {
                            i = u28Var3.e;
                        } else {
                            i = 1;
                        }
                        d5dVar = d5dVar2;
                        float[] fArr4 = rpbVar.c;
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
                            f3 = (u28Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (u28Var == null || f15 > f8) {
                            u28Var = u28Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        d5dVar2 = d5dVar;
                    }
                }
                arrayList = arrayList3;
                d5dVar = d5dVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                d5dVar2 = d5dVar;
            }
            ArrayList arrayList5 = arrayList3;
            d5d d5dVar3 = d5dVar2;
            if (u28Var != null) {
                sparseBooleanArray.append(u28Var.d, true);
            }
            ctVar.put(rpbVar, u28Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            d5dVar2 = d5dVar3;
        }
        d5d d5dVar4 = d5dVar2;
        sparseBooleanArray.clear();
        return d5dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        utd utdVar = (utd) this.d;
        if (z) {
            utdVar.F(102, 28, zud.p);
            gsd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            utdVar.F(95, 28, zud.p);
            gsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    public t28(utd utdVar, int i, mv2 mv2Var, Runnable runnable) {
        this.a = i;
        this.b = mv2Var;
        this.c = runnable;
        this.d = utdVar;
    }
}
