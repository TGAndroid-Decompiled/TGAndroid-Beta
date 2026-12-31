package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class ma6 implements Iterable {
    public final ia6 a;
    public final la4 c;
    public final la6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ma6(ia6 ia6Var, Interpolator interpolator, long j) {
        this.a = ia6Var;
        this.d = new la6(this, ia6Var);
        if (interpolator != null && j > 0) {
            this.c = new la4(0, new ej4(this, (byte) 12), interpolator, j);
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
        la6 la6Var = this.d;
        boolean a = la6Var.b.a(f);
        if (!la6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!la6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!la6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!la6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!la6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!la6Var.a.v(f) && !z5) {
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
            ja6 ja6Var = (ja6) obj;
            boolean a2 = ja6Var.c.a(f);
            if (!ja6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!ja6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!ja6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = ja6Var.a;
            if (obj2 instanceof kkf) {
                if (!((kkf) obj2).a(f) && !z9) {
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
            this.a.k1();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final ja6 g(int i) {
        return (ja6) this.b.get(i);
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
            ja6 ja6Var = (ja6) obj;
            Object obj2 = ja6Var.a;
            jkf jkfVar = ja6Var.f;
            kkf kkfVar = ja6Var.e;
            if (obj2 instanceof ka6) {
                ka6 ka6Var = (ka6) obj2;
                if (ja6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = ka6Var.b(z2);
                int width = ka6Var.getWidth();
                int height = ka6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && ja6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (kkfVar.b(f, f2, f3, f4)) {
                        k();
                        kkfVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (jkfVar.b(f5)) {
                        k();
                        jkfVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    kkfVar.d(i, i2, i6, i7);
                    jkfVar.d(b);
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
                Object obj4 = ((ja6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((ja6) obj5).a;
        }
        la6 la6Var = this.d;
        if (z) {
            jkf jkfVar2 = la6Var.f;
            ia6 ia6Var = la6Var.a;
            jkf jkfVar3 = la6Var.e;
            jkf jkfVar4 = la6Var.d;
            jkf jkfVar5 = la6Var.g;
            float f6 = i;
            if (jkfVar2.b(f6)) {
                k();
                la6Var.f.c = f6;
            }
            float f7 = i2;
            if (jkfVar5.b(f7)) {
                k();
                jkfVar5.c = f7;
            }
            float f8 = i3;
            if (jkfVar4.b(f8)) {
                k();
                jkfVar4.c = f8;
            }
            float f9 = i4;
            if (jkfVar3.b(f9)) {
                k();
                jkfVar3.c = f9;
            }
            if (ia6Var.r()) {
                k();
                ia6Var.y();
                return;
            }
            return;
        }
        la6Var.f.d(i);
        la6Var.g.d(i2);
        la6Var.d.d(i3);
        la6Var.e.d(i4);
        la6Var.a.a();
    }

    @Override
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            la4 la4Var = this.c;
            if (la4Var != null) {
                la4Var.b();
                l(false);
                la4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ja6 ja6Var = (ja6) arrayList.get(size);
            ja6Var.a(z);
            if (ja6Var.c() == 0.0f && ja6Var.h) {
                arrayList.remove(size);
                Object obj = ja6Var.a;
                if (obj instanceof pg3) {
                    ((pg3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        la6 la6Var = this.d;
        la6Var.b.c(z);
        la6Var.d.c(z);
        la6Var.e.c(z);
        la6Var.f.c(z);
        la6Var.g.c(z);
        la6Var.c.c(z);
        la6Var.a.k(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        la4 la4Var = this.c;
        la6 la6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (la4Var != null) {
                la4Var.b();
                l(false);
                la4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((ja6) arrayList2.get(size)).a;
                if (obj instanceof pg3) {
                    ((pg3) obj).a();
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
                    ja6 ja6Var = new ja6(arrayList.size(), obj2, true);
                    arrayList2.add(ja6Var);
                    arrayList.add(ja6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            la6Var.a(i2, false);
            h(false);
            this.a.k1();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((ja6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    ja6 ja6Var2 = (ja6) arrayList2.get(i5);
                    Object obj3 = ja6Var2.a;
                    jkf jkfVar = ja6Var2.d;
                    jkf jkfVar2 = ja6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (jkfVar2.b(f)) {
                            k();
                            jkfVar2.c = f;
                        }
                        if (ja6Var2.b != indexOf) {
                            ja6Var2.b = indexOf;
                            if (!z5 && ja6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (jkfVar.b(1.0f)) {
                            k();
                            jkfVar.c = 1.0f;
                            ja6Var2.h = false;
                            arrayList.add(ja6Var2);
                            la6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (jkfVar.b(0.0f)) {
                        k();
                        jkfVar.c = 0.0f;
                        ja6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(ja6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, ja6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            la6Var.a(arrayList.size(), true);
                        } else {
                            h58.d();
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
                                if (((ja6) obj5).a == null) {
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
                                if (obj4.equals(((ja6) obj6).a)) {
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
                            ja6 ja6Var3 = new ja6(i6, obj4, false);
                            ja6Var3.d.c = 1.0f;
                            ja6Var3.h = false;
                            arrayList2.add(ja6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, ja6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, ja6Var3);
                                la6Var.a(arrayList.size(), true);
                            } else {
                                qf6.j("Element already exists in list");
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
                        if (((ja6) obj7).d.b(0.0f)) {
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
                        ja6 ja6Var4 = (ja6) obj8;
                        if (ja6Var4.d.b(0.0f)) {
                            k();
                            ja6Var4.d.c = 0.0f;
                            ja6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, ja6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            la6Var.a(arrayList.size(), true);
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
                if (la4Var != null) {
                    la4Var.a(1.0f);
                }
            } else if (la4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    ja6 ja6Var5 = (ja6) obj9;
                    jkf jkfVar3 = ja6Var5.d;
                    jkfVar3.b = jkfVar3.a;
                    jkf jkfVar4 = ja6Var5.c;
                    jkfVar4.b = jkfVar4.a;
                }
            }
        }
    }
}
