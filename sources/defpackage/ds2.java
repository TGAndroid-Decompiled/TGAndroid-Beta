package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.RemoteException;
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
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
public final class ds2 implements wr2, shb, jz8 {
    public static final bs2 n = new bs2((byte) 0);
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

    public ds2(Executor executor, ArrayList arrayList, ArrayList arrayList2, as2 as2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        b64 b64Var = new b64(executor);
        this.e = b64Var;
        this.h = as2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(lr2.c(b64Var, b64.class, ghb.class, r09.class));
        arrayList3.add(lr2.c(this, ds2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            lr2 lr2Var = (lr2) obj;
            if (lr2Var != null) {
                arrayList3.add(lr2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((kz8) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((as2) this.h).f(componentRegistrar));
                        it.remove();
                    }
                } catch (xt5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((lr2) it2.next()).b.toArray();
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
                lje.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                lje.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                lr2 lr2Var2 = (lr2) obj4;
                ((HashMap) this.a).put(lr2Var2, new f46(new cs2(this, lr2Var2, (byte) 0)));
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
            h((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] b(int i, int i2, ze1 ze1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ze1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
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

    public static void o(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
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
                                bArr7 = b(4, 4, ze1Var);
                                continue;
                            case 33:
                                bArr5 = b(4, 8, ze1Var);
                                continue;
                            case 34:
                                bArr6 = b(16, 8, ze1Var);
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

    public static pt3 p(ze1 ze1Var, int i) {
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
        int[] i8 = i();
        int[] j = j();
        while (i6 > 0) {
            int f5 = ze1Var.f(i4);
            int f6 = ze1Var.f(i4);
            if ((f6 & 128) != 0) {
                iArr = iArr2;
            } else if ((f6 & 64) != 0) {
                iArr = i8;
            } else {
                iArr = j;
            }
            if ((f6 & 1) != 0) {
                f3 = ze1Var.f(i4);
                i3 = ze1Var.f(i4);
                f = ze1Var.f(i4);
                f2 = ze1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f7 = ze1Var.f(4) << 4;
                f = ze1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = ze1Var.f(i5) << 6;
                f3 = ze1Var.f(6) << i5;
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
            iArr[f5] = k((byte) (255 - (f2 & 255)), ifc.i((int) ((1.402d * d2) + d), 0, 255), ifc.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), ifc.i((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            j = j;
            i4 = 8;
            i5 = 2;
        }
        return new pt3(f4, iArr2, i8, j);
    }

    public static rt3 q(ze1 ze1Var) {
        byte[] bArr;
        int f = ze1Var.f(16);
        ze1Var.n(4);
        int f2 = ze1Var.f(2);
        boolean e = ze1Var.e();
        ze1Var.n(1);
        byte[] bArr2 = ifc.b;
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
                return new rt3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new rt3(f, e, bArr2, bArr);
    }

    public static void w(FrameLayout frameLayout) {
        a25 a25Var = a25.e;
        Context context = frameLayout.getContext();
        int c = a25Var.c(context, b25.a);
        String b = pad.b(context, c);
        String c2 = pad.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = a25Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ge3(context, a));
        }
    }

    @Override
    public final void J(byte[] bArr, int i, int i2, rhb rhbVar, tu2 tu2Var) {
        w53 w53Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        tt3 tt3Var;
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
        tt3 tt3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        ds2 ds2Var = this;
        ze1 ze1Var = new ze1(i + i2, bArr);
        ze1Var.l(i);
        Paint paint4 = (Paint) ds2Var.b;
        Canvas canvas = (Canvas) ds2Var.c;
        vt3 vt3Var = (vt3) ds2Var.f;
        SparseArray sparseArray4 = vt3Var.f;
        SparseArray sparseArray5 = vt3Var.g;
        int i17 = vt3Var.b;
        SparseArray sparseArray6 = vt3Var.c;
        SparseArray sparseArray7 = vt3Var.d;
        SparseArray sparseArray8 = vt3Var.e;
        int i18 = vt3Var.a;
        while (ze1Var.b() >= 48 && ze1Var.f(8) == 15) {
            int f = ze1Var.f(8);
            int f2 = ze1Var.f(16);
            int f3 = ze1Var.f(16);
            int d = ze1Var.d() + f3;
            if ((f3 << 3) > ze1Var.b()) {
                rid.f("DvbParser", "Data field length exceeds limit");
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
                            sk0 sk0Var = vt3Var.i;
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
                                sparseArray9.put(f6, new st3(ze1Var.f(16), ze1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            sk0 sk0Var2 = new sk0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                vt3Var.i = sk0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (sk0Var != null && sk0Var.b != f4) {
                                vt3Var.i = sk0Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        sk0 sk0Var3 = vt3Var.i;
                        if (f2 == i18 && sk0Var3 != null) {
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
                                sparseArray10.put(f15, new ut3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            tt3 tt3Var3 = new tt3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (sk0Var3.c == 0 && (tt3Var2 = (tt3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = tt3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    tt3Var3.j.put(sparseArray12.keyAt(i26), (ut3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(tt3Var3.a, tt3Var3);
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
                            pt3 p = p(ze1Var, f3);
                            sparseArray7.put(p.a, p);
                        } else if (f2 == i17) {
                            pt3 p2 = p(ze1Var, f3);
                            sparseArray4.put(p2.a, p2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            rt3 q = q(ze1Var);
                            sparseArray8.put(q.a, q);
                        } else if (f2 == i17) {
                            rt3 q2 = q(ze1Var);
                            sparseArray5.put(q2.a, q2);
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
                            vt3Var.h = new qt3(f19, f20, i15, i13, i16, i14);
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
        sk0 sk0Var4 = vt3Var.i;
        if (sk0Var4 == null) {
            iq5 iq5Var = kq5.b;
            w53Var = new w53(-9223372036854775807L, -9223372036854775807L, bc9.e);
        } else {
            qt3 qt3Var = vt3Var.h;
            if (qt3Var == null) {
                qt3Var = (qt3) ds2Var.d;
            }
            int i27 = qt3Var.b;
            int i28 = qt3Var.a;
            Bitmap bitmap = (Bitmap) ds2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) ds2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                ds2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) sk0Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                st3 st3Var = (st3) sparseArray14.valueAt(i29);
                tt3 tt3Var4 = (tt3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = st3Var.a + qt3Var.c;
                int i31 = st3Var.b + qt3Var.e;
                int i32 = tt3Var4.c;
                int i33 = tt3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = tt3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, qt3Var.d), Math.min(i38, qt3Var.f));
                pt3 pt3Var = (pt3) sparseArray7.get(i33);
                if (pt3Var == null && (pt3Var = (pt3) sparseArray4.get(i33)) == null) {
                    pt3Var = (pt3) ds2Var.e;
                }
                int[] iArr3 = pt3Var.b;
                int[] iArr4 = pt3Var.c;
                int[] iArr5 = pt3Var.d;
                qt3 qt3Var2 = qt3Var;
                SparseArray sparseArray17 = tt3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    ut3 ut3Var = (ut3) sparseArray17.valueAt(i40);
                    rt3 rt3Var = (rt3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (rt3Var == null) {
                        rt3Var = (rt3) sparseArray20.get(keyAt);
                    }
                    rt3 rt3Var2 = rt3Var;
                    if (rt3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (rt3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) ds2Var.a;
                        }
                        Paint paint7 = paint2;
                        tt3 tt3Var5 = tt3Var4;
                        int i42 = tt3Var5.e;
                        int i43 = ut3Var.a + i30;
                        int i44 = ut3Var.b + i31;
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
                        tt3Var = tt3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        o(rt3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        o(rt3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        tt3Var = tt3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    ds2Var = this;
                    i30 = i8;
                    i31 = i7;
                    tt3Var4 = tt3Var;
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
                tt3 tt3Var6 = tt3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (tt3Var6.b) {
                    int i49 = tt3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[tt3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[tt3Var6.h];
                    } else {
                        i5 = iArr3[tt3Var6.i];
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
                arrayList.add(new t53(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ds2Var = this;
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
                qt3Var = qt3Var2;
            }
            w53Var = new w53(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        tu2Var.accept(w53Var);
    }

    @Override
    public final int V() {
        return 2;
    }

    @Override
    public final Object a(Class cls) {
        return g(z29.a(cls));
    }

    @Override
    public final Set c(z29 z29Var) {
        kz8 kz8Var;
        synchronized (this) {
            kz8Var = (h46) ((HashMap) this.c).get(z29Var);
            if (kz8Var == null) {
                kz8Var = n;
            }
        }
        return (Set) kz8Var.get();
    }

    @Override
    public final kz8 d(Class cls) {
        return f(z29.a(cls));
    }

    @Override
    public final fw7 e(z29 z29Var) {
        kz8 f = f(z29Var);
        if (f == null) {
            return new fw7(fw7.c, fw7.d);
        }
        if (f instanceof fw7) {
            return (fw7) f;
        }
        return new fw7(null, f);
    }

    @Override
    public final synchronized kz8 f(z29 z29Var) {
        nze.a(z29Var, "Null interface requested.");
        return (kz8) ((HashMap) this.b).get(z29Var);
    }

    @Override
    public final Object g(z29 z29Var) {
        kz8 f = f(z29Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override
    public final Object mo4get() {
        Object obj = new Object();
        iaf iafVar = new iaf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((js5) this.a).a;
        obj2.b = (zh7) ((jz8) this.b).mo4get();
        obj2.c = (wu9) ((jz8) this.c).mo4get();
        obj2.d = (wn3) ((gq9) this.d).mo4get();
        obj2.e = (Executor) ((jz8) this.e).mo4get();
        obj2.f = (wu9) ((jz8) this.f).mo4get();
        obj2.g = obj;
        obj2.h = iafVar;
        obj2.i = (wu9) ((jz8) this.h).mo4get();
        return obj2;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            kz8 kz8Var = (kz8) entry.getValue();
            byte b = ((lr2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                kz8Var.get();
            }
        }
        b64 b64Var = (b64) this.e;
        synchronized (b64Var) {
            arrayDeque = b64Var.b;
            if (arrayDeque != null) {
                b64Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw ow6.l(it);
            }
        }
    }

    @Override
    public final ihb l(int i, int i2, byte[] bArr) {
        return mk9.c(this, bArr, i2);
    }

    public final void m() {
        v(null);
        bw5 bw5Var = (bw5) this.c;
        if (bw5Var != null) {
            bw5Var.u();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void n(boolean z) {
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
        h(hashMap, z);
    }

    public final void r(cp9 cp9Var, ArrayList arrayList) {
        wqb wqbVar = (wqb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ci9 ci9Var = (ci9) obj;
                s39 s39Var = new s39(cp9Var.getContext(), ci9Var, wqbVar);
                s39Var.setPadding(hm.L(8.0f), 0, hm.L(12.0f), 0);
                s39Var.setBackground(brb.Y(brb.v0(brb.i6, wqbVar), 0, 0));
                s39Var.setOnClickListener(new ey4(this, cp9Var, ci9Var, (byte) 18));
                ((LinearLayout) this.d).addView(s39Var, dve.o(-1, 48));
            }
        }
    }

    @Override
    public final void reset() {
        vt3 vt3Var = (vt3) this.f;
        vt3Var.c.clear();
        vt3Var.d.clear();
        vt3Var.e.clear();
        vt3Var.f.clear();
        vt3Var.g.clear();
        vt3Var.h = null;
        vt3Var.i = null;
    }

    public final void s() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (lr2 lr2Var : ((HashMap) this.a).keySet()) {
            for (zf3 zf3Var : lr2Var.c) {
                if (zf3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                z29 z29Var = zf3Var.a;
                if (z && !hashMap2.containsKey(z29Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(z29Var, obj);
                } else if (hashMap.containsKey(z29Var)) {
                    continue;
                } else {
                    byte b = zf3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(z29Var, new fw7(fw7.c, fw7.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + lr2Var + ": " + z29Var);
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
            lr2 lr2Var = (lr2) obj;
            if (!lr2Var.e) {
                kz8 kz8Var = (kz8) ((HashMap) this.a).get(lr2Var);
                for (z29 z29Var : lr2Var.b) {
                    if (!hashMap.containsKey(z29Var)) {
                        hashMap.put(z29Var, kz8Var);
                    } else {
                        arrayList2.add(new hb2((fw7) ((kz8) hashMap.get(z29Var)), kz8Var, (byte) 24));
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
            lr2 lr2Var = (lr2) entry.getKey();
            if (lr2Var.e) {
                kz8 kz8Var = (kz8) entry.getValue();
                for (z29 z29Var : lr2Var.b) {
                    if (!hashMap2.containsKey(z29Var)) {
                        hashMap2.put(z29Var, new HashSet());
                    }
                    ((Set) hashMap2.get(z29Var)).add(kz8Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((z29) entry2.getKey(), obj);
            } else {
                h46 h46Var = (h46) hashMap.get(entry2.getKey());
                for (kz8 kz8Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new hb2(h46Var, kz8Var2, (byte) 25));
                }
            }
        }
        return arrayList;
    }

    public final void v(cp9 cp9Var) {
        cp9 cp9Var2 = (cp9) this.h;
        if (cp9Var2 != cp9Var) {
            if (cp9Var2 != null) {
                cp9Var2.setShowCommandBackground(false);
            }
            this.h = cp9Var;
            if (cp9Var != null) {
                cp9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void x(cp9 cp9Var, String str) {
        bw5 bw5Var;
        bw5 bw5Var2;
        if (str == null) {
            m();
            return;
        }
        ArrayList a = ci9.a(str);
        if (a.isEmpty()) {
            m();
            return;
        }
        v(cp9Var);
        if (((cp9) this.f) == cp9Var && a.equals((ArrayList) this.e) && (bw5Var2 = (bw5) this.c) != null && bw5Var2.E()) {
            return;
        }
        if (((cp9) this.f) == cp9Var && (bw5Var = (bw5) this.c) != null && bw5Var.E() && ((LinearLayout) this.d) != null) {
            this.e = a;
            r(cp9Var, a);
            ((bw5) this.c).P();
            return;
        }
        m();
        v(cp9Var);
        this.f = cp9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(cp9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        r(cp9Var, a);
        bw5 b = ((di9) this.a).b(cp9Var.getEditText());
        b.W = true;
        b.s = (short) 0;
        b.t = false;
        b.q((LinearLayout) this.d, dve.o(220, -2));
        b.d0 = hm.L(240.0f);
        b.i = (byte) 3;
        b.b0(-hm.L(12.0f), 0.0f);
        b.p = new j89(this, (byte) 8);
        b.j0 = true;
        if (b.E()) {
            b.D();
        }
        b.a0();
        this.c = b;
    }

    public final void y(dad dadVar) {
        if (((gq9) this.a) != null) {
            dadVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(dadVar);
        ha9 ha9Var = (ha9) this.c;
        this.f = ha9Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (ha9Var != null && ((gq9) this.a) == null) {
            try {
                synchronized (tm6.class) {
                    tm6.a(context);
                }
                k4f a0 = x8f.a(context).a0(new gt7(context));
                if (a0 != null) {
                    ((ha9) this.f).C(new gq9((su) this.d, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((gq9) this.a).s((r25) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                w3d.k(e);
            } catch (t25 unused) {
            }
        }
    }

    public ds2(di9 di9Var, wqb wqbVar) {
        this.a = di9Var;
        this.b = wqbVar;
    }
}
