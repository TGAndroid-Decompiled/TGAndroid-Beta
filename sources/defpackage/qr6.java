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
public final class qr6 extends j1e {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final xr6 e = new xr6(new elf((byte) 20), new bm2((byte) 28));
    public final ArrayDeque f;

    public qr6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof or6) {
                list.add(((or6) obj).a);
            } else if (obj instanceof pr6) {
                C((pr6) obj, list, i);
            }
        }
    }

    public static int B(rp6 rp6Var) {
        uub uubVar;
        String str;
        rp6 rp6Var2 = (rp6) rp6Var.c;
        if (rp6Var2 instanceof o68) {
            rp6 rp6Var3 = (rp6) rp6Var2.c;
            if ((rp6Var3 instanceof uub) && (str = (uubVar = (uub) rp6Var3).g) != null) {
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
                        uubVar.g = str.substring(i);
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

    public static void C(pr6 pr6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        qo5 qo5Var = pr6Var.a;
        ArrayList arrayList = pr6Var.c;
        String str2 = qo5Var.a;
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
                    Map map = qo5Var.c;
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
                        boolean z2 = obj instanceof pr6;
                        if (z2) {
                            pr6 pr6Var2 = (pr6) obj;
                            if ("summary".equalsIgnoreCase(pr6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, pr6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = ur6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof or6) {
                            arrayList2.add(((or6) obj).a);
                        } else if (z2) {
                            C((pr6) obj, arrayList2, i + 1);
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
            if (obj instanceof or6) {
                TL_iv.PageBlock pageBlock = ((or6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ur6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ur6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ur6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof pr6) {
                w(sb, ((pr6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qo5 qo5Var = (qo5) it.next();
            arrayList.add(qo5Var);
            ArrayList arrayList2 = qo5Var.f;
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
        for (TL_iv.RichText richText : ur6.p(ur6.n(tl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(p21 p21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (rp6 rp6Var = (rp6) p21Var.c; rp6Var != null; rp6Var = (rp6) rp6Var.f) {
            if (rp6Var instanceof zd6) {
                int B = B(rp6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = ur6.b(ur6.n(rp6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(ne4 ne4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = ur6.b(ur6.l(ne4Var.k));
        String str = ne4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(xl5 xl5Var) {
        TL_iv.RichText b = ur6.b(ur6.n(xl5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (xl5Var.g) {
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
    public final void h(no5 no5Var) {
        StringBuilder sb = this.d;
        String str = no5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            bg4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(tv5 tv5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = ur6.b(ur6.l(tv5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(sd6 sd6Var) {
        boolean z;
        if (sd6Var instanceof bsb) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (rp6 rp6Var = (rp6) ((bsb) sd6Var).c; rp6Var != null; rp6Var = (rp6) rp6Var.f) {
                boolean z2 = rp6Var instanceof nsb;
                if (z2 || (rp6Var instanceof dsb)) {
                    for (rp6 rp6Var2 = (rp6) rp6Var.c; rp6Var2 != null; rp6Var2 = (rp6) rp6Var2.f) {
                        if (rp6Var2 instanceof etb) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (rp6 rp6Var3 = (rp6) ((etb) rp6Var2).c; rp6Var3 != null; rp6Var3 = (rp6) rp6Var3.f) {
                                if (rp6Var3 instanceof lsb) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    lsb lsbVar = (lsb) rp6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !lsbVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    jsb jsbVar = lsbVar.h;
                                    if (jsbVar == jsb.b) {
                                        pagetablecell.align_center = true;
                                    } else if (jsbVar == jsb.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = ur6.b(ur6.n(lsbVar, null));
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
        } else if (sd6Var instanceof g16) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = ur6.h(((g16) sd6Var).g);
            x(pageblockparagraph);
        } else {
            v(sd6Var);
        }
    }

    @Override
    public final void m(defpackage.q28 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr6.m(q28):void");
    }

    @Override
    public final void n(o68 o68Var) {
        for (TL_iv.RichText richText : ur6.p(ur6.n(o68Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(mxb mxbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new or6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            xr6 xr6Var = this.e;
            int length = sb.length();
            qo5 qo5Var = xr6Var.b;
            while (true) {
                qo5 qo5Var2 = qo5Var.e;
                if (qo5Var2 == null) {
                    break;
                }
                qo5Var = qo5Var2;
            }
            if (length > -1) {
                qo5Var.b(length);
            }
            ArrayList arrayList2 = qo5Var.f;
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
            xr6Var.b = new qo5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            bg4.g(th, true);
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
            or6 or6Var = (or6) obj;
            hashMap.put(Integer.valueOf(or6Var.b), or6Var);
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
            qo5 qo5Var3 = (qo5) obj2;
            treeSet.add(Integer.valueOf(qo5Var3.b));
            treeSet.add(Integer.valueOf(qo5Var3.d));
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
                    arrayList5.add((or6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = ur6.b(ur6.l(trim));
                        arrayList5.add(new or6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new tf6((byte) 3));
        pr6 pr6Var = new pr6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(pr6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            or6 or6Var2 = (or6) obj3;
            while (i3 < arrayList3.size() && ((qo5) arrayList3.get(i3)).b <= or6Var2.b) {
                int i5 = i3 + 1;
                qo5 qo5Var4 = (qo5) arrayList3.get(i3);
                int i6 = qo5Var4.d;
                int i7 = qo5Var4.b;
                if (i6 >= or6Var2.b) {
                    while (arrayDeque.peek() != pr6Var && ((pr6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    pr6 pr6Var2 = new pr6(qo5Var4, qo5Var4.d);
                    ((pr6) arrayDeque.peek()).c.add(pr6Var2);
                    arrayDeque.push(pr6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != pr6Var && ((pr6) arrayDeque.peek()).b <= or6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = or6Var2.a;
            ((pr6) arrayDeque.peek()).c.add(or6Var2);
        }
        A(pr6Var.c, this.a, 0);
    }
}
