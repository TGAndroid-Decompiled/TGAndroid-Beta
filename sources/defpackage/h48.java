package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class h48 {
    public final byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h48(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(z6d.h);
            this.c = bitmap;
            arrayList.add(lrb.d);
            arrayList.add(lrb.e);
            arrayList.add(lrb.f);
            arrayList.add(lrb.g);
            arrayList.add(lrb.h);
            arrayList.add(lrb.i);
            return;
        }
        eg6.i("Bitmap is not valid");
        throw null;
    }

    public final z6d a() {
        double d;
        Bitmap createScaledBitmap;
        g48[] g48VarArr;
        ArrayList arrayList;
        z6d z6dVar;
        int i;
        float f;
        float f2;
        float f3;
        ArrayList arrayList2 = (ArrayList) this.e;
        Bitmap bitmap = (Bitmap) this.c;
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
        byte b = this.b;
        if (arrayList2.isEmpty()) {
            g48VarArr = null;
        } else {
            g48VarArr = (g48[]) arrayList2.toArray(new g48[arrayList2.size()]);
        }
        vn2 vn2Var = new vn2(iArr, b, g48VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.d;
        z6d z6dVar2 = new z6d((ArrayList) vn2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) z6dVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            lrb lrbVar = (lrb) arrayList3.get(i3);
            float[] fArr = lrbVar.c;
            float[] fArr2 = lrbVar.a;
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
            ht htVar = (ht) z6dVar2.c;
            ArrayList arrayList4 = (ArrayList) z6dVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            i48 i48Var = null;
            while (i6 < size2) {
                i48 i48Var2 = (i48) arrayList4.get(i6);
                float[] b2 = i48Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = lrbVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(i48Var2.d)) {
                        float[] b3 = i48Var2.b();
                        arrayList = arrayList3;
                        i48 i48Var3 = (i48) z6dVar2.e;
                        if (i48Var3 != null) {
                            i = i48Var3.e;
                        } else {
                            i = 1;
                        }
                        z6dVar = z6dVar2;
                        float[] fArr4 = lrbVar.c;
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
                            f3 = (i48Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (i48Var == null || f15 > f8) {
                            i48Var = i48Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        z6dVar2 = z6dVar;
                    }
                }
                arrayList = arrayList3;
                z6dVar = z6dVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                z6dVar2 = z6dVar;
            }
            ArrayList arrayList5 = arrayList3;
            z6d z6dVar3 = z6dVar2;
            if (i48Var != null) {
                sparseBooleanArray.append(i48Var.d, true);
            }
            htVar.put(lrbVar, i48Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            z6dVar2 = z6dVar3;
        }
        z6d z6dVar4 = z6dVar2;
        sparseBooleanArray.clear();
        return z6dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        pvd pvdVar = (pvd) this.e;
        if (z) {
            pvdVar.F(102, 28, uwd.p);
            bud.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            pvdVar.F(95, 28, uwd.p);
            bud.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.d).run();
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                int[] iArr = (int[]) this.c;
                StringBuilder sb = new StringBuilder("sim{status=");
                sb.append((int) this.b);
                sb.append(", subs=[");
                for (int i = 0; i < iArr.length; i++) {
                    if (i > 0) {
                        sb.append(',');
                    }
                    sb.append(iArr[i]);
                    sb.append(':');
                    sb.append(((String[]) this.d)[i]);
                }
                sb.append("], carrier=");
                sb.append((String) this.e);
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public h48(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    public h48(pvd pvdVar, int i, pv2 pv2Var, Runnable runnable) {
        this.b = i;
        this.c = pv2Var;
        this.d = runnable;
        this.e = pvdVar;
    }
}
