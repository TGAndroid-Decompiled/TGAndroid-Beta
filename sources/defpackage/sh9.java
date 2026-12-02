package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class sh9 implements oic {
    public final byte a;
    public final yi9 b;
    public final qfc[] c;

    public sh9(yi9 yi9Var, qfc[] qfcVarArr, byte b) {
        this.a = b;
        this.b = yi9Var;
        this.c = qfcVarArr;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        qfc[] qfcVarArr = this.c;
        yi9 yi9Var = this.b;
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                yi9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                pi9 pi9Var = yi9Var.e;
                boolean contains = pi9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = pi9Var.l;
                if (!contains) {
                    if (hashSet.isEmpty()) {
                        ArrayList arrayList = pi9Var.h;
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
                pi9Var.p();
                qfc qfcVar = qfcVarArr[0];
                if (qfcVar != null) {
                    qfcVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                yi9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                pi9 pi9Var2 = yi9Var.e;
                boolean contains2 = pi9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = pi9Var2.k;
                if (!contains2) {
                    if (hashSet2.isEmpty()) {
                        ArrayList arrayList2 = pi9Var2.g;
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
                pi9Var2.p();
                qfc qfcVar2 = qfcVarArr[0];
                if (qfcVar2 != null) {
                    qfcVar2.g3.O(true);
                    return;
                }
                return;
            case 2:
                yi9Var.l0(qfcVarArr, cecVar, view);
                return;
            default:
                yi9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                pi9 pi9Var3 = yi9Var.e;
                boolean contains3 = pi9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = pi9Var3.m;
                if (!contains3) {
                    if (hashSet3.isEmpty()) {
                        ArrayList arrayList3 = pi9Var3.i;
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
                pi9Var3.p();
                qfc qfcVar3 = qfcVarArr[0];
                if (qfcVar3 != null) {
                    qfcVar3.g3.O(true);
                    return;
                }
                return;
        }
    }
}
