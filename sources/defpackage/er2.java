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
public final class er2 implements xq2, uhb, w19 {
    public static final cr2 n = new cr2((byte) 0);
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

    public er2(Executor executor, ArrayList arrayList, ArrayList arrayList2, br2 br2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        c64 c64Var = new c64(executor);
        this.e = c64Var;
        this.h = br2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(mq2.c(c64Var, c64.class, ihb.class, b39.class));
        arrayList3.add(mq2.c(this, er2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            mq2 mq2Var = (mq2) obj;
            if (mq2Var != null) {
                arrayList3.add(mq2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((x19) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((br2) this.h).a(componentRegistrar));
                        it.remove();
                    }
                } catch (tv5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((mq2) it2.next()).b.toArray();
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
                ash.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                ash.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                mq2 mq2Var2 = (mq2) obj4;
                ((HashMap) this.a).put(mq2Var2, new w56(new dr2(this, mq2Var2, (byte) 0)));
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
            e((HashMap) this.a, bool.booleanValue());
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
                iArr[i6] = i(255, i3, i4, i5);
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
                iArr[i6] = i(255, i, i2, i7);
            }
        }
        return iArr;
    }

    public static int[] h() {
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
                iArr[i19] = i(63, i17, i18, i20);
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
                                iArr[i19] = i(255, i25, i26, i24 + i23);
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
                            iArr[i19] = i(255, i28, i30, i31 + i23);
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
                        iArr[i19] = i(127, i32, i33, i23 + i22);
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
                    iArr[i19] = i(255, i34, i35, i23 + i22);
                }
            }
        }
        return iArr;
    }

    public static int i(int i, int i2, int i3, int i4) {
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

    public static gu3 n(af1 af1Var, int i) {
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
        int[] h = h();
        while (i6 > 0) {
            int f6 = af1Var.f(i4);
            int f7 = af1Var.f(i4);
            if ((f7 & 128) != 0) {
                iArr = iArr2;
            } else if ((f7 & 64) != 0) {
                iArr = f5;
            } else {
                iArr = h;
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
            iArr[f6] = i((byte) (255 - (f2 & 255)), pjf.j((int) ((1.402d * d2) + d), 0, 255), pjf.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), pjf.j((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            h = h;
            i4 = 8;
            i5 = 2;
        }
        return new gu3(f4, iArr2, f5, h);
    }

    public static iu3 o(af1 af1Var) {
        byte[] bArr;
        int f = af1Var.f(16);
        af1Var.n(4);
        int f2 = af1Var.f(2);
        boolean e = af1Var.e();
        af1Var.n(1);
        byte[] bArr2 = pjf.b;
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
                return new iu3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new iu3(f, e, bArr2, bArr);
    }

    public static void s(FrameLayout frameLayout) {
        a55 a55Var = a55.e;
        Context context = frameLayout.getContext();
        int c = a55Var.c(context, b55.a);
        String b = kgg.b(context, c);
        String c2 = kgg.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = a55Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ce3(context, a));
        }
    }

    @Override
    public final void O0(byte[] bArr, int i, int i2, thb thbVar, zt2 zt2Var) {
        y43 y43Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        ku3 ku3Var;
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
        ku3 ku3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        er2 er2Var = this;
        af1 af1Var = new af1(i + i2, bArr);
        af1Var.l(i);
        Paint paint4 = (Paint) er2Var.b;
        Canvas canvas = (Canvas) er2Var.c;
        mu3 mu3Var = (mu3) er2Var.f;
        SparseArray sparseArray4 = mu3Var.f;
        SparseArray sparseArray5 = mu3Var.g;
        int i17 = mu3Var.b;
        SparseArray sparseArray6 = mu3Var.c;
        SparseArray sparseArray7 = mu3Var.d;
        SparseArray sparseArray8 = mu3Var.e;
        int i18 = mu3Var.a;
        while (af1Var.b() >= 48 && af1Var.f(8) == 15) {
            int f = af1Var.f(8);
            int f2 = af1Var.f(16);
            int f3 = af1Var.f(16);
            int d = af1Var.d() + f3;
            if ((f3 << 3) > af1Var.b()) {
                log.g("DvbParser", "Data field length exceeds limit");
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
                            b01 b01Var = mu3Var.i;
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
                                sparseArray9.put(f6, new ju3(af1Var.f(16), af1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            b01 b01Var2 = new b01(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                mu3Var.i = b01Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (b01Var != null && b01Var.b != f4) {
                                mu3Var.i = b01Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        b01 b01Var3 = mu3Var.i;
                        if (f2 == i18 && b01Var3 != null) {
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
                                sparseArray10.put(f15, new lu3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            ku3 ku3Var3 = new ku3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (b01Var3.c == 0 && (ku3Var2 = (ku3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = ku3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    ku3Var3.j.put(sparseArray12.keyAt(i26), (lu3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(ku3Var3.a, ku3Var3);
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
                            gu3 n2 = n(af1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i17) {
                            gu3 n3 = n(af1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            iu3 o = o(af1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i17) {
                            iu3 o2 = o(af1Var);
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
                            mu3Var.h = new hu3(f19, f20, i15, i13, i16, i14);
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
        b01 b01Var4 = mu3Var.i;
        if (b01Var4 == null) {
            mp4 mp4Var = vr5.b;
            y43Var = new y43(-9223372036854775807L, -9223372036854775807L, wd9.e);
        } else {
            hu3 hu3Var = mu3Var.h;
            if (hu3Var == null) {
                hu3Var = (hu3) er2Var.d;
            }
            int i27 = hu3Var.b;
            int i28 = hu3Var.a;
            Bitmap bitmap = (Bitmap) er2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) er2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                er2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) b01Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                ju3 ju3Var = (ju3) sparseArray14.valueAt(i29);
                ku3 ku3Var4 = (ku3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = ju3Var.a + hu3Var.c;
                int i31 = ju3Var.b + hu3Var.e;
                int i32 = ku3Var4.c;
                int i33 = ku3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = ku3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, hu3Var.d), Math.min(i38, hu3Var.f));
                gu3 gu3Var = (gu3) sparseArray7.get(i33);
                if (gu3Var == null && (gu3Var = (gu3) sparseArray4.get(i33)) == null) {
                    gu3Var = (gu3) er2Var.e;
                }
                int[] iArr3 = gu3Var.b;
                int[] iArr4 = gu3Var.c;
                int[] iArr5 = gu3Var.d;
                hu3 hu3Var2 = hu3Var;
                SparseArray sparseArray17 = ku3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    lu3 lu3Var = (lu3) sparseArray17.valueAt(i40);
                    iu3 iu3Var = (iu3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (iu3Var == null) {
                        iu3Var = (iu3) sparseArray20.get(keyAt);
                    }
                    iu3 iu3Var2 = iu3Var;
                    if (iu3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (iu3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) er2Var.a;
                        }
                        Paint paint7 = paint2;
                        ku3 ku3Var5 = ku3Var4;
                        int i42 = ku3Var5.e;
                        int i43 = lu3Var.a + i30;
                        int i44 = lu3Var.b + i31;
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
                        ku3Var = ku3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        m(iu3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        m(iu3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        ku3Var = ku3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    er2Var = this;
                    i30 = i8;
                    i31 = i7;
                    ku3Var4 = ku3Var;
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
                ku3 ku3Var6 = ku3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (ku3Var6.b) {
                    int i49 = ku3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[ku3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[ku3Var6.h];
                    } else {
                        i5 = iArr3[ku3Var6.i];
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
                arrayList.add(new v43(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                er2Var = this;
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
                hu3Var = hu3Var2;
            }
            y43Var = new y43(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        zt2Var.accept(y43Var);
    }

    @Override
    public final Object b(Class cls) {
        return l(k59.a(cls));
    }

    @Override
    public final int b1() {
        return 2;
    }

    @Override
    public final Set c(k59 k59Var) {
        x19 x19Var;
        synchronized (this) {
            x19Var = (y56) ((HashMap) this.c).get(k59Var);
            if (x19Var == null) {
                x19Var = n;
            }
        }
        return (Set) x19Var.get();
    }

    @Override
    public final x19 d(Class cls) {
        return j(k59.a(cls));
    }

    public final void e(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            x19 x19Var = (x19) entry.getValue();
            byte b = ((mq2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                x19Var.get();
            }
        }
        c64 c64Var = (c64) this.e;
        synchronized (c64Var) {
            arrayDeque = c64Var.b;
            if (arrayDeque != null) {
                c64Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw zo6.l(it);
            }
        }
    }

    @Override
    public final c08 g(k59 k59Var) {
        x19 j = j(k59Var);
        if (j == null) {
            return new c08(c08.c, c08.d);
        }
        if (j instanceof c08) {
            return (c08) j;
        }
        return new c08(null, j);
    }

    @Override
    public final khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override
    public final Object mo4get() {
        Object obj = new Object();
        Object obj2 = new Object();
        ?? obj3 = new Object();
        obj3.a = (Context) ((xt5) this.a).a;
        obj3.b = (jj7) ((w19) this.b).mo4get();
        obj3.c = (cw9) ((w19) this.c).mo4get();
        obj3.d = (oh2) ((c27) this.d).mo4get();
        obj3.e = (Executor) ((w19) this.e).mo4get();
        obj3.f = (cw9) ((w19) this.f).mo4get();
        obj3.g = obj;
        obj3.h = obj2;
        obj3.i = (cw9) ((w19) this.h).mo4get();
        return obj3;
    }

    @Override
    public final synchronized x19 j(k59 k59Var) {
        d7i.a(k59Var, "Null interface requested.");
        return (x19) ((HashMap) this.b).get(k59Var);
    }

    public final void k(boolean z) {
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
    public final Object l(k59 k59Var) {
        x19 j = j(k59Var);
        if (j == null) {
            return null;
        }
        return j.get();
    }

    public final void p() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (mq2 mq2Var : ((HashMap) this.a).keySet()) {
            for (kg3 kg3Var : mq2Var.c) {
                if (kg3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                k59 k59Var = kg3Var.a;
                if (z && !hashMap2.containsKey(k59Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(k59Var, obj);
                } else if (hashMap.containsKey(k59Var)) {
                    continue;
                } else {
                    byte b = kg3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(k59Var, new c08(c08.c, c08.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + mq2Var + ": " + k59Var);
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
            mq2 mq2Var = (mq2) obj;
            if (!mq2Var.e) {
                x19 x19Var = (x19) ((HashMap) this.a).get(mq2Var);
                for (k59 k59Var : mq2Var.b) {
                    if (!hashMap.containsKey(k59Var)) {
                        hashMap.put(k59Var, x19Var);
                    } else {
                        arrayList2.add(new sa2((c08) ((x19) hashMap.get(k59Var)), x19Var, (byte) 23));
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
            mq2 mq2Var = (mq2) entry.getKey();
            if (mq2Var.e) {
                x19 x19Var = (x19) entry.getValue();
                for (k59 k59Var : mq2Var.b) {
                    if (!hashMap2.containsKey(k59Var)) {
                        hashMap2.put(k59Var, new HashSet());
                    }
                    ((Set) hashMap2.get(k59Var)).add(x19Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((k59) entry2.getKey(), obj);
            } else {
                y56 y56Var = (y56) hashMap.get(entry2.getKey());
                for (x19 x19Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new sa2(y56Var, x19Var2, (byte) 24));
                }
            }
        }
        return arrayList;
    }

    @Override
    public final void reset() {
        mu3 mu3Var = (mu3) this.f;
        mu3Var.c.clear();
        mu3Var.d.clear();
        mu3Var.e.clear();
        mu3Var.f.clear();
        mu3Var.g.clear();
        mu3Var.h = null;
        mu3Var.i = null;
    }

    public final void t(xfg xfgVar) {
        if (((qqf) this.a) != null) {
            xfgVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(xfgVar);
        w6b w6bVar = (w6b) this.c;
        this.f = w6bVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (w6bVar != null && ((qqf) this.a) == null) {
            try {
                synchronized (ap6.class) {
                    ap6.a(context);
                }
                t9i a0 = shi.a(context).a0(new nw7(context));
                if (a0 != null) {
                    ((w6b) this.f).d(new qqf((o2a) this.d, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((qqf) this.a).a((r55) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                scg.j(e);
            } catch (t55 unused) {
            }
        }
    }

    public er2(xt5 xt5Var, w19 w19Var, w19 w19Var2, c27 c27Var, w19 w19Var3, w19 w19Var4, w19 w19Var5) {
        this.a = xt5Var;
        this.b = w19Var;
        this.c = w19Var2;
        this.d = c27Var;
        this.e = w19Var3;
        this.f = w19Var4;
        this.h = w19Var5;
    }

    public er2(o2a o2aVar, Context context) {
        this.c = new w6b(this, (byte) 10);
        this.h = new ArrayList();
        this.d = o2aVar;
        this.e = context;
    }

    public er2(List list) {
        h48 h48Var = new h48((byte[]) list.get(0));
        int H = h48Var.H();
        int H2 = h48Var.H();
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
        this.d = new hu3(719, 575, 0, 719, 0, 575);
        this.e = new gu3(0, new int[]{0, -1, -16777216, -8421505}, f(), h());
        this.f = new mu3(H, H2);
    }

    public er2(Context context, wue wueVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(pm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(pm.o());
        Drawable mutate = context.getDrawable(2131232580).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231192).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(ave.u0(ave.ui, wueVar));
    }
}
