package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class c88 {
    public final byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public c88(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(xcd.f);
            this.c = bitmap;
            arrayList.add(iwb.d);
            arrayList.add(iwb.e);
            arrayList.add(iwb.f);
            arrayList.add(iwb.g);
            arrayList.add(iwb.h);
            arrayList.add(iwb.i);
            return;
        }
        vi6.i("Bitmap is not valid");
        throw null;
    }

    public final xcd a() {
        double d;
        Bitmap createScaledBitmap;
        b88[] b88VarArr;
        ArrayList arrayList;
        xcd xcdVar;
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
            b88VarArr = null;
        } else {
            b88VarArr = (b88[]) arrayList2.toArray(new b88[arrayList2.size()]);
        }
        ko2 ko2Var = new ko2(iArr, b, b88VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) ko2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        ?? obj = new Object();
        obj.a = arrayList3;
        obj.c = new SparseBooleanArray();
        obj.b = new nxa(0);
        int size = arrayList3.size();
        int i3 = Integer.MIN_VALUE;
        d88 d88Var = null;
        for (int i4 = 0; i4 < size; i4++) {
            d88 d88Var2 = (d88) arrayList3.get(i4);
            int i5 = d88Var2.e;
            if (i5 > i3) {
                d88Var = d88Var2;
                i3 = i5;
            }
        }
        obj.d = d88Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) obj.c;
        int size2 = arrayList4.size();
        int i6 = 0;
        xcd xcdVar2 = obj;
        while (i6 < size2) {
            iwb iwbVar = (iwb) arrayList4.get(i6);
            float[] fArr = iwbVar.c;
            float[] fArr2 = iwbVar.a;
            int length = fArr.length;
            float f4 = 0.0f;
            float f5 = 0.0f;
            for (int i7 = i2; i7 < length; i7++) {
                float f6 = fArr[i7];
                if (f6 > 0.0f) {
                    f5 += f6;
                }
            }
            if (f5 != 0.0f) {
                int length2 = fArr.length;
                for (int i8 = i2; i8 < length2; i8++) {
                    float f7 = fArr[i8];
                    if (f7 > 0.0f) {
                        fArr[i8] = f7 / f5;
                    }
                }
            }
            pt ptVar = (pt) xcdVar2.b;
            ArrayList arrayList5 = (ArrayList) xcdVar2.a;
            int size3 = arrayList5.size();
            int i9 = i2;
            float f8 = 0.0f;
            d88 d88Var3 = null;
            xcd xcdVar3 = xcdVar2;
            while (i9 < size3) {
                d88 d88Var4 = (d88) arrayList5.get(i9);
                float[] b2 = d88Var4.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = iwbVar.b;
                if (f9 >= fArr2[i9] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i9] && f11 <= fArr3[2] && !sparseBooleanArray.get(d88Var4.d)) {
                        float[] b3 = d88Var4.b();
                        arrayList = arrayList4;
                        d88 d88Var5 = (d88) xcdVar3.d;
                        if (d88Var5 != null) {
                            i = d88Var5.e;
                        } else {
                            i = 1;
                        }
                        xcdVar = xcdVar3;
                        float[] fArr4 = iwbVar.c;
                        float f12 = fArr4[i9];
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
                            f3 = (d88Var4.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (d88Var3 == null || f15 > f8) {
                            d88Var3 = d88Var4;
                            f8 = f15;
                        }
                        i9++;
                        f4 = f10;
                        arrayList4 = arrayList;
                        xcdVar3 = xcdVar;
                    }
                }
                arrayList = arrayList4;
                xcdVar = xcdVar3;
                i9++;
                f4 = f10;
                arrayList4 = arrayList;
                xcdVar3 = xcdVar;
            }
            ArrayList arrayList6 = arrayList4;
            xcd xcdVar4 = xcdVar3;
            if (d88Var3 != null) {
                sparseBooleanArray.append(d88Var3.d, true);
            }
            ptVar.put(iwbVar, d88Var3);
            i6++;
            i2 = i9;
            arrayList4 = arrayList6;
            xcdVar2 = xcdVar4;
        }
        xcd xcdVar5 = xcdVar2;
        sparseBooleanArray.clear();
        return xcdVar5;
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
        r1e r1eVar = (r1e) this.e;
        if (z) {
            r1eVar.E(102, 28, w2e.p);
            d0e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            r1eVar.E(95, 28, w2e.p);
            d0e.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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

    public c88(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    public c88(r1e r1eVar, int i, dw2 dw2Var, Runnable runnable) {
        this.b = i;
        this.c = dw2Var;
        this.d = runnable;
        this.e = r1eVar;
    }
}
