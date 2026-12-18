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
public final class nx6 extends ube {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final ux6 e = new ux6(new jsf((byte) 21), new c5g((byte) 28));
    public final ArrayDeque f;

    public nx6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof lx6) {
                list.add(((lx6) obj).a);
            } else if (obj instanceof mx6) {
                C((mx6) obj, list, i);
            }
        }
    }

    public static int B(bv6 bv6Var) {
        z2c z2cVar;
        String str;
        bv6 bv6Var2 = (bv6) bv6Var.c;
        if (bv6Var2 instanceof fd8) {
            bv6 bv6Var3 = (bv6) bv6Var2.c;
            if ((bv6Var3 instanceof z2c) && (str = (z2cVar = (z2c) bv6Var3).g) != null) {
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
                        z2cVar.g = str.substring(i);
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

    public static void C(mx6 mx6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        lt5 lt5Var = mx6Var.a;
        ArrayList arrayList = mx6Var.c;
        String str2 = lt5Var.a;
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
                    Map map = lt5Var.c;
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
                        boolean z2 = obj instanceof mx6;
                        if (z2) {
                            mx6 mx6Var2 = (mx6) obj;
                            if ("summary".equalsIgnoreCase(mx6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, mx6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = rx6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof lx6) {
                            arrayList2.add(((lx6) obj).a);
                        } else if (z2) {
                            C((mx6) obj, arrayList2, i + 1);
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
            if (obj instanceof lx6) {
                TL_iv.PageBlock pageBlock = ((lx6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(rx6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(rx6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(rx6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof mx6) {
                w(sb, ((mx6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lt5 lt5Var = (lt5) it.next();
            arrayList.add(lt5Var);
            ArrayList arrayList2 = lt5Var.f;
            if (arrayList2 == null) {
                unmodifiableList = Collections.EMPTY_LIST;
            } else {
                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
            }
            z(arrayList, unmodifiableList);
        }
    }

    @Override
    public final void a(jm0 jm0Var) {
        for (TL_iv.RichText richText : rx6.p(rx6.n(jm0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(h31 h31Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (bv6 bv6Var = (bv6) h31Var.c; bv6Var != null; bv6Var = (bv6) bv6Var.f) {
            if (bv6Var instanceof gj6) {
                int B = B(bv6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = rx6.b(rx6.n(bv6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(bi4 bi4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = rx6.b(rx6.l(bi4Var.k));
        String str = bi4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(sq5 sq5Var) {
        TL_iv.RichText b = rx6.b(rx6.n(sq5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (sq5Var.g) {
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
    public final void h(it5 it5Var) {
        StringBuilder sb = this.d;
        String str = it5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            pj4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(r06 r06Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = rx6.b(rx6.l(r06Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(zi6 zi6Var) {
        boolean z;
        if (zi6Var instanceof j0c) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (bv6 bv6Var = (bv6) ((j0c) zi6Var).c; bv6Var != null; bv6Var = (bv6) bv6Var.f) {
                boolean z2 = bv6Var instanceof u0c;
                if (z2 || (bv6Var instanceof l0c)) {
                    for (bv6 bv6Var2 = (bv6) bv6Var.c; bv6Var2 != null; bv6Var2 = (bv6) bv6Var2.f) {
                        if (bv6Var2 instanceof l1c) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (bv6 bv6Var3 = (bv6) ((l1c) bv6Var2).c; bv6Var3 != null; bv6Var3 = (bv6) bv6Var3.f) {
                                if (bv6Var3 instanceof s0c) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    s0c s0cVar = (s0c) bv6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !s0cVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    q0c q0cVar = s0cVar.h;
                                    if (q0cVar == q0c.b) {
                                        pagetablecell.align_center = true;
                                    } else if (q0cVar == q0c.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = rx6.b(rx6.n(s0cVar, null));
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
        } else if (zi6Var instanceof o66) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = rx6.h(((o66) zi6Var).g);
            x(pageblockparagraph);
        } else {
            v(zi6Var);
        }
    }

    @Override
    public final void m(defpackage.e98 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx6.m(e98):void");
    }

    @Override
    public final void n(fd8 fd8Var) {
        for (TL_iv.RichText richText : rx6.p(rx6.n(fd8Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(s5c s5cVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new lx6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            ux6 ux6Var = this.e;
            int length = sb.length();
            lt5 lt5Var = ux6Var.b;
            while (true) {
                lt5 lt5Var2 = lt5Var.e;
                if (lt5Var2 == null) {
                    break;
                }
                lt5Var = lt5Var2;
            }
            if (length > -1) {
                lt5Var.b(length);
            }
            ArrayList arrayList2 = lt5Var.f;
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
            ux6Var.b = new lt5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            pj4.g(th, true);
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
            lx6 lx6Var = (lx6) obj;
            hashMap.put(Integer.valueOf(lx6Var.b), lx6Var);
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
            lt5 lt5Var3 = (lt5) obj2;
            treeSet.add(Integer.valueOf(lt5Var3.b));
            treeSet.add(Integer.valueOf(lt5Var3.d));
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
                    arrayList5.add((lx6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = rx6.b(rx6.l(trim));
                        arrayList5.add(new lx6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new al6((byte) 3));
        mx6 mx6Var = new mx6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(mx6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            lx6 lx6Var2 = (lx6) obj3;
            while (i3 < arrayList3.size() && ((lt5) arrayList3.get(i3)).b <= lx6Var2.b) {
                int i5 = i3 + 1;
                lt5 lt5Var4 = (lt5) arrayList3.get(i3);
                int i6 = lt5Var4.d;
                int i7 = lt5Var4.b;
                if (i6 >= lx6Var2.b) {
                    while (arrayDeque.peek() != mx6Var && ((mx6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    mx6 mx6Var2 = new mx6(lt5Var4, lt5Var4.d);
                    ((mx6) arrayDeque.peek()).c.add(mx6Var2);
                    arrayDeque.push(mx6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != mx6Var && ((mx6) arrayDeque.peek()).b <= lx6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = lx6Var2.a;
            ((mx6) arrayDeque.peek()).c.add(lx6Var2);
        }
        A(mx6Var.c, this.a, 0);
    }
}
