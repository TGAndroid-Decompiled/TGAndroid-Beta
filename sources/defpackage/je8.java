package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class je8 {
    public final byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public je8(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(t5f.h);
            this.c = bitmap;
            arrayList.add(ind.d);
            arrayList.add(ind.e);
            arrayList.add(ind.f);
            arrayList.add(ind.g);
            arrayList.add(ind.h);
            arrayList.add(ind.i);
            return;
        }
        po6.j("Bitmap is not valid");
        throw null;
    }

    public final t5f a() {
        double d;
        Bitmap createScaledBitmap;
        ie8[] ie8VarArr;
        ArrayList arrayList;
        t5f t5fVar;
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
            ie8VarArr = null;
        } else {
            ie8VarArr = (ie8[]) arrayList2.toArray(new ie8[arrayList2.size()]);
        }
        jq2 jq2Var = new jq2(iArr, b, ie8VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.d;
        t5f t5fVar2 = new t5f((ArrayList) jq2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) t5fVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            ind indVar = (ind) arrayList3.get(i3);
            float[] fArr = indVar.c;
            float[] fArr2 = indVar.a;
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
            pu puVar = (pu) t5fVar2.c;
            ArrayList arrayList4 = (ArrayList) t5fVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            ke8 ke8Var = null;
            while (i6 < size2) {
                ke8 ke8Var2 = (ke8) arrayList4.get(i6);
                float[] b2 = ke8Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = indVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(ke8Var2.d)) {
                        float[] b3 = ke8Var2.b();
                        arrayList = arrayList3;
                        ke8 ke8Var3 = (ke8) t5fVar2.e;
                        if (ke8Var3 != null) {
                            i = ke8Var3.e;
                        } else {
                            i = 1;
                        }
                        t5fVar = t5fVar2;
                        float[] fArr4 = indVar.c;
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
                            f3 = (ke8Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (ke8Var == null || f15 > f8) {
                            ke8Var = ke8Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        t5fVar2 = t5fVar;
                    }
                }
                arrayList = arrayList3;
                t5fVar = t5fVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                t5fVar2 = t5fVar;
            }
            ArrayList arrayList5 = arrayList3;
            t5f t5fVar3 = t5fVar2;
            if (ke8Var != null) {
                sparseBooleanArray.append(ke8Var.d, true);
            }
            puVar.put(indVar, ke8Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            t5fVar2 = t5fVar3;
        }
        t5f t5fVar4 = t5fVar2;
        sparseBooleanArray.clear();
        return t5fVar4;
    }

    public final boolean b(int i) {
        for (int i2 : (int[]) this.c) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final void c(Throwable th) {
        boolean z = th instanceof TimeoutException;
        juf jufVar = (juf) this.e;
        if (z) {
            jufVar.E(102, 28, pvf.p);
            vsf.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            jufVar.E(95, 28, pvf.p);
            vsf.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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

    public je8(int i, int[] iArr, String[] strArr, String str) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    public je8(juf jufVar, int i, gy2 gy2Var, Runnable runnable) {
        this.b = i;
        this.c = gy2Var;
        this.d = runnable;
        this.e = jufVar;
    }
}
