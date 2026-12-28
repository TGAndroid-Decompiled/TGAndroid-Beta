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
import org.telegram.tgnet.tl.TL_iv;
public final class sr6 extends eog {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final zr6 e = new zr6(new chi((byte) 21), new Object());
    public final ArrayDeque f;

    public sr6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof qr6) {
                list.add(((qr6) obj).a);
            } else if (obj instanceof rr6) {
                C((rr6) obj, list, i);
            }
        }
    }

    public static int B(wp6 wp6Var) {
        rfe rfeVar;
        String str;
        wp6 wp6Var2 = (wp6) wp6Var.c;
        if (wp6Var2 instanceof v68) {
            wp6 wp6Var3 = (wp6) wp6Var2.c;
            if ((wp6Var3 instanceof rfe) && (str = (rfeVar = (rfe) wp6Var3).g) != null) {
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
                        rfeVar.g = str.substring(i);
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

    public static void C(rr6 rr6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        uo5 uo5Var = rr6Var.a;
        ArrayList arrayList = rr6Var.c;
        String str2 = uo5Var.a;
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
                    TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
                    Map map = uo5Var.c;
                    int i2 = 0;
                    if (map != null && map.containsKey("open")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pageblockdetails.open = z;
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z2 = obj instanceof rr6;
                        if (z2) {
                            rr6 rr6Var2 = (rr6) obj;
                            if ("summary".equalsIgnoreCase(rr6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, rr6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = wr6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof qr6) {
                            arrayList2.add(((qr6) obj).a);
                        } else if (z2) {
                            C((rr6) obj, arrayList2, i + 1);
                        }
                    }
                    pageblockdetails.blocks.addAll(arrayList2);
                    list.add(pageblockdetails);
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
            if (obj instanceof qr6) {
                TL_iv.PageBlock pageBlock = ((qr6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(wr6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(wr6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(wr6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof rr6) {
                w(sb, ((rr6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uo5 uo5Var = (uo5) it.next();
            arrayList.add(uo5Var);
            ArrayList arrayList2 = uo5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(km0 km0Var) {
        for (TL_iv.RichText richText : wr6.p(wr6.n(km0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(z21 z21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (wp6 wp6Var = (wp6) z21Var.c; wp6Var != null; wp6Var = (wp6) wp6Var.f) {
            if (wp6Var instanceof ee6) {
                int B = B(wp6Var);
                ?? tLObject = new TLObject();
                if (B >= 0) {
                    boolean z = true;
                    tLObject.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tLObject.checked = z;
                }
                tLObject.text = wr6.b(wr6.n(wp6Var, pageblocklist));
                pageblocklist.items.add(tLObject);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(ff4 ff4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = wr6.b(wr6.l(ff4Var.k));
        String str = ff4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(bm5 bm5Var) {
        TL_iv.RichText b = wr6.b(wr6.n(bm5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (bm5Var.g) {
            case 1:
                TL_iv.pageBlockHeading1 pageblockheading1 = new TL_iv.pageBlockHeading1();
                pageblockheading1.text = b;
                x(pageblockheading1);
                return;
            case 2:
                TL_iv.pageBlockHeading2 pageblockheading2 = new TL_iv.pageBlockHeading2();
                pageblockheading2.text = b;
                x(pageblockheading2);
                return;
            case 3:
                TL_iv.pageBlockHeading3 pageblockheading3 = new TL_iv.pageBlockHeading3();
                pageblockheading3.text = b;
                x(pageblockheading3);
                return;
            case 4:
                TL_iv.pageBlockHeading4 pageblockheading4 = new TL_iv.pageBlockHeading4();
                pageblockheading4.text = b;
                x(pageblockheading4);
                return;
            case 5:
                TL_iv.pageBlockHeading5 pageblockheading5 = new TL_iv.pageBlockHeading5();
                pageblockheading5.text = b;
                x(pageblockheading5);
                return;
            case 6:
                TL_iv.pageBlockHeading6 pageblockheading6 = new TL_iv.pageBlockHeading6();
                pageblockheading6.text = b;
                x(pageblockheading6);
                return;
            default:
                TL_iv.pageBlockHeader pageblockheader = new TL_iv.pageBlockHeader();
                pageblockheader.text = b;
                x(pageblockheader);
                return;
        }
    }

    @Override
    public final void h(ro5 ro5Var) {
        StringBuilder sb = this.d;
        String str = ro5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            tg4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(aw5 aw5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = wr6.b(wr6.l(aw5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(xd6 xd6Var) {
        boolean z;
        if (xd6Var instanceof hde) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (wp6 wp6Var = (wp6) ((hde) xd6Var).c; wp6Var != null; wp6Var = (wp6) wp6Var.f) {
                boolean z2 = wp6Var instanceof sde;
                if (z2 || (wp6Var instanceof jde)) {
                    for (wp6 wp6Var2 = (wp6) wp6Var.c; wp6Var2 != null; wp6Var2 = (wp6) wp6Var2.f) {
                        if (wp6Var2 instanceof iee) {
                            ArrayList<rhc> arrayList = pageblocktable.rows;
                            rhc rhcVar = new rhc();
                            for (wp6 wp6Var3 = (wp6) ((iee) wp6Var2).c; wp6Var3 != null; wp6Var3 = (wp6) wp6Var3.f) {
                                if (wp6Var3 instanceof qde) {
                                    ArrayList<qhc> arrayList2 = rhcVar.cells;
                                    qde qdeVar = (qde) wp6Var3;
                                    ?? tLObject = new TLObject();
                                    if (!z2 && !qdeVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    tLObject.header = z;
                                    ode odeVar = qdeVar.h;
                                    if (odeVar == ode.b) {
                                        tLObject.align_center = true;
                                    } else if (odeVar == ode.c) {
                                        tLObject.align_right = true;
                                    }
                                    tLObject.text = wr6.b(wr6.n(qdeVar, null));
                                    tLObject.flags |= 128;
                                    arrayList2.add(tLObject);
                                }
                            }
                            arrayList.add(rhcVar);
                        }
                    }
                }
            }
            x(pageblocktable);
        } else if (xd6Var instanceof w16) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = wr6.h(((w16) xd6Var).g);
            x(pageblockparagraph);
        } else {
            v(xd6Var);
        }
    }

    @Override
    public final void m(defpackage.y28 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.m(y28):void");
    }

    @Override
    public final void n(v68 v68Var) {
        for (TL_iv.RichText richText : wr6.p(wr6.n(v68Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(kie kieVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new qr6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            zr6 zr6Var = this.e;
            int length = sb.length();
            uo5 uo5Var = zr6Var.b;
            while (true) {
                uo5 uo5Var2 = uo5Var.e;
                if (uo5Var2 == null) {
                    break;
                }
                uo5Var = uo5Var2;
            }
            if (length > -1) {
                uo5Var.b(length);
            }
            ArrayList arrayList2 = uo5Var.f;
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
            zr6Var.b = new uo5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            tg4.g(th, true);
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
            qr6 qr6Var = (qr6) obj;
            hashMap.put(Integer.valueOf(qr6Var.b), qr6Var);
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
            uo5 uo5Var3 = (uo5) obj2;
            treeSet.add(Integer.valueOf(uo5Var3.b));
            treeSet.add(Integer.valueOf(uo5Var3.d));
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
                    arrayList5.add((qr6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = wr6.b(wr6.l(trim));
                        arrayList5.add(new qr6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new uf6((byte) 4));
        rr6 rr6Var = new rr6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(rr6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            qr6 qr6Var2 = (qr6) obj3;
            while (i3 < arrayList3.size() && ((uo5) arrayList3.get(i3)).b <= qr6Var2.b) {
                int i5 = i3 + 1;
                uo5 uo5Var4 = (uo5) arrayList3.get(i3);
                int i6 = uo5Var4.d;
                int i7 = uo5Var4.b;
                if (i6 >= qr6Var2.b) {
                    while (arrayDeque.peek() != rr6Var && ((rr6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    rr6 rr6Var2 = new rr6(uo5Var4, uo5Var4.d);
                    ((rr6) arrayDeque.peek()).c.add(rr6Var2);
                    arrayDeque.push(rr6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != rr6Var && ((rr6) arrayDeque.peek()).b <= qr6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = qr6Var2.a;
            ((rr6) arrayDeque.peek()).c.add(qr6Var2);
        }
        A(rr6Var.c, this.a, 0);
    }
}
