package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class rd6 implements Iterable {
    public final nd6 a;
    public final qb4 c;
    public final qd6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public rd6(nd6 nd6Var, Interpolator interpolator, long j) {
        this.a = nd6Var;
        this.d = new qd6(this, nd6Var);
        if (interpolator != null && j > 0) {
            this.c = new qb4(0, new xl4(this, (byte) 12), interpolator, j);
        } else {
            this.c = null;
        }
    }

    public final void h(float f) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        qd6 qd6Var = this.d;
        boolean a = qd6Var.b.a(f);
        if (!qd6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!qd6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!qd6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!qd6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!qd6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!qd6Var.a.p(f) && !z5) {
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
            od6 od6Var = (od6) obj;
            boolean a2 = od6Var.c.a(f);
            if (!od6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!od6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!od6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = od6Var.a;
            if (obj2 instanceof jnc) {
                if (!((jnc) obj2).a(f) && !z9) {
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
            this.a.C();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final od6 i(int i) {
        return (od6) this.b.get(i);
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
            od6 od6Var = (od6) obj;
            Object obj2 = od6Var.a;
            inc incVar = od6Var.f;
            jnc jncVar = od6Var.e;
            if (obj2 instanceof pd6) {
                pd6 pd6Var = (pd6) obj2;
                if (od6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = pd6Var.b(z2);
                int width = pd6Var.getWidth();
                int height = pd6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && od6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (jncVar.b(f, f2, f3, f4)) {
                        k();
                        jncVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (incVar.b(f5)) {
                        k();
                        incVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    jncVar.d(i, i2, i6, i7);
                    incVar.d(b);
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
                Object obj4 = ((od6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((od6) obj5).a;
        }
        qd6 qd6Var = this.d;
        if (z) {
            inc incVar2 = qd6Var.f;
            nd6 nd6Var = qd6Var.a;
            inc incVar3 = qd6Var.e;
            inc incVar4 = qd6Var.d;
            inc incVar5 = qd6Var.g;
            float f6 = i;
            if (incVar2.b(f6)) {
                k();
                qd6Var.f.c = f6;
            }
            float f7 = i2;
            if (incVar5.b(f7)) {
                k();
                incVar5.c = f7;
            }
            float f8 = i3;
            if (incVar4.b(f8)) {
                k();
                incVar4.c = f8;
            }
            float f9 = i4;
            if (incVar3.b(f9)) {
                k();
                incVar3.c = f9;
            }
            if (nd6Var.j()) {
                k();
                nd6Var.r();
                return;
            }
            return;
        }
        qd6Var.f.d(i);
        qd6Var.g.d(i2);
        qd6Var.d.d(i3);
        qd6Var.e.d(i4);
        qd6Var.a.e();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            qb4 qb4Var = this.c;
            if (qb4Var != null) {
                qb4Var.b();
                l(false);
                qb4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            od6 od6Var = (od6) arrayList.get(size);
            od6Var.a(z);
            if (od6Var.c() == 0.0f && od6Var.h) {
                arrayList.remove(size);
                Object obj = od6Var.a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        qd6 qd6Var = this.d;
        qd6Var.b.c(z);
        qd6Var.d.c(z);
        qd6Var.e.c(z);
        qd6Var.f.c(z);
        qd6Var.g.c(z);
        qd6Var.c.c(z);
        qd6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        qb4 qb4Var = this.c;
        qd6 qd6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (qb4Var != null) {
                qb4Var.b();
                l(false);
                qb4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((od6) arrayList2.get(size)).a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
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
                    od6 od6Var = new od6(arrayList.size(), obj2, true);
                    arrayList2.add(od6Var);
                    arrayList.add(od6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            qd6Var.a(i2, false);
            j(false);
            this.a.C();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((od6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    od6 od6Var2 = (od6) arrayList2.get(i5);
                    Object obj3 = od6Var2.a;
                    inc incVar = od6Var2.d;
                    inc incVar2 = od6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (incVar2.b(f)) {
                            k();
                            incVar2.c = f;
                        }
                        if (od6Var2.b != indexOf) {
                            od6Var2.b = indexOf;
                            if (!z5 && od6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (incVar.b(1.0f)) {
                            k();
                            incVar.c = 1.0f;
                            od6Var2.h = false;
                            arrayList.add(od6Var2);
                            qd6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (incVar.b(0.0f)) {
                        k();
                        incVar.c = 0.0f;
                        od6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(od6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, od6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            qd6Var.a(arrayList.size(), true);
                        } else {
                            id8.h();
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
                                if (((od6) obj5).a == null) {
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
                                if (obj4.equals(((od6) obj6).a)) {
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
                            od6 od6Var3 = new od6(i6, obj4, false);
                            od6Var3.d.c = 1.0f;
                            od6Var3.h = false;
                            arrayList2.add(od6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, od6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, od6Var3);
                                qd6Var.a(arrayList.size(), true);
                            } else {
                                gi6.j("Element already exists in list");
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
                        if (((od6) obj7).d.b(0.0f)) {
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
                        od6 od6Var4 = (od6) obj8;
                        if (od6Var4.d.b(0.0f)) {
                            k();
                            od6Var4.d.c = 0.0f;
                            od6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, od6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            qd6Var.a(arrayList.size(), true);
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
                if (qb4Var != null) {
                    qb4Var.a(1.0f);
                }
            } else if (qb4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    od6 od6Var5 = (od6) obj9;
                    inc incVar3 = od6Var5.d;
                    incVar3.b = incVar3.a;
                    inc incVar4 = od6Var5.c;
                    incVar4.b = incVar4.a;
                }
            }
        }
    }
}
