package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class sd6 implements Iterable {
    public final od6 a;
    public final rb4 c;
    public final rd6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public sd6(od6 od6Var, Interpolator interpolator, long j) {
        this.a = od6Var;
        this.d = new rd6(this, od6Var);
        if (interpolator != null && j > 0) {
            this.c = new rb4(0, new yl4(this, (byte) 12), interpolator, j);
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
        rd6 rd6Var = this.d;
        boolean a = rd6Var.b.a(f);
        if (!rd6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!rd6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!rd6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!rd6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!rd6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!rd6Var.a.p(f) && !z5) {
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
            pd6 pd6Var = (pd6) obj;
            boolean a2 = pd6Var.c.a(f);
            if (!pd6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!pd6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!pd6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = pd6Var.a;
            if (obj2 instanceof lnc) {
                if (!((lnc) obj2).a(f) && !z9) {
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

    public final pd6 i(int i) {
        return (pd6) this.b.get(i);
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
            pd6 pd6Var = (pd6) obj;
            Object obj2 = pd6Var.a;
            knc kncVar = pd6Var.f;
            lnc lncVar = pd6Var.e;
            if (obj2 instanceof qd6) {
                qd6 qd6Var = (qd6) obj2;
                if (pd6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = qd6Var.b(z2);
                int width = qd6Var.getWidth();
                int height = qd6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && pd6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (lncVar.b(f, f2, f3, f4)) {
                        k();
                        lncVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (kncVar.b(f5)) {
                        k();
                        kncVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    lncVar.d(i, i2, i6, i7);
                    kncVar.d(b);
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
                Object obj4 = ((pd6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((pd6) obj5).a;
        }
        rd6 rd6Var = this.d;
        if (z) {
            knc kncVar2 = rd6Var.f;
            od6 od6Var = rd6Var.a;
            knc kncVar3 = rd6Var.e;
            knc kncVar4 = rd6Var.d;
            knc kncVar5 = rd6Var.g;
            float f6 = i;
            if (kncVar2.b(f6)) {
                k();
                rd6Var.f.c = f6;
            }
            float f7 = i2;
            if (kncVar5.b(f7)) {
                k();
                kncVar5.c = f7;
            }
            float f8 = i3;
            if (kncVar4.b(f8)) {
                k();
                kncVar4.c = f8;
            }
            float f9 = i4;
            if (kncVar3.b(f9)) {
                k();
                kncVar3.c = f9;
            }
            if (od6Var.j()) {
                k();
                od6Var.r();
                return;
            }
            return;
        }
        rd6Var.f.d(i);
        rd6Var.g.d(i2);
        rd6Var.d.d(i3);
        rd6Var.e.d(i4);
        rd6Var.a.e();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            rb4 rb4Var = this.c;
            if (rb4Var != null) {
                rb4Var.b();
                l(false);
                rb4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pd6 pd6Var = (pd6) arrayList.get(size);
            pd6Var.a(z);
            if (pd6Var.c() == 0.0f && pd6Var.h) {
                arrayList.remove(size);
                Object obj = pd6Var.a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        rd6 rd6Var = this.d;
        rd6Var.b.c(z);
        rd6Var.d.c(z);
        rd6Var.e.c(z);
        rd6Var.f.c(z);
        rd6Var.g.c(z);
        rd6Var.c.c(z);
        rd6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        rb4 rb4Var = this.c;
        rd6 rd6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (rb4Var != null) {
                rb4Var.b();
                l(false);
                rb4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((pd6) arrayList2.get(size)).a;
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
                    pd6 pd6Var = new pd6(arrayList.size(), obj2, true);
                    arrayList2.add(pd6Var);
                    arrayList.add(pd6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            rd6Var.a(i2, false);
            j(false);
            this.a.C();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((pd6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    pd6 pd6Var2 = (pd6) arrayList2.get(i5);
                    Object obj3 = pd6Var2.a;
                    knc kncVar = pd6Var2.d;
                    knc kncVar2 = pd6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (kncVar2.b(f)) {
                            k();
                            kncVar2.c = f;
                        }
                        if (pd6Var2.b != indexOf) {
                            pd6Var2.b = indexOf;
                            if (!z5 && pd6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (kncVar.b(1.0f)) {
                            k();
                            kncVar.c = 1.0f;
                            pd6Var2.h = false;
                            arrayList.add(pd6Var2);
                            rd6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (kncVar.b(0.0f)) {
                        k();
                        kncVar.c = 0.0f;
                        pd6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(pd6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, pd6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            rd6Var.a(arrayList.size(), true);
                        } else {
                            jd8.h();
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
                                if (((pd6) obj5).a == null) {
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
                                if (obj4.equals(((pd6) obj6).a)) {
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
                            pd6 pd6Var3 = new pd6(i6, obj4, false);
                            pd6Var3.d.c = 1.0f;
                            pd6Var3.h = false;
                            arrayList2.add(pd6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, pd6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, pd6Var3);
                                rd6Var.a(arrayList.size(), true);
                            } else {
                                hi6.j("Element already exists in list");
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
                        if (((pd6) obj7).d.b(0.0f)) {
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
                        pd6 pd6Var4 = (pd6) obj8;
                        if (pd6Var4.d.b(0.0f)) {
                            k();
                            pd6Var4.d.c = 0.0f;
                            pd6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, pd6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            rd6Var.a(arrayList.size(), true);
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
                if (rb4Var != null) {
                    rb4Var.a(1.0f);
                }
            } else if (rb4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    pd6 pd6Var5 = (pd6) obj9;
                    knc kncVar3 = pd6Var5.d;
                    kncVar3.b = kncVar3.a;
                    knc kncVar4 = pd6Var5.c;
                    kncVar4.b = kncVar4.a;
                }
            }
        }
    }
}
