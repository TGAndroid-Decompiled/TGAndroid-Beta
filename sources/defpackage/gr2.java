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
public final class gr2 implements zq2, ihb, az8 {
    public static final er2 n = new er2((byte) 0);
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

    public gr2(Executor executor, ArrayList arrayList, ArrayList arrayList2, dr2 dr2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        f54 f54Var = new f54(executor);
        this.e = f54Var;
        this.h = dr2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(oq2.c(f54Var, f54.class, wgb.class, j09.class));
        arrayList3.add(oq2.c(this, gr2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            oq2 oq2Var = (oq2) obj;
            if (oq2Var != null) {
                arrayList3.add(oq2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((bz8) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((dr2) this.h).f(componentRegistrar));
                        it.remove();
                    }
                } catch (ct5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((oq2) it2.next()).b.toArray();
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
                uie.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                uie.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                oq2 oq2Var2 = (oq2) obj4;
                ((HashMap) this.a).put(oq2Var2, new k36(new fr2(this, oq2Var2, (byte) 0)));
            }
            arrayList5.addAll(v(arrayList3));
            arrayList5.addAll(w());
            u();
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

    public static byte[] b(int i, int i2, be1 be1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) be1Var.f(i2);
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
                iArr[i6] = m(255, i3, i4, i5);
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
                iArr[i6] = m(255, i, i2, i7);
            }
        }
        return iArr;
    }

    public static int[] k() {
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
                iArr[i19] = m(63, i17, i18, i20);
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
                                iArr[i19] = m(255, i25, i26, i24 + i23);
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
                            iArr[i19] = m(255, i28, i30, i31 + i23);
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
                        iArr[i19] = m(127, i32, i33, i23 + i22);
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
                    iArr[i19] = m(255, i34, i35, i23 + i22);
                }
            }
        }
        return iArr;
    }

    public static int m(int i, int i2, int i3, int i4) {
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
        be1 be1Var = new be1(bArr.length, bArr);
        int i12 = i2;
        int i13 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (be1Var.b() != 0) {
            int i14 = 8;
            int f5 = be1Var.f(8);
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
                            int f6 = be1Var.f(2);
                            if (f6 != 0) {
                                z = z4;
                                b = f6;
                                i4 = 1;
                            } else {
                                if (be1Var.e()) {
                                    f = be1Var.f(3) + 3;
                                    z = z4;
                                    f2 = be1Var.f(2);
                                } else {
                                    if (be1Var.e()) {
                                        z = z4;
                                        i4 = 1;
                                    } else {
                                        int f7 = be1Var.f(2);
                                        if (f7 != 0) {
                                            if (f7 != 1) {
                                                if (f7 != 2) {
                                                    if (f7 != 3) {
                                                        z = z4;
                                                    } else {
                                                        f = be1Var.f(8) + 29;
                                                        f2 = be1Var.f(2);
                                                        z = z4;
                                                    }
                                                } else {
                                                    i4 = be1Var.f(4) + 12;
                                                    b = be1Var.f(2);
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
                                be1Var.c();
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
                            int f8 = be1Var.f(i17);
                            if (f8 != 0) {
                                z2 = z5;
                                i7 = f8;
                                i6 = 1;
                            } else if (!be1Var.e()) {
                                int f9 = be1Var.f(i15);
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
                                if (!be1Var.e()) {
                                    i6 = be1Var.f(i16) + 4;
                                    i7 = be1Var.f(i17);
                                } else {
                                    int f10 = be1Var.f(i16);
                                    if (f10 != 0) {
                                        if (f10 != 1) {
                                            if (f10 != i16) {
                                                if (f10 != i15) {
                                                    z2 = z5;
                                                    i6 = 0;
                                                } else {
                                                    i6 = be1Var.f(i14) + 25;
                                                    f3 = be1Var.f(i17);
                                                }
                                            } else {
                                                i6 = be1Var.f(i17) + 9;
                                                f3 = be1Var.f(i17);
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
                                be1Var.c();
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
                            int f11 = be1Var.f(8);
                            if (f11 != 0) {
                                z3 = z6;
                                f4 = 1;
                            } else if (!be1Var.e()) {
                                int f12 = be1Var.f(7);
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
                                f4 = be1Var.f(7);
                                f11 = be1Var.f(8);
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
                                bArr7 = b(4, 4, be1Var);
                                continue;
                            case 33:
                                bArr5 = b(4, 8, be1Var);
                                continue;
                            case 34:
                                bArr6 = b(16, 8, be1Var);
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

    public static qs3 q(be1 be1Var, int i) {
        int[] iArr;
        int f;
        int i2;
        int f2;
        int f3;
        int i3;
        int i4 = 8;
        int f4 = be1Var.f(8);
        be1Var.n(8);
        int i5 = 2;
        int i6 = i - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] i8 = i();
        int[] k = k();
        while (i6 > 0) {
            int f5 = be1Var.f(i4);
            int f6 = be1Var.f(i4);
            if ((f6 & 128) != 0) {
                iArr = iArr2;
            } else if ((f6 & 64) != 0) {
                iArr = i8;
            } else {
                iArr = k;
            }
            if ((f6 & 1) != 0) {
                f3 = be1Var.f(i4);
                i3 = be1Var.f(i4);
                f = be1Var.f(i4);
                f2 = be1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f7 = be1Var.f(4) << 4;
                f = be1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = be1Var.f(i5) << 6;
                f3 = be1Var.f(6) << i5;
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
            iArr[f5] = m((byte) (255 - (f2 & 255)), xec.i((int) ((1.402d * d2) + d), 0, 255), xec.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), xec.i((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            k = k;
            i4 = 8;
            i5 = 2;
        }
        return new qs3(f4, iArr2, i8, k);
    }

    public static ss3 r(be1 be1Var) {
        byte[] bArr;
        int f = be1Var.f(16);
        be1Var.n(4);
        int f2 = be1Var.f(2);
        boolean e = be1Var.e();
        be1Var.n(1);
        byte[] bArr2 = xec.b;
        if (f2 == 1) {
            be1Var.n(be1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = be1Var.f(16);
            int f4 = be1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                be1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                be1Var.i(f4, bArr);
                return new ss3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new ss3(f, e, bArr2, bArr);
    }

    public static void y(FrameLayout frameLayout) {
        f15 f15Var = f15.e;
        Context context = frameLayout.getContext();
        int c = f15Var.c(context, g15.a);
        String b = dad.b(context, c);
        String c2 = dad.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = f15Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new hd3(context, a));
        }
    }

    public final void A(r9d r9dVar) {
        if (((uq9) this.a) != null) {
            r9dVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(r9dVar);
        r29 r29Var = (r29) this.c;
        this.f = r29Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (r29Var != null && ((uq9) this.a) == null) {
            try {
                synchronized (yl6.class) {
                    yl6.a(context);
                }
                y3f a0 = l8f.a(context).a0(new ws7(context));
                if (a0 != null) {
                    ((r29) this.f).I(new uq9((st) this.d, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((uq9) this.a).s((w15) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                m6d.i(e);
            } catch (y15 unused) {
            }
        }
    }

    @Override
    public final Object a(Class cls) {
        return g(q29.a(cls));
    }

    @Override
    public final Set c(q29 q29Var) {
        bz8 bz8Var;
        synchronized (this) {
            bz8Var = (m36) ((HashMap) this.c).get(q29Var);
            if (bz8Var == null) {
                bz8Var = n;
            }
        }
        return (Set) bz8Var.get();
    }

    @Override
    public final bz8 d(Class cls) {
        return f(q29.a(cls));
    }

    @Override
    public final wv7 e(q29 q29Var) {
        bz8 f = f(q29Var);
        if (f == null) {
            return new wv7(wv7.c, wv7.d);
        }
        if (f instanceof wv7) {
            return (wv7) f;
        }
        return new wv7(null, f);
    }

    @Override
    public final synchronized bz8 f(q29 q29Var) {
        bze.a(q29Var, "Null interface requested.");
        return (bz8) ((HashMap) this.b).get(q29Var);
    }

    @Override
    public final Object g(q29 q29Var) {
        bz8 f = f(q29Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override
    public final Object mo24get() {
        Object obj = new Object();
        w9f w9fVar = new w9f((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((or5) this.a).a;
        obj2.b = (dh7) ((az8) this.b).mo24get();
        obj2.c = (mu9) ((az8) this.c).mo24get();
        obj2.d = (zm3) ((uq9) this.d).mo24get();
        obj2.e = (Executor) ((az8) this.e).mo24get();
        obj2.f = (mu9) ((az8) this.f).mo24get();
        obj2.g = obj;
        obj2.h = w9fVar;
        obj2.i = (mu9) ((az8) this.h).mo24get();
        return obj2;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            bz8 bz8Var = (bz8) entry.getValue();
            byte b = ((oq2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                bz8Var.get();
            }
        }
        f54 f54Var = (f54) this.e;
        synchronized (f54Var) {
            arrayDeque = f54Var.b;
            if (arrayDeque != null) {
                f54Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw uv6.l(it);
            }
        }
    }

    @Override
    public final ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    @Override
    public final void l(byte[] bArr, int i, int i2, hhb hhbVar, xt2 xt2Var) {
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
        us3 us3Var;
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
        us3 us3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        gr2 gr2Var = this;
        be1 be1Var = new be1(i + i2, bArr);
        be1Var.l(i);
        Paint paint4 = (Paint) gr2Var.b;
        Canvas canvas = (Canvas) gr2Var.c;
        ws3 ws3Var = (ws3) gr2Var.f;
        SparseArray sparseArray4 = ws3Var.f;
        SparseArray sparseArray5 = ws3Var.g;
        int i17 = ws3Var.b;
        SparseArray sparseArray6 = ws3Var.c;
        SparseArray sparseArray7 = ws3Var.d;
        SparseArray sparseArray8 = ws3Var.e;
        int i18 = ws3Var.a;
        while (be1Var.b() >= 48 && be1Var.f(8) == 15) {
            int f = be1Var.f(8);
            int f2 = be1Var.f(16);
            int f3 = be1Var.f(16);
            int d = be1Var.d() + f3;
            if ((f3 << 3) > be1Var.b()) {
                bid.f("DvbParser", "Data field length exceeds limit");
                be1Var.n(be1Var.b());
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
                            sj0 sj0Var = ws3Var.i;
                            int i19 = 8;
                            be1Var.f(8);
                            int f4 = be1Var.f(4);
                            int f5 = be1Var.f(2);
                            be1Var.n(2);
                            int i20 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i20 > 0) {
                                int f6 = be1Var.f(i19);
                                be1Var.n(i19);
                                sparseArray9.put(f6, new ts3(be1Var.f(16), be1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            sj0 sj0Var2 = new sj0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ws3Var.i = sj0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (sj0Var != null && sj0Var.b != f4) {
                                ws3Var.i = sj0Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        sj0 sj0Var3 = ws3Var.i;
                        if (f2 == i18 && sj0Var3 != null) {
                            int f7 = be1Var.f(8);
                            be1Var.n(4);
                            boolean e = be1Var.e();
                            be1Var.n(3);
                            int f8 = be1Var.f(16);
                            int f9 = be1Var.f(16);
                            be1Var.f(3);
                            int f10 = be1Var.f(3);
                            int i21 = 2;
                            be1Var.n(2);
                            int f11 = be1Var.f(8);
                            int f12 = be1Var.f(8);
                            int f13 = be1Var.f(4);
                            int f14 = be1Var.f(2);
                            be1Var.n(2);
                            int i22 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i22 > 0) {
                                int i23 = i17;
                                int i24 = i22;
                                int f15 = be1Var.f(16);
                                int f16 = be1Var.f(i21);
                                be1Var.f(i21);
                                Paint paint5 = paint4;
                                int f17 = be1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                be1Var.n(4);
                                int f18 = be1Var.f(12);
                                int i25 = i24 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    be1Var.f(8);
                                    be1Var.f(8);
                                    i25 = i24 - 8;
                                }
                                sparseArray10.put(f15, new vs3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            us3 us3Var3 = new us3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (sj0Var3.c == 0 && (us3Var2 = (us3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = us3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    us3Var3.j.put(sparseArray12.keyAt(i26), (vs3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(us3Var3.a, us3Var3);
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
                            qs3 q = q(be1Var, f3);
                            sparseArray7.put(q.a, q);
                        } else if (f2 == i17) {
                            qs3 q2 = q(be1Var, f3);
                            sparseArray4.put(q2.a, q2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            ss3 r2 = r(be1Var);
                            sparseArray8.put(r2.a, r2);
                        } else if (f2 == i17) {
                            ss3 r3 = r(be1Var);
                            sparseArray5.put(r3.a, r3);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 20:
                        if (f2 == i18) {
                            be1Var.n(4);
                            boolean e2 = be1Var.e();
                            be1Var.n(3);
                            int f19 = be1Var.f(16);
                            int f20 = be1Var.f(16);
                            if (e2) {
                                int f21 = be1Var.f(16);
                                int f22 = be1Var.f(16);
                                int f23 = be1Var.f(16);
                                i13 = f22;
                                i14 = be1Var.f(16);
                                i16 = f23;
                                i15 = f21;
                            } else {
                                i13 = f19;
                                i14 = f20;
                                i15 = 0;
                                i16 = 0;
                            }
                            ws3Var.h = new rs3(f19, f20, i15, i13, i16, i14);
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
                be1Var.o(d - be1Var.d());
            }
            i18 = i12;
            i17 = i11;
            paint4 = paint3;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint6 = paint4;
        sj0 sj0Var4 = ws3Var.i;
        if (sj0Var4 == null) {
            mp5 mp5Var = op5.b;
            y43Var = new y43(-9223372036854775807L, -9223372036854775807L, rb9.e);
        } else {
            rs3 rs3Var = ws3Var.h;
            if (rs3Var == null) {
                rs3Var = (rs3) gr2Var.d;
            }
            int i27 = rs3Var.b;
            int i28 = rs3Var.a;
            Bitmap bitmap = (Bitmap) gr2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) gr2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                gr2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) sj0Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                ts3 ts3Var = (ts3) sparseArray14.valueAt(i29);
                us3 us3Var4 = (us3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = ts3Var.a + rs3Var.c;
                int i31 = ts3Var.b + rs3Var.e;
                int i32 = us3Var4.c;
                int i33 = us3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = us3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, rs3Var.d), Math.min(i38, rs3Var.f));
                qs3 qs3Var = (qs3) sparseArray7.get(i33);
                if (qs3Var == null && (qs3Var = (qs3) sparseArray4.get(i33)) == null) {
                    qs3Var = (qs3) gr2Var.e;
                }
                int[] iArr3 = qs3Var.b;
                int[] iArr4 = qs3Var.c;
                int[] iArr5 = qs3Var.d;
                rs3 rs3Var2 = rs3Var;
                SparseArray sparseArray17 = us3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    vs3 vs3Var = (vs3) sparseArray17.valueAt(i40);
                    ss3 ss3Var = (ss3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (ss3Var == null) {
                        ss3Var = (ss3) sparseArray20.get(keyAt);
                    }
                    ss3 ss3Var2 = ss3Var;
                    if (ss3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (ss3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) gr2Var.a;
                        }
                        Paint paint7 = paint2;
                        us3 us3Var5 = us3Var4;
                        int i42 = us3Var5.e;
                        int i43 = vs3Var.a + i30;
                        int i44 = vs3Var.b + i31;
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
                        us3Var = us3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        p(ss3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        p(ss3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        us3Var = us3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    gr2Var = this;
                    i30 = i8;
                    i31 = i7;
                    us3Var4 = us3Var;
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
                us3 us3Var6 = us3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (us3Var6.b) {
                    int i49 = us3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[us3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[us3Var6.h];
                    } else {
                        i5 = iArr3[us3Var6.i];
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
                gr2Var = this;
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
                rs3Var = rs3Var2;
            }
            y43Var = new y43(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        xt2Var.accept(y43Var);
    }

    public final void n() {
        x(null);
        gv5 gv5Var = (gv5) this.c;
        if (gv5Var != null) {
            gv5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void o(boolean z) {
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

    @Override
    public final void reset() {
        ws3 ws3Var = (ws3) this.f;
        ws3Var.c.clear();
        ws3Var.d.clear();
        ws3Var.e.clear();
        ws3Var.f.clear();
        ws3Var.g.clear();
        ws3Var.h = null;
        ws3Var.i = null;
    }

    @Override
    public final int s() {
        return 2;
    }

    public final void t(so9 so9Var, ArrayList arrayList) {
        kqb kqbVar = (kqb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uh9 uh9Var = (uh9) obj;
                l39 l39Var = new l39(so9Var.getContext(), uh9Var, kqbVar);
                l39Var.setPadding(gl.M(8.0f), 0, gl.M(12.0f), 0);
                l39Var.setBackground(pqb.Y(pqb.v0(pqb.i6, kqbVar), 0, 0));
                l39Var.setOnClickListener(new ix4(this, so9Var, uh9Var, (byte) 18));
                ((LinearLayout) this.d).addView(l39Var, que.o(-1, 48));
            }
        }
    }

    public final void u() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (oq2 oq2Var : ((HashMap) this.a).keySet()) {
            for (ze3 ze3Var : oq2Var.c) {
                if (ze3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                q29 q29Var = ze3Var.a;
                if (z && !hashMap2.containsKey(q29Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(q29Var, obj);
                } else if (hashMap.containsKey(q29Var)) {
                    continue;
                } else {
                    byte b = ze3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(q29Var, new wv7(wv7.c, wv7.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + oq2Var + ": " + q29Var);
                    }
                }
            }
        }
    }

    public final ArrayList v(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oq2 oq2Var = (oq2) obj;
            if (!oq2Var.e) {
                bz8 bz8Var = (bz8) ((HashMap) this.a).get(oq2Var);
                for (q29 q29Var : oq2Var.b) {
                    if (!hashMap.containsKey(q29Var)) {
                        hashMap.put(q29Var, bz8Var);
                    } else {
                        arrayList2.add(new la2((wv7) ((bz8) hashMap.get(q29Var)), bz8Var, (byte) 23));
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList w() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            oq2 oq2Var = (oq2) entry.getKey();
            if (oq2Var.e) {
                bz8 bz8Var = (bz8) entry.getValue();
                for (q29 q29Var : oq2Var.b) {
                    if (!hashMap2.containsKey(q29Var)) {
                        hashMap2.put(q29Var, new HashSet());
                    }
                    ((Set) hashMap2.get(q29Var)).add(bz8Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((q29) entry2.getKey(), obj);
            } else {
                m36 m36Var = (m36) hashMap.get(entry2.getKey());
                for (bz8 bz8Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new la2(m36Var, bz8Var2, (byte) 24));
                }
            }
        }
        return arrayList;
    }

    public final void x(so9 so9Var) {
        so9 so9Var2 = (so9) this.h;
        if (so9Var2 != so9Var) {
            if (so9Var2 != null) {
                so9Var2.setShowCommandBackground(false);
            }
            this.h = so9Var;
            if (so9Var != null) {
                so9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void z(so9 so9Var, String str) {
        gv5 gv5Var;
        gv5 gv5Var2;
        if (str == null) {
            n();
            return;
        }
        ArrayList a = uh9.a(str);
        if (a.isEmpty()) {
            n();
            return;
        }
        x(so9Var);
        if (((so9) this.f) == so9Var && a.equals((ArrayList) this.e) && (gv5Var2 = (gv5) this.c) != null && gv5Var2.G()) {
            return;
        }
        if (((so9) this.f) == so9Var && (gv5Var = (gv5) this.c) != null && gv5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            t(so9Var, a);
            ((gv5) this.c).R();
            return;
        }
        n();
        x(so9Var);
        this.f = so9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(so9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        t(so9Var, a);
        gv5 a2 = ((vh9) this.a).a(so9Var.getEditText());
        a2.b0 = true;
        a2.s = (short) 0;
        a2.t = false;
        a2.r((LinearLayout) this.d, que.o(220, -2));
        a2.i0 = gl.M(240.0f);
        a2.i = (byte) 3;
        a2.d0(-gl.M(12.0f), 0.0f);
        a2.p = new d89(this, (byte) 7);
        a2.o0 = true;
        if (a2.G()) {
            a2.F();
        }
        a2.c0();
        this.c = a2;
    }

    public gr2(vh9 vh9Var, kqb kqbVar) {
        this.a = vh9Var;
        this.b = kqbVar;
    }
}
