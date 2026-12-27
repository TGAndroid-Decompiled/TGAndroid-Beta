package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class bk6 implements Iterable {
    public final xj6 a;
    public final bg4 c;
    public final ak6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public bk6(xj6 xj6Var, Interpolator interpolator, long j) {
        this.a = xj6Var;
        this.d = new ak6(this, xj6Var);
        if (interpolator != null && j > 0) {
            this.c = new bg4(0, new kc5(this, (byte) 6), interpolator, j);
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
        ak6 ak6Var = this.d;
        boolean a = ak6Var.b.a(f);
        if (!ak6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!ak6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!ak6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!ak6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!ak6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!ak6Var.a.i(f) && !z5) {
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
            yj6 yj6Var = (yj6) obj;
            boolean a2 = yj6Var.c.a(f);
            if (!yj6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!yj6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!yj6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = yj6Var.a;
            if (obj2 instanceof cie) {
                if (!((cie) obj2).a(f) && !z9) {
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
            this.a.A();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final yj6 g(int i) {
        return (yj6) this.b.get(i);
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
            yj6 yj6Var = (yj6) obj;
            Object obj2 = yj6Var.a;
            bie bieVar = yj6Var.f;
            cie cieVar = yj6Var.e;
            if (obj2 instanceof zj6) {
                zj6 zj6Var = (zj6) obj2;
                if (yj6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = zj6Var.b(z2);
                int width = zj6Var.getWidth();
                int height = zj6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && yj6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (cieVar.b(f, f2, f3, f4)) {
                        k();
                        cieVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (bieVar.b(f5)) {
                        k();
                        bieVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    cieVar.d(i, i2, i6, i7);
                    bieVar.d(b);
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
                Object obj4 = ((yj6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((yj6) obj5).a;
        }
        ak6 ak6Var = this.d;
        if (z) {
            bie bieVar2 = ak6Var.f;
            xj6 xj6Var = ak6Var.a;
            bie bieVar3 = ak6Var.e;
            bie bieVar4 = ak6Var.d;
            bie bieVar5 = ak6Var.g;
            float f6 = i;
            if (bieVar2.b(f6)) {
                k();
                ak6Var.f.c = f6;
            }
            float f7 = i2;
            if (bieVar5.b(f7)) {
                k();
                bieVar5.c = f7;
            }
            float f8 = i3;
            if (bieVar4.b(f8)) {
                k();
                bieVar4.c = f8;
            }
            float f9 = i4;
            if (bieVar3.b(f9)) {
                k();
                bieVar3.c = f9;
            }
            if (xj6Var.h()) {
                k();
                xj6Var.k();
                return;
            }
            return;
        }
        ak6Var.f.d(i);
        ak6Var.g.d(i2);
        ak6Var.d.d(i3);
        ak6Var.e.d(i4);
        ak6Var.a.a();
    }

    @Override
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            bg4 bg4Var = this.c;
            if (bg4Var != null) {
                bg4Var.b();
                l(false);
                bg4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yj6 yj6Var = (yj6) arrayList.get(size);
            yj6Var.a(z);
            if (yj6Var.c() == 0.0f && yj6Var.h) {
                arrayList.remove(size);
                Object obj = yj6Var.a;
                if (obj instanceof dl3) {
                    ((dl3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        ak6 ak6Var = this.d;
        ak6Var.b.c(z);
        ak6Var.d.c(z);
        ak6Var.e.c(z);
        ak6Var.f.c(z);
        ak6Var.g.c(z);
        ak6Var.c.c(z);
        ak6Var.a.g(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        bg4 bg4Var = this.c;
        ak6 ak6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (bg4Var != null) {
                bg4Var.b();
                l(false);
                bg4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((yj6) arrayList2.get(size)).a;
                if (obj instanceof dl3) {
                    ((dl3) obj).a();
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
                    yj6 yj6Var = new yj6(arrayList.size(), obj2, true);
                    arrayList2.add(yj6Var);
                    arrayList.add(yj6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            ak6Var.a(i2, false);
            h(false);
            this.a.A();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((yj6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    yj6 yj6Var2 = (yj6) arrayList2.get(i5);
                    Object obj3 = yj6Var2.a;
                    bie bieVar = yj6Var2.d;
                    bie bieVar2 = yj6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (bieVar2.b(f)) {
                            k();
                            bieVar2.c = f;
                        }
                        if (yj6Var2.b != indexOf) {
                            yj6Var2.b = indexOf;
                            if (!z5 && yj6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (bieVar.b(1.0f)) {
                            k();
                            bieVar.c = 1.0f;
                            yj6Var2.h = false;
                            arrayList.add(yj6Var2);
                            ak6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (bieVar.b(0.0f)) {
                        k();
                        bieVar.c = 0.0f;
                        yj6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(yj6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, yj6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            ak6Var.a(arrayList.size(), true);
                        } else {
                            lf8.d();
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
                                if (((yj6) obj5).a == null) {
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
                                if (obj4.equals(((yj6) obj6).a)) {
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
                            yj6 yj6Var3 = new yj6(i6, obj4, false);
                            yj6Var3.d.c = 1.0f;
                            yj6Var3.h = false;
                            arrayList2.add(yj6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, yj6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, yj6Var3);
                                ak6Var.a(arrayList.size(), true);
                            } else {
                                po6.j("Element already exists in list");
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
                        if (((yj6) obj7).d.b(0.0f)) {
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
                        yj6 yj6Var4 = (yj6) obj8;
                        if (yj6Var4.d.b(0.0f)) {
                            k();
                            yj6Var4.d.c = 0.0f;
                            yj6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, yj6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            ak6Var.a(arrayList.size(), true);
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
                if (bg4Var != null) {
                    bg4Var.a(1.0f);
                }
            } else if (bg4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    yj6 yj6Var5 = (yj6) obj9;
                    bie bieVar3 = yj6Var5.d;
                    bieVar3.b = bieVar3.a;
                    bie bieVar4 = yj6Var5.c;
                    bieVar4.b = bieVar4.a;
                }
            }
        }
    }
}
