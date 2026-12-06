package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class ij9 implements fkc {
    public final byte a;
    public final pk9 b;
    public final String[] c;
    public final ArrayList d;

    public ij9(pk9 pk9Var, String[] strArr, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pk9Var;
        this.c = strArr;
        this.d = arrayList;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int intValue;
        int intValue2;
        String lowerCase;
        String str;
        boolean z;
        String str2;
        int i;
        byte b = this.a;
        boolean z2 = false;
        String str3 = " ";
        ArrayList arrayList = this.d;
        String[] strArr = this.c;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = (ArrayList) obj;
                hhc hhcVar = (hhc) obj2;
                pk9Var.getClass();
                String lowerCase2 = strArr[0].toLowerCase();
                String K3 = ul.K3(lowerCase2);
                gk9 gk9Var = pk9Var.e;
                boolean isEmpty = gk9Var.l.isEmpty();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                    boolean contains = gk9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                    boolean z3 = !contains;
                    if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(K3) || to9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(K3))) {
                        Integer num = (Integer) gk9Var.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                        if (num == null) {
                            intValue = 0;
                        } else {
                            intValue = num.intValue();
                        }
                        int i3 = qj9.b;
                        yfc L = yfc.L(qj9.class);
                        L.H = stargiftattributebackdrop;
                        L.m = lowerCase2;
                        L.A = intValue;
                        if (!TextUtils.isEmpty(lowerCase2)) {
                            if (!isEmpty && !contains) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                        L.M(z3);
                        arrayList2.add(L);
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(wj9.i(fg6.M0(2131749956, null)));
                    return;
                }
                return;
            case 1:
                ArrayList arrayList3 = (ArrayList) obj;
                hhc hhcVar2 = (hhc) obj2;
                pk9Var.getClass();
                String lowerCase3 = strArr[0].toLowerCase();
                String K32 = ul.K3(lowerCase3);
                gk9 gk9Var2 = pk9Var.e;
                boolean isEmpty2 = gk9Var2.k.isEmpty();
                int size2 = arrayList.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj4 = arrayList.get(i4);
                    i4++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj4;
                    boolean contains2 = gk9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                    boolean z4 = !contains2;
                    if (TextUtils.isEmpty(lowerCase3) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase3) || stargiftattributemodel.name.toLowerCase().startsWith(K32) || to9.t(" ", lowerCase3, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K32))) {
                        Integer num2 = (Integer) gk9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                        if (num2 == null) {
                            intValue2 = 0;
                        } else {
                            intValue2 = num2.intValue();
                        }
                        int i5 = ak9.b;
                        yfc L2 = yfc.L(ak9.class);
                        L2.H = stargiftattributemodel;
                        L2.m = lowerCase3;
                        L2.A = intValue2;
                        if (!TextUtils.isEmpty(lowerCase3)) {
                            if (!isEmpty2 && !contains2) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        L2.M(z4);
                        arrayList3.add(L2);
                    }
                }
                if (arrayList3.isEmpty()) {
                    arrayList3.add(wj9.i(fg6.M0(2131749950, null)));
                    return;
                }
                return;
            case 2:
                String str4 = " ";
                ArrayList arrayList4 = (ArrayList) obj;
                hhc hhcVar3 = (hhc) obj2;
                pk9Var.getClass();
                String lowerCase4 = strArr[0].toLowerCase();
                String K33 = ul.K3(lowerCase4);
                int size3 = arrayList.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj5 = arrayList.get(i6);
                    i6++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                    String str5 = starGift.title;
                    if (str5 == null) {
                        lowerCase = "";
                    } else {
                        lowerCase = str5.toLowerCase();
                    }
                    if (!TextUtils.isEmpty(lowerCase4) && !lowerCase.startsWith(lowerCase4) && !lowerCase.startsWith(K33)) {
                        str = str4;
                        if (!to9.t(str, lowerCase4, lowerCase) && !lowerCase.contains(str.concat(K33))) {
                            str4 = str;
                        }
                    } else {
                        str = str4;
                    }
                    int i7 = uj9.b;
                    yfc L3 = yfc.L(uj9.class);
                    L3.H = starGift;
                    L3.m = lowerCase4;
                    L3.M(pk9Var.e.b.contains(Long.valueOf(starGift.id)));
                    arrayList4.add(L3);
                    str4 = str;
                }
                if (arrayList4.isEmpty()) {
                    arrayList4.add(wj9.i(fg6.M0(2131749954, null)));
                    return;
                }
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                hhc hhcVar4 = (hhc) obj2;
                pk9Var.getClass();
                String lowerCase5 = strArr[0].toLowerCase();
                String K34 = ul.K3(lowerCase5);
                gk9 gk9Var3 = pk9Var.e;
                boolean isEmpty3 = gk9Var3.m.isEmpty();
                int size4 = arrayList.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj6 = arrayList.get(i8);
                    i8++;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj6;
                    boolean contains3 = gk9Var3.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                    boolean z5 = !contains3;
                    if (!TextUtils.isEmpty(lowerCase5) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase5) && !stargiftattributepattern.name.toLowerCase().startsWith(K34) && !to9.t(str3, lowerCase5, stargiftattributepattern.name.toLowerCase())) {
                        z = z2;
                        if (!stargiftattributepattern.name.toLowerCase().contains(str3.concat(K34))) {
                            str2 = str3;
                            z2 = z;
                            str3 = str2;
                        }
                    } else {
                        z = z2;
                    }
                    str2 = str3;
                    Integer num3 = (Integer) gk9Var3.p.get(Long.valueOf(stargiftattributepattern.document.id));
                    if (num3 == null) {
                        i = z;
                    } else {
                        i = num3.intValue();
                    }
                    int i9 = dk9.b;
                    yfc L4 = yfc.L(dk9.class);
                    L4.H = stargiftattributepattern;
                    L4.m = lowerCase5;
                    L4.A = i;
                    if (!TextUtils.isEmpty(lowerCase5)) {
                        if (!isEmpty3 && !contains3) {
                            z5 = true;
                        } else {
                            z5 = z;
                        }
                    }
                    L4.M(z5);
                    arrayList5.add(L4);
                    z2 = z;
                    str3 = str2;
                }
                if (arrayList5.isEmpty()) {
                    arrayList5.add(wj9.i(fg6.M0(2131749948, null)));
                    return;
                }
                return;
        }
    }
}
