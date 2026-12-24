package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class ge6 implements Iterable {
    public final ce6 a;
    public final ob4 c;
    public final fe6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public ge6(ce6 ce6Var, Interpolator interpolator, long j) {
        this.a = ce6Var;
        this.d = new fe6(this, ce6Var);
        if (interpolator != null && j > 0) {
            this.c = new ob4(0, new gm3(this, (byte) 15), interpolator, j);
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
        fe6 fe6Var = this.d;
        boolean a = fe6Var.b.a(f);
        if (!fe6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!fe6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!fe6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!fe6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!fe6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!fe6Var.a.j(f) && !z5) {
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
            de6 de6Var = (de6) obj;
            boolean a2 = de6Var.c.a(f);
            if (!de6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!de6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!de6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = de6Var.a;
            if (obj2 instanceof oqc) {
                if (!((oqc) obj2).a(f) && !z9) {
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
            this.a.D();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final de6 i(int i) {
        return (de6) this.b.get(i);
    }

    @Override
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void j(boolean z) {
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
            de6 de6Var = (de6) obj;
            Object obj2 = de6Var.a;
            nqc nqcVar = de6Var.f;
            oqc oqcVar = de6Var.e;
            if (obj2 instanceof ee6) {
                ee6 ee6Var = (ee6) obj2;
                if (de6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = ee6Var.b(z2);
                int width = ee6Var.getWidth();
                int height = ee6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && de6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (oqcVar.b(f, f2, f3, f4)) {
                        k();
                        oqcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (nqcVar.b(f5)) {
                        k();
                        nqcVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    oqcVar.d(i, i2, i6, i7);
                    nqcVar.d(b);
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
                Object obj4 = ((de6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((de6) obj5).a;
        }
        fe6 fe6Var = this.d;
        if (z) {
            nqc nqcVar2 = fe6Var.f;
            ce6 ce6Var = fe6Var.a;
            nqc nqcVar3 = fe6Var.e;
            nqc nqcVar4 = fe6Var.d;
            nqc nqcVar5 = fe6Var.g;
            float f6 = i;
            if (nqcVar2.b(f6)) {
                k();
                fe6Var.f.c = f6;
            }
            float f7 = i2;
            if (nqcVar5.b(f7)) {
                k();
                nqcVar5.c = f7;
            }
            float f8 = i3;
            if (nqcVar4.b(f8)) {
                k();
                nqcVar4.c = f8;
            }
            float f9 = i4;
            if (nqcVar3.b(f9)) {
                k();
                nqcVar3.c = f9;
            }
            if (ce6Var.i()) {
                k();
                ce6Var.n();
                return;
            }
            return;
        }
        fe6Var.f.d(i);
        fe6Var.g.d(i2);
        fe6Var.d.d(i3);
        fe6Var.e.d(i4);
        fe6Var.a.a();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            ob4 ob4Var = this.c;
            if (ob4Var != null) {
                ob4Var.b();
                l(false);
                ob4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            de6 de6Var = (de6) arrayList.get(size);
            de6Var.a(z);
            if (de6Var.c() == 0.0f && de6Var.h) {
                arrayList.remove(size);
                Object obj = de6Var.a;
                if (obj instanceof nh3) {
                    ((nh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        fe6 fe6Var = this.d;
        fe6Var.b.c(z);
        fe6Var.d.c(z);
        fe6Var.e.c(z);
        fe6Var.f.c(z);
        fe6Var.g.c(z);
        fe6Var.c.c(z);
        fe6Var.a.h(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        ob4 ob4Var = this.c;
        fe6 fe6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ob4Var != null) {
                ob4Var.b();
                l(false);
                ob4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((de6) arrayList2.get(size)).a;
                if (obj instanceof nh3) {
                    ((nh3) obj).a();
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
                    de6 de6Var = new de6(arrayList.size(), obj2, true);
                    arrayList2.add(de6Var);
                    arrayList.add(de6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            fe6Var.a(i2, false);
            j(false);
            this.a.D();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((de6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    de6 de6Var2 = (de6) arrayList2.get(i5);
                    Object obj3 = de6Var2.a;
                    nqc nqcVar = de6Var2.d;
                    nqc nqcVar2 = de6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (nqcVar2.b(f)) {
                            k();
                            nqcVar2.c = f;
                        }
                        if (de6Var2.b != indexOf) {
                            de6Var2.b = indexOf;
                            if (!z5 && de6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (nqcVar.b(1.0f)) {
                            k();
                            nqcVar.c = 1.0f;
                            de6Var2.h = false;
                            arrayList.add(de6Var2);
                            fe6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (nqcVar.b(0.0f)) {
                        k();
                        nqcVar.c = 0.0f;
                        de6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(de6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, de6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            fe6Var.a(arrayList.size(), true);
                        } else {
                            ze8.h();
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
                                if (((de6) obj5).a == null) {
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
                                if (obj4.equals(((de6) obj6).a)) {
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
                            de6 de6Var3 = new de6(i6, obj4, false);
                            de6Var3.d.c = 1.0f;
                            de6Var3.h = false;
                            arrayList2.add(de6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, de6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, de6Var3);
                                fe6Var.a(arrayList.size(), true);
                            } else {
                                vi6.i("Element already exists in list");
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
                        if (((de6) obj7).d.b(0.0f)) {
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
                        de6 de6Var4 = (de6) obj8;
                        if (de6Var4.d.b(0.0f)) {
                            k();
                            de6Var4.d.c = 0.0f;
                            de6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, de6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            fe6Var.a(arrayList.size(), true);
                        }
                    }
                }
                z2 = true;
                z3 = false;
            }
            if (z3) {
                Collections.sort(arrayList2);
            }
            j(z2);
            if (this.f) {
                this.f = false;
                if (ob4Var != null) {
                    ob4Var.a(1.0f);
                }
            } else if (ob4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    de6 de6Var5 = (de6) obj9;
                    nqc nqcVar3 = de6Var5.d;
                    nqcVar3.b = nqcVar3.a;
                    nqc nqcVar4 = de6Var5.c;
                    nqcVar4.b = nqcVar4.a;
                }
            }
        }
    }
}
