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
public final class op6 extends vyd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final vp6 e = new vp6(new rif((byte) 20), new ll2((byte) 28));
    public final ArrayDeque f;

    public op6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof mp6) {
                list.add(((mp6) obj).a);
            } else if (obj instanceof np6) {
                C((np6) obj, list, i);
            }
        }
    }

    public static int B(pn6 pn6Var) {
        isb isbVar;
        String str;
        pn6 pn6Var2 = (pn6) pn6Var.c;
        if (pn6Var2 instanceof n48) {
            pn6 pn6Var3 = (pn6) pn6Var2.c;
            if ((pn6Var3 instanceof isb) && (str = (isbVar = (isb) pn6Var3).g) != null) {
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
                        isbVar.g = str.substring(i);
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

    public static void C(np6 np6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        qm5 qm5Var = np6Var.a;
        ArrayList arrayList = np6Var.c;
        String str2 = qm5Var.a;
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
                    Map map = qm5Var.c;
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
                        boolean z2 = obj instanceof np6;
                        if (z2) {
                            np6 np6Var2 = (np6) obj;
                            if ("summary".equalsIgnoreCase(np6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, np6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = sp6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof mp6) {
                            arrayList2.add(((mp6) obj).a);
                        } else if (z2) {
                            C((np6) obj, arrayList2, i + 1);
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
            if (obj instanceof mp6) {
                TL_iv.PageBlock pageBlock = ((mp6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sp6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sp6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(sp6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof np6) {
                w(sb, ((np6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qm5 qm5Var = (qm5) it.next();
            arrayList.add(qm5Var);
            ArrayList arrayList2 = qm5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(nl0 nl0Var) {
        for (TL_iv.RichText richText : sp6.p(sp6.n(nl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(k21 k21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (pn6 pn6Var = (pn6) k21Var.c; pn6Var != null; pn6Var = (pn6) pn6Var.f) {
            if (pn6Var instanceof xb6) {
                int B = B(pn6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = sp6.b(sp6.n(pn6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(ud4 ud4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = sp6.b(sp6.l(ud4Var.k));
        String str = ud4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(xj5 xj5Var) {
        TL_iv.RichText b = sp6.b(sp6.n(xj5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (xj5Var.g) {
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
    public final void h(nm5 nm5Var) {
        StringBuilder sb = this.d;
        String str = nm5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            if4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(tt5 tt5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = sp6.b(sp6.l(tt5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(qb6 qb6Var) {
        boolean z;
        if (qb6Var instanceof rpb) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (pn6 pn6Var = (pn6) ((rpb) qb6Var).c; pn6Var != null; pn6Var = (pn6) pn6Var.f) {
                boolean z2 = pn6Var instanceof cqb;
                if (z2 || (pn6Var instanceof tpb)) {
                    for (pn6 pn6Var2 = (pn6) pn6Var.c; pn6Var2 != null; pn6Var2 = (pn6) pn6Var2.f) {
                        if (pn6Var2 instanceof tqb) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (pn6 pn6Var3 = (pn6) ((tqb) pn6Var2).c; pn6Var3 != null; pn6Var3 = (pn6) pn6Var3.f) {
                                if (pn6Var3 instanceof aqb) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    aqb aqbVar = (aqb) pn6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !aqbVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    ypb ypbVar = aqbVar.h;
                                    if (ypbVar == ypb.b) {
                                        pagetablecell.align_center = true;
                                    } else if (ypbVar == ypb.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = sp6.b(sp6.n(aqbVar, null));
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
        } else if (qb6Var instanceof gz5) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = sp6.h(((gz5) qb6Var).g);
            x(pageblockparagraph);
        } else {
            v(qb6Var);
        }
    }

    @Override
    public final void m(defpackage.q08 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op6.m(q08):void");
    }

    @Override
    public final void n(n48 n48Var) {
        for (TL_iv.RichText richText : sp6.p(sp6.n(n48Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(bvb bvbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new mp6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            vp6 vp6Var = this.e;
            int length = sb.length();
            qm5 qm5Var = vp6Var.b;
            while (true) {
                qm5 qm5Var2 = qm5Var.e;
                if (qm5Var2 == null) {
                    break;
                }
                qm5Var = qm5Var2;
            }
            if (length > -1) {
                qm5Var.b(length);
            }
            ArrayList arrayList2 = qm5Var.f;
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
            vp6Var.b = new qm5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            if4.g(th, true);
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
            mp6 mp6Var = (mp6) obj;
            hashMap.put(Integer.valueOf(mp6Var.b), mp6Var);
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
            qm5 qm5Var3 = (qm5) obj2;
            treeSet.add(Integer.valueOf(qm5Var3.b));
            treeSet.add(Integer.valueOf(qm5Var3.d));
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
                    arrayList5.add((mp6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = sp6.b(sp6.l(trim));
                        arrayList5.add(new mp6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new sd6((byte) 2));
        np6 np6Var = new np6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(np6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            mp6 mp6Var2 = (mp6) obj3;
            while (i3 < arrayList3.size() && ((qm5) arrayList3.get(i3)).b <= mp6Var2.b) {
                int i5 = i3 + 1;
                qm5 qm5Var4 = (qm5) arrayList3.get(i3);
                int i6 = qm5Var4.d;
                int i7 = qm5Var4.b;
                if (i6 >= mp6Var2.b) {
                    while (arrayDeque.peek() != np6Var && ((np6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    np6 np6Var2 = new np6(qm5Var4, qm5Var4.d);
                    ((np6) arrayDeque.peek()).c.add(np6Var2);
                    arrayDeque.push(np6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != np6Var && ((np6) arrayDeque.peek()).b <= mp6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = mp6Var2.a;
            ((np6) arrayDeque.peek()).c.add(mp6Var2);
        }
        A(np6Var.c, this.a, 0);
    }
}
