package defpackage;

import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;
public final class bf9 implements pfc {
    public final byte a;
    public final hg9 b;
    public final scc[] c;

    public bf9(hg9 hg9Var, scc[] sccVarArr, byte b) {
        this.a = b;
        this.b = hg9Var;
        this.c = sccVarArr;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        scc[] sccVarArr = this.c;
        hg9 hg9Var = this.b;
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                hg9Var.getClass();
                int i = ((TL_stars.starGiftAttributeBackdrop) ebcVar.H).backdrop_id;
                yf9 yf9Var = hg9Var.e;
                boolean contains = yf9Var.l.contains(Integer.valueOf(i));
                HashSet hashSet = yf9Var.l;
                if (!contains) {
                    if (hashSet.isEmpty()) {
                        ArrayList arrayList = yf9Var.h;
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
                yf9Var.p();
                scc sccVar = sccVarArr[0];
                if (sccVar != null) {
                    sccVar.g3.O(true);
                    return;
                }
                return;
            case 1:
                hg9Var.getClass();
                long j = ((TL_stars.starGiftAttributeModel) ebcVar.H).document.id;
                yf9 yf9Var2 = hg9Var.e;
                boolean contains2 = yf9Var2.k.contains(Long.valueOf(j));
                HashSet hashSet2 = yf9Var2.k;
                if (!contains2) {
                    if (hashSet2.isEmpty()) {
                        ArrayList arrayList2 = yf9Var2.g;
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
                yf9Var2.p();
                scc sccVar2 = sccVarArr[0];
                if (sccVar2 != null) {
                    sccVar2.g3.O(true);
                    return;
                }
                return;
            case 2:
                hg9Var.l0(sccVarArr, ebcVar, view);
                return;
            default:
                hg9Var.getClass();
                long j3 = ((TL_stars.starGiftAttributePattern) ebcVar.H).document.id;
                yf9 yf9Var3 = hg9Var.e;
                boolean contains3 = yf9Var3.m.contains(Long.valueOf(j3));
                HashSet hashSet3 = yf9Var3.m;
                if (!contains3) {
                    if (hashSet3.isEmpty()) {
                        ArrayList arrayList3 = yf9Var3.i;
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
                yf9Var3.p();
                scc sccVar3 = sccVarArr[0];
                if (sccVar3 != null) {
                    sccVar3.g3.O(true);
                    return;
                }
                return;
        }
    }
}
