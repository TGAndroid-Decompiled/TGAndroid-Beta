package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import com.google.firebase.components.ComponentRegistrar;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class ns2 implements gs2, nkb {
    public static final ls2 n = new ls2((byte) 0);
    public static final byte[] r = {0, 7, 8, 15};
    public static final byte[] s = {0, 119, -120, -1};
    public static final byte[] w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public ns2(Executor executor, ArrayList arrayList, ArrayList arrayList2, ks2 ks2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        y64 y64Var = new y64(executor);
        this.e = y64Var;
        this.h = ks2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(vr2.c(y64Var, y64.class, bkb.class, m39.class));
        arrayList3.add(vr2.c(this, ns2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            vr2 vr2Var = (vr2) obj;
            if (vr2Var != null) {
                arrayList3.add(vr2Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((e29) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((ks2) this.h).f(componentRegistrar));
                        it.remove();
                    }
                } catch (wv5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((vr2) it2.next()).b.toArray();
                int length = array.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        Object obj3 = array[i4];
                        if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (((HashSet) this.d).contains(obj3.toString())) {
                                it2.remove();
                                break;
                            }
                            ((HashSet) this.d).add(obj3.toString());
                        }
                        i4++;
                    }
                }
            }
            if (((HashMap) this.a).isEmpty()) {
                dne.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                dne.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                vr2 vr2Var2 = (vr2) obj4;
                ((HashMap) this.a).put(vr2Var2, new e66(new ms2(this, vr2Var2, (byte) 0)));
            }
            arrayList5.addAll(q(arrayList3));
            arrayList5.addAll(r());
            p();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f).get();
        if (bool != null) {
            d((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, ze1 ze1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ze1Var.f(i2);
        }
        return bArr;
    }

    public static int[] f() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i6 = 1; i6 < 16; i6++) {
            if (i6 < 8) {
                if ((i6 & 1) != 0) {
                    i3 = 255;
                } else {
                    i3 = 0;
                }
                if ((i6 & 2) != 0) {
                    i4 = 255;
                } else {
                    i4 = 0;
                }
                if ((i6 & 4) != 0) {
                    i5 = 255;
                } else {
                    i5 = 0;
                }
                iArr[i6] = k(255, i3, i4, i5);
            } else {
                int i7 = 127;
                if ((i6 & 1) != 0) {
                    i = 127;
                } else {
                    i = 0;
                }
                if ((i6 & 2) != 0) {
                    i2 = 127;
                } else {
                    i2 = 0;
                }
                if ((i6 & 4) == 0) {
                    i7 = 0;
                }
                iArr[i6] = k(255, i, i2, i7);
            }
        }
        return iArr;
    }

    public static int[] g() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i19 = 0; i19 < 256; i19++) {
            int i20 = 255;
            if (i19 < 8) {
                if ((i19 & 1) != 0) {
                    i17 = 255;
                } else {
                    i17 = 0;
                }
                if ((i19 & 2) != 0) {
                    i18 = 255;
                } else {
                    i18 = 0;
                }
                if ((i19 & 4) == 0) {
                    i20 = 0;
                }
                iArr[i19] = k(63, i17, i18, i20);
            } else {
                int i21 = i19 & 136;
                int i22 = 170;
                int i23 = 85;
                if (i21 != 0) {
                    if (i21 != 8) {
                        int i24 = 43;
                        if (i21 != 128) {
                            if (i21 == 136) {
                                if ((i19 & 1) != 0) {
                                    i13 = 43;
                                } else {
                                    i13 = 0;
                                }
                                if ((i19 & 16) != 0) {
                                    i14 = 85;
                                } else {
                                    i14 = 0;
                                }
                                int i25 = i13 + i14;
                                if ((i19 & 2) != 0) {
                                    i15 = 43;
                                } else {
                                    i15 = 0;
                                }
                                if ((i19 & 32) != 0) {
                                    i16 = 85;
                                } else {
                                    i16 = 0;
                                }
                                int i26 = i15 + i16;
                                if ((i19 & 4) == 0) {
                                    i24 = 0;
                                }
                                if ((i19 & 64) == 0) {
                                    i23 = 0;
                                }
                                iArr[i19] = k(255, i25, i26, i24 + i23);
                            }
                        } else {
                            if ((i19 & 1) != 0) {
                                i9 = 43;
                            } else {
                                i9 = 0;
                            }
                            int i27 = i9 + 127;
                            if ((i19 & 16) != 0) {
                                i10 = 85;
                            } else {
                                i10 = 0;
                            }
                            int i28 = i27 + i10;
                            if ((i19 & 2) != 0) {
                                i11 = 43;
                            } else {
                                i11 = 0;
                            }
                            int i29 = i11 + 127;
                            if ((i19 & 32) != 0) {
                                i12 = 85;
                            } else {
                                i12 = 0;
                            }
                            int i30 = i29 + i12;
                            if ((i19 & 4) == 0) {
                                i24 = 0;
                            }
                            int i31 = i24 + 127;
                            if ((i19 & 64) == 0) {
                                i23 = 0;
                            }
                            iArr[i19] = k(255, i28, i30, i31 + i23);
                        }
                    } else {
                        if ((i19 & 1) != 0) {
                            i5 = 85;
                        } else {
                            i5 = 0;
                        }
                        if ((i19 & 16) != 0) {
                            i6 = 170;
                        } else {
                            i6 = 0;
                        }
                        int i32 = i5 + i6;
                        if ((i19 & 2) != 0) {
                            i7 = 85;
                        } else {
                            i7 = 0;
                        }
                        if ((i19 & 32) != 0) {
                            i8 = 170;
                        } else {
                            i8 = 0;
                        }
                        int i33 = i7 + i8;
                        if ((i19 & 4) == 0) {
                            i23 = 0;
                        }
                        if ((i19 & 64) == 0) {
                            i22 = 0;
                        }
                        iArr[i19] = k(127, i32, i33, i23 + i22);
                    }
                } else {
                    if ((i19 & 1) != 0) {
                        i = 85;
                    } else {
                        i = 0;
                    }
                    if ((i19 & 16) != 0) {
                        i2 = 170;
                    } else {
                        i2 = 0;
                    }
                    int i34 = i + i2;
                    if ((i19 & 2) != 0) {
                        i3 = 85;
                    } else {
                        i3 = 0;
                    }
                    if ((i19 & 32) != 0) {
                        i4 = 170;
                    } else {
                        i4 = 0;
                    }
                    int i35 = i3 + i4;
                    if ((i19 & 4) == 0) {
                        i23 = 0;
                    }
                    if ((i19 & 64) == 0) {
                        i22 = 0;
                    }
                    iArr[i19] = k(255, i34, i35, i23 + i22);
                }
            }
        }
        return iArr;
    }

    public static int k(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void m(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        boolean z;
        byte b;
        int i4;
        int f;
        int f2;
        int i5;
        byte[] bArr3;
        boolean z2;
        int i6;
        int f3;
        int i7;
        int i8;
        int i9;
        int i10;
        byte[] bArr4;
        boolean z3;
        int f4;
        int i11;
        Paint paint2 = paint;
        ze1 ze1Var = new ze1(bArr.length, bArr);
        int i12 = i2;
        int i13 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (ze1Var.b() != 0) {
            int i14 = 8;
            int f5 = ze1Var.f(8);
            if (f5 != 240) {
                int i15 = 3;
                int i16 = 2;
                int i17 = 4;
                switch (f5) {
                    case 16:
                        if (i == 3) {
                            if (bArr5 == null) {
                                bArr2 = s;
                            } else {
                                bArr2 = bArr5;
                            }
                        } else if (i == 2) {
                            if (bArr7 == null) {
                                bArr2 = r;
                            } else {
                                bArr2 = bArr7;
                            }
                        } else {
                            bArr2 = null;
                        }
                        boolean z4 = false;
                        while (true) {
                            int f6 = ze1Var.f(2);
                            if (f6 != 0) {
                                z = z4;
                                b = f6;
                                i4 = 1;
                            } else {
                                if (ze1Var.e()) {
                                    f = ze1Var.f(3) + 3;
                                    z = z4;
                                    f2 = ze1Var.f(2);
                                } else {
                                    if (ze1Var.e()) {
                                        z = z4;
                                        i4 = 1;
                                    } else {
                                        int f7 = ze1Var.f(2);
                                        if (f7 != 0) {
                                            if (f7 != 1) {
                                                if (f7 != 2) {
                                                    if (f7 != 3) {
                                                        z = z4;
                                                    } else {
                                                        f = ze1Var.f(8) + 29;
                                                        f2 = ze1Var.f(2);
                                                        z = z4;
                                                    }
                                                } else {
                                                    i4 = ze1Var.f(4) + 12;
                                                    b = ze1Var.f(2);
                                                    z = z4;
                                                }
                                            } else {
                                                z = z4;
                                                i4 = 2;
                                            }
                                        } else {
                                            z = true;
                                        }
                                        b = 0;
                                        i4 = 0;
                                    }
                                    b = 0;
                                }
                                i4 = f;
                                b = f2;
                            }
                            if (i4 != 0 && paint2 != null) {
                                if (bArr2 != null) {
                                    b = bArr2[b];
                                }
                                paint2.setColor(iArr[b]);
                                i5 = i12;
                                canvas.drawRect(i12, i13, i12 + i4, i13 + 1, paint2);
                            } else {
                                i5 = i12;
                            }
                            i12 = i5 + i4;
                            if (z) {
                                ze1Var.c();
                                continue;
                            } else {
                                paint2 = paint;
                                z4 = z;
                            }
                        }
                    case 17:
                        if (i == 3) {
                            if (bArr6 == null) {
                                bArr4 = w;
                            } else {
                                bArr4 = bArr6;
                            }
                            bArr3 = bArr4;
                        } else {
                            bArr3 = null;
                        }
                        boolean z5 = false;
                        while (true) {
                            int f8 = ze1Var.f(i17);
                            if (f8 != 0) {
                                z2 = z5;
                                i7 = f8;
                                i6 = 1;
                            } else if (!ze1Var.e()) {
                                int f9 = ze1Var.f(i15);
                                if (f9 != 0) {
                                    i6 = f9 + 2;
                                    z2 = z5;
                                    i7 = 0;
                                } else {
                                    z2 = true;
                                    i6 = 0;
                                    i7 = 0;
                                }
                            } else {
                                if (!ze1Var.e()) {
                                    i6 = ze1Var.f(i16) + 4;
                                    i7 = ze1Var.f(i17);
                                } else {
                                    int f10 = ze1Var.f(i16);
                                    if (f10 != 0) {
                                        if (f10 != 1) {
                                            if (f10 != i16) {
                                                if (f10 != i15) {
                                                    z2 = z5;
                                                    i6 = 0;
                                                } else {
                                                    i6 = ze1Var.f(i14) + 25;
                                                    f3 = ze1Var.f(i17);
                                                }
                                            } else {
                                                i6 = ze1Var.f(i17) + 9;
                                                f3 = ze1Var.f(i17);
                                            }
                                            i7 = f3;
                                        } else {
                                            z2 = z5;
                                            i6 = i16;
                                        }
                                    } else {
                                        z2 = z5;
                                        i6 = 1;
                                    }
                                    i7 = 0;
                                }
                                z2 = z5;
                            }
                            if (i6 != 0 && paint2 != null) {
                                if (bArr3 != null) {
                                    i7 = bArr3[i7];
                                }
                                paint2.setColor(iArr[i7]);
                                i9 = i15;
                                i10 = 2;
                                i8 = i12;
                                canvas.drawRect(i12, i13, i12 + i6, i13 + 1, paint2);
                            } else {
                                i8 = i12;
                                i9 = i15;
                                i10 = i16;
                            }
                            i12 = i8 + i6;
                            if (z2) {
                                ze1Var.c();
                                continue;
                            } else {
                                z5 = z2;
                                i15 = i9;
                                i16 = i10;
                                i17 = 4;
                                i14 = 8;
                            }
                        }
                    case 18:
                        boolean z6 = false;
                        while (true) {
                            int f11 = ze1Var.f(8);
                            if (f11 != 0) {
                                z3 = z6;
                                f4 = 1;
                            } else if (!ze1Var.e()) {
                                int f12 = ze1Var.f(7);
                                if (f12 != 0) {
                                    z3 = z6;
                                    f4 = f12;
                                    f11 = 0;
                                } else {
                                    z3 = true;
                                    f11 = 0;
                                    f4 = 0;
                                }
                            } else {
                                z3 = z6;
                                f4 = ze1Var.f(7);
                                f11 = ze1Var.f(8);
                            }
                            if (f4 != 0 && paint2 != null) {
                                paint2.setColor(iArr[f11]);
                                i11 = i12;
                                canvas.drawRect(i12, i13, i12 + f4, i13 + 1, paint2);
                            } else {
                                i11 = i12;
                            }
                            i12 = i11 + f4;
                            if (z3) {
                                continue;
                            } else {
                                z6 = z3;
                            }
                        }
                    default:
                        switch (f5) {
                            case 32:
                                bArr7 = a(4, 4, ze1Var);
                                continue;
                            case 33:
                                bArr5 = a(4, 8, ze1Var);
                                continue;
                            case 34:
                                bArr6 = a(16, 8, ze1Var);
                                continue;
                                continue;
                        }
                }
            } else {
                i13 += 2;
                i12 = i2;
            }
            paint2 = paint;
        }
    }

    public static iu3 n(ze1 ze1Var, int i) {
        int[] iArr;
        int f;
        int i2;
        int f2;
        int f3;
        int i3;
        int i4 = 8;
        int f4 = ze1Var.f(8);
        ze1Var.n(8);
        int i5 = 2;
        int i6 = i - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] f5 = f();
        int[] g = g();
        while (i6 > 0) {
            int f6 = ze1Var.f(i4);
            int f7 = ze1Var.f(i4);
            if ((f7 & 128) != 0) {
                iArr = iArr2;
            } else if ((f7 & 64) != 0) {
                iArr = f5;
            } else {
                iArr = g;
            }
            if ((f7 & 1) != 0) {
                f3 = ze1Var.f(i4);
                i3 = ze1Var.f(i4);
                f = ze1Var.f(i4);
                f2 = ze1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f8 = ze1Var.f(4) << 4;
                f = ze1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = ze1Var.f(i5) << 6;
                f3 = ze1Var.f(6) << i5;
                i3 = f8;
            }
            if (f3 == 0) {
                i3 = i7;
                f = i3;
                f2 = 255;
            }
            double d = f3;
            double d2 = i3 - 128;
            double d3 = f - 128;
            iArr[f6] = k((byte) (255 - (f2 & 255)), gic.i((int) ((1.402d * d2) + d), 0, 255), gic.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), gic.i((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            g = g;
            i4 = 8;
            i5 = 2;
        }
        return new iu3(f4, iArr2, f5, g);
    }

    public static ku3 o(ze1 ze1Var) {
        byte[] bArr;
        int f = ze1Var.f(16);
        ze1Var.n(4);
        int f2 = ze1Var.f(2);
        boolean e = ze1Var.e();
        ze1Var.n(1);
        byte[] bArr2 = gic.b;
        if (f2 == 1) {
            ze1Var.n(ze1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = ze1Var.f(16);
            int f4 = ze1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                ze1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                ze1Var.i(f4, bArr);
                return new ku3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new ku3(f, e, bArr2, bArr);
    }

    @Override
    public final void E(byte[] bArr, int i, int i2, mkb mkbVar, kv2 kv2Var) {
        o63 o63Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        mu3 mu3Var;
        int i8;
        int i9;
        int[] iArr;
        Paint paint2;
        int i10;
        int[] iArr2;
        SparseArray sparseArray3;
        int i11;
        Paint paint3;
        int i12;
        mu3 mu3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        ns2 ns2Var = this;
        ze1 ze1Var = new ze1(i + i2, bArr);
        ze1Var.l(i);
        Paint paint4 = (Paint) ns2Var.b;
        Canvas canvas = (Canvas) ns2Var.c;
        ou3 ou3Var = (ou3) ns2Var.f;
        SparseArray sparseArray4 = ou3Var.f;
        SparseArray sparseArray5 = ou3Var.g;
        int i17 = ou3Var.b;
        SparseArray sparseArray6 = ou3Var.c;
        SparseArray sparseArray7 = ou3Var.d;
        SparseArray sparseArray8 = ou3Var.e;
        int i18 = ou3Var.a;
        while (ze1Var.b() >= 48 && ze1Var.f(8) == 15) {
            int f = ze1Var.f(8);
            int f2 = ze1Var.f(16);
            int f3 = ze1Var.f(16);
            int d = ze1Var.d() + f3;
            if ((f3 << 3) > ze1Var.b()) {
                amd.f("DvbParser", "Data field length exceeds limit");
                ze1Var.n(ze1Var.b());
                sparseArray3 = sparseArray5;
                i11 = i17;
                paint3 = paint4;
                i12 = i18;
            } else {
                switch (f) {
                    case 16:
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        if (f2 == i18) {
                            qk0 qk0Var = ou3Var.i;
                            int i19 = 8;
                            ze1Var.f(8);
                            int f4 = ze1Var.f(4);
                            int f5 = ze1Var.f(2);
                            ze1Var.n(2);
                            int i20 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i20 > 0) {
                                int f6 = ze1Var.f(i19);
                                ze1Var.n(i19);
                                sparseArray9.put(f6, new lu3(ze1Var.f(16), ze1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            qk0 qk0Var2 = new qk0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ou3Var.i = qk0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (qk0Var != null && qk0Var.b != f4) {
                                ou3Var.i = qk0Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        qk0 qk0Var3 = ou3Var.i;
                        if (f2 == i18 && qk0Var3 != null) {
                            int f7 = ze1Var.f(8);
                            ze1Var.n(4);
                            boolean e = ze1Var.e();
                            ze1Var.n(3);
                            int f8 = ze1Var.f(16);
                            int f9 = ze1Var.f(16);
                            ze1Var.f(3);
                            int f10 = ze1Var.f(3);
                            int i21 = 2;
                            ze1Var.n(2);
                            int f11 = ze1Var.f(8);
                            int f12 = ze1Var.f(8);
                            int f13 = ze1Var.f(4);
                            int f14 = ze1Var.f(2);
                            ze1Var.n(2);
                            int i22 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i22 > 0) {
                                int i23 = i17;
                                int i24 = i22;
                                int f15 = ze1Var.f(16);
                                int f16 = ze1Var.f(i21);
                                ze1Var.f(i21);
                                Paint paint5 = paint4;
                                int f17 = ze1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                ze1Var.n(4);
                                int f18 = ze1Var.f(12);
                                int i25 = i24 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    ze1Var.f(8);
                                    ze1Var.f(8);
                                    i25 = i24 - 8;
                                }
                                sparseArray10.put(f15, new nu3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            mu3 mu3Var3 = new mu3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (qk0Var3.c == 0 && (mu3Var2 = (mu3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = mu3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    mu3Var3.j.put(sparseArray12.keyAt(i26), (nu3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(mu3Var3.a, mu3Var3);
                            i12 = i18;
                            break;
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 18:
                        if (f2 == i18) {
                            iu3 n2 = n(ze1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i17) {
                            iu3 n3 = n(ze1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            ku3 o = o(ze1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i17) {
                            ku3 o2 = o(ze1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 20:
                        if (f2 == i18) {
                            ze1Var.n(4);
                            boolean e2 = ze1Var.e();
                            ze1Var.n(3);
                            int f19 = ze1Var.f(16);
                            int f20 = ze1Var.f(16);
                            if (e2) {
                                int f21 = ze1Var.f(16);
                                int f22 = ze1Var.f(16);
                                int f23 = ze1Var.f(16);
                                i13 = f22;
                                i14 = ze1Var.f(16);
                                i16 = f23;
                                i15 = f21;
                            } else {
                                i13 = f19;
                                i14 = f20;
                                i15 = 0;
                                i16 = 0;
                            }
                            ou3Var.h = new ju3(f19, f20, i15, i13, i16, i14);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    default:
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                }
                ze1Var.o(d - ze1Var.d());
            }
            i18 = i12;
            i17 = i11;
            paint4 = paint3;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint6 = paint4;
        qk0 qk0Var4 = ou3Var.i;
        if (qk0Var4 == null) {
            gs5 gs5Var = is5.b;
            o63Var = new o63(-9223372036854775807L, -9223372036854775807L, se9.e);
        } else {
            ju3 ju3Var = ou3Var.h;
            if (ju3Var == null) {
                ju3Var = (ju3) ns2Var.d;
            }
            int i27 = ju3Var.b;
            int i28 = ju3Var.a;
            Bitmap bitmap = (Bitmap) ns2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) ns2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                ns2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) qk0Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                lu3 lu3Var = (lu3) sparseArray14.valueAt(i29);
                mu3 mu3Var4 = (mu3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = lu3Var.a + ju3Var.c;
                int i31 = lu3Var.b + ju3Var.e;
                int i32 = mu3Var4.c;
                int i33 = mu3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = mu3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, ju3Var.d), Math.min(i38, ju3Var.f));
                iu3 iu3Var = (iu3) sparseArray7.get(i33);
                if (iu3Var == null && (iu3Var = (iu3) sparseArray4.get(i33)) == null) {
                    iu3Var = (iu3) ns2Var.e;
                }
                int[] iArr3 = iu3Var.b;
                int[] iArr4 = iu3Var.c;
                int[] iArr5 = iu3Var.d;
                ju3 ju3Var2 = ju3Var;
                SparseArray sparseArray17 = mu3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    nu3 nu3Var = (nu3) sparseArray17.valueAt(i40);
                    ku3 ku3Var = (ku3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (ku3Var == null) {
                        ku3Var = (ku3) sparseArray20.get(keyAt);
                    }
                    ku3 ku3Var2 = ku3Var;
                    if (ku3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (ku3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) ns2Var.a;
                        }
                        Paint paint7 = paint2;
                        mu3 mu3Var5 = mu3Var4;
                        int i42 = mu3Var5.e;
                        int i43 = nu3Var.a + i30;
                        int i44 = nu3Var.b + i31;
                        if (i42 == 3) {
                            sparseArray2 = sparseArray8;
                            i10 = i31;
                            iArr2 = iArr5;
                        } else {
                            sparseArray2 = sparseArray8;
                            i10 = i31;
                            if (i42 == 2) {
                                iArr2 = iArr4;
                            } else {
                                iArr2 = iArr3;
                            }
                        }
                        i8 = i30;
                        i9 = i32;
                        mu3Var = mu3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        m(ku3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        m(ku3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        mu3Var = mu3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    ns2Var = this;
                    i30 = i8;
                    i31 = i7;
                    mu3Var4 = mu3Var;
                    i40 = i41 + 1;
                    i34 = i6;
                    sparseArray17 = sparseArray19;
                    iArr4 = iArr;
                    sparseArray8 = sparseArray2;
                    i32 = i9;
                }
                int i45 = i34;
                SparseArray sparseArray21 = sparseArray8;
                int i46 = i31;
                mu3 mu3Var6 = mu3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (mu3Var6.b) {
                    int i49 = mu3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[mu3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[mu3Var6.h];
                    } else {
                        i5 = iArr3[mu3Var6.i];
                    }
                    paint = paint6;
                    paint.setColor(i5);
                    sparseArray = sparseArray7;
                    i3 = i35;
                    i4 = i37;
                    arrayList = arrayList2;
                    canvas.drawRect(i47, i46, i36, i38, paint);
                } else {
                    sparseArray = sparseArray7;
                    i3 = i35;
                    i4 = i37;
                    arrayList = arrayList2;
                    paint = paint6;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.h, i47, i46, i48, i45);
                float f24 = i4;
                float f25 = i47 / f24;
                float f26 = i46;
                float f27 = i3;
                arrayList.add(new l63(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ns2Var = this;
                paint6 = paint;
                sparseArray7 = sparseArray;
                i27 = i3;
                i28 = i4;
                arrayList2 = arrayList;
                sparseArray14 = sparseArray15;
                sparseArray6 = sparseArray16;
                sparseArray4 = sparseArray18;
                sparseArray8 = sparseArray21;
                i29 = i39 + 1;
                ju3Var = ju3Var2;
            }
            o63Var = new o63(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        kv2Var.accept(o63Var);
    }

    @Override
    public final int K() {
        return 2;
    }

    @Override
    public final Object b(Class cls) {
        return j(s59.a(cls));
    }

    @Override
    public final Set c(s59 s59Var) {
        e29 e29Var;
        synchronized (this) {
            e29Var = (g66) ((HashMap) this.c).get(s59Var);
            if (e29Var == null) {
                e29Var = n;
            }
        }
        return (Set) e29Var.get();
    }

    public final void d(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            e29 e29Var = (e29) entry.getValue();
            byte b = ((vr2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                e29Var.get();
            }
        }
        y64 y64Var = (y64) this.e;
        synchronized (y64Var) {
            arrayDeque = y64Var.b;
            if (arrayDeque != null) {
                y64Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw my6.l(it);
            }
        }
    }

    @Override
    public final e29 e(Class cls) {
        return i(s59.a(cls));
    }

    @Override
    public final xy7 h(s59 s59Var) {
        e29 i = i(s59Var);
        if (i == null) {
            return new xy7(xy7.c, xy7.d);
        }
        if (i instanceof xy7) {
            return (xy7) i;
        }
        return new xy7(null, i);
    }

    @Override
    public final synchronized e29 i(s59 s59Var) {
        w2f.a(s59Var, "Null interface requested.");
        return (e29) ((HashMap) this.b).get(s59Var);
    }

    @Override
    public final Object j(s59 s59Var) {
        e29 i = i(s59Var);
        if (i == null) {
            return null;
        }
        return i.get();
    }

    public final void l(boolean z) {
        HashMap hashMap;
        AtomicReference atomicReference = (AtomicReference) this.f;
        Boolean valueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, valueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            hashMap = new HashMap((HashMap) this.a);
        }
        d(hashMap, z);
    }

    public final void p() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (vr2 vr2Var : ((HashMap) this.a).keySet()) {
            for (pg3 pg3Var : vr2Var.c) {
                if (pg3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                s59 s59Var = pg3Var.a;
                if (z && !hashMap2.containsKey(s59Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(s59Var, obj);
                } else if (hashMap.containsKey(s59Var)) {
                    continue;
                } else {
                    byte b = pg3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(s59Var, new xy7(xy7.c, xy7.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + vr2Var + ": " + s59Var);
                    }
                }
            }
        }
    }

    public final ArrayList q(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vr2 vr2Var = (vr2) obj;
            if (!vr2Var.e) {
                e29 e29Var = (e29) ((HashMap) this.a).get(vr2Var);
                for (s59 s59Var : vr2Var.b) {
                    if (!hashMap.containsKey(s59Var)) {
                        hashMap.put(s59Var, e29Var);
                    } else {
                        arrayList2.add(new xb2((xy7) ((e29) hashMap.get(s59Var)), e29Var, (byte) 22));
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList r() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            vr2 vr2Var = (vr2) entry.getKey();
            if (vr2Var.e) {
                e29 e29Var = (e29) entry.getValue();
                for (s59 s59Var : vr2Var.b) {
                    if (!hashMap2.containsKey(s59Var)) {
                        hashMap2.put(s59Var, new HashSet());
                    }
                    ((Set) hashMap2.get(s59Var)).add(e29Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((s59) entry2.getKey(), obj);
            } else {
                g66 g66Var = (g66) hashMap.get(entry2.getKey());
                for (e29 e29Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new xb2(g66Var, e29Var2, (byte) 23));
                }
            }
        }
        return arrayList;
    }

    @Override
    public final void reset() {
        ou3 ou3Var = (ou3) this.f;
        ou3Var.c.clear();
        ou3Var.d.clear();
        ou3Var.e.clear();
        ou3Var.f.clear();
        ou3Var.g.clear();
        ou3Var.h = null;
        ou3Var.i = null;
    }

    @Override
    public final dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
    }

    public ns2(String str, yf4 yf4Var, n17 n17Var) {
        this.d = new pk4(this, false);
        this.e = new pk4(this, true);
        this.f = new fj2((byte) 4);
        this.h = new AtomicMarkableReference(null, false);
        this.c = str;
        this.a = new vj7(yf4Var);
        this.b = n17Var;
    }

    public ns2(Context context, rtb rtbVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(ol.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(ol.o());
        Drawable mutate = context.getDrawable(2131232569).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231190).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(wtb.v0(wtb.Ci, rtbVar));
    }
}
