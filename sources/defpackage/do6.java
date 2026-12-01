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
public final class do6 extends yvd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final ko6 e = new ko6(new tff((byte) 20), new tk2((byte) 28));
    public final ArrayDeque f;

    public do6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof bo6) {
                list.add(((bo6) obj).a);
            } else if (obj instanceof co6) {
                C((co6) obj, list, i);
            }
        }
    }

    public static int B(em6 em6Var) {
        qpb qpbVar;
        String str;
        em6 em6Var2 = (em6) em6Var.c;
        if (em6Var2 instanceof f28) {
            em6 em6Var3 = (em6) em6Var2.c;
            if ((em6Var3 instanceof qpb) && (str = (qpbVar = (qpb) em6Var3).g) != null) {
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
                        qpbVar.g = str.substring(i);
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

    public static void C(co6 co6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        hl5 hl5Var = co6Var.a;
        ArrayList arrayList = co6Var.c;
        String str2 = hl5Var.a;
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
                    Map map = hl5Var.c;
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
                        boolean z2 = obj instanceof co6;
                        if (z2) {
                            co6 co6Var2 = (co6) obj;
                            if ("summary".equalsIgnoreCase(co6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, co6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = ho6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof bo6) {
                            arrayList2.add(((bo6) obj).a);
                        } else if (z2) {
                            C((co6) obj, arrayList2, i + 1);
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
            if (obj instanceof bo6) {
                TL_iv.PageBlock pageBlock = ((bo6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ho6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ho6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ho6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof co6) {
                w(sb, ((co6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hl5 hl5Var = (hl5) it.next();
            arrayList.add(hl5Var);
            ArrayList arrayList2 = hl5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(uk0 uk0Var) {
        for (TL_iv.RichText richText : ho6.p(ho6.n(uk0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(s11 s11Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (em6 em6Var = (em6) s11Var.c; em6Var != null; em6Var = (em6) em6Var.f) {
            if (em6Var instanceof na6) {
                int B = B(em6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = ho6.b(ho6.n(em6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(lc4 lc4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = ho6.b(ho6.l(lc4Var.k));
        String str = lc4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(ni5 ni5Var) {
        TL_iv.RichText b = ho6.b(ho6.n(ni5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (ni5Var.g) {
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
    public final void h(el5 el5Var) {
        StringBuilder sb = this.d;
        String str = el5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            zd4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(js5 js5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = ho6.b(ho6.l(js5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(ga6 ga6Var) {
        boolean z;
        if (ga6Var instanceof zmb) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (em6 em6Var = (em6) ((zmb) ga6Var).c; em6Var != null; em6Var = (em6) em6Var.f) {
                boolean z2 = em6Var instanceof knb;
                if (z2 || (em6Var instanceof bnb)) {
                    for (em6 em6Var2 = (em6) em6Var.c; em6Var2 != null; em6Var2 = (em6) em6Var2.f) {
                        if (em6Var2 instanceof bob) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (em6 em6Var3 = (em6) ((bob) em6Var2).c; em6Var3 != null; em6Var3 = (em6) em6Var3.f) {
                                if (em6Var3 instanceof inb) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    inb inbVar = (inb) em6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !inbVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    gnb gnbVar = inbVar.h;
                                    if (gnbVar == gnb.b) {
                                        pagetablecell.align_center = true;
                                    } else if (gnbVar == gnb.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = ho6.b(ho6.n(inbVar, null));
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
        } else if (ga6Var instanceof vx5) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = ho6.h(((vx5) ga6Var).g);
            x(pageblockparagraph);
        } else {
            v(ga6Var);
        }
    }

    @Override
    public final void m(defpackage.hy7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do6.m(hy7):void");
    }

    @Override
    public final void n(f28 f28Var) {
        for (TL_iv.RichText richText : ho6.p(ho6.n(f28Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(isb isbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new bo6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            ko6 ko6Var = this.e;
            int length = sb.length();
            hl5 hl5Var = ko6Var.b;
            while (true) {
                hl5 hl5Var2 = hl5Var.e;
                if (hl5Var2 == null) {
                    break;
                }
                hl5Var = hl5Var2;
            }
            if (length > -1) {
                hl5Var.b(length);
            }
            ArrayList arrayList2 = hl5Var.f;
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
            ko6Var.b = new hl5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            zd4.g(th, true);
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
            bo6 bo6Var = (bo6) obj;
            hashMap.put(Integer.valueOf(bo6Var.b), bo6Var);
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
            hl5 hl5Var3 = (hl5) obj2;
            treeSet.add(Integer.valueOf(hl5Var3.b));
            treeSet.add(Integer.valueOf(hl5Var3.d));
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
                    arrayList5.add((bo6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = ho6.b(ho6.l(trim));
                        arrayList5.add(new bo6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new ic6((byte) 2));
        co6 co6Var = new co6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(co6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            bo6 bo6Var2 = (bo6) obj3;
            while (i3 < arrayList3.size() && ((hl5) arrayList3.get(i3)).b <= bo6Var2.b) {
                int i5 = i3 + 1;
                hl5 hl5Var4 = (hl5) arrayList3.get(i3);
                int i6 = hl5Var4.d;
                int i7 = hl5Var4.b;
                if (i6 >= bo6Var2.b) {
                    while (arrayDeque.peek() != co6Var && ((co6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    co6 co6Var2 = new co6(hl5Var4, hl5Var4.d);
                    ((co6) arrayDeque.peek()).c.add(co6Var2);
                    arrayDeque.push(co6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != co6Var && ((co6) arrayDeque.peek()).b <= bo6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = bo6Var2.a;
            ((co6) arrayDeque.peek()).c.add(bo6Var2);
        }
        A(co6Var.c, this.a, 0);
    }
}
