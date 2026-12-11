package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class tc6 implements Iterable {
    public final pc6 a;
    public final ab4 c;
    public final sc6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public tc6(pc6 pc6Var, Interpolator interpolator, long j) {
        this.a = pc6Var;
        this.d = new sc6(this, pc6Var);
        if (interpolator != null && j > 0) {
            this.c = new ab4(0, new fj4(this, (byte) 13), interpolator, j);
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
        sc6 sc6Var = this.d;
        boolean a = sc6Var.b.a(f);
        if (!sc6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!sc6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!sc6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!sc6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!sc6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!sc6Var.a.u(f) && !z5) {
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
            qc6 qc6Var = (qc6) obj;
            boolean a2 = qc6Var.c.a(f);
            if (!qc6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!qc6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!qc6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = qc6Var.a;
            if (obj2 instanceof jlc) {
                if (!((jlc) obj2).a(f) && !z9) {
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
            this.a.p0();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final qc6 i(int i) {
        return (qc6) this.b.get(i);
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
            qc6 qc6Var = (qc6) obj;
            Object obj2 = qc6Var.a;
            ilc ilcVar = qc6Var.f;
            jlc jlcVar = qc6Var.e;
            if (obj2 instanceof rc6) {
                rc6 rc6Var = (rc6) obj2;
                if (qc6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = rc6Var.b(z2);
                int width = rc6Var.getWidth();
                int height = rc6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && qc6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (jlcVar.b(f, f2, f3, f4)) {
                        k();
                        jlcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (ilcVar.b(f5)) {
                        k();
                        ilcVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    jlcVar.d(i, i2, i6, i7);
                    ilcVar.d(b);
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
                Object obj4 = ((qc6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((qc6) obj5).a;
        }
        sc6 sc6Var = this.d;
        if (z) {
            ilc ilcVar2 = sc6Var.f;
            pc6 pc6Var = sc6Var.a;
            ilc ilcVar3 = sc6Var.e;
            ilc ilcVar4 = sc6Var.d;
            ilc ilcVar5 = sc6Var.g;
            float f6 = i;
            if (ilcVar2.b(f6)) {
                k();
                sc6Var.f.c = f6;
            }
            float f7 = i2;
            if (ilcVar5.b(f7)) {
                k();
                ilcVar5.c = f7;
            }
            float f8 = i3;
            if (ilcVar4.b(f8)) {
                k();
                ilcVar4.c = f8;
            }
            float f9 = i4;
            if (ilcVar3.b(f9)) {
                k();
                ilcVar3.c = f9;
            }
            if (pc6Var.t()) {
                k();
                pc6Var.y();
                return;
            }
            return;
        }
        sc6Var.f.d(i);
        sc6Var.g.d(i2);
        sc6Var.d.d(i3);
        sc6Var.e.d(i4);
        sc6Var.a.a();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            ab4 ab4Var = this.c;
            if (ab4Var != null) {
                ab4Var.b();
                l(false);
                ab4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qc6 qc6Var = (qc6) arrayList.get(size);
            qc6Var.a(z);
            if (qc6Var.c() == 0.0f && qc6Var.h) {
                arrayList.remove(size);
                Object obj = qc6Var.a;
                if (obj instanceof eh3) {
                    ((eh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        sc6 sc6Var = this.d;
        sc6Var.b.c(z);
        sc6Var.d.c(z);
        sc6Var.e.c(z);
        sc6Var.f.c(z);
        sc6Var.g.c(z);
        sc6Var.c.c(z);
        sc6Var.a.r(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        ab4 ab4Var = this.c;
        sc6 sc6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ab4Var != null) {
                ab4Var.b();
                l(false);
                ab4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((qc6) arrayList2.get(size)).a;
                if (obj instanceof eh3) {
                    ((eh3) obj).a();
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
                    qc6 qc6Var = new qc6(arrayList.size(), obj2, true);
                    arrayList2.add(qc6Var);
                    arrayList.add(qc6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            sc6Var.a(i2, false);
            j(false);
            this.a.p0();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((qc6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    qc6 qc6Var2 = (qc6) arrayList2.get(i5);
                    Object obj3 = qc6Var2.a;
                    ilc ilcVar = qc6Var2.d;
                    ilc ilcVar2 = qc6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (ilcVar2.b(f)) {
                            k();
                            ilcVar2.c = f;
                        }
                        if (qc6Var2.b != indexOf) {
                            qc6Var2.b = indexOf;
                            if (!z5 && qc6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (ilcVar.b(1.0f)) {
                            k();
                            ilcVar.c = 1.0f;
                            qc6Var2.h = false;
                            arrayList.add(qc6Var2);
                            sc6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (ilcVar.b(0.0f)) {
                        k();
                        ilcVar.c = 0.0f;
                        qc6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(qc6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, qc6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            sc6Var.a(arrayList.size(), true);
                        } else {
                            dc8.i();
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
                                if (((qc6) obj5).a == null) {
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
                                if (obj4.equals(((qc6) obj6).a)) {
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
                            qc6 qc6Var3 = new qc6(i6, obj4, false);
                            qc6Var3.d.c = 1.0f;
                            qc6Var3.h = false;
                            arrayList2.add(qc6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, qc6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, qc6Var3);
                                sc6Var.a(arrayList.size(), true);
                            } else {
                                ih6.i("Element already exists in list");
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
                        if (((qc6) obj7).d.b(0.0f)) {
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
                        qc6 qc6Var4 = (qc6) obj8;
                        if (qc6Var4.d.b(0.0f)) {
                            k();
                            qc6Var4.d.c = 0.0f;
                            qc6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, qc6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            sc6Var.a(arrayList.size(), true);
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
                if (ab4Var != null) {
                    ab4Var.a(1.0f);
                }
            } else if (ab4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    qc6 qc6Var5 = (qc6) obj9;
                    ilc ilcVar3 = qc6Var5.d;
                    ilcVar3.b = ilcVar3.a;
                    ilc ilcVar4 = qc6Var5.c;
                    ilcVar4.b = ilcVar4.a;
                }
            }
        }
    }
}
