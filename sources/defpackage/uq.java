package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
public class uq {
    public int a;
    public int b;
    public Object c;
    public Object d;

    public uq(int[] iArr) {
        SecureRandom secureRandom = nk7.a;
        int i = Integer.MAX_VALUE;
        for (int i2 : iArr) {
            if (i2 < i) {
                i = i2;
            }
        }
        this.a = Math.max(i, 1);
        int i3 = Integer.MIN_VALUE;
        for (int i4 : iArr) {
            if (i3 < i4) {
                i3 = i4;
            }
        }
        this.b = i3;
        int i5 = i3 + 1;
        int[] iArr2 = new int[i5];
        for (int i6 : iArr) {
            iArr2[i6] = iArr2[i6] + 1;
        }
        int i7 = this.b + 1;
        int[] iArr3 = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr3[i8] = -1;
        }
        iArr2[0] = 0;
        int[] iArr4 = new int[i7];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 1; i11 < i5; i11++) {
            i10 = (i10 + iArr2[i11 - 1]) << 1;
            iArr4[i11] = i10;
            i9 = (iArr2[i11] + i10) - 1;
            iArr3[i11] = i9;
        }
        Object[] objArr = {iArr4, Integer.valueOf(i9)};
        this.c = iArr3;
        int[] iArr5 = (int[]) objArr[0];
        int[] iArr6 = new int[((Integer) objArr[1]).intValue() + 1];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            int i13 = iArr[i12];
            if (i13 != 0) {
                int i14 = iArr5[i13];
                iArr5[i13] = i14 + 1;
                iArr6[i14] = i12;
            }
        }
        this.d = iArr6;
    }

    public final void a(float f) {
        int i = this.a;
        float[] fArr = (float[]) this.c;
        if (i == fArr.length) {
            fArr = Arrays.copyOf(fArr, i << 1);
            this.c = fArr;
        }
        int i2 = this.a;
        this.a = i2 + 1;
        fArr[i2] = f;
    }

    public final synchronized void b(long j, Object obj) {
        int i = this.b;
        if (i > 0) {
            if (j <= ((long[]) this.c)[((this.a + i) - 1) % ((Object[]) this.d).length]) {
                f();
            }
        }
        g();
        int i2 = this.a;
        int i3 = this.b;
        Object[] objArr = (Object[]) this.d;
        int length = (i2 + i3) % objArr.length;
        ((long[]) this.c)[length] = j;
        objArr[length] = obj;
        this.b = i3 + 1;
    }

    public final void c(View view) {
        if (view == null) {
            a(-1.0f);
            return;
        }
        a(view.getVisibility());
        a(view.getLeft());
        a(view.getTop());
        a(view.getRight());
        a(view.getBottom());
        a(view.getScrollX());
        a(view.getScrollY());
        a(view.getTranslationX());
        a(view.getTranslationY());
        a(view.getScaleX());
        a(view.getScaleY());
        a(view.getRotation());
        a(view.getRotationX());
        a(view.getRotationY());
        a(view.getPivotX());
        a(view.getPivotY());
        a(view.getAlpha());
    }

    public final void d(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        a(f);
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new rk6(this, (byte) 20));
    }

    public final synchronized void f() {
        this.a = 0;
        this.b = 0;
        Arrays.fill((Object[]) this.d, (Object) null);
    }

    public final void g() {
        int length = ((Object[]) this.d).length;
        if (this.b < length) {
            return;
        }
        int i = length << 1;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.a;
        int i3 = length - i2;
        System.arraycopy((long[]) this.c, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.d, this.a, objArr, 0, i3);
        int i4 = this.a;
        if (i4 > 0) {
            System.arraycopy((long[]) this.c, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.d, 0, objArr, i3, this.a);
        }
        this.c = jArr;
        this.d = objArr;
        this.a = 0;
    }

    public final Object i(String str) {
        if (str != null) {
            synchronized (this) {
                Object obj = ((LinkedHashMap) this.c).get(str);
                if (obj == null) {
                    return null;
                }
                return obj;
            }
        }
        h7d.j("key == null");
        return null;
    }

    public final void j(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        Object remove = linkedHashMap.remove(str);
        if (remove != null) {
            linkedHashMap.put(str, remove);
        }
    }

    public final void k(Typeface typeface) {
        int i;
        boolean z;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
            if ((this.b & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            typeface = ar.a(typeface, i, z);
        }
        br brVar = (br) this.d;
        WeakReference weakReference = (WeakReference) this.c;
        if (brVar.m) {
            brVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                WeakHashMap weakHashMap = knc.a;
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i2 = brVar.j;
                if (isAttachedToWindow) {
                    textView.post(new vq(textView, typeface, i2, (byte) 0));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }

    public final synchronized Object l() {
        Object n;
        if (this.b == 0) {
            n = null;
        } else {
            n = n();
        }
        return n;
    }

    public final synchronized Object m(long j) {
        Object obj;
        obj = null;
        while (this.b > 0 && j - ((long[]) this.c)[this.a] >= 0) {
            obj = n();
        }
        return obj;
    }

    public final Object n() {
        boolean z;
        if (this.b > 0) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        Object[] objArr = (Object[]) this.d;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = (i + 1) % objArr.length;
        this.b--;
        return obj;
    }

    public Object o(String str, Object obj) {
        Object put;
        if (str != null && obj != null) {
            synchronized (this) {
                this.a += r(obj, str);
                put = ((LinkedHashMap) this.c).put(str, obj);
                if (put != null) {
                    this.a -= r(put, str);
                }
            }
            String[] split = str.split("@");
            if (split.length > 1) {
                ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0]);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ((LinkedHashMap) this.d).put(split[0], arrayList);
                }
                if (!arrayList.contains(split[1])) {
                    arrayList.add(split[1]);
                }
            }
            if (put != null) {
                h(put, obj, str);
            }
            u(this.b, str);
            return put;
        }
        h7d.j("key == null || value == null");
        return null;
    }

    public final int p(ld ldVar, int[] iArr) {
        int i = this.a;
        while (true) {
            int i2 = 1;
            if (i <= this.b) {
                int i3 = ((int[]) this.c)[i];
                if (i3 >= 0) {
                    int i4 = iArr[0];
                    int i5 = i - 1;
                    int i6 = 0;
                    while (i5 >= 0) {
                        if (ldVar.j0(i4 + i5)) {
                            i6 += i2;
                        }
                        i5--;
                        i2 <<= 1;
                    }
                    if (i3 >= i6) {
                        int i7 = ((int[]) this.d)[i6];
                        iArr[0] = iArr[0] + i;
                        return i7;
                    }
                }
                i++;
            } else {
                throw new Exception(String.format("[%s] Bad code at the bit index '%d'.", getClass().getSimpleName(), Integer.valueOf(iArr[0])));
            }
        }
    }

    public final void q(String str) {
        Object remove;
        ArrayList arrayList;
        if (str != null) {
            synchronized (this) {
                remove = ((LinkedHashMap) this.c).remove(str);
                if (remove != null) {
                    this.a -= r(remove, str);
                }
            }
            if (remove != null) {
                String[] split = str.split("@");
                if (split.length > 1 && (arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0])) != null) {
                    arrayList.remove(split[1]);
                    if (arrayList.isEmpty()) {
                        ((LinkedHashMap) this.d).remove(split[0]);
                    }
                }
                h(remove, null, str);
                return;
            }
            return;
        }
        h7d.j("key == null");
    }

    public final int r(Object obj, String str) {
        int t = t(obj);
        if (t >= 0) {
            return t;
        }
        throw new IllegalStateException("Negative size: " + str + "=" + obj);
    }

    public final synchronized int s() {
        return this.b;
    }

    public int t(Object obj) {
        return 1;
    }

    public final void u(int i, String str) {
        ArrayList arrayList;
        synchronized (this) {
            Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
            while (it.hasNext() && this.a > i && !((LinkedHashMap) this.c).isEmpty()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                if (str == null || !str.equals(str2)) {
                    Object value = entry.getValue();
                    this.a -= r(value, str2);
                    it.remove();
                    String[] split = str2.split("@");
                    if (split.length > 1 && (arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0])) != null) {
                        arrayList.remove(split[1]);
                        if (arrayList.isEmpty()) {
                            ((LinkedHashMap) this.d).remove(split[0]);
                        }
                    }
                    h(value, null, str2);
                }
            }
        }
    }

    public void h(Object obj, Object obj2, String str) {
    }

    public uq(int i) {
        if (i > 0) {
            this.b = i;
            this.c = new LinkedHashMap(0, 0.75f, true);
            this.d = new LinkedHashMap();
            return;
        }
        of6.i("maxSize <= 0");
        throw null;
    }

    public uq() {
        this.c = new long[10];
        this.d = new Object[10];
    }
}
