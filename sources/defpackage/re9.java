package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class re9 implements efc {
    public final byte a;
    public final xf9 b;
    public final hcc[] c;

    public re9(xf9 xf9Var, hcc[] hccVarArr, byte b) {
        this.a = b;
        this.b = xf9Var;
        this.c = hccVarArr;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        hcc[] hccVarArr = this.c;
        xf9 xf9Var = this.b;
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                xf9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                of9 of9Var = xf9Var.e;
                boolean contains = of9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = of9Var.l;
                if (!contains) {
                    if (hashSet.isEmpty()) {
                        ArrayList arrayList = of9Var.h;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj3 = arrayList.get(i2);
                            i2++;
                            int i3 = ((TL_stars.starGiftAttributeBackdrop) obj3).backdrop_id;
                            if (i3 != i) {
                                hashSet.add(Integer.valueOf(i3));
                            }
                        }
                    } else {
                        hashSet.add(Integer.valueOf(i));
                    }
                } else {
                    hashSet.remove(Integer.valueOf(i));
                }
                of9Var.p();
                hcc hccVar = hccVarArr[0];
                if (hccVar != null) {
                    hccVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                xf9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                of9 of9Var2 = xf9Var.e;
                boolean contains2 = of9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = of9Var2.k;
                if (!contains2) {
                    if (hashSet2.isEmpty()) {
                        ArrayList arrayList2 = of9Var2.g;
                        int size2 = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj4 = arrayList2.get(i4);
                            i4++;
                            long j2 = ((TL_stars.starGiftAttributeModel) obj4).document.id;
                            if (j2 != j) {
                                hashSet2.add(Long.valueOf(j2));
                            }
                        }
                    } else {
                        hashSet2.add(Long.valueOf(j));
                    }
                } else {
                    hashSet2.remove(Long.valueOf(j));
                }
                of9Var2.p();
                hcc hccVar2 = hccVarArr[0];
                if (hccVar2 != null) {
                    hccVar2.g3.O(true);
                    return;
                }
                return;
            case 2:
                xf9Var.j0(hccVarArr, tacVar, view);
                return;
            default:
                xf9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                of9 of9Var3 = xf9Var.e;
                boolean contains3 = of9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = of9Var3.m;
                if (!contains3) {
                    if (hashSet3.isEmpty()) {
                        ArrayList arrayList3 = of9Var3.i;
                        int size3 = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj5 = arrayList3.get(i5);
                            i5++;
                            long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                            if (j4 != j3) {
                                hashSet3.add(Long.valueOf(j4));
                            }
                        }
                    } else {
                        hashSet3.add(Long.valueOf(j3));
                    }
                } else {
                    hashSet3.remove(Long.valueOf(j3));
                }
                of9Var3.p();
                hcc hccVar3 = hccVarArr[0];
                if (hccVar3 != null) {
                    hccVar3.g3.O(true);
                    return;
                }
                return;
        }
    }
}
