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
import org.telegram.tgnet.tl.TL_iv;
public final class iy6 extends hde {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final py6 e = new py6(new ntf((byte) 21), new f6g((byte) 28));
    public final ArrayDeque f;

    public iy6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof gy6) {
                list.add(((gy6) obj).a);
            } else if (obj instanceof hy6) {
                C((hy6) obj, list, i);
            }
        }
    }

    public static int B(iw6 iw6Var) {
        u3c u3cVar;
        String str;
        iw6 iw6Var2 = (iw6) iw6Var.c;
        if (iw6Var2 instanceof ud8) {
            iw6 iw6Var3 = (iw6) iw6Var2.c;
            if ((iw6Var3 instanceof u3c) && (str = (u3cVar = (u3c) iw6Var3).g) != null) {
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
                        u3cVar.g = str.substring(i);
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

    public static void C(hy6 hy6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        ou5 ou5Var = hy6Var.a;
        ArrayList arrayList = hy6Var.c;
        String str2 = ou5Var.a;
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
                    Map map = ou5Var.c;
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
                        boolean z2 = obj instanceof hy6;
                        if (z2) {
                            hy6 hy6Var2 = (hy6) obj;
                            if ("summary".equalsIgnoreCase(hy6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, hy6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = my6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof gy6) {
                            arrayList2.add(((gy6) obj).a);
                        } else if (z2) {
                            C((hy6) obj, arrayList2, i + 1);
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
            if (obj instanceof gy6) {
                TL_iv.PageBlock pageBlock = ((gy6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(my6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(my6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(my6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof hy6) {
                w(sb, ((hy6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ou5 ou5Var = (ou5) it.next();
            arrayList.add(ou5Var);
            ArrayList arrayList2 = ou5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(jn0 jn0Var) {
        for (TL_iv.RichText richText : my6.p(my6.n(jn0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(f41 f41Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (iw6 iw6Var = (iw6) f41Var.c; iw6Var != null; iw6Var = (iw6) iw6Var.f) {
            if (iw6Var instanceof nk6) {
                int B = B(iw6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = my6.b(my6.n(iw6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(dj4 dj4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = my6.b(my6.l(dj4Var.k));
        String str = dj4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(vr5 vr5Var) {
        TL_iv.RichText b = my6.b(my6.n(vr5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (vr5Var.g) {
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
    public final void h(lu5 lu5Var) {
        StringBuilder sb = this.d;
        String str = lu5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            rk4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(u16 u16Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = my6.b(my6.l(u16Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(gk6 gk6Var) {
        boolean z;
        if (gk6Var instanceof e1c) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (iw6 iw6Var = (iw6) ((e1c) gk6Var).c; iw6Var != null; iw6Var = (iw6) iw6Var.f) {
                boolean z2 = iw6Var instanceof p1c;
                if (z2 || (iw6Var instanceof g1c)) {
                    for (iw6 iw6Var2 = (iw6) iw6Var.c; iw6Var2 != null; iw6Var2 = (iw6) iw6Var2.f) {
                        if (iw6Var2 instanceof g2c) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (iw6 iw6Var3 = (iw6) ((g2c) iw6Var2).c; iw6Var3 != null; iw6Var3 = (iw6) iw6Var3.f) {
                                if (iw6Var3 instanceof n1c) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    n1c n1cVar = (n1c) iw6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !n1cVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    l1c l1cVar = n1cVar.h;
                                    if (l1cVar == l1c.b) {
                                        pagetablecell.align_center = true;
                                    } else if (l1cVar == l1c.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = my6.b(my6.n(n1cVar, null));
                                    pagetablecell.flags |= 128;
                                    arrayList2.add(pagetablecell);
                                }
                            }
                            arrayList.add(pagetablerow);
                        }
                    }
                }
            }
            x(pageblocktable);
        } else if (gk6Var instanceof t76) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = my6.h(((t76) gk6Var).g);
            x(pageblockparagraph);
        } else {
            v(gk6Var);
        }
    }

    @Override
    public final void m(defpackage.w98 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy6.m(w98):void");
    }

    @Override
    public final void n(ud8 ud8Var) {
        for (TL_iv.RichText richText : my6.p(my6.n(ud8Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(n6c n6cVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new gy6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            py6 py6Var = this.e;
            int length = sb.length();
            ou5 ou5Var = py6Var.b;
            while (true) {
                ou5 ou5Var2 = ou5Var.e;
                if (ou5Var2 == null) {
                    break;
                }
                ou5Var = ou5Var2;
            }
            if (length > -1) {
                ou5Var.b(length);
            }
            ArrayList arrayList2 = ou5Var.f;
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
            py6Var.b = new ou5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            rk4.g(th, true);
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
            gy6 gy6Var = (gy6) obj;
            hashMap.put(Integer.valueOf(gy6Var.b), gy6Var);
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
            ou5 ou5Var3 = (ou5) obj2;
            treeSet.add(Integer.valueOf(ou5Var3.b));
            treeSet.add(Integer.valueOf(ou5Var3.d));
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
                    arrayList5.add((gy6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = my6.b(my6.l(trim));
                        arrayList5.add(new gy6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new gm6((byte) 3));
        hy6 hy6Var = new hy6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(hy6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            gy6 gy6Var2 = (gy6) obj3;
            while (i3 < arrayList3.size() && ((ou5) arrayList3.get(i3)).b <= gy6Var2.b) {
                int i5 = i3 + 1;
                ou5 ou5Var4 = (ou5) arrayList3.get(i3);
                int i6 = ou5Var4.d;
                int i7 = ou5Var4.b;
                if (i6 >= gy6Var2.b) {
                    while (arrayDeque.peek() != hy6Var && ((hy6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    hy6 hy6Var2 = new hy6(ou5Var4, ou5Var4.d);
                    ((hy6) arrayDeque.peek()).c.add(hy6Var2);
                    arrayDeque.push(hy6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != hy6Var && ((hy6) arrayDeque.peek()).b <= gy6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = gy6Var2.a;
            ((hy6) arrayDeque.peek()).c.add(gy6Var2);
        }
        A(hy6Var.c, this.a, 0);
    }
}
