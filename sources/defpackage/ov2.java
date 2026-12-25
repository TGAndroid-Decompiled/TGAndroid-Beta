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
public final class ov2 implements hv2, uxb, nd9 {
    public static final mv2 n = new mv2((byte) 0);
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

    public ov2(Executor executor, ArrayList arrayList, ArrayList arrayList2, lv2 lv2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        wb4 wb4Var = new wb4(executor);
        this.e = wb4Var;
        this.h = lv2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(wu2.c(wb4Var, wb4.class, ixb.class, ve9.class));
        arrayList3.add(wu2.c(this, ov2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            wu2 wu2Var = (wu2) obj;
            if (wu2Var != null) {
                arrayList3.add(wu2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((od9) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((lv2) this.h).d(componentRegistrar));
                        it.remove();
                    }
                } catch (x46 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((wu2) it2.next()).b.toArray();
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
                r4f.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                r4f.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                wu2 wu2Var2 = (wu2) obj4;
                ((HashMap) this.a).put(wu2Var2, new kf6(new nv2(this, wu2Var2, (byte) 0)));
            }
            arrayList5.addAll(r(arrayList3));
            arrayList5.addAll(u());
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

    public static byte[] d(int i, int i2, bh1 bh1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) bh1Var.f(i2);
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

    public static void n(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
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
        bh1 bh1Var = new bh1(bArr.length, bArr);
        int i12 = i2;
        int i13 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (bh1Var.b() != 0) {
            int i14 = 8;
            int f5 = bh1Var.f(8);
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
                            int f6 = bh1Var.f(2);
                            if (f6 != 0) {
                                z = z4;
                                b = f6;
                                i4 = 1;
                            } else {
                                if (bh1Var.e()) {
                                    f = bh1Var.f(3) + 3;
                                    z = z4;
                                    f2 = bh1Var.f(2);
                                } else {
                                    if (bh1Var.e()) {
                                        z = z4;
                                        i4 = 1;
                                    } else {
                                        int f7 = bh1Var.f(2);
                                        if (f7 != 0) {
                                            if (f7 != 1) {
                                                if (f7 != 2) {
                                                    if (f7 != 3) {
                                                        z = z4;
                                                    } else {
                                                        f = bh1Var.f(8) + 29;
                                                        f2 = bh1Var.f(2);
                                                        z = z4;
                                                    }
                                                } else {
                                                    i4 = bh1Var.f(4) + 12;
                                                    b = bh1Var.f(2);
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
                                bh1Var.c();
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
                            int f8 = bh1Var.f(i17);
                            if (f8 != 0) {
                                z2 = z5;
                                i7 = f8;
                                i6 = 1;
                            } else if (!bh1Var.e()) {
                                int f9 = bh1Var.f(i15);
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
                                if (!bh1Var.e()) {
                                    i6 = bh1Var.f(i16) + 4;
                                    i7 = bh1Var.f(i17);
                                } else {
                                    int f10 = bh1Var.f(i16);
                                    if (f10 != 0) {
                                        if (f10 != 1) {
                                            if (f10 != i16) {
                                                if (f10 != i15) {
                                                    z2 = z5;
                                                    i6 = 0;
                                                } else {
                                                    i6 = bh1Var.f(i14) + 25;
                                                    f3 = bh1Var.f(i17);
                                                }
                                            } else {
                                                i6 = bh1Var.f(i17) + 9;
                                                f3 = bh1Var.f(i17);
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
                                bh1Var.c();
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
                            int f11 = bh1Var.f(8);
                            if (f11 != 0) {
                                z3 = z6;
                                f4 = 1;
                            } else if (!bh1Var.e()) {
                                int f12 = bh1Var.f(7);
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
                                f4 = bh1Var.f(7);
                                f11 = bh1Var.f(8);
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
                                bArr7 = d(4, 4, bh1Var);
                                continue;
                            case 33:
                                bArr5 = d(4, 8, bh1Var);
                                continue;
                            case 34:
                                bArr6 = d(16, 8, bh1Var);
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

    public static az3 o(bh1 bh1Var, int i) {
        int[] iArr;
        int f;
        int i2;
        int f2;
        int f3;
        int i3;
        int i4 = 8;
        int f4 = bh1Var.f(8);
        bh1Var.n(8);
        int i5 = 2;
        int i6 = i - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] i8 = i();
        int[] k = k();
        while (i6 > 0) {
            int f5 = bh1Var.f(i4);
            int f6 = bh1Var.f(i4);
            if ((f6 & 128) != 0) {
                iArr = iArr2;
            } else if ((f6 & 64) != 0) {
                iArr = i8;
            } else {
                iArr = k;
            }
            if ((f6 & 1) != 0) {
                f3 = bh1Var.f(i4);
                i3 = bh1Var.f(i4);
                f = bh1Var.f(i4);
                f2 = bh1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f7 = bh1Var.f(4) << 4;
                f = bh1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = bh1Var.f(i5) << 6;
                f3 = bh1Var.f(6) << i5;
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
            iArr[f5] = l((byte) (255 - (f2 & 255)), swc.j((int) ((1.402d * d2) + d), 0, 255), swc.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), swc.j((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            k = k;
            i4 = 8;
            i5 = 2;
        }
        return new az3(f4, iArr2, i8, k);
    }

    public static cz3 p(bh1 bh1Var) {
        byte[] bArr;
        int f = bh1Var.f(16);
        bh1Var.n(4);
        int f2 = bh1Var.f(2);
        boolean e = bh1Var.e();
        bh1Var.n(1);
        byte[] bArr2 = swc.b;
        if (f2 == 1) {
            bh1Var.n(bh1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = bh1Var.f(16);
            int f4 = bh1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                bh1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                bh1Var.i(f4, bArr);
                return new cz3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new cz3(f, e, bArr2, bArr);
    }

    public static void v(FrameLayout frameLayout) {
        zb5 zb5Var = zb5.e;
        Context context = frameLayout.getContext();
        int c = zb5Var.c(context, ac5.a);
        String b = aud.b(context, c);
        String c2 = aud.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = zb5Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ui3(context, a));
        }
    }

    @Override
    public final Object a(Class cls) {
        return g(eh9.a(cls));
    }

    @Override
    public final Set b(eh9 eh9Var) {
        od9 od9Var;
        synchronized (this) {
            od9Var = (mf6) ((HashMap) this.c).get(eh9Var);
            if (od9Var == null) {
                od9Var = n;
            }
        }
        return (Set) od9Var.get();
    }

    @Override
    public final od9 c(Class cls) {
        return f(eh9.a(cls));
    }

    @Override
    public final t98 e(eh9 eh9Var) {
        od9 f = f(eh9Var);
        if (f == null) {
            return new t98(t98.c, t98.d);
        }
        if (f instanceof t98) {
            return (t98) f;
        }
        return new t98(null, f);
    }

    @Override
    public final synchronized od9 f(eh9 eh9Var) {
        vjf.a(eh9Var, "Null interface requested.");
        return (od9) ((HashMap) this.b).get(eh9Var);
    }

    @Override
    public final Object g(eh9 eh9Var) {
        od9 f = f(eh9Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override
    public final Object mo24get() {
        Object obj = new Object();
        mqf mqfVar = new mqf((byte) 29);
        ?? obj2 = new Object();
        obj2.a = (Context) ((v9) this.a).a;
        obj2.b = (dt7) ((nd9) this.b).mo24get();
        obj2.c = (d9a) ((nd9) this.c).mo24get();
        obj2.d = (z63) ((xg8) this.d).mo24get();
        obj2.e = (Executor) ((nd9) this.e).mo24get();
        obj2.f = (d9a) ((nd9) this.f).mo24get();
        obj2.g = obj;
        obj2.h = mqfVar;
        obj2.i = (d9a) ((nd9) this.h).mo24get();
        return obj2;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            od9 od9Var = (od9) entry.getValue();
            byte b = ((wu2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                od9Var.get();
            }
        }
        wb4 wb4Var = (wb4) this.e;
        synchronized (wb4Var) {
            arrayDeque = wb4Var.b;
            if (arrayDeque != null) {
                wb4Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw jz6.k(it);
            }
        }
    }

    @Override
    public final kxb j(int i, int i2, byte[] bArr) {
        return bxb.d(this, bArr, i2);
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
        h(hashMap, z);
    }

    public final void q() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (wu2 wu2Var : ((HashMap) this.a).keySet()) {
            for (dl3 dl3Var : wu2Var.c) {
                if (dl3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                eh9 eh9Var = dl3Var.a;
                if (z && !hashMap2.containsKey(eh9Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(eh9Var, obj);
                } else if (hashMap.containsKey(eh9Var)) {
                    continue;
                } else {
                    byte b = dl3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(eh9Var, new t98(t98.c, t98.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + wu2Var + ": " + eh9Var);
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
            wu2 wu2Var = (wu2) obj;
            if (!wu2Var.e) {
                od9 od9Var = (od9) ((HashMap) this.a).get(wu2Var);
                for (eh9 eh9Var : wu2Var.b) {
                    if (!hashMap.containsKey(eh9Var)) {
                        hashMap.put(eh9Var, od9Var);
                    } else {
                        arrayList2.add(new je2((t98) ((od9) hashMap.get(eh9Var)), od9Var, (byte) 23));
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override
    public final void reset() {
        gz3 gz3Var = (gz3) this.f;
        gz3Var.c.clear();
        gz3Var.d.clear();
        gz3Var.e.clear();
        gz3Var.f.clear();
        gz3Var.g.clear();
        gz3Var.h = null;
        gz3Var.i = null;
    }

    @Override
    public final void s(byte[] bArr, int i, int i2, txb txbVar, ly2 ly2Var) {
        p93 p93Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        ez3 ez3Var;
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
        ez3 ez3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        ov2 ov2Var = this;
        bh1 bh1Var = new bh1(i + i2, bArr);
        bh1Var.l(i);
        Paint paint4 = (Paint) ov2Var.b;
        Canvas canvas = (Canvas) ov2Var.c;
        gz3 gz3Var = (gz3) ov2Var.f;
        SparseArray sparseArray4 = gz3Var.f;
        SparseArray sparseArray5 = gz3Var.g;
        int i17 = gz3Var.b;
        SparseArray sparseArray6 = gz3Var.c;
        SparseArray sparseArray7 = gz3Var.d;
        SparseArray sparseArray8 = gz3Var.e;
        int i18 = gz3Var.a;
        while (bh1Var.b() >= 48 && bh1Var.f(8) == 15) {
            int f = bh1Var.f(8);
            int f2 = bh1Var.f(16);
            int f3 = bh1Var.f(16);
            int d = bh1Var.d() + f3;
            if ((f3 << 3) > bh1Var.b()) {
                b2e.g("DvbParser", "Data field length exceeds limit");
                bh1Var.n(bh1Var.b());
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
                            nm0 nm0Var = gz3Var.i;
                            int i19 = 8;
                            bh1Var.f(8);
                            int f4 = bh1Var.f(4);
                            int f5 = bh1Var.f(2);
                            bh1Var.n(2);
                            int i20 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i20 > 0) {
                                int f6 = bh1Var.f(i19);
                                bh1Var.n(i19);
                                sparseArray9.put(f6, new dz3(bh1Var.f(16), bh1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            nm0 nm0Var2 = new nm0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                gz3Var.i = nm0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (nm0Var != null && nm0Var.b != f4) {
                                gz3Var.i = nm0Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        nm0 nm0Var3 = gz3Var.i;
                        if (f2 == i18 && nm0Var3 != null) {
                            int f7 = bh1Var.f(8);
                            bh1Var.n(4);
                            boolean e = bh1Var.e();
                            bh1Var.n(3);
                            int f8 = bh1Var.f(16);
                            int f9 = bh1Var.f(16);
                            bh1Var.f(3);
                            int f10 = bh1Var.f(3);
                            int i21 = 2;
                            bh1Var.n(2);
                            int f11 = bh1Var.f(8);
                            int f12 = bh1Var.f(8);
                            int f13 = bh1Var.f(4);
                            int f14 = bh1Var.f(2);
                            bh1Var.n(2);
                            int i22 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i22 > 0) {
                                int i23 = i17;
                                int i24 = i22;
                                int f15 = bh1Var.f(16);
                                int f16 = bh1Var.f(i21);
                                bh1Var.f(i21);
                                Paint paint5 = paint4;
                                int f17 = bh1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                bh1Var.n(4);
                                int f18 = bh1Var.f(12);
                                int i25 = i24 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    bh1Var.f(8);
                                    bh1Var.f(8);
                                    i25 = i24 - 8;
                                }
                                sparseArray10.put(f15, new fz3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            ez3 ez3Var3 = new ez3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (nm0Var3.c == 0 && (ez3Var2 = (ez3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = ez3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    ez3Var3.j.put(sparseArray12.keyAt(i26), (fz3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(ez3Var3.a, ez3Var3);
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
                            az3 o = o(bh1Var, f3);
                            sparseArray7.put(o.a, o);
                        } else if (f2 == i17) {
                            az3 o2 = o(bh1Var, f3);
                            sparseArray4.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            cz3 p = p(bh1Var);
                            sparseArray8.put(p.a, p);
                        } else if (f2 == i17) {
                            cz3 p2 = p(bh1Var);
                            sparseArray5.put(p2.a, p2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 20:
                        if (f2 == i18) {
                            bh1Var.n(4);
                            boolean e2 = bh1Var.e();
                            bh1Var.n(3);
                            int f19 = bh1Var.f(16);
                            int f20 = bh1Var.f(16);
                            if (e2) {
                                int f21 = bh1Var.f(16);
                                int f22 = bh1Var.f(16);
                                int f23 = bh1Var.f(16);
                                i13 = f22;
                                i14 = bh1Var.f(16);
                                i16 = f23;
                                i15 = f21;
                            } else {
                                i13 = f19;
                                i14 = f20;
                                i15 = 0;
                                i16 = 0;
                            }
                            gz3Var.h = new bz3(f19, f20, i15, i13, i16, i14);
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
                bh1Var.o(d - bh1Var.d());
            }
            i18 = i12;
            i17 = i11;
            paint4 = paint3;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint6 = paint4;
        nm0 nm0Var4 = gz3Var.i;
        if (nm0Var4 == null) {
            zv4 zv4Var = x06.b;
            p93Var = new p93(-9223372036854775807L, -9223372036854775807L, zp9.e);
        } else {
            bz3 bz3Var = gz3Var.h;
            if (bz3Var == null) {
                bz3Var = (bz3) ov2Var.d;
            }
            int i27 = bz3Var.b;
            int i28 = bz3Var.a;
            Bitmap bitmap = (Bitmap) ov2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) ov2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                ov2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) nm0Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                dz3 dz3Var = (dz3) sparseArray14.valueAt(i29);
                ez3 ez3Var4 = (ez3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = dz3Var.a + bz3Var.c;
                int i31 = dz3Var.b + bz3Var.e;
                int i32 = ez3Var4.c;
                int i33 = ez3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = ez3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, bz3Var.d), Math.min(i38, bz3Var.f));
                az3 az3Var = (az3) sparseArray7.get(i33);
                if (az3Var == null && (az3Var = (az3) sparseArray4.get(i33)) == null) {
                    az3Var = (az3) ov2Var.e;
                }
                int[] iArr3 = az3Var.b;
                int[] iArr4 = az3Var.c;
                int[] iArr5 = az3Var.d;
                bz3 bz3Var2 = bz3Var;
                SparseArray sparseArray17 = ez3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    fz3 fz3Var = (fz3) sparseArray17.valueAt(i40);
                    cz3 cz3Var = (cz3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (cz3Var == null) {
                        cz3Var = (cz3) sparseArray20.get(keyAt);
                    }
                    cz3 cz3Var2 = cz3Var;
                    if (cz3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (cz3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) ov2Var.a;
                        }
                        Paint paint7 = paint2;
                        ez3 ez3Var5 = ez3Var4;
                        int i42 = ez3Var5.e;
                        int i43 = fz3Var.a + i30;
                        int i44 = fz3Var.b + i31;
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
                        ez3Var = ez3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        n(cz3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        n(cz3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        ez3Var = ez3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    ov2Var = this;
                    i30 = i8;
                    i31 = i7;
                    ez3Var4 = ez3Var;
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
                ez3 ez3Var6 = ez3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (ez3Var6.b) {
                    int i49 = ez3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[ez3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[ez3Var6.h];
                    } else {
                        i5 = iArr3[ez3Var6.i];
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
                arrayList.add(new m93(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ov2Var = this;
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
                bz3Var = bz3Var2;
            }
            p93Var = new p93(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ly2Var.accept(p93Var);
    }

    @Override
    public final int t() {
        return 2;
    }

    public final ArrayList u() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            wu2 wu2Var = (wu2) entry.getKey();
            if (wu2Var.e) {
                od9 od9Var = (od9) entry.getValue();
                for (eh9 eh9Var : wu2Var.b) {
                    if (!hashMap2.containsKey(eh9Var)) {
                        hashMap2.put(eh9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(eh9Var)).add(od9Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((eh9) entry2.getKey(), obj);
            } else {
                mf6 mf6Var = (mf6) hashMap.get(entry2.getKey());
                for (od9 od9Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new je2(mf6Var, od9Var2, (byte) 24));
                }
            }
        }
        return arrayList;
    }

    public final void w(otd otdVar) {
        if (((xg8) this.a) != null) {
            otdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(otdVar);
        mkd mkdVar = (mkd) this.c;
        this.f = mkdVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (mkdVar != null && ((xg8) this.a) == null) {
            try {
                synchronized (ey6.class) {
                    ey6.a(context);
                }
                onf a0 = wsf.a(context).a0(new m68(context));
                if (a0 != null) {
                    ((mkd) this.f).a(new xg8((xfa) this.d, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((xg8) this.a).N((rc5) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                pod.k(e);
            } catch (tc5 unused) {
            }
        }
    }

    public ov2(v9 v9Var, nd9 nd9Var, nd9 nd9Var2, xg8 xg8Var, nd9 nd9Var3, nd9 nd9Var4, nd9 nd9Var5) {
        this.a = v9Var;
        this.b = nd9Var;
        this.c = nd9Var2;
        this.d = xg8Var;
        this.e = nd9Var3;
        this.f = nd9Var4;
        this.h = nd9Var5;
    }

    public ov2(xfa xfaVar, Context context) {
        this.c = new mkd(this, (byte) 1);
        this.h = new ArrayList();
        this.d = xfaVar;
        this.e = context;
    }

    public ov2(List list) {
        yd8 yd8Var = new yd8((byte[]) list.get(0));
        int H = yd8Var.H();
        int H2 = yd8Var.H();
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
        this.d = new bz3(719, 575, 0, 719, 0, 575);
        this.e = new az3(0, new int[]{0, -1, -16777216, -8421505}, i(), k());
        this.f = new gz3(H, H2);
    }

    public ov2(Context context, z6c z6cVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(cn.o());
        Drawable mutate = context.getDrawable(2131232580).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231192).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(d7c.u0(d7c.ui, z6cVar));
    }
}
