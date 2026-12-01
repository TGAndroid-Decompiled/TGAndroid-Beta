package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class ch9 implements thc {
    public final byte a;
    public final ii9 b;
    public final vec[] c;

    public ch9(ii9 ii9Var, vec[] vecVarArr, byte b) {
        this.a = b;
        this.b = ii9Var;
        this.c = vecVarArr;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        vec[] vecVarArr = this.c;
        ii9 ii9Var = this.b;
        hdc hdcVar = (hdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                ii9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                zh9 zh9Var = ii9Var.e;
                boolean contains = zh9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = zh9Var.l;
                if (!contains) {
                    if (hashSet.isEmpty()) {
                        ArrayList arrayList = zh9Var.h;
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
                zh9Var.p();
                vec vecVar = vecVarArr[0];
                if (vecVar != null) {
                    vecVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                ii9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                zh9 zh9Var2 = ii9Var.e;
                boolean contains2 = zh9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = zh9Var2.k;
                if (!contains2) {
                    if (hashSet2.isEmpty()) {
                        ArrayList arrayList2 = zh9Var2.g;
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
                zh9Var2.p();
                vec vecVar2 = vecVarArr[0];
                if (vecVar2 != null) {
                    vecVar2.g3.O(true);
                    return;
                }
                return;
            case 2:
                ii9Var.l0(vecVarArr, hdcVar, view);
                return;
            default:
                ii9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                zh9 zh9Var3 = ii9Var.e;
                boolean contains3 = zh9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = zh9Var3.m;
                if (!contains3) {
                    if (hashSet3.isEmpty()) {
                        ArrayList arrayList3 = zh9Var3.i;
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
                zh9Var3.p();
                vec vecVar3 = vecVarArr[0];
                if (vecVar3 != null) {
                    vecVar3.g3.O(true);
                    return;
                }
                return;
        }
    }
}
