package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class bh9 implements ohc {
    public final byte a;
    public final ii9 b;
    public final String[] c;
    public final ArrayList d;

    public bh9(ii9 ii9Var, String[] strArr, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ii9Var;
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
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = (ArrayList) obj;
                qec qecVar = (qec) obj2;
                ii9Var.getClass();
                String lowerCase2 = strArr[0].toLowerCase();
                String J3 = gl.J3(lowerCase2);
                zh9 zh9Var = ii9Var.e;
                boolean isEmpty = zh9Var.l.isEmpty();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj3;
                    boolean contains = zh9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                    boolean z3 = !contains;
                    if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(J3))) {
                        Integer num = (Integer) zh9Var.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                        if (num == null) {
                            intValue = 0;
                        } else {
                            intValue = num.intValue();
                        }
                        int i3 = jh9.b;
                        hdc L = hdc.L(jh9.class);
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
                    arrayList2.add(ph9.i(ue6.M0(2131749955, null)));
                    return;
                }
                return;
            case 1:
                ArrayList arrayList3 = (ArrayList) obj;
                qec qecVar2 = (qec) obj2;
                ii9Var.getClass();
                String lowerCase3 = strArr[0].toLowerCase();
                String J32 = gl.J3(lowerCase3);
                zh9 zh9Var2 = ii9Var.e;
                boolean isEmpty2 = zh9Var2.k.isEmpty();
                int size2 = arrayList.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj4 = arrayList.get(i4);
                    i4++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj4;
                    boolean contains2 = zh9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                    boolean z4 = !contains2;
                    if (TextUtils.isEmpty(lowerCase3) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase3) || stargiftattributemodel.name.toLowerCase().startsWith(J32) || nm9.s(" ", lowerCase3, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J32))) {
                        Integer num2 = (Integer) zh9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                        if (num2 == null) {
                            intValue2 = 0;
                        } else {
                            intValue2 = num2.intValue();
                        }
                        int i5 = th9.b;
                        hdc L2 = hdc.L(th9.class);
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
                    arrayList3.add(ph9.i(ue6.M0(2131749949, null)));
                    return;
                }
                return;
            case 2:
                String str4 = " ";
                ArrayList arrayList4 = (ArrayList) obj;
                qec qecVar3 = (qec) obj2;
                ii9Var.getClass();
                String lowerCase4 = strArr[0].toLowerCase();
                String J33 = gl.J3(lowerCase4);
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
                    if (!TextUtils.isEmpty(lowerCase4) && !lowerCase.startsWith(lowerCase4) && !lowerCase.startsWith(J33)) {
                        str = str4;
                        if (!nm9.s(str, lowerCase4, lowerCase) && !lowerCase.contains(str.concat(J33))) {
                            str4 = str;
                        }
                    } else {
                        str = str4;
                    }
                    int i7 = nh9.b;
                    hdc L3 = hdc.L(nh9.class);
                    L3.H = starGift;
                    L3.m = lowerCase4;
                    L3.M(ii9Var.e.b.contains(Long.valueOf(starGift.id)));
                    arrayList4.add(L3);
                    str4 = str;
                }
                if (arrayList4.isEmpty()) {
                    arrayList4.add(ph9.i(ue6.M0(2131749953, null)));
                    return;
                }
                return;
            default:
                ArrayList arrayList5 = (ArrayList) obj;
                qec qecVar4 = (qec) obj2;
                ii9Var.getClass();
                String lowerCase5 = strArr[0].toLowerCase();
                String J34 = gl.J3(lowerCase5);
                zh9 zh9Var3 = ii9Var.e;
                boolean isEmpty3 = zh9Var3.m.isEmpty();
                int size4 = arrayList.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj6 = arrayList.get(i8);
                    i8++;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj6;
                    boolean contains3 = zh9Var3.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                    boolean z5 = !contains3;
                    if (!TextUtils.isEmpty(lowerCase5) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase5) && !stargiftattributepattern.name.toLowerCase().startsWith(J34) && !nm9.s(str3, lowerCase5, stargiftattributepattern.name.toLowerCase())) {
                        z = z2;
                        if (!stargiftattributepattern.name.toLowerCase().contains(str3.concat(J34))) {
                            str2 = str3;
                            z2 = z;
                            str3 = str2;
                        }
                    } else {
                        z = z2;
                    }
                    str2 = str3;
                    Integer num3 = (Integer) zh9Var3.p.get(Long.valueOf(stargiftattributepattern.document.id));
                    if (num3 == null) {
                        i = z;
                    } else {
                        i = num3.intValue();
                    }
                    int i9 = wh9.b;
                    hdc L4 = hdc.L(wh9.class);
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
                    arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                    return;
                }
                return;
        }
    }
}
