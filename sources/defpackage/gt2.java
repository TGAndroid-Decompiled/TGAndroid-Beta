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
public final class gt2 implements zs2, frb, w79 {
    public static final et2 n = new et2((byte) 0);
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

    public gt2(Executor executor, ArrayList arrayList, ArrayList arrayList2, dt2 dt2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        t74 t74Var = new t74(executor);
        this.e = t74Var;
        this.h = dt2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(os2.c(t74Var, t74.class, tqb.class, e99.class));
        arrayList3.add(os2.c(this, gt2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            os2 os2Var = (os2) obj;
            if (os2Var != null) {
                arrayList3.add(os2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((x79) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((dt2) this.h).e(componentRegistrar));
                        it.remove();
                    }
                } catch (az5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((os2) it2.next()).b.toArray();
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
                xue.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                xue.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                os2 os2Var2 = (os2) obj4;
                ((HashMap) this.a).put(os2Var2, new m96(new ft2(this, os2Var2, (byte) 0)));
            }
            arrayList5.addAll(t(arrayList3));
            arrayList5.addAll(u());
            s();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f).get();
        if (bool != null) {
            e((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, jf1 jf1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) jf1Var.f(i2);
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
                iArr[i6] = l(255, i3, i4, i5);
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
                iArr[i6] = l(255, i, i2, i7);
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
                iArr[i19] = l(63, i17, i18, i20);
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
                                iArr[i19] = l(255, i25, i26, i24 + i23);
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
                            iArr[i19] = l(255, i28, i30, i31 + i23);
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
                        iArr[i19] = l(127, i32, i33, i23 + i22);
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
                    iArr[i19] = l(255, i34, i35, i23 + i22);
                }
            }
        }
        return iArr;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void p(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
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
        jf1 jf1Var = new jf1(bArr.length, bArr);
        int i12 = i2;
        int i13 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (jf1Var.b() != 0) {
            int i14 = 8;
            int f5 = jf1Var.f(8);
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
                            int f6 = jf1Var.f(2);
                            if (f6 != 0) {
                                z = z4;
                                b = f6;
                                i4 = 1;
                            } else {
                                if (jf1Var.e()) {
                                    f = jf1Var.f(3) + 3;
                                    z = z4;
                                    f2 = jf1Var.f(2);
                                } else {
                                    if (jf1Var.e()) {
                                        z = z4;
                                        i4 = 1;
                                    } else {
                                        int f7 = jf1Var.f(2);
                                        if (f7 != 0) {
                                            if (f7 != 1) {
                                                if (f7 != 2) {
                                                    if (f7 != 3) {
                                                        z = z4;
                                                    } else {
                                                        f = jf1Var.f(8) + 29;
                                                        f2 = jf1Var.f(2);
                                                        z = z4;
                                                    }
                                                } else {
                                                    i4 = jf1Var.f(4) + 12;
                                                    b = jf1Var.f(2);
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
                                jf1Var.c();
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
                            int f8 = jf1Var.f(i17);
                            if (f8 != 0) {
                                z2 = z5;
                                i7 = f8;
                                i6 = 1;
                            } else if (!jf1Var.e()) {
                                int f9 = jf1Var.f(i15);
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
                                if (!jf1Var.e()) {
                                    i6 = jf1Var.f(i16) + 4;
                                    i7 = jf1Var.f(i17);
                                } else {
                                    int f10 = jf1Var.f(i16);
                                    if (f10 != 0) {
                                        if (f10 != 1) {
                                            if (f10 != i16) {
                                                if (f10 != i15) {
                                                    z2 = z5;
                                                    i6 = 0;
                                                } else {
                                                    i6 = jf1Var.f(i14) + 25;
                                                    f3 = jf1Var.f(i17);
                                                }
                                            } else {
                                                i6 = jf1Var.f(i17) + 9;
                                                f3 = jf1Var.f(i17);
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
                                jf1Var.c();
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
                            int f11 = jf1Var.f(8);
                            if (f11 != 0) {
                                z3 = z6;
                                f4 = 1;
                            } else if (!jf1Var.e()) {
                                int f12 = jf1Var.f(7);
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
                                f4 = jf1Var.f(7);
                                f11 = jf1Var.f(8);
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
                                bArr7 = a(4, 4, jf1Var);
                                continue;
                            case 33:
                                bArr5 = a(4, 8, jf1Var);
                                continue;
                            case 34:
                                bArr6 = a(16, 8, jf1Var);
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

    public static iv3 q(jf1 jf1Var, int i) {
        int[] iArr;
        int f;
        int i2;
        int f2;
        int f3;
        int i3;
        int i4 = 8;
        int f4 = jf1Var.f(8);
        jf1Var.n(8);
        int i5 = 2;
        int i6 = i - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] f5 = f();
        int[] g = g();
        while (i6 > 0) {
            int f6 = jf1Var.f(i4);
            int f7 = jf1Var.f(i4);
            if ((f7 & 128) != 0) {
                iArr = iArr2;
            } else if ((f7 & 64) != 0) {
                iArr = f5;
            } else {
                iArr = g;
            }
            if ((f7 & 1) != 0) {
                f3 = jf1Var.f(i4);
                i3 = jf1Var.f(i4);
                f = jf1Var.f(i4);
                f2 = jf1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f8 = jf1Var.f(4) << 4;
                f = jf1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = jf1Var.f(i5) << 6;
                f3 = jf1Var.f(6) << i5;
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
            iArr[f6] = l((byte) (255 - (f2 & 255)), spc.i((int) ((1.402d * d2) + d), 0, 255), spc.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), spc.i((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            g = g;
            i4 = 8;
            i5 = 2;
        }
        return new iv3(f4, iArr2, f5, g);
    }

    public static kv3 r(jf1 jf1Var) {
        byte[] bArr;
        int f = jf1Var.f(16);
        jf1Var.n(4);
        int f2 = jf1Var.f(2);
        boolean e = jf1Var.e();
        jf1Var.n(1);
        byte[] bArr2 = spc.b;
        if (f2 == 1) {
            jf1Var.n(jf1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = jf1Var.f(16);
            int f4 = jf1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                jf1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                jf1Var.i(f4, bArr);
                return new kv3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new kv3(f, e, bArr2, bArr);
    }

    public static void v(FrameLayout frameLayout) {
        o65 o65Var = o65.e;
        Context context = frameLayout.getContext();
        int c = o65Var.c(context, p65.a);
        String b = tld.b(context, c);
        String c2 = tld.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = o65Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new qf3(context, a));
        }
    }

    @Override
    public final Object b(Class cls) {
        return j(kb9.a(cls));
    }

    @Override
    public final Set c(kb9 kb9Var) {
        x79 x79Var;
        synchronized (this) {
            x79Var = (o96) ((HashMap) this.c).get(kb9Var);
            if (x79Var == null) {
                x79Var = n;
            }
        }
        return (Set) x79Var.get();
    }

    @Override
    public final x79 d(Class cls) {
        return i(kb9.a(cls));
    }

    public final void e(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            x79 x79Var = (x79) entry.getValue();
            byte b = ((os2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                x79Var.get();
            }
        }
        t74 t74Var = (t74) this.e;
        synchronized (t74Var) {
            arrayDeque = t74Var.b;
            if (arrayDeque != null) {
                t74Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw j47.l(it);
            }
        }
    }

    @Override
    public final Object mo8get() {
        Object obj = new Object();
        klf klfVar = new klf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((lx5) this.a).a;
        obj2.b = (qn7) ((w79) this.b).mo8get();
        obj2.c = (w2a) ((w79) this.c).mo8get();
        obj2.d = (ue3) ((on9) this.d).mo8get();
        obj2.e = (Executor) ((w79) this.e).mo8get();
        obj2.f = (w2a) ((w79) this.f).mo8get();
        obj2.g = obj;
        obj2.h = klfVar;
        obj2.i = (w2a) ((w79) this.h).mo8get();
        return obj2;
    }

    @Override
    public final d48 h(kb9 kb9Var) {
        x79 i = i(kb9Var);
        if (i == null) {
            return new d48(d48.c, d48.d);
        }
        if (i instanceof d48) {
            return (d48) i;
        }
        return new d48(null, i);
    }

    @Override
    public final synchronized x79 i(kb9 kb9Var) {
        vaf.a(kb9Var, "Null interface requested.");
        return (x79) ((HashMap) this.b).get(kb9Var);
    }

    @Override
    public final Object j(kb9 kb9Var) {
        x79 i = i(kb9Var);
        if (i == null) {
            return null;
        }
        return i.get();
    }

    @Override
    public final vqb k(int i, int i2, byte[] bArr) {
        return nu9.c(this, bArr, i2);
    }

    public final void m(boolean z) {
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
        e(hashMap, z);
    }

    @Override
    public final void n(byte[] bArr, int i, int i2, erb erbVar, cw2 cw2Var) {
        f73 f73Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        mv3 mv3Var;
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
        mv3 mv3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        gt2 gt2Var = this;
        jf1 jf1Var = new jf1(i + i2, bArr);
        jf1Var.l(i);
        Paint paint4 = (Paint) gt2Var.b;
        Canvas canvas = (Canvas) gt2Var.c;
        ov3 ov3Var = (ov3) gt2Var.f;
        SparseArray sparseArray4 = ov3Var.f;
        SparseArray sparseArray5 = ov3Var.g;
        int i17 = ov3Var.b;
        SparseArray sparseArray6 = ov3Var.c;
        SparseArray sparseArray7 = ov3Var.d;
        SparseArray sparseArray8 = ov3Var.e;
        int i18 = ov3Var.a;
        while (jf1Var.b() >= 48 && jf1Var.f(8) == 15) {
            int f = jf1Var.f(8);
            int f2 = jf1Var.f(16);
            int f3 = jf1Var.f(16);
            int d = jf1Var.d() + f3;
            if ((f3 << 3) > jf1Var.b()) {
                rtd.f("DvbParser", "Data field length exceeds limit");
                jf1Var.n(jf1Var.b());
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
                            b01 b01Var = ov3Var.i;
                            int i19 = 8;
                            jf1Var.f(8);
                            int f4 = jf1Var.f(4);
                            int f5 = jf1Var.f(2);
                            jf1Var.n(2);
                            int i20 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i20 > 0) {
                                int f6 = jf1Var.f(i19);
                                jf1Var.n(i19);
                                sparseArray9.put(f6, new lv3(jf1Var.f(16), jf1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            b01 b01Var2 = new b01(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ov3Var.i = b01Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (b01Var != null && b01Var.b != f4) {
                                ov3Var.i = b01Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        b01 b01Var3 = ov3Var.i;
                        if (f2 == i18 && b01Var3 != null) {
                            int f7 = jf1Var.f(8);
                            jf1Var.n(4);
                            boolean e = jf1Var.e();
                            jf1Var.n(3);
                            int f8 = jf1Var.f(16);
                            int f9 = jf1Var.f(16);
                            jf1Var.f(3);
                            int f10 = jf1Var.f(3);
                            int i21 = 2;
                            jf1Var.n(2);
                            int f11 = jf1Var.f(8);
                            int f12 = jf1Var.f(8);
                            int f13 = jf1Var.f(4);
                            int f14 = jf1Var.f(2);
                            jf1Var.n(2);
                            int i22 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i22 > 0) {
                                int i23 = i17;
                                int i24 = i22;
                                int f15 = jf1Var.f(16);
                                int f16 = jf1Var.f(i21);
                                jf1Var.f(i21);
                                Paint paint5 = paint4;
                                int f17 = jf1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                jf1Var.n(4);
                                int f18 = jf1Var.f(12);
                                int i25 = i24 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    jf1Var.f(8);
                                    jf1Var.f(8);
                                    i25 = i24 - 8;
                                }
                                sparseArray10.put(f15, new nv3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            mv3 mv3Var3 = new mv3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (b01Var3.c == 0 && (mv3Var2 = (mv3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = mv3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    mv3Var3.j.put(sparseArray12.keyAt(i26), (nv3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(mv3Var3.a, mv3Var3);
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
                            iv3 q = q(jf1Var, f3);
                            sparseArray7.put(q.a, q);
                        } else if (f2 == i17) {
                            iv3 q2 = q(jf1Var, f3);
                            sparseArray4.put(q2.a, q2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            kv3 r2 = r(jf1Var);
                            sparseArray8.put(r2.a, r2);
                        } else if (f2 == i17) {
                            kv3 r3 = r(jf1Var);
                            sparseArray5.put(r3.a, r3);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 20:
                        if (f2 == i18) {
                            jf1Var.n(4);
                            boolean e2 = jf1Var.e();
                            jf1Var.n(3);
                            int f19 = jf1Var.f(16);
                            int f20 = jf1Var.f(16);
                            if (e2) {
                                int f21 = jf1Var.f(16);
                                int f22 = jf1Var.f(16);
                                int f23 = jf1Var.f(16);
                                i13 = f22;
                                i14 = jf1Var.f(16);
                                i16 = f23;
                                i15 = f21;
                            } else {
                                i13 = f19;
                                i14 = f20;
                                i15 = 0;
                                i16 = 0;
                            }
                            ov3Var.h = new jv3(f19, f20, i15, i13, i16, i14);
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
                jf1Var.o(d - jf1Var.d());
            }
            i18 = i12;
            i17 = i11;
            paint4 = paint3;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint6 = paint4;
        b01 b01Var4 = ov3Var.i;
        if (b01Var4 == null) {
            jv5 jv5Var = lv5.b;
            f73Var = new f73(-9223372036854775807L, -9223372036854775807L, gk9.e);
        } else {
            jv3 jv3Var = ov3Var.h;
            if (jv3Var == null) {
                jv3Var = (jv3) gt2Var.d;
            }
            int i27 = jv3Var.b;
            int i28 = jv3Var.a;
            Bitmap bitmap = (Bitmap) gt2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) gt2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                gt2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) b01Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                lv3 lv3Var = (lv3) sparseArray14.valueAt(i29);
                mv3 mv3Var4 = (mv3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = lv3Var.a + jv3Var.c;
                int i31 = lv3Var.b + jv3Var.e;
                int i32 = mv3Var4.c;
                int i33 = mv3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = mv3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, jv3Var.d), Math.min(i38, jv3Var.f));
                iv3 iv3Var = (iv3) sparseArray7.get(i33);
                if (iv3Var == null && (iv3Var = (iv3) sparseArray4.get(i33)) == null) {
                    iv3Var = (iv3) gt2Var.e;
                }
                int[] iArr3 = iv3Var.b;
                int[] iArr4 = iv3Var.c;
                int[] iArr5 = iv3Var.d;
                jv3 jv3Var2 = jv3Var;
                SparseArray sparseArray17 = mv3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    nv3 nv3Var = (nv3) sparseArray17.valueAt(i40);
                    kv3 kv3Var = (kv3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (kv3Var == null) {
                        kv3Var = (kv3) sparseArray20.get(keyAt);
                    }
                    kv3 kv3Var2 = kv3Var;
                    if (kv3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (kv3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) gt2Var.a;
                        }
                        Paint paint7 = paint2;
                        mv3 mv3Var5 = mv3Var4;
                        int i42 = mv3Var5.e;
                        int i43 = nv3Var.a + i30;
                        int i44 = nv3Var.b + i31;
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
                        mv3Var = mv3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        p(kv3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        p(kv3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        mv3Var = mv3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    gt2Var = this;
                    i30 = i8;
                    i31 = i7;
                    mv3Var4 = mv3Var;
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
                mv3 mv3Var6 = mv3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (mv3Var6.b) {
                    int i49 = mv3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[mv3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[mv3Var6.h];
                    } else {
                        i5 = iArr3[mv3Var6.i];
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
                arrayList.add(new c73(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                gt2Var = this;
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
                jv3Var = jv3Var2;
            }
            f73Var = new f73(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        cw2Var.accept(f73Var);
    }

    @Override
    public final int o() {
        return 2;
    }

    @Override
    public final void reset() {
        ov3 ov3Var = (ov3) this.f;
        ov3Var.c.clear();
        ov3Var.d.clear();
        ov3Var.e.clear();
        ov3Var.f.clear();
        ov3Var.g.clear();
        ov3Var.h = null;
        ov3Var.i = null;
    }

    public final void s() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (os2 os2Var : ((HashMap) this.a).keySet()) {
            for (ih3 ih3Var : os2Var.c) {
                if (ih3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                kb9 kb9Var = ih3Var.a;
                if (z && !hashMap2.containsKey(kb9Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(kb9Var, obj);
                } else if (hashMap.containsKey(kb9Var)) {
                    continue;
                } else {
                    byte b = ih3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(kb9Var, new d48(d48.c, d48.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + os2Var + ": " + kb9Var);
                    }
                }
            }
        }
    }

    public final ArrayList t(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            os2 os2Var = (os2) obj;
            if (!os2Var.e) {
                x79 x79Var = (x79) ((HashMap) this.a).get(os2Var);
                for (kb9 kb9Var : os2Var.b) {
                    if (!hashMap.containsKey(kb9Var)) {
                        hashMap.put(kb9Var, x79Var);
                    } else {
                        arrayList2.add(new jc2((d48) ((x79) hashMap.get(kb9Var)), x79Var, (byte) 21));
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList u() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            os2 os2Var = (os2) entry.getKey();
            if (os2Var.e) {
                x79 x79Var = (x79) entry.getValue();
                for (kb9 kb9Var : os2Var.b) {
                    if (!hashMap2.containsKey(kb9Var)) {
                        hashMap2.put(kb9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(kb9Var)).add(x79Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((kb9) entry2.getKey(), obj);
            } else {
                o96 o96Var = (o96) hashMap.get(entry2.getKey());
                for (x79 x79Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new jc2(o96Var, x79Var2, (byte) 22));
                }
            }
        }
        return arrayList;
    }

    public final void w(hld hldVar) {
        if (((on9) this.a) != null) {
            hldVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(hldVar);
        k59 k59Var = (k59) this.c;
        this.f = k59Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (k59Var != null && ((on9) this.a) == null) {
            try {
                synchronized (rs6.class) {
                    rs6.f(context);
                }
                mff a0 = gkf.a(context).a0(new o08(context));
                if (a0 != null) {
                    ((k59) this.f).q(new on9((k9a) this.d, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((on9) this.a).C((f75) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                hed.g(e);
            } catch (h75 unused) {
            }
        }
    }

    public gt2(lx5 lx5Var, w79 w79Var, w79 w79Var2, on9 on9Var, w79 w79Var3, w79 w79Var4, w79 w79Var5) {
        this.a = lx5Var;
        this.b = w79Var;
        this.c = w79Var2;
        this.d = on9Var;
        this.e = w79Var3;
        this.f = w79Var4;
        this.h = w79Var5;
    }

    public gt2(k9a k9aVar, Context context) {
        this.c = new k59(this, (byte) 23);
        this.h = new ArrayList();
        this.d = k9aVar;
        this.e = context;
    }

    public gt2(List list) {
        m88 m88Var = new m88((byte[]) list.get(0));
        int H = m88Var.H();
        int H2 = m88Var.H();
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
        this.d = new jv3(719, 575, 0, 719, 0, 575);
        this.e = new iv3(0, new int[]{0, -1, -16777216, -8421505}, f(), g());
        this.f = new ov3(H, H2);
    }

    public gt2(Context context, k0c k0cVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(bm.o());
        Drawable mutate = context.getDrawable(2131232579).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231191).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(p0c.u0(p0c.ui, k0cVar));
    }
}
