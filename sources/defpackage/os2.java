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
public final class os2 implements hs2, okb {
    public static final ms2 n = new ms2((byte) 0);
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

    public os2(Executor executor, ArrayList arrayList, ArrayList arrayList2, ls2 ls2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        z64 z64Var = new z64(executor);
        this.e = z64Var;
        this.h = ls2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(wr2.c(z64Var, z64.class, ckb.class, n39.class));
        arrayList3.add(wr2.c(this, os2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            wr2 wr2Var = (wr2) obj;
            if (wr2Var != null) {
                arrayList3.add(wr2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((f29) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((ls2) this.h).f(componentRegistrar));
                        it.remove();
                    }
                } catch (yv5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((wr2) it2.next()).b.toArray();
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
                wr2 wr2Var2 = (wr2) obj4;
                ((HashMap) this.a).put(wr2Var2, new g66(new ns2(this, wr2Var2, (byte) 0)));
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

    public static byte[] a(int i, int i2, af1 af1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) af1Var.f(i2);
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
        af1 af1Var = new af1(bArr.length, bArr);
        int i12 = i2;
        int i13 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (af1Var.b() != 0) {
            int i14 = 8;
            int f5 = af1Var.f(8);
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
                            int f6 = af1Var.f(2);
                            if (f6 != 0) {
                                z = z4;
                                b = f6;
                                i4 = 1;
                            } else {
                                if (af1Var.e()) {
                                    f = af1Var.f(3) + 3;
                                    z = z4;
                                    f2 = af1Var.f(2);
                                } else {
                                    if (af1Var.e()) {
                                        z = z4;
                                        i4 = 1;
                                    } else {
                                        int f7 = af1Var.f(2);
                                        if (f7 != 0) {
                                            if (f7 != 1) {
                                                if (f7 != 2) {
                                                    if (f7 != 3) {
                                                        z = z4;
                                                    } else {
                                                        f = af1Var.f(8) + 29;
                                                        f2 = af1Var.f(2);
                                                        z = z4;
                                                    }
                                                } else {
                                                    i4 = af1Var.f(4) + 12;
                                                    b = af1Var.f(2);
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
                                af1Var.c();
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
                            int f8 = af1Var.f(i17);
                            if (f8 != 0) {
                                z2 = z5;
                                i7 = f8;
                                i6 = 1;
                            } else if (!af1Var.e()) {
                                int f9 = af1Var.f(i15);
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
                                if (!af1Var.e()) {
                                    i6 = af1Var.f(i16) + 4;
                                    i7 = af1Var.f(i17);
                                } else {
                                    int f10 = af1Var.f(i16);
                                    if (f10 != 0) {
                                        if (f10 != 1) {
                                            if (f10 != i16) {
                                                if (f10 != i15) {
                                                    z2 = z5;
                                                    i6 = 0;
                                                } else {
                                                    i6 = af1Var.f(i14) + 25;
                                                    f3 = af1Var.f(i17);
                                                }
                                            } else {
                                                i6 = af1Var.f(i17) + 9;
                                                f3 = af1Var.f(i17);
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
                                af1Var.c();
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
                            int f11 = af1Var.f(8);
                            if (f11 != 0) {
                                z3 = z6;
                                f4 = 1;
                            } else if (!af1Var.e()) {
                                int f12 = af1Var.f(7);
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
                                f4 = af1Var.f(7);
                                f11 = af1Var.f(8);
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
                                bArr7 = a(4, 4, af1Var);
                                continue;
                            case 33:
                                bArr5 = a(4, 8, af1Var);
                                continue;
                            case 34:
                                bArr6 = a(16, 8, af1Var);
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

    public static ju3 n(af1 af1Var, int i) {
        int[] iArr;
        int f;
        int i2;
        int f2;
        int f3;
        int i3;
        int i4 = 8;
        int f4 = af1Var.f(8);
        af1Var.n(8);
        int i5 = 2;
        int i6 = i - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] f5 = f();
        int[] g = g();
        while (i6 > 0) {
            int f6 = af1Var.f(i4);
            int f7 = af1Var.f(i4);
            if ((f7 & 128) != 0) {
                iArr = iArr2;
            } else if ((f7 & 64) != 0) {
                iArr = f5;
            } else {
                iArr = g;
            }
            if ((f7 & 1) != 0) {
                f3 = af1Var.f(i4);
                i3 = af1Var.f(i4);
                f = af1Var.f(i4);
                f2 = af1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f8 = af1Var.f(4) << 4;
                f = af1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = af1Var.f(i5) << 6;
                f3 = af1Var.f(6) << i5;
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
            iArr[f6] = k((byte) (255 - (f2 & 255)), hic.i((int) ((1.402d * d2) + d), 0, 255), hic.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), hic.i((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            g = g;
            i4 = 8;
            i5 = 2;
        }
        return new ju3(f4, iArr2, f5, g);
    }

    public static lu3 o(af1 af1Var) {
        byte[] bArr;
        int f = af1Var.f(16);
        af1Var.n(4);
        int f2 = af1Var.f(2);
        boolean e = af1Var.e();
        af1Var.n(1);
        byte[] bArr2 = hic.b;
        if (f2 == 1) {
            af1Var.n(af1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = af1Var.f(16);
            int f4 = af1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                af1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                af1Var.i(f4, bArr);
                return new lu3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new lu3(f, e, bArr2, bArr);
    }

    @Override
    public final void E(byte[] bArr, int i, int i2, nkb nkbVar, lv2 lv2Var) {
        p63 p63Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        nu3 nu3Var;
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
        nu3 nu3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        os2 os2Var = this;
        af1 af1Var = new af1(i + i2, bArr);
        af1Var.l(i);
        Paint paint4 = (Paint) os2Var.b;
        Canvas canvas = (Canvas) os2Var.c;
        pu3 pu3Var = (pu3) os2Var.f;
        SparseArray sparseArray4 = pu3Var.f;
        SparseArray sparseArray5 = pu3Var.g;
        int i17 = pu3Var.b;
        SparseArray sparseArray6 = pu3Var.c;
        SparseArray sparseArray7 = pu3Var.d;
        SparseArray sparseArray8 = pu3Var.e;
        int i18 = pu3Var.a;
        while (af1Var.b() >= 48 && af1Var.f(8) == 15) {
            int f = af1Var.f(8);
            int f2 = af1Var.f(16);
            int f3 = af1Var.f(16);
            int d = af1Var.d() + f3;
            if ((f3 << 3) > af1Var.b()) {
                amd.f("DvbParser", "Data field length exceeds limit");
                af1Var.n(af1Var.b());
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
                            rk0 rk0Var = pu3Var.i;
                            int i19 = 8;
                            af1Var.f(8);
                            int f4 = af1Var.f(4);
                            int f5 = af1Var.f(2);
                            af1Var.n(2);
                            int i20 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i20 > 0) {
                                int f6 = af1Var.f(i19);
                                af1Var.n(i19);
                                sparseArray9.put(f6, new mu3(af1Var.f(16), af1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            rk0 rk0Var2 = new rk0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                pu3Var.i = rk0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (rk0Var != null && rk0Var.b != f4) {
                                pu3Var.i = rk0Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        rk0 rk0Var3 = pu3Var.i;
                        if (f2 == i18 && rk0Var3 != null) {
                            int f7 = af1Var.f(8);
                            af1Var.n(4);
                            boolean e = af1Var.e();
                            af1Var.n(3);
                            int f8 = af1Var.f(16);
                            int f9 = af1Var.f(16);
                            af1Var.f(3);
                            int f10 = af1Var.f(3);
                            int i21 = 2;
                            af1Var.n(2);
                            int f11 = af1Var.f(8);
                            int f12 = af1Var.f(8);
                            int f13 = af1Var.f(4);
                            int f14 = af1Var.f(2);
                            af1Var.n(2);
                            int i22 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i22 > 0) {
                                int i23 = i17;
                                int i24 = i22;
                                int f15 = af1Var.f(16);
                                int f16 = af1Var.f(i21);
                                af1Var.f(i21);
                                Paint paint5 = paint4;
                                int f17 = af1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                af1Var.n(4);
                                int f18 = af1Var.f(12);
                                int i25 = i24 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    af1Var.f(8);
                                    af1Var.f(8);
                                    i25 = i24 - 8;
                                }
                                sparseArray10.put(f15, new ou3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            nu3 nu3Var3 = new nu3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (rk0Var3.c == 0 && (nu3Var2 = (nu3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = nu3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    nu3Var3.j.put(sparseArray12.keyAt(i26), (ou3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(nu3Var3.a, nu3Var3);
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
                            ju3 n2 = n(af1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i17) {
                            ju3 n3 = n(af1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            lu3 o = o(af1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i17) {
                            lu3 o2 = o(af1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 20:
                        if (f2 == i18) {
                            af1Var.n(4);
                            boolean e2 = af1Var.e();
                            af1Var.n(3);
                            int f19 = af1Var.f(16);
                            int f20 = af1Var.f(16);
                            if (e2) {
                                int f21 = af1Var.f(16);
                                int f22 = af1Var.f(16);
                                int f23 = af1Var.f(16);
                                i13 = f22;
                                i14 = af1Var.f(16);
                                i16 = f23;
                                i15 = f21;
                            } else {
                                i13 = f19;
                                i14 = f20;
                                i15 = 0;
                                i16 = 0;
                            }
                            pu3Var.h = new ku3(f19, f20, i15, i13, i16, i14);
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
                af1Var.o(d - af1Var.d());
            }
            i18 = i12;
            i17 = i11;
            paint4 = paint3;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint6 = paint4;
        rk0 rk0Var4 = pu3Var.i;
        if (rk0Var4 == null) {
            is5 is5Var = ks5.b;
            p63Var = new p63(-9223372036854775807L, -9223372036854775807L, te9.e);
        } else {
            ku3 ku3Var = pu3Var.h;
            if (ku3Var == null) {
                ku3Var = (ku3) os2Var.d;
            }
            int i27 = ku3Var.b;
            int i28 = ku3Var.a;
            Bitmap bitmap = (Bitmap) os2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) os2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                os2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) rk0Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                mu3 mu3Var = (mu3) sparseArray14.valueAt(i29);
                nu3 nu3Var4 = (nu3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = mu3Var.a + ku3Var.c;
                int i31 = mu3Var.b + ku3Var.e;
                int i32 = nu3Var4.c;
                int i33 = nu3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = nu3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, ku3Var.d), Math.min(i38, ku3Var.f));
                ju3 ju3Var = (ju3) sparseArray7.get(i33);
                if (ju3Var == null && (ju3Var = (ju3) sparseArray4.get(i33)) == null) {
                    ju3Var = (ju3) os2Var.e;
                }
                int[] iArr3 = ju3Var.b;
                int[] iArr4 = ju3Var.c;
                int[] iArr5 = ju3Var.d;
                ku3 ku3Var2 = ku3Var;
                SparseArray sparseArray17 = nu3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    ou3 ou3Var = (ou3) sparseArray17.valueAt(i40);
                    lu3 lu3Var = (lu3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (lu3Var == null) {
                        lu3Var = (lu3) sparseArray20.get(keyAt);
                    }
                    lu3 lu3Var2 = lu3Var;
                    if (lu3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (lu3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) os2Var.a;
                        }
                        Paint paint7 = paint2;
                        nu3 nu3Var5 = nu3Var4;
                        int i42 = nu3Var5.e;
                        int i43 = ou3Var.a + i30;
                        int i44 = ou3Var.b + i31;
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
                        nu3Var = nu3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        m(lu3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        m(lu3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        nu3Var = nu3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    os2Var = this;
                    i30 = i8;
                    i31 = i7;
                    nu3Var4 = nu3Var;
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
                nu3 nu3Var6 = nu3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (nu3Var6.b) {
                    int i49 = nu3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[nu3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[nu3Var6.h];
                    } else {
                        i5 = iArr3[nu3Var6.i];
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
                arrayList.add(new m63(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                os2Var = this;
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
                ku3Var = ku3Var2;
            }
            p63Var = new p63(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        lv2Var.accept(p63Var);
    }

    @Override
    public final int K() {
        return 2;
    }

    @Override
    public final Object b(Class cls) {
        return j(t59.a(cls));
    }

    @Override
    public final Set c(t59 t59Var) {
        f29 f29Var;
        synchronized (this) {
            f29Var = (i66) ((HashMap) this.c).get(t59Var);
            if (f29Var == null) {
                f29Var = n;
            }
        }
        return (Set) f29Var.get();
    }

    public final void d(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            f29 f29Var = (f29) entry.getValue();
            byte b = ((wr2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                f29Var.get();
            }
        }
        z64 z64Var = (z64) this.e;
        synchronized (z64Var) {
            arrayDeque = z64Var.b;
            if (arrayDeque != null) {
                z64Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw x07.l(it);
            }
        }
    }

    @Override
    public final f29 e(Class cls) {
        return i(t59.a(cls));
    }

    @Override
    public final yy7 h(t59 t59Var) {
        f29 i = i(t59Var);
        if (i == null) {
            return new yy7(yy7.c, yy7.d);
        }
        if (i instanceof yy7) {
            return (yy7) i;
        }
        return new yy7(null, i);
    }

    @Override
    public final synchronized f29 i(t59 t59Var) {
        w2f.a(t59Var, "Null interface requested.");
        return (f29) ((HashMap) this.b).get(t59Var);
    }

    @Override
    public final Object j(t59 t59Var) {
        f29 i = i(t59Var);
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
        for (wr2 wr2Var : ((HashMap) this.a).keySet()) {
            for (qg3 qg3Var : wr2Var.c) {
                if (qg3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                t59 t59Var = qg3Var.a;
                if (z && !hashMap2.containsKey(t59Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(t59Var, obj);
                } else if (hashMap.containsKey(t59Var)) {
                    continue;
                } else {
                    byte b = qg3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(t59Var, new yy7(yy7.c, yy7.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + wr2Var + ": " + t59Var);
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
            wr2 wr2Var = (wr2) obj;
            if (!wr2Var.e) {
                f29 f29Var = (f29) ((HashMap) this.a).get(wr2Var);
                for (t59 t59Var : wr2Var.b) {
                    if (!hashMap.containsKey(t59Var)) {
                        hashMap.put(t59Var, f29Var);
                    } else {
                        arrayList2.add(new yb2((yy7) ((f29) hashMap.get(t59Var)), f29Var, (byte) 22));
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
            wr2 wr2Var = (wr2) entry.getKey();
            if (wr2Var.e) {
                f29 f29Var = (f29) entry.getValue();
                for (t59 t59Var : wr2Var.b) {
                    if (!hashMap2.containsKey(t59Var)) {
                        hashMap2.put(t59Var, new HashSet());
                    }
                    ((Set) hashMap2.get(t59Var)).add(f29Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((t59) entry2.getKey(), obj);
            } else {
                i66 i66Var = (i66) hashMap.get(entry2.getKey());
                for (f29 f29Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new yb2(i66Var, f29Var2, (byte) 23));
                }
            }
        }
        return arrayList;
    }

    @Override
    public final void reset() {
        pu3 pu3Var = (pu3) this.f;
        pu3Var.c.clear();
        pu3Var.d.clear();
        pu3Var.e.clear();
        pu3Var.f.clear();
        pu3Var.g.clear();
        pu3Var.h = null;
        pu3Var.i = null;
    }

    @Override
    public final ekb s(int i, int i2, byte[] bArr) {
        return ep9.c(this, bArr, i2);
    }

    public os2(String str, ag4 ag4Var, p17 p17Var) {
        this.d = new qk4(this, false);
        this.e = new qk4(this, true);
        this.f = new gj2((byte) 4);
        this.h = new AtomicMarkableReference(null, false);
        this.c = str;
        this.a = new wj7(ag4Var);
        this.b = p17Var;
    }

    public os2(Context context, stb stbVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(pl.o());
        Drawable mutate = context.getDrawable(2131232569).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231190).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(wtb.v0(wtb.Ci, stbVar));
    }
}
