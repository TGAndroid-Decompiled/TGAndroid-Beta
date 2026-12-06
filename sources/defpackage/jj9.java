package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class jj9 implements kkc {
    public final byte a;
    public final pk9 b;
    public final mhc[] c;

    public jj9(pk9 pk9Var, mhc[] mhcVarArr, byte b) {
        this.a = b;
        this.b = pk9Var;
        this.c = mhcVarArr;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        mhc[] mhcVarArr = this.c;
        pk9 pk9Var = this.b;
        yfc yfcVar = (yfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                pk9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) yfcVar.H).backdrop_id;
                gk9 gk9Var = pk9Var.e;
                boolean contains = gk9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = gk9Var.l;
                if (!contains) {
                    if (hashSet.isEmpty()) {
                        ArrayList arrayList = gk9Var.h;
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
                gk9Var.p();
                mhc mhcVar = mhcVarArr[0];
                if (mhcVar != null) {
                    mhcVar.h3.O(true);
                    return;
                }
                return;
            case 1:
                pk9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) yfcVar.H).document.id;
                gk9 gk9Var2 = pk9Var.e;
                boolean contains2 = gk9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = gk9Var2.k;
                if (!contains2) {
                    if (hashSet2.isEmpty()) {
                        ArrayList arrayList2 = gk9Var2.g;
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
                gk9Var2.p();
                mhc mhcVar2 = mhcVarArr[0];
                if (mhcVar2 != null) {
                    mhcVar2.h3.O(true);
                    return;
                }
                return;
            case 2:
                pk9Var.l0(mhcVarArr, yfcVar, view);
                return;
            default:
                pk9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) yfcVar.H).document.id;
                gk9 gk9Var3 = pk9Var.e;
                boolean contains3 = gk9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = gk9Var3.m;
                if (!contains3) {
                    if (hashSet3.isEmpty()) {
                        ArrayList arrayList3 = gk9Var3.i;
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
                gk9Var3.p();
                mhc mhcVar3 = mhcVarArr[0];
                if (mhcVar3 != null) {
                    mhcVar3.h3.O(true);
                    return;
                }
                return;
        }
    }
}
