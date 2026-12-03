package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class rh9 implements nic {
    public final byte a;
    public final xi9 b;
    public final pfc[] c;

    public rh9(xi9 xi9Var, pfc[] pfcVarArr, byte b) {
        this.a = b;
        this.b = xi9Var;
        this.c = pfcVarArr;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        pfc[] pfcVarArr = this.c;
        xi9 xi9Var = this.b;
        bec becVar = (bec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                xi9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                oi9 oi9Var = xi9Var.e;
                boolean contains = oi9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = oi9Var.l;
                if (!contains) {
                    if (hashSet.isEmpty()) {
                        ArrayList arrayList = oi9Var.h;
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
                oi9Var.p();
                pfc pfcVar = pfcVarArr[0];
                if (pfcVar != null) {
                    pfcVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                xi9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                oi9 oi9Var2 = xi9Var.e;
                boolean contains2 = oi9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = oi9Var2.k;
                if (!contains2) {
                    if (hashSet2.isEmpty()) {
                        ArrayList arrayList2 = oi9Var2.g;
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
                oi9Var2.p();
                pfc pfcVar2 = pfcVarArr[0];
                if (pfcVar2 != null) {
                    pfcVar2.g3.O(true);
                    return;
                }
                return;
            case 2:
                xi9Var.l0(pfcVarArr, becVar, view);
                return;
            default:
                xi9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                oi9 oi9Var3 = xi9Var.e;
                boolean contains3 = oi9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = oi9Var3.m;
                if (!contains3) {
                    if (hashSet3.isEmpty()) {
                        ArrayList arrayList3 = oi9Var3.i;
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
                oi9Var3.p();
                pfc pfcVar3 = pfcVarArr[0];
                if (pfcVar3 != null) {
                    pfcVar3.g3.O(true);
                    return;
                }
                return;
        }
    }
}
