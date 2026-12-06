package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class pb6 implements Iterable {
    public final lb6 a;
    public final xa4 c;
    public final ob6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public pb6(lb6 lb6Var, Interpolator interpolator, long j) {
        this.a = lb6Var;
        this.d = new ob6(this, lb6Var);
        if (interpolator != null && j > 0) {
            this.c = new xa4(0, new xu4(this, (byte) 8), interpolator, j);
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
        ob6 ob6Var = this.d;
        boolean a = ob6Var.b.a(f);
        if (!ob6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!ob6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!ob6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!ob6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!ob6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!ob6Var.a.v(f) && !z5) {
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
            mb6 mb6Var = (mb6) obj;
            boolean a2 = mb6Var.c.a(f);
            if (!mb6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!mb6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!mb6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = mb6Var.a;
            if (obj2 instanceof ykc) {
                if (!((ykc) obj2).a(f) && !z9) {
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
            this.a.q0();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final mb6 i(int i) {
        return (mb6) this.b.get(i);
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
            mb6 mb6Var = (mb6) obj;
            Object obj2 = mb6Var.a;
            xkc xkcVar = mb6Var.f;
            ykc ykcVar = mb6Var.e;
            if (obj2 instanceof nb6) {
                nb6 nb6Var = (nb6) obj2;
                if (mb6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = nb6Var.b(z2);
                int width = nb6Var.getWidth();
                int height = nb6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && mb6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (ykcVar.b(f, f2, f3, f4)) {
                        k();
                        ykcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (xkcVar.b(f5)) {
                        k();
                        xkcVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    ykcVar.d(i, i2, i6, i7);
                    xkcVar.d(b);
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
                Object obj4 = ((mb6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((mb6) obj5).a;
        }
        ob6 ob6Var = this.d;
        if (z) {
            xkc xkcVar2 = ob6Var.f;
            lb6 lb6Var = ob6Var.a;
            xkc xkcVar3 = ob6Var.e;
            xkc xkcVar4 = ob6Var.d;
            xkc xkcVar5 = ob6Var.g;
            float f6 = i;
            if (xkcVar2.b(f6)) {
                k();
                ob6Var.f.c = f6;
            }
            float f7 = i2;
            if (xkcVar5.b(f7)) {
                k();
                xkcVar5.c = f7;
            }
            float f8 = i3;
            if (xkcVar4.b(f8)) {
                k();
                xkcVar4.c = f8;
            }
            float f9 = i4;
            if (xkcVar3.b(f9)) {
                k();
                xkcVar3.c = f9;
            }
            if (lb6Var.u()) {
                k();
                lb6Var.z();
                return;
            }
            return;
        }
        ob6Var.f.d(i);
        ob6Var.g.d(i2);
        ob6Var.d.d(i3);
        ob6Var.e.d(i4);
        ob6Var.a.a();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            xa4 xa4Var = this.c;
            if (xa4Var != null) {
                xa4Var.b();
                l(false);
                xa4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            mb6 mb6Var = (mb6) arrayList.get(size);
            mb6Var.a(z);
            if (mb6Var.c() == 0.0f && mb6Var.h) {
                arrayList.remove(size);
                Object obj = mb6Var.a;
                if (obj instanceof ah3) {
                    ((ah3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        ob6 ob6Var = this.d;
        ob6Var.b.c(z);
        ob6Var.d.c(z);
        ob6Var.e.c(z);
        ob6Var.f.c(z);
        ob6Var.g.c(z);
        ob6Var.c.c(z);
        ob6Var.a.s(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        xa4 xa4Var = this.c;
        ob6 ob6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (xa4Var != null) {
                xa4Var.b();
                l(false);
                xa4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((mb6) arrayList2.get(size)).a;
                if (obj instanceof ah3) {
                    ((ah3) obj).a();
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
                    mb6 mb6Var = new mb6(arrayList.size(), obj2, true);
                    arrayList2.add(mb6Var);
                    arrayList.add(mb6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            ob6Var.a(i2, false);
            j(false);
            this.a.q0();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((mb6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    mb6 mb6Var2 = (mb6) arrayList2.get(i5);
                    Object obj3 = mb6Var2.a;
                    xkc xkcVar = mb6Var2.d;
                    xkc xkcVar2 = mb6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (xkcVar2.b(f)) {
                            k();
                            xkcVar2.c = f;
                        }
                        if (mb6Var2.b != indexOf) {
                            mb6Var2.b = indexOf;
                            if (!z5 && mb6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (xkcVar.b(1.0f)) {
                            k();
                            xkcVar.c = 1.0f;
                            mb6Var2.h = false;
                            arrayList.add(mb6Var2);
                            ob6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (xkcVar.b(0.0f)) {
                        k();
                        xkcVar.c = 0.0f;
                        mb6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(mb6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, mb6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            ob6Var.a(arrayList.size(), true);
                        } else {
                            hb8.i();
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
                                if (((mb6) obj5).a == null) {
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
                                if (obj4.equals(((mb6) obj6).a)) {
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
                            mb6 mb6Var3 = new mb6(i6, obj4, false);
                            mb6Var3.d.c = 1.0f;
                            mb6Var3.h = false;
                            arrayList2.add(mb6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, mb6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, mb6Var3);
                                ob6Var.a(arrayList.size(), true);
                            } else {
                                eg6.i("Element already exists in list");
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
                        if (((mb6) obj7).d.b(0.0f)) {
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
                        mb6 mb6Var4 = (mb6) obj8;
                        if (mb6Var4.d.b(0.0f)) {
                            k();
                            mb6Var4.d.c = 0.0f;
                            mb6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, mb6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            ob6Var.a(arrayList.size(), true);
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
                if (xa4Var != null) {
                    xa4Var.a(1.0f);
                }
            } else if (xa4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    mb6 mb6Var5 = (mb6) obj9;
                    xkc xkcVar3 = mb6Var5.d;
                    xkcVar3.b = xkcVar3.a;
                    xkc xkcVar4 = mb6Var5.c;
                    xkcVar4.b = xkcVar4.a;
                }
            }
        }
    }
}
