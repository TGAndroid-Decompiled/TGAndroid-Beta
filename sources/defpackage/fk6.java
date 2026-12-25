package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class fk6 implements Iterable {
    public final bk6 a;
    public final gg4 c;
    public final ek6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public fk6(bk6 bk6Var, Interpolator interpolator, long j) {
        this.a = bk6Var;
        this.d = new ek6(this, bk6Var);
        if (interpolator != null && j > 0) {
            this.c = new gg4(0, new jo4(this, (byte) 14), interpolator, j);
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
        ek6 ek6Var = this.d;
        boolean a = ek6Var.b.a(f);
        if (!ek6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!ek6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!ek6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!ek6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!ek6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!ek6Var.a.k(f) && !z5) {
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
            ck6 ck6Var = (ck6) obj;
            boolean a2 = ck6Var.c.a(f);
            if (!ck6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!ck6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!ck6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = ck6Var.a;
            if (obj2 instanceof oxc) {
                if (!((oxc) obj2).a(f) && !z9) {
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
            this.a.I();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final ck6 g(int i) {
        return (ck6) this.b.get(i);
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
            ck6 ck6Var = (ck6) obj;
            Object obj2 = ck6Var.a;
            nxc nxcVar = ck6Var.f;
            oxc oxcVar = ck6Var.e;
            if (obj2 instanceof dk6) {
                dk6 dk6Var = (dk6) obj2;
                if (ck6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = dk6Var.b(z2);
                int width = dk6Var.getWidth();
                int height = dk6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && ck6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (oxcVar.b(f, f2, f3, f4)) {
                        k();
                        oxcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (nxcVar.b(f5)) {
                        k();
                        nxcVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    oxcVar.d(i, i2, i6, i7);
                    nxcVar.d(b);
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
                Object obj4 = ((ck6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((ck6) obj5).a;
        }
        ek6 ek6Var = this.d;
        if (z) {
            nxc nxcVar2 = ek6Var.f;
            bk6 bk6Var = ek6Var.a;
            nxc nxcVar3 = ek6Var.e;
            nxc nxcVar4 = ek6Var.d;
            nxc nxcVar5 = ek6Var.g;
            float f6 = i;
            if (nxcVar2.b(f6)) {
                k();
                ek6Var.f.c = f6;
            }
            float f7 = i2;
            if (nxcVar5.b(f7)) {
                k();
                nxcVar5.c = f7;
            }
            float f8 = i3;
            if (nxcVar4.b(f8)) {
                k();
                nxcVar4.c = f8;
            }
            float f9 = i4;
            if (nxcVar3.b(f9)) {
                k();
                nxcVar3.c = f9;
            }
            if (bk6Var.j()) {
                k();
                bk6Var.o();
                return;
            }
            return;
        }
        ek6Var.f.d(i);
        ek6Var.g.d(i2);
        ek6Var.d.d(i3);
        ek6Var.e.d(i4);
        ek6Var.a.c();
    }

    @Override
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            gg4 gg4Var = this.c;
            if (gg4Var != null) {
                gg4Var.b();
                l(false);
                gg4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ck6 ck6Var = (ck6) arrayList.get(size);
            ck6Var.a(z);
            if (ck6Var.c() == 0.0f && ck6Var.h) {
                arrayList.remove(size);
                Object obj = ck6Var.a;
                if (obj instanceof il3) {
                    ((il3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        ek6 ek6Var = this.d;
        ek6Var.b.c(z);
        ek6Var.d.c(z);
        ek6Var.e.c(z);
        ek6Var.f.c(z);
        ek6Var.g.c(z);
        ek6Var.c.c(z);
        ek6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        gg4 gg4Var = this.c;
        ek6 ek6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (gg4Var != null) {
                gg4Var.b();
                l(false);
                gg4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((ck6) arrayList2.get(size)).a;
                if (obj instanceof il3) {
                    ((il3) obj).a();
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
                    ck6 ck6Var = new ck6(arrayList.size(), obj2, true);
                    arrayList2.add(ck6Var);
                    arrayList.add(ck6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            ek6Var.a(i2, false);
            h(false);
            this.a.I();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((ck6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    ck6 ck6Var2 = (ck6) arrayList2.get(i5);
                    Object obj3 = ck6Var2.a;
                    nxc nxcVar = ck6Var2.d;
                    nxc nxcVar2 = ck6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (nxcVar2.b(f)) {
                            k();
                            nxcVar2.c = f;
                        }
                        if (ck6Var2.b != indexOf) {
                            ck6Var2.b = indexOf;
                            if (!z5 && ck6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (nxcVar.b(1.0f)) {
                            k();
                            nxcVar.c = 1.0f;
                            ck6Var2.h = false;
                            arrayList.add(ck6Var2);
                            ek6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (nxcVar.b(0.0f)) {
                        k();
                        nxcVar.c = 0.0f;
                        ck6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(ck6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, ck6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            ek6Var.a(arrayList.size(), true);
                        } else {
                            qe8.d();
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
                                if (((ck6) obj5).a == null) {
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
                                if (obj4.equals(((ck6) obj6).a)) {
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
                            ck6 ck6Var3 = new ck6(i6, obj4, false);
                            ck6Var3.d.c = 1.0f;
                            ck6Var3.h = false;
                            arrayList2.add(ck6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, ck6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, ck6Var3);
                                ek6Var.a(arrayList.size(), true);
                            } else {
                                to6.k("Element already exists in list");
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
                        if (((ck6) obj7).d.b(0.0f)) {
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
                        ck6 ck6Var4 = (ck6) obj8;
                        if (ck6Var4.d.b(0.0f)) {
                            k();
                            ck6Var4.d.c = 0.0f;
                            ck6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, ck6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            ek6Var.a(arrayList.size(), true);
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
                if (gg4Var != null) {
                    gg4Var.a(1.0f);
                }
            } else if (gg4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    ck6 ck6Var5 = (ck6) obj9;
                    nxc nxcVar3 = ck6Var5.d;
                    nxcVar3.b = nxcVar3.a;
                    nxc nxcVar4 = ck6Var5.c;
                    nxcVar4.b = nxcVar4.a;
                }
            }
        }
    }
}
