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
public final class eo6 extends bwd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final lo6 e = new lo6(new wff((byte) 20), new tk2((byte) 28));
    public final ArrayDeque f;

    public eo6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof co6) {
                list.add(((co6) obj).a);
            } else if (obj instanceof do6) {
                C((do6) obj, list, i);
            }
        }
    }

    public static int B(fm6 fm6Var) {
        tpb tpbVar;
        String str;
        fm6 fm6Var2 = (fm6) fm6Var.c;
        if (fm6Var2 instanceof i28) {
            fm6 fm6Var3 = (fm6) fm6Var2.c;
            if ((fm6Var3 instanceof tpb) && (str = (tpbVar = (tpb) fm6Var3).g) != null) {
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
                        tpbVar.g = str.substring(i);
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

    public static void C(do6 do6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        il5 il5Var = do6Var.a;
        ArrayList arrayList = do6Var.c;
        String str2 = il5Var.a;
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
                    Map map = il5Var.c;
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
                        boolean z2 = obj instanceof do6;
                        if (z2) {
                            do6 do6Var2 = (do6) obj;
                            if ("summary".equalsIgnoreCase(do6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, do6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = io6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof co6) {
                            arrayList2.add(((co6) obj).a);
                        } else if (z2) {
                            C((do6) obj, arrayList2, i + 1);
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
            if (obj instanceof co6) {
                TL_iv.PageBlock pageBlock = ((co6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(io6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(io6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(io6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof do6) {
                w(sb, ((do6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            il5 il5Var = (il5) it.next();
            arrayList.add(il5Var);
            ArrayList arrayList2 = il5Var.f;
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
        for (TL_iv.RichText richText : io6.p(io6.n(uk0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(s11 s11Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (fm6 fm6Var = (fm6) s11Var.c; fm6Var != null; fm6Var = (fm6) fm6Var.f) {
            if (fm6Var instanceof na6) {
                int B = B(fm6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = io6.b(io6.n(fm6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(mc4 mc4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = io6.b(io6.l(mc4Var.k));
        String str = mc4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(oi5 oi5Var) {
        TL_iv.RichText b = io6.b(io6.n(oi5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (oi5Var.g) {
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
    public final void h(fl5 fl5Var) {
        StringBuilder sb = this.d;
        String str = fl5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            ae4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(ks5 ks5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = io6.b(io6.l(ks5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(ga6 ga6Var) {
        boolean z;
        if (ga6Var instanceof cnb) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (fm6 fm6Var = (fm6) ((cnb) ga6Var).c; fm6Var != null; fm6Var = (fm6) fm6Var.f) {
                boolean z2 = fm6Var instanceof nnb;
                if (z2 || (fm6Var instanceof enb)) {
                    for (fm6 fm6Var2 = (fm6) fm6Var.c; fm6Var2 != null; fm6Var2 = (fm6) fm6Var2.f) {
                        if (fm6Var2 instanceof eob) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (fm6 fm6Var3 = (fm6) ((eob) fm6Var2).c; fm6Var3 != null; fm6Var3 = (fm6) fm6Var3.f) {
                                if (fm6Var3 instanceof lnb) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    lnb lnbVar = (lnb) fm6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !lnbVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    jnb jnbVar = lnbVar.h;
                                    if (jnbVar == jnb.b) {
                                        pagetablecell.align_center = true;
                                    } else if (jnbVar == jnb.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = io6.b(io6.n(lnbVar, null));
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
        } else if (ga6Var instanceof wx5) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = io6.h(((wx5) ga6Var).g);
            x(pageblockparagraph);
        } else {
            v(ga6Var);
        }
    }

    @Override
    public final void m(defpackage.ky7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo6.m(ky7):void");
    }

    @Override
    public final void n(i28 i28Var) {
        for (TL_iv.RichText richText : io6.p(io6.n(i28Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(lsb lsbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new co6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            lo6 lo6Var = this.e;
            int length = sb.length();
            il5 il5Var = lo6Var.b;
            while (true) {
                il5 il5Var2 = il5Var.e;
                if (il5Var2 == null) {
                    break;
                }
                il5Var = il5Var2;
            }
            if (length > -1) {
                il5Var.b(length);
            }
            ArrayList arrayList2 = il5Var.f;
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
            lo6Var.b = new il5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            ae4.g(th, true);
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
            co6 co6Var = (co6) obj;
            hashMap.put(Integer.valueOf(co6Var.b), co6Var);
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
            il5 il5Var3 = (il5) obj2;
            treeSet.add(Integer.valueOf(il5Var3.b));
            treeSet.add(Integer.valueOf(il5Var3.d));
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
                    arrayList5.add((co6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = io6.b(io6.l(trim));
                        arrayList5.add(new co6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new jc6((byte) 2));
        do6 do6Var = new do6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(do6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            co6 co6Var2 = (co6) obj3;
            while (i3 < arrayList3.size() && ((il5) arrayList3.get(i3)).b <= co6Var2.b) {
                int i5 = i3 + 1;
                il5 il5Var4 = (il5) arrayList3.get(i3);
                int i6 = il5Var4.d;
                int i7 = il5Var4.b;
                if (i6 >= co6Var2.b) {
                    while (arrayDeque.peek() != do6Var && ((do6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    do6 do6Var2 = new do6(il5Var4, il5Var4.d);
                    ((do6) arrayDeque.peek()).c.add(do6Var2);
                    arrayDeque.push(do6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != do6Var && ((do6) arrayDeque.peek()).b <= co6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = co6Var2.a;
            ((do6) arrayDeque.peek()).c.add(co6Var2);
        }
        A(do6Var.c, this.a, 0);
    }
}
