package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class fa6 implements Iterable {
    public final ba6 a;
    public final z94 c;
    public final ea6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public fa6(ba6 ba6Var, Interpolator interpolator, long j) {
        this.a = ba6Var;
        this.d = new ea6(this, ba6Var);
        if (interpolator != null && j > 0) {
            this.c = new z94(0, new li4(this, (byte) 11), interpolator, j);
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
        ea6 ea6Var = this.d;
        boolean a = ea6Var.b.a(f);
        if (!ea6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!ea6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!ea6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!ea6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!ea6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!ea6Var.a.q(f) && !z5) {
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
            ca6 ca6Var = (ca6) obj;
            boolean a2 = ca6Var.c.a(f);
            if (!ca6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!ca6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!ca6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = ca6Var.a;
            if (obj2 instanceof bic) {
                if (!((bic) obj2).a(f) && !z9) {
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
            this.a.F();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final ca6 i(int i) {
        return (ca6) this.b.get(i);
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
            ca6 ca6Var = (ca6) obj;
            Object obj2 = ca6Var.a;
            aic aicVar = ca6Var.f;
            bic bicVar = ca6Var.e;
            if (obj2 instanceof da6) {
                da6 da6Var = (da6) obj2;
                if (ca6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = da6Var.b(z2);
                int width = da6Var.getWidth();
                int height = da6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && ca6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (bicVar.b(f, f2, f3, f4)) {
                        k();
                        bicVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (aicVar.b(f5)) {
                        k();
                        aicVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    bicVar.d(i, i2, i6, i7);
                    aicVar.d(b);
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
                Object obj4 = ((ca6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((ca6) obj5).a;
        }
        ea6 ea6Var = this.d;
        if (z) {
            aic aicVar2 = ea6Var.f;
            ba6 ba6Var = ea6Var.a;
            aic aicVar3 = ea6Var.e;
            aic aicVar4 = ea6Var.d;
            aic aicVar5 = ea6Var.g;
            float f6 = i;
            if (aicVar2.b(f6)) {
                k();
                ea6Var.f.c = f6;
            }
            float f7 = i2;
            if (aicVar5.b(f7)) {
                k();
                aicVar5.c = f7;
            }
            float f8 = i3;
            if (aicVar4.b(f8)) {
                k();
                aicVar4.c = f8;
            }
            float f9 = i4;
            if (aicVar3.b(f9)) {
                k();
                aicVar3.c = f9;
            }
            if (ba6Var.p()) {
                k();
                ba6Var.t();
                return;
            }
            return;
        }
        ea6Var.f.d(i);
        ea6Var.g.d(i2);
        ea6Var.d.d(i3);
        ea6Var.e.d(i4);
        ea6Var.a.d();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            z94 z94Var = this.c;
            if (z94Var != null) {
                z94Var.b();
                l(false);
                z94Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ca6 ca6Var = (ca6) arrayList.get(size);
            ca6Var.a(z);
            if (ca6Var.c() == 0.0f && ca6Var.h) {
                arrayList.remove(size);
                Object obj = ca6Var.a;
                if (obj instanceof bg3) {
                    ((bg3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        ea6 ea6Var = this.d;
        ea6Var.b.c(z);
        ea6Var.d.c(z);
        ea6Var.e.c(z);
        ea6Var.f.c(z);
        ea6Var.g.c(z);
        ea6Var.c.c(z);
        ea6Var.a.l(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        z94 z94Var = this.c;
        ea6 ea6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (z94Var != null) {
                z94Var.b();
                l(false);
                z94Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((ca6) arrayList2.get(size)).a;
                if (obj instanceof bg3) {
                    ((bg3) obj).a();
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
                    ca6 ca6Var = new ca6(arrayList.size(), obj2, true);
                    arrayList2.add(ca6Var);
                    arrayList.add(ca6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            ea6Var.a(i2, false);
            j(false);
            this.a.F();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((ca6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    ca6 ca6Var2 = (ca6) arrayList2.get(i5);
                    Object obj3 = ca6Var2.a;
                    aic aicVar = ca6Var2.d;
                    aic aicVar2 = ca6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (aicVar2.b(f)) {
                            k();
                            aicVar2.c = f;
                        }
                        if (ca6Var2.b != indexOf) {
                            ca6Var2.b = indexOf;
                            if (!z5 && ca6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (aicVar.b(1.0f)) {
                            k();
                            aicVar.c = 1.0f;
                            ca6Var2.h = false;
                            arrayList.add(ca6Var2);
                            ea6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (aicVar.b(0.0f)) {
                        k();
                        aicVar.c = 0.0f;
                        ca6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(ca6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, ca6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            ea6Var.a(arrayList.size(), true);
                        } else {
                            we8.d();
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
                                if (((ca6) obj5).a == null) {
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
                                if (obj4.equals(((ca6) obj6).a)) {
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
                            ca6 ca6Var3 = new ca6(i6, obj4, false);
                            ca6Var3.d.c = 1.0f;
                            ca6Var3.h = false;
                            arrayList2.add(ca6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, ca6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, ca6Var3);
                                ea6Var.a(arrayList.size(), true);
                            } else {
                                te6.j("Element already exists in list");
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
                        if (((ca6) obj7).d.b(0.0f)) {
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
                        ca6 ca6Var4 = (ca6) obj8;
                        if (ca6Var4.d.b(0.0f)) {
                            k();
                            ca6Var4.d.c = 0.0f;
                            ca6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, ca6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            ea6Var.a(arrayList.size(), true);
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
                if (z94Var != null) {
                    z94Var.a(1.0f);
                }
            } else if (z94Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    ca6 ca6Var5 = (ca6) obj9;
                    aic aicVar3 = ca6Var5.d;
                    aicVar3.b = aicVar3.a;
                    aic aicVar4 = ca6Var5.c;
                    aicVar4.b = aicVar4.a;
                }
            }
        }
    }
}
