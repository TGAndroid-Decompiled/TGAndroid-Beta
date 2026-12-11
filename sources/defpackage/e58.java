package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class e58 {
    public final byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e58(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(k7d.f);
            this.c = bitmap;
            arrayList.add(csb.d);
            arrayList.add(csb.e);
            arrayList.add(csb.f);
            arrayList.add(csb.g);
            arrayList.add(csb.h);
            arrayList.add(csb.i);
            return;
        }
        ih6.i("Bitmap is not valid");
        throw null;
    }

    public final k7d a() {
        double d;
        Bitmap createScaledBitmap;
        d58[] d58VarArr;
        ArrayList arrayList;
        k7d k7dVar;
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
            d58VarArr = null;
        } else {
            d58VarArr = (d58[]) arrayList2.toArray(new d58[arrayList2.size()]);
        }
        ao2 ao2Var = new ao2(iArr, b, d58VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) ao2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        ?? obj = new Object();
        obj.a = arrayList3;
        obj.c = new SparseBooleanArray();
        obj.b = new aua(0);
        int size = arrayList3.size();
        int i3 = Integer.MIN_VALUE;
        f58 f58Var = null;
        for (int i4 = 0; i4 < size; i4++) {
            f58 f58Var2 = (f58) arrayList3.get(i4);
            int i5 = f58Var2.e;
            if (i5 > i3) {
                f58Var = f58Var2;
                i3 = i5;
            }
        }
        obj.d = f58Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) obj.c;
        int size2 = arrayList4.size();
        int i6 = 0;
        k7d k7dVar2 = obj;
        while (i6 < size2) {
            csb csbVar = (csb) arrayList4.get(i6);
            float[] fArr = csbVar.c;
            float[] fArr2 = csbVar.a;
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
            ot otVar = (ot) k7dVar2.b;
            ArrayList arrayList5 = (ArrayList) k7dVar2.a;
            int size3 = arrayList5.size();
            int i9 = i2;
            float f8 = 0.0f;
            f58 f58Var3 = null;
            k7d k7dVar3 = k7dVar2;
            while (i9 < size3) {
                f58 f58Var4 = (f58) arrayList5.get(i9);
                float[] b2 = f58Var4.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = csbVar.b;
                if (f9 >= fArr2[i9] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i9] && f11 <= fArr3[2] && !sparseBooleanArray.get(f58Var4.d)) {
                        float[] b3 = f58Var4.b();
                        arrayList = arrayList4;
                        f58 f58Var5 = (f58) k7dVar3.d;
                        if (f58Var5 != null) {
                            i = f58Var5.e;
                        } else {
                            i = 1;
                        }
                        k7dVar = k7dVar3;
                        float[] fArr4 = csbVar.c;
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
                            f3 = (f58Var4.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (f58Var3 == null || f15 > f8) {
                            f58Var3 = f58Var4;
                            f8 = f15;
                        }
                        i9++;
                        f4 = f10;
                        arrayList4 = arrayList;
                        k7dVar3 = k7dVar;
                    }
                }
                arrayList = arrayList4;
                k7dVar = k7dVar3;
                i9++;
                f4 = f10;
                arrayList4 = arrayList;
                k7dVar3 = k7dVar;
            }
            ArrayList arrayList6 = arrayList4;
            k7d k7dVar4 = k7dVar3;
            if (f58Var3 != null) {
                sparseBooleanArray.append(f58Var3.d, true);
            }
            otVar.put(csbVar, f58Var3);
            i6++;
            i2 = i9;
            arrayList4 = arrayList6;
            k7dVar2 = k7dVar4;
        }
        k7d k7dVar5 = k7dVar2;
        sparseBooleanArray.clear();
        return k7dVar5;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        bwd bwdVar = (bwd) this.e;
        if (z) {
            bwdVar.F(102, 28, gxd.p);
            nud.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            bwdVar.F(95, 28, gxd.p);
            nud.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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

    public e58(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    public e58(bwd bwdVar, int i, tv2 tv2Var, Runnable runnable) {
        this.b = i;
        this.c = tv2Var;
        this.d = runnable;
        this.e = bwdVar;
    }
}
