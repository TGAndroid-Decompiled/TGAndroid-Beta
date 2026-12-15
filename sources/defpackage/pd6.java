package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class pd6 implements Iterable {
    public final ld6 a;
    public final ob4 c;
    public final od6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public pd6(ld6 ld6Var, Interpolator interpolator, long j) {
        this.a = ld6Var;
        this.d = new od6(this, ld6Var);
        if (interpolator != null && j > 0) {
            this.c = new ob4(0, new vl4(this, (byte) 12), interpolator, j);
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
        od6 od6Var = this.d;
        boolean a = od6Var.b.a(f);
        if (!od6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!od6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!od6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!od6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!od6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!od6Var.a.p(f) && !z5) {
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
            md6 md6Var = (md6) obj;
            boolean a2 = md6Var.c.a(f);
            if (!md6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!md6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!md6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = md6Var.a;
            if (obj2 instanceof cnc) {
                if (!((cnc) obj2).a(f) && !z9) {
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

    public final md6 i(int i) {
        return (md6) this.b.get(i);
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
            md6 md6Var = (md6) obj;
            Object obj2 = md6Var.a;
            bnc bncVar = md6Var.f;
            cnc cncVar = md6Var.e;
            if (obj2 instanceof nd6) {
                nd6 nd6Var = (nd6) obj2;
                if (md6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = nd6Var.b(z2);
                int width = nd6Var.getWidth();
                int height = nd6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && md6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (cncVar.b(f, f2, f3, f4)) {
                        k();
                        cncVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (bncVar.b(f5)) {
                        k();
                        bncVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    cncVar.d(i, i2, i6, i7);
                    bncVar.d(b);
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
                Object obj4 = ((md6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((md6) obj5).a;
        }
        od6 od6Var = this.d;
        if (z) {
            bnc bncVar2 = od6Var.f;
            ld6 ld6Var = od6Var.a;
            bnc bncVar3 = od6Var.e;
            bnc bncVar4 = od6Var.d;
            bnc bncVar5 = od6Var.g;
            float f6 = i;
            if (bncVar2.b(f6)) {
                k();
                od6Var.f.c = f6;
            }
            float f7 = i2;
            if (bncVar5.b(f7)) {
                k();
                bncVar5.c = f7;
            }
            float f8 = i3;
            if (bncVar4.b(f8)) {
                k();
                bncVar4.c = f8;
            }
            float f9 = i4;
            if (bncVar3.b(f9)) {
                k();
                bncVar3.c = f9;
            }
            if (ld6Var.j()) {
                k();
                ld6Var.r();
                return;
            }
            return;
        }
        od6Var.f.d(i);
        od6Var.g.d(i2);
        od6Var.d.d(i3);
        od6Var.e.d(i4);
        od6Var.a.e();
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
            md6 md6Var = (md6) arrayList.get(size);
            md6Var.a(z);
            if (md6Var.c() == 0.0f && md6Var.h) {
                arrayList.remove(size);
                Object obj = md6Var.a;
                if (obj instanceof qh3) {
                    ((qh3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        od6 od6Var = this.d;
        od6Var.b.c(z);
        od6Var.d.c(z);
        od6Var.e.c(z);
        od6Var.f.c(z);
        od6Var.g.c(z);
        od6Var.c.c(z);
        od6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        ob4 ob4Var = this.c;
        od6 od6Var = this.d;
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
                Object obj = ((md6) arrayList2.get(size)).a;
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
                    md6 md6Var = new md6(arrayList.size(), obj2, true);
                    arrayList2.add(md6Var);
                    arrayList.add(md6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            od6Var.a(i2, false);
            j(false);
            this.a.C();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((md6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    md6 md6Var2 = (md6) arrayList2.get(i5);
                    Object obj3 = md6Var2.a;
                    bnc bncVar = md6Var2.d;
                    bnc bncVar2 = md6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (bncVar2.b(f)) {
                            k();
                            bncVar2.c = f;
                        }
                        if (md6Var2.b != indexOf) {
                            md6Var2.b = indexOf;
                            if (!z5 && md6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (bncVar.b(1.0f)) {
                            k();
                            bncVar.c = 1.0f;
                            md6Var2.h = false;
                            arrayList.add(md6Var2);
                            od6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (bncVar.b(0.0f)) {
                        k();
                        bncVar.c = 0.0f;
                        md6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(md6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, md6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            od6Var.a(arrayList.size(), true);
                        } else {
                            fd8.h();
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
                                if (((md6) obj5).a == null) {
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
                                if (obj4.equals(((md6) obj6).a)) {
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
                            md6 md6Var3 = new md6(i6, obj4, false);
                            md6Var3.d.c = 1.0f;
                            md6Var3.h = false;
                            arrayList2.add(md6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, md6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, md6Var3);
                                od6Var.a(arrayList.size(), true);
                            } else {
                                ei6.j("Element already exists in list");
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
                        if (((md6) obj7).d.b(0.0f)) {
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
                        md6 md6Var4 = (md6) obj8;
                        if (md6Var4.d.b(0.0f)) {
                            k();
                            md6Var4.d.c = 0.0f;
                            md6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, md6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            od6Var.a(arrayList.size(), true);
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
                    md6 md6Var5 = (md6) obj9;
                    bnc bncVar3 = md6Var5.d;
                    bncVar3.b = bncVar3.a;
                    bnc bncVar4 = md6Var5.c;
                    bncVar4.b = bncVar4.a;
                }
            }
        }
    }
}
