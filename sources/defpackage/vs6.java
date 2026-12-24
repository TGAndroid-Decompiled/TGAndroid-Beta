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
public final class vs6 extends t4e {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final ct6 e = new ct6(new rof((byte) 20), new bm2((byte) 28));
    public final ArrayDeque f;

    public vs6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof ts6) {
                list.add(((ts6) obj).a);
            } else if (obj instanceof us6) {
                C((us6) obj, list, i);
            }
        }
    }

    public static int B(jq6 jq6Var) {
        exb exbVar;
        String str;
        jq6 jq6Var2 = (jq6) jq6Var.c;
        if (jq6Var2 instanceof i88) {
            jq6 jq6Var3 = (jq6) jq6Var2.c;
            if ((jq6Var3 instanceof exb) && (str = (exbVar = (exb) jq6Var3).g) != null) {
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
                        exbVar.g = str.substring(i);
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

    public static void C(us6 us6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        ep5 ep5Var = us6Var.a;
        ArrayList arrayList = us6Var.c;
        String str2 = ep5Var.a;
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
                    Map map = ep5Var.c;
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
                        boolean z2 = obj instanceof us6;
                        if (z2) {
                            us6 us6Var2 = (us6) obj;
                            if ("summary".equalsIgnoreCase(us6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, us6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = zs6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof ts6) {
                            arrayList2.add(((ts6) obj).a);
                        } else if (z2) {
                            C((us6) obj, arrayList2, i + 1);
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
            if (obj instanceof ts6) {
                TL_iv.PageBlock pageBlock = ((ts6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(zs6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(zs6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(zs6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof us6) {
                w(sb, ((us6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ep5 ep5Var = (ep5) it.next();
            arrayList.add(ep5Var);
            ArrayList arrayList2 = ep5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(sl0 sl0Var) {
        for (TL_iv.RichText richText : zs6.p(zs6.n(sl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(m21 m21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (jq6 jq6Var = (jq6) m21Var.c; jq6Var != null; jq6Var = (jq6) jq6Var.f) {
            if (jq6Var instanceof oe6) {
                int B = B(jq6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = zs6.b(zs6.n(jq6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(le4 le4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = zs6.b(zs6.l(le4Var.k));
        String str = le4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(lm5 lm5Var) {
        TL_iv.RichText b = zs6.b(zs6.n(lm5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (lm5Var.g) {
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
    public final void h(bp5 bp5Var) {
        StringBuilder sb = this.d;
        String str = bp5Var.g;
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
    public final void j(gw5 gw5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = zs6.b(zs6.l(gw5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(he6 he6Var) {
        boolean z;
        if (he6Var instanceof oub) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (jq6 jq6Var = (jq6) ((oub) he6Var).c; jq6Var != null; jq6Var = (jq6) jq6Var.f) {
                boolean z2 = jq6Var instanceof zub;
                if (z2 || (jq6Var instanceof qub)) {
                    for (jq6 jq6Var2 = (jq6) jq6Var.c; jq6Var2 != null; jq6Var2 = (jq6) jq6Var2.f) {
                        if (jq6Var2 instanceof qvb) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (jq6 jq6Var3 = (jq6) ((qvb) jq6Var2).c; jq6Var3 != null; jq6Var3 = (jq6) jq6Var3.f) {
                                if (jq6Var3 instanceof xub) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    xub xubVar = (xub) jq6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !xubVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    vub vubVar = xubVar.h;
                                    if (vubVar == vub.b) {
                                        pagetablecell.align_center = true;
                                    } else if (vubVar == vub.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = zs6.b(zs6.n(xubVar, null));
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
        } else if (he6Var instanceof u16) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = zs6.h(((u16) he6Var).g);
            x(pageblockparagraph);
        } else {
            v(he6Var);
        }
    }

    @Override
    public final void m(defpackage.g48 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs6.m(g48):void");
    }

    @Override
    public final void n(i88 i88Var) {
        for (TL_iv.RichText richText : zs6.p(zs6.n(i88Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(xzb xzbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new ts6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            ct6 ct6Var = this.e;
            int length = sb.length();
            ep5 ep5Var = ct6Var.b;
            while (true) {
                ep5 ep5Var2 = ep5Var.e;
                if (ep5Var2 == null) {
                    break;
                }
                ep5Var = ep5Var2;
            }
            if (length > -1) {
                ep5Var.b(length);
            }
            ArrayList arrayList2 = ep5Var.f;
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
            ct6Var.b = new ep5("", 0, Collections.EMPTY_MAP, null);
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
            ts6 ts6Var = (ts6) obj;
            hashMap.put(Integer.valueOf(ts6Var.b), ts6Var);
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
            ep5 ep5Var3 = (ep5) obj2;
            treeSet.add(Integer.valueOf(ep5Var3.b));
            treeSet.add(Integer.valueOf(ep5Var3.d));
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
                    arrayList5.add((ts6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = zs6.b(zs6.l(trim));
                        arrayList5.add(new ts6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new ig6((byte) 3));
        us6 us6Var = new us6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(us6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            ts6 ts6Var2 = (ts6) obj3;
            while (i3 < arrayList3.size() && ((ep5) arrayList3.get(i3)).b <= ts6Var2.b) {
                int i5 = i3 + 1;
                ep5 ep5Var4 = (ep5) arrayList3.get(i3);
                int i6 = ep5Var4.d;
                int i7 = ep5Var4.b;
                if (i6 >= ts6Var2.b) {
                    while (arrayDeque.peek() != us6Var && ((us6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    us6 us6Var2 = new us6(ep5Var4, ep5Var4.d);
                    ((us6) arrayDeque.peek()).c.add(us6Var2);
                    arrayDeque.push(us6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != us6Var && ((us6) arrayDeque.peek()).b <= ts6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = ts6Var2.a;
            ((us6) arrayDeque.peek()).c.add(ts6Var2);
        }
        A(us6Var.c, this.a, 0);
    }
}
