package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class d08 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public d08(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(t1d.h);
            this.b = bitmap;
            arrayList.add(vmb.d);
            arrayList.add(vmb.e);
            arrayList.add(vmb.f);
            arrayList.add(vmb.g);
            arrayList.add(vmb.h);
            arrayList.add(vmb.i);
            return;
        }
        no5.i("Bitmap is not valid");
        throw null;
    }

    public final t1d a() {
        double d;
        Bitmap createScaledBitmap;
        c08[] c08VarArr;
        ArrayList arrayList;
        t1d t1dVar;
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
            c08VarArr = null;
        } else {
            c08VarArr = (c08[]) arrayList2.toArray(new c08[arrayList2.size()]);
        }
        hn2 hn2Var = new hn2(iArr, b, c08VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.c;
        t1d t1dVar2 = new t1d((ArrayList) hn2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) t1dVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            vmb vmbVar = (vmb) arrayList3.get(i3);
            float[] fArr = vmbVar.c;
            float[] fArr2 = vmbVar.a;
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
            qt qtVar = (qt) t1dVar2.c;
            ArrayList arrayList4 = (ArrayList) t1dVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            e08 e08Var = null;
            while (i6 < size2) {
                e08 e08Var2 = (e08) arrayList4.get(i6);
                float[] b2 = e08Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = vmbVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(e08Var2.d)) {
                        float[] b3 = e08Var2.b();
                        arrayList = arrayList3;
                        e08 e08Var3 = (e08) t1dVar2.e;
                        if (e08Var3 != null) {
                            i = e08Var3.e;
                        } else {
                            i = 1;
                        }
                        t1dVar = t1dVar2;
                        float[] fArr4 = vmbVar.c;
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
                            f3 = (e08Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (e08Var == null || f15 > f8) {
                            e08Var = e08Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        t1dVar2 = t1dVar;
                    }
                }
                arrayList = arrayList3;
                t1dVar = t1dVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                t1dVar2 = t1dVar;
            }
            ArrayList arrayList5 = arrayList3;
            t1d t1dVar3 = t1dVar2;
            if (e08Var != null) {
                sparseBooleanArray.append(e08Var.d, true);
            }
            qtVar.put(vmbVar, e08Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            t1dVar2 = t1dVar3;
        }
        t1d t1dVar4 = t1dVar2;
        sparseBooleanArray.clear();
        return t1dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        lqd lqdVar = (lqd) this.d;
        if (z) {
            lqdVar.E(102, 28, qrd.p);
            xod.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            lqdVar.E(95, 28, qrd.p);
            xod.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    public d08(lqd lqdVar, int i, uu2 uu2Var, Runnable runnable) {
        this.a = i;
        this.b = uu2Var;
        this.c = runnable;
        this.d = lqdVar;
    }
}
