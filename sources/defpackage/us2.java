package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.firebase.components.ComponentRegistrar;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
public final class us2 implements ns2, fpb, e79 {
    public static final ss2 n = new ss2((byte) 0);
    public static final byte[] r = {0, 7, 8, 15};
    public static final byte[] s = {0, 119, -120, -1};
    public static final byte[] w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;

    public us2(Executor executor, ArrayList arrayList, ArrayList arrayList2, rs2 rs2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        d84 d84Var = new d84(executor);
        this.e = d84Var;
        this.h = rs2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(cs2.c(d84Var, d84.class, tob.class, k89.class));
        arrayList3.add(cs2.c(this, us2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            cs2 cs2Var = (cs2) obj;
            if (cs2Var != null) {
                arrayList3.add(cs2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((f79) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((rs2) this.h).b(componentRegistrar));
                        it.remove();
                    }
                } catch (fz5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((cs2) it2.next()).b.toArray();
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
                tjh.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                tjh.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                cs2 cs2Var2 = (cs2) obj4;
                ((HashMap) this.a).put(cs2Var2, new h96(new ts2(this, cs2Var2, (byte) 0)));
            }
            arrayList5.addAll(r(arrayList3));
            arrayList5.addAll(s());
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
            c((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, pf1 pf1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) pf1Var.f(i2);
        }
        return bArr;
    }

    public static int[] g() {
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

    public static int[] j() {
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
        pf1 pf1Var = new pf1(bArr.length, bArr);
        int i12 = i2;
        int i13 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (pf1Var.b() != 0) {
            int i14 = 8;
            int f5 = pf1Var.f(8);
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
                            int f6 = pf1Var.f(2);
                            if (f6 != 0) {
                                z = z4;
                                b = f6;
                                i4 = 1;
                            } else {
                                if (pf1Var.e()) {
                                    f = pf1Var.f(3) + 3;
                                    z = z4;
                                    f2 = pf1Var.f(2);
                                } else {
                                    if (pf1Var.e()) {
                                        z = z4;
                                        i4 = 1;
                                    } else {
                                        int f7 = pf1Var.f(2);
                                        if (f7 != 0) {
                                            if (f7 != 1) {
                                                if (f7 != 2) {
                                                    if (f7 != 3) {
                                                        z = z4;
                                                    } else {
                                                        f = pf1Var.f(8) + 29;
                                                        f2 = pf1Var.f(2);
                                                        z = z4;
                                                    }
                                                } else {
                                                    i4 = pf1Var.f(4) + 12;
                                                    b = pf1Var.f(2);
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
                                pf1Var.c();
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
                            int f8 = pf1Var.f(i17);
                            if (f8 != 0) {
                                z2 = z5;
                                i7 = f8;
                                i6 = 1;
                            } else if (!pf1Var.e()) {
                                int f9 = pf1Var.f(i15);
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
                                if (!pf1Var.e()) {
                                    i6 = pf1Var.f(i16) + 4;
                                    i7 = pf1Var.f(i17);
                                } else {
                                    int f10 = pf1Var.f(i16);
                                    if (f10 != 0) {
                                        if (f10 != 1) {
                                            if (f10 != i16) {
                                                if (f10 != i15) {
                                                    z2 = z5;
                                                    i6 = 0;
                                                } else {
                                                    i6 = pf1Var.f(i14) + 25;
                                                    f3 = pf1Var.f(i17);
                                                }
                                            } else {
                                                i6 = pf1Var.f(i17) + 9;
                                                f3 = pf1Var.f(i17);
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
                                pf1Var.c();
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
                            int f11 = pf1Var.f(8);
                            if (f11 != 0) {
                                z3 = z6;
                                f4 = 1;
                            } else if (!pf1Var.e()) {
                                int f12 = pf1Var.f(7);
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
                                f4 = pf1Var.f(7);
                                f11 = pf1Var.f(8);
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
                                bArr7 = a(4, 4, pf1Var);
                                continue;
                            case 33:
                                bArr5 = a(4, 8, pf1Var);
                                continue;
                            case 34:
                                bArr6 = a(16, 8, pf1Var);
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

    public static wv3 n(pf1 pf1Var, int i) {
        int[] iArr;
        int f;
        int i2;
        int f2;
        int f3;
        int i3;
        int i4 = 8;
        int f4 = pf1Var.f(8);
        pf1Var.n(8);
        int i5 = 2;
        int i6 = i - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] g = g();
        int[] j = j();
        while (i6 > 0) {
            int f5 = pf1Var.f(i4);
            int f6 = pf1Var.f(i4);
            if ((f6 & 128) != 0) {
                iArr = iArr2;
            } else if ((f6 & 64) != 0) {
                iArr = g;
            } else {
                iArr = j;
            }
            if ((f6 & 1) != 0) {
                f3 = pf1Var.f(i4);
                i3 = pf1Var.f(i4);
                f = pf1Var.f(i4);
                f2 = pf1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f7 = pf1Var.f(4) << 4;
                f = pf1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = pf1Var.f(i5) << 6;
                f3 = pf1Var.f(6) << i5;
                i3 = f7;
            }
            if (f3 == 0) {
                i3 = i7;
                f = i3;
                f2 = 255;
            }
            double d = f3;
            double d2 = i3 - 128;
            double d3 = f - 128;
            iArr[f5] = k((byte) (255 - (f2 & 255)), lbf.j((int) ((1.402d * d2) + d), 0, 255), lbf.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), lbf.j((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            j = j;
            i4 = 8;
            i5 = 2;
        }
        return new wv3(f4, iArr2, g, j);
    }

    public static yv3 o(pf1 pf1Var) {
        byte[] bArr;
        int f = pf1Var.f(16);
        pf1Var.n(4);
        int f2 = pf1Var.f(2);
        boolean e = pf1Var.e();
        pf1Var.n(1);
        byte[] bArr2 = lbf.b;
        if (f2 == 1) {
            pf1Var.n(pf1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = pf1Var.f(16);
            int f4 = pf1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                pf1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                pf1Var.i(f4, bArr);
                return new yv3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new yv3(f, e, bArr2, bArr);
    }

    public static void t(FrameLayout frameLayout) {
        v75 v75Var = v75.e;
        Context context = frameLayout.getContext();
        int c = v75Var.c(context, w75.a);
        String b = t8g.b(context, c);
        String c2 = t8g.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = v75Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new tf3(context, a));
        }
    }

    @Override
    public final Object b(Class cls) {
        return i(sa9.a(cls));
    }

    public final void c(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            f79 f79Var = (f79) entry.getValue();
            byte b = ((cs2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                f79Var.get();
            }
        }
        d84 d84Var = (d84) this.e;
        synchronized (d84Var) {
            arrayDeque = d84Var.b;
            if (arrayDeque != null) {
                d84Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw zt6.l(it);
            }
        }
    }

    @Override
    public final Set d(sa9 sa9Var) {
        f79 f79Var;
        synchronized (this) {
            f79Var = (j96) ((HashMap) this.c).get(sa9Var);
            if (f79Var == null) {
                f79Var = n;
            }
        }
        return (Set) f79Var.get();
    }

    @Override
    public final f79 e(Class cls) {
        return h(sa9.a(cls));
    }

    @Override
    public final m48 f(sa9 sa9Var) {
        f79 h = h(sa9Var);
        if (h == null) {
            return new m48(m48.c, m48.d);
        }
        if (h instanceof m48) {
            return (m48) h;
        }
        return new m48(null, h);
    }

    @Override
    public final Object mo6get() {
        Object obj = new Object();
        yji yjiVar = new yji((byte) 29);
        ?? obj2 = new Object();
        obj2.a = (Context) ((t9) this.a).a;
        obj2.b = (pn7) ((e79) this.b).mo6get();
        obj2.c = (a2a) ((e79) this.c).mo6get();
        obj2.d = (cl2) ((cc7) this.d).mo6get();
        obj2.e = (Executor) ((e79) this.e).mo6get();
        obj2.f = (a2a) ((e79) this.f).mo6get();
        obj2.g = obj;
        obj2.h = yjiVar;
        obj2.i = (a2a) ((e79) this.h).mo6get();
        return obj2;
    }

    @Override
    public final synchronized f79 h(sa9 sa9Var) {
        xyh.a(sa9Var, "Null interface requested.");
        return (f79) ((HashMap) this.b).get(sa9Var);
    }

    @Override
    public final Object i(sa9 sa9Var) {
        f79 h = h(sa9Var);
        if (h == null) {
            return null;
        }
        return h.get();
    }

    @Override
    public final void k0(byte[] bArr, int i, int i2, epb epbVar, ov2 ov2Var) {
        n63 n63Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        aw3 aw3Var;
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
        aw3 aw3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        us2 us2Var = this;
        pf1 pf1Var = new pf1(i + i2, bArr);
        pf1Var.l(i);
        Paint paint4 = (Paint) us2Var.b;
        Canvas canvas = (Canvas) us2Var.c;
        cw3 cw3Var = (cw3) us2Var.f;
        SparseArray sparseArray4 = cw3Var.f;
        SparseArray sparseArray5 = cw3Var.g;
        int i17 = cw3Var.b;
        SparseArray sparseArray6 = cw3Var.c;
        SparseArray sparseArray7 = cw3Var.d;
        SparseArray sparseArray8 = cw3Var.e;
        int i18 = cw3Var.a;
        while (pf1Var.b() >= 48 && pf1Var.f(8) == 15) {
            int f = pf1Var.f(8);
            int f2 = pf1Var.f(16);
            int f3 = pf1Var.f(16);
            int d = pf1Var.d() + f3;
            if ((f3 << 3) > pf1Var.b()) {
                tgg.g("DvbParser", "Data field length exceeds limit");
                pf1Var.n(pf1Var.b());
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
                            m01 m01Var = cw3Var.i;
                            int i19 = 8;
                            pf1Var.f(8);
                            int f4 = pf1Var.f(4);
                            int f5 = pf1Var.f(2);
                            pf1Var.n(2);
                            int i20 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i20 > 0) {
                                int f6 = pf1Var.f(i19);
                                pf1Var.n(i19);
                                sparseArray9.put(f6, new zv3(pf1Var.f(16), pf1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            m01 m01Var2 = new m01(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                cw3Var.i = m01Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (m01Var != null && m01Var.b != f4) {
                                cw3Var.i = m01Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        m01 m01Var3 = cw3Var.i;
                        if (f2 == i18 && m01Var3 != null) {
                            int f7 = pf1Var.f(8);
                            pf1Var.n(4);
                            boolean e = pf1Var.e();
                            pf1Var.n(3);
                            int f8 = pf1Var.f(16);
                            int f9 = pf1Var.f(16);
                            pf1Var.f(3);
                            int f10 = pf1Var.f(3);
                            int i21 = 2;
                            pf1Var.n(2);
                            int f11 = pf1Var.f(8);
                            int f12 = pf1Var.f(8);
                            int f13 = pf1Var.f(4);
                            int f14 = pf1Var.f(2);
                            pf1Var.n(2);
                            int i22 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i22 > 0) {
                                int i23 = i17;
                                int i24 = i22;
                                int f15 = pf1Var.f(16);
                                int f16 = pf1Var.f(i21);
                                pf1Var.f(i21);
                                Paint paint5 = paint4;
                                int f17 = pf1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                pf1Var.n(4);
                                int f18 = pf1Var.f(12);
                                int i25 = i24 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    pf1Var.f(8);
                                    pf1Var.f(8);
                                    i25 = i24 - 8;
                                }
                                sparseArray10.put(f15, new bw3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            aw3 aw3Var3 = new aw3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (m01Var3.c == 0 && (aw3Var2 = (aw3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = aw3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    aw3Var3.j.put(sparseArray12.keyAt(i26), (bw3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(aw3Var3.a, aw3Var3);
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
                            wv3 n2 = n(pf1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i17) {
                            wv3 n3 = n(pf1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            yv3 o = o(pf1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i17) {
                            yv3 o2 = o(pf1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 20:
                        if (f2 == i18) {
                            pf1Var.n(4);
                            boolean e2 = pf1Var.e();
                            pf1Var.n(3);
                            int f19 = pf1Var.f(16);
                            int f20 = pf1Var.f(16);
                            if (e2) {
                                int f21 = pf1Var.f(16);
                                int f22 = pf1Var.f(16);
                                int f23 = pf1Var.f(16);
                                i13 = f22;
                                i14 = pf1Var.f(16);
                                i16 = f23;
                                i15 = f21;
                            } else {
                                i13 = f19;
                                i14 = f20;
                                i15 = 0;
                                i16 = 0;
                            }
                            cw3Var.h = new xv3(f19, f20, i15, i13, i16, i14);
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
                pf1Var.o(d - pf1Var.d());
            }
            i18 = i12;
            i17 = i11;
            paint4 = paint3;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint6 = paint4;
        m01 m01Var4 = cw3Var.i;
        if (m01Var4 == null) {
            yr4 yr4Var = fv5.b;
            n63Var = new n63(-9223372036854775807L, -9223372036854775807L, gj9.e);
        } else {
            xv3 xv3Var = cw3Var.h;
            if (xv3Var == null) {
                xv3Var = (xv3) us2Var.d;
            }
            int i27 = xv3Var.b;
            int i28 = xv3Var.a;
            Bitmap bitmap = (Bitmap) us2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) us2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                us2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) m01Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                zv3 zv3Var = (zv3) sparseArray14.valueAt(i29);
                aw3 aw3Var4 = (aw3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = zv3Var.a + xv3Var.c;
                int i31 = zv3Var.b + xv3Var.e;
                int i32 = aw3Var4.c;
                int i33 = aw3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = aw3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, xv3Var.d), Math.min(i38, xv3Var.f));
                wv3 wv3Var = (wv3) sparseArray7.get(i33);
                if (wv3Var == null && (wv3Var = (wv3) sparseArray4.get(i33)) == null) {
                    wv3Var = (wv3) us2Var.e;
                }
                int[] iArr3 = wv3Var.b;
                int[] iArr4 = wv3Var.c;
                int[] iArr5 = wv3Var.d;
                xv3 xv3Var2 = xv3Var;
                SparseArray sparseArray17 = aw3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    bw3 bw3Var = (bw3) sparseArray17.valueAt(i40);
                    yv3 yv3Var = (yv3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (yv3Var == null) {
                        yv3Var = (yv3) sparseArray20.get(keyAt);
                    }
                    yv3 yv3Var2 = yv3Var;
                    if (yv3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (yv3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) us2Var.a;
                        }
                        Paint paint7 = paint2;
                        aw3 aw3Var5 = aw3Var4;
                        int i42 = aw3Var5.e;
                        int i43 = bw3Var.a + i30;
                        int i44 = bw3Var.b + i31;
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
                        aw3Var = aw3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        m(yv3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        m(yv3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        aw3Var = aw3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    us2Var = this;
                    i30 = i8;
                    i31 = i7;
                    aw3Var4 = aw3Var;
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
                aw3 aw3Var6 = aw3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (aw3Var6.b) {
                    int i49 = aw3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[aw3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[aw3Var6.h];
                    } else {
                        i5 = iArr3[aw3Var6.i];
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
                arrayList.add(new k63(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                us2Var = this;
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
                xv3Var = xv3Var2;
            }
            n63Var = new n63(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ov2Var.accept(n63Var);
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
        c(hashMap, z);
    }

    @Override
    public final int m0() {
        return 2;
    }

    public final void p() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (cs2 cs2Var : ((HashMap) this.a).keySet()) {
            for (ci3 ci3Var : cs2Var.c) {
                if (ci3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                sa9 sa9Var = ci3Var.a;
                if (z && !hashMap2.containsKey(sa9Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(sa9Var, obj);
                } else if (hashMap.containsKey(sa9Var)) {
                    continue;
                } else {
                    byte b = ci3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(sa9Var, new m48(m48.c, m48.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + cs2Var + ": " + sa9Var);
                    }
                }
            }
        }
    }

    @Override
    public final vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    public final ArrayList r(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cs2 cs2Var = (cs2) obj;
            if (!cs2Var.e) {
                f79 f79Var = (f79) ((HashMap) this.a).get(cs2Var);
                for (sa9 sa9Var : cs2Var.b) {
                    if (!hashMap.containsKey(sa9Var)) {
                        hashMap.put(sa9Var, f79Var);
                    } else {
                        arrayList2.add(new ac2((m48) ((f79) hashMap.get(sa9Var)), f79Var, (byte) 23));
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override
    public final void reset() {
        cw3 cw3Var = (cw3) this.f;
        cw3Var.c.clear();
        cw3Var.d.clear();
        cw3Var.e.clear();
        cw3Var.f.clear();
        cw3Var.g.clear();
        cw3Var.h = null;
        cw3Var.i = null;
    }

    public final ArrayList s() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            cs2 cs2Var = (cs2) entry.getKey();
            if (cs2Var.e) {
                f79 f79Var = (f79) entry.getValue();
                for (sa9 sa9Var : cs2Var.b) {
                    if (!hashMap2.containsKey(sa9Var)) {
                        hashMap2.put(sa9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(sa9Var)).add(f79Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((sa9) entry2.getKey(), obj);
            } else {
                j96 j96Var = (j96) hashMap.get(entry2.getKey());
                for (f79 f79Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new ac2(j96Var, f79Var2, (byte) 24));
                }
            }
        }
        return arrayList;
    }

    public final void u(h8g h8gVar) {
        if (((sbg) this.a) != null) {
            h8gVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(h8gVar);
        ovf ovfVar = (ovf) this.c;
        this.f = ovfVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (ovfVar != null && ((sbg) this.a) == null) {
            try {
                synchronized (vs6.class) {
                    vs6.a(context);
                }
                e2i a0 = y7i.a(context).a0(new u08(context));
                if (a0 != null) {
                    ((ovf) this.f).b(new sbg((p8a) this.d, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((sbg) this.a).a((m85) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                i3g.k(e);
            } catch (o85 unused) {
            }
        }
    }

    public us2(t9 t9Var, e79 e79Var, e79 e79Var2, cc7 cc7Var, e79 e79Var3, e79 e79Var4, e79 e79Var5) {
        this.a = t9Var;
        this.b = e79Var;
        this.c = e79Var2;
        this.d = cc7Var;
        this.e = e79Var3;
        this.f = e79Var4;
        this.h = e79Var5;
    }

    public us2(p8a p8aVar, Context context) {
        this.c = new ovf(this, (byte) 2);
        this.h = new ArrayList();
        this.d = p8aVar;
        this.e = context;
    }

    public us2(List list) {
        r88 r88Var = new r88((byte[]) list.get(0));
        int H = r88Var.H();
        int H2 = r88Var.H();
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.c = new Canvas();
        this.d = new xv3(719, 575, 0, 719, 0, 575);
        this.e = new wv3(0, new int[]{0, -1, -16777216, -8421505}, g(), j());
        this.f = new cw3(H, H2);
    }

    public us2(Context context, ule uleVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(nm.o());
        Drawable mutate = context.getDrawable(2131232580).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231192).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(yle.u0(yle.ui, uleVar));
    }
}
