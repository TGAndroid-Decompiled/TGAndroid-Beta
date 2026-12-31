package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.telegram.tgnet.TLObject;
public final class ep6 extends mzg {
    public final ArrayList a;
    public urc b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final lp6 e = new lp6(new yj2((byte) 22), new Object());
    public final ArrayDeque f;

    public ep6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof cp6) {
                list.add(((cp6) obj).a);
            } else if (obj instanceof dp6) {
                C((dp6) obj, list, i);
            }
        }
    }

    public static int B(an6 an6Var) {
        pre preVar;
        String str;
        an6 an6Var2 = (an6) an6Var.c;
        if (an6Var2 instanceof d48) {
            an6 an6Var3 = (an6) an6Var2.c;
            if ((an6Var3 instanceof pre) && (str = (preVar = (pre) an6Var3).g) != null) {
                int i = 3;
                if (str.length() >= 3) {
                    int i2 = 0;
                    if (str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt = str.charAt(1);
                        if (charAt != ' ') {
                            if (charAt == 'x' || charAt == 'X') {
                                i2 = 1;
                            } else {
                                return -1;
                            }
                        }
                        if (str.length() > 3 && str.charAt(3) == ' ') {
                            i = 4;
                        }
                        preVar.g = str.substring(i);
                        return i2;
                    }
                    return -1;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public static void C(dp6 dp6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        urc l;
        sl5 sl5Var = dp6Var.a;
        ArrayList arrayList = dp6Var.c;
        String str2 = sl5Var.a;
        if (str2 == null) {
            lowerCase = "";
        } else {
            lowerCase = str2.toLowerCase();
        }
        if (i >= 64) {
            A(arrayList, list, i + 1);
            return;
        }
        switch (lowerCase.hashCode()) {
            case -1857640538:
                if (lowerCase.equals("summary")) {
                    return;
                }
                break;
            case -1268861541:
                str = "footer";
                lowerCase.equals(str);
                break;
            case -1221270899:
                str = "header";
                lowerCase.equals(str);
                break;
            case -732377866:
                str = "article";
                lowerCase.equals(str);
                break;
            case 112:
                str = "p";
                lowerCase.equals(str);
                break;
            case 99473:
                str = "div";
                lowerCase.equals(str);
                break;
            case 108835:
                str = "nav";
                lowerCase.equals(str);
                break;
            case 3343801:
                str = "main";
                lowerCase.equals(str);
                break;
            case 93111608:
                str = "aside";
                lowerCase.equals(str);
                break;
            case 1557721666:
                if (lowerCase.equals("details")) {
                    mkc mkcVar = new mkc();
                    Map map = sl5Var.c;
                    int i2 = 0;
                    if (map != null && map.containsKey("open")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mkcVar.open = z;
                    mkcVar.title = new urc();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z2 = obj instanceof dp6;
                        if (z2) {
                            dp6 dp6Var2 = (dp6) obj;
                            if ("summary".equalsIgnoreCase(dp6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, dp6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new urc();
                                } else {
                                    l = ip6.l(trim);
                                }
                                mkcVar.title = l;
                            }
                        }
                        if (obj instanceof cp6) {
                            arrayList2.add(((cp6) obj).a);
                        } else if (z2) {
                            C((dp6) obj, arrayList2, i + 1);
                        }
                    }
                    mkcVar.blocks.addAll(arrayList2);
                    list.add(mkcVar);
                    return;
                }
                break;
            case 1970241253:
                str = "section";
                lowerCase.equals(str);
                break;
        }
        A(arrayList, list, i + 1);
    }

    public static void w(StringBuilder sb, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof cp6) {
                wjc wjcVar = ((cp6) obj).a;
                if (wjcVar instanceof ilc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ip6.o(((ilc) wjcVar).text));
                } else if (wjcVar instanceof vkc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ip6.o(((vkc) wjcVar).text));
                } else if (wjcVar instanceof qlc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ip6.o(((qlc) wjcVar).text));
                }
            } else if (obj instanceof dp6) {
                w(sb, ((dp6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sl5 sl5Var = (sl5) it.next();
            arrayList.add(sl5Var);
            ArrayList arrayList2 = sl5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(em0 em0Var) {
        for (urc urcVar : ip6.p(ip6.n(em0Var, null))) {
            ?? tLObject = new TLObject();
            tLObject.text = urcVar;
            tLObject.caption_text = new urc();
            x(tLObject);
        }
    }

    @Override
    public final void b(o21 o21Var) {
        dlc dlcVar = new dlc();
        for (an6 an6Var = (an6) o21Var.c; an6Var != null; an6Var = (an6) an6Var.f) {
            if (an6Var instanceof ua6) {
                int B = B(an6Var);
                ?? tLObject = new TLObject();
                if (B >= 0) {
                    boolean z = true;
                    tLObject.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tLObject.checked = z;
                }
                tLObject.text = ip6.b(ip6.n(an6Var, dlcVar));
                dlcVar.items.add(tLObject);
            }
        }
        x(dlcVar);
    }

    @Override
    public final void f(dd4 dd4Var) {
        llc llcVar = new llc();
        llcVar.text = ip6.b(ip6.l(dd4Var.k));
        String str = dd4Var.j;
        if (str == null) {
            str = "";
        }
        llcVar.language = str;
        x(llcVar);
    }

    @Override
    public final void g(zi5 zi5Var) {
        urc b = ip6.b(ip6.n(zi5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (zi5Var.g) {
            case 1:
                ?? tLObject = new TLObject();
                tLObject.text = b;
                x(tLObject);
                return;
            case 2:
                ?? tLObject2 = new TLObject();
                tLObject2.text = b;
                x(tLObject2);
                return;
            case 3:
                ?? tLObject3 = new TLObject();
                tLObject3.text = b;
                x(tLObject3);
                return;
            case 4:
                ?? tLObject4 = new TLObject();
                tLObject4.text = b;
                x(tLObject4);
                return;
            case 5:
                ?? tLObject5 = new TLObject();
                tLObject5.text = b;
                x(tLObject5);
                return;
            case 6:
                ?? tLObject6 = new TLObject();
                tLObject6.text = b;
                x(tLObject6);
                return;
            default:
                ?? tLObject7 = new TLObject();
                tLObject7.text = b;
                x(tLObject7);
                return;
        }
    }

    @Override
    public final void h(pl5 pl5Var) {
        StringBuilder sb = this.d;
        String str = pl5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            qe4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(ss5 ss5Var) {
        llc llcVar = new llc();
        llcVar.text = ip6.b(ip6.l(ss5Var.g));
        llcVar.language = "";
        x(llcVar);
    }

    @Override
    public final void k(na6 na6Var) {
        boolean z;
        if (na6Var instanceof gpe) {
            slc slcVar = new slc();
            slcVar.bordered = true;
            slcVar.title = new urc();
            for (an6 an6Var = (an6) ((gpe) na6Var).c; an6Var != null; an6Var = (an6) an6Var.f) {
                boolean z2 = an6Var instanceof rpe;
                if (z2 || (an6Var instanceof ipe)) {
                    for (an6 an6Var2 = (an6) an6Var.c; an6Var2 != null; an6Var2 = (an6) an6Var2.f) {
                        if (an6Var2 instanceof hqe) {
                            ArrayList<lmc> arrayList = slcVar.rows;
                            lmc lmcVar = new lmc();
                            for (an6 an6Var3 = (an6) ((hqe) an6Var2).c; an6Var3 != null; an6Var3 = (an6) an6Var3.f) {
                                if (an6Var3 instanceof ppe) {
                                    ArrayList<kmc> arrayList2 = lmcVar.cells;
                                    ppe ppeVar = (ppe) an6Var3;
                                    ?? tLObject = new TLObject();
                                    if (!z2 && !ppeVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    tLObject.header = z;
                                    npe npeVar = ppeVar.h;
                                    if (npeVar == npe.b) {
                                        tLObject.align_center = true;
                                    } else if (npeVar == npe.c) {
                                        tLObject.align_right = true;
                                    }
                                    tLObject.text = ip6.b(ip6.n(ppeVar, null));
                                    tLObject.flags |= 128;
                                    arrayList2.add(tLObject);
                                }
                            }
                            arrayList.add(lmcVar);
                        }
                    }
                }
            }
            x(slcVar);
        } else if (na6Var instanceof my5) {
            ?? tLObject2 = new TLObject();
            tLObject2.text = ip6.h(((my5) na6Var).g);
            x(tLObject2);
        } else {
            v(na6Var);
        }
    }

    @Override
    public final void m(defpackage.f08 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep6.m(f08):void");
    }

    @Override
    public final void n(d48 d48Var) {
        for (urc urcVar : ip6.p(ip6.n(d48Var, null))) {
            ?? tLObject = new TLObject();
            tLObject.text = urcVar;
            x(tLObject);
        }
    }

    @Override
    public final void p(kue kueVar) {
        x(new TLObject());
    }

    public final void x(wjc wjcVar) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new cp6(length, wjcVar));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            lp6 lp6Var = this.e;
            int length = sb.length();
            sl5 sl5Var = lp6Var.b;
            while (true) {
                sl5 sl5Var2 = sl5Var.e;
                if (sl5Var2 == null) {
                    break;
                }
                sl5Var = sl5Var2;
            }
            if (length > -1) {
                sl5Var.b(length);
            }
            ArrayList arrayList2 = sl5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            lp6Var.b = new sl5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        ArrayList arrayList3 = new ArrayList();
        z(arrayList3, arrayList);
        HashMap hashMap = new HashMap();
        ArrayList arrayList4 = this.c;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList4.get(i);
            i++;
            cp6 cp6Var = (cp6) obj;
            hashMap.put(Integer.valueOf(cp6Var.b), cp6Var);
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(0);
        treeSet.add(Integer.valueOf(sb.length()));
        for (Integer num : hashMap.keySet()) {
            treeSet.add(num);
            treeSet.add(Integer.valueOf(num.intValue() + 1));
        }
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            sl5 sl5Var3 = (sl5) obj2;
            treeSet.add(Integer.valueOf(sl5Var3.b));
            treeSet.add(Integer.valueOf(sl5Var3.d));
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it = treeSet.iterator();
        Integer num2 = null;
        while (it.hasNext()) {
            Integer num3 = (Integer) it.next();
            if (num2 != null && num3.intValue() > num2.intValue()) {
                int intValue = num2.intValue();
                int intValue2 = num3.intValue();
                if (intValue2 - intValue == 1 && hashMap.containsKey(num2)) {
                    arrayList5.add((cp6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        ?? tLObject = new TLObject();
                        tLObject.text = ip6.b(ip6.l(trim));
                        arrayList5.add(new cp6(intValue, tLObject));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new ic6((byte) 7));
        dp6 dp6Var = new dp6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(dp6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            cp6 cp6Var2 = (cp6) obj3;
            while (i3 < arrayList3.size() && ((sl5) arrayList3.get(i3)).b <= cp6Var2.b) {
                int i5 = i3 + 1;
                sl5 sl5Var4 = (sl5) arrayList3.get(i3);
                int i6 = sl5Var4.d;
                int i7 = sl5Var4.b;
                if (i6 >= cp6Var2.b) {
                    while (arrayDeque.peek() != dp6Var && ((dp6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    dp6 dp6Var2 = new dp6(sl5Var4, sl5Var4.d);
                    ((dp6) arrayDeque.peek()).c.add(dp6Var2);
                    arrayDeque.push(dp6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != dp6Var && ((dp6) arrayDeque.peek()).b <= cp6Var2.b) {
                arrayDeque.pop();
            }
            wjc wjcVar = cp6Var2.a;
            ((dp6) arrayDeque.peek()).c.add(cp6Var2);
        }
        A(dp6Var.c, this.a, 0);
    }
}
