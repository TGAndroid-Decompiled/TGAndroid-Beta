package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class ae6 implements Iterable {
    public final wd6 a;
    public final mc4 c;
    public final zd6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ae6(wd6 wd6Var, Interpolator interpolator, long j) {
        this.a = wd6Var;
        this.d = new zd6(this, wd6Var);
        if (interpolator != null && j > 0) {
            this.c = new mc4(0, new cf3(this, (byte) 16), interpolator, j);
        } else {
            this.c = null;
        }
    }

    public final void c(float f) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        zd6 zd6Var = this.d;
        boolean a = zd6Var.b.a(f);
        if (!zd6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!zd6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!zd6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!zd6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!zd6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!zd6Var.a.y(f) && !z5) {
            z6 = false;
        } else {
            z6 = true;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xd6 xd6Var = (xd6) obj;
            boolean a2 = xd6Var.c.a(f);
            if (!xd6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!xd6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!xd6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = xd6Var.a;
            if (obj2 instanceof gcf) {
                if (!((gcf) obj2).a(f) && !z9) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            if (!z9 && !z6) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        if (z6) {
            this.a.K0();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final xd6 g(int i) {
        return (xd6) this.b.get(i);
    }

    public final void h(boolean z) {
        ArrayList arrayList;
        boolean z2;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            xd6 xd6Var = (xd6) obj;
            Object obj2 = xd6Var.a;
            fcf fcfVar = xd6Var.f;
            gcf gcfVar = xd6Var.e;
            if (obj2 instanceof yd6) {
                yd6 yd6Var = (yd6) obj2;
                if (xd6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = yd6Var.b(z2);
                int width = yd6Var.getWidth();
                int height = yd6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && xd6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (gcfVar.b(f, f2, f3, f4)) {
                        k();
                        gcfVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (fcfVar.b(f5)) {
                        k();
                        fcfVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    gcfVar.d(i, i2, i6, i7);
                    fcfVar.d(b);
                }
                i3 = Math.max(i3, width);
                i4 = Math.max(i4, height);
                i2 = i7;
                i = i6;
            } else {
                arrayList = arrayList2;
            }
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = this.b;
        if (z) {
            int size2 = arrayList3.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj3 = arrayList3.get(i8);
                i8++;
                Object obj4 = ((xd6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((xd6) obj5).a;
        }
        zd6 zd6Var = this.d;
        if (z) {
            fcf fcfVar2 = zd6Var.f;
            wd6 wd6Var = zd6Var.a;
            fcf fcfVar3 = zd6Var.e;
            fcf fcfVar4 = zd6Var.d;
            fcf fcfVar5 = zd6Var.g;
            float f6 = i;
            if (fcfVar2.b(f6)) {
                k();
                zd6Var.f.c = f6;
            }
            float f7 = i2;
            if (fcfVar5.b(f7)) {
                k();
                fcfVar5.c = f7;
            }
            float f8 = i3;
            if (fcfVar4.b(f8)) {
                k();
                fcfVar4.c = f8;
            }
            float f9 = i4;
            if (fcfVar3.b(f9)) {
                k();
                fcfVar3.c = f9;
            }
            if (wd6Var.s()) {
                k();
                wd6Var.B();
                return;
            }
            return;
        }
        zd6Var.f.d(i);
        zd6Var.g.d(i2);
        zd6Var.d.d(i3);
        zd6Var.e.d(i4);
        zd6Var.a.b();
    }

    @Override
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            mc4 mc4Var = this.c;
            if (mc4Var != null) {
                mc4Var.b();
                l(false);
                mc4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xd6 xd6Var = (xd6) arrayList.get(size);
            xd6Var.a(z);
            if (xd6Var.c() == 0.0f && xd6Var.h) {
                arrayList.remove(size);
                Object obj = xd6Var.a;
                if (obj instanceof hi3) {
                    ((hi3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        zd6 zd6Var = this.d;
        zd6Var.b.c(z);
        zd6Var.d.c(z);
        zd6Var.e.c(z);
        zd6Var.f.c(z);
        zd6Var.g.c(z);
        zd6Var.c.c(z);
        zd6Var.a.o(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        mc4 mc4Var = this.c;
        zd6 zd6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (mc4Var != null) {
                mc4Var.b();
                l(false);
                mc4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((xd6) arrayList2.get(size)).a;
                if (obj instanceof hi3) {
                    ((hi3) obj).a();
                }
            }
            arrayList2.clear();
            arrayList.clear();
            if (list != null) {
                i2 = list.size();
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                arrayList2.ensureCapacity(i2);
                arrayList.ensureCapacity(i2);
                for (Object obj2 : list) {
                    xd6 xd6Var = new xd6(arrayList.size(), obj2, true);
                    arrayList2.add(xd6Var);
                    arrayList.add(xd6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            zd6Var.a(i2, false);
            h(false);
            this.a.K0();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((xd6) arrayList.get(i3)).equals(list.get(i3))) {
                    }
                }
                isEmpty = true;
            }
            isEmpty = false;
            break;
        }
        isEmpty = arrayList.isEmpty();
        if (!isEmpty) {
            k();
            if (list != null && !list.isEmpty()) {
                boolean z5 = false;
                int i4 = 0;
                boolean z6 = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    xd6 xd6Var2 = (xd6) arrayList2.get(i5);
                    Object obj3 = xd6Var2.a;
                    fcf fcfVar = xd6Var2.d;
                    fcf fcfVar2 = xd6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (fcfVar2.b(f)) {
                            k();
                            fcfVar2.c = f;
                        }
                        if (xd6Var2.b != indexOf) {
                            xd6Var2.b = indexOf;
                            if (!z5 && xd6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (fcfVar.b(1.0f)) {
                            k();
                            fcfVar.c = 1.0f;
                            xd6Var2.h = false;
                            arrayList.add(xd6Var2);
                            zd6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (fcfVar.b(0.0f)) {
                        k();
                        fcfVar.c = 0.0f;
                        xd6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(xd6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, xd6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            zd6Var.a(arrayList.size(), true);
                        } else {
                            s98.d();
                            return;
                        }
                    } else {
                        continue;
                    }
                }
                if (z5) {
                    Collections.sort(arrayList);
                }
                if (i4 < list.size()) {
                    arrayList2.ensureCapacity((list.size() - i4) + arrayList2.size());
                    int i6 = 0;
                    for (Object obj4 : list) {
                        if (obj4 == null) {
                            int size2 = arrayList2.size();
                            i = 0;
                            int i7 = 0;
                            while (i7 < size2) {
                                Object obj5 = arrayList2.get(i7);
                                i7++;
                                if (((xd6) obj5).a == null) {
                                    break;
                                }
                                i++;
                            }
                            i = -1;
                        } else {
                            int size3 = arrayList2.size();
                            i = 0;
                            int i8 = 0;
                            while (i8 < size3) {
                                Object obj6 = arrayList2.get(i8);
                                i8++;
                                if (obj4.equals(((xd6) obj6).a)) {
                                    break;
                                }
                                i++;
                            }
                            i = -1;
                        }
                        if (i == -1) {
                            if (i6 != arrayList2.size()) {
                                z6 = true;
                            }
                            k();
                            xd6 xd6Var3 = new xd6(i6, obj4, false);
                            xd6Var3.d.c = 1.0f;
                            xd6Var3.h = false;
                            arrayList2.add(xd6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, xd6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, xd6Var3);
                                zd6Var.a(arrayList.size(), true);
                            } else {
                                ej6.j("Element already exists in list");
                                return;
                            }
                        }
                        i6++;
                    }
                }
                z3 = z6;
                z2 = true;
            } else {
                if (!this.f) {
                    int size4 = arrayList2.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size4) {
                            break;
                        }
                        Object obj7 = arrayList2.get(i9);
                        i9++;
                        if (((xd6) obj7).d.b(0.0f)) {
                            k();
                            break;
                        }
                    }
                }
                if (this.f) {
                    int size5 = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size5) {
                        Object obj8 = arrayList2.get(i10);
                        i10++;
                        xd6 xd6Var4 = (xd6) obj8;
                        if (xd6Var4.d.b(0.0f)) {
                            k();
                            xd6Var4.d.c = 0.0f;
                            xd6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, xd6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            zd6Var.a(arrayList.size(), true);
                        }
                    }
                }
                z2 = true;
                z3 = false;
            }
            if (z3) {
                Collections.sort(arrayList2);
            }
            h(z2);
            if (this.f) {
                this.f = false;
                if (mc4Var != null) {
                    mc4Var.a(1.0f);
                }
            } else if (mc4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    xd6 xd6Var5 = (xd6) obj9;
                    fcf fcfVar3 = xd6Var5.d;
                    fcfVar3.b = fcfVar3.a;
                    fcf fcfVar4 = xd6Var5.c;
                    fcfVar4.b = fcfVar4.a;
                }
            }
        }
    }
}
