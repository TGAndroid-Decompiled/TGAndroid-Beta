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
public final class or6 extends z0e {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final vr6 e = new vr6(new ukf((byte) 20), new bm2((byte) 28));
    public final ArrayDeque f;

    public or6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof mr6) {
                list.add(((mr6) obj).a);
            } else if (obj instanceof nr6) {
                C((nr6) obj, list, i);
            }
        }
    }

    public static int B(pp6 pp6Var) {
        nub nubVar;
        String str;
        pp6 pp6Var2 = (pp6) pp6Var.c;
        if (pp6Var2 instanceof l68) {
            pp6 pp6Var3 = (pp6) pp6Var2.c;
            if ((pp6Var3 instanceof nub) && (str = (nubVar = (nub) pp6Var3).g) != null) {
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
                        nubVar.g = str.substring(i);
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

    public static void C(nr6 nr6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        oo5 oo5Var = nr6Var.a;
        ArrayList arrayList = nr6Var.c;
        String str2 = oo5Var.a;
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
                    Map map = oo5Var.c;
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
                        boolean z2 = obj instanceof nr6;
                        if (z2) {
                            nr6 nr6Var2 = (nr6) obj;
                            if ("summary".equalsIgnoreCase(nr6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, nr6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = sr6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof mr6) {
                            arrayList2.add(((mr6) obj).a);
                        } else if (z2) {
                            C((nr6) obj, arrayList2, i + 1);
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
            if (obj instanceof mr6) {
                TL_iv.PageBlock pageBlock = ((mr6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sr6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sr6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sr6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof nr6) {
                w(sb, ((nr6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oo5 oo5Var = (oo5) it.next();
            arrayList.add(oo5Var);
            ArrayList arrayList2 = oo5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(tl0 tl0Var) {
        for (TL_iv.RichText richText : sr6.p(sr6.n(tl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(p21 p21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (pp6 pp6Var = (pp6) p21Var.c; pp6Var != null; pp6Var = (pp6) pp6Var.f) {
            if (pp6Var instanceof xd6) {
                int B = B(pp6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = sr6.b(sr6.n(pp6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(le4 le4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = sr6.b(sr6.l(le4Var.k));
        String str = le4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(vl5 vl5Var) {
        TL_iv.RichText b = sr6.b(sr6.n(vl5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (vl5Var.g) {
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
    public final void h(lo5 lo5Var) {
        StringBuilder sb = this.d;
        String str = lo5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            zf4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(rv5 rv5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = sr6.b(sr6.l(rv5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(qd6 qd6Var) {
        boolean z;
        if (qd6Var instanceof urb) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (pp6 pp6Var = (pp6) ((urb) qd6Var).c; pp6Var != null; pp6Var = (pp6) pp6Var.f) {
                boolean z2 = pp6Var instanceof gsb;
                if (z2 || (pp6Var instanceof wrb)) {
                    for (pp6 pp6Var2 = (pp6) pp6Var.c; pp6Var2 != null; pp6Var2 = (pp6) pp6Var2.f) {
                        if (pp6Var2 instanceof xsb) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (pp6 pp6Var3 = (pp6) ((xsb) pp6Var2).c; pp6Var3 != null; pp6Var3 = (pp6) pp6Var3.f) {
                                if (pp6Var3 instanceof esb) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    esb esbVar = (esb) pp6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !esbVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    csb csbVar = esbVar.h;
                                    if (csbVar == csb.b) {
                                        pagetablecell.align_center = true;
                                    } else if (csbVar == csb.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = sr6.b(sr6.n(esbVar, null));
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
        } else if (qd6Var instanceof e16) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = sr6.h(((e16) qd6Var).g);
            x(pageblockparagraph);
        } else {
            v(qd6Var);
        }
    }

    @Override
    public final void m(defpackage.m28 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or6.m(m28):void");
    }

    @Override
    public final void n(l68 l68Var) {
        for (TL_iv.RichText richText : sr6.p(sr6.n(l68Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(fxb fxbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new mr6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            vr6 vr6Var = this.e;
            int length = sb.length();
            oo5 oo5Var = vr6Var.b;
            while (true) {
                oo5 oo5Var2 = oo5Var.e;
                if (oo5Var2 == null) {
                    break;
                }
                oo5Var = oo5Var2;
            }
            if (length > -1) {
                oo5Var.b(length);
            }
            ArrayList arrayList2 = oo5Var.f;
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
            vr6Var.b = new oo5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            zf4.g(th, true);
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
            mr6 mr6Var = (mr6) obj;
            hashMap.put(Integer.valueOf(mr6Var.b), mr6Var);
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
            oo5 oo5Var3 = (oo5) obj2;
            treeSet.add(Integer.valueOf(oo5Var3.b));
            treeSet.add(Integer.valueOf(oo5Var3.d));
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
                    arrayList5.add((mr6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = sr6.b(sr6.l(trim));
                        arrayList5.add(new mr6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new rf6((byte) 3));
        nr6 nr6Var = new nr6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(nr6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            mr6 mr6Var2 = (mr6) obj3;
            while (i3 < arrayList3.size() && ((oo5) arrayList3.get(i3)).b <= mr6Var2.b) {
                int i5 = i3 + 1;
                oo5 oo5Var4 = (oo5) arrayList3.get(i3);
                int i6 = oo5Var4.d;
                int i7 = oo5Var4.b;
                if (i6 >= mr6Var2.b) {
                    while (arrayDeque.peek() != nr6Var && ((nr6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    nr6 nr6Var2 = new nr6(oo5Var4, oo5Var4.d);
                    ((nr6) arrayDeque.peek()).c.add(nr6Var2);
                    arrayDeque.push(nr6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != nr6Var && ((nr6) arrayDeque.peek()).b <= mr6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = mr6Var2.a;
            ((nr6) arrayDeque.peek()).c.add(mr6Var2);
        }
        A(nr6Var.c, this.a, 0);
    }
}
