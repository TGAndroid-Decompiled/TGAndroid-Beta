package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class l68 {
    public final byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public l68(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(s9d.f);
            this.c = bitmap;
            arrayList.add(bub.d);
            arrayList.add(bub.e);
            arrayList.add(bub.f);
            arrayList.add(bub.g);
            arrayList.add(bub.h);
            arrayList.add(bub.i);
            return;
        }
        ji6.j("Bitmap is not valid");
        throw null;
    }

    public final s9d a() {
        double d;
        Bitmap createScaledBitmap;
        k68[] k68VarArr;
        ArrayList arrayList;
        s9d s9dVar;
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
            k68VarArr = null;
        } else {
            k68VarArr = (k68[]) arrayList2.toArray(new k68[arrayList2.size()]);
        }
        mo2 mo2Var = new mo2(iArr, b, k68VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) mo2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        ?? obj = new Object();
        obj.a = arrayList3;
        obj.c = new SparseBooleanArray();
        obj.b = new ova(0);
        int size = arrayList3.size();
        int i3 = Integer.MIN_VALUE;
        m68 m68Var = null;
        for (int i4 = 0; i4 < size; i4++) {
            m68 m68Var2 = (m68) arrayList3.get(i4);
            int i5 = m68Var2.e;
            if (i5 > i3) {
                m68Var = m68Var2;
                i3 = i5;
            }
        }
        obj.d = m68Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) obj.c;
        int size2 = arrayList4.size();
        int i6 = 0;
        s9d s9dVar2 = obj;
        while (i6 < size2) {
            bub bubVar = (bub) arrayList4.get(i6);
            float[] fArr = bubVar.c;
            float[] fArr2 = bubVar.a;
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
            pt ptVar = (pt) s9dVar2.b;
            ArrayList arrayList5 = (ArrayList) s9dVar2.a;
            int size3 = arrayList5.size();
            int i9 = i2;
            float f8 = 0.0f;
            m68 m68Var3 = null;
            s9d s9dVar3 = s9dVar2;
            while (i9 < size3) {
                m68 m68Var4 = (m68) arrayList5.get(i9);
                float[] b2 = m68Var4.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = bubVar.b;
                if (f9 >= fArr2[i9] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i9] && f11 <= fArr3[2] && !sparseBooleanArray.get(m68Var4.d)) {
                        float[] b3 = m68Var4.b();
                        arrayList = arrayList4;
                        m68 m68Var5 = (m68) s9dVar3.d;
                        if (m68Var5 != null) {
                            i = m68Var5.e;
                        } else {
                            i = 1;
                        }
                        s9dVar = s9dVar3;
                        float[] fArr4 = bubVar.c;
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
                            f3 = (m68Var4.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (m68Var3 == null || f15 > f8) {
                            m68Var3 = m68Var4;
                            f8 = f15;
                        }
                        i9++;
                        f4 = f10;
                        arrayList4 = arrayList;
                        s9dVar3 = s9dVar;
                    }
                }
                arrayList = arrayList4;
                s9dVar = s9dVar3;
                i9++;
                f4 = f10;
                arrayList4 = arrayList;
                s9dVar3 = s9dVar;
            }
            ArrayList arrayList6 = arrayList4;
            s9d s9dVar4 = s9dVar3;
            if (m68Var3 != null) {
                sparseBooleanArray.append(m68Var3.d, true);
            }
            ptVar.put(bubVar, m68Var3);
            i6++;
            i2 = i9;
            arrayList4 = arrayList6;
            s9dVar2 = s9dVar4;
        }
        s9d s9dVar5 = s9dVar2;
        sparseBooleanArray.clear();
        return s9dVar5;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        hyd hydVar = (hyd) this.e;
        if (z) {
            hydVar.F(102, 28, mzd.p);
            swd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            hydVar.F(95, 28, mzd.p);
            swd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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

    public l68(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    public l68(hyd hydVar, int i, fw2 fw2Var, Runnable runnable) {
        this.b = i;
        this.c = fw2Var;
        this.d = runnable;
        this.e = hydVar;
    }
}
