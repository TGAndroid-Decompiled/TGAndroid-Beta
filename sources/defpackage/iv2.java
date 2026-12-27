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
public final class iv2 implements bv2, uyb, je9 {
    public static final gv2 n = new gv2((byte) 0);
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

    public iv2(Executor executor, ArrayList arrayList, ArrayList arrayList2, fv2 fv2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        sb4 sb4Var = new sb4(executor);
        this.e = sb4Var;
        this.h = fv2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(qu2.c(sb4Var, sb4.class, hyb.class, rf9.class));
        arrayList3.add(qu2.c(this, iv2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            qu2 qu2Var = (qu2) obj;
            if (qu2Var != null) {
                arrayList3.add(qu2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((ke9) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((fv2) this.h).d(componentRegistrar));
                        it.remove();
                    }
                } catch (s46 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((qu2) it2.next()).b.toArray();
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
                gpg.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                gpg.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                qu2 qu2Var2 = (qu2) obj4;
                ((HashMap) this.a).put(qu2Var2, new ff6(new hv2(this, qu2Var2, (byte) 0)));
            }
            arrayList5.addAll(r(arrayList3));
            arrayList5.addAll(s());
            q();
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

    public static byte[] d(int i, int i2, xg1 xg1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) xg1Var.f(i2);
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
        xg1 xg1Var = new xg1(bArr.length, bArr);
        int i12 = i2;
        int i13 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (xg1Var.b() != 0) {
            int i14 = 8;
            int f5 = xg1Var.f(8);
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
                            int f6 = xg1Var.f(2);
                            if (f6 != 0) {
                                z = z4;
                                b = f6;
                                i4 = 1;
                            } else {
                                if (xg1Var.e()) {
                                    f = xg1Var.f(3) + 3;
                                    z = z4;
                                    f2 = xg1Var.f(2);
                                } else {
                                    if (xg1Var.e()) {
                                        z = z4;
                                        i4 = 1;
                                    } else {
                                        int f7 = xg1Var.f(2);
                                        if (f7 != 0) {
                                            if (f7 != 1) {
                                                if (f7 != 2) {
                                                    if (f7 != 3) {
                                                        z = z4;
                                                    } else {
                                                        f = xg1Var.f(8) + 29;
                                                        f2 = xg1Var.f(2);
                                                        z = z4;
                                                    }
                                                } else {
                                                    i4 = xg1Var.f(4) + 12;
                                                    b = xg1Var.f(2);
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
                                xg1Var.c();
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
                            int f8 = xg1Var.f(i17);
                            if (f8 != 0) {
                                z2 = z5;
                                i7 = f8;
                                i6 = 1;
                            } else if (!xg1Var.e()) {
                                int f9 = xg1Var.f(i15);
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
                                if (!xg1Var.e()) {
                                    i6 = xg1Var.f(i16) + 4;
                                    i7 = xg1Var.f(i17);
                                } else {
                                    int f10 = xg1Var.f(i16);
                                    if (f10 != 0) {
                                        if (f10 != 1) {
                                            if (f10 != i16) {
                                                if (f10 != i15) {
                                                    z2 = z5;
                                                    i6 = 0;
                                                } else {
                                                    i6 = xg1Var.f(i14) + 25;
                                                    f3 = xg1Var.f(i17);
                                                }
                                            } else {
                                                i6 = xg1Var.f(i17) + 9;
                                                f3 = xg1Var.f(i17);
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
                                xg1Var.c();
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
                            int f11 = xg1Var.f(8);
                            if (f11 != 0) {
                                z3 = z6;
                                f4 = 1;
                            } else if (!xg1Var.e()) {
                                int f12 = xg1Var.f(7);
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
                                f4 = xg1Var.f(7);
                                f11 = xg1Var.f(8);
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
                                bArr7 = d(4, 4, xg1Var);
                                continue;
                            case 33:
                                bArr5 = d(4, 8, xg1Var);
                                continue;
                            case 34:
                                bArr6 = d(16, 8, xg1Var);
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

    public static wy3 n(xg1 xg1Var, int i) {
        int[] iArr;
        int f;
        int i2;
        int f2;
        int f3;
        int i3;
        int i4 = 8;
        int f4 = xg1Var.f(8);
        xg1Var.n(8);
        int i5 = 2;
        int i6 = i - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] i8 = i();
        int[] j = j();
        while (i6 > 0) {
            int f5 = xg1Var.f(i4);
            int f6 = xg1Var.f(i4);
            if ((f6 & 128) != 0) {
                iArr = iArr2;
            } else if ((f6 & 64) != 0) {
                iArr = i8;
            } else {
                iArr = j;
            }
            if ((f6 & 1) != 0) {
                f3 = xg1Var.f(i4);
                i3 = xg1Var.f(i4);
                f = xg1Var.f(i4);
                f2 = xg1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f7 = xg1Var.f(4) << 4;
                f = xg1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = xg1Var.f(i5) << 6;
                f3 = xg1Var.f(6) << i5;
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
            iArr[f5] = k((byte) (255 - (f2 & 255)), ghe.j((int) ((1.402d * d2) + d), 0, 255), ghe.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), ghe.j((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            j = j;
            i4 = 8;
            i5 = 2;
        }
        return new wy3(f4, iArr2, i8, j);
    }

    public static yy3 o(xg1 xg1Var) {
        byte[] bArr;
        int f = xg1Var.f(16);
        xg1Var.n(4);
        int f2 = xg1Var.f(2);
        boolean e = xg1Var.e();
        xg1Var.n(1);
        byte[] bArr2 = ghe.b;
        if (f2 == 1) {
            xg1Var.n(xg1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = xg1Var.f(16);
            int f4 = xg1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                xg1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                xg1Var.i(f4, bArr);
                return new yy3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new yy3(f, e, bArr2, bArr);
    }

    public static void t(FrameLayout frameLayout) {
        wb5 wb5Var = wb5.e;
        Context context = frameLayout.getContext();
        int c = wb5Var.c(context, xb5.a);
        String b = pef.b(context, c);
        String c2 = pef.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = wb5Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ni3(context, a));
        }
    }

    @Override
    public final Object a(Class cls) {
        return g(yh9.a(cls));
    }

    @Override
    public final Set b(yh9 yh9Var) {
        ke9 ke9Var;
        synchronized (this) {
            ke9Var = (hf6) ((HashMap) this.c).get(yh9Var);
            if (ke9Var == null) {
                ke9Var = n;
            }
        }
        return (Set) ke9Var.get();
    }

    @Override
    public final ke9 c(Class cls) {
        return f(yh9.a(cls));
    }

    @Override
    public final ma8 e(yh9 yh9Var) {
        ke9 f = f(yh9Var);
        if (f == null) {
            return new ma8(ma8.c, ma8.d);
        }
        if (f instanceof ma8) {
            return (ma8) f;
        }
        return new ma8(null, f);
    }

    @Override
    public final synchronized ke9 f(yh9 yh9Var) {
        k4h.a(yh9Var, "Null interface requested.");
        return (ke9) ((HashMap) this.b).get(yh9Var);
    }

    @Override
    public final Object g(yh9 yh9Var) {
        ke9 f = f(yh9Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override
    public final Object mo11get() {
        Object obj = new Object();
        bbh bbhVar = new bbh((byte) 29);
        ?? obj2 = new Object();
        obj2.a = (Context) ((v9) this.a).a;
        obj2.b = (nt7) ((je9) this.b).mo11get();
        obj2.c = (w9a) ((je9) this.c).mo11get();
        obj2.d = (t63) ((sh8) this.d).mo11get();
        obj2.e = (Executor) ((je9) this.e).mo11get();
        obj2.f = (w9a) ((je9) this.f).mo11get();
        obj2.g = obj;
        obj2.h = bbhVar;
        obj2.i = (w9a) ((je9) this.h).mo11get();
        return obj2;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            ke9 ke9Var = (ke9) entry.getValue();
            byte b = ((qu2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                ke9Var.get();
            }
        }
        sb4 sb4Var = (sb4) this.e;
        synchronized (sb4Var) {
            arrayDeque = sb4Var.b;
            if (arrayDeque != null) {
                sb4Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw qz6.k(it);
            }
        }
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
        h(hashMap, z);
    }

    @Override
    public final jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    public final void q() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (qu2 qu2Var : ((HashMap) this.a).keySet()) {
            for (xk3 xk3Var : qu2Var.c) {
                if (xk3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                yh9 yh9Var = xk3Var.a;
                if (z && !hashMap2.containsKey(yh9Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(yh9Var, obj);
                } else if (hashMap.containsKey(yh9Var)) {
                    continue;
                } else {
                    byte b = xk3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(yh9Var, new ma8(ma8.c, ma8.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + qu2Var + ": " + yh9Var);
                    }
                }
            }
        }
    }

    public final ArrayList r(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qu2 qu2Var = (qu2) obj;
            if (!qu2Var.e) {
                ke9 ke9Var = (ke9) ((HashMap) this.a).get(qu2Var);
                for (yh9 yh9Var : qu2Var.b) {
                    if (!hashMap.containsKey(yh9Var)) {
                        hashMap.put(yh9Var, ke9Var);
                    } else {
                        arrayList2.add(new ce2((ma8) ((ke9) hashMap.get(yh9Var)), ke9Var, (byte) 23));
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override
    public final void reset() {
        cz3 cz3Var = (cz3) this.f;
        cz3Var.c.clear();
        cz3Var.d.clear();
        cz3Var.e.clear();
        cz3Var.f.clear();
        cz3Var.g.clear();
        cz3Var.h = null;
        cz3Var.i = null;
    }

    public final ArrayList s() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            qu2 qu2Var = (qu2) entry.getKey();
            if (qu2Var.e) {
                ke9 ke9Var = (ke9) entry.getValue();
                for (yh9 yh9Var : qu2Var.b) {
                    if (!hashMap2.containsKey(yh9Var)) {
                        hashMap2.put(yh9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(yh9Var)).add(ke9Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((yh9) entry2.getKey(), obj);
            } else {
                hf6 hf6Var = (hf6) hashMap.get(entry2.getKey());
                for (ke9 ke9Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new ce2(hf6Var, ke9Var2, (byte) 24));
                }
            }
        }
        return arrayList;
    }

    @Override
    public final void u(byte[] bArr, int i, int i2, tyb tybVar, fy2 fy2Var) {
        i93 i93Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        az3 az3Var;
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
        az3 az3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        iv2 iv2Var = this;
        xg1 xg1Var = new xg1(i + i2, bArr);
        xg1Var.l(i);
        Paint paint4 = (Paint) iv2Var.b;
        Canvas canvas = (Canvas) iv2Var.c;
        cz3 cz3Var = (cz3) iv2Var.f;
        SparseArray sparseArray4 = cz3Var.f;
        SparseArray sparseArray5 = cz3Var.g;
        int i17 = cz3Var.b;
        SparseArray sparseArray6 = cz3Var.c;
        SparseArray sparseArray7 = cz3Var.d;
        SparseArray sparseArray8 = cz3Var.e;
        int i18 = cz3Var.a;
        while (xg1Var.b() >= 48 && xg1Var.f(8) == 15) {
            int f = xg1Var.f(8);
            int f2 = xg1Var.f(16);
            int f3 = xg1Var.f(16);
            int d = xg1Var.d() + f3;
            if ((f3 << 3) > xg1Var.b()) {
                rmf.g("DvbParser", "Data field length exceeds limit");
                xg1Var.n(xg1Var.b());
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
                            n11 n11Var = cz3Var.i;
                            int i19 = 8;
                            xg1Var.f(8);
                            int f4 = xg1Var.f(4);
                            int f5 = xg1Var.f(2);
                            xg1Var.n(2);
                            int i20 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i20 > 0) {
                                int f6 = xg1Var.f(i19);
                                xg1Var.n(i19);
                                sparseArray9.put(f6, new zy3(xg1Var.f(16), xg1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            n11 n11Var2 = new n11(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                cz3Var.i = n11Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (n11Var != null && n11Var.b != f4) {
                                cz3Var.i = n11Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        n11 n11Var3 = cz3Var.i;
                        if (f2 == i18 && n11Var3 != null) {
                            int f7 = xg1Var.f(8);
                            xg1Var.n(4);
                            boolean e = xg1Var.e();
                            xg1Var.n(3);
                            int f8 = xg1Var.f(16);
                            int f9 = xg1Var.f(16);
                            xg1Var.f(3);
                            int f10 = xg1Var.f(3);
                            int i21 = 2;
                            xg1Var.n(2);
                            int f11 = xg1Var.f(8);
                            int f12 = xg1Var.f(8);
                            int f13 = xg1Var.f(4);
                            int f14 = xg1Var.f(2);
                            xg1Var.n(2);
                            int i22 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i22 > 0) {
                                int i23 = i17;
                                int i24 = i22;
                                int f15 = xg1Var.f(16);
                                int f16 = xg1Var.f(i21);
                                xg1Var.f(i21);
                                Paint paint5 = paint4;
                                int f17 = xg1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                xg1Var.n(4);
                                int f18 = xg1Var.f(12);
                                int i25 = i24 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    xg1Var.f(8);
                                    xg1Var.f(8);
                                    i25 = i24 - 8;
                                }
                                sparseArray10.put(f15, new bz3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            az3 az3Var3 = new az3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (n11Var3.c == 0 && (az3Var2 = (az3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = az3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    az3Var3.j.put(sparseArray12.keyAt(i26), (bz3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(az3Var3.a, az3Var3);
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
                            wy3 n2 = n(xg1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i17) {
                            wy3 n3 = n(xg1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            yy3 o = o(xg1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i17) {
                            yy3 o2 = o(xg1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 20:
                        if (f2 == i18) {
                            xg1Var.n(4);
                            boolean e2 = xg1Var.e();
                            xg1Var.n(3);
                            int f19 = xg1Var.f(16);
                            int f20 = xg1Var.f(16);
                            if (e2) {
                                int f21 = xg1Var.f(16);
                                int f22 = xg1Var.f(16);
                                int f23 = xg1Var.f(16);
                                i13 = f22;
                                i14 = xg1Var.f(16);
                                i16 = f23;
                                i15 = f21;
                            } else {
                                i13 = f19;
                                i14 = f20;
                                i15 = 0;
                                i16 = 0;
                            }
                            cz3Var.h = new xy3(f19, f20, i15, i13, i16, i14);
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
                xg1Var.o(d - xg1Var.d());
            }
            i18 = i12;
            i17 = i11;
            paint4 = paint3;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint6 = paint4;
        n11 n11Var4 = cz3Var.i;
        if (n11Var4 == null) {
            vv4 vv4Var = t06.b;
            i93Var = new i93(-9223372036854775807L, -9223372036854775807L, tq9.e);
        } else {
            xy3 xy3Var = cz3Var.h;
            if (xy3Var == null) {
                xy3Var = (xy3) iv2Var.d;
            }
            int i27 = xy3Var.b;
            int i28 = xy3Var.a;
            Bitmap bitmap = (Bitmap) iv2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) iv2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                iv2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) n11Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                zy3 zy3Var = (zy3) sparseArray14.valueAt(i29);
                az3 az3Var4 = (az3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = zy3Var.a + xy3Var.c;
                int i31 = zy3Var.b + xy3Var.e;
                int i32 = az3Var4.c;
                int i33 = az3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = az3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, xy3Var.d), Math.min(i38, xy3Var.f));
                wy3 wy3Var = (wy3) sparseArray7.get(i33);
                if (wy3Var == null && (wy3Var = (wy3) sparseArray4.get(i33)) == null) {
                    wy3Var = (wy3) iv2Var.e;
                }
                int[] iArr3 = wy3Var.b;
                int[] iArr4 = wy3Var.c;
                int[] iArr5 = wy3Var.d;
                xy3 xy3Var2 = xy3Var;
                SparseArray sparseArray17 = az3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    bz3 bz3Var = (bz3) sparseArray17.valueAt(i40);
                    yy3 yy3Var = (yy3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (yy3Var == null) {
                        yy3Var = (yy3) sparseArray20.get(keyAt);
                    }
                    yy3 yy3Var2 = yy3Var;
                    if (yy3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (yy3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) iv2Var.a;
                        }
                        Paint paint7 = paint2;
                        az3 az3Var5 = az3Var4;
                        int i42 = az3Var5.e;
                        int i43 = bz3Var.a + i30;
                        int i44 = bz3Var.b + i31;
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
                        az3Var = az3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        m(yy3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        m(yy3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        az3Var = az3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    iv2Var = this;
                    i30 = i8;
                    i31 = i7;
                    az3Var4 = az3Var;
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
                az3 az3Var6 = az3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (az3Var6.b) {
                    int i49 = az3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[az3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[az3Var6.h];
                    } else {
                        i5 = iArr3[az3Var6.i];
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
                arrayList.add(new f93(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                iv2Var = this;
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
                xy3Var = xy3Var2;
            }
            i93Var = new i93(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        fy2Var.accept(i93Var);
    }

    public final void v(def defVar) {
        if (((sh8) this.a) != null) {
            defVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(defVar);
        g9a g9aVar = (g9a) this.c;
        this.f = g9aVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (g9aVar != null && ((sh8) this.a) == null) {
            try {
                synchronized (my6.class) {
                    my6.a(context);
                }
                e8h a0 = pdh.a(context).a0(new v68(context));
                if (a0 != null) {
                    ((g9a) this.f).c(new sh8((pga) this.d, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((sh8) this.a).O((oc5) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                yaf.j(e);
            } catch (qc5 unused) {
            }
        }
    }

    @Override
    public final int w() {
        return 2;
    }

    public iv2(v9 v9Var, je9 je9Var, je9 je9Var2, sh8 sh8Var, je9 je9Var3, je9 je9Var4, je9 je9Var5) {
        this.a = v9Var;
        this.b = je9Var;
        this.c = je9Var2;
        this.d = sh8Var;
        this.e = je9Var3;
        this.f = je9Var4;
        this.h = je9Var5;
    }

    public iv2(pga pgaVar, Context context) {
        this.c = new g9a(this, (byte) 17);
        this.h = new ArrayList();
        this.d = pgaVar;
        this.e = context;
    }

    public iv2(List list) {
        te8 te8Var = new te8((byte[]) list.get(0));
        int H = te8Var.H();
        int H2 = te8Var.H();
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
        this.d = new xy3(719, 575, 0, 719, 0, 575);
        this.e = new wy3(0, new int[]{0, -1, -16777216, -8421505}, i(), j());
        this.f = new cz3(H, H2);
    }

    public iv2(Context context, krd krdVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(an.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(an.o());
        Drawable mutate = context.getDrawable(2131232580).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231192).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(ord.u0(ord.ui, krdVar));
    }
}
