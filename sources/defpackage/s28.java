package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class s28 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public s28(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(c5d.h);
            this.b = bitmap;
            arrayList.add(qpb.d);
            arrayList.add(qpb.e);
            arrayList.add(qpb.f);
            arrayList.add(qpb.g);
            arrayList.add(qpb.h);
            arrayList.add(qpb.i);
            return;
        }
        nf6.i("Bitmap is not valid");
        throw null;
    }

    public final c5d a() {
        double d;
        Bitmap createScaledBitmap;
        r28[] r28VarArr;
        ArrayList arrayList;
        c5d c5dVar;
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
            r28VarArr = null;
        } else {
            r28VarArr = (r28[]) arrayList2.toArray(new r28[arrayList2.size()]);
        }
        rn2 rn2Var = new rn2(iArr, b, r28VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.c;
        c5d c5dVar2 = new c5d((ArrayList) rn2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) c5dVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            qpb qpbVar = (qpb) arrayList3.get(i3);
            float[] fArr = qpbVar.c;
            float[] fArr2 = qpbVar.a;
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
            bt btVar = (bt) c5dVar2.c;
            ArrayList arrayList4 = (ArrayList) c5dVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            t28 t28Var = null;
            while (i6 < size2) {
                t28 t28Var2 = (t28) arrayList4.get(i6);
                float[] b2 = t28Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = qpbVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(t28Var2.d)) {
                        float[] b3 = t28Var2.b();
                        arrayList = arrayList3;
                        t28 t28Var3 = (t28) c5dVar2.e;
                        if (t28Var3 != null) {
                            i = t28Var3.e;
                        } else {
                            i = 1;
                        }
                        c5dVar = c5dVar2;
                        float[] fArr4 = qpbVar.c;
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
                            f3 = (t28Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (t28Var == null || f15 > f8) {
                            t28Var = t28Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        c5dVar2 = c5dVar;
                    }
                }
                arrayList = arrayList3;
                c5dVar = c5dVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                c5dVar2 = c5dVar;
            }
            ArrayList arrayList5 = arrayList3;
            c5d c5dVar3 = c5dVar2;
            if (t28Var != null) {
                sparseBooleanArray.append(t28Var.d, true);
            }
            btVar.put(qpbVar, t28Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            c5dVar2 = c5dVar3;
        }
        c5d c5dVar4 = c5dVar2;
        sparseBooleanArray.clear();
        return c5dVar4;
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

    public s28(utd utdVar, int i, lv2 lv2Var, Runnable runnable) {
        this.a = i;
        this.b = lv2Var;
        this.c = runnable;
        this.d = utdVar;
    }
}
